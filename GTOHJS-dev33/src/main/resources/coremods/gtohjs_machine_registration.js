var ASMAPI = Java.type('net.minecraftforge.coremod.api.ASMAPI');
var Opcodes = Java.type('org.objectweb.asm.Opcodes');
var FieldInsnNode = Java.type('org.objectweb.asm.tree.FieldInsnNode');
var InsnList = Java.type('org.objectweb.asm.tree.InsnList');
var InsnNode = Java.type('org.objectweb.asm.tree.InsnNode');
var IincInsnNode = Java.type('org.objectweb.asm.tree.IincInsnNode');
var IntInsnNode = Java.type('org.objectweb.asm.tree.IntInsnNode');
var JumpInsnNode = Java.type('org.objectweb.asm.tree.JumpInsnNode');
var LabelNode = Java.type('org.objectweb.asm.tree.LabelNode');
var LdcInsnNode = Java.type('org.objectweb.asm.tree.LdcInsnNode');
var MethodInsnNode = Java.type('org.objectweb.asm.tree.MethodInsnNode');
var TypeInsnNode = Java.type('org.objectweb.asm.tree.TypeInsnNode');
var VarInsnNode = Java.type('org.objectweb.asm.tree.VarInsnNode');

var BASE_STEAM = 'com/gtocore/\u3164\u08ee\u08f1\u08f4';
var MATERIAL_RECIPE_HANDLER = 'com.gtocore.\u3164\u08ee\u08ed\u08fc';
var PROCESS_INGOT = '\u3164\u08e7\u08f0\u08e7';
var RECIPE_TYPE = 'com/gtolib/\u3164\u08fe\u08eb\u08e8';
var RECIPE_BUILDER = 'com/gtolib/\u3164\u08e5\u08e6\u08f6';
var CREATE_RECIPE_BUILDER = '\u3164\u08f5\u08e5\u08e6';
var FINISH_RECIPES = '\u3164\u08ee\u08ed\u08fa';
var SIMPLE_SPACE_STATION = 'com/gtocore/\u3164\u08ef\u08ea\u08e3';
var DISTILLED_WATER_HATCHES = '\u3164\u08f9\u08e8\u08f7';

var GENERATOR_ARRAY = 'com.gtocore.\u3164\u08f1\u08e6\u08f8';
var GENERATOR_ARRAY_PORT_KIND = 'com/gtolib/\u3164\u08fe\u08e6\u08f4';
var INT_RULE = 'com/gtolib/\u3164\u08ed\u08fe\u08e8';
var DOUBLE_RULE = 'com/gtolib/\u3164\u08e9\u08fc\u08e6';
var RULE_VALUE = '\u3164\u08f5\u08e5\u08e6';

function matchGeneratorArrayRuleValue(field, fieldName, ruleOwner, valueDesc) {
    if (field.getOpcode() !== Opcodes.GETSTATIC ||
        field.owner !== 'com/gtocore/config/GTORules' ||
        field.name !== fieldName || field.desc !== 'L' + ruleOwner + ';') {
        return null;
    }
    var getter = field.getNext();
    while (getter !== null && getter.getOpcode() < 0) {
        getter = getter.getNext();
    }
    if (getter === null || getter.getOpcode() !== Opcodes.INVOKEVIRTUAL ||
        getter.owner !== ruleOwner || getter.name !== RULE_VALUE || getter.desc !== valueDesc) {
        throw new Error('GTOHJS expected the dev33 rule getter after ' + fieldName);
    }
    return getter;
}

// Original dev33 production names verified against the radiation methods and fields.
var RADIATION_HATCH = 'com/gtocore/\u3164\u08e5\u08e6\u08ec';
var RADIOACTIVITY_TRAIT = 'com/gtocore/\u3164\u08fb\u08fe\u08e8';
var RADIATION_METHOD = '\u3164\u08f5\u08f0\u08ed';
var RADIATION_HATCH_SET = '\u3164\u08e7\u08f0\u08e7';
// Dev33's final native proxy has no hook for adding a handler to its returned list.
var ME_PATTERN_PROXY = 'com/gtocore/\u3164\u08f8\u08e4\u08f6';

