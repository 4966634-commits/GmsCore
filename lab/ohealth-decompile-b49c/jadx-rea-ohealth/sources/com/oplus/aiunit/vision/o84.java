package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.COUICollapsableAppBarLayout;
import com.google.android.material.appbar.COUICollapsingToolbarLayout;
import com.heytap.health.base.view.BounceNestedScrollView;
import com.heytap.health.base.view.BounceScrollView;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ%\u0010\u000e\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0014\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b%\u0010\u0017J\u001f\u0010'\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010!J'\u0010-\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u00012\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u00012\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u00100J!\u00102\u001a\u0004\u0018\u00010\u00062\u0006\u0010(\u001a\u00020\u00012\u0006\u00101\u001a\u00020)H\u0002¢\u0006\u0004\b2\u00103J'\u00105\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u00012\u0006\u00104\u001a\u00020)2\u0006\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00100J\u0017\u00106\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b6\u0010\u0017J%\u0010:\u001a\u0004\u0018\u00010\u00062\n\u00108\u001a\u0006\u0012\u0002\b\u0003072\u0006\u00109\u001a\u00020)H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b<\u0010=J\u001f\u0010@\u001a\u00020\r2\u0006\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020+H\u0002¢\u0006\u0004\b@\u0010AJ\u001f\u0010C\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010B\u001a\u00020+H\u0002¢\u0006\u0004\bC\u0010A¨\u0006D"}, d2 = {"Lcom/oplus/aiunit/vision/o84;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "r", "(Landroid/content/Context;)I", "t", "Landroid/view/View;", "appBar", "surfaceColor", "", "e", "(Landroid/view/View;Ljava/lang/Integer;)V", "Lcom/google/android/material/appbar/COUICollapsableAppBarLayout;", "Lcom/google/android/material/appbar/COUICollapsingToolbarLayout;", "collapsingToolbar", "segmentLayout", "w", "(Lcom/google/android/material/appbar/COUICollapsableAppBarLayout;Lcom/google/android/material/appbar/COUICollapsingToolbarLayout;Landroid/view/View;)V", TtmlNode.TAG_P, "(Landroid/view/View;)V", CmcdData.STREAMING_FORMAT_SS, "(Lcom/google/android/material/appbar/COUICollapsableAppBarLayout;)I", "Landroid/app/Activity;", "activity", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/app/Activity;)V", "scrollView", "appBarHeightPx", "c", "(Landroid/view/View;I)V", "Landroid/view/ViewGroup;", "d", "(Landroid/view/ViewGroup;I)V", "j", "color", "g", TypedValues.AttributesType.S_TARGET, "", "methodName", "", "value", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/Object;Ljava/lang/String;Z)V", "n", "(Ljava/lang/Object;Ljava/lang/String;I)V", "getter", "k", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Integer;", "setter", "v", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/Class;", "clazz", "fieldName", "q", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Integer;", "o", "(Landroid/content/Context;)Z", "view", "allow", "u", "(Landroid/view/View;Z)V", "block", CmcdData.STREAM_TYPE_LIVE, "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCouiMaterialUiHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CouiMaterialUiHelper.kt\ncom/heytap/health/base/ui/CouiMaterialUiHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,481:1\n1#2:482\n*E\n"})
/* loaded from: classes8.dex */
public final class o84 {

    @NotNull
    public static final o84 a = new o84();

    @JvmStatic
    public static final void c(@Nullable View scrollView, int appBarHeightPx) {
        if (scrollView == null || appBarHeightPx <= 0) {
            return;
        }
        if ((scrollView instanceof BounceNestedScrollView) || (scrollView instanceof BounceScrollView)) {
            ((FrameLayout) scrollView).setNestedScrollingEnabled(false);
            a.l(scrollView, true);
            d((ViewGroup) scrollView, appBarHeightPx);
        } else {
            if (scrollView instanceof ViewGroup) {
                ((ViewGroup) scrollView).setClipToPadding(false);
            }
            if (scrollView.getPaddingTop() == appBarHeightPx) {
                return;
            }
            scrollView.setPadding(scrollView.getPaddingLeft(), appBarHeightPx, scrollView.getPaddingRight(), scrollView.getPaddingBottom());
        }
    }

