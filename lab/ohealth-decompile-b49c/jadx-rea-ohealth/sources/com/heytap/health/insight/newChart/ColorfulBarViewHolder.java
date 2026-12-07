package com.heytap.health.insight.newChart;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.insight.ColorfulBar;
import com.heytap.health.health.insight.ColorfulChartBean;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.Zone;
import com.heytap.health.insight.InsightNetViewHolder;
import com.heytap.health.insight.newChart.ColorfulBarViewHolder;
import com.heytap.health.sport.view.SportLevelProgressBar;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001?B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!R\u001b\u0010%\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010!R\u001b\u0010(\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b'\u0010\u001cR\u001b\u0010+\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001a\u001a\u0004\b*\u0010!R\u001b\u0010.\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u001a\u001a\u0004\b-\u0010!R\u001b\u00101\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u001a\u001a\u0004\b0\u0010!R\u001b\u00104\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\u001a\u001a\u0004\b3\u0010!R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u001a\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/heytap/health/insight/newChart/ColorfulBarViewHolder;", "Lcom/heytap/health/insight/InsightNetViewHolder;", "Landroid/view/View;", "itemView", "Landroidx/lifecycle/MutableLiveData;", "updateLiveData", "<init>", "(Landroid/view/View;Landroidx/lifecycle/MutableLiveData;)V", "Lcom/heytap/health/health/insight/DevSignsData;", "devSignsData", "", "g0", "(Lcom/heytap/health/health/insight/DevSignsData;)V", "Lcom/heytap/health/health/insight/ColorfulChartBean;", "chartData", "K0", "(Lcom/heytap/health/health/insight/ColorfulChartBean;)V", "L0", "", "Lcom/heytap/health/health/insight/Zone;", "rangeBars", "", "G0", "(Ljava/util/List;)Ljava/util/List;", "Lcom/heytap/health/sport/view/SportLevelProgressBar;", CmcdData.STREAMING_FORMAT_SS, "Lkotlin/Lazy;", "H0", "()Lcom/heytap/health/sport/view/SportLevelProgressBar;", "yesBar", "Landroid/widget/TextView;", "t", "I0", "()Landroid/widget/TextView;", "yesBarDesc", "u", "J0", "yesDesc", "v", "A0", "beforeYesBar", "w", "B0", "beforeYesBarDesc", "x", "C0", "beforeYesDsc", "y", "F0", "dataTitle", "z", "D0", "dataDesc", "Landroid/widget/ImageView;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "E0", "()Landroid/widget/ImageView;", "dataImg", "Lcom/heytap/health/insight/newChart/InsightChartHelper;", "B", "Lcom/heytap/health/insight/newChart/InsightChartHelper;", "chartHelper", "C", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColorfulBarViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorfulBarViewHolder.kt\ncom/heytap/health/insight/newChart/ColorfulBarViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,111:1\n1#2:112\n1563#3:113\n1634#3,3:114\n1563#3:117\n1634#3,3:118\n1869#3,2:121\n*S KotlinDebug\n*F\n+ 1 ColorfulBarViewHolder.kt\ncom/heytap/health/insight/newChart/ColorfulBarViewHolder\n*L\n77#1:113\n77#1:114,3\n78#1:117\n78#1:118,3\n101#1:121,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ColorfulBarViewHolder extends InsightNetViewHolder {
    public static final int D = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Lazy dataImg;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final InsightChartHelper chartHelper;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy yesBar;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy yesBarDesc;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy yesDesc;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy beforeYesBar;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Lazy beforeYesBarDesc;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Lazy beforeYesDsc;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Lazy dataTitle;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Lazy dataDesc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorfulBarViewHolder(@NotNull final View itemView, @NotNull MutableLiveData<InsightNetViewHolder> updateLiveData) {
        super(itemView, updateLiveData);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(updateLiveData, "updateLiveData");
        this.yesBar = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ah3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorfulBarViewHolder.N0(itemView);
            }
        });
        this.yesBarDesc = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bh3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorfulBarViewHolder.M0(itemView);
            }
        });
        this.yesDesc = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ch3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorfulBarViewHolder.O0(itemView);
            }
        });
        this.beforeYesBar = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dh3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorfulBarViewHolder.v0(itemView);
            }
        });
        this.beforeYesBarDesc = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.eh3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorfulBarViewHolder.u0(itemView);
            }
        });
        this.beforeYesDsc = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fh3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorfulBarViewHolder.w0(itemView);
            }
        });
        this.dataTitle = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.gh3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorfulBarViewHolder.z0(itemView);
            }
        });
        this.dataDesc = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.hh3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorfulBarViewHolder.x0(itemView);
            }
        });
        this.dataImg = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ih3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ColorfulBarViewHolder.y0(itemView);
            }
        });
        this.chartHelper = new InsightChartHelper();
    }

    public static final TextView M0(View view) {
        return (TextView) view.findViewById(R$id.yes_bar_desc);
    }

    public static final SportLevelProgressBar N0(View view) {
        return (SportLevelProgressBar) view.findViewById(R$id.yes_chart);
    }

    public static final TextView O0(View view) {
        return (TextView) view.findViewById(R$id.yes_data);
    }

    public static final TextView u0(View view) {
        return (TextView) view.findViewById(R$id.before_yes_desc);
    }

    public static final SportLevelProgressBar v0(View view) {
        return (SportLevelProgressBar) view.findViewById(R$id.before_yes_chart);
    }

    public static final TextView w0(View view) {
        return (TextView) view.findViewById(R$id.before_yes_data);
    }

    public static final TextView x0(View view) {
        return (TextView) view.findViewById(R$id.leftAxisData);
    }

    public static final ImageView y0(View view) {
        return (ImageView) view.findViewById(R$id.data_tag);
    }

    public static final TextView z0(View view) {
        return (TextView) view.findViewById(R$id.leftAxisDesc);
    }

    public final SportLevelProgressBar A0() {
        Object value = this.beforeYesBar.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SportLevelProgressBar) value;
    }

    public final TextView B0() {
        Object value = this.beforeYesBarDesc.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView C0() {
        Object value = this.beforeYesDsc.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView D0() {
        Object value = this.dataDesc.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final ImageView E0() {
        Object value = this.dataImg.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final TextView F0() {
        Object value = this.dataTitle.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final List<Float> G0(List<Zone> rangeBars) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Zone zone : rangeBars) {
            if (Intrinsics.areEqual(zone, CollectionsKt.last((List) rangeBars))) {
                linkedHashSet.add(Float.valueOf(zone.getFrom()));
                linkedHashSet.add(Float.valueOf(zone.getTo()));
            } else {
                linkedHashSet.add(Float.valueOf(zone.getFrom()));
            }
        }
        return CollectionsKt.toList(linkedHashSet);
    }

    public final SportLevelProgressBar H0() {
        Object value = this.yesBar.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SportLevelProgressBar) value;
    }

    public final TextView I0() {
        Object value = this.yesBarDesc.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView J0() {
        Object value = this.yesDesc.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final void K0(ColorfulChartBean chartData) {
        F0().setText(chartData.getTopDesc());
        D0().setText(chartData.getDataDesc());
        Drawable drawableC = this.chartHelper.c(chartData.getTrend());
        if (drawableC != null) {
            E0().setImageDrawable(drawableC);
        }
        TextView textViewI0 = I0();
        List<ColorfulBar> bars = chartData.getBars();
        Intrinsics.checkNotNull(bars);
        textViewI0.setText(((ColorfulBar) CollectionsKt.first((List) bars)).getTopDesc());
        TextView textViewB0 = B0();
        List<ColorfulBar> bars2 = chartData.getBars();
        Intrinsics.checkNotNull(bars2);
        textViewB0.setText(((ColorfulBar) CollectionsKt.last((List) bars2)).getTopDesc());
        TextView textViewI02 = I0();
        List<ColorfulBar> bars3 = chartData.getBars();
        Intrinsics.checkNotNull(bars3);
        textViewI02.setTextColor((int) ((ColorfulBar) CollectionsKt.first((List) bars3)).getTopDescColor());
        TextView textViewB02 = B0();
        List<ColorfulBar> bars4 = chartData.getBars();
        Intrinsics.checkNotNull(bars4);
        textViewB02.setTextColor((int) ((ColorfulBar) CollectionsKt.last((List) bars4)).getTopDescColor());
    }

    public final void L0(ColorfulChartBean chartData) {
        f2b.o("InsightColorfulBarViewHolder", "updateChart " + chartData);
        List<ColorfulBar> bars = chartData.getBars();
        Intrinsics.checkNotNull(bars);
        List<Zone> zones = ((ColorfulBar) CollectionsKt.first((List) bars)).getZones();
        Intrinsics.checkNotNull(zones);
        List<Zone> list = zones;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf((int) ((Zone) it.next()).getColor()));
        }
        List<ColorfulBar> bars2 = chartData.getBars();
        Intrinsics.checkNotNull(bars2);
        List<Zone> zones2 = ((ColorfulBar) CollectionsKt.last((List) bars2)).getZones();
        Intrinsics.checkNotNull(zones2);
        List<Zone> list2 = zones2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf((int) ((Zone) it2.next()).getColor()));
        }
        H0().setNeedDrawNumLabel(false);
        H0().n(arrayList, false);
        H0().o(Color.parseColor("#000000"), false);
        A0().setNeedDrawNumLabel(false);
        A0().n(arrayList2, false);
        A0().o(Color.parseColor("#969696"), false);
        List<ColorfulBar> bars3 = chartData.getBars();
        Intrinsics.checkNotNull(bars3);
        ColorfulBar colorfulBar = (ColorfulBar) CollectionsKt.first((List) bars3);
        List<ColorfulBar> bars4 = chartData.getBars();
        Intrinsics.checkNotNull(bars4);
        ColorfulBar colorfulBar2 = (ColorfulBar) CollectionsKt.last((List) bars4);
        List<Zone> zones3 = colorfulBar.getZones();
        Intrinsics.checkNotNull(zones3);
        List<Float> listG0 = G0(zones3);
        List<Zone> zones4 = colorfulBar2.getZones();
        Intrinsics.checkNotNull(zones4);
        A0().r(G0(zones4), false);
        A0().p(colorfulBar2.getValue(), true);
        H0().r(listG0, false);
        H0().p(colorfulBar.getValue(), true);
        C0().setTextColor((int) colorfulBar2.getRightDescColor());
        C0().setText(colorfulBar2.getRightDesc());
        J0().setTextColor((int) colorfulBar.getRightDescColor());
        J0().setText(colorfulBar.getRightDesc());
    }

    @Override // com.heytap.health.insight.InsightNetViewHolder
    public void g0(@NotNull DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ColorfulBarViewHolder$renderData$1(this, devSignsData, null), 3, null);
    }
}
