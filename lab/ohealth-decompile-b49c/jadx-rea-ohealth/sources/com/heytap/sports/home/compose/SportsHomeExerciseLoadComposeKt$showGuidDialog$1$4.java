package com.heytap.sports.home.compose;

import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.heytap.sports.home.compose.SportsHomeExerciseLoadComposeKt$showGuidDialog$1$4;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/heytap/sports/home/compose/SportsHomeExerciseLoadComposeKt$showGuidDialog$1$4", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "onPageScrolled", "", "position", "", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "onPageScrollStateChanged", "state", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportsHomeExerciseLoadComposeKt$showGuidDialog$1$4 extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ COUIPageIndicator i;
    public final /* synthetic */ Ref.ObjectRef<ViewPager2> j;
    public final /* synthetic */ Set<Integer> k;

    public SportsHomeExerciseLoadComposeKt$showGuidDialog$1$4(COUIPageIndicator cOUIPageIndicator, Ref.ObjectRef<ViewPager2> objectRef, Set<Integer> set) {
        this.i = cOUIPageIndicator;
        this.j = objectRef;
        this.k = set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(Ref.ObjectRef objectRef, Set set) {
        SportsHomeExerciseLoadComposeKt.M((ViewPager2) objectRef.element, set);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrollStateChanged(int state) {
        super.onPageScrollStateChanged(state);
        COUIPageIndicator cOUIPageIndicator = this.i;
        if (cOUIPageIndicator != null) {
            cOUIPageIndicator.q(state);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        super.onPageScrolled(position, positionOffset, positionOffsetPixels);
        COUIPageIndicator cOUIPageIndicator = this.i;
        if (cOUIPageIndicator != null) {
            cOUIPageIndicator.r(position, positionOffset, positionOffsetPixels);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int position) {
        super.onPageSelected(position);
        COUIPageIndicator cOUIPageIndicator = this.i;
        if (cOUIPageIndicator != null) {
            cOUIPageIndicator.s(position);
        }
        final Ref.ObjectRef<ViewPager2> objectRef = this.j;
        ViewPager2 viewPager2 = objectRef.element;
        if (viewPager2 != null) {
            final Set<Integer> set = this.k;
            viewPager2.post(new Runnable() { // from class: com.oplus.aiunit.vision.e0l
                @Override // java.lang.Runnable
                public final void run() {
                    SportsHomeExerciseLoadComposeKt$showGuidDialog$1$4.b(objectRef, set);
                }
            });
        }
    }
}
