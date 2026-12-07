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
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.sport.R$drawable;
import com.heytap.health.sport.R$string;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import com.heytap.sports.R$color;
import com.heytap.sports.record.details.RecordDetailsActivity;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.i2l;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.w0h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/heytap/sports/record/details/cards/a0;", "Lcom/heytap/sports/record/details/cards/s;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "q", "()Ljava/util/List;", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "w", ExifInterface.GPS_DIRECTION_TRUE, "(Landroid/content/Context;)V", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "healthLineChart", "", "value", "Z", "(Lcom/heytap/health/core/widget/charts/HealthLineChart;F)V", "I", "(F)F", "", "avgSpeed", "topSpeed", "m0", "(II)V", "H", "Lcom/heytap/databaseengine/model/OneTimeSport;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class a0 extends s {

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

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

    public a0(@NotNull OneTimeSport oneTimeSport) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.oneTimeSport = oneTimeSport;
    }

    public static final String l0(int i, double d) {
        return c3d.h((int) d);
    }

    public static final Unit n0(SportMetaData sportMetaData, final a0 a0Var, View view, List list) {
        Float fA0;
        long totalTime = sportMetaData != null ? sportMetaData.getTotalTime() : 120000L;
        Intrinsics.checkNotNull(list);
        List list2 = list;
        if (!list2.isEmpty() && ((TimeStampedData) CollectionsKt.last(list)).getTimestamp() > totalTime) {
            totalTime = ((TimeStampedData) CollectionsKt.last(list)).getTimestamp();
        }
        int I = 0;
        int I2 = ((RunExtra) nk8.a(sportMetaData != null ? sportMetaData.getRunExtra() : null, RunExtra.class)) != null ? (int) a0Var.I(r5.getAvgSpeed()) : 0;
        if (list2.isEmpty() || I2 <= 0) {
            a0Var.l(false);
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            SportChartDataViewModel viewModel = a0Var.getViewModel();
            if (viewModel != null && (fA0 = viewModel.a0(a0Var.oneTimeSport.getData(), null)) != null) {
                I = (int) a0Var.I(fA0.floatValue());
            }
            a0Var.m0(I2, I);
            List<TimeStampedData> mutableList = CollectionsKt.toMutableList((Collection) list2);
            String deviceType = a0Var.oneTimeSport.getDeviceType();
            Intrinsics.checkNotNullExpressionValue(deviceType, "getDeviceType(...)");
            a0Var.b0(mutableList, totalTime, deviceType);
            HealthLineChart mHealthLineChart = a0Var.getMHealthLineChart();
            if (mHealthLineChart != null) {
                mHealthLineChart.setMarkedValues(null);
            }
            HealthLineChart mHealthLineChart2 = a0Var.getMHealthLineChart();
            if (mHealthLineChart2 != null) {
                SportCardComposeKt.B0(mHealthLineChart2, Float.valueOf(I2));
            }
            HealthLineChart mHealthLineChart3 = a0Var.getMHealthLineChart();
            if (mHealthLineChart3 != null) {
                mHealthLineChart3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.u5h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        com.heytap.sports.record.details.cards.a0.o0(this.i, view2);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static final void o0(a0 a0Var, View view) {
        List<com.heytap.health.base.view.recyclercard.a> arrayList;
        i2l.Companion companion = i2l.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String clientDataId = a0Var.oneTimeSport.getClientDataId();
        Context mContext = a0Var.getMContext();
        Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type com.heytap.sports.record.details.RecordDetailsActivity");
        RecyclerCardController cardController = ((RecordDetailsActivity) mContext).getCardController();
        if (cardController == null || (arrayList = cardController.k()) == null) {
            arrayList = new ArrayList<>();
        }
        companion.b(context, clientDataId, RecordCombinedLineChart.KEY_SPEED, arrayList);
    }

    @Override // com.heytap.sports.record.details.cards.s
    public float I(float value) {
        return RangesKt.coerceAtMost(value, 400.0f);
    }

    @Override // com.heytap.sports.record.details.cards.s
    public void T(@Nullable Context context) {
        super.T(context);
        HealthLineChart mHealthLineChart = getMHealthLineChart();
        if (mHealthLineChart != null) {
            mHealthLineChart.setFillDrawable(ContextCompat.getDrawable(mHealthLineChart.getContext(), R$drawable.sports_health_charts_cyan_fill));
            mHealthLineChart.setLineColor(ContextCompat.getColor(mHealthLineChart.getContext(), R$color.sports_health_charts_light_green));
            mHealthLineChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.s5h
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.a0.l0(i, d);
                }
            });
        }
    }

    @Override // com.heytap.sports.record.details.cards.s
    public void Z(@Nullable HealthLineChart healthLineChart, float value) {
        super.Z(healthLineChart, value);
        if (healthLineChart != null) {
            if (value <= 10.0f) {
                healthLineChart.setYAxisMaximum(10.0f);
            } else {
                healthLineChart.setYAxisMaximum((float) (Math.ceil(value / 10) * 10));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.s, com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable final View cardView) {
        SportChartDataViewModel viewModel;
        LiveData<List<TimeStampedData>> liveDataV;
        super.k(context, cardView);
        final SportMetaData sportMetaData = (SportMetaData) nk8.a(this.oneTimeSport.getMetaData(), SportMetaData.class);
        g0(this.oneTimeSport.getClientDataId(), RecordCombinedLineChart.KEY_SPEED);
        if (context != 0) {
            String string = context.getString(R$string.sport_record_card_speed_card);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            e0(string);
            ImageView ivTitleInfo = getIvTitleInfo();
            if (ivTitleInfo != null) {
                ivTitleInfo.setVisibility(8);
            }
            d0(true);
        }
        LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
        if (lifecycleOwner == null || (viewModel = getViewModel()) == null || (liveDataV = viewModel.V()) == null) {
            return;
        }
        liveDataV.observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.t5h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.sports.record.details.cards.a0.n0(sportMetaData, this, cardView, (List) obj);
            }
        }));
    }

    public final void m0(int avgSpeed, int topSpeed) {
        TextView tvSubLeftItem = getTvSubLeftItem();
        if (tvSubLeftItem != null) {
            tvSubLeftItem.setText(R$string.sport_record_card_speed_card_avg_speed);
        }
        TextView tvSubLeftItemValue1 = getTvSubLeftItemValue1();
        if (tvSubLeftItemValue1 != null) {
            tvSubLeftItemValue1.setText(R$string.sport_record_card_speed_card_avg_speed_unit);
        }
        TextView tvSubLeftItemValue = getTvSubLeftItemValue();
        if (tvSubLeftItemValue != null) {
            tvSubLeftItemValue.setText(c3d.h(avgSpeed));
        }
        TextView tvSubRightItem = getTvSubRightItem();
        if (tvSubRightItem != null) {
            tvSubRightItem.setText(com.heytap.sports.R$string.sports_ski_detail_fastest_speed);
        }
        TextView tvSubRightItemValue = getTvSubRightItemValue();
        if (tvSubRightItemValue != null) {
            tvSubRightItemValue.setText(c3d.h(topSpeed));
        }
        TextView tvSubRightItemValue1 = getTvSubRightItemValue1();
        if (tvSubRightItemValue1 != null) {
            tvSubRightItemValue1.setText(R$string.sport_record_card_speed_card_avg_speed_unit);
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<ChartUiKey> q() {
        return CollectionsKt.listOf(ChartUiKey.DILUTION_COUNT_SPEED);
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<DataType> w() {
        CharSequence text;
        String string;
        CharSequence text2;
        String string2;
        String strJ = w0h.j(R$string.sport_record_card_speed_card_avg_speed);
        int i = R$string.sport_record_card_speed_card_avg_speed_unit;
        String strJ2 = w0h.j(i);
        TextView tvSubLeftItemValue = getTvSubLeftItemValue();
        DataType dataType = new DataType(strJ, false, false, strJ2, (tvSubLeftItemValue == null || (text2 = tvSubLeftItemValue.getText()) == null || (string2 = text2.toString()) == null) ? "" : string2, 6, null);
        String strJ3 = w0h.j(com.heytap.sports.R$string.sports_ski_detail_fastest_speed);
        String strJ4 = w0h.j(i);
        TextView tvSubRightItemValue = getTvSubRightItemValue();
        return CollectionsKt.listOf((Object[]) new DataType[]{dataType, new DataType(strJ3, false, false, strJ4, (tvSubRightItemValue == null || (text = tvSubRightItemValue.getText()) == null || (string = text.toString()) == null) ? "" : string, 6, null)});
    }
}
