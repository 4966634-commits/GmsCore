package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.daily.bean.DailyActivityDayBean;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/gv4;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "root", "Lcom/heytap/health/daily/bean/DailyActivityDayBean;", "data", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/view/View;Lcom/heytap/health/daily/bean/DailyActivityDayBean;)V", "", "valueText", "fullText", "Lkotlin/Pair;", "c", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/Pair;", "", "distance", "b", "(F)Ljava/lang/String;", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class gv4 {

    @NotNull
    public static final gv4 a = new gv4();

    @JvmStatic
    public static final void a(@NotNull Context context, @Nullable View root, @Nullable DailyActivityDayBean data) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (root == null || data == null) {
            return;
        }
        TextView textView = (TextView) root.findViewById(com.heytap.health.daily.R$id.tv_daily_other_distance_value);
        TextView textView2 = (TextView) root.findViewById(com.heytap.health.daily.R$id.tv_daily_other_distance_unit);
        TextView textView3 = (TextView) root.findViewById(com.heytap.health.daily.R$id.tv_daily_other_floor_value);
        TextView textView4 = (TextView) root.findViewById(com.heytap.health.daily.R$id.tv_daily_other_floor_unit);
        TextView textView5 = (TextView) root.findViewById(com.heytap.health.daily.R$id.tv_daily_other_light_activity_value);
        TextView textView6 = (TextView) root.findViewById(com.heytap.health.daily.R$id.tv_daily_other_light_activity_unit);
        View viewFindViewById = root.findViewById(com.heytap.health.daily.R$id.ll_daily_other_light_activity_row);
        float fCoerceAtLeast = RangesKt.coerceAtLeast(data.getDistance(), 0.0f);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(data.getFloor(), 0);
        Long lightExercise = data.getLightExercise();
        int i = com.heytap.health.daily.R$string.health_daily_distance_number;
        gv4 gv4Var = a;
        String string = context.getString(i, gv4Var.b(fCoerceAtLeast));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Pair<String, String> pairC = gv4Var.c(gv4Var.b(fCoerceAtLeast), string);
        textView.setText(pairC.getFirst());
        textView2.setText(pairC.getSecond());
        String quantityString = context.getResources().getQuantityString(com.heytap.health.daily.R$plurals.health_daily_climb_stair_number, iCoerceAtLeast, Integer.valueOf(iCoerceAtLeast));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        Pair<String, String> pairC2 = gv4Var.c(String.valueOf(iCoerceAtLeast), quantityString);
        textView3.setText(pairC2.getFirst());
        textView4.setText(pairC2.getSecond());
        if (!kua.b(lightExercise)) {
            viewFindViewById.setVisibility(8);
            return;
        }
        viewFindViewById.setVisibility(0);
        int iCoerceAtLeast2 = (int) RangesKt.coerceAtLeast(lightExercise != null ? lightExercise.longValue() : 0L, 0L);
        String string2 = context.getString(com.heytap.health.daily.R$string.health_daily_activity_frequency_unit, Integer.valueOf(iCoerceAtLeast2));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Pair<String, String> pairC3 = gv4Var.c(String.valueOf(iCoerceAtLeast2), string2);
        textView5.setText(pairC3.getFirst());
        textView6.setText(pairC3.getSecond());
    }

    public final String b(float distance) {
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        String str = decimalFormat.format(distance);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final Pair<String, String> c(String valueText, String fullText) {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) fullText, valueText, 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0) {
            String strSubstring = fullText.substring(iIndexOf$default + valueText.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return TuplesKt.to(valueText, StringsKt.trimStart((CharSequence) strSubstring).toString());
        }
        int length = fullText.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = fullText.charAt(i);
            if (!Character.isDigit(cCharAt) && cCharAt != '.' && cCharAt != ',' && cCharAt != '-') {
                String strSubstring2 = fullText.substring(0, i);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String strSubstring3 = fullText.substring(i);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                return TuplesKt.to(strSubstring2, StringsKt.trimStart((CharSequence) strSubstring3).toString());
            }
        }
        return TuplesKt.to(fullText, "");
    }
}
