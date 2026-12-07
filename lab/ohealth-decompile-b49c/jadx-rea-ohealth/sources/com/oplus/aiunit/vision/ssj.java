package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.COUICollapsableAppBarLayout;
import com.google.android.material.appbar.COUICollapsingToolbarLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001.BS\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u0014J\r\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u001cJ\u000f\u0010 \u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\u001cJ\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u0002H\u0002¢\u0006\u0004\b#\u0010$J!\u0010'\u001a\u0004\u0018\u00010\n2\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u0002H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u0002H\u0002¢\u0006\u0004\b)\u0010$J\u0011\u0010*\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010\u0014J\u000f\u0010-\u001a\u00020\u0010H\u0002¢\u0006\u0004\b-\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010/R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010/R\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00109R\u0016\u0010;\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u00109R\u0016\u0010=\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00109R\u0016\u0010?\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010>R\u0016\u0010@\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010>R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010G\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010FR\u0014\u0010I\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010FR\u0014\u0010L\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010K¨\u0006M"}, d2 = {"Lcom/oplus/aiunit/vision/ssj;", "", "Landroid/view/View;", "appBar", "Lcom/google/android/material/appbar/COUICollapsingToolbarLayout;", "collapsingToolbar", "segment", "dateBar", "contentView", "Lkotlin/Function0;", "", "surfaceColorProvider", "<init>", "(Landroid/view/View;Lcom/google/android/material/appbar/COUICollapsingToolbarLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "Lcom/oplus/aiunit/vision/ssj$a;", "listener", "", "setOnInsetChangedListener", "(Lcom/oplus/aiunit/vision/ssj$a;)V", "x", "()V", CmcdData.STREAMING_FORMAT_HLS, "", "forceNotify", "n", "(Z)V", "w", CmcdData.STREAM_TYPE_LIVE, "()I", TtmlNode.TAG_P, "()Z", CmcdData.STREAMING_FORMAT_SS, "q", "t", "parent", "f", "(Landroid/view/View;)I", "view", "ancestor", "z", "(Landroid/view/View;Landroid/view/View;)Ljava/lang/Integer;", "k", "r", "()Landroid/view/View;", "v", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/view/View;", "b", "Lcom/google/android/material/appbar/COUICollapsingToolbarLayout;", "c", "d", "e", "Lkotlin/jvm/functions/Function0;", "g", "Lcom/oplus/aiunit/vision/ssj$a;", "insetChangedListener", "I", "cachedInsetHeight", "lastNotifiedInsetHeight", "j", "lastAppBarOffset", "Z", "insetPending", "forceNextNotify", "Ljava/lang/Runnable;", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/Runnable;", "insetRunnable", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View$OnLayoutChangeListener;", "appBarLayoutListener", "o", "dateBarLayoutListener", "Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;", "Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;", "offsetListener", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolidSurfaceAppBarDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolidSurfaceAppBarDelegate.kt\ncom/heytap/health/base/ui/SolidSurfaceAppBarDelegate\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,230:1\n254#2:231\n254#2:232\n*S KotlinDebug\n*F\n+ 1 SolidSurfaceAppBarDelegate.kt\ncom/heytap/health/base/ui/SolidSurfaceAppBarDelegate\n*L\n169#1:231\n209#1:232\n*E\n"})
/* loaded from: classes8.dex */
public final class ssj {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View appBar;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final COUICollapsingToolbarLayout collapsingToolbar;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final View segment;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final View dateBar;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final View contentView;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final Function0<Integer> surfaceColorProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public a insetChangedListener;

    /* renamed from: h, reason: from kotlin metadata */
    public int cachedInsetHeight;

    /* renamed from: i, reason: from kotlin metadata */
    public int lastNotifiedInsetHeight;

