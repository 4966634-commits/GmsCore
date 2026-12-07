package com.heytap.health.base.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.heytap.health.base.R$styleable;
import com.heytap.health.base.ui.widget.HealthSegmentButtonLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u001a\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/heytap/health/base/ui/widget/HealthSegmentButtonLayout;", "Lcom/coui/appcompat/segmentbutton/COUISegmentButtonLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "l0", "(Landroid/util/AttributeSet;)V", "", "changed", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "onLayout", "(ZIIII)V", "g0", "()V", "Landroidx/viewpager/widget/ViewPager;", "viewPager", "h0", "(Landroidx/viewpager/widget/ViewPager;)V", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager2", "j0", "(Landroidx/viewpager2/widget/ViewPager2;)V", "M0", "I", "viewPageId", "Landroid/view/ViewGroup;", "N0", "Landroid/view/ViewGroup;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class HealthSegmentButtonLayout extends COUISegmentButtonLayout {

    /* renamed from: M0, reason: from kotlin metadata */
    public int viewPageId;

    /* renamed from: N0, reason: from kotlin metadata */
    @Nullable
    public ViewGroup viewPager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthSegmentButtonLayout(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewPageId = -1;
        l0(null);
    }

    public static final void i0(ViewPager viewPager, int i, int i2, float f) throws Resources.NotFoundException {
        viewPager.setCurrentItem(i2);
    }

    public static final void k0(ViewPager2 viewPager2, int i, int i2, float f) {
        viewPager2.setCurrentItem(i2);
    }

    public final void g0() {
        ViewGroup viewGroup = this.viewPager;
        if (viewGroup instanceof ViewPager) {
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager");
            h0((ViewPager) viewGroup);
        } else if (viewGroup instanceof ViewPager2) {
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
            j0((ViewPager2) viewGroup);
        }
    }

    public final void h0(final ViewPager viewPager) {
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.base.ui.widget.HealthSegmentButtonLayout$bindViewPager$1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
                this.i.O(state);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                this.i.P(position, positionOffset, positionOffsetPixels);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                this.i.Q(position);
            }
        });
        setOnSelectedSegmentChangeListener(new COUISegmentButtonLayout.g() { // from class: com.oplus.aiunit.vision.rz8
            @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.g
            public final void a(int i, int i2, float f) throws Resources.NotFoundException {
                HealthSegmentButtonLayout.i0(viewPager, i, i2, f);
            }
        });
        int currentItem = viewPager.getCurrentItem();
        if (currentItem != 0) {
            Q(currentItem);
        }
    }

    public final void j0(final ViewPager2 viewPager2) {
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.heytap.health.base.ui.widget.HealthSegmentButtonLayout$bindViewPager2$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
                this.i.O(state);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);
                this.i.P(position, positionOffset, positionOffsetPixels);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                this.i.Q(position);
            }
        });
        setOnSelectedSegmentChangeListener(new COUISegmentButtonLayout.g() { // from class: com.oplus.aiunit.vision.sz8
            @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.g
            public final void a(int i, int i2, float f) {
                HealthSegmentButtonLayout.k0(viewPager2, i, i2, f);
            }
        });
        int currentItem = viewPager2.getCurrentItem();
        if (currentItem != 0) {
            Q(currentItem);
        }
    }

    public final void l0(@Nullable AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.lib_base_HealthSegmentButtonLayout);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.viewPageId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.lib_base_HealthSegmentButtonLayout_linkViewPager, -1);
    }

    @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        if (this.viewPager != null || this.viewPageId == -1 || getRootView() == null) {
            return;
        }
        View viewFindViewById = getRootView().findViewById(this.viewPageId);
        if ((viewFindViewById instanceof ViewPager) || (viewFindViewById instanceof ViewPager2)) {
            this.viewPager = (ViewGroup) viewFindViewById;
        }
        g0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthSegmentButtonLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewPageId = -1;
        l0(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthSegmentButtonLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewPageId = -1;
        l0(attributeSet);
    }
}
