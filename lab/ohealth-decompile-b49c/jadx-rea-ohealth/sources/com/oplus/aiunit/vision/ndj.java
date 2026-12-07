package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.button.COUIButton;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.dialog.BaseCOUIBottomSheetDialog;
import com.heytap.health.core.widget.charts.BloodSnoreLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.healthbase.view.HealthBubbleView;
import com.heytap.health.sleep.bean.SleepBloodDayBean;
import com.heytap.health.sleep.snore.SnoreExcerptDetailsActivity;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0015R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010$R\u0018\u0010-\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010$R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010$R\u0018\u00106\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00100¨\u0006A"}, d2 = {"Lcom/oplus/aiunit/vision/ndj;", "Lcom/oplus/aiunit/vision/sij;", "Lcom/heytap/health/base/base/BaseFragment;", "mFragment", "Landroid/view/ViewGroup;", "viewGroup", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;Landroid/view/ViewGroup;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "view", "", "b", "(Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/tij;", "curSnoreDayBean", "o", "(Lcom/oplus/aiunit/vision/tij;)V", "v", "()V", "contentView", "u", "curSnoreDayBen", "x", "w", "g", "Landroid/view/View;", "rootView", "Landroidx/constraintlayout/widget/ConstraintLayout;", CmcdData.STREAMING_FORMAT_HLS, "Landroidx/constraintlayout/widget/ConstraintLayout;", "clSpo2Value", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "tvAverageSpo2Value", "Lcom/heytap/health/core/widget/charts/BloodSnoreLineChart;", "j", "Lcom/heytap/health/core/widget/charts/BloodSnoreLineChart;", "bloodSnoreLineChart", "k", "tvChartStartTime", CmcdData.STREAM_TYPE_LIVE, "tvChartEndTime", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "COUIBottomSheetDialog", "n", "tvFrg", "Lcom/coui/appcompat/button/COUIButton;", "Lcom/coui/appcompat/button/COUIButton;", "btnSnoreFrg", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", TtmlNode.TAG_P, "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "bubbleView", "", "q", "Ljava/lang/String;", "spo2Str", "r", "COUIBottomSheetDialog2", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ndj extends sij {

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public View rootView;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public ConstraintLayout clSpo2Value;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public TextView tvAverageSpo2Value;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public BloodSnoreLineChart bloodSnoreLineChart;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public TextView tvChartStartTime;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public TextView tvChartEndTime;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog COUIBottomSheetDialog;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public TextView tvFrg;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public COUIButton btnSnoreFrg;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public HealthBubbleView bubbleView;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public String spo2Str;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog COUIBottomSheetDialog2;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/ndj$a", "Lcom/oplus/aiunit/vision/mp9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements mp9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.mp9
        public void a() {
            hnh.m("health_sleep_share_preference").D("snore_spo2_analyze_bubble_tips", true);
            ndj.this.w();
            pqc.a().a("moduleid", 6).a("position1", 2).b();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ndj(@NotNull BaseFragment mFragment, @NotNull ViewGroup viewGroup) {
        super(mFragment, viewGroup);
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.spo2Str = "-- %";
    }

    public static final void s(ndj ndjVar, View view) {
        pqc.a().a("moduleid", 6).a("position1", 1).b();
        ndjVar.v();
    }

    public static final void t(tij tijVar, ndj ndjVar, View view) {
        if (tijVar.getOsaResultBean() != null) {
            pqc.a().a("moduleid", 2).a("position1", 1).b();
            SnoreExcerptDetailsActivity.Ba(ndjVar.getFragmentActivity(), tijVar.getOsaResultBean(), tijVar.getCurDayStartTime(), tijVar.getCurDayEndTime());
        }
    }

    @Override // com.oplus.aiunit.vision.ow9
    public int a() {
        return com.heytap.health.sleep.R$layout.health_sleep_frg_spo2_analyze_view;
    }

    @Override // com.oplus.aiunit.vision.ow9
    public void b(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.rootView = view.findViewById(com.heytap.health.sleep.R$id.rootView);
        this.clSpo2Value = (ConstraintLayout) view.findViewById(com.heytap.health.sleep.R$id.cl_spo2_value);
        this.tvAverageSpo2Value = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tv_average_spo2_value);
        this.tvChartStartTime = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tvChartStartTime);
        this.tvChartEndTime = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tvChartEndTime);
        this.bloodSnoreLineChart = (BloodSnoreLineChart) view.findViewById(com.heytap.health.sleep.R$id.blood_ox_line_chart);
        this.tvFrg = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tv_frg);
        this.btnSnoreFrg = (COUIButton) view.findViewById(com.heytap.health.sleep.R$id.btn_snore_frg);
        new t0j(getFragmentActivity()).g(this.bloodSnoreLineChart);
        ConstraintLayout constraintLayout = this.clSpo2Value;
        Intrinsics.checkNotNull(constraintLayout);
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ldj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ndj.s(this.i, view2);
            }
        });
        HealthBubbleView healthBubbleView = (HealthBubbleView) view.findViewById(com.heytap.health.sleep.R$id.bubble_view);
        this.bubbleView = healthBubbleView;
        Intrinsics.checkNotNull(healthBubbleView);
        healthBubbleView.setOnBubbleClickListener(new a());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x016e  */
    @Override // com.oplus.aiunit.vision.sij
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o(@NotNull final tij curSnoreDayBean) {
        Intrinsics.checkNotNullParameter(curSnoreDayBean, "curSnoreDayBean");
        SleepBloodDayBean sleepBloodDayBean = curSnoreDayBean.getSleepBloodDayBean();
        kjj snoreDbDayBean = curSnoreDayBean.getSnoreDbDayBean();
        SleepIndex sleepIndex = curSnoreDayBean.getSleepIndex();
        this.spo2Str = "-- %";
        if (sleepBloodDayBean != null) {
            List<TimeStampedData> bloodOxDataList = sleepBloodDayBean.getBloodOxDataList();
            Intrinsics.checkNotNullExpressionValue(bloodOxDataList, "getBloodOxDataList(...)");
            if (bloodOxDataList.isEmpty()) {
                View view = this.rootView;
                Intrinsics.checkNotNull(view);
                view.setVisibility(8);
            } else if (sleepIndex == null) {
                if (sleepBloodDayBean.getAverageBlood() > 0) {
                    this.spo2Str = c3d.f(sleepBloodDayBean.getAverageBlood());
                }
                View view2 = this.rootView;
                Intrinsics.checkNotNull(view2);
                view2.setVisibility(0);
                long timestamp = sleepBloodDayBean.getBloodOxDataList().get(0).getTimestamp();
                long timestamp2 = sleepBloodDayBean.getBloodOxDataList().get(sleepBloodDayBean.getBloodOxDataList().size() - 1).getTimestamp();
                LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
                float hour = (localDateTimeOfInstant.getHour() * 60) + localDateTimeOfInstant.getMinute();
                TextView textView = this.tvChartStartTime;
                Intrinsics.checkNotNull(textView);
                textView.setText(op9.d(timestamp, "MMMdd HH:mm"));
                TextView textView2 = this.tvChartEndTime;
                Intrinsics.checkNotNull(textView2);
                textView2.setText(op9.d(timestamp2, "MMMdd HH:mm"));
                BloodSnoreLineChart bloodSnoreLineChart = this.bloodSnoreLineChart;
                Intrinsics.checkNotNull(bloodSnoreLineChart);
                bloodSnoreLineChart.setXMinuteOffset(hour);
                BloodSnoreLineChart bloodSnoreLineChart2 = this.bloodSnoreLineChart;
                Intrinsics.checkNotNull(bloodSnoreLineChart2);
                BloodSnoreLineChart bloodSnoreLineChart3 = this.bloodSnoreLineChart;
                Intrinsics.checkNotNull(bloodSnoreLineChart3);
                bloodSnoreLineChart2.setTimeXAxisMinimum(bloodSnoreLineChart3.getXAxisTimeUnit().timeStampToUnitDouble(timestamp));
                BloodSnoreLineChart bloodSnoreLineChart4 = this.bloodSnoreLineChart;
                Intrinsics.checkNotNull(bloodSnoreLineChart4);
                BloodSnoreLineChart bloodSnoreLineChart5 = this.bloodSnoreLineChart;
                Intrinsics.checkNotNull(bloodSnoreLineChart5);
                bloodSnoreLineChart4.setTimeXAxisMaximum(bloodSnoreLineChart5.getXAxisTimeUnit().timeStampToUnitDouble(timestamp2));
                if (snoreDbDayBean == null) {
                    BloodSnoreLineChart bloodSnoreLineChart6 = this.bloodSnoreLineChart;
                    Intrinsics.checkNotNull(bloodSnoreLineChart6);
                    bloodSnoreLineChart6.setData(sleepBloodDayBean.getBloodOxDataList(), snoreDbDayBean.j());
                    COUIButton cOUIButton = this.btnSnoreFrg;
                    Intrinsics.checkNotNull(cOUIButton);
                    cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mdj
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            ndj.t(curSnoreDayBean, this, view3);
                        }
                    });
                    if (snoreDbDayBean.j().isEmpty()) {
                        TextView textView3 = this.tvFrg;
                        Intrinsics.checkNotNull(textView3);
                        textView3.setVisibility(8);
                        COUIButton cOUIButton2 = this.btnSnoreFrg;
                        Intrinsics.checkNotNull(cOUIButton2);
                        cOUIButton2.setVisibility(8);
                    } else {
                        TextView textView4 = this.tvFrg;
                        Intrinsics.checkNotNull(textView4);
                        textView4.setVisibility(0);
                        COUIButton cOUIButton3 = this.btnSnoreFrg;
                        Intrinsics.checkNotNull(cOUIButton3);
                        cOUIButton3.setVisibility(0);
                    }
                    COUIButton cOUIButton4 = this.btnSnoreFrg;
                    Intrinsics.checkNotNull(cOUIButton4);
                    cOUIButton4.setVisibility(snoreDbDayBean.j().isEmpty() ? 8 : 0);
                } else {
                    BloodSnoreLineChart bloodSnoreLineChart7 = this.bloodSnoreLineChart;
                    Intrinsics.checkNotNull(bloodSnoreLineChart7);
                    bloodSnoreLineChart7.setData(sleepBloodDayBean.getBloodOxDataList(), null);
                    TextView textView5 = this.tvFrg;
                    Intrinsics.checkNotNull(textView5);
                    textView5.setVisibility(8);
                    COUIButton cOUIButton5 = this.btnSnoreFrg;
                    Intrinsics.checkNotNull(cOUIButton5);
                    cOUIButton5.setVisibility(8);
                }
            } else {
                Integer avgSleepSpo2 = sleepIndex.getAvgSleepSpo2();
                if ((avgSleepSpo2 != null ? avgSleepSpo2.intValue() : 0) > 0) {
                    Integer avgSleepSpo22 = sleepIndex.getAvgSleepSpo2();
                    Intrinsics.checkNotNullExpressionValue(avgSleepSpo22, "getAvgSleepSpo2(...)");
                    this.spo2Str = c3d.f(avgSleepSpo22.intValue());
                }
                View view22 = this.rootView;
                Intrinsics.checkNotNull(view22);
                view22.setVisibility(0);
                long timestamp3 = sleepBloodDayBean.getBloodOxDataList().get(0).getTimestamp();
                long timestamp22 = sleepBloodDayBean.getBloodOxDataList().get(sleepBloodDayBean.getBloodOxDataList().size() - 1).getTimestamp();
                LocalDateTime localDateTimeOfInstant2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp3), ZoneId.systemDefault());
                float hour2 = (localDateTimeOfInstant2.getHour() * 60) + localDateTimeOfInstant2.getMinute();
                TextView textView6 = this.tvChartStartTime;
                Intrinsics.checkNotNull(textView6);
                textView6.setText(op9.d(timestamp3, "MMMdd HH:mm"));
                TextView textView22 = this.tvChartEndTime;
                Intrinsics.checkNotNull(textView22);
                textView22.setText(op9.d(timestamp22, "MMMdd HH:mm"));
                BloodSnoreLineChart bloodSnoreLineChart8 = this.bloodSnoreLineChart;
                Intrinsics.checkNotNull(bloodSnoreLineChart8);
                bloodSnoreLineChart8.setXMinuteOffset(hour2);
                BloodSnoreLineChart bloodSnoreLineChart22 = this.bloodSnoreLineChart;
                Intrinsics.checkNotNull(bloodSnoreLineChart22);
                BloodSnoreLineChart bloodSnoreLineChart32 = this.bloodSnoreLineChart;
                Intrinsics.checkNotNull(bloodSnoreLineChart32);
                bloodSnoreLineChart22.setTimeXAxisMinimum(bloodSnoreLineChart32.getXAxisTimeUnit().timeStampToUnitDouble(timestamp3));
                BloodSnoreLineChart bloodSnoreLineChart42 = this.bloodSnoreLineChart;
                Intrinsics.checkNotNull(bloodSnoreLineChart42);
                BloodSnoreLineChart bloodSnoreLineChart52 = this.bloodSnoreLineChart;
                Intrinsics.checkNotNull(bloodSnoreLineChart52);
                bloodSnoreLineChart42.setTimeXAxisMaximum(bloodSnoreLineChart52.getXAxisTimeUnit().timeStampToUnitDouble(timestamp22));
                if (snoreDbDayBean == null) {
                }
            }
        }
        TextView textView7 = this.tvAverageSpo2Value;
        Intrinsics.checkNotNull(textView7);
        textView7.setText(f09.a(this.spo2Str, 34.0f, 0, "%", 0));
        x(curSnoreDayBean);
    }

    public final void u(View contentView) {
        TextView textView = (TextView) contentView.findViewById(com.heytap.health.sleep.R$id.tv_time);
        TextView textView2 = (TextView) contentView.findViewById(com.heytap.health.sleep.R$id.tv_status);
        TextView textView3 = (TextView) contentView.findViewById(com.heytap.health.sleep.R$id.tv_tip1);
        TextView textView4 = (TextView) contentView.findViewById(com.heytap.health.sleep.R$id.tv_tip2);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = this.COUIBottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
        baseCOUIBottomSheetDialog.setTitle(com.heytap.health.sleep.R$string.health_sleep_spo2_average_value);
        textView.setText(f09.a(this.spo2Str, 34.0f, 0, "%", 0));
        textView3.setText(com.heytap.health.sleep.R$string.health_sleep_spo2_average_value_suggest_v1);
        textView2.setVisibility(8);
        textView4.setVisibility(8);
    }

    public final void v() {
        if (this.COUIBottomSheetDialog == null) {
            View viewInflate = getFragmentActivity().getLayoutInflater().inflate(com.heytap.health.sleep.R$layout.health_sleep_day_analyze_dialog, (ViewGroup) null);
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = new BaseCOUIBottomSheetDialog(getFragmentActivity(), com.support.panel.R$style.DefaultBottomSheetDialog);
            this.COUIBottomSheetDialog = baseCOUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setContentView(viewInflate);
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.COUIBottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
        View contentView = baseCOUIBottomSheetDialog2.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        u(contentView);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = this.COUIBottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.show();
    }

    public final void w() {
        if (this.COUIBottomSheetDialog2 == null) {
            View viewInflate = getFragmentActivity().getLayoutInflater().inflate(com.heytap.health.sleep.R$layout.health_sleep_snore_risk_bubble_tips_dialog, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip1);
            TextView textView2 = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip2);
            TextView textView3 = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip3);
            textView.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_spo2_analyze_tips1));
            textView2.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_spo2_analyze_tips2));
            textView3.setVisibility(8);
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = new BaseCOUIBottomSheetDialog(getFragmentActivity(), com.support.panel.R$style.DefaultBottomSheetDialog);
            this.COUIBottomSheetDialog2 = baseCOUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setTitle(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_spo2_analyze_tips));
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.COUIBottomSheetDialog2;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
            baseCOUIBottomSheetDialog2.setContentView(viewInflate);
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = this.COUIBottomSheetDialog2;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.show();
    }

    public final void x(tij curSnoreDayBen) {
        List<TimeStampedData> listJ;
        HealthBubbleView healthBubbleView = this.bubbleView;
        Intrinsics.checkNotNull(healthBubbleView);
        healthBubbleView.setVisibility(8);
        kjj snoreDbDayBean = curSnoreDayBen.getSnoreDbDayBean();
        if (snoreDbDayBean == null || (listJ = snoreDbDayBean.j()) == null || listJ.isEmpty() || hnh.m("health_sleep_share_preference").g("snore_spo2_analyze_bubble_tips")) {
            return;
        }
        HealthBubbleView healthBubbleView2 = this.bubbleView;
        Intrinsics.checkNotNull(healthBubbleView2);
        healthBubbleView2.setVisibility(0);
    }
}
