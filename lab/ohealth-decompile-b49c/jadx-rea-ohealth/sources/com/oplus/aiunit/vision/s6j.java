package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.dialog.BaseCOUIBottomSheetDialog;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.healthbase.view.HealthBubbleView;
import com.heytap.health.sleep.view.SleepRegularityChart;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001=B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0013\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010$R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010.R\u0016\u00102\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010:¨\u0006>"}, d2 = {"Lcom/oplus/aiunit/vision/s6j;", "Lcom/oplus/aiunit/vision/ss8;", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;)V", "", "y", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "itemView", "f", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/p6j;", "sleepLawBean", "u", "(Lcom/oplus/aiunit/vision/p6j;)V", "v", "time", "", "t", "(I)Ljava/lang/String;", TtmlNode.TAG_P, "Lcom/heytap/health/base/base/BaseFragment;", "getFragment", "()Lcom/heytap/health/base/base/BaseFragment;", "Landroid/widget/TextView;", "q", "Landroid/widget/TextView;", "tvStatus", "r", "tvDetailStatus", CmcdData.STREAMING_FORMAT_SS, "tvDetailStatus2", "Lcom/heytap/health/sleep/view/SleepRegularityChart;", "Lcom/heytap/health/sleep/view/SleepRegularityChart;", "sleepRegularityChart", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "bubbleView", "Landroidx/fragment/app/FragmentActivity;", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "", "w", UserInfo.SEX_FEMALE, "imageViewHeight", "x", "Lcom/oplus/aiunit/vision/p6j;", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "couiBottomSheetDialog", "z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepLawCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepLawCard.kt\ncom/heytap/health/sleep/week/card/SleepLawCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n1869#2,2:273\n1#3:275\n*S KotlinDebug\n*F\n+ 1 SleepLawCard.kt\ncom/heytap/health/sleep/week/card/SleepLawCard\n*L\n212#1:273,2\n*E\n"})
/* loaded from: classes11.dex */
public final class s6j extends ss8 {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final BaseFragment fragment;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public TextView tvStatus;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public TextView tvDetailStatus;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public TextView tvDetailStatus2;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public SleepRegularityChart sleepRegularityChart;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public HealthBubbleView bubbleView;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public FragmentActivity fragmentActivity;

