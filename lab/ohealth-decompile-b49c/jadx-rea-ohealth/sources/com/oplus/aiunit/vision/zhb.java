package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.camera.video.AudioStats;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.TonePolarity;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.Variant;
import java.util.function.Function;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public final class zhb {
    public static boolean C(dn6 dn6Var) {
        Variant variant = dn6Var.c;
        return variant == Variant.FIDELITY || variant == Variant.CONTENT;
    }

    public static boolean D(dn6 dn6Var) {
        return dn6Var.c == Variant.MONOCHROME;
    }

    public static double F(dp8 dp8Var, dn6 dn6Var) {
        dp8 dp8VarF = dp8Var.f(M(dn6Var));
        return (!wm6.g(dp8Var.e()) || wm6.f(dp8VarF.e())) ? wm6.a(dp8VarF.e()) : wm6.a(dp8Var.e());
    }

    public static amo M(dn6 dn6Var) {
        return amo.a(dn6Var.d ? 30.0d : 80.0d);
    }

    public static /* synthetic */ Double b(zhb zhbVar, dn6 dn6Var) {
        zhbVar.getClass();
        if (C(dn6Var)) {
            return Double.valueOf(wm6.b(zhbVar.H().c.apply(dn6Var).doubleValue(), 4.5d));
        }
        if (D(dn6Var)) {
            return Double.valueOf(dn6Var.d ? AudioStats.AUDIO_AMPLITUDE_NONE : 100.0d);
        }
        return Double.valueOf(dn6Var.d ? 90.0d : 10.0d);
    }

    public static /* synthetic */ Double c(dn6 dn6Var) {
        double d = dn6Var.d ? 30.0d : 90.0d;
        if (D(dn6Var)) {
            return Double.valueOf(dn6Var.d ? 30.0d : 85.0d);
        }
        if (C(dn6Var)) {
            return Double.valueOf(F(dn6Var.g.e(y(dn6Var.g.f(), dn6Var.g.d(), d, !dn6Var.d)), dn6Var));
        }
        return Double.valueOf(d);
    }

    public static /* synthetic */ nin f(zhb zhbVar, dn6 dn6Var) {
        return new nin(zhbVar.H(), zhbVar.G(), 15.0d, TonePolarity.NEARER, false);
    }

    public static /* synthetic */ nin h(zhb zhbVar, dn6 dn6Var) {
        return new nin(zhbVar.J(), zhbVar.I(), 15.0d, TonePolarity.NEARER, false);
    }

    public static /* synthetic */ nin i(zhb zhbVar, dn6 dn6Var) {
        return new nin(zhbVar.J(), zhbVar.I(), 15.0d, TonePolarity.NEARER, false);
    }

    public static /* synthetic */ Double m(dn6 dn6Var) {
        if (D(dn6Var)) {
            return Double.valueOf(dn6Var.d ? 100.0d : AudioStats.AUDIO_AMPLITUDE_NONE);
        }
        return Double.valueOf(dn6Var.d ? 80.0d : 40.0d);
    }

    public static /* synthetic */ Double q(dn6 dn6Var) {
        if (C(dn6Var)) {
            F(dn6Var.b, dn6Var);
            dn6Var.b.e();
        }
        if (D(dn6Var)) {
            return Double.valueOf(dn6Var.d ? 85.0d : 25.0d);
        }
        return Double.valueOf(dn6Var.d ? 30.0d : 90.0d);
    }

    public static /* synthetic */ nin r(zhb zhbVar, dn6 dn6Var) {
        return new nin(zhbVar.H(), zhbVar.G(), 15.0d, TonePolarity.NEARER, false);
    }

    public static double y(double d, double d2, double d3, boolean z) {
        dp8 dp8VarA = dp8.a(d, d2, d3);
        if (dp8VarA.c() < d2) {
            double dC = dp8VarA.c();
            while (dp8VarA.c() < d2) {
                d3 += z ? -1.0d : 1.0d;
                dp8 dp8VarA2 = dp8.a(d, d2, d3);
                if (dC > dp8VarA2.c() || Math.abs(dp8VarA2.c() - d2) < 0.4d) {
                    return d3;
                }
                if (Math.abs(dp8VarA2.c() - d2) < Math.abs(dp8VarA.c() - d2)) {
                    dp8VarA = dp8VarA2;
                }
                dC = Math.max(dC, dp8VarA2.c());
            }
        }
        return d3;
    }

    @NonNull
    public wm6 A() {
        return new wm6("inverse_primary", new Function() { // from class: com.oplus.aiunit.vision.wab
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((dn6) obj).f;
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.ibb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Double.valueOf(((dn6) obj).d ? 40.0d : 80.0d);
            }
        }, false, new Function() { // from class: com.oplus.aiunit.vision.ubb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.B();
            }
        }, null, new h74(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    @NonNull
    public wm6 B() {
        return new wm6("inverse_surface", new Function() { // from class: com.oplus.aiunit.vision.jeb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((dn6) obj).i;
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.leb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Double.valueOf(((dn6) obj).d ? 90.0d : 20.0d);
            }
        }, false, null, null, null, null);
    }

    @NonNull
    public wm6 E() {
        return new wm6("on_primary_container", new Function() { // from class: com.oplus.aiunit.vision.gfb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((dn6) obj).f;
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.sfb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return zhb.b(this.a, (dn6) obj);
            }
        }, false, new Function() { // from class: com.oplus.aiunit.vision.egb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.H();
            }
        }, null, new h74(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @NonNull
    public wm6 G() {
        return new wm6("primary", new Function() { // from class: com.oplus.aiunit.vision.qgb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((dn6) obj).f;
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.chb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return zhb.m((dn6) obj);
            }
        }, true, new eeb(this), null, new h74(3.0d, 4.5d, 7.0d, 11.0d), new Function() { // from class: com.oplus.aiunit.vision.ohb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return zhb.f(this.a, (dn6) obj);
            }
        });
    }

    @NonNull
    public wm6 H() {
        return new wm6("primary_container", new Function() { // from class: com.oplus.aiunit.vision.ceb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((dn6) obj).f;
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.feb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return zhb.q((dn6) obj);
            }
        }, true, new eeb(this), null, new h74(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.oplus.aiunit.vision.heb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return zhb.r(this.a, (dn6) obj);
            }
        });
    }

    @NonNull
    public wm6 I() {
        return new wm6("secondary", new Function() { // from class: com.oplus.aiunit.vision.edb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((dn6) obj).g;
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.sdb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Double.valueOf(((dn6) obj).d ? 80.0d : 40.0d);
            }
        }, true, new eeb(this), null, new h74(3.0d, 4.5d, 7.0d, 11.0d), new Function() { // from class: com.oplus.aiunit.vision.vdb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return zhb.h(this.a, (dn6) obj);
            }
        });
    }

    @NonNull
    public wm6 J() {
        return new wm6("secondary_container", new Function() { // from class: com.oplus.aiunit.vision.tab
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((dn6) obj).g;
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.tdb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return zhb.c((dn6) obj);
            }
        }, true, new eeb(this), null, new h74(1.0d, 1.0d, 3.0d, 7.0d), new Function() { // from class: com.oplus.aiunit.vision.ueb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return zhb.i(this.a, (dn6) obj);
            }
        });
    }

    @NonNull
    public wm6 K() {
        return new wm6("surface_bright", new Function() { // from class: com.oplus.aiunit.vision.gcb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((dn6) obj).i;
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.scb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Double.valueOf(((dn6) obj).d ? 24.0d : 98.0d);
            }
        }, true, null, null, null, null);
    }

    @NonNull
    public wm6 L() {
        return new wm6("surface_dim", new Function() { // from class: com.oplus.aiunit.vision.xdb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((dn6) obj).i;
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.zdb
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Double.valueOf(((dn6) obj).d ? 6.0d : 87.0d);
            }
        }, true, null, null, null, null);
    }

    @NonNull
    public wm6 z(@NonNull dn6 dn6Var) {
        return dn6Var.d ? K() : L();
    }
}
