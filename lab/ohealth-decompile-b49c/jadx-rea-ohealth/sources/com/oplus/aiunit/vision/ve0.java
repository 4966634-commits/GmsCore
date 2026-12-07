package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.button.COUIButton;

/* loaded from: classes2.dex */
public class ve0 {

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ COUIButton i;
        public final /* synthetic */ COUINavigationView j;

        public a(COUIButton cOUIButton, COUINavigationView cOUINavigationView) {
            this.i = cOUIButton;
            this.j = cOUINavigationView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            this.j.clearAnimation();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            COUIButton cOUIButton = this.i;
            if (cOUIButton != null) {
                cOUIButton.setVisibility(8);
            }
            this.j.setTranslationY(r2.getHeight());
            this.j.setVisibility(0);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public final /* synthetic */ COUINavigationView i;
        public final /* synthetic */ COUIButton j;

        public b(COUINavigationView cOUINavigationView, COUIButton cOUIButton) {
            this.i = cOUINavigationView;
            this.j = cOUIButton;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            this.i.clearAnimation();
            this.i.setVisibility(8);
            COUIButton cOUIButton = this.j;
            if (cOUIButton != null) {
                cOUIButton.setVisibility(0);
            }
        }
    }

    public static void a(@NonNull COUINavigationView cOUINavigationView, @Nullable COUIButton cOUIButton) {
        cOUINavigationView.animate().translationY(cOUINavigationView.getHeight()).setDuration(300L).setListener(new b(cOUINavigationView, cOUIButton)).start();
    }

    public static void b(@NonNull COUINavigationView cOUINavigationView, @Nullable COUIButton cOUIButton) {
        cOUINavigationView.animate().translationY(0.0f).setDuration(300L).setListener(new a(cOUIButton, cOUINavigationView)).start();
    }
}
