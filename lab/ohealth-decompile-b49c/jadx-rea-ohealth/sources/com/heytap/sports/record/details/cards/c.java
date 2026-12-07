package com.heytap.sports.record.details.cards;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.RecordDetailsActivity;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.i2l;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.o56;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.v56;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.yyk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J)\u0010\u0018\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u001bJ\u000f\u0010&\u001a\u00020\nH\u0003¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0015H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001dR\u0016\u00101\u001a\u0004\u0018\u00010.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001e\u00106\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"Lcom/heytap/sports/record/details/cards/c;", "Lcom/heytap/sports/record/details/cards/s;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "q", "()Ljava/util/List;", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "w", "Lcom/heytap/health/core/widget/charts/HealthLineChart;", "healthLineChart", "", "maxValue", "minValue", "a0", "(Lcom/heytap/health/core/widget/charts/HealthLineChart;FF)V", ExifInterface.GPS_DIRECTION_TRUE, "(Landroid/content/Context;)V", "value", "I", "(F)F", "A0", "(Landroid/view/View;)V", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "r0", "(Lcom/heytap/databaseengine/model/RunExtra;)V", "x0", "u0", "()V", "o0", "()F", "H", "Lcom/heytap/databaseengine/model/OneTimeSport;", "", "sportMode", "Lcom/heytap/databaseengine/model/TrackMetaData;", "L", "Lcom/heytap/databaseengine/model/TrackMetaData;", "metaData", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "M", "Ljava/util/List;", "dataList", "Landroidx/appcompat/app/AlertDialog;", "Q", "Landroidx/appcompat/app/AlertDialog;", "mStepDialog", "", "R", "Z", "supportedRelativeHeight", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAltitudeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AltitudeCard.kt\ncom/heytap/sports/record/details/cards/AltitudeCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,258:1\n1#2:259\n1869#3,2:260\n*S KotlinDebug\n*F\n+ 1 AltitudeCard.kt\ncom/heytap/sports/record/details/cards/AltitudeCard\n*L\n178#1:260,2\n*E\n"})
/* loaded from: classes7.dex */
public final class c extends s {

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

    /* renamed from: I, reason: from kotlin metadata */
    public final int sportMode;

    /* renamed from: L, reason: from kotlin metadata */
    @Nullable
    public final TrackMetaData metaData;

    /* renamed from: M, reason: from kotlin metadata */
    @Nullable
    public List<TimeStampedData> dataList;

    /* renamed from: Q, reason: from kotlin metadata */
    @Nullable
    public AlertDialog mStepDialog;

    /* renamed from: R, reason: from kotlin metadata */
    public final boolean supportedRelativeHeight;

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

