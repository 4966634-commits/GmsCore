package com.heytap.sports.record.stat.card;

import android.content.Context;
import android.util.Log;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.sports.R$color;
import com.heytap.sports.R$string;
import com.heytap.sports.record.stat.card.SportStatDataCard;
import com.oplus.aiunit.vision.SportStatCardBean;
import com.oplus.aiunit.vision.bfk;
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
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010,J/\u00100\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u00020 2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b0\u00101J/\u00102\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u00103R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/heytap/sports/record/stat/card/a;", "Lcom/heytap/sports/record/stat/card/SportStatDataCard;", "Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;", "style", "Lcom/oplus/aiunit/vision/lpk;", "statCardBean", "<init>", "(Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;Lcom/oplus/aiunit/vision/lpk;)V", "Landroid/content/Context;", "context", "", "Q", "(Landroid/content/Context;)Ljava/lang/String;", "S", "N", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()J", "", ExifInterface.GPS_DIRECTION_TRUE, "()[F", "", "y", "(Landroid/content/Context;)I", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "z", "()Ljava/util/List;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "K", "(Lcom/github/mikephil/charting/data/Entry;Landroid/content/Context;)Ljava/lang/String;", "", "value", "p0", "(D)D", "", "q0", "()Z", "o0", "(I)Ljava/lang/String;", "l0", "(D)Ljava/lang/String;", "h0", "(Lcom/oplus/aiunit/vision/lpk;)[F", "j0", "curData", "lastData", "m0", "(Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;DDLandroid/content/Context;)Ljava/lang/String;", "n0", "(Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;IILandroid/content/Context;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/lpk;", "getStatCardBean", "()Lcom/oplus/aiunit/vision/lpk;", "setStatCardBean", "(Lcom/oplus/aiunit/vision/lpk;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportAmountRunCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportAmountRunCard.kt\ncom/heytap/sports/record/stat/card/SportAmountRunCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,319:1\n1563#2:320\n1634#2,3:321\n*S KotlinDebug\n*F\n+ 1 SportAmountRunCard.kt\ncom/heytap/sports/record/stat/card/SportAmountRunCard\n*L\n140#1:320\n140#1:321,3\n*E\n"})
/* loaded from: classes7.dex */
public final class a extends SportStatDataCard {

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public SportStatCardBean statCardBean;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.record.stat.card.a$a, reason: collision with other inner class name */
    public static final /* synthetic */ class C0492a {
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
    public a(@NotNull SportStatDataCard.Style style, @NotNull SportStatCardBean statCardBean) {
        super(style);
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(statCardBean, "statCardBean");
        this.statCardBean = statCardBean;
    }

    public static final String i0(a aVar, int i, double d) {
        Log.d("SportAmountRunCard", "calculateYAxisValuesForKm: y format = " + d);
        if (d < 10000.0d) {
            return aVar.H().invoke(Double.valueOf(d));
        }
        String strInvoke = aVar.H().invoke(Double.valueOf(d / 1000));
        return ((Object) strInvoke) + w0h.d().getString(R$string.sports_kilo_unit);
    }

    public static final String k0(int i, double d) {
        int iRoundToInt = MathKt.roundToInt(d);
        if (iRoundToInt < 10000) {
            return c3d.h(iRoundToInt);
        }
        return c3d.h(iRoundToInt / 1000) + w0h.d().getString(R$string.sports_kilo_unit);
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
        return l0(entry.getY());
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public String N(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zQ0 = q0();
        double dDoubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (zQ0) {
            int iP0 = (int) p0(P(this.statCardBean));
            Double lastTotalValue = this.statCardBean.getLastTotalValue();
            if (lastTotalValue != null) {
                dDoubleValue = lastTotalValue.doubleValue();
            }
            return n0(getStyle(), iP0, (int) p0(dDoubleValue), context);
        }
        double dP0 = p0(P(this.statCardBean));
        Double lastTotalValue2 = this.statCardBean.getLastTotalValue();
        if (lastTotalValue2 != null) {
            dDoubleValue = lastTotalValue2.doubleValue();
        }
        return m0(getStyle(), dP0, p0(dDoubleValue), context);
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public String Q(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (bfk.j(this.statCardBean.getSportMode())) {
            return zpk.INSTANCE.a(this.statCardBean.getCardType(), context);
        }
        String string = context.getString(R$string.sports_stat_day_dis_title);
        Intrinsics.checkNotNull(string);
        return string;
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public String S(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        double dP0 = p0(P(this.statCardBean));
        if (dP0 > AudioStats.AUDIO_AMPLITUDE_NONE) {
            return l0(dP0);
        }
        String string = context.getString(R$string.sports_no_data);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public float[] T() {
        return q0() ? j0(this.statCardBean) : h0(this.statCardBean);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float[] h0(SportStatCardBean statCardBean) {
        int i = 100;
        HealthTimeXBarChart mChart = getMChart();
        if (mChart != null) {
            mChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.fyj
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i2, double d) {
                    return com.heytap.sports.record.stat.card.a.i0(this.a, i2, d);
                }
            });
        }
        int iCeil = (int) Math.ceil(p0(L(statCardBean)));
        if (iCeil > 0) {
            if (iCeil <= 2) {
                i = 2;
            } else if (3 <= iCeil && iCeil < 5) {
                i = 4;
            } else if (5 <= iCeil && iCeil < 11) {
                i = 10;
            } else if (11 <= iCeil && iCeil < 21) {
                i = 20;
            } else if (21 <= iCeil && iCeil < 51) {
                i = 50;
            } else if (51 > iCeil || iCeil >= 101) {
                if (iCeil % 100 != 0) {
                    iCeil = (int) (((float) Math.ceil(iCeil / 100.0f)) * 100);
                }
                i = iCeil;
            }
        }
        return new float[]{0.0f, i / 2, i};
    }

    public final float[] j0(SportStatCardBean statCardBean) {
        HealthTimeXBarChart mChart = getMChart();
        if (mChart != null) {
            mChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.gyj
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.stat.card.a.k0(i, d);
                }
            });
        }
        int iP0 = (int) p0(L(statCardBean));
        int i = 100;
        if (iP0 > 0) {
            if (iP0 % 10 != 0) {
                iP0 = ((iP0 / 10) + 1) * 10;
            }
            i = 100 + iP0;
        }
        return new float[]{0.0f, i / 2, i};
    }

    public final String l0(double value) {
        return StringsKt.trim((CharSequence) (q0() ? c3d.h((int) value) : H().invoke(Double.valueOf(value)))).toString() + " " + StringsKt.trim((CharSequence) o0((int) value)).toString();
    }

    public final String m0(SportStatDataCard.Style style, double curData, double lastData, Context context) {
        String string;
        if (curData <= AudioStats.AUDIO_AMPLITUDE_NONE || lastData <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            d0(false);
            return "";
        }
        double d = curData - lastData;
        String strInvoke = H().invoke(Double.valueOf(Math.abs(d)));
        boolean zL = fwk.L();
        if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
            int i = C0492a.$EnumSwitchMapping$0[style.ordinal()];
            string = context.getString(i != 1 ? i != 2 ? zL ? R$string.sports_compare_lastyear_up_km_british : R$string.sports_compare_lastyear_up_km : zL ? R$string.sports_compare_lastmonth_up_km_british : R$string.sports_compare_lastmonth_up_km : zL ? R$string.sports_compare_lastweek_up_km_british : R$string.sports_compare_lastweek_up_km, strInvoke);
        } else if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
            int i2 = C0492a.$EnumSwitchMapping$0[style.ordinal()];
            string = context.getString(i2 != 1 ? i2 != 2 ? zL ? R$string.sports_compare_lastyear_down_km_british : R$string.sports_compare_lastyear_down_km : zL ? R$string.sports_compare_lastmonth_down_km_british : R$string.sports_compare_lastmonth_down_km : zL ? R$string.sports_compare_lastweek_down_km_british : R$string.sports_compare_lastweek_down_km, strInvoke);
        } else {
            int i3 = C0492a.$EnumSwitchMapping$0[style.ordinal()];
            string = i3 != 1 ? i3 != 2 ? context.getString(R$string.sports_compare_lastyear_flat) : context.getString(R$string.sports_compare_lastmonth_flat) : context.getString(R$string.sports_compare_lastweek_flat);
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final String n0(SportStatDataCard.Style style, int curData, int lastData, Context context) {
        String string;
        if (curData <= AudioStats.AUDIO_AMPLITUDE_NONE || lastData <= 0) {
            d0(false);
            return "";
        }
        int i = curData - lastData;
        String strH = c3d.h(Math.abs(i));
        boolean zL = fwk.L();
        if (i > 0) {
            int i2 = C0492a.$EnumSwitchMapping$0[style.ordinal()];
            string = context.getString(i2 != 1 ? i2 != 2 ? zL ? R$string.sports_compare_lastyear_up_yard : R$string.sports_compare_lastyear_up_m : zL ? R$string.sports_compare_lastmonth_up_yard : R$string.sports_compare_lastmonth_up_m : zL ? R$string.sports_compare_lastweek_up_yard : R$string.sports_compare_lastweek_up_m, strH);
        } else if (i < 0) {
            int i3 = C0492a.$EnumSwitchMapping$0[style.ordinal()];
            string = context.getString(i3 != 1 ? i3 != 2 ? zL ? R$string.sports_compare_lastyear_down_yard : R$string.sports_compare_lastyear_down_m : zL ? R$string.sports_compare_lastmonth_down_yard : R$string.sports_compare_lastmonth_down_m : zL ? R$string.sports_compare_lastweek_down_yard : R$string.sports_compare_lastweek_down_m, strH);
        } else {
            int i4 = C0492a.$EnumSwitchMapping$0[style.ordinal()];
            string = i4 != 1 ? i4 != 2 ? context.getString(R$string.sports_compare_lastyear_flat) : context.getString(R$string.sports_compare_lastmonth_flat) : context.getString(R$string.sports_compare_lastweek_flat);
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final String o0(int value) {
        return q0() ? cwk.INSTANCE.e(value) : cwk.INSTANCE.c();
    }

    public final double p0(double value) {
        if (q0()) {
            return (int) fwk.i(value);
        }
        Double dC = fwk.c(Double.valueOf(value / 1000.0d));
        Intrinsics.checkNotNull(dC);
        return new BigDecimal(dC.doubleValue()).setScale(2, 1).doubleValue();
    }

    public final boolean q0() {
        return bfk.l(this.statCardBean.getSportMode());
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    public int y(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getColor(R$color.sports_amount_barcolor, null);
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public List<TimeStampedData> z() {
        List<Pair<Long, Double>> listB = this.statCardBean.b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(new TimeStampedData(((Number) pair.getFirst()).longValue(), (float) p0(((Number) pair.getSecond()).doubleValue())));
        }
        return arrayList;
    }
}
