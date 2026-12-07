package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.github.mikephil.charting.data.Entry;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.ValueFormatter;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.RecordDetailsActivity;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i2l;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.yyk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0012J\u0017\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(J)\u0010,\u001a\u00020+2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u000fH\u0002¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00100R\u0016\u00103\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/heytap/sports/record/details/cards/y;", "Lcom/heytap/sports/record/details/cards/s;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "Lcom/heytap/databaseengine/model/TrackMetaData;", "metaData", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;Lcom/heytap/databaseengine/model/TrackMetaData;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "q", "()Ljava/util/List;", ExifInterface.GPS_DIRECTION_TRUE, "(Landroid/content/Context;)V", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "lineChart", "X", "(Lcom/heytap/health/core/widget/charts/HealthLineChart;)V", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "w", "", "value", "I", "(F)F", "healthLineChart", "Z", "(Lcom/heytap/health/core/widget/charts/HealthLineChart;F)V", "r0", "()V", "", RecordCombinedLineChart.KEY_SPEED, "", "n0", "(D)Ljava/lang/String;", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "dataList", "", "q0", "(Landroid/view/View;Ljava/util/List;)Z", "H", "Lcom/heytap/databaseengine/model/OneTimeSport;", "Lcom/heytap/databaseengine/model/TrackMetaData;", "L", UserInfo.SEX_FEMALE, "maxLineValue", "M", "Ljava/lang/String;", "shareAvgSpeedStr", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealTimeSpeedCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealTimeSpeedCard.kt\ncom/heytap/sports/record/details/cards/RealTimeSpeedCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n1869#2,2:219\n1#3:221\n*S KotlinDebug\n*F\n+ 1 RealTimeSpeedCard.kt\ncom/heytap/sports/record/details/cards/RealTimeSpeedCard\n*L\n172#1:219,2\n*E\n"})
/* loaded from: classes7.dex */
public final class y extends s {

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public final TrackMetaData metaData;

    /* renamed from: L, reason: from kotlin metadata */
    public float maxLineValue;