    @JvmStatic
    public static final void d(@NotNull ViewGroup scrollView, int appBarHeightPx) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        if (appBarHeightPx <= 0) {
            return;
        }
        if (scrollView.getPaddingTop() != 0) {
            scrollView.setPadding(scrollView.getPaddingLeft(), 0, scrollView.getPaddingRight(), scrollView.getPaddingBottom());
        }
        View childAt = scrollView.getChildAt(0);
        ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        if (viewGroup == null) {
            return;
        }
        if (viewGroup instanceof RecyclerView) {
            f2b.v("CouiMaterialUi", "applyAppBarScrollSpacer: content is RecyclerView, fallback to paddingTop");
            scrollView.setClipToPadding(false);
            scrollView.setPadding(scrollView.getPaddingLeft(), appBarHeightPx, scrollView.getPaddingRight(), scrollView.getPaddingBottom());
            return;
        }
        View viewFindViewWithTag = viewGroup.findViewWithTag("coui_appbar_scroll_spacer");
        if (viewFindViewWithTag == null) {
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt2 = viewGroup.getChildAt(i);
                if (childAt2.getId() != -1) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(childAt2.getResources().getResourceEntryName(childAt2.getId()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                        objM4889constructorimpl = null;
                    }
                    if (Intrinsics.areEqual((String) objM4889constructorimpl, "appbar_scroll_spacer")) {
                        childAt2.setTag("coui_appbar_scroll_spacer");
                        viewFindViewWithTag = childAt2;
                        break;
                    }
                }
                i++;
            }
        }
        if (viewFindViewWithTag == null && (viewGroup instanceof ConstraintLayout)) {
            f2b.v("CouiMaterialUi", "applyAppBarScrollSpacer: ConstraintLayout has no spacer, fallback to paddingTop");
            scrollView.setClipToPadding(false);
            scrollView.setPadding(scrollView.getPaddingLeft(), appBarHeightPx, scrollView.getPaddingRight(), scrollView.getPaddingBottom());
        } else {
            if (viewFindViewWithTag == null) {
                View view = new View(scrollView.getContext());
                view.setTag("coui_appbar_scroll_spacer");
                view.setImportantForAccessibility(2);
                viewGroup.addView(view, 0, viewGroup instanceof LinearLayout ? new LinearLayout.LayoutParams(-1, appBarHeightPx) : viewGroup instanceof FrameLayout ? new FrameLayout.LayoutParams(-1, appBarHeightPx) : new ViewGroup.MarginLayoutParams(-1, appBarHeightPx));
                return;
            }
            ViewGroup.LayoutParams layoutParams = viewFindViewWithTag.getLayoutParams();
            if (layoutParams.height != appBarHeightPx) {
                layoutParams.height = appBarHeightPx;
                viewFindViewWithTag.setLayoutParams(layoutParams);
            }
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void e(@Nullable final View appBar, @Nullable Integer surfaceColor) {
        final int iR;
        if (appBar == null) {
            return;
        }
        if (surfaceColor != null) {
            iR = surfaceColor.intValue();
        } else {
            Context context = appBar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iR = r(context);
        }
        a.g(appBar, iR);
        appBar.post(new Runnable() { // from class: com.oplus.aiunit.vision.m84
            @Override // java.lang.Runnable
            public final void run() {
                o84.f(appBar, iR);
            }
        });
    }

    public static final void f(View view, int i) {
        a.g(view, i);
    }

    @JvmStatic
    public static final void h(@Nullable Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            activity.getWindow().setStatusBarColor(0);
        } catch (Throwable th) {
            f2b.v("CouiMaterialUi", "applyTransparentStatusBar skipped: " + th.getMessage());
        }
    }

    @JvmStatic
    public static final void p(@Nullable View segmentLayout) {
        if (segmentLayout == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = segmentLayout.getLayoutParams();
        AppBarLayout.LayoutParams layoutParams2 = layoutParams instanceof AppBarLayout.LayoutParams ? (AppBarLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null || layoutParams2.getScrollFlags() == 0) {
            return;
        }
        layoutParams2.setScrollFlags(0);
        segmentLayout.setLayoutParams(layoutParams2);
    }

    @JvmStatic
    public static final int r(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return a.o(context) ? ContextCompat.getColor(context, com.support.appcompat.R$color.coui_color_background_with_card_dark) : zb2.a(context, com.support.appcompat.R$attr.couiColorBackgroundWithCard);
        } catch (Throwable th) {
            f2b.v("CouiMaterialUi", "resolveBackgroundWithCardColor fallback: " + th.getMessage());
            try {
                return zb2.a(context, com.support.appcompat.R$attr.couiColorBackgroundWithCard);
            } catch (Throwable unused) {
                if (a.o(context)) {
                    return ViewCompat.MEASURED_STATE_MASK;
                }
                return -1;
            }
        }
    }

    @JvmStatic
    public static final int s(@Nullable COUICollapsableAppBarLayout appBar) {
        int height;
        if (appBar == null || (height = appBar.getHeight()) <= 0) {
            return 0;
        }
        if (appBar.getTop() < 0) {
            return RangesKt.coerceAtLeast(appBar.getBottom(), 0);
        }
        try {
            int totalScrollRange = appBar.getTotalScrollRange();
            o84 o84Var = a;
            Integer numQ = o84Var.q(COUICollapsableAppBarLayout.class, "MODE_FIXED_COLLAPSED");
            Integer numK = o84Var.k(appBar, "getMode");
            if (numQ != null && Intrinsics.areEqual(numK, numQ) && totalScrollRange > 0) {
                return RangesKt.coerceAtLeast(height - totalScrollRange, 0);
            }
        } catch (Throwable th) {
            f2b.v("CouiMaterialUi", "resolveVisibleAppBarHeight fallback: " + th.getMessage());
        }
        return height;
    }

    @JvmStatic
    public static final int t(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (a.o(context)) {
            return r(context);
        }
        return -1;
    }

    @JvmStatic
    @SuppressLint({"WrongConstant"})
    public static final void w(@Nullable COUICollapsableAppBarLayout appBar, @Nullable COUICollapsingToolbarLayout collapsingToolbar, @Nullable final View segmentLayout) {
        if (appBar == null || collapsingToolbar == null || segmentLayout == null) {
            return;
        }
        try {
            o84 o84Var = a;
            o84Var.m(appBar, "enableAutoExpand", false);
            o84Var.n(appBar, "setStartPaddingBottom", 0);
            o84Var.n(appBar, "setEndPaddingBottom", 0);
            Integer numQ = o84Var.q(COUICollapsableAppBarLayout.class, "MODE_FIXED_COLLAPSED");
            Integer numQ2 = o84Var.q(COUICollapsableAppBarLayout.class, "MODE_COLLAPSABLE");
            Integer numQ3 = o84Var.q(COUICollapsableAppBarLayout.class, "DEFAULT_SCROLL_FLAG");
            if (numQ != null && numQ2 != null) {
                if (Intrinsics.areEqual(o84Var.k(appBar, "getMode"), numQ)) {
                    o84Var.v(appBar, "setMode", numQ2.intValue());
                }
                o84Var.v(appBar, "setMode", numQ.intValue());
            }
            ViewGroup.LayoutParams layoutParams = collapsingToolbar.getLayoutParams();
            AppBarLayout.LayoutParams layoutParams2 = layoutParams instanceof AppBarLayout.LayoutParams ? (AppBarLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null && numQ3 != null) {
                layoutParams2.setScrollFlags(numQ3.intValue());
                collapsingToolbar.setLayoutParams(layoutParams2);
            }
            p(segmentLayout);
            appBar.post(new Runnable() { // from class: com.oplus.aiunit.vision.n84
                @Override // java.lang.Runnable
                public final void run() {
                    o84.x(segmentLayout);
                }
            });
        } catch (Throwable th) {
            f2b.v("CouiMaterialUi", "setupFixedCollapsedSegmentAppBar skipped: " + th.getMessage());
        }
    }

    public static final void x(View view) {
        p(view);
    }

    public final void g(View appBar, int color) {
        m(appBar, "setGradientBlurEnabled", false);
        n(appBar, "setStartPaddingBottom", 0);
        n(appBar, "setEndPaddingBottom", 0);
        appBar.setBackgroundColor(color);
        appBar.setStateListAnimator(null);
        appBar.setElevation(0.0f);
        i(appBar);
        u(appBar, false);
        j(appBar);
    }

    public final void i(View appBar) {
        ViewGroup viewGroup = appBar instanceof ViewGroup ? (ViewGroup) appBar : null;
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout = childAt instanceof COUICollapsingToolbarLayout ? (COUICollapsingToolbarLayout) childAt : null;
            if (cOUICollapsingToolbarLayout != null) {
                try {
                    cOUICollapsingToolbarLayout.setContentScrim(null);
                    cOUICollapsingToolbarLayout.setStatusBarScrim(null);
                } catch (Throwable th) {
                    f2b.v("CouiMaterialUi", "clear collapsing scrim skipped: " + th.getMessage());
                }
            }
        }
    }

    public final void j(@Nullable View appBar) {
        int iG;
        if (appBar != null && (iG = oth.g()) > 0 && appBar.getPaddingTop() < iG) {
            appBar.setPadding(appBar.getPaddingLeft(), iG, appBar.getPaddingRight(), appBar.getPaddingBottom());
        }
    }

    public final Integer k(Object target, String getter) {
        try {
            Object objInvoke = target.getClass().getMethod(getter, null).invoke(target, null);
            if (objInvoke instanceof Integer) {
                return (Integer) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public final void l(View scrollView, boolean block) {
        try {
            scrollView.getClass().getMethod("setBlockChildRectangleScroll", Boolean.TYPE).invoke(scrollView, Boolean.valueOf(block));
        } catch (Throwable unused) {
        }
    }

    public final void m(Object target, String methodName, boolean value) {
        try {
            target.getClass().getMethod(methodName, Boolean.TYPE).invoke(target, Boolean.valueOf(value));
        } catch (Throwable th) {
            f2b.v("CouiMaterialUi", methodName + " skipped: " + th.getMessage());
        }
    }

    public final void n(Object target, String methodName, int value) {
        try {
            target.getClass().getMethod(methodName, Integer.TYPE).invoke(target, Integer.valueOf(value));
        } catch (Throwable th) {
            f2b.v("CouiMaterialUi", methodName + " skipped: " + th.getMessage());
        }
    }

    public final boolean o(Context context) {
        try {
            return cc2.a(context);
        } catch (Throwable unused) {
            return (context.getResources().getConfiguration().uiMode & 48) == 32;
        }
    }

    public final Integer q(Class<?> clazz, String fieldName) {
        try {
            return Integer.valueOf(clazz.getField(fieldName).getInt(null));
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void u(View view, boolean allow) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (o(context)) {
            try {
                try {
                    cc2.c(view, allow);
                } catch (Throwable unused) {
                    view.setForceDarkAllowed(allow);
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void v(Object target, String setter, int value) {
        try {
            target.getClass().getMethod(setter, Integer.TYPE).invoke(target, Integer.valueOf(value));
        } catch (Throwable th) {
            f2b.v("CouiMaterialUi", setter + " skipped: " + th.getMessage());
        }
    }
}
