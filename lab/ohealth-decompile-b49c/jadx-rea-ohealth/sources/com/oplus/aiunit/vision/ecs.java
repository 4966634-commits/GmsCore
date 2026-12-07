package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class ecs extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final ecs zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    static {
        ecs ecsVar = new ecs();
        zzb = ecsVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(ecs.class, ecsVar);
    }

    public static ecs J() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new ecs();
        }
        rhq rhqVar = null;
        if (i2 == 4) {
            return new f7s(rhqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int C() {
        return this.zzg;
    }

    public final int D() {
        return this.zzh;
    }

    public final int E() {
        return this.zzi;
    }

    public final int F() {
        return this.zzf;
    }

    public final int G() {
        return this.zzj;
    }

    public final int H() {
        return this.zze;
    }

    public final boolean K() {
        return this.zzk;
    }
}