    /* renamed from: j, reason: from kotlin metadata */
    public int lastAppBarOffset;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean insetPending;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean forceNextNotify;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Runnable insetRunnable;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final View.OnLayoutChangeListener appBarLayoutListener;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final View.OnLayoutChangeListener dateBarLayoutListener;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final AppBarLayout.OnOffsetChangedListener offsetListener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ssj$a;", "", "", "insetHeight", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(int insetHeight);
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/ssj$b", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            v.removeOnAttachStateChangeListener(this);
            ssj.this.h();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
        }
    }

    @JvmOverloads
    public ssj(@NotNull View appBar, @Nullable COUICollapsingToolbarLayout cOUICollapsingToolbarLayout, @Nullable View view, @Nullable View view2, @Nullable View view3, @Nullable Function0<Integer> function0) {
        Intrinsics.checkNotNullParameter(appBar, "appBar");
        this.appBar = appBar;
        this.collapsingToolbar = cOUICollapsingToolbarLayout;
        this.segment = view;
        this.dateBar = view2;
        this.contentView = view3;
        this.surfaceColorProvider = function0;
        this.lastAppBarOffset = Integer.MIN_VALUE;
        this.insetRunnable = new Runnable() { // from class: com.oplus.aiunit.vision.nsj
            @Override // java.lang.Runnable
            public final void run() {
                ssj.m(this.i);
            }
        };
        this.appBarLayoutListener = new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.osj
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ssj.g(this.i, view4, i, i2, i3, i4, i5, i6, i7, i8);
            }
        };
        this.dateBarLayoutListener = new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.psj
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ssj.j(this.i, view4, i, i2, i3, i4, i5, i6, i7, i8);
            }
        };
        this.offsetListener = new AppBarLayout.OnOffsetChangedListener() { // from class: com.oplus.aiunit.vision.qsj
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                ssj.u(this.a, appBarLayout, i);
            }
        };
    }

    public static final void g(ssj ssjVar, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i4 - i2 != i8 - i6) {
            o(ssjVar, false, 1, null);
        }
    }

    public static final void j(ssj ssjVar, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i4 - i2 == i8 - i6 && i2 == i6) {
            return;
        }
        o(ssjVar, false, 1, null);
    }

    public static final void m(ssj ssjVar) {
        int iS;
        ssjVar.insetPending = false;
        if (ssjVar.p() && (iS = ssjVar.s()) > 0) {
            ssjVar.cachedInsetHeight = iS;
            boolean z = ssjVar.forceNextNotify;
            ssjVar.forceNextNotify = false;
            if (z || iS != ssjVar.lastNotifiedInsetHeight) {
                ssjVar.lastNotifiedInsetHeight = iS;
                a aVar = ssjVar.insetChangedListener;
                if (aVar != null) {
                    aVar.a(iS);
                }
            }
        }
    }

    public static /* synthetic */ void o(ssj ssjVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        ssjVar.n(z);
    }

    public static final void u(ssj ssjVar, AppBarLayout appBarLayout, int i) {
        if (i == ssjVar.lastAppBarOffset) {
            return;
        }
        ssjVar.lastAppBarOffset = i;
        int totalScrollRange = appBarLayout.getTotalScrollRange();
        if (totalScrollRange <= 0 || i == 0 || i <= (-totalScrollRange)) {
            o(ssjVar, false, 1, null);
        }
    }

    public static final void y(ssj ssjVar) {
        ssjVar.v();
    }

    public final int f(View parent) {
        int iK;
        Integer numZ;
        View viewR = r();
        if (viewR == null || (iK = k(viewR)) <= 0 || (numZ = z(viewR, parent)) == null) {
            return Integer.MIN_VALUE;
        }
        int iIntValue = numZ.intValue();
        ViewGroup.LayoutParams layoutParams = viewR.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        return iIntValue + iK + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
    }

    public final void h() {
        int iT;
        Function0<Integer> function0 = this.surfaceColorProvider;
        if (function0 != null) {
            iT = function0.invoke().intValue();
        } else {
            Context context = this.appBar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iT = o84.t(context);
        }
        o84.e(this.appBar, Integer.valueOf(iT));
        COUICollapsingToolbarLayout cOUICollapsingToolbarLayout = this.collapsingToolbar;
        if (cOUICollapsingToolbarLayout != null) {
            cOUICollapsingToolbarLayout.setBackgroundColor(iT);
        }
    }

    public final void i() {
        View view = this.dateBar;
        if (view == null) {
            return;
        }
        view.setBackground(null);
        String name = view.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (StringsKt.contains$default((CharSequence) name, (CharSequence) "ComposeView", false, 2, (Object) null)) {
            return;
        }
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            viewGroup.getChildAt(i).setBackground(null);
        }
    }

    public final int k(View view) {
        return Math.max(view.getHeight(), view.getMinimumHeight());
    }

    public final int l() {
        int i = this.cachedInsetHeight;
        if (i > 0) {
            return i;
        }
        int i2 = this.lastNotifiedInsetHeight;
        if (i2 > 0) {
            return i2;
        }
        if (p()) {
            return s();
        }
        return 0;
    }

    @JvmOverloads
    public final void n(boolean forceNotify) {
        if (forceNotify) {
            this.forceNextNotify = true;
        }
        if (this.insetPending) {
            return;
        }
        this.insetPending = true;
        this.appBar.post(this.insetRunnable);
    }

    public final boolean p() {
        int totalScrollRange;
        View view = this.appBar;
        AppBarLayout appBarLayout = view instanceof AppBarLayout ? (AppBarLayout) view : null;
        if (appBarLayout == null || (totalScrollRange = appBarLayout.getTotalScrollRange()) <= 0) {
            return true;
        }
        int i = this.lastAppBarOffset;
        return i != Integer.MIN_VALUE ? i == 0 || i <= (-totalScrollRange) : appBarLayout.getTop() == 0 || appBarLayout.getTop() <= (-totalScrollRange);
    }

    public final boolean q() {
        View view = this.dateBar;
        return view != null && view.getVisibility() == 0 && k(view) <= 0;
    }

    public final View r() {
        View view = this.dateBar;
        if (view == null || view.getVisibility() != 0) {
            return this.segment;
        }
        if (k(view) > 0) {
            return view;
        }
        return null;
    }

    public final int s() {
        if (q()) {
            return 0;
        }
        int iT = t();
        if (iT > 0) {
            return iT;
        }
        View view = this.appBar;
        return o84.s(view instanceof COUICollapsableAppBarLayout ? (COUICollapsableAppBarLayout) view : null);
    }

    public final void setOnInsetChangedListener(@Nullable a listener) {
        this.insetChangedListener = listener;
    }

    public final int t() {
        View view = this.contentView;
        if (view == null) {
            return 0;
        }
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null && this.appBar.getParent() == view2 && this.appBar.getHeight() > 0) {
            int top = view.getTop();
            int iF = f(view2) - top;
            if (iF > 0) {
                return iF;
            }
            int bottom = this.appBar.getBottom() - top;
            if (bottom > 0) {
                return bottom;
            }
        }
        return 0;
    }

    public final void v() {
        o84.p(this.segment);
        o84.p(this.dateBar);
    }

    public final void w() {
        this.insetChangedListener = null;
        this.insetPending = false;
        this.forceNextNotify = false;
        this.appBar.removeCallbacks(this.insetRunnable);
        this.appBar.removeOnLayoutChangeListener(this.appBarLayoutListener);
        View view = this.dateBar;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.dateBarLayoutListener);
        }
        View view2 = this.appBar;
        AppBarLayout appBarLayout = view2 instanceof AppBarLayout ? (AppBarLayout) view2 : null;
        if (appBarLayout != null) {
            appBarLayout.removeOnOffsetChangedListener(this.offsetListener);
        }
        this.cachedInsetHeight = 0;
        this.lastNotifiedInsetHeight = 0;
        this.lastAppBarOffset = Integer.MIN_VALUE;
    }

    public final void x() {
        View view = this.appBar;
        COUICollapsableAppBarLayout cOUICollapsableAppBarLayout = view instanceof COUICollapsableAppBarLayout ? (COUICollapsableAppBarLayout) view : null;
        if (cOUICollapsableAppBarLayout != null) {
            o84.w(cOUICollapsableAppBarLayout, this.collapsingToolbar, this.segment);
        }
        v();
        this.appBar.post(new Runnable() { // from class: com.oplus.aiunit.vision.rsj
            @Override // java.lang.Runnable
            public final void run() {
                ssj.y(this.i);
            }
        });
        i();
        h();
        this.appBar.addOnAttachStateChangeListener(new b());
        this.appBar.addOnLayoutChangeListener(this.appBarLayoutListener);
        View view2 = this.dateBar;
        if (view2 != null) {
            view2.addOnLayoutChangeListener(this.dateBarLayoutListener);
        }
        View view3 = this.appBar;
        AppBarLayout appBarLayout = view3 instanceof AppBarLayout ? (AppBarLayout) view3 : null;
        if (appBarLayout != null) {
            appBarLayout.addOnOffsetChangedListener(this.offsetListener);
        }
        o(this, false, 1, null);
    }

    public final Integer z(View view, View ancestor) {
        int top = 0;
        while (view != null && view != ancestor) {
            top += view.getTop();
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (view == ancestor) {
            return Integer.valueOf(top);
        }
        return null;
    }

    public /* synthetic */ ssj(View view, COUICollapsingToolbarLayout cOUICollapsingToolbarLayout, View view2, View view3, View view4, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, (i & 2) != 0 ? null : cOUICollapsingToolbarLayout, (i & 4) != 0 ? null : view2, (i & 8) != 0 ? null : view3, (i & 16) != 0 ? null : view4, (i & 32) != 0 ? null : function0);
    }
}
