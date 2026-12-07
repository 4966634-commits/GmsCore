package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.daily.view.drawable.DailyActProgressView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JE\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u0016\u0010 \u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0016\u0010$\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0016\u0010&\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001f¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/yq4;", "", "Landroid/view/View;", "mView", "<init>", "(Landroid/view/View;)V", "Landroid/content/Context;", "context", "", "step", "calories", "duration", "Frequency", "padding", "margin", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;FFFFFF)V", "b", "()V", "d", "", "c", "(I)V", "Lcom/heytap/health/daily/view/drawable/DailyActProgressView;", "Lcom/heytap/health/daily/view/drawable/DailyActProgressView;", "icStep", "icCalorie", "icDuration", "icFrequency", "e", UserInfo.SEX_FEMALE, "mCurrentStep", "f", "mCurrentCalorie", "g", "mDuration", CmcdData.STREAMING_FORMAT_HLS, "mActive", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class yq4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final DailyActProgressView icStep;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final DailyActProgressView icCalorie;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final DailyActProgressView icDuration;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final DailyActProgressView icFrequency;

    /* renamed from: e, reason: from kotlin metadata */
    public float mCurrentStep;

    /* renamed from: f, reason: from kotlin metadata */
    public float mCurrentCalorie;

    /* renamed from: g, reason: from kotlin metadata */
    public float mDuration;

    /* renamed from: h, reason: from kotlin metadata */
    public float mActive;

    public yq4(@NotNull View mView) {
        Intrinsics.checkNotNullParameter(mView, "mView");
        View viewFindViewById = mView.findViewById(com.heytap.health.daily.R$id.ic_step);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.icStep = (DailyActProgressView) viewFindViewById;
        View viewFindViewById2 = mView.findViewById(com.heytap.health.daily.R$id.ic_consumption);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.icCalorie = (DailyActProgressView) viewFindViewById2;
        View viewFindViewById3 = mView.findViewById(com.heytap.health.daily.R$id.ic_exercise_duration);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.icDuration = (DailyActProgressView) viewFindViewById3;
        View viewFindViewById4 = mView.findViewById(com.heytap.health.daily.R$id.ic_activity_frequency);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.icFrequency = (DailyActProgressView) viewFindViewById4;
        this.mCurrentStep = -1.0f;
        this.mCurrentCalorie = -1.0f;
        this.mDuration = -1.0f;
        this.mActive = -1.0f;
    }

    public final void a(@NotNull Context context, float step, float calories, float duration, float Frequency, float padding, float margin) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (margin > 0.0f) {
            c(oth.a(context, margin));
        }
        int i = ml0.o(context) ? com.heytap.health.health_base.R$color.health_base_blacka : com.heytap.health.health_base.R$color.health_base_black_50alpha;
        if (Float.compare(this.mCurrentStep, step) != 0) {
            this.icStep.e(context.getColor(com.heytap.health.health_base.R$color.health_daily_activity_step_OPlus), context.getColor(com.heytap.health.health_base.R$color.health_daily_activity_step_In), context.getColor(i), step, oth.a(context, padding));
            this.mCurrentStep = step;
        }
        if (Float.compare(this.mCurrentCalorie, calories) != 0) {
            this.icCalorie.e(context.getColor(com.heytap.health.health_base.R$color.health_daily_activity_calories_OPlus), context.getColor(com.heytap.health.health_base.R$color.health_daily_activity_calories_In), context.getColor(i), calories, oth.a(context, padding));
            this.mCurrentCalorie = calories;
        }
        if (Float.compare(this.mDuration, duration) != 0) {
            this.icDuration.e(context.getColor(com.heytap.health.health_base.R$color.health_daily_activity_exercise_duration_OPlus), context.getColor(com.heytap.health.health_base.R$color.health_daily_activity_exercise_duration_In), context.getColor(i), duration, oth.a(context, padding));
            this.mDuration = duration;
        }
        if (Float.compare(this.mActive, Frequency) != 0) {
            this.icFrequency.e(context.getColor(com.heytap.health.health_base.R$color.health_daily_activity_activity_frequency_OPlus), context.getColor(com.heytap.health.health_base.R$color.health_daily_activity_activity_frequency_In), context.getColor(i), Frequency, oth.a(context, padding));
            this.mActive = Frequency;
        }
    }

    public final void b() {
        f2b.c("DailyActProgressViewGroup", "invalidateView");
        this.icStep.invalidate();
        this.icCalorie.invalidate();
        this.icDuration.invalidate();
        this.icFrequency.invalidate();
    }

    public final void c(int margin) {
        ViewGroup.LayoutParams layoutParams = this.icStep.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = margin;
        layoutParams2.setMarginEnd(margin);
        this.icStep.setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = this.icCalorie.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = margin;
        layoutParams4.setMarginStart(margin);
        this.icCalorie.setLayoutParams(layoutParams4);
        ViewGroup.LayoutParams layoutParams5 = this.icDuration.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
        ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin = margin;
        layoutParams6.setMarginEnd(margin);
        this.icDuration.setLayoutParams(layoutParams6);
        ViewGroup.LayoutParams layoutParams7 = this.icFrequency.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams8 = (ConstraintLayout.LayoutParams) layoutParams7;
        ((ViewGroup.MarginLayoutParams) layoutParams8).topMargin = margin;
        layoutParams8.setMarginStart(margin);
        this.icFrequency.setLayoutParams(layoutParams8);
    }

    public final void d() {
        this.icStep.h();
        this.icCalorie.h();
        this.icDuration.h();
        this.icFrequency.h();
    }
}
