package com.oplus.aiunit.vision;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class nes extends res {
    public nes(int i) {
        super(i);
    }

    @Override // com.oplus.aiunit.vision.res
    public final void f() {
        if (!o()) {
            for (int i = 0; i < g(); i++) {
                Map.Entry entryH = h(i);
                if (((x2s) entryH.getKey()).zze()) {
                    entryH.setValue(Collections.unmodifiableList((List) entryH.getValue()));
                }
            }
            for (Map.Entry entry : j()) {
                if (((x2s) entry.getKey()).zze()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.f();
    }
}
