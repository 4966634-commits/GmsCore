package com.heytap.health.insight.singledimen.hrv;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$string;
import com.heytap.health.hrv.util.ChartType;
import com.heytap.health.insight.singledimen.base.TrendViewHolder;
import com.oplus.aiunit.vision.HrvDateRangeStat;
import com.oplus.aiunit.vision.HrvStat;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ni9;
import com.oplus.aiunit.vision.ple;
import com.oplus.aiunit.vision.r51;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0007\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/insight/singledimen/hrv/HrvViewHolder;", "Lcom/heytap/health/insight/singledimen/base/TrendViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/r51;", "contentLogic", "", "G", "(Lcom/oplus/aiunit/vision/r51;)V", "Lcom/oplus/aiunit/vision/ni9;", "Lkotlin/Pair;", "", "H", "(Lcom/oplus/aiunit/vision/ni9;)Lkotlin/Pair;", "I", "(Lcom/oplus/aiunit/vision/ni9;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvViewHolder.kt\ncom/heytap/health/insight/singledimen/hrv/HrvViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,143:1\n1563#2:144\n1634#2,3:145\n*S KotlinDebug\n*F\n+ 1 HrvViewHolder.kt\ncom/heytap/health/insight/singledimen/hrv/HrvViewHolder\n*L\n45#1:144\n45#1:145,3\n*E\n"})
/* loaded from: classes10.dex */
public final class HrvViewHolder extends TrendViewHolder {
    public static final int j = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HrvViewHolder(@NotNull View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.heytap.health.insight.singledimen.base.TrendViewHolder
    public void G(@NotNull r51 contentLogic) {
        Intrinsics.checkNotNullParameter(contentLogic, "contentLogic");
        if (contentLogic instanceof ni9) {
            ni9 ni9Var = (ni9) contentLogic;
            if (ni9Var.getFinalVisibleType() == null || ni9Var.getFinalDateRange() == null) {
                return;
            }
            if (ni9Var.a() || ni9Var.g()) {
                f2b.o("HrvViewHolder", "refreshHolder, month:" + ni9Var.a() + ",week:" + ni9Var.g());
                HrvDateRangeStat monthRangeStat = ni9Var.a() ? ni9Var.getMonthRangeStat() : ni9Var.getWeekRangeStat();
                if (monthRangeStat == null) {
                    return;
                }
                Pair<String, String> pairH = H(ni9Var);
                String strComponent1 = pairH.component1();
                String strComponent2 = pairH.component2();
                I(ni9Var);
                List<HrvStat> listA = monthRangeStat.a();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
                for (HrvStat hrvStat : listA) {
                    TimeStampedData timeStampedData = new TimeStampedData();
                    timeStampedData.setTimestamp(hrvStat.getTimeStamp());
                    timeStampedData.setY(hrvStat.getAvgStress());
                    timeStampedData.setHeartRateType(hrvStat.getStressState());
                    arrayList.add(timeStampedData);
                }
                ple pleVar = new ple();
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View viewB = pleVar.b(context, ni9Var.a() ? ChartType.MONTH : ChartType.WEEK, strComponent1, strComponent2, arrayList);
                FrameLayout frameLayout = (FrameLayout) this.itemView.findViewById(R$id.sign_hrv_content_view);
                frameLayout.removeAllViews();
                frameLayout.addView(viewB);
            }
        }
    }

    public final Pair<String, String> H(ni9 contentLogic) {
        Context context = this.itemView.getContext();
        String string = contentLogic.a() ? contentLogic.getMonthIncrease() : contentLogic.getWeekIncrease() ? context.getString(R$string.health_hrv_stress_increase_title) : context.getString(R$string.health_hrv_stress_decrease_title);
        Intrinsics.checkNotNull(string);
        String string2 = contentLogic.a() ? contentLogic.getMonthIncrease() ? context.getString(R$string.health_hrv_stress_increase_month_content) : context.getString(R$string.health_hrv_stress_decrease_month_content) : contentLogic.getWeekIncrease() ? context.getString(R$string.health_hrv_stress_increase_week_content) : context.getString(R$string.health_hrv_stress_decrease_week_content);
        Intrinsics.checkNotNull(string2);
        return new Pair<>(string, string2);
    }

    public final void I(ni9 contentLogic) {
        this.itemView.getContext();
    }
}
