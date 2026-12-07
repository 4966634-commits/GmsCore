package com.heytap.health.insight.newChart;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.customChart.WeekHorizonChart;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.insight.Bar;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.HorizonChartBean;
import com.heytap.health.insight.InsightNetViewHolder;
import com.heytap.health.insight.newChart.HorizonViewHolder;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 32\u00020\u0001:\u00014B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010!R\u001b\u0010%\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0015\u001a\u0004\b$\u0010!R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0015\u001a\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/heytap/health/insight/newChart/HorizonViewHolder;", "Lcom/heytap/health/insight/InsightNetViewHolder;", "Landroid/view/View;", "itemView", "Landroidx/lifecycle/MutableLiveData;", "updateLiveData", "<init>", "(Landroid/view/View;Landroidx/lifecycle/MutableLiveData;)V", "", "B0", "()V", "Lcom/heytap/health/health/insight/DevSignsData;", "devSignsData", "g0", "(Lcom/heytap/health/health/insight/DevSignsData;)V", "Lcom/heytap/health/health/insight/HorizonChartBean;", "chartData", "C0", "(Lcom/heytap/health/health/insight/HorizonChartBean;)V", "Landroid/widget/FrameLayout;", CmcdData.STREAMING_FORMAT_SS, "Lkotlin/Lazy;", "x0", "()Landroid/widget/FrameLayout;", "chartLayout", "Lcom/heytap/health/core/widget/charts/customChart/WeekHorizonChart;", "t", "w0", "()Lcom/heytap/health/core/widget/charts/customChart/WeekHorizonChart;", "chart", "Landroid/widget/TextView;", "u", "A0", "()Landroid/widget/TextView;", "dataTitle", "v", "y0", "dataDesc", "Landroid/widget/ImageView;", "w", "z0", "()Landroid/widget/ImageView;", "dataImg", "Lcom/heytap/health/insight/newChart/InsightChartHelper;", "x", "Lcom/heytap/health/insight/newChart/InsightChartHelper;", "chartHelper", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "y", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHorizonViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HorizonViewHolder.kt\ncom/heytap/health/insight/newChart/HorizonViewHolder\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,107:1\n46#2,4:108\n1#3:112\n1563#4:113\n1634#4,3:114\n1563#4:117\n1634#4,3:118\n1563#4:121\n1634#4,3:122\n1563#4:125\n1634#4,3:126\n1563#4:129\n1634#4,3:130\n230#4,2:133\n*S KotlinDebug\n*F\n+ 1 HorizonViewHolder.kt\ncom/heytap/health/insight/newChart/HorizonViewHolder\n*L\n60#1:108,4\n94#1:113\n94#1:114,3\n95#1:117\n95#1:118,3\n96#1:121\n96#1:122,3\n97#1:125\n97#1:126,3\n98#1:129\n98#1:130,3\n101#1:133,2\n*E\n"})
/* loaded from: classes10.dex */
public final class HorizonViewHolder extends InsightNetViewHolder {

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy chartLayout;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy chart;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy dataTitle;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy dataDesc;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Lazy dataImg;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final InsightChartHelper chartHelper;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final CoroutineExceptionHandler exceptionHandler;
    public static final int A = 8;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 HorizonViewHolder.kt\ncom/heytap/health/insight/newChart/HorizonViewHolder\n*L\n1#1,48:1\n61#2,3:49\n*E\n"})
    public static final class b extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public b(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("InsightHorizonViewHolder", "error:" + exception.getMessage());
            f2b.c("InsightHorizonViewHolder", "stack:" + ExceptionsKt.stackTraceToString(exception));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonViewHolder(@NotNull final View itemView, @NotNull MutableLiveData<InsightNetViewHolder> updateLiveData) {
        super(itemView, updateLiveData);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(updateLiveData, "updateLiveData");
        this.chartLayout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ih9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HorizonViewHolder.r0(itemView);
            }
        });
        this.chart = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jh9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HorizonViewHolder.s0(itemView);
            }
        });
        this.dataTitle = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.kh9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HorizonViewHolder.v0(itemView);
            }
        });
        this.dataDesc = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lh9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HorizonViewHolder.t0(itemView);
            }
        });
        this.dataImg = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mh9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HorizonViewHolder.u0(itemView);
            }
        });
        this.chartHelper = new InsightChartHelper();
        this.exceptionHandler = new b(CoroutineExceptionHandler.INSTANCE);
    }

    private final TextView A0() {
        Object value = this.dataTitle.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B0() {
        x0().removeAllViews();
        x0().addView(w0(), new LinearLayout.LayoutParams(-1, -1));
    }

    public static final String D0(HorizonChartBean horizonChartBean, float f) {
        List<Bar> bars = horizonChartBean.getBars();
        Intrinsics.checkNotNull(bars);
        for (Bar bar : bars) {
            if (bar.getValue() == f) {
                return bar.getRightDesc();
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final FrameLayout r0(View view) {
        return (FrameLayout) view.findViewById(R$id.chart);
    }

    public static final WeekHorizonChart s0(View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new WeekHorizonChart(context, null, 2, null);
    }

    public static final TextView t0(View view) {
        return (TextView) view.findViewById(R$id.leftAxisData);
    }

    public static final ImageView u0(View view) {
        return (ImageView) view.findViewById(R$id.data_tag);
    }

    public static final TextView v0(View view) {
        return (TextView) view.findViewById(R$id.leftAxisDesc);
    }

    private final TextView y0() {
        Object value = this.dataDesc.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final ImageView z0() {
        Object value = this.dataImg.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final void C0(final HorizonChartBean chartData) {
        f2b.o("InsightHorizonViewHolder", "setChartData:" + chartData);
        A0().setText(chartData.getTopDesc());
        y0().setText(chartData.getDataDesc());
        Drawable drawableC = this.chartHelper.c(chartData.getTrend());
        if (drawableC != null) {
            z0().setImageDrawable(drawableC);
        }
        List<Bar> bars = chartData.getBars();
        Intrinsics.checkNotNull(bars);
        List<Bar> list = bars;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(((Bar) it.next()).getValue()));
        }
        List<Bar> bars2 = chartData.getBars();
        Intrinsics.checkNotNull(bars2);
        List<Bar> list2 = bars2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf((int) ((Bar) it2.next()).getBarColor()));
        }
        List<Bar> bars3 = chartData.getBars();
        Intrinsics.checkNotNull(bars3);
        List<Bar> list3 = bars3;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((Bar) it3.next()).getTopDesc());
        }
        List<Bar> bars4 = chartData.getBars();
        Intrinsics.checkNotNull(bars4);
        List<Bar> list4 = bars4;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator<T> it4 = list4.iterator();
        while (it4.hasNext()) {
            arrayList4.add(Integer.valueOf((int) ((Bar) it4.next()).getTopDescColor()));
        }
        List<Bar> bars5 = chartData.getBars();
        Intrinsics.checkNotNull(bars5);
        List<Bar> list5 = bars5;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
        Iterator<T> it5 = list5.iterator();
        while (it5.hasNext()) {
            arrayList5.add(Integer.valueOf((int) ((Bar) it5.next()).getRightDescColor()));
        }
        WeekHorizonChart.HorizonData horizonData = new WeekHorizonChart.HorizonData(arrayList, arrayList2, arrayList3, arrayList4, arrayList5, true, new Function1() { // from class: com.oplus.aiunit.vision.hh9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HorizonViewHolder.D0(chartData, ((Float) obj).floatValue());
            }
        });
        w0().setPhaseX(1.0f);
        w0().refreshData(horizonData);
    }

    @Override // com.heytap.health.insight.InsightNetViewHolder
    public void g0(@NotNull DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        f2b.c("InsightHorizonViewHolder", "bindData:" + devSignsData);
        Z().setText(devSignsData.getAppTitle());
        U().setText(devSignsData.getAppContent());
        b0(devSignsData.getCode());
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), this.exceptionHandler, null, new HorizonViewHolder$renderData$1(this, devSignsData, null), 2, null);
    }

    public final WeekHorizonChart w0() {
        return (WeekHorizonChart) this.chart.getValue();
    }

    public final FrameLayout x0() {
        Object value = this.chartLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }
}
