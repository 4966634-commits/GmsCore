package com.heytap.health.insight.newChart;

import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.SignsCombinedChart;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.insight.InsightNetViewHolder;
import com.heytap.health.insight.net.Axis;
import com.heytap.health.insight.net.AxisValue;
import com.heytap.health.insight.net.Legend;
import com.heytap.health.insight.net.SignsChartBean;
import com.heytap.health.insight.newChart.CombinedSignsViewHolder;
import com.heytap.health.insight.view.AdaptiveLegendView;
import com.oplus.aiunit.vision.LegendPair;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lh3;
import java.util.ArrayList;
import java.util.Iterator;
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
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 R\u001b\u0010$\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010 R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/heytap/health/insight/newChart/CombinedSignsViewHolder;", "Lcom/heytap/health/insight/InsightNetViewHolder;", "Landroid/view/View;", "itemView", "Landroidx/lifecycle/MutableLiveData;", "updateLiveData", "<init>", "(Landroid/view/View;Landroidx/lifecycle/MutableLiveData;)V", "Lcom/heytap/health/health/insight/DevSignsData;", "devSignsData", "", "g0", "(Lcom/heytap/health/health/insight/DevSignsData;)V", "Lcom/heytap/health/insight/net/SignsChartBean;", "signsChartBean", "v0", "(Lcom/heytap/health/health/insight/DevSignsData;Lcom/heytap/health/insight/net/SignsChartBean;)V", "", "Lcom/heytap/health/insight/net/Legend;", "legends", "Lcom/oplus/aiunit/vision/ata;", "q0", "(Ljava/util/List;)Ljava/util/List;", "Lcom/heytap/health/core/widget/charts/SignsCombinedChart;", CmcdData.STREAMING_FORMAT_SS, "Lkotlin/Lazy;", "t0", "()Lcom/heytap/health/core/widget/charts/SignsCombinedChart;", "signsChart", "Landroid/widget/TextView;", "t", "r0", "()Landroid/widget/TextView;", "leftAxisDesc", "u", "s0", "rightAxisDesc", "Lcom/oplus/aiunit/vision/lh3;", "v", "u0", "()Lcom/oplus/aiunit/vision/lh3;", "signsChartCompat", "Lcom/heytap/health/insight/newChart/InsightChartHelper;", "w", "Lcom/heytap/health/insight/newChart/InsightChartHelper;", "chartHelper", "x", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCombinedSignsViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CombinedSignsViewHolder.kt\ncom/heytap/health/insight/newChart/CombinedSignsViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n1563#2:96\n1634#2,2:97\n1563#2:99\n1634#2,3:100\n1636#2:103\n*S KotlinDebug\n*F\n+ 1 CombinedSignsViewHolder.kt\ncom/heytap/health/insight/newChart/CombinedSignsViewHolder\n*L\n87#1:96\n87#1:97,2\n89#1:99\n89#1:100,3\n87#1:103\n*E\n"})
/* loaded from: classes10.dex */
public final class CombinedSignsViewHolder extends InsightNetViewHolder {
    public static final int y = 8;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy signsChart;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy leftAxisDesc;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy rightAxisDesc;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy signsChartCompat;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InsightChartHelper chartHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinedSignsViewHolder(@NotNull final View itemView, @NotNull MutableLiveData<InsightNetViewHolder> updateLiveData) {
        super(itemView, updateLiveData);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(updateLiveData, "updateLiveData");
        this.signsChart = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.oh3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CombinedSignsViewHolder.z0(itemView);
            }
        });
        this.leftAxisDesc = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ph3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CombinedSignsViewHolder.w0(itemView);
            }
        });
        this.rightAxisDesc = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.qh3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CombinedSignsViewHolder.x0(itemView);
            }
        });
        this.signsChartCompat = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rh3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CombinedSignsViewHolder.y0();
            }
        });
        this.chartHelper = new InsightChartHelper();
    }

    public static final TextView w0(View view) {
        return (TextView) view.findViewById(R$id.leftAxisDesc);
    }

    public static final TextView x0(View view) {
        return (TextView) view.findViewById(R$id.rightAxisDesc);
    }

    public static final lh3 y0() {
        return new lh3();
    }

    public static final SignsCombinedChart z0(View view) {
        return (SignsCombinedChart) view.findViewById(R$id.chart);
    }

    @Override // com.heytap.health.insight.InsightNetViewHolder
    public void g0(@NotNull DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        f2b.o("InsightCombinedSignsViewHolder", "bindData:" + devSignsData);
        u0().l(t0());
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new CombinedSignsViewHolder$renderData$1(this, devSignsData, null), 3, null);
    }

    public final List<LegendPair> q0(List<Legend> legends) {
        List<Integer> listListOf;
        List<Legend> list = legends;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Legend legend : list) {
            InsightChartHelper insightChartHelper = this.chartHelper;
            int type = legend.getType();
            List<Long> colors = legend.getColors();
            if (colors == null || colors.isEmpty()) {
                listListOf = CollectionsKt.listOf(Integer.valueOf((int) legend.getColor()));
            } else {
                List<Long> colors2 = legend.getColors();
                Intrinsics.checkNotNull(colors2);
                List<Long> list2 = colors2;
                listListOf = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    listListOf.add(Integer.valueOf((int) ((Number) it.next()).longValue()));
                }
            }
            arrayList.add(new LegendPair(insightChartHelper.b(type, listListOf), legend.getDesc()));
        }
        return arrayList;
    }

    public final TextView r0() {
        Object value = this.leftAxisDesc.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView s0() {
        Object value = this.rightAxisDesc.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final SignsCombinedChart t0() {
        Object value = this.signsChart.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SignsCombinedChart) value;
    }

    public final lh3 u0() {
        return (lh3) this.signsChartCompat.getValue();
    }

    public final void v0(DevSignsData devSignsData, SignsChartBean signsChartBean) {
        AxisValue right;
        AxisValue left;
        Axis axis = signsChartBean.getAxis();
        TextView textViewR0 = r0();
        String desc = null;
        textViewR0.setText((axis == null || (left = axis.getLeft()) == null) ? null : left.getDesc());
        CharSequence text = textViewR0.getText();
        textViewR0.setVisibility((text == null || text.length() == 0) ? 8 : 0);
        TextView textViewS0 = s0();
        if (axis != null && (right = axis.getRight()) != null) {
            desc = right.getDesc();
        }
        textViewS0.setText(desc);
        CharSequence text2 = textViewS0.getText();
        textViewS0.setVisibility((text2 == null || text2.length() == 0) ? 8 : 0);
        Z().setText(devSignsData.getAppTitle());
        U().setText(devSignsData.getAppContent());
        List<Legend> legends = signsChartBean.getLegends();
        if (legends == null || legends.isEmpty()) {
            return;
        }
        AdaptiveLegendView adaptiveLegendViewY = Y();
        List<Legend> legends2 = signsChartBean.getLegends();
        Intrinsics.checkNotNull(legends2);
        adaptiveLegendViewY.setLegendPairList(q0(legends2));
    }
}
