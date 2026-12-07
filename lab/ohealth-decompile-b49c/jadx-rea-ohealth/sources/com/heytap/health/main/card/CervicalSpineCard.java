package com.heytap.health.main.card;

import android.content.Context;
import android.content.Intent;
import android.text.Spannable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.cervical_vertebra.R$string;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.cervical_vertebra.bean.CSStatData;
import com.heytap.health.cervical_vertebra.repository.CSRepository;
import com.heytap.health.cervical_vertebra.ui.CervicalSpineActivity;
import com.heytap.health.cervical_vertebra.view.CSBarChart;
import com.heytap.health.cervical_vertebra.viewmodel.CSStoreViewModel;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.attr.HomeCardBarChartAttr;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.health.impl.R$drawable;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$layout;
import com.heytap.health.health.storemodel.DataModel;
import com.heytap.health.health_base.R$color;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.main.card.CervicalSpineCard;
import com.heytap.health.main.card.common.HealthCommonCardView;
import com.oplus.aiunit.vision.at;
import com.oplus.aiunit.vision.ej2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g9e;
import com.oplus.aiunit.vision.gt8;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.u45;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xfl;
import com.oplus.aiunit.vision.yfl;
import com.platform.account.webview.constant.Constants;
import java.time.LocalDateTime;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 f2\u00020\u0001:\u0001gB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u00142\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u0018H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0014H\u0016¢\u0006\u0004\b*\u0010\u0016J\u0019\u0010-\u001a\u00020\u00142\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0014¢\u0006\u0004\b3\u00104J+\u00109\u001a\u00020\u00142\b\u00106\u001a\u0004\u0018\u0001052\u0006\u00108\u001a\u0002072\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u000eH\u0014¢\u0006\u0004\b;\u0010)R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010F\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0018\u0010T\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001e\u0010W\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010]\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\u001b\u0010`\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010Z\u001a\u0004\b_\u0010\u0013R\u0016\u0010c\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010e\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010b¨\u0006h"}, d2 = {"Lcom/heytap/health/main/card/CervicalSpineCard;", "Lcom/oplus/aiunit/vision/gt8;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;", "adapter", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/heytap/health/base/view/adapter/MultiLayoutAdapter;)V", "", "text", "", ExifInterface.LONGITUDE_WEST, "(Ljava/lang/String;)Ljava/lang/CharSequence;", "str", "", "c0", "(Ljava/lang/String;)Z", "Lcom/oplus/aiunit/vision/xfl;", "a0", "()Lcom/oplus/aiunit/vision/xfl;", "", ExifInterface.GPS_DIRECTION_TRUE, "()V", "Z", "", "Lcom/heytap/health/cervical_vertebra/bean/CSData;", "csData", "f0", "(Ljava/util/List;)V", "Lcom/heytap/health/cervical_vertebra/view/CSBarChart;", "chart", "h0", "(Lcom/heytap/health/cervical_vertebra/view/CSBarChart;)V", "Lcom/heytap/health/core/widget/charts/HealthBarChart;", "", "Y", "(Lcom/heytap/health/core/widget/charts/HealthBarChart;)F", "Lcom/github/mikephil/charting/data/BarEntry;", "U", "()Ljava/util/List;", "b0", "()Z", "q", "Landroid/content/Context;", "context", "v", "(Landroid/content/Context;)V", "Lcom/heytap/health/homecard/constant/HomeCardDataEnum$DataType;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/homecard/constant/HomeCardDataEnum$DataType;", "Lcom/heytap/health/homecard/constant/HomeCardDataEnum$CardUiMode;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/health/homecard/constant/HomeCardDataEnum$CardUiMode;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "", "position", "n", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroid/content/Context;)V", CmcdData.STREAMING_FORMAT_SS, "Landroid/view/ViewGroup;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/view/ViewGroup;", "mGuideView", "Landroid/view/View;", "B", "Landroid/view/View;", "mCommonView", "C", "Lcom/heytap/health/cervical_vertebra/view/CSBarChart;", "barChart", "", "D", "Ljava/lang/Long;", "lastFetchDataTime", "Landroid/widget/TextView;", ExifInterface.LONGITUDE_EAST, "Landroid/widget/TextView;", "recordTime", UserInfo.SEX_FEMALE, "recordMsg", "Lcom/heytap/health/cervical_vertebra/bean/CSStatData;", "G", "Lcom/heytap/health/cervical_vertebra/bean/CSStatData;", "stat", "H", "Ljava/util/List;", "detail", "Lcom/heytap/health/cervical_vertebra/repository/CSRepository;", "I", "Lkotlin/Lazy;", "X", "()Lcom/heytap/health/cervical_vertebra/repository/CSRepository;", "repository", "L", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "mStoreRealize", "M", "J", "mStartTime", "Q", "mEndTime", "R", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCervicalSpineCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CervicalSpineCard.kt\ncom/heytap/health/main/card/CervicalSpineCard\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,289:1\n1088#2,2:290\n*S KotlinDebug\n*F\n+ 1 CervicalSpineCard.kt\ncom/heytap/health/main/card/CervicalSpineCard\n*L\n177#1:290,2\n*E\n"})
/* loaded from: classes10.dex */
public final class CervicalSpineCard extends gt8 {
    public static final int W = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public ViewGroup mGuideView;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public View mCommonView;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public CSBarChart barChart;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public Long lastFetchDataTime;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public TextView recordTime;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public TextView recordMsg;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public CSStatData stat;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public List<CSData> detail;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final Lazy repository;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final Lazy mStoreRealize;

    /* renamed from: M, reason: from kotlin metadata */
    public long mStartTime;

    /* renamed from: Q, reason: from kotlin metadata */
    public long mEndTime;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/main/card/CervicalSpineCard$b", "Lcom/oplus/aiunit/vision/xfl;", "Lcom/oplus/aiunit/vision/yfl;", "resultBean", "", "b", "(Lcom/oplus/aiunit/vision/yfl;)V", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends xfl {
        public b(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(yfl resultBean) {
            Intrinsics.checkNotNullParameter(resultBean, "resultBean");
            u45.Companion companion = u45.INSTANCE;
            LocalDateTime localDateTimeA = companion.A(this.c);
            Long l = CervicalSpineCard.this.lastFetchDataTime;
            f2b.o("CervicalSpineCard", "prepareFetchData:" + localDateTimeA + ", cardLastDataTime:" + (l != null ? companion.A(l.longValue()) : null));
            if (d(this.c)) {
                CervicalSpineCard.this.r();
                return;
            }
            CervicalSpineCard.this.lastFetchDataTime = Long.valueOf(this.c);
            CervicalSpineCard.this.mStartTime = companion.d(this.c);
            CervicalSpineCard.this.mEndTime = companion.c(this.c);
            CervicalSpineCard.this.T();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CervicalSpineCard(@NotNull FragmentActivity activity, @Nullable MultiLayoutAdapter multiLayoutAdapter) {
        super(activity, multiLayoutAdapter);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.repository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.m23
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CervicalSpineCard.g0();
            }
        });
        this.mStoreRealize = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.n23
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CervicalSpineCard.d0(this.i);
            }
        });
        V().f(CSStoreViewModel.class);
        this.mStartTime = System.currentTimeMillis();
        this.mEndTime = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T() {
        u45.Companion companion = u45.INSTANCE;
        f2b.o("CervicalSpineCard", "fetchData:" + companion.A(this.mStartTime) + ",endTime:" + companion.A(this.mEndTime));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new CervicalSpineCard$fetchData$1(this, null), 3, null);
    }

    private final xfl V() {
        return (xfl) this.mStoreRealize.getValue();
    }

    private final CharSequence W(String text) {
        if (!c0(text)) {
            return text;
        }
        Spannable spannableA = new g9e.a(this.j, text).i(w0h.e(R$color.health_base_D9000000)).j(2).k(oth.n(this.j, 14.0f)).l(oth.n(this.j, 26.0f)).h().a();
        Intrinsics.checkNotNullExpressionValue(spannableA, "getText(...)");
        return spannableA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CSRepository X() {
        return (CSRepository) this.repository.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final float Y(HealthBarChart chart) {
        if (chart.getYMax() <= 0.0f) {
            return 1.0f;
        }
        return ((IBarDataSet) ((BarData) chart.getData()).getDataSetByIndex(0)).getEntryCount() == 1 ? chart.getYMax() / 0.7f : chart.getYMax();
    }

    private final void Z() {
        CSBarChart cSBarChart = this.barChart;
        if (cSBarChart != null) {
            new HomeCardBarChartAttr().applyCommonAttr(cSBarChart);
            cSBarChart.customOffsetsEnabled(true);
            cSBarChart.setTouchEnabled(false);
            cSBarChart.setOffsets(1.0f, 1.0f, 1.0f, 1.0f);
            cSBarChart.setCSEntryData(U());
            h0(cSBarChart);
        }
    }

    private final xfl a0() {
        f2b.c("CervicalSpineCard", "initStoreModel");
        xfl xflVarK = new b(this.k).k(DataModel.LAST);
        f2b.c("CervicalSpineCard", "initStoreModel fetchLastDataTime");
        xflVarK.f(CSStoreViewModel.class);
        Intrinsics.checkNotNullExpressionValue(xflVarK, "apply(...)");
        return xflVarK;
    }

    private final boolean b0() {
        f2b.o("CervicalSpineCard", "isEmpty : " + this.lastFetchDataTime);
        Long l = this.lastFetchDataTime;
        if (l != null) {
            return l != null && l.longValue() == Long.MIN_VALUE;
        }
        return true;
    }

    public static final xfl d0(CervicalSpineCard cervicalSpineCard) {
        return cervicalSpineCard.a0();
    }

    public static final CSRepository g0() {
        return new CSRepository();
    }

    public final List<BarEntry> U() {
        return CollectionsKt.listOf(new BarEntry(0.0f, new float[]{0.0f, 0.0f, 0.0f}));
    }

    public final boolean c0(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ('0' <= cCharAt && cCharAt < ':') {
                return true;
            }
        }
        return false;
    }

    public final void f0(List<CSData> csData) {
        f2b.o("CervicalSpineCard", "refreshBarChart dataSize:" + (csData != null ? Integer.valueOf(csData.size()) : null));
        CSBarChart cSBarChart = this.barChart;
        if (cSBarChart != null) {
            if (csData == null || csData.isEmpty()) {
                cSBarChart.setCSEntryData(U());
                return;
            }
            cSBarChart.setXAxisTimeUnit(TimeUnit.HOUR);
            cSBarChart.setXStart(cSBarChart.getXAxisTimeUnit().timeStampToUnitDouble(((CSData) CollectionsKt.first((List) csData)).getDate()));
            cSBarChart.setChartOriData(csData);
            cSBarChart.setYAxisMaximum(Y(cSBarChart));
            h0(cSBarChart);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0(CSBarChart chart) {
        if (chart.getData() != 0) {
            T dataSetByIndex = ((BarData) chart.getData()).getDataSetByIndex(0);
            Intrinsics.checkNotNull(dataSetByIndex, "null cannot be cast to non-null type com.github.mikephil.charting.data.BarDataSet");
            ((BarDataSet) dataSetByIndex).setBarShadowColor(ml0.o(this.j) ? chart.getContext().getColor(com.heytap.health.health.impl.R$color.health_1AFFFFFF) : chart.getContext().getColor(com.heytap.health.health.impl.R$color.health_0F000000));
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    @NotNull
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.CERVICAL_SPINE;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    @NotNull
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.CARD_HALF_LINE_FOLLOWED;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void n(@Nullable RecyclerView.ViewHolder holder, int position, @Nullable Context context) {
        String string;
        String string2;
        f2b.o("CervicalSpineCard", "onCommonBindViewHolder, isEmpty:" + b0());
        super.n(holder, position, context);
        this.p.setTitleIcon(R$drawable.health_icon_cervical_spine);
        if (b0()) {
            HealthCommonCardView healthCommonCardView = this.p;
            if (context == null || (string = context.getString(R$string.health_cs_title)) == null) {
                string = "";
            }
            if (context == null || (string2 = context.getString(com.heytap.health.health.impl.R$string.health_common_no_data)) == null) {
                string2 = "";
            }
            healthCommonCardView.d(string, string2, "");
            if (this.mGuideView == null) {
                View viewInflate = LayoutInflater.from(context).inflate(R$layout.health_cs_empty_card, (ViewGroup) this.p.getFrameLayout(), false);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup = (ViewGroup) viewInflate;
                this.mGuideView = viewGroup;
                this.barChart = viewGroup != null ? (CSBarChart) viewGroup.findViewById(R$id.cs_bar_chart) : null;
                Z();
            }
            if (this.y != 1) {
                this.p.addView(this.mGuideView);
                this.y = 1;
                return;
            }
            return;
        }
        this.p.setDataModel(context != null ? context.getString(R$string.health_cs_title) : null);
        if (this.mCommonView == null) {
            View viewInflate2 = LayoutInflater.from(context).inflate(R$layout.health_cs_common_card, (ViewGroup) this.p.getFrameLayout(), false);
            this.mCommonView = viewInflate2;
            TextView textView = this.recordMsg;
            if (textView == null) {
                textView = viewInflate2 != null ? (TextView) viewInflate2.findViewById(R$id.cs_msg) : null;
            }
            this.recordMsg = textView;
            TextView textView2 = this.recordTime;
            if (textView2 == null) {
                View view = this.mCommonView;
                textView2 = view != null ? (TextView) view.findViewById(R$id.cs_record_time) : null;
            }
            this.recordTime = textView2;
            View view2 = this.mCommonView;
            this.barChart = view2 != null ? (CSBarChart) view2.findViewById(R$id.cs_bar_chart) : null;
            Z();
            HealthCommonCardView healthCommonCardView2 = this.p;
            TextView textView3 = this.recordTime;
            Long l = this.lastFetchDataTime;
            Intrinsics.checkNotNull(l);
            healthCommonCardView2.g(textView3, l.longValue(), true);
        }
        CSStatData cSStatData = this.stat;
        if (cSStatData != null) {
            TextView textView4 = this.recordMsg;
            if (textView4 != null) {
                Intrinsics.checkNotNull(cSStatData);
                textView4.setText(StringsKt.trim(W(ej2.p(cSStatData))));
            }
            HealthCommonCardView healthCommonCardView3 = this.p;
            TextView textView5 = this.recordTime;
            Long l2 = this.lastFetchDataTime;
            Intrinsics.checkNotNull(l2);
            healthCommonCardView3.g(textView5, l2.longValue(), true);
        }
        f0(this.detail);
        if (this.y != 2) {
            this.p.addView(this.mCommonView);
            this.y = 2;
        }
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    /* renamed from: q */
    public void P() {
        f2b.o("CervicalSpineCard", Constants.JsbConstants.METHOD_REFRESH);
        V().f(CSStoreViewModel.class);
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public boolean s() {
        return false;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(@Nullable Context context) {
        f2b.o("CervicalSpineCard", "rootViewOnClick");
        at.Companion companion = at.INSTANCE;
        FragmentActivity mActivity = this.k;
        Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
        Intent intent = new Intent(this.k, (Class<?>) CervicalSpineActivity.class);
        HealthCommonCardView healthCommonCardView = this.p;
        Intrinsics.checkNotNullExpressionValue(healthCommonCardView, "healthCommonCardView");
        companion.c(mActivity, intent, healthCommonCardView);
    }
}
