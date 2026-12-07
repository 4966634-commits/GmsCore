package com.oplus.aiunit.vision;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.Nullable;
import com.coui.appcompat.floatingactionbutton.COUIFloatingButton;
import com.oplus.animation.OplusViewSeamless;

/* loaded from: classes9.dex */
public class nc2 {
    public static final Interpolator d = new md2();
    public Bundle a;
    public View b;
    public ObjectAnimator c;

    public class a extends OplusViewSeamless.AnimationCallback {
        public a() {
        }
    }

    public void a() {
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.c = null;
        }
        this.b = null;
    }

    @Nullable
    public Bundle b() {
        return this.a;
    }

    public void c(View view) {
        if (COUIFloatingButton.j0()) {
            if (this.a == null) {
                this.a = new Bundle();
            }
            this.a.putBoolean("view_seamless_open", true);
            this.a.putFloat("view_seamless_radius", view.getWidth() / 2.0f);
            this.a.putFloatArray("view_seamless_param", new float[]{400.0f, 1.1f, 250.0f, 0.85f});
            this.b = view;
            if (OplusViewSeamless.setSeamlessView(view, view.getContext(), this.a, new a())) {
                return;
            }
            this.a = null;
        }
    }
}
