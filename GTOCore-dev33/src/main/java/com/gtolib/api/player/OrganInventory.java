package com.gtolib.api.player;

import com.gregtechceu.gtceu.api.transfer.key.StackInventory;
import com.gto.datasynclib.LogicalSide;
import com.gto.datasynclib.datastream.codec.ValueOps;
import com.gtocore.common.item.misc.OrganFood;
import com.gtocore.common.item.misc.OrganItemBase;
import com.gtocore.common.item.misc.OrganType;
import com.gtocore.common.item.misc.TierOrganItem;
import com.suried.gtoutils.schedule.Signal;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OrganInventory extends StackInventory {
    private final Signal ㅤࣦࣵࣥ = new Signal();
    private static final String ㅤࣺ࣬ࣾ = "Slot";
    private static final String ㅤ࣮࣭ࣺ = "organs";
    private static final String ㅤࣦࣨࣻ = "organItemStacks";
    private static final String ㅤ࣯ࣴ࣪ = "organOverflow";
    private static final String ㅤࣱࣳࣥ = "organsInitialized";
    private static final String ㅤࣥࣼࣷ = "mindImplantGranted";
    private final OrganTier[] ㅤࣹࣳࣷ = new OrganTier[OrganType.VALUES.length];
    private final OrganTier[] ㅤࣲ࣯ࣣ = new OrganTier[OrganScope.ㅤࣦࣵࣥ().size()];
    private int ㅤࣲࣦࣻ;
    private boolean ㅤ࣭ࣤࣳ = true;
    private int ㅤࣰࣥࣳ;
    private static final int ㅤ࣭ࣩࣶ = (1 << OrganType.TOTAL_SLOTS) - 1;
    private boolean ㅤࣹࣦ࣪;
    private boolean ㅤࣲࣶࣥ;
    private final List<ItemStack> ㅤࣩࣴࣻ;

    public OrganInventory() {
        super(OrganType.TOTAL_SLOTS);
        this.ㅤࣰࣥࣳ = ㅤ࣭ࣩࣶ;
        this.ㅤࣩࣴࣻ = new ArrayList<>(0);
    }

    public static OrganType ㅤࣦࣵࣥ(int var0) {
        OrganType[] var1 = OrganType.VALUES;
        int var2 = OrganType.VALUES.length;

        for (int var3 = 0; var3 < var2; var3++) {
            OrganType var4 = var1[var3];
            if (var0 < var4.firstSlot() + var4.slotCount) {
                return var4;
            }
        }

        throw new IndexOutOfBoundsException(var0);
    }

    public boolean isItemValid(int var1, @NotNull ItemStack var2) {
        Item var3;
        OrganItemBase var4;
        return (var3 = var2.getItem()) instanceof OrganItemBase && (var4 = (OrganItemBase)var3).getOrganType() == ㅤࣦࣵࣥ(var1);
    }

    public int getSlotLimit(int var1) {
        return 1;
    }

    public void onContentsChanged(int var1) {
        super.onContentsChanged(var1);
        this.ㅤ࣭ࣤࣳ = true;
        this.ㅤࣰࣥࣳ |= 1 << var1;
        this.ㅤࣦࣵࣥ.emit();
    }

    public void clear() {
        super.clear();
        this.ㅤ࣭ࣤࣳ();
    }

    public void readBuffer(LogicalSide var1, @NotNull FriendlyByteBuf var2) {
        super.readBuffer(var1, var2);
        this.ㅤ࣭ࣤࣳ();
    }

    public void readValue(@NotNull Object var1, @NotNull ValueOps var2) {
        super.readValue(var1, var2);
        this.ㅤ࣭ࣤࣳ();
    }

    private void ㅤ࣭ࣤࣳ() {
        this.ㅤ࣭ࣤࣳ = true;
        this.ㅤࣰࣥࣳ = ㅤ࣭ࣩࣶ;
    }

    public void ㅤࣺ࣬ࣾ(int var1) {
        this.ㅤࣰࣥࣳ |= 1 << var1;
    }

    public void ㅤࣦࣵࣥ() {
        this.ㅤࣰࣥࣳ = ㅤ࣭ࣩࣶ;
    }

    public Signal ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ;
    }

    public boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤࣰࣥࣳ != 0;
    }

    @Nullable
    public OrganTier ㅤࣦࣵࣥ(OrganType var1) {
        this.ㅤࣦࣵࣥ.track();
        this.ㅤࣰࣥࣳ();
        return this.ㅤࣹࣳࣷ[var1.ordinal()];
    }

    @Nullable
    public OrganTier ㅤࣦࣵࣥ(OrganScope var1) {
        this.ㅤࣦࣵࣥ.track();
        this.ㅤࣰࣥࣳ();
        return this.ㅤࣲ࣯ࣣ[var1.ㅤࣺ࣬ࣾ()];
    }

    @Nullable
    public OrganTier getSetTier() {
        return this.ㅤࣦࣵࣥ(OrganScope.ㅤࣲࣶࣥ);
    }

    public int getMissingBodyCount() {
        this.ㅤࣦࣵࣥ.track();
        this.ㅤࣰࣥࣳ();
        return this.ㅤࣲࣦࣻ;
    }

    public ItemStack getStack(OrganType var1, int var2) {
        return this.getStackInSlot(var1.firstSlot() + var2);
    }

    private void ㅤࣰࣥࣳ() {
        if (this.ㅤ࣭ࣤࣳ) {
            this.ㅤ࣭ࣤࣳ = false;
            Arrays.fill(this.ㅤࣹࣳࣷ, null);

            for (int var1 = 0; var1 < this.size; var1++) {
                ItemStack var2;
                Item var4;
                if (!(var2 = this.stacks[var1]).isEmpty() && (var4 = var2.getItem()) instanceof TierOrganItem) {
                    TierOrganItem var3;
                    int var11;
                    this.ㅤࣹࣳࣷ[var11 = (var3 = (TierOrganItem)var4).getOrganType().ordinal()] = OrganTier.ㅤࣺ࣬ࣾ(this.ㅤࣹࣳࣷ[var11], var3.getTier());
                }
            }

            ObjectList var6 = OrganScope.ㅤࣦࣵࣥ();

            for (int var8 = 0; var8 < this.ㅤࣲ࣯ࣣ.length; var8++) {
                this.ㅤࣲ࣯ࣣ[var8] = ((OrganScope)var6.get(var8)).ㅤࣦࣵࣥ(this.ㅤࣹࣳࣷ);
            }

            int var9 = 0;
            OrganType[] var10 = OrganType.BODY;
            int var12 = OrganType.BODY.length;

            for (int var7 = 0; var7 < var12; var7++) {
                OrganType var5 = var10[var7];
                if (this.ㅤࣹࣳࣷ[var5.ordinal()] == null) {
                    var9++;
                }
            }

            this.ㅤࣲࣦࣻ = var9;
        }
    }

    public int ㅤࣦࣵࣥ(Player var1) {
        int var2 = 0;
        OrganType[] var3 = OrganType.BODY;
        int var4 = OrganType.BODY.length;

        for (int var5 = 0; var5 < var4; var5++) {
            OrganType var6;
            int var7 = (var6 = var3[var5]).firstSlot();
            if (this.stacks[var7].isEmpty()) {
                this.setStackInSlot(var7, OrganFood.sprout(var6, var1));
                var2++;
            }
        }

        return var2;
    }

    public boolean ㅤࣦࣵࣥ(Item var1) {
        this.ㅤࣦࣵࣥ.track();

        for (int var2 = 0; var2 < OrganType.IMPLANT.slotCount; var2++) {
            if (this.stacks[OrganType.IMPLANT.firstSlot() + var2].is(var1)) {
                return true;
            }
        }

        return false;
    }

    public boolean ㅤࣺ࣬ࣾ(Item var1) {
        if (this.ㅤࣦࣵࣥ(var1)) {
            return false;
        }

        for (int var2 = 0; var2 < OrganType.IMPLANT.slotCount; var2++) {
            int var3 = OrganType.IMPLANT.firstSlot() + var2;
            if (this.stacks[var3].isEmpty()) {
                this.setStackInSlot(var3, new ItemStack(var1));
                return true;
            }
        }

        return false;
    }

    public boolean ㅤࣱࣳࣥ() {
        return this.ㅤࣲࣶࣥ;
    }

    public void ㅤࣥࣼࣷ() {
        this.ㅤࣲࣶࣥ = true;
    }

    public boolean ㅤࣹࣳࣷ() {
        return this.ㅤࣹࣦ࣪;
    }

    public void ㅤࣲ࣯ࣣ() {
        this.ㅤࣹࣦ࣪ = true;
    }

    public List<ItemStack> ㅤࣲࣦࣻ() {
        return this.ㅤࣩࣴࣻ;
    }

    public void ㅤࣦࣵࣥ(OrganInventory var1) {
        for (int var2 = 0; var2 < this.size; var2++) {
            this.stacks[var2] = var1.stacks[var2].copy();
        }

        this.ㅤࣹࣦ࣪ = var1.ㅤࣹࣦ࣪;
        this.ㅤࣲࣶࣥ = var1.ㅤࣲࣶࣥ;
        this.ㅤࣩࣴࣻ.addAll(var1.ㅤࣩࣴࣻ);
        this.ㅤ࣭ࣤࣳ();
    }

    public void ㅤࣦࣵࣥ(CompoundTag var1) {
        ListTag var2 = new ListTag();

        for (int var3 = 0; var3 < this.size; var3++) {
            ItemStack var4;
            if (!(var4 = this.stacks[var3]).isEmpty()) {
                CompoundTag var5;
                (var5 = var4.serializeNBT()).putByte("Slot", (byte)var3);
                var2.add(var5);
            }
        }

        var1.put("organs", var2);
        if (this.ㅤࣹࣦ࣪) {
            var1.putBoolean("organsInitialized", true);
        }

        if (this.ㅤࣲࣶࣥ) {
            var1.putBoolean("mindImplantGranted", true);
        }

        if (!this.ㅤࣩࣴࣻ.isEmpty()) {
            ListTag var6 = new ListTag();

            for (ItemStack var8 : this.ㅤࣩࣴࣻ) {
                var6.add(var8.serializeNBT());
            }

            var1.put("organOverflow", var6);
        }
    }

    public void ㅤࣺ࣬ࣾ(CompoundTag var1) {
        this.ㅤࣩࣴࣻ.clear();
        if (var1.contains("organs", 9)) {
            this.ㅤࣦࣵࣥ(var1.getList("organs", 10));
        } else {
            this.ㅤࣦࣵࣥ(var1.getList("organItemStacks", 10));
        }

        ListTag var2 = var1.getList("organOverflow", 10);

        for (int var3 = 0; var3 < var2.size(); var3++) {
            ItemStack var4;
            if (!(var4 = ItemStack.of(var2.getCompound(var3))).isEmpty()) {
                this.ㅤࣩࣴࣻ.add(var4);
            }
        }

        this.ㅤࣹࣦ࣪ = var1.getBoolean("organsInitialized");
        this.ㅤࣲࣶࣥ = var1.getBoolean("mindImplantGranted");
    }

    private void ㅤࣦࣵࣥ(ListTag var1) {
        Arrays.fill(this.stacks, ItemStack.EMPTY);

        for (int var2 = 0; var2 < var1.size(); var2++) {
            CompoundTag var3;
            ItemStack var4;
            if (!(var4 = ItemStack.of(var3 = var1.getCompound(var2))).isEmpty()) {
                if (var3.contains("Slot", 1)) {
                    byte var5;
                    if ((var5 = var3.getByte("Slot")) >= 0 && var5 < this.size && this.stacks[var5].isEmpty() && this.isItemValid(var5, var4)) {
                        this.stacks[var5] = var4;
                        continue;
                    }
                } else {
                    Item var6;
                    if ((var6 = var4.getItem()) instanceof OrganItemBase) {
                        OrganItemBase var7;
                        OrganType var8 = (var7 = (OrganItemBase)var6).getOrganType();
                        int var9;
                        if ((var9 = this.ㅤࣺ࣬ࣾ(var8)) >= 0) {
                            this.stacks[var9] = var4;
                            continue;
                        }
                    }
                }

                this.ㅤࣩࣴࣻ.add(var4);
            }
        }

        this.ㅤ࣭ࣤࣳ();
    }

    private int ㅤࣺ࣬ࣾ(OrganType var1) {
        for (int var2 = var1.firstSlot(); var2 < var1.firstSlot() + var1.slotCount; var2++) {
            if (this.stacks[var2].isEmpty()) {
                return var2;
            }
        }

        return -1;
    }

    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        int var2 = this.ㅤࣰࣥࣳ;
        this.ㅤࣰࣥࣳ = 0;
        var1.writeVarInt(var2);

        for (int var3 = 0; var3 < this.size; var3++) {
            if ((var2 & 1 << var3) != 0) {
                var1.writeItem(this.stacks[var3]);
            }
        }
    }

    public void ㅤࣺ࣬ࣾ(FriendlyByteBuf var1) {
        int var2 = var1.readVarInt();

        for (int var3 = 0; var3 < this.size; var3++) {
            if ((var2 & 1 << var3) != 0) {
                this.stacks[var3] = var1.readItem();
            }
        }

        this.ㅤ࣭ࣤࣳ = true;
    }
}
