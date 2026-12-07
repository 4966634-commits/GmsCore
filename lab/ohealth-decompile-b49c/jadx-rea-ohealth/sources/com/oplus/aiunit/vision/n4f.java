package com.oplus.aiunit.vision;

import android.view.View;

/* loaded from: classes8.dex */
public class n4f implements kv9 {
    @Override // com.oplus.aiunit.vision.kv9
    public boolean a(View view) {
        return !c(view);
    }

    @Override // com.oplus.aiunit.vision.kv9
    public boolean b(View view) {
        return !d(view);
    }

    public final boolean c(View view) {
        return view.canScrollVertically(1);
    }

    public final boolean d(View view) {
        return view.canScrollVertically(-1);
    }
}
