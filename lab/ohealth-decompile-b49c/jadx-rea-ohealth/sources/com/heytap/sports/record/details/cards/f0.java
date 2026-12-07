package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.content.DialogInterface;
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
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.RecordDetailsActivity;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i2l;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.yyk;
import java.util.ArrayList;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001c\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b#\u0010\"J\u001d\u0010'\u001a\u00020\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010.\u001a\n ,*\u0004\u0018\u00010+0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010-R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/heytap/sports/record/details/cards/f0;", "Lcom/heytap/sports/record/details/cards/s;", "Landroid/view/View$OnClickListener;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "", "u0", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "q", "()Ljava/util/List;", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "w", ExifInterface.GPS_DIRECTION_TRUE, "(Landroid/content/Context;)V", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "healthLineChart", "", "value", "Z", "(Lcom/heytap/health/core/widget/charts/HealthLineChart;F)V", "I", "(F)F", "v", "onClick", "(Landroid/view/View;)V", "s0", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "dataList", "p0", "(Ljava/util/List;)V", "H", "Lcom/heytap/databaseengine/model/OneTimeSport;", "Lcom/heytap/databaseengine/model/TrackMetaData;", "kotlin.jvm.PlatformType", "Lcom/heytap/databaseengine/model/TrackMetaData;", "metaData", "L", "Ljava/util/List;", "list", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepRateCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepRateCard.kt\ncom/heytap/sports/record/details/cards/StepRateCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n1999#2,14:228\n1#3:242\n*S KotlinDebug\n*F\n+ 1 StepRateCard.kt\ncom/heytap/sports/record/details/cards/StepRateCard\n*L\n118#1:228,14\n*E\n"})
/* loaded from: classes7.dex */
public final class f0 extends s implements View.OnClickListener {

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

    /* renamed from: I, reason: from kotlin metadata */
    public final TrackMetaData metaData;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final List<TimeStampedData> list;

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

