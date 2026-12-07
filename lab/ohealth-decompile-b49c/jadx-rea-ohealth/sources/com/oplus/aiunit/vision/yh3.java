package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.COUICollapsableAppBarLayout;
import com.google.android.material.appbar.COUICollapsingToolbarLayout;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001f2\u00020\u0001:\u0002 \"B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010*¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/yh3;", "", "Lcom/google/android/material/appbar/COUICollapsableAppBarLayout;", "mAppBarLayout", "Lcom/google/android/material/appbar/COUICollapsingToolbarLayout;", "mCollapsingToolbarLayout", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "mToolbar", "<init>", "(Lcom/google/android/material/appbar/COUICollapsableAppBarLayout;Lcom/google/android/material/appbar/COUICollapsingToolbarLayout;Lcom/coui/appcompat/toolbar/COUIToolbar;)V", "", "c", "()V", "Landroid/view/ViewGroup;", "viewGroup", "g", "(Landroid/view/ViewGroup;)V", "", DBHealthReviewPlan.TITLE, "subtitle", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/View;", "view", "Lcom/oplus/aiunit/vision/yh3$b;", "traverseAttr", "j", "(Landroid/view/View;Lcom/oplus/aiunit/vision/yh3$b;)V", "", "e", "(Landroid/view/View;)Z", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/google/android/material/appbar/COUICollapsableAppBarLayout;", "b", "Lcom/google/android/material/appbar/COUICollapsingToolbarLayout;", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "", "d", UserInfo.SEX_FEMALE, "mScrollFraction", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mSubtitle", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class yh3 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final COUICollapsableAppBarLayout mAppBarLayout;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final COUICollapsingToolbarLayout mCollapsingToolbarLayout;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final COUIToolbar mToolbar;

    /* renamed from: d, reason: from kotlin metadata */
    public float mScrollFraction;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public TextView mSubtitle;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/yh3$b;", "", "", "hasSkippedFirstRecycler", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "b", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.yh3$b, reason: from toString */
    public static final /* data */ class TraverseAttr {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public boolean hasSkippedFirstRecycler;

        public TraverseAttr(boolean z) {
            this.hasSkippedFirstRecycler = z;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getHasSkippedFirstRecycler() {
            return this.hasSkippedFirstRecycler;
        }

        public final void b(boolean z) {
            this.hasSkippedFirstRecycler = z;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TraverseAttr) && this.hasSkippedFirstRecycler == ((TraverseAttr) other).hasSkippedFirstRecycler;
        }

        public int hashCode() {
            return Boolean.hashCode(this.hasSkippedFirstRecycler);
        }

        @NotNull
        public String toString() {
            return "TraverseAttr(hasSkippedFirstRecycler=" + this.hasSkippedFirstRecycler + ")";
        }
    }

    public yh3(@NotNull COUICollapsableAppBarLayout mAppBarLayout, @NotNull COUICollapsingToolbarLayout mCollapsingToolbarLayout, @NotNull COUIToolbar mToolbar) {
        Intrinsics.checkNotNullParameter(mAppBarLayout, "mAppBarLayout");
        Intrinsics.checkNotNullParameter(mCollapsingToolbarLayout, "mCollapsingToolbarLayout");
        Intrinsics.checkNotNullParameter(mToolbar, "mToolbar");
        this.mAppBarLayout = mAppBarLayout;
        this.mCollapsingToolbarLayout = mCollapsingToolbarLayout;
        this.mToolbar = mToolbar;
    }

    public static final void d(yh3 yh3Var, AppBarLayout appBarLayout, int i) {
        f2b.o("CommonAppBarLayout", "initAppBarLayout " + i);
        if (appBarLayout == null || appBarLayout.getTotalScrollRange() == 0) {
            return;
        }
        float fAbs = Math.abs(i) / appBarLayout.getTotalScrollRange();
        if (yh3Var.mScrollFraction == fAbs) {
            return;
        }
        yh3Var.mScrollFraction = fAbs;
    }

    public static final void i(COUICollapsableAppBarLayout cOUICollapsableAppBarLayout) throws Resources.NotFoundException {
        cOUICollapsableAppBarLayout.updateSubtitle();
    }

    public final void c() throws Resources.NotFoundException {
        this.mAppBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: com.oplus.aiunit.vision.xh3
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                yh3.d(this.a, appBarLayout, i);
            }
        });
        f();
    }

    public final boolean e(View view) {
        return (view instanceof RecyclerView) || (view instanceof ScrollView) || (view instanceof ViewPager2);
    }

    public final void f() throws Resources.NotFoundException {
        this.mAppBarLayout.setSubtitleHideEnable(false);
    }

    public final void g(@NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        j(viewGroup, new TraverseAttr(false));
    }

    public final void h(@NotNull String title, @Nullable String subtitle) {
        TextView textView;
        Intrinsics.checkNotNullParameter(title, "title");
        this.mCollapsingToolbarLayout.setTitle(title);
        this.mToolbar.setSubtitle(subtitle);
        int i = TextUtils.isEmpty(subtitle) ? 8 : 0;
        TextView textView2 = this.mSubtitle;
        boolean z = textView2 != null && i == textView2.getVisibility();
        TextView textView3 = this.mSubtitle;
        if (textView3 != null) {
            textView3.setText(subtitle);
        }
        TextView textView4 = this.mSubtitle;
        if (textView4 != null) {
            textView4.setVisibility(i);
        }
        if (z) {
            return;
        }
        final COUICollapsableAppBarLayout cOUICollapsableAppBarLayout = this.mAppBarLayout;
        if (cOUICollapsableAppBarLayout == null) {
            cOUICollapsableAppBarLayout = null;
        }
        if (cOUICollapsableAppBarLayout != null) {
            TextView textView5 = this.mSubtitle;
            if (textView5 != null && textView5.getMeasuredHeight() == 0 && (textView = this.mSubtitle) != null) {
                textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            }
            cOUICollapsableAppBarLayout.post(new Runnable() { // from class: com.oplus.aiunit.vision.wh3
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    yh3.i(cOUICollapsableAppBarLayout);
                }
            });
        }
    }

    public final void j(View view, TraverseAttr traverseAttr) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                Intrinsics.checkNotNull(childAt);
                if (e(childAt)) {
                    if (!traverseAttr.getHasSkippedFirstRecycler()) {
                        traverseAttr.b(true);
                    } else if (childAt instanceof RecyclerView) {
                        ((RecyclerView) childAt).setNestedScrollingEnabled(false);
                    } else if (childAt instanceof ScrollView) {
                        ((ScrollView) childAt).setNestedScrollingEnabled(false);
                    } else if (childAt instanceof ViewPager2) {
                        ((ViewPager2) childAt).setNestedScrollingEnabled(false);
                    }
                }
                j(childAt, traverseAttr);
            }
        }
    }
}
