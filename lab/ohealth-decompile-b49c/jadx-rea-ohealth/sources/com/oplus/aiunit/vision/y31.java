package com.oplus.aiunit.vision;

import android.app.Activity;
import android.transition.ArcMotion;
import android.transition.PatternPathMotion;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.transition.platform.MaterialContainerTransform;
import com.google.android.material.transition.platform.MaterialContainerTransformSharedElementCallback;

/* loaded from: classes8.dex */
public interface y31 {
    default MaterialContainerTransform buildTransition(View view, Boolean bool, int i) {
        f2b.c("BaseActivityTransition", "buildTransition() isEnter=" + bool);
        MaterialContainerTransform materialContainerTransform = new MaterialContainerTransform();
        materialContainerTransform.addTarget(view);
        materialContainerTransform.setElevationShadowEnabled(false);
        if (bool.booleanValue()) {
            materialContainerTransform.setScrimColor(0);
            materialContainerTransform.setEndShapeAppearanceModel(new ShapeAppearanceModel().withCornerSize(120.0f));
            materialContainerTransform.setFadeMode(2);
            materialContainerTransform.setInterpolator(new FastOutSlowInInterpolator());
            materialContainerTransform.setPathMotion(new ArcMotion());
            materialContainerTransform.setDuration(300L);
            materialContainerTransform.setEndView(view);
            materialContainerTransform.setEndContainerColor(i);
            return materialContainerTransform;
        }
        materialContainerTransform.setScrimColor(0);
        materialContainerTransform.setStartShapeAppearanceModel(new ShapeAppearanceModel().withCornerSize(120.0f));
        materialContainerTransform.setFadeMode(2);
        materialContainerTransform.setInterpolator(new FastOutSlowInInterpolator());
        materialContainerTransform.setPathMotion(new PatternPathMotion());
        materialContainerTransform.setDuration(300L);
        materialContainerTransform.setStartView(view);
        materialContainerTransform.setHoldAtEndEnabled(true);
        materialContainerTransform.setStartContainerColor(i);
        return materialContainerTransform;
    }

    default void configActivityTransition(Activity activity) {
        if (enableCardTransition()) {
            String stringExtra = activity.getIntent().getStringExtra("CUS_TRANSITION_NAME");
            f2b.c("BaseActivityTransition", "configActivityTransition() transitionName=" + stringExtra);
            if (stringExtra != null) {
                activity.getWindow().getDecorView().setBackgroundColor(activity.getColor(com.heytap.health.base.R$color.lib_base_common_background_color));
                activity.getWindow().requestFeature(13);
                MaterialContainerTransformSharedElementCallback materialContainerTransformSharedElementCallback = new MaterialContainerTransformSharedElementCallback();
                materialContainerTransformSharedElementCallback.setTransparentWindowBackgroundEnabled(false);
                activity.setEnterSharedElementCallback(materialContainerTransformSharedElementCallback);
                activity.getWindow().setAllowEnterTransitionOverlap(true);
            }
        }
    }

    default boolean enableCardTransition() {
        return false;
    }

    default void onEnterActivityTransitionEnd() {
    }

    default void setTransitionTargetView(@NonNull Activity activity, View view) {
        if (!enableCardTransition()) {
            f2b.c("BaseActivityTransition", "setTransitionTargetView() no enable");
            return;
        }
        String stringExtra = activity.getIntent().getStringExtra("CUS_TRANSITION_NAME");
        f2b.c("BaseActivityTransition", "setTransitionTargetView() transitionName=" + stringExtra);
        if (stringExtra == null || view == null) {
            return;
        }
        view.setTransitionName(stringExtra);
        int color = activity.getColor(com.heytap.health.base.R$color.lib_base_common_background_color);
        activity.getWindow().setSharedElementEnterTransition(buildTransition(view, Boolean.TRUE, color));
        activity.getWindow().setSharedElementReturnTransition(buildTransition(view, Boolean.FALSE, color));
    }
}
