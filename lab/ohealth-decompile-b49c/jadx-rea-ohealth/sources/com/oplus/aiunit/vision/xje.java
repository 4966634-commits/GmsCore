package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.PhysiqueProgressBarChart;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/xje;", "", "<init>", "()V", "Landroid/view/View;", "view", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/View;)V", "Landroid/content/Context;", "context", "", "Lcom/heytap/health/core/widget/charts/PhysiqueProgressBarChart$ProgressSegment;", "b", "(Landroid/content/Context;)Ljava/util/List;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class xje {

    @NotNull
    public static final xje a = new xje();

    public static final PhysiqueProgressBarChart.ProgressSegment c(Context context, String str, String str2, int i) {
        return new PhysiqueProgressBarChart.ProgressSegment(Color.parseColor(str), Color.parseColor(str2), context.getString(i));
    }

    public final void a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        PhysiqueProgressBarChart physiqueProgressBarChart = (PhysiqueProgressBarChart) view.findViewById(com.heytap.sports.R$id.sports_view);
        physiqueProgressBarChart.setMaxProgress(10);
        physiqueProgressBarChart.setProgress(0.0f);
        physiqueProgressBarChart.setShowProgressText(false);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        physiqueProgressBarChart.setData(new PhysiqueProgressBarChart.ProgressBarBean(b(context), new String[]{"1.0", "3.0", "5.0", "7.0"}));
    }

    public final List<PhysiqueProgressBarChart.ProgressSegment> b(Context context) {
        return CollectionsKt.listOf((Object[]) new PhysiqueProgressBarChart.ProgressSegment[]{c(context, "#4DFF5D55", "#4DFF5D55", com.heytap.sports.R$string.sports_record_max_vo2_level_low2), c(context, "#4DFD8227", "#4DFD8227", com.heytap.sports.R$string.sports_record_max_vo2_level_normal), c(context, "#4DFFBB10", "#4DFFBB10", com.heytap.sports.R$string.sports_record_max_vo2_level_good), c(context, "#4D2EC84E", "#4D2EC84E", com.heytap.sports.R$string.sports_record_max_vo2_level_verygood), c(context, "#4D4B93FF", "#4D4B93FF", com.heytap.sports.R$string.sports_record_max_vo2_level_excellence)});
    }
}
