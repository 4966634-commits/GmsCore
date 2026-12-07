package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class xks extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final xks zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private ecs zzj;
    private ecs zzk;

    static {
        xks xksVar = new xks();
        zzb = xksVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(xks.class, xksVar);
    }

    public static xks F() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new xks();
        }
        rhq rhqVar = null;
        if (i2 == 4) {
            return new vgs(rhqVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final ecs C() {
        ecs ecsVar = this.zzk;
        return ecsVar == null ? ecs.J() : ecsVar;
    }

    public final ecs D() {
        ecs ecsVar = this.zzj;
        return ecsVar == null ? ecs.J() : ecsVar;
    }

    public final String G() {
        return this.zzf;
    }

    public final String H() {
        return this.zzg;
    }

    public final String I() {
        return this.zzh;
    }

    public final String J() {
        return this.zzi;
    }

    public final String K() {
        return this.zze;
    }
}
