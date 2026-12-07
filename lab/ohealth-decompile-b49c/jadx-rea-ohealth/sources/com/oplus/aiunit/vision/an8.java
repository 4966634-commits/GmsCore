package com.oplus.aiunit.vision;

import android.content.Context;
import android.support.v4.app.ActivityOptionsCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.hrv.bean.StressDayBean;
import com.heytap.health.hrv.constant.HrvConstant;
import com.heytap.health.hrv.constant.HrvStatusType;
import com.heytap.health.hrv.ui.chart.BaseChart;
import com.heytap.health.hrv.viewmodel.StressDataChartVM;
import com.heytap.health.main.card.common.HealthCommonCardView;
import com.oplus.aiunit.vision.at;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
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
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001;B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ-\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\nJ+\u0010\u001d\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0014¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/oplus/aiunit/vision/an8;", "Lcom/oplus/aiunit/vision/gt8;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;", "adapter", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;)V", "", UserInfo.SEX_OTHER, "()V", "H", "", "minTime", "maxTime", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "chartList", "M", "(JJLjava/util/List;)V", "Landroid/content/Context;", "context", "v", "(Landroid/content/Context;)V", "q", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "", "position", "n", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroid/content/Context;)V", "", CmcdData.STREAMING_FORMAT_SS, "()Z", "Lcom/heytap/health/homecard/constant/HomeCardDataEnum$DataType;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/homecard/constant/HomeCardDataEnum$DataType;", "Lcom/heytap/health/homecard/constant/HomeCardDataEnum$CardUiMode;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/health/homecard/constant/HomeCardDataEnum$CardUiMode;", DBPhysicalMentalAchievement.LEVEL, "timeStamp", "N", "(IJ)V", "L", "(J)Z", "Landroid/view/View;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/view/View;", "mCommonView", "Lcom/heytap/health/hrv/ui/chart/BaseChart;", "B", "Lcom/heytap/health/hrv/ui/chart/BaseChart;", "mChart", "Lcom/heytap/health/hrv/viewmodel/StressDataChartVM;", "C", "Lcom/heytap/health/hrv/viewmodel/StressDataChartVM;", "mViewModel", "D", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHRVCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HRVCard.kt\ncom/heytap/health/main/card/HRVCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,202:1\n774#2:203\n865#2,2:204\n*S KotlinDebug\n*F\n+ 1 HRVCard.kt\ncom/heytap/health/main/card/HRVCard\n*L\n158#1:203\n158#1:204,2\n*E\n"})
/* loaded from: classes10.dex */
public final class an8 extends gt8 {
    public static final int E = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public View mCommonView;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public BaseChart mChart;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final StressDataChartVM mViewModel;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an8(@NotNull FragmentActivity activity, @Nullable MultiLayoutAdapter multiLayoutAdapter) {
        super(activity, multiLayoutAdapter);
        Intrinsics.checkNotNullParameter(activity, "activity");
        FragmentActivity mActivity = this.k;
        Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
        this.mViewModel = (StressDataChartVM) new ViewModelProvider(mActivity).get(StressDataChartVM.class);
        H();
        O();
    }