function buildCatalogGTRecipes(recipeIndexLocal, beginMethod) {
    var instructions = new InsnList();
    var check = new LabelNode();
    var end = new LabelNode();

    instructions.add(ASMAPI.buildMethodCall(
        'com/gtohjs/api/RecipeSourceCatalog',
        beginMethod || 'beginGTRegistration',
        '()V',
        ASMAPI.MethodType.STATIC
    ));
    instructions.add(new InsnNode(Opcodes.ICONST_0));
    instructions.add(new VarInsnNode(Opcodes.ISTORE, recipeIndexLocal));
    instructions.add(check);
    instructions.add(new VarInsnNode(Opcodes.ILOAD, recipeIndexLocal));
    instructions.add(ASMAPI.buildMethodCall(
        'com/gtohjs/api/RecipeSourceCatalog',
        'gtRecipeCount',
        '()I',
        ASMAPI.MethodType.STATIC
    ));
    instructions.add(new JumpInsnNode(Opcodes.IF_ICMPGE, end));

    // RecipeType.recipeBuilder(...) and RecipeBuilder.save() remain literal
    // instructions in Data.commonInit(), after RecipeFilter.init().
    instructions.add(new VarInsnNode(Opcodes.ILOAD, recipeIndexLocal));
    instructions.add(ASMAPI.buildMethodCall(
        'com/gtohjs/api/RecipeSourceCatalog',
        'gtRecipeType',
        '(I)L' + RECIPE_TYPE + ';',
        ASMAPI.MethodType.STATIC
    ));
    instructions.add(new VarInsnNode(Opcodes.ILOAD, recipeIndexLocal));
    instructions.add(ASMAPI.buildMethodCall(
        'com/gtohjs/api/RecipeSourceCatalog',
        'gtRawId',
        '(I)Lnet/minecraft/resources/ResourceLocation;',
        ASMAPI.MethodType.STATIC
    ));
    instructions.add(new MethodInsnNode(
        Opcodes.INVOKEVIRTUAL,
        RECIPE_TYPE,
        CREATE_RECIPE_BUILDER,
        '(Lnet/minecraft/resources/ResourceLocation;)L' + RECIPE_BUILDER + ';',
        false
    ));
    instructions.add(new InsnNode(Opcodes.DUP));
    instructions.add(new VarInsnNode(Opcodes.ILOAD, recipeIndexLocal));
    instructions.add(ASMAPI.buildMethodCall(
        'com/gtohjs/api/RecipeSourceCatalog',
        'configureGTRecipe',
        '(L' + RECIPE_BUILDER + ';I)V',
        ASMAPI.MethodType.STATIC
    ));
    instructions.add(new MethodInsnNode(
        Opcodes.INVOKEVIRTUAL,
        RECIPE_BUILDER,
        'save',
        '()Lcom/gregtechceu/gtceu/api/recipe/GTRecipeDefinition;',
        false
    ));
    instructions.add(new VarInsnNode(Opcodes.ILOAD, recipeIndexLocal));
    instructions.add(ASMAPI.buildMethodCall(
        'com/gtohjs/api/RecipeSourceCatalog',
        'acceptGTRecipe',
        '(Lcom/gregtechceu/gtceu/api/recipe/GTRecipeDefinition;I)V',
        ASMAPI.MethodType.STATIC
    ));
    instructions.add(new IincInsnNode(recipeIndexLocal, 1));
    instructions.add(new JumpInsnNode(Opcodes.GOTO, check));
    instructions.add(end);
    instructions.add(ASMAPI.buildMethodCall(
        'com/gtohjs/api/RecipeSourceCatalog',
        'completeGTRegistration',
        '()V',
        ASMAPI.MethodType.STATIC
    ));
    return instructions;
}

function buildCatalogMaterialRecipes(materialLocal, recipeIndexLocal) {
    var instructions = new InsnList();
    var check = new LabelNode();
    var end = new LabelNode();

    instructions.add(new VarInsnNode(Opcodes.ALOAD, materialLocal));
    instructions.add(ASMAPI.buildMethodCall(
        'com/gtohjs/api/RecipeSourceCatalog',
        'beginMaterialRecipes',
        '(Lcom/gregtechceu/gtceu/api/data/chemical/material/Material;)Z',
        ASMAPI.MethodType.STATIC
    ));
    instructions.add(new JumpInsnNode(Opcodes.IFEQ, end));
    instructions.add(new InsnNode(Opcodes.ICONST_0));
    instructions.add(new VarInsnNode(Opcodes.ISTORE, recipeIndexLocal));
    instructions.add(check);
    instructions.add(new VarInsnNode(Opcodes.ILOAD, recipeIndexLocal));
    instructions.add(ASMAPI.buildMethodCall(
        'com/gtohjs/api/RecipeSourceCatalog',
        'materialRecipeCount',
        '()I',
        ASMAPI.MethodType.STATIC
    ));
    instructions.add(new JumpInsnNode(Opcodes.IF_ICMPGE, end));

    instructions.add(new VarInsnNode(Opcodes.ALOAD, materialLocal));
    instructions.add(new VarInsnNode(Opcodes.ILOAD, recipeIndexLocal));
    instructions.add(ASMAPI.buildMethodCall(
        'com/gtohjs/api/RecipeSourceCatalog',
        'materialRecipeType',
        '(Lcom/gregtechceu/gtceu/api/data/chemical/material/Material;I)L' + RECIPE_TYPE + ';',
        ASMAPI.MethodType.STATIC
    ));
    instructions.add(new VarInsnNode(Opcodes.ALOAD, materialLocal));
    instructions.add(new VarInsnNode(Opcodes.ILOAD, recipeIndexLocal));
    instructions.add(ASMAPI.buildMethodCall(
        'com/gtohjs/api/RecipeSourceCatalog',
        'materialRawId',
        '(Lcom/gregtechceu/gtceu/api/data/chemical/material/Material;I)Lnet/minecraft/resources/ResourceLocation;',
        ASMAPI.MethodType.STATIC
    ));
    instructions.add(new MethodInsnNode(
        Opcodes.INVOKEVIRTUAL,
        RECIPE_TYPE,
        CREATE_RECIPE_BUILDER,
        '(Lnet/minecraft/resources/ResourceLocation;)L' + RECIPE_BUILDER + ';',
        false
    ));
    instructions.add(new InsnNode(Opcodes.DUP));
    instructions.add(new VarInsnNode(Opcodes.ALOAD, materialLocal));
    instructions.add(new VarInsnNode(Opcodes.ILOAD, recipeIndexLocal));
    instructions.add(ASMAPI.buildMethodCall(
        'com/gtohjs/api/RecipeSourceCatalog',
        'configureMaterialRecipe',
        '(L' + RECIPE_BUILDER + ';Lcom/gregtechceu/gtceu/api/data/chemical/material/Material;I)V',
        ASMAPI.MethodType.STATIC
    ));
    instructions.add(new MethodInsnNode(
        Opcodes.INVOKEVIRTUAL,
        RECIPE_BUILDER,
        'save',
        '()Lcom/gregtechceu/gtceu/api/recipe/GTRecipeDefinition;',
        false
    ));
    instructions.add(new VarInsnNode(Opcodes.ALOAD, materialLocal));
    instructions.add(new InsnNode(Opcodes.SWAP));
    instructions.add(new VarInsnNode(Opcodes.ILOAD, recipeIndexLocal));
    instructions.add(ASMAPI.buildMethodCall(
        'com/gtohjs/api/RecipeSourceCatalog',
        'acceptMaterialRecipe',
        '(Lcom/gregtechceu/gtceu/api/data/chemical/material/Material;' +
            'Lcom/gregtechceu/gtceu/api/recipe/GTRecipeDefinition;I)V',
        ASMAPI.MethodType.STATIC
    ));
    instructions.add(new IincInsnNode(recipeIndexLocal, 1));
    instructions.add(new JumpInsnNode(Opcodes.GOTO, check));
    instructions.add(end);
    return instructions;
}

