package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.media3.exoplayer.ExoPlayer;

/* loaded from: classes7.dex */
public class zh8 {
    public ValueAnimator a;
    public b b;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ Bitmap i;
        public final /* synthetic */ float j;

        public a(Bitmap bitmap, float f) {
            this.i = bitmap;
            this.j = f;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 36.0f);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(this.i, iFloatValue, iFloatValue, true);
            zh8.this.b.a(gm1.a(bitmapCreateScaledBitmap), 0.5f - (valueAnimator.getAnimatedFraction() * this.j));
        }
    }

    public interface b {
        void a(fm1 fm1Var, float f);
    }

    public zh8(b bVar) {
        this.b = bVar;
    }

    public void b() {
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void c(Bitmap bitmap) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 4.0f);
        this.a = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        this.a.setRepeatCount(25);
        this.a.setInterpolator(new AccelerateDecelerateInterpolator());
        this.a.addUpdateListener(new a(bitmap, 0.5f));
    }

    public void d() {
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