    /* renamed from: M, reason: from kotlin metadata */
    @Nullable
    public String shareAvgSpeedStr;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public y(@NotNull OneTimeSport oneTimeSport, @Nullable TrackMetaData trackMetaData) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.oneTimeSport = oneTimeSport;
        this.metaData = trackMetaData;
    }

    public static final String o0(int i, double d) {
        return c3d.h((int) d);
    }

    public static final String p0(HealthLineChart healthLineChart, int i, double d) {
        int unit = (int) ((d * healthLineChart.getXAxisTimeUnit().getUnit()) / 60000);
        if (i != 0) {
            return String.valueOf(unit);
        }
        return unit + healthLineChart.getContext().getString(R$string.sports_minute);
    }

    public static final Unit s0(final y yVar, View view, List list) throws NumberFormatException {
        if (yVar.q0(view, list)) {
            yVar.r0();
            HealthLineChart mHealthLineChart = yVar.getMHealthLineChart();
            if (mHealthLineChart != null) {
                mHealthLineChart.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.smf
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        com.heytap.sports.record.details.cards.y.t0(this.i, view2);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static final void t0(y yVar, View view) {
        List<com.heytap.health.base.view.recyclercard.a> arrayList;
        i2l.Companion companion = i2l.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String clientDataId = yVar.oneTimeSport.getClientDataId();
        Context mContext = yVar.getMContext();
        Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type com.heytap.sports.record.details.RecordDetailsActivity");
        RecyclerCardController cardController = ((RecordDetailsActivity) mContext).getCardController();
        if (cardController == null || (arrayList = cardController.k()) == null) {
            arrayList = new ArrayList<>();
        }
        companion.b(context, clientDataId, RecordCombinedLineChart.KEY_REAL_TIME_SPEED, arrayList);
    }

    public static final String u0(Entry entry) {
        if (hnh.m("sport_debug_mode_sp").g("sport_debug_isOpen")) {
            return yyk.n(hnh.m("sport_debug_mode_sp").j("sport_debug_yaxis_max"));
        }
        if (entry.getData() == null || !(entry.getData() instanceof TimeStampedData)) {
            return null;
        }
        Object data = entry.getData();
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
        return yyk.n(((TimeStampedData) data).getY());
    }

    @Override // com.heytap.sports.record.details.cards.s
    public float I(float value) {
        return Float.parseFloat(String.valueOf(this.oneTimeSport.getSportMode() == 705 ? yyk.k(Double.parseDouble(String.valueOf(value))) : yyk.l(Double.parseDouble(String.valueOf(value)))));
    }

    @Override // com.heytap.sports.record.details.cards.s
    public void T(@Nullable Context context) {
        super.T(context);
        final HealthLineChart mHealthLineChart = getMHealthLineChart();
        if (mHealthLineChart != null) {
            mHealthLineChart.setLineWidth(2.0f);
            mHealthLineChart.setFillDrawable(ContextCompat.getDrawable(mHealthLineChart.getContext(), R$drawable.sports_health_speed_charts_fill));
            mHealthLineChart.setLineColor(-4202424);
            mHealthLineChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.qmf
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.y.o0(i, d);
                }
            });
            mHealthLineChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.rmf
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.y.p0(mHealthLineChart, i, d);
                }
            });
        }
    }

    @Override // com.heytap.sports.record.details.cards.s
    public void X(@Nullable HealthLineChart lineChart) {
        if (lineChart != null) {
            lineChart.setValueMarkerFormatter(new ValueFormatter() { // from class: com.oplus.aiunit.vision.omf
                @Override // com.heytap.health.core.widget.charts.formatter.ValueFormatter
                public final String getFormattedValue(Object obj) {
                    return com.heytap.sports.record.details.cards.y.u0((Entry) obj);
                }
            });
        }
    }

    @Override // com.heytap.sports.record.details.cards.s
    public void Z(@Nullable HealthLineChart healthLineChart, float value) {
        super.Z(healthLineChart, value);
        if (healthLineChart != null) {
            if (value <= 20.0f) {
                healthLineChart.setYAxisMaximum(20.0f);
            } else if (value <= 40.0f) {
                healthLineChart.setYAxisMaximum(40.0f);
            } else if (value <= 70.0f) {
                healthLineChart.setYAxisMaximum(70.0f);
            } else if (value <= 100.0f) {
                healthLineChart.setYAxisMaximum(100.0f);
            } else if (value <= 200.0f) {
                healthLineChart.setYAxisMaximum(200.0f);
            } else {
                healthLineChart.setYAxisMaximum(300.0f);
            }
        }
        this.maxLineValue = value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.s, com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable final View cardView) {
        String string;
        SportChartDataViewModel viewModel;
        LiveData<List<TimeStampedData>> liveDataS;
        super.k(context, cardView);
        if (context == 0 || (string = context.getString(R$string.sports_health_record_speed)) == null) {
            string = "";
        }
        e0(string);
        g0(this.oneTimeSport.getClientDataId(), RecordCombinedLineChart.KEY_REAL_TIME_SPEED);
        LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
        if (lifecycleOwner == null || (viewModel = getViewModel()) == null || (liveDataS = viewModel.S()) == null) {
            return;
        }
        liveDataS.observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.pmf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.sports.record.details.cards.y.s0(this.i, cardView, (List) obj);
            }
        }));
    }

    public final String n0(double speed) {
        if (this.oneTimeSport.getSportMode() == 705) {
            String strE = yyk.e(fwk.m(yyk.k(speed)));
            Intrinsics.checkNotNull(strE);
            return strE;
        }
        String strM = yyk.m(fwk.m(yyk.l(speed)));
        Intrinsics.checkNotNull(strM);
        return strM;
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<ChartUiKey> q() {
        return CollectionsKt.listOf(ChartUiKey.DILUTION_KM_SPEED);
    }

    public final boolean q0(View cardView, List<? extends TimeStampedData> dataList) {
        List<? extends TimeStampedData> list = dataList;
        if (list == null || list.isEmpty()) {
            if (cardView == null) {
                return false;
            }
            cardView.setVisibility(8);
            return false;
        }
        f2b.c("RealTimeSpeedCard", "dataList.size = " + dataList.size());
        Iterator<T> it = dataList.iterator();
        while (it.hasNext()) {
            ((TimeStampedData) it.next()).setY((float) fwk.m(r0.getY()));
        }
        TrackMetaData trackMetaData = this.metaData;
        long totalTime = trackMetaData != null ? trackMetaData.getTotalTime() : 120000L;
        if (((TimeStampedData) CollectionsKt.last((List) dataList)).getTimestamp() > totalTime) {
            totalTime = ((TimeStampedData) CollectionsKt.last((List) dataList)).getTimestamp();
        }
        List<TimeStampedData> mutableList = CollectionsKt.toMutableList((Collection) dataList);
        String deviceType = this.oneTimeSport.getDeviceType();
        Intrinsics.checkNotNullExpressionValue(deviceType, "getDeviceType(...)");
        b0(mutableList, totalTime, deviceType);
        HealthLineChart mHealthLineChart = getMHealthLineChart();
        if (mHealthLineChart != null) {
            mHealthLineChart.setMarkedValues(null);
        }
        Float fValueOf = this.metaData != null ? Float.valueOf(3600.0f / r5.getAvgPace()) : null;
        HealthLineChart mHealthLineChart2 = getMHealthLineChart();
        if (mHealthLineChart2 == null) {
            return true;
        }
        SportCardComposeKt.B0(mHealthLineChart2, fValueOf);
        return true;
    }

    public final void r0() throws NumberFormatException {
        String strN0;
        double avgPace;
        ImageView ivTitleInfo = getIvTitleInfo();
        if (ivTitleInfo != null) {
            ivTitleInfo.setVisibility(8);
        }
        TextView tvSubLeftItem = getTvSubLeftItem();
        if (tvSubLeftItem != null) {
            tvSubLeftItem.setText(R$string.sports_ski_detail_avg_speed);
        }
        TextView tvSubRightItem = getTvSubRightItem();
        if (tvSubRightItem != null) {
            tvSubRightItem.setText(R$string.sports_ski_detail_fastest_speed);
        }
        TextView tvSubLeftItemValue1 = getTvSubLeftItemValue1();
        if (tvSubLeftItemValue1 != null) {
            tvSubLeftItemValue1.setText(cwk.INSTANCE.h(0));
        }
        TextView tvSubRightItemValue1 = getTvSubRightItemValue1();
        if (tvSubRightItemValue1 != null) {
            tvSubRightItemValue1.setText(cwk.INSTANCE.h(0));
        }
        TrackMetaData trackMetaData = this.metaData;
        double bestPace = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (trackMetaData == null || trackMetaData.getAvgPace() == 0) {
            strN0 = "__";
            avgPace = 0.0d;
        } else {
            avgPace = 1 / (this.metaData.getAvgPace() / 3600.0d);
            strN0 = n0(avgPace);
            this.shareAvgSpeedStr = strN0;
        }
        TextView tvSubLeftItemValue = getTvSubLeftItemValue();
        if (tvSubLeftItemValue != null) {
            tvSubLeftItemValue.setText(strN0);
        }
        TrackMetaData trackMetaData2 = this.metaData;
        if (trackMetaData2 != null && trackMetaData2.getBestPace() != 0) {
            bestPace = 1 / (this.metaData.getBestPace() / 3600.0d);
        }
        if (bestPace < avgPace) {
            bestPace = Double.parseDouble(String.valueOf(this.maxLineValue));
        }
        TextView tvSubRightItemValue = getTvSubRightItemValue();
        if (tvSubRightItemValue != null) {
            tvSubRightItemValue.setText(n0(bestPace));
        }
        TextView tvSubLeftItemValue12 = getTvSubLeftItemValue1();
        if (tvSubLeftItemValue12 != null) {
            cwk.Companion companion = cwk.INSTANCE;
            Float floatOrNull = StringsKt.toFloatOrNull(strN0);
            tvSubLeftItemValue12.setText(companion.h(floatOrNull != null ? (int) floatOrNull.floatValue() : 0));
        }
        TextView tvSubRightItemValue12 = getTvSubRightItemValue1();
        if (tvSubRightItemValue12 != null) {
            tvSubRightItemValue12.setText(cwk.INSTANCE.h((int) bestPace));
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<DataType> w() throws Resources.NotFoundException {
        String string;
        CharSequence text;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.shareAvgSpeedStr)) {
            String strJ = w0h.j(R$string.sports_ski_detail_avg_speed);
            String strH = cwk.INSTANCE.h(0);
            String str = this.shareAvgSpeedStr;
            Intrinsics.checkNotNull(str);
            arrayList.add(new DataType(strJ, false, false, strH, str, 6, null));
        }
        TextView tvSubRightItemValue = getTvSubRightItemValue();
        if (!TextUtils.isEmpty(tvSubRightItemValue != null ? tvSubRightItemValue.getText() : null)) {
            String strJ2 = w0h.j(R$string.sports_ski_detail_fastest_speed);
            String strH2 = cwk.INSTANCE.h(0);
            TextView tvSubRightItemValue2 = getTvSubRightItemValue();
            if (tvSubRightItemValue2 == null || (text = tvSubRightItemValue2.getText()) == null || (string = text.toString()) == null) {
                string = "";
            }
            arrayList.add(new DataType(strJ2, false, false, strH2, string, 6, null));
        }
        return arrayList;
    }
}
