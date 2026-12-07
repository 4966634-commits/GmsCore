package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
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
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.RecordDetailsActivity;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.i2l;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.u1;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001b\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010%\u001a\u0004\u0018\u00010#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010$R\u001c\u0010*\u001a\n '*\u0004\u0018\u00010&0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/heytap/sports/record/details/cards/g0;", "Lcom/heytap/sports/record/details/cards/s;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "", "p0", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "q", "()Ljava/util/List;", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "w", ExifInterface.GPS_DIRECTION_TRUE, "(Landroid/content/Context;)V", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "healthLineChart", "", "value", "Z", "(Lcom/heytap/health/core/widget/charts/HealthLineChart;F)V", "I", "(F)F", "H", "Lcom/heytap/databaseengine/model/OneTimeSport;", "getOneTimeSport", "()Lcom/heytap/databaseengine/model/OneTimeSport;", "Lcom/heytap/databaseengine/model/SportMetaData;", "Lcom/heytap/databaseengine/model/SportMetaData;", "metaData", "Lcom/heytap/databaseengine/model/RunExtra;", "kotlin.jvm.PlatformType", "L", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class g0 extends s {

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public final OneTimeSport oneTimeSport;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public final SportMetaData metaData;

    /* renamed from: L, reason: from kotlin metadata */
    public final RunExtra runExtra;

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

    public g0(@Nullable OneTimeSport oneTimeSport) {
        this.oneTimeSport = oneTimeSport;
        SportMetaData sportMetaData = (SportMetaData) nk8.a(oneTimeSport != null ? oneTimeSport.getMetaData() : null, SportMetaData.class);
        this.metaData = sportMetaData;
        this.runExtra = (RunExtra) nk8.a(sportMetaData != null ? sportMetaData.getRunExtra() : null, RunExtra.class);
    }

    public static final String n0(int i, double d) {
        return d3d.a(1, ((int) d) / 100.0d);
    }

    public static final String o0(HealthLineChart healthLineChart, int i, double d) {
        int unit = (int) ((d * healthLineChart.getXAxisTimeUnit().getUnit()) / 60000);
        if (i != 0) {
            return c3d.h(unit);
        }
        return c3d.h(unit) + healthLineChart.getContext().getString(R$string.sports_minute);
    }

    private final void p0() throws Resources.NotFoundException {
        TextView tvSubLeftItem = getTvSubLeftItem();
        if (tvSubLeftItem != null) {
            tvSubLeftItem.setText(R$string.sports_avg_stride);
        }
        TextView tvSubRightItem = getTvSubRightItem();
        if (tvSubRightItem != null) {
            tvSubRightItem.setText(R$string.sports_max_stride);
        }
        SportMetaData sportMetaData = this.metaData;
        RunExtra runExtra = (RunExtra) nk8.a(sportMetaData != null ? sportMetaData.getRunExtra() : null, RunExtra.class);
        double dI = I(runExtra != null ? runExtra.getStride() : 0.0f) / 100.0d;
        double dG = fwk.g(dI);
        double dG2 = fwk.g(I(runExtra != null ? runExtra.getMaxStride() : 0.0f) / 100.0d);
        String strD = cwk.INSTANCE.d((int) dG);
        TextView tvSubLeftItemValue = getTvSubLeftItemValue();
        if (tvSubLeftItemValue != null) {
            tvSubLeftItemValue.setText(d3d.a(2, dG));
        }
        TextView tvSubRightItemValue = getTvSubRightItemValue();
        if (tvSubRightItemValue != null) {
            tvSubRightItemValue.setText(d3d.a(2, dG2));
        }
        TextView tvSubLeftItemValue1 = getTvSubLeftItemValue1();
        if (tvSubLeftItemValue1 != null) {
            tvSubLeftItemValue1.setText(strD);
        }
        TextView tvSubRightItemValue1 = getTvSubRightItemValue1();
        if (tvSubRightItemValue1 != null) {
            tvSubRightItemValue1.setText(strD);
        }
        TextView tvSubLeftItemValue2 = getTvSubLeftItemValue();
        if (tvSubLeftItemValue2 != null) {
            tvSubLeftItemValue2.setTextColor(ContextCompat.getColor(tvSubLeftItemValue2.getContext(), R$color.sports_tab_running_select_text_color));
        }
        TextView tvSubRightItemValue2 = getTvSubRightItemValue();
        if (tvSubRightItemValue2 != null) {
            tvSubRightItemValue2.setTextColor(ContextCompat.getColor(tvSubRightItemValue2.getContext(), R$color.sports_tab_running_select_text_color));
        }
    }

    public static final Unit q0(final g0 g0Var, View view, List list) throws Resources.NotFoundException {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            g0Var.l(false);
            if (view != null) {
                view.setVisibility(8);
            }
            return Unit.INSTANCE;
        }
        ImageView ivTitleInfo = g0Var.getIvTitleInfo();
        if (ivTitleInfo != null) {
            ivTitleInfo.setVisibility(0);
            ivTitleInfo.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gpl
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    com.heytap.sports.record.details.cards.g0.r0(view2);
                }
            });
        }
        g0Var.g0(g0Var.oneTimeSport.getClientDataId(), RecordCombinedLineChart.KEY_STRIDE);
        long timestamp = ((TimeStampedData) CollectionsKt.last(list)).getTimestamp() > g0Var.metaData.getTotalTime() ? ((TimeStampedData) CollectionsKt.last(list)).getTimestamp() : g0Var.metaData.getTotalTime();
        List<TimeStampedData> mutableList = CollectionsKt.toMutableList((Collection) list2);
        String deviceType = g0Var.oneTimeSport.getDeviceType();
        Intrinsics.checkNotNullExpressionValue(deviceType, "getDeviceType(...)");
        g0Var.c0(mutableList, timestamp, deviceType, false);
        HealthLineChart mHealthLineChart = g0Var.getMHealthLineChart();
        if (mHealthLineChart != null) {
            mHealthLineChart.setMarkedValues(null);
        }
        HealthLineChart mHealthLineChart2 = g0Var.getMHealthLineChart();
        if (mHealthLineChart2 != null) {
            SportCardComposeKt.B0(mHealthLineChart2, g0Var.runExtra != null ? Float.valueOf(r0.getStride()) : null);
        }
        HealthLineChart mHealthLineChart3 = g0Var.getMHealthLineChart();
        if (mHealthLineChart3 != null) {
            mHealthLineChart3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hpl
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    com.heytap.sports.record.details.cards.g0.s0(this.i, view2);
                }
            });
        }
        g0Var.p0();
        return Unit.INSTANCE;
    }

    public static final void r0(View view) {
        pqc.a().a("moduleid", 14).c("position1", 1);
        u1.c().a("/sports/RecordDetailInstructionActivity").withString("type", RecordCombinedLineChart.KEY_STRIDE).navigation();
    }

    public static final void s0(g0 g0Var, View view) {
        List<com.heytap.health.base.view.recyclercard.a> arrayList;
        i2l.Companion companion = i2l.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String clientDataId = g0Var.oneTimeSport.getClientDataId();
        Context mContext = g0Var.getMContext();
        Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type com.heytap.sports.record.details.RecordDetailsActivity");
        RecyclerCardController cardController = ((RecordDetailsActivity) mContext).getCardController();
        if (cardController == null || (arrayList = cardController.k()) == null) {
            arrayList = new ArrayList<>();
        }
        companion.b(context, clientDataId, RecordCombinedLineChart.KEY_STRIDE, arrayList);
    }

    @Override // com.heytap.sports.record.details.cards.s
    public float I(float value) {
        float f = fwk.L() ? 999 : 300;
        if (value > f) {
            return f;
        }
        if (value < 0.0f) {
            return 0.0f;
        }
        return value;
    }

    @Override // com.heytap.sports.record.details.cards.s
    public void T(@Nullable Context context) {
        final HealthLineChart mHealthLineChart = getMHealthLineChart();
        if (mHealthLineChart != null) {
            mHealthLineChart.setLineWidth(2.0f);
            mHealthLineChart.setFillDrawable(ContextCompat.getDrawable(mHealthLineChart.getContext(), R$drawable.sports_health_charts_stride_fill));
            mHealthLineChart.setYAxisMinimum(0.0f);
            mHealthLineChart.setLineColor(ContextCompat.getColor(mHealthLineChart.getContext(), R$color.sports_health_charts_stride));
            mHealthLineChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.epl
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.g0.n0(i, d);
                }
            });
            mHealthLineChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.fpl
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.g0.o0(mHealthLineChart, i, d);
                }
            });
        }
    }

    @Override // com.heytap.sports.record.details.cards.s
    public void Z(@Nullable HealthLineChart healthLineChart, float value) {
        float fCeil = value > 100.0f ? 100.0f * ((int) Math.ceil(value / 100)) : 100.0f;
        if (healthLineChart != null) {
            healthLineChart.setYAxisMaximum(fCeil);
            healthLineChart.setYAxisLabelCount(2);
            healthLineChart.setShowYAxisStartLine(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.s, com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable final View cardView) {
        String string;
        SportChartDataViewModel viewModel;
        LiveData<List<TimeStampedData>> liveDataF0;
        super.k(context, cardView);
        OneTimeSport oneTimeSport = this.oneTimeSport;
        if (oneTimeSport == null || oneTimeSport.getData() == null || this.metaData == null) {
            l(false);
            if (cardView != null) {
                cardView.setVisibility(8);
                return;
            }
            return;
        }
        Context mContext = getMContext();
        if (mContext == null || (string = mContext.getString(R$string.sports_stride_card_title)) == null) {
            string = "";
        }
        e0(string);
        LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
        if (lifecycleOwner == null || (viewModel = getViewModel()) == null || (liveDataF0 = viewModel.f0()) == null) {
            return;
        }
        liveDataF0.observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.dpl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.sports.record.details.cards.g0.q0(this.i, cardView, (List) obj);
            }
        }));
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<ChartUiKey> q() {
        return CollectionsKt.listOf(ChartUiKey.DILUTION_STRIDE);
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<DataType> w() {
        CharSequence text;
        TextView tvSubRightItemValue = getTvSubRightItemValue();
        String string = (tvSubRightItemValue == null || (text = tvSubRightItemValue.getText()) == null) ? null : text.toString();
        if (TextUtils.isEmpty(string)) {
            return super.w();
        }
        String strJ = w0h.j(R$string.sports_max_stride);
        String strJ2 = w0h.j(R$string.sports_detail_elevation_chart_Y_description);
        Intrinsics.checkNotNull(string);
        return CollectionsKt.listOf(new DataType(strJ, false, false, strJ2, string, 6, null));
    }
}
