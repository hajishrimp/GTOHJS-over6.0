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
var TryCatchBlockNode = Java.type('org.objectweb.asm.tree.TryCatchBlockNode');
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

function appendRestoreRecipeDuration(instructions, durationGuardLocal) {
    instructions.add(new VarInsnNode(Opcodes.ALOAD, durationGuardLocal));
    instructions.add(ASMAPI.buildMethodCall(
        'com/gtohjs/api/RecipeSourceCatalog',
        'restoreGTDurationRule',
        '(L' + RECIPE_TYPE + ';)V',
        ASMAPI.MethodType.STATIC
    ));
}

function buildCatalogGTRecipes(recipeIndexLocal, beginMethod, method) {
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
    // Deferred copies may already carry a scaled native duration. Keep the
    // type's setting scoped to this save, including when native save throws.
    if (method) {
        var durationGuardLocal = method.maxLocals++;
        var saveStart = new LabelNode();
        var saveEnd = new LabelNode();
        var restoreOnError = new LabelNode();
        var saved = new LabelNode();
        instructions.add(new VarInsnNode(Opcodes.ILOAD, recipeIndexLocal));
        instructions.add(ASMAPI.buildMethodCall(
            'com/gtohjs/api/RecipeSourceCatalog',
            'preserveFinalGTDuration',
            '(I)L' + RECIPE_TYPE + ';',
            ASMAPI.MethodType.STATIC
        ));
        instructions.add(new VarInsnNode(Opcodes.ASTORE, durationGuardLocal));
        instructions.add(saveStart);
    }
    instructions.add(new MethodInsnNode(
        Opcodes.INVOKEVIRTUAL,
        RECIPE_BUILDER,
        'save',
        '()Lcom/gregtechceu/gtceu/api/recipe/GTRecipeDefinition;',
        false
    ));
    if (method) {
        instructions.add(saveEnd);
        appendRestoreRecipeDuration(instructions, durationGuardLocal);
        instructions.add(new JumpInsnNode(Opcodes.GOTO, saved));
        instructions.add(restoreOnError);
        appendRestoreRecipeDuration(instructions, durationGuardLocal);
        instructions.add(new InsnNode(Opcodes.ATHROW));
        instructions.add(saved);
        method.tryCatchBlocks.add(0, new TryCatchBlockNode(saveStart, saveEnd, restoreOnError, null));
    }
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

var WIRELESS_TOWER = 'com.gtocore.\u3164\u08f2\u08f9\u08e9';
var TOWER_STRUCTURE_METHOD = '\u3164\u08f5\u08f0\u08ed';
var TOWER_PREDICATE = 'Lcom/gregtechceu/gtceu/api/pattern/TraceabilityPredicate;';
var TOWER_STRUCTURE_SUPPORT = 'com/gtohjs/adaptivenet/AdaptiveTowerStructure';
var TOWER_BLOCKS = 'com/gtocore/common/data/GTOBlocks';
var TOWER_ENERGY_SUPPORT = 'com/gtohjs/adaptivenet/InfiniteWirelessEnergyLifecycle';
var TOWER_REGISTRATION = 'Lcom/gtocore/\u3164\u08f2\u08f9\u08e9$\u3164\u08f7\u08ea\u08e9;';
var PROVIDER_REGISTRY = 'com/gtolib/\u3164\u08f1\u08ea\u08ef';
var NATIVE_STORAGE_UNIT = 'com.gtocore.\u3164\u08e9\u08f5\u08ee';
var STORAGE_SNAPSHOT = 'Lcom/gtocore/\u3164\u08e9\u08f5\u08ee$\u3164\u08eb\u08ea\u08eb;';
var REGISTER_PROVIDER = '\u3164\u08f5\u08e5\u08e6';
var TOWER_LIFECYCLE = '\u3164\u08f5\u08f0\u08ed';
var MACHINE = 'Lcom/gregtechceu/gtceu/api/machine/MetaMachine;';
var MULTIBLOCK_CONTROLLER = 'Lcom/gregtechceu/gtceu/api/machine/multiblock/MultiblockControllerMachine;';
var BLOCK_POS = 'Lnet/minecraft/core/BlockPos;';
var BIG_INTEGER = 'Ljava/math/BigInteger;';

function isTowerFrameField(node) {
    return node !== null && node.getOpcode() === Opcodes.GETSTATIC &&
        node.owner === TOWER_BLOCKS && node.name === 'WIRELESS_ENERGY_TOWER_FRAME' &&
        node.desc === 'Lcom/gto/registrate/util/entry/BlockEntry;';
}

function adjacentTowerInstruction(node, direction, distance) {
    for (var i = 0; i < distance && node !== null; i++) {
        do {
            node = direction > 0 ? node.getNext() : node.getPrevious();
        } while (node !== null && node.getOpcode() < 0);
    }
    return node;
}

function extendTowerFrameChecks(method, expectedChecks) {
    var nodes = method.instructions.toArray();
    var checks = 0;
    for (var i = 0; i < nodes.length; i++) {
        var field = nodes[i];
        if (!isTowerFrameField(field)) continue;
        var getter = adjacentTowerInstruction(field, 1, 1);
        var compare = adjacentTowerInstruction(getter, 1, 1);
        if (getter === null || getter.getOpcode() !== Opcodes.INVOKEVIRTUAL ||
            getter.owner !== 'com/gto/registrate/util/entry/BlockEntry' ||
            getter.name !== 'get' || getter.desc !== '()Ljava/lang/Object;' ||
            compare === null ||
            (compare.getOpcode() !== Opcodes.IF_ACMPEQ && compare.getOpcode() !== Opcodes.IF_ACMPNE)) {
            throw new Error('Unexpected dev33 wireless tower frame comparison');
        }
        var opcode = compare.getOpcode() === Opcodes.IF_ACMPEQ ? Opcodes.IFNE : Opcodes.IFEQ;
        method.instructions.remove(field);
        method.instructions.set(getter, ASMAPI.buildMethodCall(
            TOWER_STRUCTURE_SUPPORT, 'isTowerFrame', '(Lnet/minecraft/world/level/block/Block;)Z',
            ASMAPI.MethodType.STATIC));
        compare.setOpcode(opcode);
        checks++;
    }
    if (checks !== expectedChecks) {
        throw new Error('GTOHJS expected ' + expectedChecks + ' dev33 tower frame comparisons, found ' + checks);
    }
    return method;
}

function extendNativeFusionStructure(owner, factory, casingOwner) {
    var predicate = 'Lcom/gregtechceu/gtceu/api/pattern/TraceabilityPredicate;';
    var block = 'Lnet/minecraft/world/level/block/Block;';
    return {
        'target': {
            'type': 'METHOD',
            'class': owner,
            'methodName': factory,
            'methodDesc': '(Ljava/lang/Integer;Lcom/gregtechceu/gtceu/api/machine/MultiblockMachineDefinition;)' +
                'Lcom/gregtechceu/gtceu/api/machine/multiblockpro/Structure;'
        },
        'transformer': function(method) {
            var nodes = method.instructions.toArray();
            var casingPredicate = null;
            for (var i = 0; i < nodes.length; i++) {
                var node = nodes[i];
                if (node.getOpcode() !== Opcodes.INVOKESTATIC || node.owner !== casingOwner ||
                    node.name !== 'getCasingState' || node.desc !== '(I)' + block) continue;
                var store = node.getNext();
                var blocks = store.getNext();
                if (casingPredicate !== null || store.getOpcode() !== Opcodes.AASTORE ||
                    blocks.getOpcode() !== Opcodes.INVOKESTATIC ||
                    blocks.owner !== 'com/gregtechceu/gtceu/api/pattern/Predicates' ||
                    blocks.name !== 'blocks' || blocks.desc !== '([' + block + ')' + predicate) {
                    throw new Error('GTOHJS found an unexpected native fusion casing predicate in ' + owner);
                }
                casingPredicate = blocks;
            }
            if (casingPredicate === null) throw new Error('GTOHJS could not locate the native fusion casing in ' + owner);

            // G, E, C, O and I all reuse this casing predicate and its single shared hatch limit.
            method.instructions.insert(casingPredicate, ASMAPI.buildMethodCall(
                'com/gtohjs/machine/FusionParallelSupport', 'withParallelHatch',
                '(' + predicate + ')' + predicate, ASMAPI.MethodType.STATIC));
            return method;
        }
    };
}

function initializeCoreMod() {
    return {
        'gtohjs_native_gtm_fusion_parallel': extendNativeFusionStructure(
            'com.gregtechceu.gtceu.common.data.machines.GTMultiMachines', 'lambda$static$32',
            'com/gregtechceu/gtceu/common/machine/multiblock/electric/FusionReactorMachine'),
        'gtohjs_native_core_fusion_parallel': extendNativeFusionStructure(
            'com.gtocore.common.data.machines.MultiBlockD', 'lambda$static$35',
            'com/gtocore/common/block/FusionCasings'),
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
        'gtohjs_infinite_tower_limits': {
            'target': {
                'type': 'METHOD',
                'class': WIRELESS_TOWER,
                'methodName': '\u3164\u08f7\u08fc\u08fb',
                'methodDesc': '()V'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var towerOwner = WIRELESS_TOWER.replace(/\./g, '/');
                var tiers = 0;
                var rates = 0;
                for (var i = 0; i < nodes.length; i++) {
                    var node = nodes[i];
                    if (node.getOpcode() !== Opcodes.PUTFIELD || node.owner !== towerOwner) continue;
                    var hookName = null;
                    if (node.name === '\u3164\u08ef\u08e8\u08f0' && node.desc === 'I') {
                        hookName = 'resolveTier';
                        tiers++;
                    } else if (node.name === '\u3164\u08e9\u08f9\u08fa' && node.desc === 'J') {
                        hookName = 'resolveThroughput';
                        rates++;
                    }
                    if (hookName === null) continue;
                    method.instructions.insertBefore(node, new VarInsnNode(Opcodes.ALOAD, 0));
                    method.instructions.insertBefore(node, ASMAPI.buildMethodCall(TOWER_ENERGY_SUPPORT, hookName,
                        '(' + node.desc + MULTIBLOCK_CONTROLLER + ')' + node.desc, ASMAPI.MethodType.STATIC));
                }
                if (tiers !== 1 || rates !== 1) {
                    throw new Error('GTOHJS expected one tower tier and throughput write, found ' + tiers + ' and ' + rates);
                }
                method.maxStack += 1;
                return method;
            }
        },
        'gtohjs_infinite_tower_provider': {
            'target': {
                'type': 'METHOD',
                'class': WIRELESS_TOWER,
                'methodName': TOWER_LIFECYCLE,
                'methodDesc': '(' + TOWER_REGISTRATION + ')V'
            },
            'transformer': function(method) {
                var descriptor = '(' + MACHINE + 'Ljava/util/List;IJ)V';
                var nodes = method.instructions.toArray();
                var found = 0;
                for (var i = 0; i < nodes.length; i++) {
                    var node = nodes[i];
                    if (node.getOpcode() === Opcodes.INVOKESTATIC && node.owner === PROVIDER_REGISTRY &&
                            node.name === REGISTER_PROVIDER && node.desc === descriptor) {
                        method.instructions.set(node, ASMAPI.buildMethodCall(TOWER_ENERGY_SUPPORT,
                            'register', descriptor, ASMAPI.MethodType.STATIC));
                        found++;
                    }
                }
                if (found !== 1) throw new Error('GTOHJS expected one native tower provider registration, found ' + found);
                return method;
            }
        },
        'gtohjs_infinite_tower_removal': {
            'target': {
                'type': 'METHOD',
                'class': WIRELESS_TOWER,
                'methodName': TOWER_LIFECYCLE,
                'methodDesc': '(Lnet/minecraft/server/level/ServerLevel;' + BLOCK_POS + ')V'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var found = 0;
                for (var i = 0; i < nodes.length; i++) {
                    var node = nodes[i];
                    if (node.getOpcode() === Opcodes.INVOKEINTERFACE && node.owner === 'com/google/common/collect/Multimap' &&
                            node.name === 'containsValue' && node.desc === '(Ljava/lang/Object;)Z') {
                        method.instructions.insertBefore(node, new VarInsnNode(Opcodes.ALOAD, 0));
                        method.instructions.set(node, ASMAPI.buildMethodCall(TOWER_ENERGY_SUPPORT,
                            'containsStorageUnit', '(Lcom/google/common/collect/Multimap;' + BLOCK_POS + MACHINE + ')Z',
                            ASMAPI.MethodType.STATIC));
                        found++;
                    }
                }
                if (found !== 1) throw new Error('GTOHJS expected one native tower position check, found ' + found);
                method.maxStack += 1;
                return method;
            }
        },
        'gtohjs_infinite_tower_release': {
            'target': {
                'type': 'METHOD',
                'class': NATIVE_STORAGE_UNIT,
                'methodName': TOWER_LIFECYCLE,
                'methodDesc': '(' + MACHINE + STORAGE_SNAPSHOT + BLOCK_POS + ')V'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var found = 0;
                for (var i = 0; i < nodes.length; i++) {
                    var node = nodes[i];
                    // The preferred native unit has already been handled here.
                    if (node.getOpcode() === Opcodes.INVOKESTATIC && node.owner === 'java/lang/Math' &&
                            node.name === 'min' && node.desc === '(II)I') {
                        var hook = new InsnList();
                        hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                        hook.add(new VarInsnNode(Opcodes.ALOAD, 2));
                        hook.add(new VarInsnNode(Opcodes.ALOAD, 5));
                        hook.add(ASMAPI.buildMethodCall(TOWER_ENERGY_SUPPORT, 'storeCharge',
                            '(' + MACHINE + BLOCK_POS + BIG_INTEGER + ')' + BIG_INTEGER, ASMAPI.MethodType.STATIC));
                        hook.add(new VarInsnNode(Opcodes.ASTORE, 5));
                        method.instructions.insertBefore(node, hook);
                        found++;
                    }
                }
                if (found !== 1) throw new Error('GTOHJS expected one start of native tower unit release, found ' + found);
                method.maxStack += 3;
                return method;
            }
        },
        'gtohjs_infinite_tower_display': {
            'target': {
                'type': 'METHOD',
                'class': WIRELESS_TOWER,
                'methodName': '\u3164\u08e8\u08fd\u08fd',
                'methodDesc': '()Lcom/gregtechceu/gtceu/uipro/UIElement;'
            },
            'transformer': function(method) {
                var supplier = 'Ljava/util/function/Supplier;';
                var panelOwner = 'com/gregtechceu/gtceu/uiwidgets/multiblock/MultiblockPage';
                var towerOwner = WIRELESS_TOWER.replace(/\./g, '/');
                var nodes = method.instructions.toArray();
                var found = 0;
                for (var i = 0; i < nodes.length; i++) {
                    var node = nodes[i];
                    var distance = 0;
                    var label = null;
                    var hookName = null;
                    if (node.getOpcode() === Opcodes.INVOKESTATIC && node.owner === panelOwner &&
                            node.name === 'cachedRef' &&
                            node.desc === '(' + supplier + 'Ljava/util/function/Function;)' + supplier) {
                        distance = 4;
                        label = '\u3164\u08e3\u08f0\u08f4';
                        hookName = 'decorateCapacity';
                    } else if (node.getOpcode() === Opcodes.INVOKESTATIC && node.owner === panelOwner &&
                            node.name === 'cached' &&
                            node.desc === '(Ljava/util/function/LongSupplier;Ljava/util/function/LongFunction;)' + supplier) {
                        distance = 5;
                        label = '\u3164\u08f3\u08ea\u08fc';
                        hookName = 'decorateThroughput';
                    } else if (node.getOpcode() === Opcodes.INVOKEDYNAMIC && node.name === 'get' &&
                            node.desc === '(L' + towerOwner + ';)' + supplier) {
                        distance = 2;
                        label = '\u3164\u08ed\u08fb\u08ef';
                        hookName = 'decorateStorageUnits';
                    }
                    if (hookName === null) continue;
                    var field = adjacentTowerInstruction(node, -1, distance);
                    if (field === null || field.getOpcode() !== Opcodes.GETSTATIC || field.owner !== towerOwner ||
                            field.name !== label || field.desc !== 'Lnet/minecraft/network/chat/Component;') continue;
                    var hook = new InsnList();
                    hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                    hook.add(ASMAPI.buildMethodCall('com/gtohjs/adaptivenet/InfiniteEnergyPresentation', hookName,
                        '(' + supplier + MULTIBLOCK_CONTROLLER + ')' + supplier, ASMAPI.MethodType.STATIC));
                    method.instructions.insert(node, hook);
                    found++;
                }
                if (found !== 3) throw new Error('GTOHJS expected three native tower status lines, found ' + found);
                method.maxStack += 1;
                return method;
            }
        },
        'gtohjs_wireless_tower_structure': {
            'target': {
                'type': 'METHOD',
                'class': WIRELESS_TOWER,
                'methodName': TOWER_STRUCTURE_METHOD,
                'methodDesc': '(Lcom/gregtechceu/gtceu/api/machine/MultiblockMachineDefinition;)' +
                    'Lcom/gregtechceu/gtceu/api/machine/multiblockpro/Structure;'
            },
            'transformer': function(method) {
                var nodes = method.instructions.toArray();
                var frames = 0;
                var units = 0;
                for (var i = 0; i < nodes.length; i++) {
                    var node = nodes[i];
                    if (node.getOpcode() !== Opcodes.INVOKESTATIC) continue;
                    if (node.owner === 'com/gregtechceu/gtceu/api/pattern/Predicates' &&
                        node.name === 'blocks' && node.desc === '([Lnet/minecraft/world/level/block/Block;)' + TOWER_PREDICATE &&
                        isTowerFrameField(adjacentTowerInstruction(node, -1, 4))) {
                        method.instructions.insert(node, ASMAPI.buildMethodCall(
                            TOWER_STRUCTURE_SUPPORT, 'withTerminal',
                            '(' + TOWER_PREDICATE + ')' + TOWER_PREDICATE, ASMAPI.MethodType.STATIC));
                        frames++;
                    }
                    if (node.owner === 'com/gtocore/api/pattern/GTOPredicates' &&
                        node.name === 'wirelessEnergyUnit' && node.desc === '()' + TOWER_PREDICATE) {
                        method.instructions.insert(node, ASMAPI.buildMethodCall(
                            TOWER_STRUCTURE_SUPPORT, 'withInfiniteUnit',
                            '(' + TOWER_PREDICATE + ')' + TOWER_PREDICATE, ASMAPI.MethodType.STATIC));
                        units++;
                    }
                }
                if (frames !== 1 || units !== 1) {
                    throw new Error('GTOHJS expected one dev33 tower frame and one storage predicate, found ' +
                        frames + ' and ' + units);
                }
                return method;
            }
        },
        'gtohjs_wireless_tower_shell_measurement': {
            'target': {
                'type': 'METHOD',
                'class': WIRELESS_TOWER,
                'methodName': TOWER_STRUCTURE_METHOD,
                'methodDesc': '(Lnet/minecraft/world/level/block/state/BlockState;)Z'
            },
            'transformer': function(method) {
                return extendTowerFrameChecks(method, 1);
            }
        },
        'gtohjs_wireless_tower_side_measurement': {
            'target': {
                'type': 'METHOD',
                'class': WIRELESS_TOWER,
                'methodName': TOWER_STRUCTURE_METHOD,
                'methodDesc': '(Lcom/gregtechceu/gtceu/api/pattern/MultiblockState;)Z'
            },
            'transformer': function(method) {
                return extendTowerFrameChecks(method, 2);
            }
        },
        'gtohjs_universal_steam_factory_mode_tab': {
            'target': {
                'type': 'METHOD',
                'class': 'com.gregtechceu.gtceu.api.machine.feature.IFancyUIMachine',
                'methodName': 'attachSideTabs',
                'methodDesc': '(Lcom/gregtechceu/gtceu/api/gui/fancy/TabsWidget;)V'
            },
            'transformer': function(method) {
                var provider = 'Lcom/gregtechceu/gtceu/api/gui/fancy/IFancyUIProvider;';
                var recipeLogic = 'Lcom/gregtechceu/gtceu/api/machine/feature/IRecipeLogicMachine;';
                var nodes = method.instructions.toArray();
                var injected = 0;
                for (var i = 0; i < nodes.length; i++) {
                    var call = nodes[i];
                    if (call.getOpcode() !== Opcodes.INVOKEVIRTUAL ||
                        call.owner !== 'com/gregtechceu/gtceu/api/gui/fancy/TabsWidget' ||
                        call.name !== 'attachSubTab' || call.desc !== '(' + provider + ')V') {
                        continue;
                    }
                    var constructor = call.getPrevious();
                    while (constructor !== null && constructor.getOpcode() < 0) {
                        constructor = constructor.getPrevious();
                    }
                    if (constructor === null || constructor.getOpcode() !== Opcodes.INVOKESPECIAL ||
                        constructor.owner !== 'com/gregtechceu/gtceu/api/machine/fancyconfigurator/MachineModeFancyConfigurator' ||
                        constructor.name !== '<init>' || constructor.desc !== '(' + recipeLogic + ')V') {
                        continue;
                    }
                    var hook = new InsnList();
                    hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                    hook.add(ASMAPI.buildMethodCall(
                        'com/gtohjs/machine/UniversalSteamFactoryModeSupport', 'adaptModeTab',
                        '(' + provider + 'Lcom/gregtechceu/gtceu/api/machine/feature/IFancyUIMachine;)' + provider,
                        ASMAPI.MethodType.STATIC));
                    method.instructions.insertBefore(call, hook);
                    injected++;
                }
                if (injected !== 1) {
                    throw new Error('GTOHJS expected one dev33 GTM mode tab, found ' + injected);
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
        'gtohjs_large_petal_proxy_conversion': {
            'target': {
                'type': 'METHOD',
                'class': 'com.gregtechceu.gtceu.api.recipe.GTRecipeType',
                'methodName': 'toGTrecipe',
                'methodDesc': '(Lnet/minecraft/resources/ResourceLocation;Lnet/minecraft/world/item/crafting/Recipe;)Lcom/gregtechceu/gtceu/api/recipe/GTRecipeDefinition;'
            },
            'transformer': function(method) {
                var useOriginal = new LabelNode();
                var hook = new InsnList();
                hook.add(new VarInsnNode(Opcodes.ALOAD, 0));
                hook.add(new VarInsnNode(Opcodes.ALOAD, 1));
                hook.add(new VarInsnNode(Opcodes.ALOAD, 2));
                hook.add(ASMAPI.buildMethodCall(
                    'com/gtohjs/bootstrap/LargePetalApothecaryRecipeTypeRegistration',
                    'convertProxy',
                    '(Lcom/gregtechceu/gtceu/api/recipe/GTRecipeType;Lnet/minecraft/resources/ResourceLocation;Lnet/minecraft/world/item/crafting/Recipe;)Lcom/gregtechceu/gtceu/api/recipe/GTRecipeDefinition;',
                    ASMAPI.MethodType.STATIC
                ));
                hook.add(new InsnNode(Opcodes.DUP));
                hook.add(new JumpInsnNode(Opcodes.IFNULL, useOriginal));
                hook.add(new InsnNode(Opcodes.ARETURN));
                hook.add(useOriginal);
                hook.add(new InsnNode(Opcodes.POP));
                method.instructions.insert(hook);
                method.maxStack = Math.max(method.maxStack, 3);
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
                        // Dev33 keeps this enum obfuscated. Pass both native constants to the Kotlin hook.
                        var port = new InsnList();
                        port.add(new FieldInsnNode(Opcodes.GETSTATIC, node.owner, 'HATCH', node.desc));
                        port.add(ASMAPI.buildMethodCall(
                            'com/gtohjs/machine/AdvancedGeneratorArraySupport',
                            'resolvePortKind',
                            '(Lcom/gregtechceu/gtceu/api/machine/MetaMachine;Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/lang/Enum;',
                            ASMAPI.MethodType.STATIC
                        ));
                        port.add(new TypeInsnNode(Opcodes.CHECKCAST, node.owner));
                        method.instructions.insert(node, port);
                        ports++;
                    }
                }
                if (limits !== 1 || ports !== 1) {
                    throw new Error('GTOHJS expected one dev33 generator array limit and port, found ' +
                        limits + ' and ' + ports);
                }
                method.maxStack += 2;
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
                            buildCatalogGTRecipes(recipeIndexLocal, 'beginLateGTRegistration', method));
                        // Dev33 can run commonInit on a client worker past Forge load complete.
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
                        validations.add(ASMAPI.buildMethodCall(
                            'com/gtohjs/api/RecipeSourceCatalog',
                            'validateCraftingLoaded',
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
