package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.button.COUIButton;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SnoreRecordTimeInterval;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.dialog.BaseCOUIBottomSheetDialog;
import com.heytap.health.core.widget.charts.SnoreDbLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.healthbase.view.HealthBubbleView;
import com.heytap.health.sleep.snore.SnoreExcerptDetailsActivity;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u000eJ\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\fJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\bH\u0003¢\u0006\u0004\b \u0010\fJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\bH\u0003¢\u0006\u0004\b!\u0010\fR\u0018\u0010$\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010)R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00103\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010)R\u0018\u00104\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010)R\u0018\u00105\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010)R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010)R\u0018\u0010=\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010)R\u0018\u0010?\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010)R\u0018\u0010A\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010)R\u0018\u0010C\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010)R\u0018\u0010E\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010)R\u0018\u0010G\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010)R\u0018\u0010I\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010#R\u0018\u0010K\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010#R\u0018\u0010M\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010#R\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010\rR\u0016\u0010X\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\rR\u0016\u0010Z\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010\rR\u0016\u0010]\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010T¨\u0006_"}, d2 = {"Lcom/oplus/aiunit/vision/fij;", "Lcom/oplus/aiunit/vision/sij;", "Lcom/heytap/health/base/base/BaseFragment;", "mFragment", "Landroid/view/ViewGroup;", "viewGroup", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;Landroid/view/ViewGroup;)V", "Lcom/oplus/aiunit/vision/tij;", "curSnoreDayBen", "", "J", "(Lcom/oplus/aiunit/vision/tij;)V", "I", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/view/View;", "view", "b", "(Landroid/view/View;)V", "n", CmcdData.OBJECT_TYPE_MANIFEST, "curSnoreDayBean", "o", "type", "H", "(I)V", "contentView", "G", "(ILandroid/view/View;)V", "D", UserInfo.SEX_FEMALE, "g", "Landroid/view/View;", "lvNoData", CmcdData.STREAMING_FORMAT_HLS, "clSnoreData", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "tvScaleValue", "j", "tvNoSnoreTip", "k", "tvAudioStatesAbnormal", "Lcom/heytap/health/core/widget/charts/SnoreDbLineChart;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/core/widget/charts/SnoreDbLineChart;", "snoreDbLineChart", "tvChartStartTime", "tvChartEndTime", "tvSnoreTime", "Lcom/coui/appcompat/button/COUIButton;", TtmlNode.TAG_P, "Lcom/coui/appcompat/button/COUIButton;", "btnSnoreFrg", "q", "tvFrg", "r", "tvSnoreTimeValue", CmcdData.STREAMING_FORMAT_SS, "tvSnoreTimeStatus", "t", "tvSnoreCountValue", "u", "tvSnoreCountStatus", "v", "tvSnoreMaxDbValue", "w", "tvSnoreMaxDbStatus", "x", "rvScale", "y", "rvSnoreCount", "z", "rvSnoreMaxDb", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "bubbleView", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "B", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "COUIBottomSheetDialog", "C", "snoreTime", "snoreNumValue", ExifInterface.LONGITUDE_EAST, "snoreMaxDbValue", "", "Ljava/lang/String;", "snoreSleepScaleStr", "COUIBottomSheetDialog2", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class fij extends sij {

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public HealthBubbleView bubbleView;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog COUIBottomSheetDialog;

    /* renamed from: C, reason: from kotlin metadata */
    public int snoreTime;

    /* renamed from: D, reason: from kotlin metadata */
    public int snoreNumValue;

    /* renamed from: E, reason: from kotlin metadata */
    public int snoreMaxDbValue;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public String snoreSleepScaleStr;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog COUIBottomSheetDialog2;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public View lvNoData;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public View clSnoreData;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public TextView tvScaleValue;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public TextView tvNoSnoreTip;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public TextView tvAudioStatesAbnormal;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public SnoreDbLineChart snoreDbLineChart;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public TextView tvChartStartTime;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public TextView tvChartEndTime;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreTime;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public COUIButton btnSnoreFrg;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public TextView tvFrg;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreTimeValue;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreTimeStatus;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreCountValue;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreCountStatus;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreMaxDbValue;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreMaxDbStatus;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public View rvScale;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public View rvSnoreCount;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public View rvSnoreMaxDb;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/oplus/aiunit/vision/fij$a", "Lcom/oplus/aiunit/vision/mp9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements mp9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.mp9
        public void a() {
            hnh.m("health_sleep_share_preference").D("snore_analyze_bubble_tips", true);
            fij.this.I();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fij(@NotNull BaseFragment mFragment, @NotNull ViewGroup viewGroup) {
        super(mFragment, viewGroup);
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.snoreSleepScaleStr = "-- %";
    }

    public static final void A(fij fijVar, View view) {
        fijVar.H(2);
    }

    public static final void B(fij fijVar, View view) {
        fijVar.H(3);
    }

    public static final void C(fij fijVar, View view) {
        fijVar.H(4);
    }

    public static final void E(tij tijVar, fij fijVar, View view) {
        if (tijVar.getOsaResultBean() != null) {
            pqc.a().a("moduleid", 2).a("position1", 1).b();
            SnoreExcerptDetailsActivity.Ba(fijVar.getFragmentActivity(), tijVar.getOsaResultBean(), tijVar.getCurDayStartTime(), tijVar.getCurDayEndTime());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I() {
        if (this.COUIBottomSheetDialog2 == null) {
            View viewInflate = getFragmentActivity().getLayoutInflater().inflate(com.heytap.health.sleep.R$layout.health_sleep_snore_risk_bubble_tips_dialog, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip1);
            TextView textView2 = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip2);
            TextView textView3 = (TextView) viewInflate.findViewById(com.heytap.health.sleep.R$id.tv_tip3);
            textView.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_frg_tips2));
            textView2.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_frg_tips3));
            textView3.setText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_frg_tips4));
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = new BaseCOUIBottomSheetDialog(getFragmentActivity(), com.support.panel.R$style.DefaultBottomSheetDialog);
            this.COUIBottomSheetDialog2 = baseCOUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setTitle(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_frg_tips));
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.COUIBottomSheetDialog2;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
            baseCOUIBottomSheetDialog2.setContentView(viewInflate);
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = this.COUIBottomSheetDialog2;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.show();
    }

    private final void J(tij curSnoreDayBen) {
        List<TimeStampedData> listG;
        HealthBubbleView healthBubbleView = this.bubbleView;
        Intrinsics.checkNotNull(healthBubbleView);
        healthBubbleView.setVisibility(8);
        kjj snoreDbDayBean = curSnoreDayBen.getSnoreDbDayBean();
        if (snoreDbDayBean == null || (listG = snoreDbDayBean.g()) == null || listG.isEmpty() || hnh.m("health_sleep_share_preference").g("snore_analyze_bubble_tips")) {
            return;
        }
        HealthBubbleView healthBubbleView2 = this.bubbleView;
        Intrinsics.checkNotNull(healthBubbleView2);
        healthBubbleView2.setVisibility(0);
    }

    public static final void x(fij fijVar, View view) {
        fijVar.H(1);
    }

    public static final void y(fij fijVar, View view) {
        fijVar.H(1);
    }

    public static final void z(fij fijVar, View view) {
        fijVar.H(1);
    }

    @SuppressLint({"SetTextI18n"})
    public final void D(final tij curSnoreDayBean) {
        int i;
        float hour;
        long jB;
        ArrayList arrayList = new ArrayList();
        if (curSnoreDayBean.getOsaResultBean() != null) {
            OsaResultBean osaResultBean = curSnoreDayBean.getOsaResultBean();
            Intrinsics.checkNotNull(osaResultBean);
            if (osaResultBean.getRecordTimeInterval() != null) {
                OsaResultBean osaResultBean2 = curSnoreDayBean.getOsaResultBean();
                Intrinsics.checkNotNull(osaResultBean2);
                List<SnoreRecordTimeInterval> recordTimeInterval = osaResultBean2.getRecordTimeInterval();
                Intrinsics.checkNotNullExpressionValue(recordTimeInterval, "getRecordTimeInterval(...)");
                arrayList.addAll(recordTimeInterval);
            }
        }
        kjj snoreDbDayBean = curSnoreDayBean.getSnoreDbDayBean();
        if (curSnoreDayBean.getOsaResultBean() == null) {
            TextView textView = this.tvNoSnoreTip;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.tvNoSnoreTip;
            if (textView2 != null) {
                textView2.setText(com.heytap.health.sleep.R$string.health_sleep_no_open_record_tip2);
            }
            pqc.d().a("moduleid", 2).a("position1", 3).a("element", 2).b();
            return;
        }
        if (snoreDbDayBean != null) {
            List<TimeStampedData> listE = snoreDbDayBean.e();
            Intrinsics.checkNotNullExpressionValue(listE, "getSnoreDbDataList(...)");
            if (!listE.isEmpty()) {
                View view = this.lvNoData;
                if (view != null) {
                    view.setVisibility(8);
                }
                View view2 = this.clSnoreData;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                SnoreDbLineChart snoreDbLineChart = this.snoreDbLineChart;
                if (snoreDbLineChart != null) {
                    snoreDbLineChart.setVisibility(0);
                }
                long jA = 0;
                if (snoreDbDayBean.a() > 0) {
                    jA = snoreDbDayBean.a();
                    jB = snoreDbDayBean.b();
                    LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(jA), ZoneId.systemDefault());
                    hour = (localDateTimeOfInstant.getHour() * 60) + localDateTimeOfInstant.getMinute();
                    TextView textView3 = this.tvChartStartTime;
                    Intrinsics.checkNotNull(textView3);
                    i = 2;
                    textView3.setText(op9.d(jA, "MMMdd HH:mm"));
                    TextView textView4 = this.tvChartEndTime;
                    Intrinsics.checkNotNull(textView4);
                    textView4.setText(op9.d(jB, "MMMdd HH:mm"));
                } else {
                    i = 2;
                    TextView textView5 = this.tvChartStartTime;
                    Intrinsics.checkNotNull(textView5);
                    textView5.setVisibility(8);
                    TextView textView6 = this.tvChartEndTime;
                    Intrinsics.checkNotNull(textView6);
                    textView6.setVisibility(8);
                    pqc.d().a("moduleid", 2).a("position1", 3).a("element", 0).b();
                    hour = 0.0f;
                    jB = 0;
                }
                float fD = snoreDbDayBean.d();
                float fC = snoreDbDayBean.c();
                List<TimeStampedData> listE2 = snoreDbDayBean.e();
                List<TimeStampedData> listG = snoreDbDayBean.g();
                SnoreDbLineChart snoreDbLineChart2 = this.snoreDbLineChart;
                Intrinsics.checkNotNull(snoreDbLineChart2);
                snoreDbLineChart2.setYAxisMinimum(fD);
                SnoreDbLineChart snoreDbLineChart3 = this.snoreDbLineChart;
                Intrinsics.checkNotNull(snoreDbLineChart3);
                snoreDbLineChart3.setYAxisMaximum(fC);
                SnoreDbLineChart snoreDbLineChart4 = this.snoreDbLineChart;
                Intrinsics.checkNotNull(snoreDbLineChart4);
                snoreDbLineChart4.getAxisRight().setLabelCount(3, true);
                SnoreDbLineChart snoreDbLineChart5 = this.snoreDbLineChart;
                Intrinsics.checkNotNull(snoreDbLineChart5);
                snoreDbLineChart5.setXMinuteOffset(hour);
                SnoreDbLineChart snoreDbLineChart6 = this.snoreDbLineChart;
                Intrinsics.checkNotNull(snoreDbLineChart6);
                SnoreDbLineChart snoreDbLineChart7 = this.snoreDbLineChart;
                Intrinsics.checkNotNull(snoreDbLineChart7);
                snoreDbLineChart6.setTimeXAxisMinimum(snoreDbLineChart7.getXAxisTimeUnit().timeStampToUnitDouble(jA));
                SnoreDbLineChart snoreDbLineChart8 = this.snoreDbLineChart;
                Intrinsics.checkNotNull(snoreDbLineChart8);
                SnoreDbLineChart snoreDbLineChart9 = this.snoreDbLineChart;
                Intrinsics.checkNotNull(snoreDbLineChart9);
                snoreDbLineChart8.setTimeXAxisMaximum(snoreDbLineChart9.getXAxisTimeUnit().timeStampToUnitDouble(jB));
                SnoreDbLineChart snoreDbLineChart10 = this.snoreDbLineChart;
                Intrinsics.checkNotNull(snoreDbLineChart10);
                snoreDbLineChart10.setNoDataText(getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_snore_no_db_data_text_v3), 200, Color.parseColor("#4D000000"));
                SnoreDbLineChart snoreDbLineChart11 = this.snoreDbLineChart;
                Intrinsics.checkNotNull(snoreDbLineChart11);
                snoreDbLineChart11.setData(listE2, null, null, listG);
                COUIButton cOUIButton = this.btnSnoreFrg;
                Intrinsics.checkNotNull(cOUIButton);
                cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eij
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        fij.E(curSnoreDayBean, this, view3);
                    }
                });
                if (listG.isEmpty()) {
                    COUIButton cOUIButton2 = this.btnSnoreFrg;
                    Intrinsics.checkNotNull(cOUIButton2);
                    cOUIButton2.setVisibility(8);
                    TextView textView7 = this.tvFrg;
                    Intrinsics.checkNotNull(textView7);
                    textView7.setVisibility(8);
                } else {
                    COUIButton cOUIButton3 = this.btnSnoreFrg;
                    Intrinsics.checkNotNull(cOUIButton3);
                    cOUIButton3.setVisibility(0);
                    TextView textView8 = this.tvFrg;
                    Intrinsics.checkNotNull(textView8);
                    textView8.setVisibility(0);
                }
                pqc.d().a("moduleid", Integer.valueOf(i)).a("position1", 3).a("element", 1).b();
                OsaResultBean osaResultBean3 = curSnoreDayBean.getOsaResultBean();
                Intrinsics.checkNotNull(osaResultBean3);
                int silencedRatio = osaResultBean3.getSilencedRatio();
                OsaResultBean osaResultBean4 = curSnoreDayBean.getOsaResultBean();
                Intrinsics.checkNotNull(osaResultBean4);
                int silencedTime = osaResultBean4.getSilencedTime();
                if (silencedRatio >= 500 || silencedTime >= 10800000) {
                    TextView textView9 = this.tvAudioStatesAbnormal;
                    if (textView9 != null) {
                        textView9.setVisibility(0);
                        return;
                    }
                    return;
                }
                TextView textView10 = this.tvAudioStatesAbnormal;
                if (textView10 != null) {
                    textView10.setVisibility(8);
                    return;
                }
                return;
            }
        }
        TextView textView11 = this.tvNoSnoreTip;
        if (textView11 != null) {
            textView11.setVisibility(0);
        }
        if (arrayList.isEmpty()) {
            TextView textView12 = this.tvNoSnoreTip;
            if (textView12 != null) {
                textView12.setText(com.heytap.health.sleep.R$string.health_sleep_no_open_record_tip2);
            }
        } else {
            TextView textView13 = this.tvNoSnoreTip;
            if (textView13 != null) {
                textView13.setText(com.heytap.health.sleep.R$string.health_sleep_snore_no_data_tip);
            }
        }
        View view3 = this.lvNoData;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        TextView textView14 = this.tvFrg;
        Intrinsics.checkNotNull(textView14);
        textView14.setVisibility(8);
        COUIButton cOUIButton4 = this.btnSnoreFrg;
        Intrinsics.checkNotNull(cOUIButton4);
        cOUIButton4.setVisibility(8);
        TextView textView15 = this.tvAudioStatesAbnormal;
        if (textView15 != null) {
            textView15.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003d  */
    @SuppressLint({"SetTextI18n"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(tij curSnoreDayBean) {
        String strF;
        TextView textView = this.tvSnoreTimeStatus;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(8);
        TextView textView2 = this.tvSnoreCountStatus;
        Intrinsics.checkNotNull(textView2);
        textView2.setVisibility(8);
        TextView textView3 = this.tvSnoreMaxDbStatus;
        Intrinsics.checkNotNull(textView3);
        textView3.setVisibility(8);
        if (curSnoreDayBean.getOsaResultBean() != null) {
            OsaResultBean osaResultBean = curSnoreDayBean.getOsaResultBean();
            Intrinsics.checkNotNull(osaResultBean);
            if (osaResultBean.getSnoreRatio() > 0) {
                OsaResultBean osaResultBean2 = curSnoreDayBean.getOsaResultBean();
                Intrinsics.checkNotNull(osaResultBean2);
                strF = c3d.f(osaResultBean2.getSnoreRatio());
            } else {
                strF = "-- %";
            }
        }
        this.snoreSleepScaleStr = strF;
        TextView textView4 = this.tvScaleValue;
        Intrinsics.checkNotNull(textView4);
        textView4.setText(this.snoreSleepScaleStr);
        kjj snoreDbDayBean = curSnoreDayBean.getSnoreDbDayBean();
        if (snoreDbDayBean != null) {
            this.snoreTime = snoreDbDayBean.i();
            TextView textView5 = this.tvSnoreTimeStatus;
            Intrinsics.checkNotNull(textView5);
            textView5.setVisibility(0);
            int i = this.snoreTime;
            if (120 <= i && i < 240) {
                TextView textView6 = this.tvSnoreTimeStatus;
                Intrinsics.checkNotNull(textView6);
                textView6.setText(com.heytap.health.sleep.R$string.health_sleep_rather_long);
                TextView textView7 = this.tvSnoreTimeStatus;
                Intrinsics.checkNotNull(textView7);
                textView7.setBackgroundResource(com.heytap.health.sleep.R$drawable.health_sleep_bg_sleep_label_slight);
            } else if (i >= 240) {
                TextView textView8 = this.tvSnoreTimeStatus;
                Intrinsics.checkNotNull(textView8);
                textView8.setText(com.heytap.health.sleep.R$string.health_sleep_over_long);
                TextView textView9 = this.tvSnoreTimeStatus;
                Intrinsics.checkNotNull(textView9);
                textView9.setBackgroundResource(com.heytap.health.sleep.R$drawable.health_sleep_bg_sleep_label_slight);
            } else if (i > 0) {
                TextView textView10 = this.tvSnoreTimeStatus;
                Intrinsics.checkNotNull(textView10);
                textView10.setText(com.heytap.health.sleep.R$string.health_sleep_normal);
                TextView textView11 = this.tvSnoreTimeStatus;
                Intrinsics.checkNotNull(textView11);
                textView11.setBackgroundResource(com.heytap.health.sleep.R$drawable.health_sleep_bg_sleep_label_normal);
            } else {
                TextView textView12 = this.tvSnoreTimeStatus;
                Intrinsics.checkNotNull(textView12);
                textView12.setVisibility(8);
            }
            this.snoreNumValue = snoreDbDayBean.h();
            TextView textView13 = this.tvSnoreCountStatus;
            Intrinsics.checkNotNull(textView13);
            textView13.setVisibility(0);
            int i2 = this.snoreNumValue;
            if (500 <= i2 && i2 < 1000) {
                TextView textView14 = this.tvSnoreCountStatus;
                Intrinsics.checkNotNull(textView14);
                textView14.setText(com.heytap.health.sleep.R$string.health_sleep_rather_more);
                TextView textView15 = this.tvSnoreCountStatus;
                Intrinsics.checkNotNull(textView15);
                textView15.setBackgroundResource(com.heytap.health.sleep.R$drawable.health_sleep_bg_sleep_label_slight);
            } else if (i2 >= 1000) {
                TextView textView16 = this.tvSnoreCountStatus;
                Intrinsics.checkNotNull(textView16);
                textView16.setText(com.heytap.health.sleep.R$string.health_sleep_over_more);
                TextView textView17 = this.tvSnoreCountStatus;
                Intrinsics.checkNotNull(textView17);
                textView17.setBackgroundResource(com.heytap.health.sleep.R$drawable.health_sleep_bg_sleep_label_slight);
            } else if (i2 > 0) {
                TextView textView18 = this.tvSnoreCountStatus;
                Intrinsics.checkNotNull(textView18);
                textView18.setText(com.heytap.health.sleep.R$string.health_sleep_normal);
                TextView textView19 = this.tvSnoreCountStatus;
                Intrinsics.checkNotNull(textView19);
                textView19.setBackgroundResource(com.heytap.health.sleep.R$drawable.health_sleep_bg_sleep_label_normal);
            } else {
                TextView textView20 = this.tvSnoreCountStatus;
                Intrinsics.checkNotNull(textView20);
                textView20.setVisibility(8);
            }
            this.snoreMaxDbValue = snoreDbDayBean.f();
            TextView textView21 = this.tvSnoreMaxDbStatus;
            Intrinsics.checkNotNull(textView21);
            textView21.setVisibility(0);
            int i3 = this.snoreMaxDbValue;
            if (50 <= i3 && i3 < 60) {
                TextView textView22 = this.tvSnoreMaxDbStatus;
                Intrinsics.checkNotNull(textView22);
                textView22.setText(com.heytap.health.sleep.R$string.health_sleep_rather_high);
                TextView textView23 = this.tvSnoreMaxDbStatus;
                Intrinsics.checkNotNull(textView23);
                textView23.setBackgroundResource(com.heytap.health.sleep.R$drawable.health_sleep_bg_sleep_label_slight);
            } else if (i3 >= 60) {
                TextView textView24 = this.tvSnoreMaxDbStatus;
                Intrinsics.checkNotNull(textView24);
                textView24.setText(com.heytap.health.sleep.R$string.health_sleep_over_high);
                TextView textView25 = this.tvSnoreMaxDbStatus;
                Intrinsics.checkNotNull(textView25);
                textView25.setBackgroundResource(com.heytap.health.sleep.R$drawable.health_sleep_bg_sleep_label_slight);
            } else if (i3 > 0) {
                TextView textView26 = this.tvSnoreMaxDbStatus;
                Intrinsics.checkNotNull(textView26);
                textView26.setText(com.heytap.health.sleep.R$string.health_sleep_normal);
                TextView textView27 = this.tvSnoreMaxDbStatus;
                Intrinsics.checkNotNull(textView27);
                textView27.setBackgroundResource(com.heytap.health.sleep.R$drawable.health_sleep_bg_sleep_label_normal);
            } else {
                TextView textView28 = this.tvSnoreMaxDbStatus;
                Intrinsics.checkNotNull(textView28);
                textView28.setVisibility(8);
            }
        }
        TextView textView29 = this.tvSnoreTimeValue;
        Intrinsics.checkNotNull(textView29);
        textView29.setText(j55.d(this.snoreTime, 34.0f, 0, true, 0));
        TextView textView30 = this.tvSnoreCountValue;
        Intrinsics.checkNotNull(textView30);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_count);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i4 = this.snoreNumValue;
        String str = String.format(string, Arrays.copyOf(new Object[]{i4 > 0 ? c3d.h(i4) : "-- "}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView30.setText(str);
        TextView textView31 = this.tvSnoreMaxDbValue;
        Intrinsics.checkNotNull(textView31);
        String string2 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_db);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        int i5 = this.snoreMaxDbValue;
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{i5 > 0 ? c3d.h(i5) : "-- "}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView31.setText(str2);
    }

    public final void G(int type, View contentView) {
        int i;
        String string;
        String string2;
        TextView textView = (TextView) contentView.findViewById(com.heytap.health.sleep.R$id.tv_time);
        TextView textView2 = (TextView) contentView.findViewById(com.heytap.health.sleep.R$id.tv_time_sub_value);
        TextView textView3 = (TextView) contentView.findViewById(com.heytap.health.sleep.R$id.tv_status);
        TextView textView4 = (TextView) contentView.findViewById(com.heytap.health.sleep.R$id.tv_tip1);
        TextView textView5 = (TextView) contentView.findViewById(com.heytap.health.sleep.R$id.tv_tip2);
        TextView textView6 = (TextView) contentView.findViewById(com.heytap.health.sleep.R$id.tv_tip3);
        String string3 = "";
        if (type == 1) {
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = this.COUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setTitle(com.heytap.health.sleep.R$string.health_sleep_snore_time);
            textView.setText(j55.e(this.snoreTime, 34.0f, 0, true, 0, true));
            int i2 = this.snoreTime;
            if (120 <= i2 && i2 < 240) {
                string3 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_rather_long);
            } else if (i2 >= 240) {
                string3 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_over_long);
            } else if (i2 > 0) {
                string3 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_normal);
            }
            if (TextUtils.isEmpty(string3)) {
                textView3.setVisibility(8);
                i = 1;
            } else {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string4 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_analyze_tip2);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                Object[] objArr = {string3};
                i = 1;
                String str = String.format(string4, Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView3.setText(str);
            }
            textView4.setText(com.heytap.health.sleep.R$string.health_sleep_snore_time_tips);
            textView5.setVisibility(8);
            pqc.a().a("moduleid", 4).a("position1", Integer.valueOf(i)).b();
            return;
        }
        if (type == 2) {
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.COUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
            baseCOUIBottomSheetDialog2.setTitle(com.heytap.health.sleep.R$string.health_sleep_snore_count);
            int i3 = this.snoreNumValue;
            textView.setText(i3 > 0 ? c3d.h(i3) : "-- ");
            textView.setTextSize(34.0f);
            textView2.setVisibility(0);
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string5 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_count);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            String str2 = String.format(string5, Arrays.copyOf(new Object[]{""}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
            if (this.snoreNumValue <= 0) {
                textView3.setVisibility(8);
            } else {
                textView3.setVisibility(0);
                int i4 = this.snoreNumValue;
                if (500 <= i4 && i4 < 1000) {
                    string = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_rather_more);
                    Intrinsics.checkNotNull(string);
                } else if (i4 >= 1000) {
                    string = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_over_more);
                    Intrinsics.checkNotNull(string);
                } else {
                    string = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_normal);
                    Intrinsics.checkNotNull(string);
                }
                String string6 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_analyze_tip2);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                String str3 = String.format(string6, Arrays.copyOf(new Object[]{string}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                textView3.setText(str3);
            }
            textView4.setText(com.heytap.health.sleep.R$string.health_sleep_snore_num_desc);
            textView5.setText(com.heytap.health.sleep.R$string.health_sleep_snore_num_desc2);
            pqc.a().a("moduleid", 4).a("position1", 3).b();
            return;
        }
        if (type != 3) {
            if (type != 4) {
                return;
            }
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = this.COUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
            baseCOUIBottomSheetDialog3.setTitle(com.heytap.health.sleep.R$string.health_sleep_snore_scale);
            textView.setText(f09.a(this.snoreSleepScaleStr, 34.0f, 0, "%", 0));
            textView4.setText(com.heytap.health.sleep.R$string.health_sleep_snore_scale_tips);
            textView3.setVisibility(8);
            textView5.setVisibility(8);
            pqc.a().a("moduleid", 4).a("position1", 2).b();
            return;
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog4 = this.COUIBottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog4);
        baseCOUIBottomSheetDialog4.setTitle(com.heytap.health.sleep.R$string.health_sleep_snore_max_db_value);
        int i5 = this.snoreMaxDbValue;
        textView.setText(i5 > 0 ? c3d.h(i5) : "-- ");
        textView.setTextSize(34.0f);
        textView2.setVisibility(0);
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String string7 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_db);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        String str4 = String.format(string7, Arrays.copyOf(new Object[]{""}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        textView2.setText(str4);
        if (this.snoreMaxDbValue <= 0) {
            textView3.setVisibility(8);
        } else {
            textView3.setVisibility(0);
            int i6 = this.snoreMaxDbValue;
            if (50 <= i6 && i6 < 60) {
                string2 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_rather_high);
                Intrinsics.checkNotNull(string2);
            } else if (i6 >= 60) {
                string2 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_over_high);
                Intrinsics.checkNotNull(string2);
            } else {
                string2 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_normal);
                Intrinsics.checkNotNull(string2);
            }
            String string8 = getFragmentActivity().getString(com.heytap.health.sleep.R$string.health_sleep_analyze_tip2);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            String str5 = String.format(string8, Arrays.copyOf(new Object[]{string2}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            textView3.setText(str5);
        }
        textView4.setText(com.heytap.health.sleep.R$string.health_sleep_snore_max_db_desc);
        textView5.setText(com.heytap.health.sleep.R$string.health_sleep_snore_max_db_desc2);
        textView6.setText(com.heytap.health.sleep.R$string.health_sleep_snore_max_db_desc3);
        textView6.setVisibility(0);
        pqc.a().a("moduleid", 4).a("position1", 4).b();
    }

    public final void H(int type) {
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = this.COUIBottomSheetDialog;
        if (baseCOUIBottomSheetDialog != null) {
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            if (baseCOUIBottomSheetDialog.isShowing()) {
                BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.COUIBottomSheetDialog;
                Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
                baseCOUIBottomSheetDialog2.dismiss();
            }
        }
        View viewInflate = getFragmentActivity().getLayoutInflater().inflate(com.heytap.health.sleep.R$layout.health_sleep_day_analyze_dialog, (ViewGroup) null);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = new BaseCOUIBottomSheetDialog(getFragmentActivity(), com.support.panel.R$style.DefaultBottomSheetDialog);
        this.COUIBottomSheetDialog = baseCOUIBottomSheetDialog3;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.setContentView(viewInflate);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog4 = this.COUIBottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog4);
        View contentView = baseCOUIBottomSheetDialog4.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        G(type, contentView);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog5 = this.COUIBottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog5);
        baseCOUIBottomSheetDialog5.show();
    }

    @Override // com.oplus.aiunit.vision.ow9
    public int a() {
        return com.heytap.health.sleep.R$layout.health_sleep_frg_snore_analyze_view;
    }

    @Override // com.oplus.aiunit.vision.ow9
    public void b(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.lvNoData = view.findViewById(com.heytap.health.sleep.R$id.lvNoData);
        this.clSnoreData = view.findViewById(com.heytap.health.sleep.R$id.clSnoreData);
        this.tvScaleValue = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tvScaleValue);
        this.tvNoSnoreTip = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tvNoSnoreTip);
        this.tvAudioStatesAbnormal = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tvAudioStatesAbnormal);
        this.snoreDbLineChart = (SnoreDbLineChart) view.findViewById(com.heytap.health.sleep.R$id.snoreDbLineChart);
        this.tvChartStartTime = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tvChartStartTime);
        this.tvChartEndTime = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tvChartEndTime);
        this.tvFrg = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tv_frg);
        this.btnSnoreFrg = (COUIButton) view.findViewById(com.heytap.health.sleep.R$id.btn_snore_frg);
        this.tvSnoreTime = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tvSnoreTime);
        this.tvSnoreTimeValue = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tvSnoreTimeValue);
        this.tvSnoreTimeStatus = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tvSnoreTimeStatus);
        this.tvSnoreCountValue = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tvSnoreCountValue);
        this.tvSnoreCountStatus = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tvSnoreCountStatus);
        this.tvSnoreMaxDbValue = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tvSnoreMaxDbValue);
        this.tvSnoreMaxDbStatus = (TextView) view.findViewById(com.heytap.health.sleep.R$id.tvSnoreMaxDbStatus);
        this.rvScale = view.findViewById(com.heytap.health.sleep.R$id.rvScale);
        this.rvSnoreCount = view.findViewById(com.heytap.health.sleep.R$id.rvSnoreCount);
        this.rvSnoreMaxDb = view.findViewById(com.heytap.health.sleep.R$id.rvSnoreMaxDb);
        new t0j(getFragmentActivity()).f(this.snoreDbLineChart);
        TextView textView = this.tvSnoreTime;
        Intrinsics.checkNotNull(textView);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.yhj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                fij.x(this.i, view2);
            }
        });
        TextView textView2 = this.tvSnoreTimeValue;
        Intrinsics.checkNotNull(textView2);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zhj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                fij.y(this.i, view2);
            }
        });
        TextView textView3 = this.tvSnoreTimeStatus;
        Intrinsics.checkNotNull(textView3);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.aij
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                fij.z(this.i, view2);
            }
        });
        View view2 = this.rvSnoreCount;
        Intrinsics.checkNotNull(view2);
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bij
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                fij.A(this.i, view3);
            }
        });
        View view3 = this.rvSnoreMaxDb;
        Intrinsics.checkNotNull(view3);
        view3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.cij
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                fij.B(this.i, view4);
            }
        });
        View view4 = this.rvScale;
        Intrinsics.checkNotNull(view4);
        view4.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.dij
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                fij.C(this.i, view5);
            }
        });
        HealthBubbleView healthBubbleView = (HealthBubbleView) view.findViewById(com.heytap.health.sleep.R$id.bubble_view);
        this.bubbleView = healthBubbleView;
        Intrinsics.checkNotNull(healthBubbleView);
        healthBubbleView.setOnBubbleClickListener(new a());
    }

    @Override // com.oplus.aiunit.vision.sij
    public void m() {
        super.m();
    }

    @Override // com.oplus.aiunit.vision.sij
    public void n() {
        super.n();
    }

    @Override // com.oplus.aiunit.vision.sij
    public void o(@NotNull tij curSnoreDayBean) {
        Intrinsics.checkNotNullParameter(curSnoreDayBean, "curSnoreDayBean");
        View view = this.lvNoData;
        if (view != null) {
            view.setVisibility(0);
        }
        TextView textView = this.tvNoSnoreTip;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view2 = this.clSnoreData;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.snoreTime = 0;
        this.snoreNumValue = 0;
        this.snoreMaxDbValue = 0;
        D(curSnoreDayBean);
        F(curSnoreDayBean);
        J(curSnoreDayBean);
    }
}
