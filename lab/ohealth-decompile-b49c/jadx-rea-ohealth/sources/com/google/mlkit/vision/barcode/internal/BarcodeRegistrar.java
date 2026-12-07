package com.google.mlkit.vision.barcode.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;
import com.google.firebase.components.ComponentRegistrar;
import com.oplus.aiunit.vision.exr;
import com.oplus.aiunit.vision.hac;
import com.oplus.aiunit.vision.hm3;
import com.oplus.aiunit.vision.nj5;
import com.oplus.aiunit.vision.o27;
import com.oplus.aiunit.vision.tl3;
import com.oplus.aiunit.vision.vlr;
import java.util.List;

/* loaded from: classes4.dex */
public class BarcodeRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public final List getComponents() {
        return zzcs.zzh(tl3.e(exr.class).b(nj5.l(hac.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.tyq
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return new exr((hac) cm3Var.a(hac.class));
            }
        }).d(), tl3.e(vlr.class).b(nj5.l(exr.class)).b(nj5.l(o27.class)).b(nj5.l(hac.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.a5r
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return new vlr((exr) cm3Var.a(exr.class), (o27) cm3Var.a(o27.class), (hac) cm3Var.a(hac.class));
            }
        }).d());
    }
}