    public c(@NotNull OneTimeSport oneTimeSport) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.oneTimeSport = oneTimeSport;
        int sportMode = oneTimeSport.getSportMode();
        this.sportMode = sportMode;
        this.metaData = (TrackMetaData) nk8.a(oneTimeSport.getMetaData(), TrackMetaData.class);
        this.supportedRelativeHeight = CollectionsKt.mutableListOf(36, 37, 506).contains(Integer.valueOf(sportMode)) && v56.a.c(oneTimeSport.getDeviceType());
    }

    public static final String p0(int i, double d) {
        return c3d.h((int) (d / 10));
    }

    public static final String q0(HealthLineChart healthLineChart, c cVar, int i, double d) {
        int unit = (int) ((d * healthLineChart.getXAxisTimeUnit().getUnit()) / 60000);
        if (i != 0) {
            return String.valueOf(unit);
        }
        Context mContext = cVar.getMContext();
        return unit + (mContext != null ? mContext.getString(R$string.sports_minute) : null);
    }

    public static final void s0(c cVar, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        cVar.x0(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit t0(c cVar, View view, List list) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(list);
        arrayList.addAll(list);
        cVar.dataList = arrayList;
        if (!(!arrayList.isEmpty()) || cVar.oneTimeSport.getDeviceType() == null) {
            if (view != null) {
                view.setVisibility(8);
            }
            cVar.l(false);
        } else {
            String[] BANDS = o56.m;
            Intrinsics.checkNotNullExpressionValue(BANDS, "BANDS");
            if (!ArraysKt.contains(BANDS, cVar.oneTimeSport.getDeviceType())) {
                String[] PHONE_DEVICE = o56.j;
                Intrinsics.checkNotNullExpressionValue(PHONE_DEVICE, "PHONE_DEVICE");
                if (!ArraysKt.contains(PHONE_DEVICE, cVar.oneTimeSport.getDeviceType())) {
                    List<TimeStampedData> list2 = cVar.dataList;
                    f2b.o("AltitudeCard", "dataList.size = " + (list2 != null ? Integer.valueOf(list2.size()) : null));
                    cVar.u0();
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    cVar.l(true);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final void w0(c cVar, View view) {
        List<com.heytap.health.base.view.recyclercard.a> arrayList;
        i2l.Companion companion = i2l.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String clientDataId = cVar.oneTimeSport.getClientDataId();
        Context mContext = cVar.getMContext();
        Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type com.heytap.sports.record.details.RecordDetailsActivity");
        RecyclerCardController cardController = ((RecordDetailsActivity) mContext).getCardController();
        if (cardController == null || (arrayList = cardController.k()) == null) {
            arrayList = new ArrayList<>();
        }
        companion.b(context, clientDataId, "elevation", arrayList);
    }

    public static final void y0(DialogInterface dialogInterface, int i) {
        dialogInterface.cancel();
    }

    public final void A0(View cardView) {
        Intrinsics.checkNotNull(cardView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) cardView;
        viewGroup.removeAllViews();
        viewGroup.addView(LayoutInflater.from(getMContext()).inflate(R$layout.sports_altitude_data_exception, viewGroup, false));
    }

    @Override // com.heytap.sports.record.details.cards.s
    public float I(float value) {
        if (value < -4220.0f) {
            return -4220.0f;
        }
        if (value > 88480.0f) {
            return 88480.0f;
        }
        return value;
    }

    @Override // com.heytap.sports.record.details.cards.s
    public void T(@Nullable Context context) {
        final HealthLineChart mHealthLineChart = getMHealthLineChart();
        if (mHealthLineChart != null) {
            mHealthLineChart.setLineWidth(2.0f);
        }
        if (context != null) {
            if (mHealthLineChart != null) {
                mHealthLineChart.setFillDrawable(ContextCompat.getDrawable(context, R$drawable.sports_health_charts_blue_fill));
            }
            if (mHealthLineChart != null) {
                mHealthLineChart.setLineColor(ContextCompat.getColor(context, R$color.sports_health_charts_blue));
            }
        }
        if (mHealthLineChart != null) {
            mHealthLineChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.l90
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.c.p0(i, d);
                }
            });
        }
        if (mHealthLineChart != null) {
            mHealthLineChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.m90
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.details.cards.c.q0(mHealthLineChart, this, i, d);
                }
            });
        }
    }

    @Override // com.heytap.sports.record.details.cards.s
    public void a0(@Nullable HealthLineChart healthLineChart, float maxValue, float minValue) {
        TextView tvSubRightItemValue;
        if (!this.supportedRelativeHeight && (tvSubRightItemValue = getTvSubRightItemValue()) != null) {
            tvSubRightItemValue.setText(c3d.h((int) Math.floor(maxValue / 10)));
        }
        float f = (((int) maxValue) / 100) * 100.0f;
        if (f != maxValue && maxValue > 0.0f) {
            f += 100.0f;
        }
        float f2 = (((int) minValue) / 100) * 100.0f;
        if (f2 != minValue && minValue < 0.0f) {
            f2 -= 100.0f;
        }
        if (maxValue - minValue <= 300.0f) {
            float f3 = 200;
            f += f3;
            f2 -= f3;
        }
        if (healthLineChart != null) {
            healthLineChart.setYAxisMinimum(f2);
        }
        if (healthLineChart != null) {
            healthLineChart.setYAxisMaximum(f);
        }
        if (healthLineChart != null) {
            healthLineChart.setYAxisLabelCount(2);
        }
        if (healthLineChart != null) {
            healthLineChart.setShowYAxisStartLine(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.s, com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable final View cardView) throws NumberFormatException {
        SportChartDataViewModel viewModel;
        LiveData<List<TimeStampedData>> liveDataF;
        String runExtra;
        SportChartDataViewModel viewModel2;
        String string;
        super.k(context, cardView);
        Context mContext = getMContext();
        if (mContext != null && (string = mContext.getString(R$string.sports_health_record_altitude)) != null) {
            e0(string);
        }
        ImageView ivTitleInfo = getIvTitleInfo();
        if (ivTitleInfo != null) {
            ivTitleInfo.setVisibility(0);
        }
        g0(this.oneTimeSport.getClientDataId(), "elevation");
        ImageView ivTitleInfo2 = getIvTitleInfo();
        if (ivTitleInfo2 != null) {
            ivTitleInfo2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.j90
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.heytap.sports.record.details.cards.c.s0(this.i, view);
                }
            });
        }
        d0(true);
        TrackMetaData trackMetaData = this.metaData;
        RunExtra runExtraY = null;
        if (trackMetaData != null && (runExtra = trackMetaData.getRunExtra()) != null && (viewModel2 = getViewModel()) != null) {
            runExtraY = viewModel2.Y(runExtra);
        }
        if (runExtraY == null || runExtraY.getBarometerStatus() == 1) {
            if (cardView != null) {
                cardView.setVisibility(8);
            }
            l(false);
        } else {
            if (runExtraY.getBarometerStatus() == 2) {
                A0(cardView);
                return;
            }
            r0(runExtraY);
            f0();
            LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
            if (lifecycleOwner == null || (viewModel = getViewModel()) == null || (liveDataF = viewModel.F()) == null) {
                return;
            }
            liveDataF.observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.k90
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return com.heytap.sports.record.details.cards.c.t0(this.i, cardView, (List) obj);
                }
            }));
        }
    }

    public final float o0() {
        String runExtra;
        RunExtra runExtra2;
        TrackMetaData trackMetaData = this.metaData;
        if (trackMetaData == null || (runExtra = trackMetaData.getRunExtra()) == null || (runExtra2 = (RunExtra) nk8.a(runExtra, RunExtra.class)) == null) {
            return 0.0f;
        }
        return runExtra2.getAdh();
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<ChartUiKey> q() {
        return CollectionsKt.listOf(ChartUiKey.DILUTION_ELEVATION);
    }

    public final void r0(RunExtra runExtra) throws NumberFormatException {
        String strValueOf;
        if (this.sportMode == 705) {
            TextView tvSubLeftItem = getTvSubLeftItem();
            if (tvSubLeftItem != null) {
                tvSubLeftItem.setText(R$string.sports_ski_cumulative_decline);
            }
            TextView tvSubLeftItemValue1 = getTvSubLeftItemValue1();
            if (tvSubLeftItemValue1 != null) {
                tvSubLeftItemValue1.setText(cwk.INSTANCE.c());
            }
            strValueOf = yyk.c(fwk.c(Double.valueOf(o0() / 1000.0d)).toString());
        } else {
            TextView tvSubLeftItem2 = getTvSubLeftItem();
            if (tvSubLeftItem2 != null) {
                tvSubLeftItem2.setText(R$string.sports_running_climb);
            }
            TextView tvSubLeftItemValue12 = getTvSubLeftItemValue1();
            if (tvSubLeftItemValue12 != null) {
                tvSubLeftItemValue12.setText(cwk.INSTANCE.d(0));
            }
            TrackMetaData trackMetaData = this.metaData;
            if (trackMetaData != null) {
                int totalClimb = trackMetaData.getTotalClimb();
                if (totalClimb < 0) {
                    totalClimb = 0;
                } else if (totalClimb > 9999) {
                    totalClimb = 9999;
                }
                strValueOf = String.valueOf(fwk.h(totalClimb));
            } else {
                strValueOf = null;
            }
        }
        TextView tvSubLeftItemValue = getTvSubLeftItemValue();
        if (tvSubLeftItemValue != null) {
            tvSubLeftItemValue.setText(strValueOf);
        }
        if (this.supportedRelativeHeight) {
            TextView tvSubRightItem = getTvSubRightItem();
            if (tvSubRightItem != null) {
                tvSubRightItem.setText(R$string.sports_mountain_climbing_cumulative_decline);
            }
            TextView tvSubRightItemValue = getTvSubRightItemValue();
            if (tvSubRightItemValue != null) {
                int iH = fwk.h((runExtra != null ? runExtra.getCumulativeDecline() : 0) / 10);
                tvSubRightItemValue.setText(iH < 0 ? "0" : iH > 9999 ? "9999" : String.valueOf(iH));
            }
        } else {
            TextView tvSubRightItem2 = getTvSubRightItem();
            if (tvSubRightItem2 != null) {
                tvSubRightItem2.setText(R$string.sports_track_record_altitude_best);
            }
            int iH2 = fwk.h(runExtra != null ? runExtra.getElevation() : 0);
            TextView tvSubRightItemValue2 = getTvSubRightItemValue();
            if (tvSubRightItemValue2 != null) {
                tvSubRightItemValue2.setText(String.valueOf(yyk.a(iH2)));
            }
        }
        TextView tvSubRightItemValue1 = getTvSubRightItemValue1();
        if (tvSubRightItemValue1 != null) {
            tvSubRightItemValue1.setText(cwk.INSTANCE.d((runExtra != null ? runExtra.getCumulativeDecline() : 0) / 10));
        }
    }

    @SuppressLint({"StringFormatMatches"})
    public final void u0() {
        List<TimeStampedData> list = this.dataList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((TimeStampedData) it.next()).setY((float) fwk.g(r1.getY()));
            }
        }
        TrackMetaData trackMetaData = this.metaData;
        long totalTime = trackMetaData != null ? trackMetaData.getTotalTime() : 120000L;
        if (this.dataList != null && (!r2.isEmpty())) {
            List<TimeStampedData> list2 = this.dataList;
            Intrinsics.checkNotNull(list2);
            if (((TimeStampedData) CollectionsKt.last((List) list2)).getTimestamp() > totalTime) {
                List<TimeStampedData> list3 = this.dataList;
                Intrinsics.checkNotNull(list3);
                totalTime = ((TimeStampedData) CollectionsKt.last((List) list3)).getTimestamp();
            }
        }
        List<TimeStampedData> list4 = this.dataList;
        String deviceType = this.oneTimeSport.getDeviceType();
        Intrinsics.checkNotNullExpressionValue(deviceType, "getDeviceType(...)");
        b0(list4, totalTime, deviceType);
        HealthLineChart mHealthLineChart = getMHealthLineChart();
        if (mHealthLineChart != null) {
            mHealthLineChart.setMarkedValues(null);
        }
        HealthLineChart mHealthLineChart2 = getMHealthLineChart();
        if (mHealthLineChart2 != null) {
            SportCardComposeKt.C0(mHealthLineChart2, null, 1, null);
        }
        HealthLineChart mHealthLineChart3 = getMHealthLineChart();
        if (mHealthLineChart3 != null) {
            mHealthLineChart3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.o90
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.heytap.sports.record.details.cards.c.w0(this.i, view);
                }
            });
        }
        S();
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<DataType> w() {
        String string;
        CharSequence text;
        if (!this.supportedRelativeHeight) {
            TextView tvSubRightItemValue = getTvSubRightItemValue();
            if ((tvSubRightItemValue != null ? tvSubRightItemValue.getText() : null) != null) {
                String strJ = w0h.j(R$string.sports_track_record_altitude_best);
                String strJ2 = w0h.j(R$string.sports_detail_elevation_chart_Y_description);
                TextView tvSubRightItemValue2 = getTvSubRightItemValue();
                if (tvSubRightItemValue2 == null || (text = tvSubRightItemValue2.getText()) == null || (string = text.toString()) == null) {
                    string = "";
                }
                return CollectionsKt.listOf(new DataType(strJ, false, false, strJ2, string, 6, null));
            }
        }
        return super.w();
    }

    public final void x0(Context context) {
        pqc.a().a("moduleid", 15).c("position1", 1);
        if (this.mStepDialog == null) {
            this.mStepDialog = new COUIAlertDialogBuilder(context).setTitle(R$string.sports_health_record_altitude_explain).setMessage(R$string.sports_health_record_altitude_explain_content).setPositiveButton(R$string.sports_health_record_close, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.n90
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    com.heytap.sports.record.details.cards.c.y0(dialogInterface, i);
                }
            }).create();
        }
        AlertDialog alertDialog = this.mStepDialog;
        if (alertDialog != null) {
            alertDialog.show();
        }
    }
}
