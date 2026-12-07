package com.heytap.sports.record.stat.card;

import android.content.Context;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.data.Entry;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.sports.R$color;
import com.heytap.sports.R$string;
import com.heytap.sports.record.stat.card.SportStatDataCard;
import com.oplus.aiunit.vision.SportStatCardBean;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.zpk;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u000fJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010*R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/heytap/sports/record/stat/card/d;", "Lcom/heytap/sports/record/stat/card/SportStatDataCard;", "Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;", "style", "Lcom/oplus/aiunit/vision/lpk;", "statCardBean", "<init>", "(Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;Lcom/oplus/aiunit/vision/lpk;)V", "", "value", "", "j0", "(I)Ljava/lang/String;", "", "h0", "()[F", "", "curData", "lastData", "Landroid/content/Context;", "context", "g0", "(Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;DDLandroid/content/Context;)Ljava/lang/String;", "Q", "(Landroid/content/Context;)Ljava/lang/String;", "S", "N", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()J", ExifInterface.GPS_DIRECTION_TRUE, "y", "(Landroid/content/Context;)I", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "z", "()Ljava/util/List;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "K", "(Lcom/github/mikephil/charting/data/Entry;Landroid/content/Context;)Ljava/lang/String;", "k0", "(D)I", "Lcom/oplus/aiunit/vision/lpk;", "getStatCardBean", "()Lcom/oplus/aiunit/vision/lpk;", "setStatCardBean", "(Lcom/oplus/aiunit/vision/lpk;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCalorieCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCalorieCard.kt\ncom/heytap/sports/record/stat/card/SportCalorieCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,205:1\n1563#2:206\n1634#2,3:207\n*S KotlinDebug\n*F\n+ 1 SportCalorieCard.kt\ncom/heytap/sports/record/stat/card/SportCalorieCard\n*L\n92#1:206\n92#1:207,3\n*E\n"})
/* loaded from: classes7.dex */
public final class d extends SportStatDataCard {

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public SportStatCardBean statCardBean;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportStatDataCard.Style.values().length];
            try {
                iArr[SportStatDataCard.Style.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportStatDataCard.Style.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull SportStatDataCard.Style style, @NotNull SportStatCardBean statCardBean) {
        super(style);
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(statCardBean, "statCardBean");
        this.statCardBean = statCardBean;
    }

    private final String g0(SportStatDataCard.Style style, double curData, double lastData, Context context) {
        String string;
        if (curData <= AudioStats.AUDIO_AMPLITUDE_NONE || lastData <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            d0(false);
            return "";
        }
        double d = curData - lastData;
        String strH = c3d.h(Math.abs((int) d));
        boolean zK = fwk.K();
        if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
            int i = a.$EnumSwitchMapping$0[style.ordinal()];
            string = context.getString(i != 1 ? i != 2 ? zK ? R$string.sports_compare_lastyear_up_calorie_british : R$string.sports_compare_lastyear_up_calorie : zK ? R$string.sports_compare_lastmonth_up_calorie_british : R$string.sports_compare_lastmonth_up_calorie : zK ? R$string.sports_compare_lastweek_up_calorie_british : R$string.sports_compare_lastweek_up_calorie, strH);
        } else if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
            int i2 = a.$EnumSwitchMapping$0[style.ordinal()];
            string = context.getString(i2 != 1 ? i2 != 2 ? zK ? R$string.sports_compare_lastyear_down_calorie_british : R$string.sports_compare_lastyear_down_calorie : zK ? R$string.sports_compare_lastmonth_down_calorie_british : R$string.sports_compare_lastmonth_down_calorie : zK ? R$string.sports_compare_lastweek_down_calorie_british : R$string.sports_compare_lastweek_down_calorie, strH);
        } else {
            int i3 = a.$EnumSwitchMapping$0[style.ordinal()];
            string = i3 != 1 ? i3 != 2 ? context.getString(R$string.sports_compare_lastyear_flat) : context.getString(R$string.sports_compare_lastmonth_flat) : context.getString(R$string.sports_compare_lastweek_flat);
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final float[] h0() {
        int i = 1000;
        HealthTimeXBarChart mChart = getMChart();
        if (mChart != null) {
            mChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.kyj
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i2, double d) {
                    return com.heytap.sports.record.stat.card.d.i0(i2, d);
                }
            });
        }
        int iK0 = k0(L(this.statCardBean));
        if (iK0 > 0) {
            if (iK0 <= 100) {
                i = 100;
            } else if (101 <= iK0 && iK0 < 201) {
                i = 200;
            } else if (201 <= iK0 && iK0 < 401) {
                i = 400;
            } else if (401 <= iK0 && iK0 < 601) {
                i = 600;
            } else if (601 <= iK0 && iK0 < 801) {
                i = 800;
            } else if (801 > iK0 || iK0 >= 1001) {
                if (1001 <= iK0 && iK0 < 1201) {
                    i = zzfjm.zzo;
                } else if (1201 > iK0 || iK0 >= 2001) {
                    if (iK0 % 1000 != 0) {
                        iK0 = (int) (((float) Math.ceil(iK0 / 1000.0f)) * 1000);
                    }
                    i = iK0;
                } else {
                    i = 2000;
                }
            }
        }
        return new float[]{0.0f, i / 2, i};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i0(int i, double d) {
        int iRoundToInt = MathKt.roundToInt(d);
        if (iRoundToInt < 10000) {
            return c3d.h(iRoundToInt);
        }
        return c3d.h(iRoundToInt / 1000) + w0h.d().getString(R$string.sports_kilo_unit);
    }

    private final String j0(int value) {
        return cwk.INSTANCE.b(value);
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    public long A() {
        return this.statCardBean.getStartTime();
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public String K(@NotNull Entry entry, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(context, "context");
        return StringsKt.trim((CharSequence) H().invoke(Double.valueOf(entry.getY()))).toString() + " " + StringsKt.trim((CharSequence) j0((int) entry.getY())).toString();
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public String N(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return g0(getStyle(), k0(P(this.statCardBean)), k0(this.statCardBean.getLastTotalValue() != null ? r1.doubleValue() : AudioStats.AUDIO_AMPLITUDE_NONE), context);
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public String Q(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return zpk.INSTANCE.a(this.statCardBean.getCardType(), context);
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public String S(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iK0 = k0(P(this.statCardBean));
        if (iK0 <= 0) {
            String string = context.getString(R$string.sports_no_data);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return StringsKt.trim((CharSequence) c3d.h(iK0)).toString() + " " + StringsKt.trim((CharSequence) j0(iK0)).toString();
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public float[] T() {
        return h0();
    }

    public final int k0(double value) {
        return new BigDecimal(fwk.e((int) (value / 1000))).setScale(1, 1).intValue();
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    public int y(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getColor(R$color.sports_FFFF6738);
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public List<TimeStampedData> z() {
        List<Pair<Long, Double>> listB = this.statCardBean.b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(new TimeStampedData(((Number) ((Pair) it.next()).getFirst()).longValue(), k0(((Number) r2.getSecond()).doubleValue())));
        }
        return arrayList;
    }
}
