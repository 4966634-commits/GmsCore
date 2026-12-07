package com.heytap.sporthealth.blib.behavior;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.exifinterface.media.ExifInterface;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.health.ui.R$dimen;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J/\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010\"J\u0017\u0010%\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b%\u0010\"R\u001a\u0010+\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/heytap/sporthealth/blib/behavior/PrimaryTitleBehavior;", "Lcom/heytap/sporthealth/blib/behavior/BaseTitleBehavior;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "Lcom/google/android/material/appbar/AppBarLayout;", "child", "Landroid/view/View;", "directTargetChild", TypedValues.AttributesType.S_TARGET, "", "nestedScrollAxes", "type", "", "onStartNestedScroll", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Lcom/google/android/material/appbar/AppBarLayout;Landroid/view/View;Landroid/view/View;II)Z", "", "N", "()V", ExifInterface.LONGITUDE_WEST, "", "currentRatio", "dividerAlphaRatio", "dividerWidthRatio", "subtitleAlphaRatio", "b0", "(FFFF)V", "currentOffset", "X", "(F)F", "Y", "Z", "a0", "", "p0", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPrimaryTitleBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrimaryTitleBehavior.kt\ncom/heytap/sporthealth/blib/behavior/PrimaryTitleBehavior\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,262:1\n1#2:263\n*E\n"})
/* loaded from: classes10.dex */
public final class PrimaryTitleBehavior extends BaseTitleBehavior {