    private final void H() {
        this.mViewModel.p().observe(this.k, new b(new Function1() { // from class: com.oplus.aiunit.vision.xm8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return an8.I(this.i, (Long) obj);
            }
        }));
        this.mViewModel.A().observe(this.k, new b(new Function1() { // from class: com.oplus.aiunit.vision.ym8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return an8.J(this.i, (StressDayBean) obj);
            }
        }));
        this.mViewModel.B().observe(this.k, new b(new Function1() { // from class: com.oplus.aiunit.vision.zm8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return an8.K(this.i, (PhysicalMentalStat) obj);
            }
        }));
    }

    public static final Unit I(an8 an8Var, Long l) {
        if ((l != null && l.longValue() == 0) || (l != null && l.longValue() == Long.MIN_VALUE)) {
            an8Var.N(0, 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            TimeStampedData timeStampedData = new TimeStampedData();
            timeStampedData.setTimestamp(System.currentTimeMillis());
            timeStampedData.setY(0.0f);
            timeStampedData.setHeartRateType(HrvStatusType.DEFAULT.getType());
            List<? extends TimeStampedData> listListOf = CollectionsKt.listOf(timeStampedData);
            long jB = wv8.a.b(jCurrentTimeMillis);
            an8Var.M(jB, jB + 86400000, listListOf);
            return Unit.INSTANCE;
        }
        wv8 wv8Var = wv8.a;
        Intrinsics.checkNotNull(l);
        LocalDate localDateI = wv8Var.i(l.longValue());
        LocalDateTime localDateTimeAtStartOfDay = localDateI.atStartOfDay();
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
        long jY = z45.y(localDateTimeAtStartOfDay);
        LocalDateTime localDateTimeAtStartOfDay2 = localDateI.plusDays(1L).atStartOfDay();
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay2, "atStartOfDay(...)");
        long jY2 = z45.y(localDateTimeAtStartOfDay2) - 1;
        StressDataChartVM stressDataChartVM = an8Var.mViewModel;
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        stressDataChartVM.C(ssoid);
        an8Var.mViewModel.y(jY, jY2);
        return Unit.INSTANCE;
    }

    public static final Unit J(an8 an8Var, StressDayBean stressDayBean) {
        if (stressDayBean.getChartDataList().isEmpty()) {
            return Unit.INSTANCE;
        }
        List<TimeStampedData> chartDataList = stressDayBean.getChartDataList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : chartDataList) {
            if (((TimeStampedData) obj).getHeartRateType() != 0) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty() && an8Var.L(((TimeStampedData) CollectionsKt.last((List) arrayList)).getTimestamp())) {
            an8Var.N(((TimeStampedData) CollectionsKt.last((List) arrayList)).getHeartRateType(), ((TimeStampedData) CollectionsKt.last((List) arrayList)).getTimestamp());
        }
        an8Var.M(stressDayBean.getCurMinTime(), stressDayBean.getCurMaxTime(), stressDayBean.getChartDataList());
        return Unit.INSTANCE;
    }

    public static final Unit K(an8 an8Var, PhysicalMentalStat physicalMentalStat) {
        long jA = h55.a(physicalMentalStat.getDate());
        if (!an8Var.L(jA)) {
            an8Var.N(physicalMentalStat.getStressState(), jA);
        }
        BaseChart baseChart = an8Var.mChart;
        if (baseChart != null) {
            baseChart.setBaseLines(HrvConstant.a.a());
        }
        return Unit.INSTANCE;
    }

    private final void M(long minTime, long maxTime, List<? extends TimeStampedData> chartList) {
        BaseChart baseChart = this.mChart;
        if (baseChart == null) {
            return;
        }
        baseChart.setTimeXAxisMinimum(minTime);
        baseChart.setTimeXAxisMaximum(maxTime);
        baseChart.customOffsetsEnabled(true);
        baseChart.setOffsets(1.0f, 1.0f, 1.0f, 1.0f);
        baseChart.setEntryData(chartList);
    }

    private final void O() {
        this.mViewModel.o();
    }

    public final boolean L(long timeStamp) {
        LocalDateTime localDateTimeAtStartOfDay = LocalDate.now().atStartOfDay();
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
        return timeStamp >= z45.y(localDateTimeAtStartOfDay);
    }

    public final void N(int level, long timeStamp) {
        View view = this.mCommonView;
        if (this.p == null || view == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(com.heytap.health.health.impl.R$id.tv_target_value);
        TextView textView2 = (TextView) view.findViewById(com.heytap.health.health.impl.R$id.tv_time);
        if (timeStamp == 0) {
            textView.setText(this.j.getString(com.heytap.health.health_base.R$string.health_base_no_data));
            textView2.setText("");
        } else if (L(timeStamp)) {
            textView.setText(uk9.a(level));
            textView2.setText(level != 0 ? op9.d(timeStamp, "HH:mm") : "");
        } else {
            textView.setText(uk9.a(level));
            wv8 wv8Var = wv8.a;
            textView2.setText(level != 0 ? wv8Var.m(System.currentTimeMillis(), timeStamp) == 1 ? view.getContext().getString(com.heytap.health.health.impl.R$string.health_yesterday) : wv8Var.u(System.currentTimeMillis()) == wv8Var.u(timeStamp) ? op9.d(timeStamp, "MMMd") : op9.d(timeStamp, "yyyMMMd") : "");
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    @NotNull
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.HRV;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    @NotNull
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(@Nullable RecyclerView.ViewHolder holder, int position, @Nullable Context context) {
        super.n(holder, position, context);
        HealthCommonCardView healthCommonCardView = this.p;
        Intrinsics.checkNotNull(context);
        healthCommonCardView.setDataModel(context.getString(com.heytap.health.hrv.R$string.health_hrv_title));
        this.p.setTitleIcon(com.heytap.health.hrv.R$drawable.health_hrv_card_icon);
        if (this.mCommonView == null) {
            this.mCommonView = LayoutInflater.from(context).inflate(com.heytap.health.hrv.R$layout.health_hrv_common_card, (ViewGroup) this.p.getFrameLayout(), false);
        }
        if (this.y != 2) {
            this.p.addView(this.mCommonView);
            this.y = 2;
        }
        if (this.mChart == null) {
            View view = this.mCommonView;
            Intrinsics.checkNotNull(view);
            this.mChart = s55.n(view);
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q */
    public void P() {
        O();
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(@Nullable Context context) {
        at.Companion companion = at.INSTANCE;
        FragmentActivity mActivity = this.k;
        Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
        HealthCommonCardView healthCommonCardView = this.p;
        Intrinsics.checkNotNullExpressionValue(healthCommonCardView, "healthCommonCardView");
        ActivityOptionsCompat activityOptionsCompatA = companion.a(mActivity, healthCommonCardView);
        u1.c().a("/hrv/StressDetailActivity").withString("CUS_TRANSITION_NAME", this.p.getTransitionName()).withOptionsCompat(ActivityOptionsCompat.fromBundle(activityOptionsCompatA != null ? activityOptionsCompatA.toBundle() : null)).navigation(context);
    }
}
