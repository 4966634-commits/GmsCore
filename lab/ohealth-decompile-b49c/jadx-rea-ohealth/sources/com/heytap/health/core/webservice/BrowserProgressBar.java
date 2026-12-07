package com.heytap.health.core.webservice;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes10.dex */
public class BrowserProgressBar extends COUIHorizontalProgressBar {
    public static final String TAG = "BrowserProgressBar";
    private Animation animation;

    public class ProgressBarInterpolator implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float fCos;
            if (f <= 0.8f) {
                float f2 = (1.25f * f) - 1.0f;
                fCos = ((f2 * f2 * f2) + 1.0f) * 0.8f;
            } else {
                fCos = ((float) (Math.cos((1.0f + f) * 3.141592653589793d) / 2.0d)) + 0.5f;
            }
            int i = (int) (100.0f * fCos);
            if (f != 0.0f) {
                BrowserProgressBar.this.setProgress(i);
            }
            return fCos;
        }

        private ProgressBarInterpolator() {
        }
    }

    public BrowserProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initAnimation();
    }

    private void initAnimation() {
        Animation animation = new Animation() { // from class: com.heytap.health.core.webservice.BrowserProgressBar.1
        };
        this.animation = animation;
        animation.setInterpolator(new ProgressBarInterpolator());
        this.animation.setDuration(5000L);
        this.animation.setAnimationListener(new Animation.AnimationListener() { // from class: com.heytap.health.core.webservice.BrowserProgressBar.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation2) {
                Log.d(BrowserProgressBar.TAG, "onAnimationEnd");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation2) {
                BrowserProgressBar.this.setVisibility(0);
            }
        });
    }

    public void startLoading() {
        Log.d(TAG, "startLoading");
        setProgress(0);
        startAnimation(this.animation);
    }

    public void stopLoading() {
        Log.d(TAG, "stopLoading");
        Animation animation = getAnimation();
        if (animation != null) {
            animation.cancel();
        }
    }

    public BrowserProgressBar(@NotNull Context context) {
        super(context);
        initAnimation();
    }
}