    /* renamed from: p0, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryTitleBehavior(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "PrimaryTitleBehavior";
        R(context.getResources().getDimensionPixelOffset(R$dimen.lib_base_nx_toolbar_title_final_margin_bottom));
    }

    @Override // com.heytap.sporthealth.blib.behavior.BaseTitleBehavior
    public void N() {
        View childAt;
        O(null);
        ViewGroup mScrollView = getMScrollView();
        if ((mScrollView != null ? mScrollView.getChildCount() : 0) > 0) {
            ViewGroup mScrollView2 = getMScrollView();
            int childCount = mScrollView2 != null ? mScrollView2.getChildCount() : 0;
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                ViewGroup mScrollView3 = getMScrollView();
                if ((mScrollView3 == null || (childAt = mScrollView3.getChildAt(i)) == null || childAt.getVisibility() != 0) ? false : true) {
                    ViewGroup mScrollView4 = getMScrollView();
                    O(mScrollView4 != null ? mScrollView4.getChildAt(i) : null);
                } else {
                    i++;
                }
            }
        }
        if (getMChild() == null) {
            O(getMScrollView());
        }
        View mChild = getMChild();
        if (mChild != null) {
            mChild.getLocationInWindow(getMListViewLocation());
        }
        f2b.c(this.TAG, "child:" + getMChild() + " mTargetViewInitY:" + w() + " mListViewLocation[1]:" + getMListViewLocation()[1] + " ");
        float fW = (float) (w() - getMListViewLocation()[1]);
        b0(X(fW), Y(fW), Z(fW), a0(fW));
    }

    public void W() {
        b0(0.0f, 0.0f, 0.0f, 1.0f);
    }

    public final float X(float currentOffset) {
        float mScrollDistance = currentOffset / getMScrollDistance();
        if (mScrollDistance > 1.0f) {
            return 1.0f;
        }
        if (mScrollDistance < 0.0f) {
            return 0.0f;
        }
        return mScrollDistance;
    }

    public final float Y(float currentOffset) {
        float mDividerAlphaChangeOffset = currentOffset / getMDividerAlphaChangeOffset();
        if (mDividerAlphaChangeOffset > 1.0f) {
            return 1.0f;
        }
        if (mDividerAlphaChangeOffset < 0.0f) {
            return 0.0f;
        }
        return mDividerAlphaChangeOffset;
    }

    public final float Z(float currentOffset) {
        float mDividerAlphaChangeOffset;
        int mDividerWidthChangeOffset;
        if (getMIsPortrait()) {
            mDividerAlphaChangeOffset = currentOffset - getMDividerWidthChangeOffset();
            mDividerWidthChangeOffset = getMDividerWidthChangeOffset();
        } else {
            mDividerAlphaChangeOffset = currentOffset - getMDividerAlphaChangeOffset();
            mDividerWidthChangeOffset = getMDividerWidthChangeOffset();
        }
        float f = mDividerAlphaChangeOffset / mDividerWidthChangeOffset;
        if (f > 1.0f) {
            return 1.0f;
        }
        if (f < 0.0f) {
            return 0.0f;
        }
        return f;
    }

    public final float a0(float currentOffset) {
        if (!getMHasSubtitle()) {
            return 0.0f;
        }
        float mDividerAlphaChangeOffset = currentOffset / (getMDividerAlphaChangeOffset() + getMDividerWidthChangeOffset());
        if (mDividerAlphaChangeOffset > 1.0f) {
            return 0.0f;
        }
        if (mDividerAlphaChangeOffset < 0.0f) {
            return 1.0f;
        }
        return 1 - mDividerAlphaChangeOffset;
    }

    public final void b0(float currentRatio, float dividerAlphaRatio, float dividerWidthRatio, float subtitleAlphaRatio) {
        String str;
        String str2 = this.TAG;
        boolean mIsPortrait = getMIsPortrait();
        float mScrollDistance = getMScrollDistance();
        int mPrimaryTitleInitWidth = getMPrimaryTitleInitWidth();
        boolean mHasSubtitle = getMHasSubtitle();
        ViewGroup mScrollView = getMScrollView();
        AppBarLayout.LayoutParams layoutParams = null;
        if (mScrollView != null) {
            str = "visibility:" + mScrollView.getVisibility() + ",height:" + mScrollView.getMeasuredHeight() + ",scrollY:" + mScrollView.getScrollY();
        } else {
            str = null;
        }
        f2b.c(str2, "updateView currentRatio:" + currentRatio + " mIsPortrait:" + mIsPortrait + "mScrollDistance:" + mScrollDistance + " mHasSubtitle:" + mPrimaryTitleInitWidth + " mHasSubtitle:" + mHasSubtitle + " mScrollView:" + str);
        if (getMIsPortrait()) {
            COUIToolbar mToolbar = getMToolbar();
            if (mToolbar != null) {
                mToolbar.setTitleTextColor(currentRatio == 1.0f ? Color.argb(255, Color.red(getMTitleColor()), Color.green(getMTitleColor()), Color.blue(getMTitleColor())) : Color.argb(0, 0, 0, 0));
            }
        } else {
            COUIToolbar mToolbar2 = getMToolbar();
            if (mToolbar2 != null) {
                mToolbar2.setTitleTextColor(Color.argb(255, Color.red(getMTitleColor()), Color.green(getMTitleColor()), Color.blue(getMTitleColor())));
            }
        }
        View mDividerLine = getMDividerLine();
        if (mDividerLine != null) {
            LinearLayout.LayoutParams mDividerParam = getMDividerParam();
            if (mDividerParam != null) {
                mDividerParam.setMarginStart((int) (getMDividerLineMargin() * (1 - dividerWidthRatio)));
                mDividerParam.setMarginEnd(mDividerParam.getMarginStart());
            }
            mDividerLine.setAlpha(dividerAlphaRatio);
            mDividerLine.setLayoutParams(getMDividerParam());
        }
        LinearLayout mContent = getMContent();
        if (mContent != null) {
            ViewGroup.LayoutParams layoutParams2 = mContent.getLayoutParams();
            AppBarLayout.LayoutParams layoutParams3 = layoutParams2 instanceof AppBarLayout.LayoutParams ? (AppBarLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams3 != null) {
                ((LinearLayout.LayoutParams) layoutParams3).topMargin = (int) (-(getMIsPortrait() ? getMTitleMarginTop() * currentRatio : getMTitleMarginTop()));
                layoutParams = layoutParams3;
            }
            mContent.setLayoutParams(layoutParams);
        }
        TextView mTitle = getMTitle();
        if (mTitle != null) {
            if (getMIsPortrait()) {
                getMTitleInitFontVariation();
                getMTitleFinalFontVariation();
                getMTitleInitFontVariation();
                int iRoundToInt = MathKt.roundToInt(getMTitleFinalTextSize() + ((1 - currentRatio) * (getMTitleInitTextSize() - getMTitleFinalTextSize())));
                if (((int) mTitle.getPaint().getTextSize()) != iRoundToInt) {
                    mTitle.getPaint().setTextSize(iRoundToInt);
                }
                mTitle.setAlpha(currentRatio == 1.0f ? 0.0f : 1.0f);
                ViewGroup.LayoutParams layoutParams4 = mTitle.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) layoutParams4;
                layoutParams5.height = (int) (getMTitleInitHeight() - ((getMTitleInitHeight() - getMTitleFinalHeight()) * currentRatio));
                layoutParams5.bottomMargin = !getMHasSubtitle() ? (int) (getMTitleInitMarginBottom() - ((getMTitleInitMarginBottom() - getMTitleFinalMarginBottom()) * currentRatio)) : 0;
                layoutParams5.setMarginStart(getMIsEditMode() ? (int) (getMEditModeMargin() * currentRatio) : 0);
                layoutParams5.width = (int) (getMPrimaryTitleInitWidth() - (getMPrimaryTitleWidthDiff() * currentRatio));
                mTitle.setLayoutParams(layoutParams5);
            } else if (!getMIsPortrait()) {
                mTitle.setAlpha(0.0f);
                ViewGroup.LayoutParams layoutParams6 = mTitle.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams6;
                layoutParams7.height = getMTitleFinalHeight();
                layoutParams7.bottomMargin = !getMHasSubtitle() ? getMTitleFinalMarginBottom() : 0;
                mTitle.setLayoutParams(layoutParams7);
            }
        }
        TextView mSubTitle = getMSubTitle();
        if (mSubTitle != null) {
            if (getMHasSubtitle()) {
                if (getMIsPortrait()) {
                    ViewGroup.LayoutParams layoutParams8 = mSubTitle.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams8, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams9 = (LinearLayout.LayoutParams) layoutParams8;
                    layoutParams9.bottomMargin = (int) (getMTitleInitMarginBottom() - ((getMTitleInitMarginBottom() - getMTitleFinalMarginBottom()) * currentRatio));
                    layoutParams9.topMargin = (int) (getMSubTitleHeight() * (-currentRatio));
                    mSubTitle.setLayoutParams(layoutParams9);
                    mSubTitle.setAlpha(subtitleAlphaRatio);
                } else {
                    ViewGroup.LayoutParams layoutParams10 = mSubTitle.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams10, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams11 = (LinearLayout.LayoutParams) layoutParams10;
                    layoutParams11.bottomMargin = getMTitleFinalMarginBottom();
                    layoutParams11.topMargin = -getMSubTitleHeight();
                    mSubTitle.setLayoutParams(layoutParams11);
                    mSubTitle.setAlpha(0.0f);
                }
            }
            mSubTitle.setVisibility(getMHasSubtitle() ? 0 : 8);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(@NotNull CoordinatorLayout parent, @NotNull AppBarLayout child, @NotNull View directTargetChild, @NotNull View target, int nestedScrollAxes, int type) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        return false;
    }
}
