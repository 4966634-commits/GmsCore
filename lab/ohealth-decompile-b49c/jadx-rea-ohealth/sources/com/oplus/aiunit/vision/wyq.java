package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;
import java.util.List;

/* loaded from: classes4.dex */
public final class wyq extends com.google.android.gms.internal.mlkit_vision_barcode_bundled.o implements bjr {
    private static final wyq zzb;
    private byte zzA = 2;
    private int zzd;
    private int zze;
    private zzdf zzf;
    private String zzg;
    private sjq zzh;
    private int zzi;
    private ars zzj;
    private d2t zzk;
    private com.google.android.gms.internal.mlkit_vision_barcode_bundled.g zzl;
    private xlq zzm;
    private aoq zzn;
    private tmq zzo;
    private e7t zzp;
    private xks zzq;
    private jvs zzr;
    private z1s zzs;
    private odr zzt;
    private tcr zzu;
    private String zzv;
    private odr zzw;
    private boolean zzx;
    private double zzy;
    private zzdf zzz;

    static {
        wyq wyqVar = new wyq();
        zzb = wyqVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.v(wyq.class, wyqVar);
    }

    public wyq() {
        zzdf zzdfVar = zzdf.zzb;
        this.zzf = zzdfVar;
        this.zzg = "";
        this.zzt = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.p();
        this.zzu = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.o();
        this.zzv = "";
        this.zzw = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.p();
        this.zzx = true;
        this.zzz = zzdfVar;
    }

    public static /* synthetic */ void R(wyq wyqVar, int i, blq blqVar) {
        blqVar.getClass();
        odr odrVar = wyqVar.zzt;
        if (!odrVar.zzc()) {
            wyqVar.zzt = com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.q(odrVar);
        }
        wyqVar.zzt.set(i, blqVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.o
    public final Object B(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzA);
        }
        if (i2 == 2) {
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.s(zzb, "\u0004\u0016\u0000\u0001\u0001\u0017\u0016\u0000\u0003\u000b\u0001ᴌ\u0000\u0002ᔊ\u0001\u0003ᔈ\u0002\u0004ᴌ\u0004\u0005ᐉ\u0005\u0006ဉ\u0006\u0007ဉ\u0007\bᐉ\b\tᐉ\t\nᐉ\n\u000bЛ\fဈ\u000f\rЛ\u000eည\u0012\u000fᐉ\u000b\u0010ဉ\f\u0011ဉ\r\u0012\u0016\u0013ဉ\u000e\u0014ဇ\u0010\u0015က\u0011\u0017ဉ\u0003", new Object[]{"zzd", "zze", b5r.a, "zzf", "zzg", "zzi", mgr.a, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzt", blq.class, "zzv", "zzw", blq.class, "zzz", "zzp", "zzq", "zzr", "zzu", "zzs", "zzx", "zzy", "zzh"});
        }
        if (i2 == 3) {
            return new wyq();
        }
        rhq rhqVar = null;
        if (i2 == 4) {
            return new dsq(rhqVar);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzA = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int C() {
        int iA = xlr.a(this.zzi);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final int D() {
        return this.zzt.size();
    }

    public final com.google.android.gms.internal.mlkit_vision_barcode_bundled.g E() {
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.g gVar = this.zzl;
        return gVar == null ? com.google.android.gms.internal.mlkit_vision_barcode_bundled.g.D() : gVar;
    }

    public final xks G() {
        xks xksVar = this.zzq;
        return xksVar == null ? xks.F() : xksVar;
    }

    public final ars H() {
        ars arsVar = this.zzj;
        return arsVar == null ? ars.E() : arsVar;
    }

    public final jvs I() {
        jvs jvsVar = this.zzr;
        return jvsVar == null ? jvs.D() : jvsVar;
    }

    public final d2t J() {
        d2t d2tVar = this.zzk;
        return d2tVar == null ? d2t.D() : d2tVar;
    }

    public final e7t K() {
        e7t e7tVar = this.zzp;
        return e7tVar == null ? e7t.F() : e7tVar;
    }

    public final xlq L() {
        xlq xlqVar = this.zzm;
        return xlqVar == null ? xlq.D() : xlqVar;
    }

    public final tmq M() {
        tmq tmqVar = this.zzo;
        return tmqVar == null ? tmq.D() : tmqVar;
    }

    public final aoq N() {
        aoq aoqVar = this.zzn;
        return aoqVar == null ? aoq.D() : aoqVar;
    }

    public final zzdf O() {
        return this.zzf;
    }

    public final String P() {
        return this.zzg;
    }

    public final List Q() {
        return this.zzt;
    }

    public final boolean S() {
        return (this.zzd & 4096) != 0;
    }

    public final boolean T() {
        return (this.zzd & 32) != 0;
    }

    public final boolean U() {
        return (this.zzd & 8192) != 0;
    }

    public final boolean V() {
        return (this.zzd & 64) != 0;
    }

    public final boolean W() {
        return (this.zzd & 2048) != 0;
    }

    public final boolean X() {
        return (this.zzd & 128) != 0;
    }

    public final boolean Y() {
        return (this.zzd & 256) != 0;
    }

    public final boolean Z() {
        return (this.zzd & 1024) != 0;
    }

    public final boolean a0() {
        return (this.zzd & 512) != 0;
    }

    public final int b0() {
        int iA = jar.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
