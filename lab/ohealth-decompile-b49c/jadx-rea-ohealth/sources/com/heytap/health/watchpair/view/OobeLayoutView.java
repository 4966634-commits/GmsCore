package com.heytap.health.watchpair.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.R$styleable;
import com.heytap.health.watchpair.view.OobeLayoutView;
import com.oplus.aiunit.vision.e68;
import com.oplus.aiunit.vision.mb1;
import com.oplus.aiunit.vision.njo;
import com.oplus.aiunit.vision.nsa;
import com.oplus.anim.EffectiveAnimationView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b!\u0010 J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\"\u0010 J\u0015\u0010#\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b#\u0010 J\u0015\u0010$\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b$\u0010 J\u0015\u0010%\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b%\u0010 J\u0015\u0010&\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b&\u0010 J\u0015\u0010'\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b'\u0010 J\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010)R\u0017\u0010/\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u00102\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b1\u0010.R\u0017\u00105\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b3\u0010,\u001a\u0004\b4\u0010.R\u0017\u00108\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u0010.R\u0017\u0010;\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b9\u0010,\u001a\u0004\b:\u0010.R\u0014\u0010>\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0017\u0010D\u001a\u00020?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010G\u001a\u00020?8\u0006¢\u0006\f\n\u0004\bE\u0010A\u001a\u0004\bF\u0010CR\u0017\u0010M\u001a\u00020H8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010P\u001a\u00020H8\u0006¢\u0006\f\n\u0004\bN\u0010J\u001a\u0004\bO\u0010LR\u0017\u0010V\u001a\u00020Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010Y\u001a\u00020H8\u0006¢\u0006\f\n\u0004\bW\u0010J\u001a\u0004\bX\u0010LR\u0017\u0010_\u001a\u00020Z8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010b\u001a\u00020H8\u0006¢\u0006\f\n\u0004\b`\u0010J\u001a\u0004\ba\u0010LR\u0017\u0010h\u001a\u00020c8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR$\u0010p\u001a\u0004\u0018\u00010i8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010s¨\u0006u"}, d2 = {"Lcom/heytap/health/watchpair/view/OobeLayoutView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/oplus/aiunit/vision/e68;", "inflaterBean", "", "c", "(Lcom/oplus/aiunit/vision/e68;)V", "iconRes", "setStepIcon", "(Ljava/lang/Integer;)V", "", DBHealthReviewPlan.TITLE, "setStepTitle", "(Ljava/lang/CharSequence;)V", "", "showMask", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", "Lcom/oplus/aiunit/vision/mb1;", "d", "(Lcom/oplus/aiunit/vision/mb1;)V", "Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;", "layoutParams", "setDefaultCenterLayoutParams", "(Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;)V", "setPrefContentLayoutParams", "setListAboveProgressLayoutParams", "setDefaultBottomLayoutParams", "setDefaultCenterBottomLayoutParams", "setTipLayoutParams", "setWatchCenterLayoutParams", "f", "e", "()V", "Landroidx/constraintlayout/widget/Guideline;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/constraintlayout/widget/Guideline;", "getTitleLine", "()Landroidx/constraintlayout/widget/Guideline;", "titleLine", "j", "getTitleTipLine", "titleTipLine", "k", "getCenterTopLine", "centerTopLine", CmcdData.STREAM_TYPE_LIVE, "getCenterLine", "centerLine", CmcdData.OBJECT_TYPE_MANIFEST, "getBtmLine", "btmLine", "n", "Landroidx/constraintlayout/widget/ConstraintLayout;", "contentView", "Landroid/widget/TextView;", "o", "Landroid/widget/TextView;", "getTvTitle", "()Landroid/widget/TextView;", "tvTitle", TtmlNode.TAG_P, "getTvTitleTip", "tvTitleTip", "Landroid/view/View;", "q", "Landroid/view/View;", "getTitleTipRoot", "()Landroid/view/View;", "titleTipRoot", "r", "getTipMask", "tipMask", "Lcom/oplus/anim/EffectiveAnimationView;", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/anim/EffectiveAnimationView;", "getStepIcon", "()Lcom/oplus/anim/EffectiveAnimationView;", "stepIcon", "t", "getBottomSpacer", "bottomSpacer", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "u", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "getDevicePageLayout", "()Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "devicePageLayout", "v", "getHeaderBottom", "headerBottom", "Landroidx/fragment/app/FragmentContainerView;", "w", "Landroidx/fragment/app/FragmentContainerView;", "getContentFragmentContainer", "()Landroidx/fragment/app/FragmentContainerView;", "contentFragmentContainer", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "x", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "getToolbar", "()Lcom/coui/appcompat/toolbar/COUIToolbar;", "setToolbar", "(Lcom/coui/appcompat/toolbar/COUIToolbar;)V", "toolbar", "Landroid/animation/ValueAnimator;", "y", "Landroid/animation/ValueAnimator;", "iconAnimator", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOobeLayoutView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OobeLayoutView.kt\ncom/heytap/health/watchpair/view/OobeLayoutView\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,319:1\n50#2,12:320\n*S KotlinDebug\n*F\n+ 1 OobeLayoutView.kt\ncom/heytap/health/watchpair/view/OobeLayoutView\n*L\n196#1:320,12\n*E\n"})
/* loaded from: classes2.dex */
public class OobeLayoutView extends ConstraintLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Guideline titleLine;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Guideline titleTipLine;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Guideline centerTopLine;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Guideline centerLine;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Guideline btmLine;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final ConstraintLayout contentView;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final TextView tvTitle;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final TextView tvTitleTip;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final View titleTipRoot;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final View tipMask;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final EffectiveAnimationView stepIcon;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final View bottomSpacer;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final DevicePageLayout devicePageLayout;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final View headerBottom;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final FragmentContainerView contentFragmentContainer;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public COUIToolbar toolbar;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator iconAnimator;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OobeLayoutView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void g(OobeLayoutView oobeLayoutView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        EffectiveAnimationView effectiveAnimationView = oobeLayoutView.stepIcon;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        effectiveAnimationView.setProgress(((Float) animatedValue).floatValue());
    }

    public final void c(e68 inflaterBean) {
        Context context = getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity == null) {
            throw new IllegalStateException("OOBE Fragment content requires a FragmentActivity host");
        }
        ViewGroup.LayoutParams layoutParams = this.contentFragmentContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        inflaterBean.a().invoke(layoutParams2);
        this.contentFragmentContainer.setLayoutParams(layoutParams2);
        this.contentFragmentContainer.setVisibility(0);
        if (fragmentActivity.getSupportFragmentManager().findFragmentByTag(inflaterBean.getTag()) == null) {
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction()");
            fragmentTransactionBeginTransaction.replace(this.contentFragmentContainer.getId(), inflaterBean.b().invoke(), inflaterBean.getTag());
            fragmentTransactionBeginTransaction.commitNow();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(@NotNull mb1 inflaterBean) {
        View viewInflate;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(inflaterBean, "inflaterBean");
        boolean z = inflaterBean instanceof e68;
        if (z) {
            c((e68) inflaterBean);
            return;
        }
        if (inflaterBean instanceof nsa) {
            viewInflate = LayoutInflater.from(getContext()).inflate(((nsa) inflaterBean).getLayoutId(), (ViewGroup) this.contentView, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            layoutParams = viewInflate.getLayoutParams();
        } else {
            if (!(inflaterBean instanceof njo)) {
                if (!z) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new IllegalStateException("Fragment content must be added through addFragment");
            }
            njo njoVar = (njo) inflaterBean;
            View view = njoVar.getView();
            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(0, 0);
            njoVar.getView().setLayoutParams(layoutParams2);
            viewInflate = view;
            layoutParams = layoutParams2;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams3.startToStart = 0;
            layoutParams3.endToEnd = 0;
            inflaterBean.a().invoke(layoutParams);
        }
        this.contentView.addView(viewInflate);
        if (viewInflate instanceof PairFailView) {
            return;
        }
        this.stepIcon.bringToFront();
        this.tvTitle.bringToFront();
    }

    public final void e() {
        this.titleTipLine.setGuidelinePercent(1.0f);
    }

    public final void f(@NotNull ConstraintLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        layoutParams.topToTop = 0;
        layoutParams.bottomToBottom = 0;
    }

    @NotNull
    public final View getBottomSpacer() {
        return this.bottomSpacer;
    }

    @NotNull
    public final Guideline getBtmLine() {
        return this.btmLine;
    }

    @NotNull
    public final Guideline getCenterLine() {
        return this.centerLine;
    }

    @NotNull
    public final Guideline getCenterTopLine() {
        return this.centerTopLine;
    }

    @NotNull
    public final FragmentContainerView getContentFragmentContainer() {
        return this.contentFragmentContainer;
    }

    @NotNull
    public final DevicePageLayout getDevicePageLayout() {
        return this.devicePageLayout;
    }

    @NotNull
    public final View getHeaderBottom() {
        return this.headerBottom;
    }

    @NotNull
    public final EffectiveAnimationView getStepIcon() {
        return this.stepIcon;
    }

    @NotNull
    public final View getTipMask() {
        return this.tipMask;
    }

    @NotNull
    public final Guideline getTitleLine() {
        return this.titleLine;
    }

    @NotNull
    public final Guideline getTitleTipLine() {
        return this.titleTipLine;
    }

    @NotNull
    public final View getTitleTipRoot() {
        return this.titleTipRoot;
    }

    @Nullable
    public final COUIToolbar getToolbar() {
        return this.toolbar;
    }

    @NotNull
    public final TextView getTvTitle() {
        return this.tvTitle;
    }

    @NotNull
    public final TextView getTvTitleTip() {
        return this.tvTitleTip;
    }

    public final void h(boolean showMask) {
        CharSequence text = this.tvTitleTip.getText();
        boolean z = text == null || StringsKt.isBlank(text);
        this.titleTipRoot.setVisibility(z ? 8 : 0);
        this.tipMask.setVisibility((z || !showMask) ? 8 : 0);
    }

    public final void setDefaultBottomLayoutParams(@NotNull ConstraintLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        layoutParams.topToTop = -1;
        layoutParams.topToBottom = -1;
        layoutParams.bottomToBottom = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
    }

    public final void setDefaultCenterBottomLayoutParams(@NotNull ConstraintLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        layoutParams.topToTop = this.titleTipLine.getId();
        layoutParams.bottomToBottom = this.btmLine.getId();
    }

    public final void setDefaultCenterLayoutParams(@NotNull ConstraintLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        layoutParams.topToTop = -1;
        layoutParams.topToBottom = this.headerBottom.getId();
        layoutParams.bottomToBottom = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics());
    }

    public final void setListAboveProgressLayoutParams(@NotNull ConstraintLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        layoutParams.topToTop = -1;
        layoutParams.topToBottom = this.headerBottom.getId();
        layoutParams.bottomToBottom = -1;
        layoutParams.bottomToTop = this.bottomSpacer.getId();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics());
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics());
    }

    public final void setPrefContentLayoutParams(@NotNull ConstraintLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        layoutParams.topToTop = -1;
        layoutParams.topToBottom = this.headerBottom.getId();
        layoutParams.bottomToBottom = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics());
    }

    public final void setStepIcon(@Nullable Integer iconRes) {
        if (iconRes == null || iconRes.intValue() == 0) {
            this.stepIcon.setVisibility(4);
            return;
        }
        this.stepIcon.setVisibility(0);
        this.stepIcon.setAnimation(iconRes.intValue());
        this.stepIcon.bringToFront();
        ValueAnimator valueAnimator = this.iconAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.6666667f);
        valueAnimatorOfFloat.setDuration(800L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.xjd
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                OobeLayoutView.g(this.i, valueAnimator2);
            }
        });
        valueAnimatorOfFloat.start();
        this.iconAnimator = valueAnimatorOfFloat;
    }

    public final void setStepTitle(@Nullable CharSequence title) {
        TextView textView = this.tvTitle;
        if (title == null) {
            title = "";
        }
        textView.setText(title);
    }

    public final void setTipLayoutParams(@NotNull ConstraintLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        layoutParams.topToBottom = this.tvTitle.getId();
        layoutParams.bottomToBottom = this.titleTipLine.getId();
    }

    public final void setToolbar(@Nullable COUIToolbar cOUIToolbar) {
        this.toolbar = cOUIToolbar;
    }

    public final void setWatchCenterLayoutParams(@NotNull ConstraintLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        layoutParams.topToTop = -1;
        layoutParams.topToBottom = this.headerBottom.getId();
        layoutParams.bottomToTop = this.bottomSpacer.getId();
        layoutParams.verticalBias = 0.0f;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OobeLayoutView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ OobeLayoutView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OobeLayoutView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.OobeLayoutView);
            boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.OobeLayoutView_olv_addtoolbar, true);
            typedArrayObtainStyledAttributes.recycle();
            LayoutInflater.from(context).inflate(R$layout.layout_oobe_view, (ViewGroup) this, true);
            View viewFindViewById = findViewById(R$id.dpl_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.devicePageLayout = (DevicePageLayout) viewFindViewById;
            View viewFindViewById2 = findViewById(R$id.title_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.titleLine = (Guideline) viewFindViewById2;
            View viewFindViewById3 = findViewById(R$id.title_tip_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.titleTipLine = (Guideline) viewFindViewById3;
            View viewFindViewById4 = findViewById(R$id.oobe_header_bottom);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.headerBottom = viewFindViewById4;
            View viewFindViewById5 = findViewById(R$id.center_top_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.centerTopLine = (Guideline) viewFindViewById5;
            View viewFindViewById6 = findViewById(R$id.center_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.centerLine = (Guideline) viewFindViewById6;
            View viewFindViewById7 = findViewById(R$id.btn_bottom_line);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.btmLine = (Guideline) viewFindViewById7;
            View viewFindViewById8 = findViewById(R$id.layout_oobe);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.contentView = (ConstraintLayout) viewFindViewById8;
            View viewFindViewById9 = findViewById(R$id.oobe_content_fragment);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.contentFragmentContainer = (FragmentContainerView) viewFindViewById9;
            View viewFindViewById10 = findViewById(R$id.tv_oobe_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.tvTitle = (TextView) viewFindViewById10;
            View viewFindViewById11 = findViewById(R$id.tv_oobe_title_tip);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.tvTitleTip = (TextView) viewFindViewById11;
            View viewFindViewById12 = findViewById(R$id.nsv_oobe_title_tip_root);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.titleTipRoot = viewFindViewById12;
            View viewFindViewById13 = findViewById(R$id.view_mask);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.tipMask = viewFindViewById13;
            View viewFindViewById14 = findViewById(R$id.iv_oobe_step);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            this.stepIcon = (EffectiveAnimationView) viewFindViewById14;
            View viewFindViewById15 = findViewById(R$id.oobe_bottom_spacer);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
            this.bottomSpacer = viewFindViewById15;
            if (z) {
                View viewFindViewById16 = findViewById(R$id.vs_toolbar);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
                this.toolbar = (COUIToolbar) ((ViewStub) viewFindViewById16).inflate().findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
            }
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
    }
}
