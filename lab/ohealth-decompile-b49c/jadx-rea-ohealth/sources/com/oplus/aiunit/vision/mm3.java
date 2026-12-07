package com.oplus.aiunit.vision;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* loaded from: classes4.dex */
public interface mm3 {
    public static final mm3 a = new mm3() { // from class: com.oplus.aiunit.vision.lm3
        @Override // com.oplus.aiunit.vision.mm3
        public final List a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar.getComponents();
        }
    };

    List<tl3<?>> a(ComponentRegistrar componentRegistrar);
}
