package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.c9r;
import com.oplus.aiunit.vision.dnr;
import com.oplus.aiunit.vision.eqr;
import com.oplus.aiunit.vision.g9r;
import com.oplus.aiunit.vision.h3r;
import com.oplus.aiunit.vision.hbr;
import com.oplus.aiunit.vision.ier;
import com.oplus.aiunit.vision.m8r;
import com.oplus.aiunit.vision.qtr;
import com.oplus.aiunit.vision.xir;
import com.oplus.aiunit.vision.ypr;
import com.oplus.aiunit.vision.zjr;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class t implements dnr {
    public final xir a;
    public final ypr b;
    public final boolean c;
    public final m8r d;

    public t(ypr yprVar, m8r m8rVar, xir xirVar) {
        this.b = yprVar;
        this.c = xirVar instanceof n;
        this.d = m8rVar;
        this.a = xirVar;
    }

    public static t f(ypr yprVar, m8r m8rVar, xir xirVar) {
        return new t(yprVar, m8rVar, xirVar);
    }

    @Override // com.oplus.aiunit.vision.dnr
    public final void a(Object obj) {
        this.b.a(obj);
        this.d.a(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b8 A[EDGE_INSN: B:61:0x00b8->B:33:0x00b8 BREAK  A[LOOP:1: B:17:0x0064->B:64:0x0064], SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.dnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj, byte[] bArr, int i, int i2, h3r h3rVar) throws IOException {
        int iJ;
        o oVar = (o) obj;
        eqr eqrVarF = oVar.zzc;
        if (eqrVarF == eqr.c()) {
            eqrVarF = eqr.f();
            oVar.zzc = eqrVarF;
        }
        eqr eqrVar = eqrVarF;
        g9r g9rVarC = ((n) obj).C();
        hbr hbrVarB = null;
        while (i < i2) {
            int iJ2 = i.j(bArr, i, h3rVar);
            int i3 = h3rVar.a;
            if (i3 == 11) {
                int i4 = i2;
                h3r h3rVar2 = h3rVar;
                int i5 = 0;
                zzdf zzdfVar = null;
                while (true) {
                    if (iJ2 >= i4) {
                        iJ = iJ2;
                        break;
                    }
                    iJ = i.j(bArr, iJ2, h3rVar2);
                    int i6 = h3rVar2.a;
                    int i7 = i6 >>> 3;
                    int i8 = i6 & 7;
                    if (i7 != 2) {
                        if (i7 == 3) {
                            if (hbrVarB != null) {
                                iJ2 = i.e(zjr.a().b(hbrVarB.a.getClass()), bArr, iJ, i4, h3rVar2);
                                g9rVarC.i(hbrVarB.b, h3rVar2.c);
                            } else if (i8 == 2) {
                                iJ2 = i.a(bArr, iJ, h3rVar2);
                                zzdfVar = (zzdf) h3rVar2.c;
                            }
                        }
                        if (i6 != 12) {
                            break;
                        } else {
                            iJ2 = i.p(i6, bArr, iJ, i4, h3rVar2);
                        }
                    } else if (i8 == 0) {
                        iJ2 = i.j(bArr, iJ, h3rVar2);
                        i5 = h3rVar2.a;
                        hbrVarB = h3rVar2.d.b(this.a, i5);
                    } else if (i6 != 12) {
                    }
                }
                if (zzdfVar != null) {
                    eqrVar.j((i5 << 3) | 2, zzdfVar);
                }
                i = iJ;
                i2 = i4;
                h3rVar = h3rVar2;
            } else if ((i3 & 7) == 2) {
                hbrVarB = h3rVar.d.b(this.a, i3 >>> 3);
                if (hbrVarB != null) {
                    i = i.e(zjr.a().b(hbrVarB.a.getClass()), bArr, iJ2, i2, h3rVar);
                    g9rVarC.i(hbrVarB.b, h3rVar.c);
                } else {
                    i = i.i(i3, bArr, iJ2, i2, eqrVar, h3rVar);
                }
            } else {
                i = i.p(i3, bArr, iJ2, i2, h3rVar);
            }
        }
        if (i != i2) {
            throw new zzer("Failed to parse the message.");
        }
    }

    @Override // com.oplus.aiunit.vision.dnr
    public final void c(Object obj, Object obj2) {
        x.u(this.b, obj, obj2);
        if (this.c) {
            x.t(this.d, obj, obj2);
        }
    }

    @Override // com.oplus.aiunit.vision.dnr
    public final boolean d(Object obj, Object obj2) {
        if (!((o) obj).zzc.equals(((o) obj2).zzc)) {
            return false;
        }
        if (this.c) {
            return ((n) obj).zzb.equals(((n) obj2).zzb);
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.dnr
    public final void e(Object obj, qtr qtrVar) throws IOException {
        Iterator itF = ((n) obj).zzb.f();
        while (itF.hasNext()) {
            Map.Entry entry = (Map.Entry) itF.next();
            c9r c9rVar = (c9r) entry.getKey();
            if (c9rVar.zze() != zzhg.MESSAGE) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            c9rVar.zzg();
            c9rVar.zzf();
            if (entry instanceof ier) {
                qtrVar.n(c9rVar.zza(), ((ier) entry).a().b());
            } else {
                qtrVar.n(c9rVar.zza(), entry.getValue());
            }
        }
        ((o) obj).zzc.k(qtrVar);
    }

    @Override // com.oplus.aiunit.vision.dnr
    public final int zza(Object obj) {
        int iB = ((o) obj).zzc.b();
        return this.c ? iB + ((n) obj).zzb.b() : iB;
    }

    @Override // com.oplus.aiunit.vision.dnr
    public final int zzb(Object obj) {
        int iHashCode = ((o) obj).zzc.hashCode();
        return this.c ? (iHashCode * 53) + ((n) obj).zzb.a.hashCode() : iHashCode;
    }

    @Override // com.oplus.aiunit.vision.dnr
    public final Object zze() {
        xir xirVar = this.a;
        return xirVar instanceof o ? ((o) xirVar).k() : xirVar.zzZ().zzk();
    }

    @Override // com.oplus.aiunit.vision.dnr
    public final boolean zzk(Object obj) {
        return ((n) obj).zzb.k();
    }
}
