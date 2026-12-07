package com.heytap.health.step.detail.ui.stephistory2;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Resources;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.ColorDrawable;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.R$mipmap;
import com.heytap.health.step.R$style;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes11.dex */
public class RibbonDialog extends Dialog {
    public final AnimationDrawable i;
    public final Activity j;

    public RibbonDialog(@NonNull Activity activity) {
        super(activity);
        AnimationDrawable animationDrawable = new AnimationDrawable();
        this.i = animationDrawable;
        this.j = activity;
        f2b.c("RibbonDialog", "RibbonDialog");
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        getWindow().getDecorView().setPadding(0, 0, 0, 0);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().setLayout(displayMetrics.widthPixels, displayMetrics.heightPixels);
        getWindow().setContentView(R$layout.step_dialog_ribbon);
        getWindow().setDimAmount(0.0f);
        getWindow().setWindowAnimations(R$style.step_dialogWindowAnim);
        setCanceledOnTouchOutside(false);
        c();
        animationDrawable.setOneShot(true);
    }

    public final Resources b() {
        return getContext().getResources();
    }

    public final void c() {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.o4h
            @Override // java.lang.Runnable
            public final void run() {
                this.i.d();
            }
        });
    }

    public final /* synthetic */ void d() {
        synchronized (RibbonDialog.class) {
            this.i.addFrame(ResourcesCompat.getDrawable(b(), R$mipmap.step_ribbon_1, null), 42);
            this.i.addFrame(ResourcesCompat.getDrawable(b(), R$mipmap.step_ribbon_2, null), 42);
            this.i.addFrame(ResourcesCompat.getDrawable(b(), R$mipmap.step_ribbon_3, null), 42);
            this.i.addFrame(ResourcesCompat.getDrawable(b(), R$mipmap.step_ribbon_4, null), 42);
            this.i.addFrame(ResourcesCompat.getDrawable(b(), R$mipmap.step_ribbon_5, null), 42);
        }
    }
}