function buildCustomRecipes(recipeIndexLocal) {
    var instructions = buildCatalogGTRecipes(recipeIndexLocal);
    instructions.add(ASMAPI.buildMethodCall(
        'com/gtohjs/api/RecipeSourceCatalog',
        'registerCraftingRecipes',
        '()V',
        ASMAPI.MethodType.STATIC
    ));
    return instructions;
}

// Use the established Forge CoreMod path; the 0.5.6 native Mixin extension
// filters external mixins targeting GTO/GTCEu/GTMThings classes.
function appendInfiniteTowerHook(method, owner, name, withText, expectedReturns) {
    var nodes = method.instructions.toArray();
    var returns = 0;
    for (var i = 0; i < nodes.length; i++) {
        if (nodes[i].getOpcode() !== Opcodes.RETURN) continue;
        var hook = new InsnList();
        hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
        if (withText) hook.add(new VarInsnNode(Opcodes.ALOAD, 1));
        hook.add(ASMAPI.buildMethodCall(owner, name,
            '(Lcom/gtocore/common/machine/multiblock/storage/WirelessEnergySubstationMachine;' +
                (withText ? 'Ljava/util/List;' : '') + ')V', ASMAPI.MethodType.STATIC));
        method.instructions.insertBefore(nodes[i], hook);
        returns++;
    }
    if (returns !== expectedReturns) {
        throw new Error('GTOHJS infinite tower ' + method.name + ' expected ' + expectedReturns +
            ' returns, found ' + returns);
    }
    method.maxStack = Math.max(method.maxStack, 2);
    ASMAPI.log('INFO', 'GTOHJS infinite tower hook: ' + method.name + ' -> ' + name + ', returns=' + returns);
    return method;
}

