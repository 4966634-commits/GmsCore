package com.oplus.aiunit.vision;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;

/* loaded from: classes11.dex */
public class ad {
    public static void a(@Nullable Activity activity) {
        ViewGroup viewGroup;
        View viewFindViewById;
        if (activity == null || activity.isFinishing() || (viewFindViewById = (viewGroup = (ViewGroup) activity.getWindow().getDecorView()).findViewById(com.oplus.accountsdk.open.R$id.ac_open_camera_permission_explanation_root)) == null) {
            return;
        }
        viewGroup.removeView(viewFindViewById);
        lm.b("CameraPermExplanation", "dismiss camera permission explanation overlay");
    }

    public static void b(@Nullable Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        if (viewGroup.findViewById(com.oplus.accountsdk.open.R$id.ac_open_camera_permission_explanation_root) != null) {
            return;
        }
        viewGroup.addView(LayoutInflater.from(activity).inflate(com.oplus.accountsdk.open.R$layout.ac_open_layout_camera_permission_explanation, viewGroup, false));
        lm.b("CameraPermExplanation", "show camera permission explanation overlay");
    }
}
