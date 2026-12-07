package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.u1;
import com.oplus.aiunit.vision.bis;
import com.oplus.aiunit.vision.fes;
import com.oplus.aiunit.vision.gwr;
import com.oplus.aiunit.vision.h6s;
import com.oplus.aiunit.vision.jas;
import com.oplus.aiunit.vision.jds;
import com.oplus.aiunit.vision.kks;
import com.oplus.aiunit.vision.rhs;
import com.oplus.aiunit.vision.t1s;
import com.oplus.aiunit.vision.x2s;
import com.oplus.aiunit.vision.yds;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class x1<T> implements yds<T> {
    public final jas a;
    public final rhs<?, ?> b;
    public final boolean c;
    public final t1s<?> d;

    public x1(rhs<?, ?> rhsVar, t1s<?> t1sVar, jas jasVar) {
        this.b = rhsVar;
        this.c = t1sVar.e(jasVar);
        this.d = t1sVar;
        this.a = jasVar;
    }

    public static <T> x1<T> e(rhs<?, ?> rhsVar, t1s<?> t1sVar, jas jasVar) {
        return new x1<>(rhsVar, t1sVar, jasVar);
    }

    @Override // com.oplus.aiunit.vision.yds
    public final void a(T t, kks kksVar) throws IOException {
        Iterator itP = this.d.b(t).p();
        while (itP.hasNext()) {
            Map.Entry entry = (Map.Entry) itP.next();
            x2s x2sVar = (x2s) entry.getKey();
            if (x2sVar.zzc() != zzmy.MESSAGE || x2sVar.zze() || x2sVar.zzd()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof h6s) {
                kksVar.i(x2sVar.zza(), ((h6s) entry).a().c());
            } else {
                kksVar.i(x2sVar.zza(), entry.getValue());
            }
        }
        rhs<?, ?> rhsVar = this.b;
        rhsVar.d(rhsVar.k(t), kksVar);
    }

    @Override // com.oplus.aiunit.vision.yds
    public final boolean b(T t) {
        return this.d.b(t).s();
    }

    @Override // com.oplus.aiunit.vision.yds
    public final void c(T t, T t2) {
        fes.n(this.b, t, t2);
        if (this.c) {
            fes.l(this.d, t, t2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a1, code lost:
    
        if (r12 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a3, code lost:
    
        r6.e((r11 << 3) | 2, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a9, code lost:
    
        r12 = r13;
        r11 = r3;
        r13 = r5;
        r14 = r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1 A[EDGE_INSN: B:58:0x00a1->B:35:0x00a1 BREAK  A[LOOP:1: B:18:0x0059->B:63:0x0059], SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.yds
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(T t, byte[] bArr, int i, int i2, gwr gwrVar) throws IOException {
        int iP;
        u1 u1Var = (u1) t;
        bis bisVarL = u1Var.zzb;
        if (bisVarL == bis.k()) {
            bisVarL = bis.l();
            u1Var.zzb = bisVarL;
        }
        bis bisVar = bisVarL;
        ((u1.b) t).E();
        u1.d dVar = null;
        while (i < i2) {
            int iP2 = o1.p(bArr, i, gwrVar);
            int i3 = gwrVar.a;
            if (i3 == 11) {
                byte[] bArr2 = bArr;
                int i4 = i2;
                gwr gwrVar2 = gwrVar;
                int i5 = 0;
                zzhx zzhxVar = null;
                while (true) {
                    if (iP2 >= i4) {
                        iP = iP2;
                        break;
                    }
                    iP = o1.p(bArr2, iP2, gwrVar2);
                    int i6 = gwrVar2.a;
                    int i7 = i6 >>> 3;
                    int i8 = i6 & 7;
                    if (i7 != 2) {
                        if (i7 == 3) {
                            if (dVar != null) {
                                jds.a();
                                throw new NoSuchMethodError();
                            }
                            if (i8 == 2) {
                                iP2 = o1.k(bArr2, iP, gwrVar2);
                                zzhxVar = (zzhx) gwrVar2.c;
                            }
                        }
                        if (i6 != 12) {
                            break;
                        } else {
                            iP2 = o1.b(i6, bArr2, iP, i4, gwrVar2);
                        }
                    } else if (i8 == 0) {
                        iP2 = o1.p(bArr2, iP, gwrVar2);
                        i5 = gwrVar2.a;
                        dVar = (u1.d) this.d.c(gwrVar2.d, this.a, i5);
                    } else if (i6 != 12) {
                    }
                }
            } else if ((i3 & 7) == 2) {
                dVar = (u1.d) this.d.c(gwrVar.d, this.a, i3 >>> 3);
                if (dVar != null) {
                    jds.a();
                    throw new NoSuchMethodError();
                }
                i = o1.d(i3, bArr, iP2, i2, bisVar, gwrVar);
            } else {
                i = o1.b(i3, bArr, iP2, i2, gwrVar);
            }
        }
        if (i != i2) {
            throw zzjt.zzg();
        }
    }

    @Override // com.oplus.aiunit.vision.yds
    public final int zza(T t) {
        rhs<?, ?> rhsVar = this.b;
        int iE = rhsVar.e(rhsVar.k(t));
        return this.c ? iE + this.d.b(t).a() : iE;
    }

    @Override // com.oplus.aiunit.vision.yds
    public final int zzb(T t) {
        int iHashCode = this.b.k(t).hashCode();
        return this.c ? (iHashCode * 53) + this.d.b(t).hashCode() : iHashCode;
    }

    @Override // com.oplus.aiunit.vision.yds
    public final void zzc(T t) {
        this.b.l(t);
        this.d.g(t);
    }

    @Override // com.oplus.aiunit.vision.yds
    public final boolean zzb(T t, T t2) {
        if (!this.b.k(t).equals(this.b.k(t2))) {
            return false;
        }
        if (this.c) {
            return this.d.b(t).equals(this.d.b(t2));
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.yds
    public final T zza() {
        jas jasVar = this.a;
        if (jasVar instanceof u1) {
            return (T) ((u1) jasVar).x();
        }
        return (T) jasVar.b().zzah();
    }
}