function initializeCoreMod() {
    return {
        'gtohjs_auto_radiation_value': {
            'target': {
                'type': 'METHOD',
                'class': RADIATION_HATCH.replace(/\//g, '.'),
                'methodName': RADIATION_METHOD,
                'methodDesc': '()I'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var count = 0;
                for (var i = 0; i < nodes.length; i++) {
                    if (nodes[i].getOpcode() === Opcodes.IRETURN) {
                        var hook = new InsnList();
                        hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                        hook.add(ASMAPI.buildMethodCall('com/gtohjs/machine/AutomaticRadiationSupport',
                            'radioactivity', '(IL' + RADIATION_HATCH + ';)I',
                            ASMAPI.MethodType.STATIC));
                        method.instructions.insertBefore(nodes[i], hook);
                        count++;
                    }
                }
                if (count !== 1) throw new Error('Automatic radiation getter anchor mismatch: ' + count);
                method.maxStack = Math.max(method.maxStack, 2);
                ASMAPI.log('INFO', 'GTOHJS installed automatic radiation fuel/value adapter');
                return method;
            }
        },
        'gtohjs_auto_radiation_calibration': {
            'target': {
                'type': 'METHOD',
                'class': RADIOACTIVITY_TRAIT.replace(/\//g, '.'),
                'methodName': RADIATION_METHOD,
                'methodDesc': '()I'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var count = 0;
                for (var i = 0; i < nodes.length; i++) {
                    if (nodes[i].getOpcode() === Opcodes.IRETURN) {
                        var hook = new InsnList();
                        hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                        hook.add(new FieldInsnNode(Opcodes.GETFIELD,
                            RADIOACTIVITY_TRAIT, RADIATION_HATCH_SET, 'Ljava/util/Set;'));
                        hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                        hook.add(new FieldInsnNode(Opcodes.GETFIELD,
                            RADIOACTIVITY_TRAIT, 'recipeRadioactivity', 'I'));
                        hook.add(ASMAPI.buildMethodCall('com/gtohjs/machine/AutomaticRadiationSupport',
                            'calibrate', '(ILjava/util/Set;I)I', ASMAPI.MethodType.STATIC));
                        method.instructions.insertBefore(nodes[i], hook);
                        count++;
                    }
                }
                if (count !== 1) throw new Error('Automatic radiation calibration anchor mismatch: ' + count);
                method.maxStack = Math.max(method.maxStack, 4);
                ASMAPI.log('INFO', 'GTOHJS installed automatic radiation requirement adapter');
                return method;
            }
        },
        'gtohjs_auto_radiation_display': {
            'target': {
                'type': 'METHOD',
                'class': RADIATION_HATCH.replace(/\//g, '.'),
                'methodName': RADIATION_METHOD,
                'methodDesc': '(Ljava/util/List;)V'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var count = 0;
                for (var i = 0; i < nodes.length; i++) {
                    var node = nodes[i];
                    if (node.getOpcode() === Opcodes.GETFIELD
                            && node.owner === RADIATION_HATCH
                            && node.name === 'radioactivity' && node.desc === 'I') {
                        method.instructions.set(node, new MethodInsnNode(Opcodes.INVOKEVIRTUAL,
                            node.owner, RADIATION_METHOD, '()I', false));
                        count++;
                    }
                }
                if (count !== 1) throw new Error('Automatic radiation UI anchor mismatch: ' + count);
                ASMAPI.log('INFO', 'GTOHJS installed automatic radiation UI value adapter');
                return method;
            }
        },
        'gtohjs_jade_providers_before_sort': {
            'target': {
                'type': 'METHOD',
                'class': 'snownee.jade.Jade',
                'methodName': 'loadComplete',
                'methodDesc': '()V'
            },
            'transformer': function(method) {
                method.instructions.insert(ASMAPI.buildMethodCall(
                    'com/gtohjs/adaptivenet/GTOHJSJadePlugin', 'registerBeforeSort', '()V', ASMAPI.MethodType.STATIC));
                ASMAPI.log('INFO', 'GTOHJS injected Kotlin Jade provider registration before native sorting');
                return method;
            }
        },
        'gtohjs_infinite_tower_load': {
            'target': {
                'type': 'METHOD',
                'class': 'com.gtocore.common.machine.multiblock.storage.WirelessEnergySubstationMachine',
                'methodName': 'loadContainer',
                'methodDesc': '()V'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var tierReads = 0;
                for (var i = 0; i < nodes.length; i++) {
                    var node = nodes[i];
                    if (node.getOpcode() === Opcodes.INVOKEVIRTUAL &&
                        node.owner === 'com/gtocore/common/block/WirelessEnergyUnitBlock' &&
                        node.name === 'getTier' && node.desc === '()I') {
                        if (tierReads === 0) {
                            method.instructions.set(node, ASMAPI.buildMethodCall(
                                'com/gtohjs/adaptivenet/InfiniteWirelessEnergyLifecycle', 'capacityGlassTier',
                                '(Lcom/gtocore/common/block/WirelessEnergyUnitBlock;)I', ASMAPI.MethodType.STATIC));
                        }
                        tierReads++;
                    }
                }
                if (tierReads !== 2) throw new Error('GTOHJS infinite tower expected two tier reads, found ' + tierReads);
                return appendInfiniteTowerHook(method, 'com/gtohjs/adaptivenet/InfiniteWirelessEnergyLifecycle',
                    'apply', false, 4);
            }
        },
        'gtohjs_infinite_tower_invalidation': {
            'target': {
                'type': 'METHOD',
                'class': 'com.gtocore.common.machine.multiblock.storage.WirelessEnergySubstationMachine',
                'methodName': 'onStructureInvalid',
                'methodDesc': '()V'
            },
            'transformer': function(method) {
                var hook = new InsnList();
                hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                hook.add(ASMAPI.buildMethodCall('com/gtohjs/adaptivenet/InfiniteWirelessEnergyLifecycle', 'release',
                    '(Lcom/gtocore/common/machine/multiblock/storage/WirelessEnergySubstationMachine;)V',
                    ASMAPI.MethodType.STATIC));
                method.instructions.insert(hook);
                ASMAPI.log('INFO', 'GTOHJS infinite tower hook: onStructureInvalid -> release');
                return method;
            }
        },
        'gtohjs_infinite_tower_text': {
            'target': {
                'type': 'METHOD',
                'class': 'com.gtocore.common.machine.multiblock.storage.WirelessEnergySubstationMachine',
                'methodName': 'customText',
                'methodDesc': '(Ljava/util/List;)V'
            },
            'transformer': function(method) {
                return appendInfiniteTowerHook(method, 'com/gtohjs/adaptivenet/InfiniteEnergyPresentation',
                    'updateTowerText', true, 3);
            }
        },
        'gtohjs_infinite_tower_unit_count': {
            'target': {
                'type': 'METHOD',
                'class': 'com.gtocore.common.machine.multiblock.storage.WirelessEnergySubstationMachine',
                'methodName': 'lambda$customText$0',
                'methodDesc': '(Ljava/util/List;ILjava/lang/Integer;)V'
            },
            'transformer': function(method) {
                var nativeGroup = new LabelNode();
                var hook = new InsnList();
                hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                hook.add(new FieldInsnNode(Opcodes.GETFIELD,
                    'com/gtocore/common/machine/multiblock/storage/WirelessEnergySubstationMachine',
                    'wirelessEnergyUnitPositions', 'Lcom/google/common/collect/Multimap;'));
                hook.add(new VarInsnNode(Opcodes.ALOAD, 1));
                hook.add(new VarInsnNode(Opcodes.ILOAD, 2));
                hook.add(new VarInsnNode(Opcodes.ALOAD, 3));
                hook.add(ASMAPI.buildMethodCall('com/gtohjs/adaptivenet/InfiniteEnergyPresentation', 'splitUnitCount',
                    '(Lcom/gtocore/common/machine/multiblock/storage/WirelessEnergySubstationMachine;' +
                    'Lcom/google/common/collect/Multimap;Ljava/util/List;ILjava/lang/Integer;)Z',
                    ASMAPI.MethodType.STATIC));
                hook.add(new JumpInsnNode(Opcodes.IFEQ, nativeGroup));
                hook.add(new InsnNode(Opcodes.RETURN));
                hook.add(nativeGroup);
                method.instructions.insert(hook);
                method.maxStack = Math.max(method.maxStack, 5);
                ASMAPI.log('INFO', 'GTOHJS infinite tower hook: native MAX group -> splitUnitCount');
                return method;
            }
        },
        'gtohjs_infinite_tower_rate': {
            'target': {
                'type': 'METHOD',
                'class': 'com.hepdd.gtmthings.common.item.WirelessEnergyBindingToolBehavior',
                'methodName': 'getRate',
                'methodDesc': '(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)J'
            },
            'transformer': function(method) {
                var nativeRate = new LabelNode();
                var hook = new InsnList();
                hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                hook.add(new VarInsnNode(Opcodes.ALOAD, 1));
                hook.add(ASMAPI.buildMethodCall('com/gtohjs/adaptivenet/InfiniteWirelessEnergyLifecycle', 'hasInfiniteTower',
                    '(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)Z', ASMAPI.MethodType.STATIC));
                hook.add(new JumpInsnNode(Opcodes.IFEQ, nativeRate));
                hook.add(new FieldInsnNode(Opcodes.GETSTATIC, 'java/lang/Long', 'MAX_VALUE', 'J'));
                hook.add(new InsnNode(Opcodes.LRETURN));
                hook.add(nativeRate);
                method.instructions.insert(hook);
                method.maxStack = Math.max(method.maxStack, 2);
                ASMAPI.log('INFO', 'GTOHJS infinite tower hook: binding-tool rate -> Long.MAX_VALUE');
                return method;
            }
        },
        'gtohjs_after_wireless_tower_registration': {
            'target': {
                'type': 'METHOD',
                'class': 'com.gtocore.common.data.machines.MultiBlockG',
                'methodName': '<clinit>',
                'methodDesc': '()V'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var injected = 0;
                for (var i = 0; i < nodes.length; i++) {
                    if (nodes[i].getOpcode() === Opcodes.RETURN) {
                        method.instructions.insertBefore(nodes[i], ASMAPI.buildMethodCall(
                            'com/gtohjs/adaptivenet/AdaptiveTowerStructure',
                            'install',
                            '()V',
                            ASMAPI.MethodType.STATIC
                        ));
                        injected++;
                    }
                }
                if (injected === 0) {
                    throw new Error('GTOHJS could not find MultiBlockG registration return');
                }
                return method;
            }
        },
        'gtohjs_universal_steam_factory_display_modes': {
            'target': {
                'type': 'METHOD',
                'class': BASE_STEAM.replace(/\//g, '.'),
                'methodName': 'addDisplayText',
                'methodDesc': '(Ljava/util/List;)V'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var injected = 0;
                for (var i = 0; i < nodes.length; i++) {
                    if (nodes[i].getOpcode() === Opcodes.RETURN) {
                        var hook = new InsnList();
                        hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                        hook.add(new VarInsnNode(Opcodes.ALOAD, 1));
                        hook.add(ASMAPI.buildMethodCall(
                            'com/gtohjs/machine/UniversalSteamFactoryModeSupport',
                            'appendDisplayText',
                            '(L' + BASE_STEAM + ';' +
                                'Ljava/util/List;)V',
                            ASMAPI.MethodType.STATIC
                        ));
                        method.instructions.insertBefore(nodes[i], hook);
                        injected++;
                    }
                }
                if (injected === 0) {
                    throw new Error('GTOHJS could not find RETURN in BaseSteamMultiblockMachine.addDisplayText');
                }
                if (method.maxStack < 2) {
                    method.maxStack = 2;
                }
                ASMAPI.log('INFO', 'GTOHJS injected universal-steam recipe-mode display');
                return method;
            }
        },
        'gtohjs_universal_steam_factory_mv_recipe_limit': {
            'target': {
                'type': 'METHOD',
                'class': BASE_STEAM.replace(/\//g, '.'),
                'methodName': 'getRealRecipe',
                'methodDesc': '(Lcom/gregtechceu/gtceu/api/recipe/handler/RecipeHandlerUnit;' +
                    'Lcom/gregtechceu/gtceu/api/recipe/GTRecipe;)' +
                    'Lcom/gregtechceu/gtceu/api/recipe/GTRecipe;'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                if (nodes.length === 0) {
                    throw new Error('GTOHJS found an empty BaseSteamMultiblockMachine.getRealRecipe');
                }

                var accepted = new LabelNode();
                var hook = new InsnList();
                hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                hook.add(new VarInsnNode(Opcodes.ALOAD, 2));
                hook.add(ASMAPI.buildMethodCall(
                    'com/gtohjs/machine/UniversalSteamFactoryModeSupport',
                    'isRecipeWithinMvLimit',
                    '(L' + BASE_STEAM + ';' +
                        'Lcom/gregtechceu/gtceu/api/recipe/GTRecipe;)Z',
                    ASMAPI.MethodType.STATIC
                ));
                hook.add(new JumpInsnNode(Opcodes.IFNE, accepted));
                hook.add(new InsnNode(Opcodes.ACONST_NULL));
                hook.add(new InsnNode(Opcodes.ARETURN));
                hook.add(accepted);
                method.instructions.insertBefore(nodes[0], hook);

                var durationLocks = 0;
                for (var i = 0; i < nodes.length; i++) {
                    if (nodes[i].getOpcode() === Opcodes.ARETURN) {
                        var durationHook = new InsnList();
                        durationHook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                        durationHook.add(new InsnNode(Opcodes.SWAP));
                        durationHook.add(ASMAPI.buildMethodCall(
                            'com/gtohjs/machine/UniversalSteamFactoryModeSupport',
                            'lockRecipeDuration',
                            '(L' + BASE_STEAM + ';' +
                                'Lcom/gregtechceu/gtceu/api/recipe/GTRecipe;)' +
                                'Lcom/gregtechceu/gtceu/api/recipe/GTRecipe;',
                            ASMAPI.MethodType.STATIC
                        ));
                        method.instructions.insertBefore(nodes[i], durationHook);
                        durationLocks++;
                    }
                }
                if (durationLocks === 0) {
                    throw new Error('GTOHJS could not find ARETURN in BaseSteamMultiblockMachine.getRealRecipe');
                }
                if (method.maxStack < 2) {
                    method.maxStack = 2;
                }
                ASMAPI.log('INFO', 'GTOHJS injected universal-steam MV recipe limit and 1t duration lock');
                return method;
            }
        },
        'gtohjs_after_gto_recipe_types_clinit': {
            'target': {
                'type': 'METHOD',
                'class': 'com.gtocore.common.data.GTORecipeTypes',
                'methodName': '<clinit>',
                'methodDesc': '()V'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var injected = 0;

                for (var i = 0; i < nodes.length; i++) {
                    if (nodes[i].getOpcode() === Opcodes.RETURN) {
                        method.instructions.insertBefore(nodes[i], ASMAPI.buildMethodCall(
                            'com/gtohjs/bootstrap/GTOHJSRegistration',
                            'recipeTypes',
                            '()V',
                            ASMAPI.MethodType.STATIC
                        ));
                        injected++;
                    }
                }

                if (injected === 0) {
                    throw new Error('GTOHJS could not find RETURN in GTORecipeTypes.<clinit>()V');
                }

                ASMAPI.log('INFO', 'GTOHJS injected recipe-type registration into ' +
                    injected + ' GTORecipeTypes.<clinit> return path(s)');
                return method;
            }
        },
        'gtohjs_advanced_generator_array_settings': {
            'target': {
                'type': 'METHOD',
                'class': GENERATOR_ARRAY,
                'methodName': '<init>',
                'methodDesc': '(Lcom/gregtechceu/gtceu/api/blockentity/MetaMachineBlockEntity;)V'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var limits = 0;
                var ports = 0;
                for (var i = 0; i < nodes.length; i++) {
                    var node = nodes[i];
                    var limit = matchGeneratorArrayRuleValue(node, 'GENERATOR_ARRAY_LIMIT', INT_RULE, '()I');
                    if (limit !== null) {
                        method.instructions.insertBefore(node, new VarInsnNode(Opcodes.ALOAD, 1));
                        method.instructions.insert(limit, ASMAPI.buildMethodCall(
                            'com/gtohjs/machine/AdvancedGeneratorArraySupport',
                            'resolveLimit',
                            '(Lcom/gregtechceu/gtceu/api/blockentity/MetaMachineBlockEntity;I)I',
                            ASMAPI.MethodType.STATIC
                        ));
                        limits++;
                    }
                    if (node.getOpcode() === Opcodes.GETSTATIC &&
                        node.owner === GENERATOR_ARRAY_PORT_KIND &&
                        node.name === 'GENERATOR_ARRAY' && node.desc === 'L' + GENERATOR_ARRAY_PORT_KIND + ';') {
                        method.instructions.insertBefore(node, new VarInsnNode(Opcodes.ALOAD, 0));
                        method.instructions.insert(node, ASMAPI.buildMethodCall(
                            'com/gtohjs/machine/AdvancedGeneratorArraySupport',
                            'resolvePortKind',
                            '(Lcom/gregtechceu/gtceu/api/machine/MetaMachine;L' + GENERATOR_ARRAY_PORT_KIND +
                                ';)L' + GENERATOR_ARRAY_PORT_KIND + ';',
                            ASMAPI.MethodType.STATIC
                        ));
                        ports++;
                    }
                }
                if (limits !== 1 || ports !== 1) {
                    throw new Error('GTOHJS expected one dev33 generator array limit and port, found ' +
                        limits + ' and ' + ports);
                }
                method.maxStack += 1;
                ASMAPI.log('INFO', 'GTOHJS injected advanced generator array storage and port settings');
                return method;
            }
        },
        'gtohjs_advanced_generator_array_fixed_multiplier': {
            'target': {
                'type': 'METHOD',
                'class': GENERATOR_ARRAY,
                'methodName': 'getRealRecipe',
                'methodDesc': '(Lcom/gregtechceu/gtceu/api/recipe/handler/RecipeHandlerUnit;Lcom/gregtechceu/gtceu/api/recipe/GTRecipe;)Lcom/gregtechceu/gtceu/api/recipe/GTRecipe;'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var matched = 0;
                for (var i = 0; i < nodes.length; i++) {
                    var node = nodes[i];
                    var multiply = matchGeneratorArrayRuleValue(node, 'GENERATOR_ARRAY_MULTIPLY', DOUBLE_RULE, '()D');
                    if (multiply !== null) {
                        method.instructions.insertBefore(node, new VarInsnNode(Opcodes.ALOAD, 0));
                        method.instructions.insert(multiply, ASMAPI.buildMethodCall(
                            'com/gtohjs/machine/AdvancedGeneratorArraySupport',
                            'resolveMultiplier',
                            '(Lcom/gregtechceu/gtceu/api/machine/MetaMachine;D)D',
                            ASMAPI.MethodType.STATIC
                        ));
                        matched++;
                    }
                }
                if (matched !== 1) {
                    throw new Error('GTOHJS expected one dev33 generator array multiplier, found ' + matched);
                }
                method.maxStack += 1;
                ASMAPI.log('INFO', 'GTOHJS injected the advanced generator array fixed 2x multiplier');
                return method;
            }
        },
        'gtohjs_after_gto_machines_clinit': {
            'target': {
                'type': 'METHOD',
                'class': 'com.gtocore.common.data.GTOMachines',
                'methodName': '<clinit>',
                'methodDesc': '()V'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var injected = 0;

                for (var i = 0; i < nodes.length; i++) {
                    if (nodes[i].getOpcode() === Opcodes.RETURN) {
                        method.instructions.insertBefore(nodes[i], ASMAPI.buildMethodCall(
                            'com/gtohjs/bootstrap/GTOHJSRegistration',
                            'machines',
                            '()V',
                            ASMAPI.MethodType.STATIC
                        ));
                        injected++;
                    }
                }

                if (injected === 0) {
                    throw new Error('GTOHJS could not find RETURN in GTOMachines.<clinit>()V');
                }

                ASMAPI.log('INFO', 'GTOHJS injected machine registration into ' +
                    injected + ' GTOMachines.<clinit> return path(s)');
                return method;
            }
        },
        'gtohjs_after_gto_ae_machines_clinit': {
            'target': {
                'type': 'METHOD',
                'class': 'com.gtocore.common.data.machines.GTAEMachines',
                'methodName': '<clinit>',
                'methodDesc': '()V'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var injected = 0;

                for (var i = 0; i < nodes.length; i++) {
                    if (nodes[i].getOpcode() === Opcodes.RETURN) {
                        method.instructions.insertBefore(nodes[i], ASMAPI.buildMethodCall(
                            'com/gtohjs/bootstrap/GTOHJSRegistration',
                            'aeMachines',
                            '()V',
                            ASMAPI.MethodType.STATIC
                        ));
                        injected++;
                    }
                }

                if (injected === 0) {
                    throw new Error('GTOHJS could not find RETURN in GTAEMachines.<clinit>()V');
                }

                ASMAPI.log('INFO', 'GTOHJS injected ME input assembly and super pattern buffer registration into ' +
                    injected + ' GTAEMachines.<clinit> return path(s)');
                return method;
            }
        },
        'gtohjs_inside_gto_material_process_ingot': {
            'target': {
                'type': 'METHOD',
                'class': MATERIAL_RECIPE_HANDLER,
                'methodName': PROCESS_INGOT,
                'methodDesc': '(Lcom/gregtechceu/gtceu/api/data/chemical/material/Material;)V'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                if (nodes.length === 0) {
                    throw new Error('GTOHJS found an empty GTOMaterialRecipeHandler.processIngot()V');
                }
                var injected = 0;
                for (var i = 0; i < nodes.length; i++) {
                    if (nodes[i].getOpcode() === Opcodes.INVOKESTATIC &&
                        nodes[i].owner === 'com/gtohjs/api/RecipeSourceCatalog' &&
                        nodes[i].name === 'beginMaterialRecipes') {
                        injected++;
                    }
                }
                if (injected !== 0) {
                    throw new Error('GTOHJS found an existing bulk cluster injection in processIngot()V');
                }
                var materialRecipeIndexLocal = method.maxLocals;
                method.maxLocals += 1;
                method.instructions.insertBefore(nodes[0],
                    buildCatalogMaterialRecipes(0, materialRecipeIndexLocal));
                if (method.maxStack < 6) {
                    method.maxStack = 6;
                }
                ASMAPI.log('INFO', 'GTOHJS injected bulk cluster recipe generation into ' +
                    'GTOMaterialRecipeHandler.processIngot(Material)');
                return method;
            }
        },
        'gtohjs_after_recipe_filter_init': {
            'target': {
                'type': 'METHOD',
                'class': 'com.gtocore.data.Data',
                'methodName': 'commonInit',
                'methodDesc': '()V'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var injected = 0;
                var finalized = 0;
                var recipeIndexLocal = method.maxLocals;
                method.maxLocals += 1;

                for (var i = 0; i < nodes.length; i++) {
                    var node = nodes[i];
                    if (node.getOpcode() === Opcodes.INVOKESTATIC &&
                        node.owner === 'com/gtocore/data/recipe/RecipeFilter' &&
                        node.name === 'init' &&
                        node.desc === '()V') {
                        method.instructions.insert(node, buildCustomRecipes(recipeIndexLocal));
                        injected++;
                    }
                    if (node.getOpcode() === Opcodes.INVOKESTATIC &&
                        node.owner === RECIPE_BUILDER &&
                        node.name === FINISH_RECIPES &&
                        node.desc === '()V') {
                        method.instructions.insertBefore(node,
                            buildCatalogGTRecipes(recipeIndexLocal, 'beginLateGTRegistration'));
                        var validations = new InsnList();
                        validations.add(ASMAPI.buildMethodCall(
                            'com/gtohjs/api/RecipeSourceCatalog',
                            'validateGTFinalized',
                            '()V',
                            ASMAPI.MethodType.STATIC
                        ));
                        validations.add(ASMAPI.buildMethodCall(
                            'com/gtohjs/api/RecipeSourceCatalog',
                            'validateMaterialFinalized',
                            '()V',
                            ASMAPI.MethodType.STATIC
                        ));
                        method.instructions.insert(node, validations);
                        finalized++;
                    }
                }

                if (injected !== 1) {
                    throw new Error('GTOHJS expected one RecipeFilter.init() call, found ' + injected);
                }
                if (finalized !== 1) {
                    throw new Error('GTOHJS expected one RecipeBuilder.finish() call, found ' + finalized);
                }

                if (method.maxStack < 4) {
                    method.maxStack = 4;
                }
                ASMAPI.log('INFO', 'GTOHJS injected method-mode GT/crafting recipe catalog after RecipeFilter.init() ' +
                    'and catalog validation after RecipeBuilder.finish()');
                return method;
            }
        },
        'gtohjs_simple_space_station_handler_guard': {
            'target': {
                'type': 'METHOD',
                'class': SIMPLE_SPACE_STATION.replace(/\//g, '.'),
                'methodName': 'addHandlerList',
                'methodDesc': '(Lcom/gregtechceu/gtceu/api/recipe/handler/RecipeHandlerUnit;)V'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var waterHatchCheck = null;
                for (var i = 0; i < nodes.length; i++) {
                    var node = nodes[i];
                    if (node.getOpcode() === Opcodes.GETFIELD && node.owner === SIMPLE_SPACE_STATION &&
                        node.name === DISTILLED_WATER_HATCHES && node.desc === 'Ljava/util/Set;') {
                        var next = node.getNext();
                        if (next !== null && next.getOpcode() === Opcodes.IFNULL) {
                            if (waterHatchCheck !== null) {
                                throw new Error('GTOHJS found multiple simple space station water hatch checks');
                            }
                            waterHatchCheck = next;
                        }
                    }
                }
                if (waterHatchCheck === null) {
                    throw new Error('GTOHJS could not locate the simple space station water hatch check');
                }

                // Units without a part have no hatch position. Let the native
                // registration path handle them, including its NO_DATA filter.
                var guard = new InsnList();
                guard.add(new VarInsnNode(Opcodes.ALOAD, 1));
                guard.add(ASMAPI.buildMethodCall(
                    'com/gtohjs/machine/SimpleSpaceStationHandlerSupport',
                    'hasPart',
                    '(Lcom/gregtechceu/gtceu/api/recipe/handler/RecipeHandlerUnit;)Z',
                    ASMAPI.MethodType.STATIC
                ));
                guard.add(new JumpInsnNode(Opcodes.IFEQ, waterHatchCheck.label));
                method.instructions.insert(waterHatchCheck, guard);
                ASMAPI.log('INFO', 'GTOHJS guarded simple space station recipe handlers without a part');
                return method;
            }
        },
        'gtohjs_super_pattern_proxy_output': {
            'target': {
                'type': 'METHOD',
                'class': ME_PATTERN_PROXY.replace(/\//g, '.'),
                'methodName': 'getRecipeHandlers',
                'methodDesc': '()Ljava/util/List;'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var returns = 0;
                for (var i = 0; i < nodes.length; i++) {
                    if (nodes[i].getOpcode() === Opcodes.ARETURN) {
                        // The native list is already on the stack. Retain its
                        // isolated input slots and append the shared output view.
                        var hook = new InsnList();
                        hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                        hook.add(ASMAPI.buildMethodCall(
                            'com/gtohjs/machine/MEPatternBufferProxyOutput',
                            'appendOutput',
                            '(Ljava/util/List;L' + ME_PATTERN_PROXY + ';)Ljava/util/List;',
                            ASMAPI.MethodType.STATIC
                        ));
                        method.instructions.insertBefore(nodes[i], hook);
                        returns++;
                    }
                }
                if (returns !== 1) {
                    throw new Error('GTOHJS expected one pattern proxy handler return, found ' + returns);
                }
                method.maxStack = Math.max(method.maxStack, 2);
                ASMAPI.log('INFO', 'GTOHJS enabled shared ME super pattern proxy item/fluid output');
                return method;
            }
        }
    };
}
