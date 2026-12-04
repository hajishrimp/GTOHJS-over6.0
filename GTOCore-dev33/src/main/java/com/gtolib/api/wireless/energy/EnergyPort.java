package com.gtolib.api.wireless.energy;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gtolib.ㅤࣰࣣࣸ;
import com.gtolib.ㅤ࣮ࣧ࣫;
import com.gtolib.ㅤࣰ࣯࣬;
import com.gtolib.ㅤࣰ࣪ࣻ;
import com.gtolib.ㅤࣲࣺࣼ;
import com.gtolib.ㅤࣴࣤࣸ;
import com.gtolib.ㅤࣹࣣ࣯;
import com.gtolib.ㅤࣱ࣭ࣽ;
import com.gtolib.ㅤࣽࣴࣽ;
import com.gtolib.ㅤࣾࣵ࣪;
import com.suried.gtoutils.schedule.WaitList.Waiter;
import java.math.BigInteger;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.function.BooleanSupplier;
import java.util.function.IntBinaryOperator;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class EnergyPort {
    public static final int ㅤࣦࣵࣥ = 20;
    public static final int ㅤࣺ࣬ࣾ = 20;
    private static final long ㅤࣹࣳࣷ = 1099511627776L;
    private static final long ㅤࣲ࣯ࣣ = 4611686018427387903L;
    private final PortKind ㅤࣲࣦࣻ;
    private final EnergyPort.ㅤࣩࣸࣻ ㅤ࣭ࣤࣳ;
    private final int ㅤࣰࣥࣳ;
    private int ㅤ࣭ࣩࣶ = 2;
    public EnergyAccount ㅤ࣮࣭ࣺ = EnergyAccount.ㅤࣦࣵࣥ;
    private GridNode ㅤࣹࣦ࣪ = GridNode.ㅤ࣯ࣴ࣪;
    @Nullable
    private UUID ㅤࣲࣶࣥ;
    private int ㅤࣩࣴࣻ = -1;
    private int ㅤ࣮ࣽࣨ;
    private boolean ㅤࣹ࣪ࣵ;
    private boolean ㅤ࣫ࣼࣴ;
    public int ㅤࣦࣨࣻ = -1;
    private int ㅤࣱࣾࣧ;
    private int ㅤࣰࣶࣷ;
    private volatile int ㅤࣩ࣭ࣨ;
    private static final AtomicIntegerFieldUpdater<EnergyPort> ㅤ࣬ࣾࣨ = AtomicIntegerFieldUpdater.newUpdater(EnergyPort.class, "\u3164\u08e8\u08e9\u08ed");
    @Nullable
    private EnergyPort.ㅤࣩࣶࣤ ㅤࣲ࣮ࣤ;
    private final GridScheduler.ㅤࣩࣸࣻ ㅤࣶࣵࣤ = new GridScheduler.ㅤࣩࣸࣻ(this::ㅤࣲࣦࣵ);
    @Nullable
    private Waiter<EnergyPort> ㅤࣲࣦࣵ;
    @Nullable
    private Waiter<EnergyPort> ㅤࣶࣾࣷ;
    private final ㅤࣽࣴࣽ.ㅤࣩࣸࣻ ㅤ࣬ࣻࣤ = new ㅤࣽࣴࣽ.ㅤࣩࣸࣻ();
    private final ㅤࣾࣵ࣪ ㅤࣶࣻࣧ = new ㅤࣾࣵ࣪();
    final ㅤࣰ࣯࣬ ㅤ࣯ࣴ࣪ = new ㅤࣰ࣯࣬();
    private final ㅤࣰࣣࣸ ㅤࣳࣥࣸ = new ㅤࣰࣣࣸ();
    private final ㅤࣴࣤࣸ ㅤࣺ࣪ࣼ = new ㅤࣴࣤࣸ();
    private final ㅤࣹࣣ࣯ ㅤࣶࣹࣳ = new ㅤࣹࣣ࣯();
    public int ㅤࣱࣳࣥ = -1;
    @Nullable
    public ㅤࣰ࣪ࣻ ㅤࣥࣼࣷ;

    public EnergyPort(PortKind var1, MetaMachine var2, int var3) {
        this(var1, new ㅤࣱ࣭ࣽ.ㅤࣩࣸࣻ(var2), var3);
    }

    public EnergyPort(PortKind var1, EnergyPort.ㅤࣩࣸࣻ var2, int var3) {
        this.ㅤࣲࣦࣻ = var1;
        this.ㅤ࣭ࣤࣳ = var2;
        this.ㅤࣰࣥࣳ = var3;
    }

    public static int ㅤࣦࣵࣥ(long var0, long var2) {
        long var4 = var2 <= 0L ? 20L : var0 / U126.ㅤࣱࣳࣥ(var2, 2L);
        return (int)Math.max(1L, Math.min(20L, var4));
    }

    public static EnergyPort forPlayer(PortKind var0, Player var1) {
        return new EnergyPort(var0, new ㅤࣱ࣭ࣽ.ㅤ࣯ࣩࣥ(var1), 0);
    }

    public static EnergyPort forTeam(PortKind var0, UUID var1, Level var2) {
        return new EnergyPort(var0, new ㅤࣱ࣭ࣽ.ㅤࣩࣶࣤ(var1, var2), 0);
    }

    @Nullable
    public MetaMachine ㅤࣦࣵࣥ() {
        return this.ㅤ࣭ࣤࣳ.machine();
    }

    public int ㅤࣺ࣬ࣾ() {
        return this.ㅤࣰࣥࣳ;
    }

    public int ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    public int ㅤࣦࣵࣥ(int var1) {
        var1 = GridScheduler.clampPriority(var1);
        this.ㅤࣰࣶࣷ = var1;
        if (WirelessGrid.ㅤࣱࣳࣥ()) {
            this.ㅤࣥࣼࣷ(16);
        } else {
            this.ㅤ࣯ࣴ࣪(var1);
        }

        return var1;
    }

    private void ㅤ࣯ࣴ࣪(int var1) {
        this.ㅤ࣭ࣩࣶ = var1;
        this.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ(var1);
        this.ㅤࣳࣥࣸ.ㅤࣦࣵࣥ(this.ㅤࣹࣦ࣪, var1, this.ㅤࣳࣥࣸ.ㅤࣦࣵࣥ(), this.ㅤࣳࣥࣸ.ㅤࣺ࣬ࣾ());
    }

    public void ㅤࣺ࣬ࣾ(int var1) {
        var1 = GridScheduler.clampPriority(var1);
        this.ㅤࣰࣶࣷ = var1;
        if (WirelessGrid.ㅤࣱࣳࣥ()) {
            this.ㅤࣥࣼࣷ(32);
        } else {
            if (this.ㅤࣩ࣭ࣨ != 0) {
                ㅤ࣬ࣾࣨ.getAndAccumulate(this, 0, EnergyPort.ㅤ࣯ࣩࣥ.ㅤ࣭ࣩࣶ);
            }

            this.ㅤ࣯ࣴ࣪(var1);
            this.ㅤࣲ࣮ࣤ();
        }
    }

    public void ㅤࣦࣵࣥ(@Nullable EnergyPort.ㅤࣩࣶࣤ var1) {
        this.ㅤࣲ࣮ࣤ = var1;
    }

    public EnergyAccount account() {
        this.ㅤࣺ࣪ࣼ();
        return this.ㅤ࣮࣭ࣺ;
    }

    public GridNode node() {
        this.ㅤࣺ࣪ࣼ();
        return this.ㅤࣹࣦ࣪;
    }

    public boolean ㅤ࣮࣭ࣺ(int var1) {
        this.ㅤࣺ࣪ࣼ();
        return this.ㅤ࣮࣭ࣺ != EnergyAccount.ㅤࣦࣵࣥ && var1 <= this.ㅤࣹࣦ࣪.ㅤࣩ࣭ࣨ;
    }

    public long ㅤࣦࣵࣥ(long var1, int var3) {
        this.ㅤࣺ࣪ࣼ();
        if (var1 > 0L && var3 <= this.ㅤࣹࣦ࣪.ㅤࣩ࣭ࣨ) {
            long var4 = this.ㅤࣶࣻࣧ.ㅤࣦࣵࣥ(var1, var3);
            this.ㅤࣱࣳࣥ(var3);
            return var4;
        } else {
            return 0L;
        }
    }

    public void ㅤࣦࣵࣥ(long var1) {
        this.ㅤࣶࣻࣧ.ㅤࣦࣵࣥ(var1);
    }

    public long ㅤࣺ࣬ࣾ(long var1, int var3) {
        this.ㅤࣺ࣪ࣼ();
        if (var1 > 0L && this.ㅤࣹࣦ࣪.ㅤࣩ࣭ࣨ >= 0) {
            long var4;
            if ((var4 = this.ㅤࣶࣻࣧ.ㅤࣺ࣬ࣾ(var1)) > 0L) {
                this.ㅤ࣯ࣴ࣪(var4, var3);
            }

            return var4;
        } else {
            return 0L;
        }
    }

    public boolean canDepositAll(long var1, int var3) {
        this.ㅤࣺ࣪ࣼ();
        if (var1 > 0L && (this.ㅤࣹࣦ࣪.ㅤࣩ࣭ࣨ < 0 || !this.ㅤࣶࣻࣧ.ㅤ࣮࣭ࣺ(var1))) {
            this.ㅤ࣫ࣼࣴ();
            return false;
        } else {
            return true;
        }
    }

    private void ㅤ࣫ࣼࣴ() {
        this.ㅤ࣫ࣼࣴ = true;
        if (this.ㅤ࣮࣭ࣺ != EnergyAccount.ㅤࣦࣵࣥ && this.ㅤࣶࣻࣧ.ㅤࣦࣨࣻ <= 0L && this.ㅤࣦࣨࣻ < 0) {
            this.ㅤࣱࣾࣧ();
        }
    }

    private void ㅤࣱࣾࣧ() {
        if (WirelessGrid.ㅤࣱࣳࣥ()) {
            this.ㅤࣥࣼࣷ(8);
        } else if (this.ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪ == null && !this.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ()) {
            if (this.ㅤࣹࣦ࣪ == GridNode.ㅤ࣯ࣴ࣪) {
                this.ㅤ࣬ࣻࣤ();
            } else {
                this.ㅤࣦࣵࣥ(this.ㅤࣹࣦ࣪, this.ㅤࣰࣥࣳ);
            }
        }
    }

    private void ㅤࣦࣵࣥ(GridNode var1, int var2) {
        this.ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪ = var1;
        this.ㅤ࣯ࣴ࣪.ㅤࣱࣳࣥ = var2;
        Waiter var3 = this.ㅤࣲࣦࣵ;
        if (this.ㅤࣲࣦࣵ == null) {
            this.ㅤࣲࣦࣵ = var3 = new Waiter(this);
        }

        var1.ㅤࣳࣥࣸ.await(var3);
    }

    private void ㅤࣰࣶࣷ() {
        if (this.ㅤ࣫ࣼࣴ) {
            if (this.ㅤࣹࣦ࣪.ㅤࣩ࣭ࣨ < 0) {
                if (this.ㅤ࣮࣭ࣺ != EnergyAccount.ㅤࣦࣵࣥ && this.ㅤࣶࣻࣧ.ㅤࣦࣨࣻ <= 0L && this.ㅤࣦࣨࣻ < 0) {
                    this.ㅤࣱࣾࣧ();
                }
            } else if (this.ㅤࣶࣻࣧ.ㅤࣦࣨࣻ <= 0L || this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ) {
                this.ㅤ࣫ࣼࣴ = false;
                this.ㅤ࣭ࣤࣳ.ㅤࣦࣨࣻ();
            }
        }
    }

    public boolean depositAll(long var1, int var3) {
        if (!this.canDepositAll(var1, var3)) {
            return false;
        }

        if (var1 > 0L) {
            this.ㅤ࣯ࣴ࣪(var1, var3);
        }

        return true;
    }

    private void ㅤ࣯ࣴ࣪(long var1, int var3) {
        this.ㅤࣶࣻࣧ.ㅤࣺ࣬ࣾ(var1, var3);
        this.ㅤࣱࣳࣥ(var3);
    }

    private void ㅤࣱࣳࣥ(int var1) {
        if (this.ㅤ࣬ࣾࣨ()) {
            if (this.ㅤࣩ࣭ࣨ()) {
                if (WirelessGrid.ㅤࣱࣳࣥ()) {
                    this.ㅤࣥࣼࣷ(4);
                    return;
                }

                this.ㅤࣶࣵࣤ.ㅤࣺ࣬ࣾ(0);
            }
        } else if (WirelessGrid.ㅤࣱࣳࣥ()) {
            this.ㅤࣥࣼࣷ(4);
        } else if (this.ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪ != null && var1 < this.ㅤ࣯ࣴ࣪.ㅤࣱࣳࣥ) {
            this.ㅤࣶࣵࣤ();
        } else if (this.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ() && this.ㅤࣩ࣭ࣨ()) {
            this.ㅤࣶࣵࣤ.ㅤࣺ࣬ࣾ(0);
        } else {
            this.ㅤࣲ࣮ࣤ();
        }
    }

    private boolean ㅤࣩ࣭ࣨ() {
        return this.ㅤࣶࣻࣧ.ㅤࣦࣨࣻ > 4611686018427387903L || this.ㅤࣶࣻࣧ.ㅤࣺ࣬ࣾ > 4611686018427387903L;
    }

    public void ㅤࣱࣳࣥ() {
        if (!this.ㅤ࣬ࣾࣨ()) {
            if (WirelessGrid.ㅤࣱࣳࣥ()) {
                this.ㅤࣥࣼࣷ(2);
            } else {
                this.ㅤࣲ࣮ࣤ();
            }
        }
    }

    private boolean ㅤ࣬ࣾࣨ() {
        return this.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ() && this.ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪ == null && !this.ㅤࣹ࣪ࣵ;
    }

    private void ㅤࣲ࣮ࣤ() {
        this.ㅤࣹ࣪ࣵ = false;
        if (this.ㅤࣦࣨࣻ < 0 || this.ㅤࣩࣴࣻ != this.ㅤ࣮࣭ࣺ.ㅤ࣮࣭ࣺ || this.ㅤ࣭ࣤࣳ.owner() != this.ㅤࣲࣶࣥ) {
            if (this.ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪ == null) {
                if (!this.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ()) {
                    this.ㅤࣶࣵࣤ.ㅤࣺ࣬ࣾ(0);
                }
            } else {
                if (this.ㅤ࣮࣭ࣺ.ㅤࣦࣨࣻ || this.ㅤࣩࣴࣻ != this.ㅤ࣮࣭ࣺ.ㅤ࣮࣭ࣺ || this.ㅤ࣭ࣤࣳ.owner() != this.ㅤࣲࣶࣥ) {
                    this.ㅤࣶࣵࣤ();
                }
            }
        }
    }

    void ㅤࣥࣼࣷ() {
        this.ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪ = null;
        this.ㅤࣶࣵࣤ.ㅤࣺ࣬ࣾ(0);
    }

    private void ㅤࣶࣵࣤ() {
        Waiter var1 = this.ㅤࣲࣦࣵ;
        if (this.ㅤࣲࣦࣵ != null) {
            var1.cancel();
        }

        this.ㅤࣥࣼࣷ();
    }

    private void ㅤࣥࣼࣷ(int var1) {
        if (this.ㅤ࣭ࣤࣳ.level() instanceof ServerLevel) {
            if ((ㅤ࣬ࣾࣨ.getAndAccumulate(this, var1, EnergyPort.ㅤ࣯ࣩࣥ.ㅤࣲࣦࣻ) & 1) == 0) {
                WirelessGrid.ㅤࣦࣵࣥ(this);
            }
        }
    }

    void ㅤࣹࣳࣷ() {
        int var1;
        if (((var1 = ㅤ࣬ࣾࣨ.getAndSet(this, 0)) & 64) != 0) {
            this.ㅤࣳࣥࣸ();
        }

        if ((var1 & 48) != 0) {
            this.ㅤ࣯ࣴ࣪(this.ㅤࣰࣶࣷ);
        }

        if ((var1 & 174) != 0) {
            this.ㅤࣺ࣪ࣼ();
            if ((var1 & 4) != 0 && this.ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪ != null) {
                this.ㅤࣶࣵࣤ();
            }

            if ((var1 & 38) != 0) {
                this.ㅤࣲ࣮ࣤ();
            }

            if ((var1 & 4) != 0 && this.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ() && this.ㅤࣩ࣭ࣨ()) {
                this.ㅤࣶࣵࣤ.ㅤࣺ࣬ࣾ(0);
            }

            if ((var1 & 8) != 0 && this.ㅤ࣫ࣼࣴ && this.ㅤ࣮࣭ࣺ != EnergyAccount.ㅤࣦࣵࣥ && this.ㅤࣶࣻࣧ.ㅤࣦࣨࣻ <= 0L && this.ㅤࣦࣨࣻ < 0) {
                this.ㅤࣱࣾࣧ();
            }
        }
    }

    void ㅤࣲ࣯ࣣ() {
        this.ㅤࣩ࣭ࣨ = 0;
    }

    public long ㅤࣺ࣬ࣾ(long var1) {
        this.ㅤࣺ࣪ࣼ();
        return this.ㅤࣱࣳࣥ(var1, this.ㅤࣰࣥࣳ);
    }

    public long ㅤ࣮࣭ࣺ(long var1) {
        this.ㅤࣺ࣪ࣼ();
        return this.ㅤࣥࣼࣷ(var1, this.ㅤࣰࣥࣳ);
    }

    private long ㅤࣱࣳࣥ(long var1, int var3) {
        this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ = true;
        long var4 = this.ㅤࣹࣳࣷ(var1, var3);
        long var6 = 0L;
        if (var4 > 0L) {
            var6 = ㅤࣽࣴࣽ.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ, this.ㅤࣹࣦ࣪, var3, var4, this.ㅤ࣭ࣩࣶ, this.ㅤ࣬ࣻࣤ);
            this.ㅤࣺ࣪ࣼ.ㅤࣺ࣬ࣾ(var6);
            this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var6, var4, this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ);
        }

        this.ㅤࣳࣥࣸ.ㅤࣦࣵࣥ(this.ㅤࣹࣦ࣪, this.ㅤ࣭ࣩࣶ, this.ㅤࣺ࣬ࣾ(var6, var4), this.ㅤࣳࣥࣸ.ㅤࣺ࣬ࣾ());
        return var6;
    }

    private long ㅤࣥࣼࣷ(long var1, int var3) {
        this.ㅤ࣯ࣴ࣪.ㅤࣦࣨࣻ = true;
        long var4 = this.ㅤࣦࣨࣻ(var1);
        long var6 = 0L;
        if (var4 > 0L) {
            var6 = ㅤࣽࣴࣽ.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ, this.ㅤࣹࣦ࣪, var4, this.ㅤ࣮ࣽࣨ, this.ㅤ࣭ࣩࣶ, this.ㅤ࣬ࣻࣤ);
            this.ㅤࣺ࣪ࣼ.ㅤࣦࣵࣥ(var6);
            this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var6, var4, this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ);
        }

        this.ㅤࣳࣥࣸ.ㅤࣦࣵࣥ(this.ㅤࣹࣦ࣪, this.ㅤ࣭ࣩࣶ, this.ㅤࣳࣥࣸ.ㅤࣦࣵࣥ(), this.ㅤࣺ࣬ࣾ(var6, var4));
        return var6;
    }

    private long ㅤࣹࣳࣷ(long var1, int var3) {
        this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ = false;
        if (var1 <= 0L) {
            return 0L;
        } else if (var3 > this.ㅤࣹࣦ࣪.ㅤࣩ࣭ࣨ) {
            this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ = true;
            return 0L;
        } else {
            return var1;
        }
    }

    private long ㅤࣦࣨࣻ(long var1) {
        this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ = false;
        if (var1 <= 0L) {
            return 0L;
        } else if (this.ㅤࣹࣦ࣪.ㅤࣩ࣭ࣨ < 0) {
            this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ = true;
            return 0L;
        } else {
            return var1;
        }
    }

    private long ㅤࣺ࣬ࣾ(long var1, long var3) {
        return var1 < var3 && !this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ ? Math.min(var3 - var1, 1099511627776L) : 0L;
    }

    private void ㅤࣲࣦࣵ() {
        this.ㅤࣺ࣪ࣼ();
        int var1 = this.ㅤࣶࣻࣧ.ㅤࣦࣵࣥ(this.ㅤࣰࣥࣳ);
        if (!this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ, this.ㅤࣹࣦ࣪, var1, this.ㅤࣶࣻࣧ.ㅤࣺ࣬ࣾ > 0L)) {
            this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ();
            int var2 = this.ㅤࣶࣾࣷ();
            if (this.ㅤࣲ࣮ࣤ != null) {
                var2 = ㅤࣦࣵࣥ(var2, this.ㅤࣲ࣮ࣤ.serve(this));
            }

            if (!this.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ) {
                this.ㅤࣳࣥࣸ.ㅤࣦࣵࣥ(this.ㅤࣹࣦ࣪, this.ㅤ࣭ࣩࣶ, 0L, this.ㅤࣳࣥࣸ.ㅤࣺ࣬ࣾ());
            }

            if (!this.ㅤ࣯ࣴ࣪.ㅤࣦࣨࣻ) {
                this.ㅤࣳࣥࣸ.ㅤࣦࣵࣥ(this.ㅤࣹࣦ࣪, this.ㅤ࣭ࣩࣶ, this.ㅤࣳࣥࣸ.ㅤࣦࣵࣥ(), 0L);
            }

            this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var2, var1);
            this.ㅤࣺ࣬ࣾ(var2, var1);
            this.ㅤࣰࣶࣷ();
        }
    }

    private int ㅤࣶࣾࣷ() {
        byte var1 = 0;
        if (this.ㅤࣶࣻࣧ.ㅤࣦࣨࣻ > 0L) {
            this.ㅤࣶࣻࣧ.ㅤࣦࣨࣻ(this.ㅤࣥࣼࣷ(this.ㅤࣶࣻࣧ.ㅤࣦࣨࣻ, Math.max(this.ㅤࣶࣻࣧ.ㅤ࣯ࣴ࣪, 0)));
            var1 = 20;
        }

        if (this.ㅤࣶࣻࣧ.ㅤࣺ࣬ࣾ > 0L) {
            long var2;
            if ((var2 = this.ㅤࣶࣻࣧ.ㅤࣦࣵࣥ()) > 0L) {
                this.ㅤࣶࣻࣧ.ㅤࣦࣵࣥ = this.ㅤࣶࣻࣧ.ㅤࣦࣵࣥ + this.ㅤࣱࣳࣥ(var2, Math.max(this.ㅤࣶࣻࣧ.ㅤ࣮࣭ࣺ, 0));
            }

            this.ㅤࣶࣻࣧ.ㅤࣺ࣬ࣾ();
            var1 = 20;
        }

        return var1;
    }

    private static int ㅤࣦࣵࣥ(int var0, int var1) {
        if (var1 <= 0) {
            return var0;
        } else {
            return var0 == 0 ? var1 : Math.min(var0, var1);
        }
    }

    private void ㅤࣺ࣬ࣾ(int var1, int var2) {
        if (this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1) && this.ㅤࣹࣦ࣪ == GridNode.ㅤ࣯ࣴ࣪) {
            this.ㅤࣶࣵࣤ.ㅤࣺ࣬ࣾ();
            this.ㅤࣳࣥࣸ.ㅤ࣮࣭ࣺ();
            this.ㅤ࣬ࣻࣤ();
        } else if (this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1)) {
            this.ㅤࣶࣵࣤ.ㅤࣺ࣬ࣾ();
            this.ㅤࣦࣵࣥ(this.ㅤࣹࣦ࣪, var2);
        } else if (var1 > 0) {
            this.ㅤࣶࣵࣤ.ㅤࣺ࣬ࣾ(GridScheduler.ㅤࣦࣵࣥ(var1));
        } else {
            this.ㅤࣶࣵࣤ.ㅤࣺ࣬ࣾ();
            this.ㅤࣳࣥࣸ.ㅤ࣮࣭ࣺ();
        }
    }

    private void ㅤ࣬ࣻࣤ() {
        this.ㅤࣱࣾࣧ = ㅤࣲࣺࣼ.ㅤࣺ࣬ࣾ(this.ㅤࣱࣾࣧ);
        this.ㅤࣦࣨࣻ = GridClock.tick() + this.ㅤࣱࣾࣧ;
        WirelessGrid.ㅤࣦࣵࣥ(this, this.ㅤࣦࣨࣻ);
        if (this.ㅤ࣮࣭ࣺ != EnergyAccount.ㅤࣦࣵࣥ) {
            Waiter var1 = this.ㅤࣶࣾࣷ;
            if (this.ㅤࣶࣾࣷ == null) {
                this.ㅤࣶࣾࣷ = var1 = new Waiter(this);
            }

            this.ㅤ࣮࣭ࣺ.ㅤࣹ࣪ࣵ.await(var1);
        }
    }

    private void ㅤࣶࣻࣧ() {
        Waiter var1 = this.ㅤࣶࣾࣷ;
        if (this.ㅤࣶࣾࣷ != null) {
            var1.cancel();
        }
    }

    public void ㅤࣲࣦࣻ() {
        if (this.ㅤࣦࣨࣻ >= 0 && !this.ㅤࣹ࣪ࣵ) {
            this.ㅤࣦࣨࣻ = -1;
            this.ㅤࣲ࣮ࣤ();
        }
    }

    public boolean ㅤ࣭ࣤࣳ() {
        this.ㅤࣺ࣪ࣼ();
        return this.ㅤ࣮࣭ࣺ != EnergyAccount.ㅤࣦࣵࣥ && this.ㅤࣹࣦ࣪ == GridNode.ㅤ࣯ࣴ࣪;
    }

    public int ㅤࣰࣥࣳ() {
        return this.ㅤࣦࣨࣻ < 0 ? 0 : Math.max(0, (this.ㅤࣦࣨࣻ - GridClock.tick() + 19) / 20);
    }

    public SettleResult ㅤࣦࣵࣥ(long var1, long var3, int var5, int var6) {
        this.ㅤࣺ࣪ࣼ();
        return this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ, this.ㅤࣹࣦ࣪, this.ㅤ࣭ࣩࣶ, var1, var3, var5, var6);
    }

    public SettleResult checkSettle(BigInteger var1, int var2, int var3) {
        long[] var4;
        return (var4 = ㅤࣹࣣ࣯.ㅤࣦࣵࣥ(var1)) == null ? ㅤࣹࣣ࣯.ㅤࣺ࣬ࣾ(var1) : this.ㅤࣦࣵࣥ(var4[0], var4[1], var2, var3);
    }

    public SettleResult ㅤࣺ࣬ࣾ(long var1, long var3, int var5, int var6) {
        this.ㅤࣺ࣪ࣼ();
        SettleResult var7;
        if ((var7 = this.ㅤࣶࣹࣳ.ㅤࣺ࣬ࣾ(this.ㅤ࣮࣭ࣺ, this.ㅤࣹࣦ࣪, this.ㅤ࣭ࣩࣶ, var1, var3, var5, var6)).ㅤࣦࣵࣥ()) {
            this.ㅤࣺ࣪ࣼ.ㅤࣺ࣬ࣾ(U126.ㅤࣺ࣬ࣾ(var1, var3));
        }

        return var7;
    }

    public SettleResult ㅤࣺ࣬ࣾ(BigInteger var1, int var2, int var3) {
        long[] var4;
        return (var4 = ㅤࣹࣣ࣯.ㅤࣦࣵࣥ(var1)) == null ? ㅤࣹࣣ࣯.ㅤࣺ࣬ࣾ(var1) : this.ㅤࣺ࣬ࣾ(var4[0], var4[1], var2, var3);
    }

    public boolean ㅤࣦࣵࣥ(long var1, long var3, int var5, int var6, BooleanSupplier var7) {
        if (!this.ㅤࣺ࣬ࣾ(var1, var3, var5, var6).ㅤࣦࣵࣥ()) {
            return false;
        }

        if (var7.getAsBoolean()) {
            return true;
        }

        this.ㅤ࣭ࣩࣶ();
        return false;
    }

    public boolean settleThen(BigInteger var1, int var2, int var3, BooleanSupplier var4) {
        if (!this.ㅤࣺ࣬ࣾ(var1, var2, var3).ㅤࣦࣵࣥ()) {
            return false;
        }

        if (var4.getAsBoolean()) {
            return true;
        }

        this.ㅤ࣭ࣩࣶ();
        return false;
    }

    public void ㅤ࣭ࣩࣶ() {
        this.ㅤࣺ࣪ࣼ.ㅤ࣮࣭ࣺ((long)Math.min(9.223372036854776E18, this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ)));
    }

    public double shortfallStorage() {
        return this.ㅤࣶࣹࣳ.ㅤ࣮࣭ࣺ();
    }

    public double ㅤࣦࣨࣻ(int var1) {
        this.ㅤࣺ࣪ࣼ();
        return this.ㅤ࣮࣭ࣺ == EnergyAccount.ㅤࣦࣵࣥ ? 0.0 : ㅤ࣮ࣧ࣫.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ, this.ㅤࣹࣦ࣪, var1);
    }

    public boolean ㅤࣦࣵࣥ(BigInteger var1, int var2) {
        return this.ㅤࣦࣵࣥ(var1, var2, false);
    }

    public boolean ㅤࣺ࣬ࣾ(BigInteger var1, int var2) {
        return this.ㅤࣦࣵࣥ(var1, var2, true);
    }

    private boolean ㅤࣦࣵࣥ(BigInteger var1, int var2, boolean var3) {
        this.ㅤࣺ࣪ࣼ();
        if (this.ㅤ࣮࣭ࣺ != EnergyAccount.ㅤࣦࣵࣥ && this.ㅤࣹࣦ࣪.ㅤࣩ࣭ࣨ >= 0) {
            long var4;
            if ((var4 = this.ㅤࣹࣦ࣪.ㅤࣱࣳࣥ(this.ㅤ࣭ࣩࣶ)) > 0L && !ㅤࣽࣴࣽ.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ, this.ㅤࣹࣦ࣪, var1.add(BigInteger.valueOf(var4)), this.ㅤ࣮ࣽࣨ, false, this.ㅤ࣭ࣩࣶ)) {
                return false;
            }

            boolean var6;
            if ((var6 = ㅤࣽࣴࣽ.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ, this.ㅤࣹࣦ࣪, var1, this.ㅤ࣮ࣽࣨ, var3, this.ㅤ࣭ࣩࣶ)) && var3) {
                this.ㅤࣺ࣪ࣼ.ㅤࣦࣵࣥ(var1.bitLength() > 63 ? 9223372036854775807L : var1.longValue());
            }

            return var6;
        } else {
            return false;
        }
    }

    public void release() {
        if (WirelessGrid.ㅤࣱࣳࣥ()) {
            if (this.ㅤ࣭ࣤࣳ.level() instanceof ServerLevel) {
                if ((ㅤ࣬ࣾࣨ.getAndAccumulate(this, 64, EnergyPort.ㅤ࣯ࣩࣥ.ㅤ࣭ࣤࣳ) & 1) == 0) {
                    WirelessGrid.ㅤࣦࣵࣥ(this);
                }
            }
        } else {
            if (this.ㅤࣩ࣭ࣨ != 0) {
                ㅤ࣬ࣾࣨ.getAndAccumulate(this, 0, EnergyPort.ㅤ࣯ࣩࣥ.ㅤࣰࣥࣳ);
            }

            this.ㅤࣳࣥࣸ();
        }
    }

    private void ㅤࣳࣥࣸ() {
        this.ㅤࣶࣵࣤ.ㅤࣺ࣬ࣾ();
        Waiter var1 = this.ㅤࣲࣦࣵ;
        if (this.ㅤࣲࣦࣵ != null) {
            var1.cancel();
        }

        this.ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪ = null;
        this.ㅤࣺ࣪ࣼ();
        if (this.ㅤ࣮࣭ࣺ != EnergyAccount.ㅤࣦࣵࣥ) {
            if (this.ㅤࣶࣻࣧ.ㅤࣦࣨࣻ > 0L) {
                this.ㅤࣶࣻࣧ.ㅤࣦࣨࣻ(this.ㅤࣥࣼࣷ(this.ㅤࣶࣻࣧ.ㅤࣦࣨࣻ, Math.max(this.ㅤࣶࣻࣧ.ㅤ࣯ࣴ࣪, 0)));
            }

            this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(this.ㅤࣹࣦ࣪, this.ㅤࣶࣻࣧ.ㅤࣦࣵࣥ, Math.max(0L, this.ㅤࣶࣻࣧ.ㅤࣦࣨࣻ), this.ㅤ࣮ࣽࣨ);
        }

        this.ㅤࣳࣥࣸ.ㅤ࣮࣭ࣺ();
        this.ㅤࣶࣻࣧ.ㅤ࣮࣭ࣺ();
        this.ㅤࣶࣻࣧ();
        if (this.ㅤࣥࣼࣷ != null) {
            this.ㅤࣥࣼࣷ.ㅤࣺ࣬ࣾ(this);
        }

        this.ㅤ࣮࣭ࣺ = EnergyAccount.ㅤࣦࣵࣥ;
        this.ㅤࣹࣦ࣪ = GridNode.ㅤ࣯ࣴ࣪;
        this.ㅤࣲࣶࣥ = null;
        this.ㅤࣩࣴࣻ = -1;
        this.ㅤࣹ࣪ࣵ = true;
        this.ㅤ࣫ࣼࣴ = false;
        this.ㅤࣦࣨࣻ = -1;
        this.ㅤࣱࣾࣧ = 0;
        this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ();
    }

    public double ㅤࣩࣴࣻ() {
        return this.ㅤࣺ࣪ࣼ.ㅤࣦࣵࣥ();
    }

    public double ㅤ࣮ࣽࣨ() {
        return this.ㅤࣺ࣪ࣼ.ㅤࣺ࣬ࣾ();
    }

    boolean ㅤࣹ࣪ࣵ() {
        return this.ㅤࣶࣹࣳ.ㅤࣺ࣬ࣾ() || this.ㅤࣺ࣪ࣼ.ㅤࣺ࣬ࣾ() > 0.0;
    }

    private void ㅤࣺ࣪ࣼ() {
        if (this.ㅤࣩࣴࣻ != this.ㅤ࣮࣭ࣺ.ㅤ࣮࣭ࣺ | this.ㅤ࣭ࣤࣳ.owner() != this.ㅤࣲࣶࣥ) {
            this.ㅤࣶࣹࣳ();
        }
    }

    private void ㅤࣶࣹࣳ() {
        UUID var1 = this.ㅤ࣭ࣤࣳ.owner();
        EnergyAccount var2 = EnergyAccount.ㅤࣦࣵࣥ;
        GridNode var3 = GridNode.ㅤ࣯ࣴ࣪;
        Level var4 = this.ㅤ࣭ࣤࣳ.level();
        if (var1 != null && var4 instanceof ServerLevel && (var2 = WirelessGrid.accountOf(var1)) != EnergyAccount.ㅤࣦࣵࣥ) {
            var3 = var2.ㅤࣦࣵࣥ(var4.dimension());
        }

        if (this.ㅤ࣮࣭ࣺ != var2 && WirelessGrid.ㅤࣱࣳࣥ()) {
            this.ㅤࣥࣼࣷ(128);
        } else {
            this.ㅤࣲࣶࣥ = var1;
            if (this.ㅤ࣮࣭ࣺ != var2) {
                this.ㅤࣶࣻࣧ();
                this.ㅤࣳࣥࣸ.ㅤ࣮࣭ࣺ();
                if (this.ㅤ࣯ࣴ࣪.ㅤ࣯ࣴ࣪ != null) {
                    this.ㅤࣶࣵࣤ();
                }

                if (this.ㅤࣥࣼࣷ != null) {
                    this.ㅤࣥࣼࣷ.ㅤࣺ࣬ࣾ(this);
                }

                this.ㅤ࣮࣭ࣺ = var2;
                this.ㅤࣶࣹࣳ.ㅤࣦࣵࣥ();
                if (!this.ㅤࣹ࣪ࣵ && var2 != EnergyAccount.ㅤࣦࣵࣥ && var4 instanceof ServerLevel var5 && this.ㅤ࣭ࣤࣳ.machine() != null) {
                    ㅤࣰ࣪ࣻ.ㅤࣦࣵࣥ(var5).ㅤࣦࣵࣥ(this);
                }
            }

            this.ㅤࣹࣦ࣪ = var3;
            if (var3 != GridNode.ㅤ࣯ࣴ࣪) {
                this.ㅤࣱࣾࣧ = 0;
            }

            this.ㅤ࣮ࣽࣨ = this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ();
            this.ㅤࣩࣴࣻ = var2.ㅤ࣮࣭ࣺ;
        }
    }

    @FunctionalInterface
    public interface ㅤࣩࣶࣤ {
        int serve(EnergyPort var1);
    }

    static final class ㅤ࣯ࣩࣥ {
        static final int ㅤࣦࣵࣥ = 1;
        static final int ㅤࣺ࣬ࣾ = 2;
        static final int ㅤ࣮࣭ࣺ = 4;
        static final int ㅤࣦࣨࣻ = 8;
        static final int ㅤ࣯ࣴ࣪ = 16;
        static final int ㅤࣱࣳࣥ = 32;
        static final int ㅤࣥࣼࣷ = 64;
        static final int ㅤࣹࣳࣷ = 128;
        static final int ㅤࣲ࣯ࣣ = 174;
        static final IntBinaryOperator ㅤࣲࣦࣻ = (var0, var1) -> var0 | var1 | 1;
        static final IntBinaryOperator ㅤ࣭ࣤࣳ = (var0, var1) -> ㅤࣦࣵࣥ(var0) | var1 | 1;
        static final IntBinaryOperator ㅤࣰࣥࣳ = (var0, var1) -> ㅤࣦࣵࣥ(var0) & -65;
        static final IntBinaryOperator ㅤ࣭ࣩࣶ = (var0, var1) -> var0 & -65;

        private ㅤ࣯ࣩࣥ() {
        }

        private static int ㅤࣦࣵࣥ(int var0) {
            return var0 & -175 | ((var0 & 32) != 0 ? 16 : 0);
        }
    }

    public interface ㅤࣩࣸࣻ {
        @Nullable
        UUID owner();

        @Nullable
        Level level();

        @Nullable
        default MetaMachine machine() {
            return null;
        }

        default void ㅤࣦࣨࣻ() {
        }
    }
}
