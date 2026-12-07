package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

/* loaded from: classes8.dex */
public class kfh {
    public static <T> xv0<T> a(LifecycleOwner lifecycleOwner) {
        return sv0.b(ac0.i(lifecycleOwner));
    }

    public static <T> xv0<T> b(LifecycleOwner lifecycleOwner) {
        return sv0.b(ac0.j(lifecycleOwner, Lifecycle.Event.ON_DESTROY));
    }
}