    public f0(@NotNull OneTimeSport oneTimeSport) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.oneTimeSport = oneTimeSport;
        this.metaData = (TrackMetaData) nk8.a(oneTimeSport.getMetaData(), TrackMetaData.class);
        this.list = new ArrayList();
    }

    public static final Unit A0(f0 f0Var, View view, List list) {
        f0Var.list.clear();
        if (list != null) {
            f0Var.list.addAll(list);
        }
        f0Var.s0(view);
        f0Var.u0();
        return Unit.INSTANCE;
    }

    public static final String q0(HealthLineChart healthLineChart, f0 f0Var, int i, double d) {
        int unit = (int) ((d * healthLineChart.getXAxisTimeUnit().getUnit()) / 60000);
        if (i != 0) {
            return String.valueOf(unit);
        }
        Context mContext = f0Var.getMContext();
        return unit + (mContext != null ? mContext.getString(R$string.sports_minute) : null);
    }

    public static final String r0(int i, double d) {
        return c3d.h((int) d);
    }

    public static final void t0(f0 f0Var, View view) {
        List<com.heytap.health.base.view.recyclercard.a> arrayList;
        i2l.Companion companion = i2l.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String clientDataId = f0Var.oneTimeSport.getClientDataId();
        Context mContext = f0Var.getMContext();
        Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type com.heytap.sports.record.details.RecordDetailsActivity");
        RecyclerCardController cardController = ((RecordDetailsActivity) mContext).getCardController();
        if (cardController == null || (arrayList = cardController.k()) == null) {
            arrayList = new ArrayList<>();
        }
        companion.b(context, clientDataId, RecordCombinedLineChart.KEY_STEP_CADENCE, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    private final void u0() {
        TimeStampedData timeStampedData;
        TextView tvSubLeftItem = getTvSubLeftItem();
        if (tvSubLeftItem != null) {
            tvSubLeftItem.setText(R$string.sports_running_steps_frequency);
        }
        TextView tvSubRightItem = getTvSubRightItem();
        if (tvSubRightItem != null) {
            tvSubRightItem.setText(R$string.sports_running_fast_steps_frequency);
        }
        TextView tvSubLeftItemValue1 = getTvSubLeftItemValue1();
        if (tvSubLeftItemValue1 != null) {
            tvSubLeftItemValue1.setText(R$string.sports_running_steps_fre_unit);
        }
        TextView tvSubRightItemValue1 = getTvSubRightItemValue1();
        if (tvSubRightItemValue1 != null) {
            tvSubRightItemValue1.setText(R$string.sports_running_steps_fre_unit);
        }
        TextView tvSubLeftItemValue = getTvSubLeftItemValue();
        if (tvSubLeftItemValue != null) {
            tvSubLeftItemValue.setText(yyk.i(this.metaData.getAvgStepRate()));
        }
        TimeStampedData timeStampedData2 = new TimeStampedData();
        if (this.list.size() > 1) {
            Iterator it = this.list.iterator();
            if (it.hasNext()) {
                ?? next = it.next();
                if (it.hasNext()) {
                    float y = ((TimeStampedData) next).getY();
                    do {
                        Object next2 = it.next();
                        float y2 = ((TimeStampedData) next2).getY();
                        next = next;
                        if (Float.compare(y, y2) < 0) {
                            next = next2;
                            y = y2;
                        }
                    } while (it.hasNext());
                }
                timeStampedData = next;
            } else {
                timeStampedData = null;
            }
            TimeStampedData timeStampedData3 = timeStampedData;
            if (timeStampedData3 != null) {
                timeStampedData2 = timeStampedData3;
            }
        } else if (this.list.size() == 1) {
            timeStampedData2 = this.list.get(0);
        }
        TextView tvSubRightItemValue = getTvSubRightItemValue();
        if (tvSubRightItemValue != null) {
            tvSubRightItemValue.setText(yyk.i((int) timeStampedData2.getY()));
        }
    }

    public static final void w0(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public static final void x0(DialogInterface dialogInterface, int i) {
        u1.c().a("/settings/SportPermissionActivity").navigation();
        dialogInterface.dismiss();
    }

    public static final void y0(View view) {
        pqc.a().a("moduleid", 13).c("position1", 1);
        u1.c().a("/sports/RecordDetailInstructionActivity").withString("type", "step_rate").navigation();
    }

    @Override // com.heytap.sports.record.details.cards.s
    public float I(float value) {
        ImageView ivTitleInfo = getIvTitleInfo();
        if (ivTitleInfo != null && ivTitleInfo.getVisibility() == 8 && value > 300.0f) {
            ImageView ivTitleInfo2 = getIvTitleInfo();
            if (ivTitleInfo2 != null) {
                ivTitleInfo2.setVisibility(0);
            }
            ImageView ivTitleInfo3 = getIvTitleInfo();
            if (ivTitleInfo3 != null) {
                ivTitleInfo3.setOnClickListener(this);
            }
        }
        return Math.min(Math.max(value, 0.0f), 300.0f);
    }

    @Override // com.heytap.sports.record.details.cards.s
    public void T(@Nullable Context context) {
        super.T(context);
        final HealthLineChart mHealthLineChart = getMHealthLineChart();
        if (mHealthLineChart != null) {
            mHealthLineChart.setLineWidth(2.0f);
            mHealthLineChart.setXAxisMinimum(0.0f);
            mHealthLineChart.setXAxisTimeUnit(TimeUnit.SECOND);
            mHealthLineChart.setFillDrawable(ContextCompat.getDrawable(mHealthLineChart.getContext(), R$drawable.sports_health_step_rate_fill));
            mHealthLineChart.setLineColor(ContextCompat.getColor(mHealthLineChart.getContext(), R$color.sports_health_charts_light_green));
            mHealthLineChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.kdl
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.f0.r0(i, d);
                }
            });
            mHealthLineChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.ldl
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.f0.q0(mHealthLineChart, this, i, d);
                }
            });
        }
    }

    @Override // com.heytap.sports.record.details.cards.s
    public void Z(@Nullable HealthLineChart healthLineChart, float value) {
        super.Z(healthLineChart, value);
        if (healthLineChart != null) {
            healthLineChart.setYAxisLabelCount(2);
        }
        if (value > 200.0f) {
            if (healthLineChart != null) {
                healthLineChart.setYAxisMaximum(300.0f);
            }
        } else if (value > 150.0f) {
            if (healthLineChart != null) {
                healthLineChart.setYAxisMaximum(200.0f);
            }
        } else if (healthLineChart != null) {
            healthLineChart.setYAxisMaximum(150.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.s, com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable final View cardView) {
        SportChartDataViewModel viewModel;
        LiveData<List<TimeStampedData>> liveDataE0;
        super.k(context, cardView);
        Context mContext = getMContext();
        e0(String.valueOf(mContext != null ? mContext.getString(R$string.sports_record_step_rate_card_title) : null));
        ImageView ivTitleInfo = getIvTitleInfo();
        if (ivTitleInfo != null) {
            ivTitleInfo.setVisibility(0);
            ivTitleInfo.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hdl
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.heytap.sports.record.details.cards.f0.y0(view);
                }
            });
        }
        g0(this.oneTimeSport.getClientDataId(), RecordCombinedLineChart.KEY_STEP_CADENCE);
        d0(true);
        T(context);
        f2b.o("StepRateCard", "time : " + (this.oneTimeSport.getTimestamp() - this.oneTimeSport.getStartTimestamp()));
        if (this.oneTimeSport.getVersion() <= 1 || this.metaData.getAvgStepRate() <= 0) {
            if (cardView != null) {
                cardView.setVisibility(8);
            }
        } else {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
            if (lifecycleOwner == null || (viewModel = getViewModel()) == null || (liveDataE0 = viewModel.e0()) == null) {
                return;
            }
            liveDataE0.observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.idl
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return com.heytap.sports.record.details.cards.f0.A0(this.i, cardView, (List) obj);
                }
            }));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        pqc.a().a("moduleid", 13).c("position1", 1);
        if (getMContext() != null) {
            Context mContext = getMContext();
            Intrinsics.checkNotNull(mContext);
            new AlertDismissDialog.Builder(mContext).setTitle(R$string.sports_background_step_rate_notice).setMessage(R$string.sports_background_step_rate_notice_content).setNegativeButton(com.heytap.health.base.R$string.lib_base_not_yet, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.fdl
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    com.heytap.sports.record.details.cards.f0.w0(dialogInterface, i);
                }
            }).setPositiveButton(com.heytap.health.base.R$string.lib_base_setting, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.gdl
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    com.heytap.sports.record.details.cards.f0.x0(dialogInterface, i);
                }
            }).create().show();
        }
    }

    public final void p0(List<TimeStampedData> dataList) {
        if (dataList.get(0).getTimestamp() == 0) {
            return;
        }
        TimeStampedData timeStampedData = dataList.get(0);
        if (timeStampedData.getTimestamp() < 60000) {
            return;
        }
        dataList.add(0, new TimeStampedData(timeStampedData.getTimestamp() - 60000, timeStampedData.getY()));
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<ChartUiKey> q() {
        return CollectionsKt.listOf(ChartUiKey.DILUTION_FREQUENCY);
    }

    public final void s0(View cardView) {
        if (this.list.isEmpty()) {
            if (cardView != null) {
                cardView.setVisibility(8);
                return;
            }
            return;
        }
        f2b.o("StepRateCard", "dataList.size = " + this.list.size());
        if (this.oneTimeSport.getDeviceType() != null && this.oneTimeSport.getDeviceType().equals("Phone")) {
            p0(this.list);
        }
        TrackMetaData trackMetaData = this.metaData;
        long totalTime = trackMetaData != null ? trackMetaData.getTotalTime() : 120000L;
        if (((TimeStampedData) CollectionsKt.last((List) this.list)).getTimestamp() > totalTime) {
            totalTime = ((TimeStampedData) CollectionsKt.last((List) this.list)).getTimestamp();
        }
        List<TimeStampedData> list = this.list;
        String deviceType = this.oneTimeSport.getDeviceType();
        Intrinsics.checkNotNullExpressionValue(deviceType, "getDeviceType(...)");
        b0(list, totalTime, deviceType);
        HealthLineChart mHealthLineChart = getMHealthLineChart();
        if (mHealthLineChart != null) {
            mHealthLineChart.setMarkedValues(null);
        }
        HealthLineChart mHealthLineChart2 = getMHealthLineChart();
        if (mHealthLineChart2 != null) {
            SportCardComposeKt.B0(mHealthLineChart2, Float.valueOf(this.metaData.getAvgStepRate()));
        }
        HealthLineChart mHealthLineChart3 = getMHealthLineChart();
        if (mHealthLineChart3 != null) {
            mHealthLineChart3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jdl
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.heytap.sports.record.details.cards.f0.t0(this.i, view);
                }
            });
        }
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
        String strJ = w0h.j(R$string.sports_running_fast_steps_frequency);
        String strJ2 = w0h.j(R$string.sports_running_steps_fre_unit);
        Intrinsics.checkNotNull(string);
        return CollectionsKt.listOf(new DataType(strJ, false, false, strJ2, string, 6, null));
    }
}
