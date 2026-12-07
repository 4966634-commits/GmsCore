package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes3.dex */
public class rta {
    public final Object a;

    public rta(@NonNull Activity activity) {
        ise.m(activity, "Activity must not be null");
        this.a = activity;
    }

    public final boolean a() {
        return this.a instanceof FragmentActivity;
    }

    public final boolean b() {
        return this.a instanceof Activity;
    }

    @NonNull
    public final Activity c() {
        return (Activity) this.a;
    }

    @NonNull
    public final FragmentActivity d() {
        return (FragmentActivity) this.a;
    }
}
