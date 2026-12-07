package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class b6t extends qiq {
    public com.google.android.gms.internal.measurement.e0 g;
    public final /* synthetic */ vws h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6t(vws vwsVar, String str, int i, com.google.android.gms.internal.measurement.e0 e0Var) {
        super(str, i);
        this.h = vwsVar;
        this.g = e0Var;
    }

    @Override // com.oplus.aiunit.vision.qiq
    public final int a() {
        return this.g.J();
    }

    @Override // com.oplus.aiunit.vision.qiq
    public final boolean i() {
        return this.g.S();
    }

    @Override // com.oplus.aiunit.vision.qiq
    public final boolean j() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(Long l, Long l2, com.google.android.gms.internal.measurement.y0 y0Var, long j, vsq vsqVar, boolean z) {
        Boolean boolE;
        Object[] objArr = yns.a() && this.h.b().A(this.a, cuq.k0);
        long j2 = this.g.R() ? vsqVar.e : j;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        Boolean bool = null;
        if (this.h.zzj().x(2)) {
            this.h.zzj().F().d("Evaluating filter. audience, filter, event", Integer.valueOf(this.b), this.g.T() ? Integer.valueOf(this.g.J()) : null, this.h.d().c(this.g.N()));
            this.h.zzj().F().b("Filter definition", this.h.j().E(this.g));
        }
        if (!this.g.T() || this.g.J() > 256) {
            this.h.zzj().G().c("Invalid event filter ID. appId, id", nkr.q(this.a), String.valueOf(this.g.T() ? Integer.valueOf(this.g.J()) : null));
            return false;
        }
        Object[] objArr2 = this.g.P() || this.g.Q() || this.g.R();
        if (z && objArr2 != true) {
            this.h.zzj().F().c("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.b), this.g.T() ? Integer.valueOf(this.g.J()) : null);
            return true;
        }
        com.google.android.gms.internal.measurement.e0 e0Var = this.g;
        String strA0 = y0Var.a0();
        if (!e0Var.S()) {
            HashSet hashSet = new HashSet();
            Iterator<com.google.android.gms.internal.measurement.f0> it = e0Var.O().iterator();
            while (true) {
                if (!it.hasNext()) {
                    ArrayMap arrayMap = new ArrayMap();
                    Iterator<com.google.android.gms.internal.measurement.a1> it2 = y0Var.b0().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            Iterator<com.google.android.gms.internal.measurement.f0> it3 = e0Var.O().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                com.google.android.gms.internal.measurement.f0 next = it3.next();
                                boolean z2 = next.M() && next.L();
                                String strK = next.K();
                                if (strK.isEmpty()) {
                                    this.h.zzj().G().b("Event has empty param name. event", this.h.d().c(strA0));
                                    break;
                                }
                                Object obj = arrayMap.get(strK);
                                if (obj instanceof Long) {
                                    if (!next.N()) {
                                        this.h.zzj().G().c("No number filter for long param. event, param", this.h.d().c(strA0), this.h.d().f(strK));
                                        break;
                                    }
                                    Boolean boolC = qiq.c(((Long) obj).longValue(), next.I());
                                    if (boolC == null) {
                                        break;
                                    }
                                    if (boolC.booleanValue() == z2) {
                                        bool = Boolean.FALSE;
                                        break;
                                    }
                                } else if (obj instanceof Double) {
                                    if (!next.N()) {
                                        this.h.zzj().G().c("No number filter for double param. event, param", this.h.d().c(strA0), this.h.d().f(strK));
                                        break;
                                    }
                                    Boolean boolB = qiq.b(((Double) obj).doubleValue(), next.I());
                                    if (boolB == null) {
                                        break;
                                    }
                                    if (boolB.booleanValue() == z2) {
                                        bool = Boolean.FALSE;
                                        break;
                                    }
                                } else if (obj instanceof String) {
                                    if (!next.P()) {
                                        if (!next.N()) {
                                            this.h.zzj().G().c("No filter for String param. event, param", this.h.d().c(strA0), this.h.d().f(strK));
                                            break;
                                        }
                                        String str = (String) obj;
                                        if (!com.google.android.gms.measurement.internal.o.b0(str)) {
                                            this.h.zzj().G().c("Invalid param value for number filter. event, param", this.h.d().c(strA0), this.h.d().f(strK));
                                            break;
                                        }
                                        boolE = qiq.e(str, next.I());
                                    } else {
                                        boolE = qiq.g((String) obj, next.J(), this.h.zzj());
                                    }
                                    if (boolE == null) {
                                        break;
                                    }
                                    if (boolE.booleanValue() == z2) {
                                        bool = Boolean.FALSE;
                                        break;
                                    }
                                } else if (obj == null) {
                                    this.h.zzj().F().c("Missing param for filter. event, param", this.h.d().c(strA0), this.h.d().f(strK));
                                    bool = Boolean.FALSE;
                                } else {
                                    this.h.zzj().G().c("Unknown param type. event, param", this.h.d().c(strA0), this.h.d().f(strK));
                                }
                            }
                        } else {
                            com.google.android.gms.internal.measurement.a1 next2 = it2.next();
                            if (hashSet.contains(next2.b0())) {
                                if (!next2.g0()) {
                                    if (!next2.e0()) {
                                        if (!next2.i0()) {
                                            this.h.zzj().G().c("Unknown value for param. event, param", this.h.d().c(strA0), this.h.d().f(next2.b0()));
                                            break;
                                        }
                                        arrayMap.put(next2.b0(), next2.c0());
                                    } else {
                                        arrayMap.put(next2.b0(), next2.e0() ? Double.valueOf(next2.E()) : null);
                                    }
                                } else {
                                    arrayMap.put(next2.b0(), next2.g0() ? Long.valueOf(next2.V()) : null);
                                }
                            }
                        }
                    }
                } else {
                    com.google.android.gms.internal.measurement.f0 next3 = it.next();
                    if (next3.K().isEmpty()) {
                        this.h.zzj().G().b("null or empty param name in filter. event", this.h.d().c(strA0));
                        break;
                    }
                    hashSet.add(next3.K());
                }
            }
        } else {
            Boolean boolC2 = qiq.c(j2, e0Var.M());
            if (boolC2 != null) {
                if (!boolC2.booleanValue()) {
                    bool = Boolean.FALSE;
                }
            }
        }
        this.h.zzj().F().b("Event filter result", bool == null ? AbstractJsonLexerKt.NULL : bool);
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.c = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.d = bool2;
        if (objArr2 != false && y0Var.e0()) {
            Long lValueOf = Long.valueOf(y0Var.W());
            if (this.g.Q()) {
                if (objArr != false && this.g.S()) {
                    lValueOf = l;
                }
                this.f = lValueOf;
            } else {
                if (objArr != false && this.g.S()) {
                    lValueOf = l2;
                }
                this.e = lValueOf;
            }
        }
        return true;
    }
}
