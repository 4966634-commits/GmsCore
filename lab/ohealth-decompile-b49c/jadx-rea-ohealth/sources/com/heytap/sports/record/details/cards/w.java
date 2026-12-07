package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0017\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/heytap/sports/record/details/cards/w;", "Lcom/heytap/sports/record/details/cards/s;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "Lcom/heytap/databaseengine/model/TrackMetaData;", "metaData", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;Lcom/heytap/databaseengine/model/TrackMetaData;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "q", "()Ljava/util/List;", ExifInterface.GPS_DIRECTION_TRUE, "(Landroid/content/Context;)V", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "dataList", "n0", "(Landroid/view/View;Ljava/util/List;)V", "H", "Lcom/heytap/databaseengine/model/OneTimeSport;", "I", "Lcom/heytap/databaseengine/model/TrackMetaData;", "Lcom/heytap/databaseengine/model/RunExtra;", "L", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "", "", "M", "Ljava/util/List;", "mSupportedDevice", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhysicalPowerCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhysicalPowerCard.kt\ncom/heytap/sports/record/details/cards/PhysicalPowerCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
/* loaded from: classes7.dex */
public final class w extends s {

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public final TrackMetaData metaData;

    /* renamed from: L, reason: from kotlin metadata */
    @Nullable
    public RunExtra runExtra;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final List<String> mSupportedDevice;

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

