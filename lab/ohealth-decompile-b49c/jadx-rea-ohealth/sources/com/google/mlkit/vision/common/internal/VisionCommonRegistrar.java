package com.google.mlkit.vision.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_common.zzp;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.vision.common.internal.a;
import com.oplus.aiunit.vision.hm3;
import com.oplus.aiunit.vision.nj5;
import com.oplus.aiunit.vision.tl3;
import java.util.List;

/* loaded from: classes4.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public final List getComponents() {
        return zzp.zzi(tl3.e(a.class).b(nj5.o(a.C0258a.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.lgr
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return new com.google.mlkit.vision.common.internal.a(cm3Var.d(a.C0258a.class));
            }
        }).d());
    }
}
