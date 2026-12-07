package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

/* loaded from: classes8.dex */
public abstract class qde<T> {
    public T a;

    public qde(@NonNull T t) {
        this.a = t;
    }

    @NonNull
    public static qde<? extends Activity> c(Activity activity) {
        return activity instanceof AppCompatActivity ? new kg0((AppCompatActivity) activity) : new ps(activity);
    }

    @NonNull
    public static qde<Fragment> d(Fragment fragment) {
        return new jxl(fragment);
    }

    public abstract void a(int i, @NonNull String... strArr);

    @NonNull
    public T b() {
        return this.a;
    }
}