    public w(@NotNull OneTimeSport oneTimeSport, @Nullable TrackMetaData trackMetaData) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.oneTimeSport = oneTimeSport;
        this.metaData = trackMetaData;
        this.mSupportedDevice = CollectionsKt.mutableListOf("Watch", "WATCH2", "WATCH_GT");
    }

    public static final String l0(int i, double d) {
        return ((int) d) + "%";
    }

    public static final String m0(HealthLineChart healthLineChart, int i, double d) {
        int unit = (int) ((d * healthLineChart.getXAxisTimeUnit().getUnit()) / 60000);
        if (i != 0) {
            return String.valueOf(unit);
        }
        return unit + healthLineChart.getContext().getString(R$string.sports_minute);
    }

    public static final Unit o0(w wVar, View view, List list) {
        wVar.n0(view, list);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sports.record.details.cards.s
    public void T(@Nullable Context context) {
        final HealthLineChart mHealthLineChart = getMHealthLineChart();
        if (mHealthLineChart != null) {
            mHealthLineChart.setLineWidth(2.0f);
            mHealthLineChart.setYAxisLabelCount(2);
            mHealthLineChart.setYAxisMaximum(100.0f);
            mHealthLineChart.setShowYAxisStartLine(false);
            mHealthLineChart.setFillDrawable(ContextCompat.getDrawable(mHealthLineChart.getContext(), R$drawable.sports_health_physical_power_fill));
            mHealthLineChart.setLineColor(ContextCompat.getColor(mHealthLineChart.getContext(), R$color.sports_health_charts_orange));
            mHealthLineChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.qme
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.w.l0(i, d);
                }
            });
            mHealthLineChart.setXAxisTimeUnit(TimeUnit.SECOND);
            mHealthLineChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.rme
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.w.m0(mHealthLineChart, i, d);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.s, com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable final View cardView) {
        SportChartDataViewModel viewModel;
        LiveData<List<TimeStampedData>> liveDataB0;
        String runExtra;
        SportChartDataViewModel viewModel2;
        super.k(context, cardView);
        String deviceType = this.oneTimeSport.getDeviceType();
        if (deviceType == null || deviceType.length() == 0 || !this.mSupportedDevice.contains(this.oneTimeSport.getDeviceType())) {
            if (cardView != null) {
                cardView.setVisibility(8);
                return;
            }
            return;
        }
        TextView tvTitle = getTvTitle();
        if (tvTitle != null) {
            tvTitle.setVisibility(8);
        }
        ImageView ivTitleInfo = getIvTitleInfo();
        if (ivTitleInfo != null) {
            ivTitleInfo.setVisibility(8);
        }
        d0(true);
        TrackMetaData trackMetaData = this.metaData;
        this.runExtra = (trackMetaData == null || (runExtra = trackMetaData.getRunExtra()) == null || (viewModel2 = getViewModel()) == null) ? null : viewModel2.Y(runExtra);
        TextView tvSubLeftItem = getTvSubLeftItem();
        if (tvSubLeftItem != null) {
            Context mContext = getMContext();
            tvSubLeftItem.setText(mContext != null ? mContext.getString(R$string.sports_health_record_physical_strength_remain) : null);
        }
        TextView tvSubRightItem = getTvSubRightItem();
        if (tvSubRightItem != null) {
            tvSubRightItem.setVisibility(8);
        }
        TextView tvSubRightItemValue = getTvSubRightItemValue();
        if (tvSubRightItemValue != null) {
            tvSubRightItemValue.setVisibility(8);
        }
        TextView tvSubRightItemValue1 = getTvSubRightItemValue1();
        if (tvSubRightItemValue1 != null) {
            tvSubRightItemValue1.setVisibility(8);
        }
        if (this.runExtra == null) {
            TextView tvSubLeftItemValue = getTvSubLeftItemValue();
            if (tvSubLeftItemValue != null) {
                tvSubLeftItemValue.setText("0");
            }
            if (cardView != null) {
                cardView.setVisibility(8);
                return;
            }
            return;
        }
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setRoundingMode(RoundingMode.HALF_UP);
        numberFormat.setMinimumFractionDigits(0);
        numberFormat.setMaximumFractionDigits(0);
        RunExtra runExtra2 = this.runExtra;
        Math.max(runExtra2 != null ? runExtra2.getRecoveryTime() : 0, 0);
        TextView tvSubLeftItemValue2 = getTvSubLeftItemValue();
        if (tvSubLeftItemValue2 != null) {
            RunExtra runExtra3 = this.runExtra;
            String strH = runExtra3 != null ? c3d.h(runExtra3.getStamina()) : null;
            if (strH == null) {
                strH = "";
            }
            tvSubLeftItemValue2.setText(strH);
            tvSubLeftItemValue2.setTextColor(ContextCompat.getColor(tvSubLeftItemValue2.getContext(), R$color.sports_health_charts_orange));
        }
        TextView tvSubLeftItemValue1 = getTvSubLeftItemValue1();
        if (tvSubLeftItemValue1 != null) {
            tvSubLeftItemValue1.setText(R$string.sports_running_record_percent_synbol);
        }
        T(context);
        if (this.oneTimeSport.getVersion() <= 1) {
            if (cardView != null) {
                cardView.setVisibility(8);
            }
        } else {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
            if (lifecycleOwner == null || (viewModel = getViewModel()) == null || (liveDataB0 = viewModel.b0()) == null) {
                return;
            }
            liveDataB0.observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.sme
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return com.heytap.sports.record.details.cards.w.o0(this.i, cardView, (List) obj);
                }
            }));
        }
    }

    public final void n0(View cardView, List<? extends TimeStampedData> dataList) {
        List<? extends TimeStampedData> list = dataList;
        if (list == null || list.isEmpty()) {
            if (cardView != null) {
                cardView.setVisibility(8);
                return;
            }
            return;
        }
        f2b.o("PhysicalPowerCard", "dataList.size = " + dataList.size());
        TrackMetaData trackMetaData = this.metaData;
        long totalTime = trackMetaData != null ? trackMetaData.getTotalTime() : 120000L;
        if (((TimeStampedData) CollectionsKt.last((List) dataList)).getTimestamp() > totalTime) {
            totalTime = ((TimeStampedData) CollectionsKt.last((List) dataList)).getTimestamp();
        }
        List<TimeStampedData> mutableList = CollectionsKt.toMutableList((Collection) dataList);
        String deviceType = this.oneTimeSport.getDeviceType();
        Intrinsics.checkNotNullExpressionValue(deviceType, "getDeviceType(...)");
        b0(mutableList, totalTime, deviceType);
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<ChartUiKey> q() {
        return CollectionsKt.listOf(ChartUiKey.DILUTION_STAMINA);
    }
}
