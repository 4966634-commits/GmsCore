package com.coui.appcompat.banner.pageTransformer;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Px;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes9.dex */
public class COUIMarginPageTransformer implements ViewPager2.PageTransformer {
    public final int a;

    public COUIMarginPageTransformer(@Px int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Margin must be non-negative");
        }
        this.a = i;
    }

    public final ViewPager2 a(@NonNull View view) {
        ViewParent parent = view.getParent();
        ViewParent parent2 = parent.getParent();
        if ((parent instanceof RecyclerView) && (parent2 instanceof ViewPager2)) {
            return (ViewPager2) parent2;
        }
        return null;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(@NonNull View view, float f) {
        ViewPager2 viewPager2A = a(view);
        if (viewPager2A == null) {
            Log.w("COUI-MPTransformer", "transformPage viewPager == null");
            return;
        }
        float f2 = this.a * f;
        if (viewPager2A.getOrientation() != 0) {
            view.setTranslationY(f2);
            return;
        }
        if (ViewCompat.getLayoutDirection(viewPager2A) == 1) {
            f2 = -f2;
        }
        view.setTranslationX(f2);
    }
}
