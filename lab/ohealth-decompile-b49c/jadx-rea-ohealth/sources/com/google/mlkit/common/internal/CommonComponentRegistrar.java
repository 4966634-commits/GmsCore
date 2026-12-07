package com.google.mlkit.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_common.zzaf;
import com.google.firebase.components.ComponentRegistrar;
import com.oplus.aiunit.vision.awg;
import com.oplus.aiunit.vision.hac;
import com.oplus.aiunit.vision.hfi;
import com.oplus.aiunit.vision.hm3;
import com.oplus.aiunit.vision.iac;
import com.oplus.aiunit.vision.l83;
import com.oplus.aiunit.vision.nj5;
import com.oplus.aiunit.vision.o27;
import com.oplus.aiunit.vision.pcc;
import com.oplus.aiunit.vision.sa3;
import com.oplus.aiunit.vision.tl3;
import com.oplus.aiunit.vision.ulr;
import java.util.List;

/* loaded from: classes4.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public final List getComponents() {
        return zzaf.zzi(hfi.b, tl3.e(pcc.class).b(nj5.l(hac.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.lhq
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return new pcc((hac) cm3Var.a(hac.class));
            }
        }).d(), tl3.e(iac.class).f(new hm3() { // from class: com.oplus.aiunit.vision.yrq
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return new iac();
            }
        }).d(), tl3.e(awg.class).b(nj5.o(awg.a.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.ryq
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return new awg(cm3Var.d(awg.a.class));
            }
        }).d(), tl3.e(o27.class).b(nj5.n(iac.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.y4r
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return new o27(cm3Var.e(iac.class));
            }
        }).d(), tl3.e(l83.class).f(new hm3() { // from class: com.oplus.aiunit.vision.iar
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return l83.a();
            }
        }).d(), tl3.e(sa3.class).b(nj5.l(l83.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.hgr
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return new sa3((l83) cm3Var.a(l83.class));
            }
        }).d(), tl3.e(ulr.class).b(nj5.l(hac.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.tlr
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return new ulr((hac) cm3Var.a(hac.class));
            }
        }).d(), tl3.m(awg.a.class).b(nj5.n(ulr.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.wrr
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return new awg.a(hf4.class, cm3Var.e(ulr.class));
            }
        }).d());
    }
}
