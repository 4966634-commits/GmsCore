package com.heytap.health.insight.newChart;

import android.graphics.drawable.Drawable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.components.YAxis;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugar;
import com.heytap.health.health.impl.R$drawable;
import com.heytap.health.health.insight.ColorfulChartBean;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.HorizonChartBean;
import com.heytap.health.insight.constant.Constant$AxisDependency;
import com.heytap.health.insight.constant.Constant$LegendType;
import com.heytap.health.insight.constant.Constant$Trend;
import com.heytap.health.insight.net.SignsChartBean;
import com.heytap.health.insight.net.SignsChartType;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h4l;
import com.oplus.aiunit.vision.rc4;
import com.oplus.aiunit.vision.w0h;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000f\u0010\rJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/heytap/health/insight/newChart/InsightChartHelper;", "", "<init>", "()V", "", "dependency", "Lcom/github/mikephil/charting/components/YAxis$AxisDependency;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/github/mikephil/charting/components/YAxis$AxisDependency;", "Lcom/heytap/health/health/insight/DevSignsData;", "devSignsData", "Lcom/heytap/health/insight/net/SignsChartBean;", "f", "(Lcom/heytap/health/health/insight/DevSignsData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/health/insight/HorizonChartBean;", "g", "Lcom/heytap/health/health/insight/ColorfulChartBean;", "e", DBBloodSugar.TREND, "Landroid/graphics/drawable/Drawable;", "c", "(I)Landroid/graphics/drawable/Drawable;", "type", "", "colors", "b", "(ILjava/util/List;)Landroid/graphics/drawable/Drawable;", "Lcom/heytap/health/insight/net/SignsChartType;", "chartType", "", "netChartType", "", "d", "(Lcom/heytap/health/insight/net/SignsChartType;Ljava/lang/String;)Z", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InsightChartHelper {
    @NotNull
    public final YAxis.AxisDependency a(int dependency) {
        return dependency == Constant$AxisDependency.LEFT.getValue() ? YAxis.AxisDependency.LEFT : YAxis.AxisDependency.RIGHT;
    }

    @Nullable
    public final Drawable b(int type, @NotNull List<Integer> colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        if (colors.isEmpty()) {
            return null;
        }
        if (type == Constant$LegendType.ROUND.getType()) {
            Drawable drawableG = w0h.g(R$drawable.health_insight_legend_round);
            if (drawableG == null) {
                return null;
            }
            drawableG.setTint(((Number) CollectionsKt.first((List) colors)).intValue());
            return drawableG;
        }
        if (type == Constant$LegendType.RECT.getType()) {
            Drawable drawableG2 = w0h.g(R$drawable.health_insight_legend_rect);
            if (drawableG2 == null) {
                return null;
            }
            drawableG2.setTint(((Number) CollectionsKt.first((List) colors)).intValue());
            return drawableG2;
        }
        if (type == Constant$LegendType.ROUND_RECT_CROSS.getType()) {
            return new rc4(((Number) CollectionsKt.first((List) colors)).intValue());
        }
        if (type != Constant$LegendType.DOTTED.getType()) {
            if (type == Constant$LegendType.STACKED_BAR.getType()) {
                return new h4l(colors);
            }
            return null;
        }
        Drawable drawableG3 = w0h.g(R$drawable.health_insight_base_line_icon);
        if (drawableG3 == null) {
            return null;
        }
        DrawableCompat.setTint(drawableG3, ((Number) CollectionsKt.first((List) colors)).intValue());
        return drawableG3;
    }

    @Nullable
    public final Drawable c(int trend) {
        if (trend == Constant$Trend.INC.getValue()) {
            return w0h.g(R$drawable.health_insight_increase_icon);
        }
        if (trend == Constant$Trend.DEC.getValue()) {
            return w0h.g(R$drawable.health_insight_decrease_icon);
        }
        return null;
    }

    public final boolean d(@NotNull SignsChartType chartType, @Nullable String netChartType) {
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        if (netChartType == null) {
            f2b.o("InsightChartHelper", "isExistChartType chartType is null");
            return false;
        }
        if (StringsKt.startsWith$default(netChartType, chartType.getChartType(), false, 2, (Object) null)) {
            int length = chartType.getChartType().length();
            if (length == netChartType.length()) {
                return true;
            }
            String strSubstring = netChartType.substring(length);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            try {
                if (Integer.parseInt(strSubstring) <= chartType.getMaxVer()) {
                    return true;
                }
            } catch (Exception e) {
                f2b.g("InsightChartHelper", "isExistChartType " + chartType + Consistents.SPLIT_DOS + netChartType + Consistents.SPLIT_DOS + e.getMessage());
            }
        }
        return false;
    }

    @Nullable
    public final Object e(@NotNull DevSignsData devSignsData, @NotNull Continuation<? super ColorfulChartBean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new InsightChartHelper$parseColorfulData$2(devSignsData, null), continuation);
    }

    @Nullable
    public final Object f(@NotNull DevSignsData devSignsData, @NotNull Continuation<? super SignsChartBean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new InsightChartHelper$parseCombinedChartData$2(devSignsData, null), continuation);
    }

    @Nullable
    public final Object g(@NotNull DevSignsData devSignsData, @NotNull Continuation<? super HorizonChartBean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new InsightChartHelper$parseHorizonData$2(devSignsData, null), continuation);
    }
}
