package com.oplus.aiunit.vision;

import com.airbnb.lottie.LottieAnimationView;

/* loaded from: classes10.dex */
public class ze0 {
    public static void a(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView == null || !lottieAnimationView.s()) {
            return;
        }
        lottieAnimationView.l();
        lottieAnimationView.w();
    }

    public static void b(LottieAnimationView lottieAnimationView, String str, String str2, int i, int i2, boolean z) {
        if (lottieAnimationView != null) {
            lottieAnimationView.setImageAssetsFolder(str2);
            lottieAnimationView.setAnimation(str);
            if (i != -1) {
                lottieAnimationView.setMinFrame(i);
            }
            if (i2 != -1) {
                lottieAnimationView.setMaxFrame(i2);
            }
            lottieAnimationView.t(z);
            lottieAnimationView.v();
        }
    }
}