    /* renamed from: w, reason: from kotlin metadata */
    public float imageViewHeight;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public p6j sleepLawBean;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog couiBottomSheetDialog;
    public static final int A = 8;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/s6j$b", "Lcom/oplus/aiunit/vision/mp9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements mp9 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.mp9
        public void a() {
            hnh.m("health_sleep_share_preference").D("sleep_week_law_bubble_tips", true);
            s6j.this.y();
        }
    }

    public s6j(@NotNull BaseFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.fragmentActivity = fragmentActivityRequireActivity;
    }

    public static final String w(p6j p6jVar, int i, int i2) {
        return (i < 0 || i >= p6jVar.d().size()) ? "" : vgp.e(wv8.a.f(p6jVar.d().get(i).getDate()));
    }

    public static final String x(int i) {
        int i2 = i / 60;
        if (i2 >= 24) {
            i2 -= 24;
        }
        return d3d.c(i2, i % 60);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y() {
        if (this.couiBottomSheetDialog == null) {
            View viewInflate = this.fragmentActivity.getLayoutInflater().inflate(com.heytap.health.sleep.R$layout.health_sleep_snore_risk_bubble_tips_dialog, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip1);
            TextView textView2 = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip2);
            TextView textView3 = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip3);
            textView.setText(n().getString(com.heytap.health.sleep.R$string.health_sleep_law_bubble_tip1));
            textView2.setText(n().getString(com.heytap.health.sleep.R$string.health_sleep_law_bubble_tip2));
            textView3.setVisibility(8);
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = new BaseCOUIBottomSheetDialog(n(), com.support.panel.R$style.DefaultBottomSheetDialog);
            this.couiBottomSheetDialog = baseCOUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setTitle(n().getString(com.heytap.health.sleep.R$string.health_sleep_law_bubble_tip));
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.couiBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
            baseCOUIBottomSheetDialog2.setContentView(viewInflate);
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = this.couiBottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.show();
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.sleep.R$layout.health_sleep_history_view_law_card;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void f(@Nullable Context context, @Nullable View itemView, @Nullable View cardView) {
        super.f(context, itemView, cardView);
        if (cardView != null) {
            rlo.d(this.fragment, cardView);
        }
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        View viewA = a(cardView, com.heytap.health.sleep.R$id.tv_status);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.widget.TextView");
        this.tvStatus = (TextView) viewA;
        View viewA2 = a(cardView, com.heytap.health.sleep.R$id.tv_detail_status);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.TextView");
        this.tvDetailStatus = (TextView) viewA2;
        View viewA3 = a(cardView, com.heytap.health.sleep.R$id.tv_detail_status2);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.TextView");
        this.tvDetailStatus2 = (TextView) viewA3;
        View viewA4 = a(cardView, com.heytap.health.sleep.R$id.sleepRegularityChart);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type com.heytap.health.sleep.view.SleepRegularityChart");
        this.sleepRegularityChart = (SleepRegularityChart) viewA4;
        View viewA5 = a(cardView, com.heytap.health.sleep.R$id.bubble_view);
        Intrinsics.checkNotNull(viewA5, "null cannot be cast to non-null type com.heytap.health.healthbase.view.HealthBubbleView");
        HealthBubbleView healthBubbleView = (HealthBubbleView) viewA5;
        this.bubbleView = healthBubbleView;
        if (healthBubbleView != null) {
            healthBubbleView.setOnBubbleClickListener(new b());
        }
        this.imageViewHeight = UIUtil.dip(context, 16.0f);
        p6j p6jVar = this.sleepLawBean;
        if (p6jVar != null) {
            u(p6jVar);
        }
    }

    @SuppressLint({"DefaultLocale"})
    public final String t(int time) {
        int i = time / 60;
        if (i >= 24) {
            i -= 24;
        }
        String strC = d3d.c(i, time % 60);
        Intrinsics.checkNotNullExpressionValue(strC, "formatHourMinute(...)");
        return strC;
    }

    public final void u(@Nullable p6j sleepLawBean) {
        String string;
        List<SleepMainData> listD;
        Drawable drawable;
        String str;
        String str2;
        Drawable drawable2;
        this.sleepLawBean = sleepLawBean;
        if (this.tvStatus == null) {
            return;
        }
        if (sleepLawBean == null) {
            TextView textView = this.tvDetailStatus;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.tvDetailStatus2;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            SleepRegularityChart sleepRegularityChart = this.sleepRegularityChart;
            if (sleepRegularityChart != null) {
                sleepRegularityChart.setVisibility(8);
            }
            TextView textView3 = this.tvStatus;
            if (textView3 != null) {
                textView3.setText(n().getString(com.heytap.health.health_base.R$string.health_base_no_data));
                return;
            }
            return;
        }
        if (sleepLawBean.d().isEmpty()) {
            TextView textView4 = this.tvDetailStatus;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            TextView textView5 = this.tvDetailStatus2;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            SleepRegularityChart sleepRegularityChart2 = this.sleepRegularityChart;
            if (sleepRegularityChart2 != null) {
                sleepRegularityChart2.setVisibility(8);
            }
            string = n().getString(com.heytap.health.health_base.R$string.health_base_no_data);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            TextView textView6 = this.tvDetailStatus;
            if (textView6 != null) {
                textView6.setVisibility(0);
            }
            TextView textView7 = this.tvDetailStatus2;
            if (textView7 != null) {
                textView7.setVisibility(0);
            }
            SleepRegularityChart sleepRegularityChart3 = this.sleepRegularityChart;
            if (sleepRegularityChart3 != null) {
                sleepRegularityChart3.setVisibility(0);
            }
            int beforeSleepInTime = sleepLawBean.getBeforeSleepInTime();
            int curSleepInTime = sleepLawBean.getCurSleepInTime();
            int beforeSleepOutTime = sleepLawBean.getBeforeSleepOutTime();
            int curSleepOutTime = sleepLawBean.getCurSleepOutTime();
            if (sleepLawBean.getScore() >= 90) {
                string = n().getString(com.heytap.health.sleep.R$string.health_sleep_regular_tip1);
                Intrinsics.checkNotNull(string);
            } else if (sleepLawBean.getScore() >= 80) {
                string = n().getString(com.heytap.health.sleep.R$string.health_sleep_regular_tip2);
                Intrinsics.checkNotNull(string);
            } else if (sleepLawBean.getScore() >= 60) {
                string = n().getString(com.heytap.health.sleep.R$string.health_sleep_regular_tip3);
                Intrinsics.checkNotNull(string);
            } else if (sleepLawBean.getScore() == -10000) {
                string = n().getString(com.heytap.health.health_base.R$string.health_base_no_data);
                Intrinsics.checkNotNull(string);
            } else {
                string = n().getString(com.heytap.health.sleep.R$string.health_sleep_regular_tip4);
                Intrinsics.checkNotNull(string);
            }
            if (curSleepInTime > 0 && beforeSleepInTime > 0) {
                int i = curSleepInTime - beforeSleepInTime;
                if (i > 0) {
                    drawable = n().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_flag_down);
                    Intrinsics.checkNotNull(drawable);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String string2 = n().getString(com.heytap.health.sleep.R$string.health_sleep_time_range_tip9);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    str = String.format(string2, Arrays.copyOf(new Object[]{j55.c(i, false)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else if (i < 0) {
                    drawable = n().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_flag_up);
                    Intrinsics.checkNotNull(drawable);
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String string3 = n().getString(com.heytap.health.sleep.R$string.health_sleep_time_range_tip10);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    str = String.format(string3, Arrays.copyOf(new Object[]{j55.c(Math.abs(i), false)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    Drawable drawable3 = n().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_flag_even);
                    Intrinsics.checkNotNull(drawable3);
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                    String string4 = n().getString(com.heytap.health.sleep.R$string.health_sleep_time_range_tip11);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    String str3 = String.format(string4, Arrays.copyOf(new Object[]{t(curSleepInTime)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    drawable = drawable3;
                    str = str3;
                }
                int i2 = curSleepOutTime - beforeSleepOutTime;
                if (i2 > 0) {
                    drawable2 = n().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_flag_down);
                    Intrinsics.checkNotNull(drawable2);
                    String string5 = n().getString(com.heytap.health.sleep.R$string.health_sleep_time_range_tip12);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    str2 = String.format(string5, Arrays.copyOf(new Object[]{t(curSleepOutTime), j55.c(i2, false)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                } else if (i2 < 0) {
                    drawable2 = n().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_flag_up);
                    Intrinsics.checkNotNull(drawable2);
                    String string6 = n().getString(com.heytap.health.sleep.R$string.health_sleep_time_range_tip13);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    str2 = String.format(string6, Arrays.copyOf(new Object[]{t(curSleepOutTime), j55.c(Math.abs(i2), false)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                } else {
                    Drawable drawable4 = n().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_ic_flag_even);
                    Intrinsics.checkNotNull(drawable4);
                    String string7 = n().getString(com.heytap.health.sleep.R$string.health_sleep_time_range_tip14);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    str2 = String.format(string7, Arrays.copyOf(new Object[]{t(curSleepOutTime)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    drawable2 = drawable4;
                }
                TextView textView8 = this.tvDetailStatus;
                if (textView8 != null) {
                    float f = this.imageViewHeight;
                    textView8.setText(f09.b(str, (int) f, (int) f, drawable));
                }
                TextView textView9 = this.tvDetailStatus2;
                if (textView9 != null) {
                    float f2 = this.imageViewHeight;
                    textView9.setText(f09.b(str2, (int) f2, (int) f2, drawable2));
                }
            } else if (curSleepInTime > 0) {
                TextView textView10 = this.tvDetailStatus;
                if (textView10 != null) {
                    StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                    String string8 = n().getString(com.heytap.health.sleep.R$string.health_sleep_time_range_tip15);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    String str4 = String.format(string8, Arrays.copyOf(new Object[]{t(curSleepInTime), t(curSleepOutTime)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    textView10.setText(str4);
                }
                TextView textView11 = this.tvDetailStatus2;
                if (textView11 != null) {
                    textView11.setVisibility(8);
                }
            } else {
                TextView textView12 = this.tvDetailStatus;
                if (textView12 != null) {
                    textView12.setVisibility(8);
                }
                TextView textView13 = this.tvDetailStatus2;
                if (textView13 != null) {
                    textView13.setVisibility(8);
                }
                string = n().getString(com.heytap.health.health_base.R$string.health_base_no_data);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        TextView textView14 = this.tvStatus;
        if (textView14 != null) {
            textView14.setText(string);
        }
        if (!Intrinsics.areEqual(string, n().getString(com.heytap.health.health_base.R$string.health_base_no_data)) || hnh.m("health_sleep_share_preference").g("sleep_week_law_bubble_tips")) {
            HealthBubbleView healthBubbleView = this.bubbleView;
            if (healthBubbleView != null) {
                healthBubbleView.setVisibility(8);
            }
        } else {
            HealthBubbleView healthBubbleView2 = this.bubbleView;
            if (healthBubbleView2 != null) {
                healthBubbleView2.setVisibility(0);
            }
        }
        SleepRegularityChart sleepRegularityChart4 = this.sleepRegularityChart;
        if (sleepRegularityChart4 == null || sleepRegularityChart4.getVisibility() != 0 || (listD = sleepLawBean.d()) == null || listD.isEmpty()) {
            return;
        }
        v(sleepLawBean);
    }

    @SuppressLint({"DefaultLocale"})
    public final void v(final p6j sleepLawBean) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (SleepMainData sleepMainData : sleepLawBean.d()) {
            v5j v5jVar = v5j.a;
            int iA = v5jVar.a((int) sleepMainData.getSleepInTimeMinutesOffset());
            int iB = v5jVar.b((int) sleepMainData.getSleepOutTimeMinutesOffset());
            if (iA < 1200 || iB < 1200) {
                arrayList.add(null);
            } else {
                arrayList.add(new SleepRegularityChart.b(iA, iB));
                if (i == 0 || iA < i) {
                    i = iA;
                }
                if (iB > i2) {
                    i2 = iB;
                }
            }
        }
        f2b.c("SleepLawCard", "curSleepInTime:" + sleepLawBean.getCurSleepInTime() + "/curSleepOutTime:" + sleepLawBean.getCurSleepOutTime());
        SleepRegularityChart sleepRegularityChart = this.sleepRegularityChart;
        if (sleepRegularityChart != null) {
            sleepRegularityChart.d(sleepLawBean.getCurSleepInTime(), sleepLawBean.getCurSleepOutTime(), i, i2);
        }
        SleepRegularityChart sleepRegularityChart2 = this.sleepRegularityChart;
        if (sleepRegularityChart2 != null) {
            sleepRegularityChart2.setXLabelFormat(new Function2() { // from class: com.oplus.aiunit.vision.q6j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return s6j.w(sleepLawBean, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                }
            });
        }
        SleepRegularityChart sleepRegularityChart3 = this.sleepRegularityChart;
        if (sleepRegularityChart3 != null) {
            sleepRegularityChart3.setYLabelFormat(new Function1() { // from class: com.oplus.aiunit.vision.r6j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return s6j.x(((Integer) obj).intValue());
                }
            });
        }
        SleepRegularityChart sleepRegularityChart4 = this.sleepRegularityChart;
        if (sleepRegularityChart4 != null) {
            sleepRegularityChart4.e(arrayList, 300L);
        }
    }
}
