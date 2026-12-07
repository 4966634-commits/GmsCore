package com.heytap.sports.record.stat.card;

import android.content.Context;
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
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.nv8;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.zpk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010\u000fJ\u000f\u0010&\u001a\u00020\u0016H\u0002¢\u0006\u0004\b&\u0010'R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/heytap/sports/record/stat/card/b;", "Lcom/heytap/sports/record/stat/card/SportStatDataCard;", "Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;", "style", "Lcom/oplus/aiunit/vision/lpk;", "statCardBean", "<init>", "(Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;Lcom/oplus/aiunit/vision/lpk;)V", "", "g0", "()[F", "Landroid/content/Context;", "context", "", "Q", "(Landroid/content/Context;)Ljava/lang/String;", "S", "N", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()J", ExifInterface.GPS_DIRECTION_TRUE, "", "y", "(Landroid/content/Context;)I", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "z", "()Ljava/util/List;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "K", "(Lcom/github/mikephil/charting/data/Entry;Landroid/content/Context;)Ljava/lang/String;", "", "value", "k0", "(Ljava/lang/Double;)J", "j0", "i0", "()I", "Lcom/oplus/aiunit/vision/lpk;", "getStatCardBean", "()Lcom/oplus/aiunit/vision/lpk;", "setStatCardBean", "(Lcom/oplus/aiunit/vision/lpk;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportAvgSpeedCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportAvgSpeedCard.kt\ncom/heytap/sports/record/stat/card/SportAvgSpeedCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n1563#2:211\n1634#2,3:212\n1#3:215\n*S KotlinDebug\n*F\n+ 1 SportAvgSpeedCard.kt\ncom/heytap/sports/record/stat/card/SportAvgSpeedCard\n*L\n87#1:211\n87#1:212,3\n*E\n"})
/* loaded from: classes7.dex */
public final class b extends SportStatDataCard {

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public SportStatCardBean statCardBean;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull SportStatDataCard.Style style, @NotNull SportStatCardBean statCardBean) {
        super(style);
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(statCardBean, "statCardBean");
        this.statCardBean = statCardBean;
    }

    private final float[] g0() {
        HealthTimeXBarChart mChart = getMChart();
        if (mChart != null) {
            mChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.iyj
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.stat.card.b.h0(i, d);
                }
            });
        }
        double d = 60;
        double dCeil = Math.ceil(k0(Double.valueOf(L(this.statCardBean))) / 60.0d) * d;
        double dFloor = Math.floor(k0(Double.valueOf(M(this.statCardBean))) / 60.0d) * d;
        double d2 = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (dCeil <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            return new float[]{(float) 240.0d, (float) ((120.0d / 2) + 240.0d), (float) 360.0d};
        }
        if (dFloor == dCeil) {
            double d3 = dFloor - d;
            if (d3 >= AudioStats.AUDIO_AMPLITUDE_NONE) {
                d2 = d3;
            }
            double d4 = dCeil + d;
            return new float[]{(float) d2, (float) (((d4 - d2) / 2) + d2), (float) d4};
        }
        double d5 = dCeil + d;
        double d6 = dFloor - d;
        if (d6 >= AudioStats.AUDIO_AMPLITUDE_NONE) {
            d2 = d6;
        }
        return new float[]{(float) d2, (float) (((d5 - d2) / 2) + d2), (float) d5};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h0(int i, double d) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        double d2 = 60;
        String str = String.format(Locale.getDefault(), "%1$d'%2$02d\"", Arrays.copyOf(new Object[]{Integer.valueOf((int) (d / d2)), Integer.valueOf((int) (d % d2))}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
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
        float f = 60;
        int y = (int) (entry.getY() / f);
        int y2 = (int) (entry.getY() % f);
        return context.getString(R$string.sport_records_stat_speed_min, Integer.valueOf(y)) + context.getString(R$string.sport_records_stat_speed_sec, Integer.valueOf(y2));
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public String N(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return j0(context);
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
        long jK0 = k0(this.statCardBean.getRunAvgTimeData());
        if (jK0 <= 0) {
            String string = context.getString(R$string.sports_no_data);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        long j = 60;
        long j2 = jK0 / j;
        long j3 = jK0 % j;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%1$d'%2$02d\"", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j3)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public float[] T() {
        return g0();
    }

    public final int i0() {
        return Intrinsics.compare(k0(this.statCardBean.getLastTotalValue()), k0(this.statCardBean.getRunAvgTimeData()));
    }

    public final String j0(Context context) {
        String str;
        long jK0 = k0(this.statCardBean.getRunAvgTimeData());
        long jK02 = k0(this.statCardBean.getLastTotalValue());
        if (jK0 <= 0 || jK02 <= 0) {
            d0(false);
            return "";
        }
        long jAbs = Math.abs(jK0 - jK02);
        int i = (int) jAbs;
        int i2 = i / 60;
        int i3 = i % 60;
        String string = xt7.i().getString(R$string.sport_records_stat_speed_min);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = xt7.i().getString(R$string.sport_records_stat_speed_sec);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (i2 > 0 && i3 > 0) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(string + string2, Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else if (i2 > 0) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else if (i3 > 0) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            str = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            str = "";
        }
        String str2 = (jAbs == 0 ? 0 : MathKt.roundToInt((jAbs * 100.0d) / jK02)) + "%";
        int iI0 = i0();
        if (iI0 == -1 && getStyle() == SportStatDataCard.Style.WEEK) {
            String string3 = context.getString(R$string.sport_records_stat_speed_down_week);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
            String str3 = String.format(Locale.getDefault(), string3, Arrays.copyOf(new Object[]{str, str2}, 2));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        }
        if (iI0 == -1 && getStyle() == SportStatDataCard.Style.MONTH) {
            String string4 = context.getString(R$string.sport_records_stat_speed_down_month);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
            String str4 = String.format(Locale.getDefault(), string4, Arrays.copyOf(new Object[]{str, str2}, 2));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            return str4;
        }
        if (iI0 == -1 && getStyle() == SportStatDataCard.Style.YEAR) {
            String string5 = context.getString(R$string.sport_records_stat_speed_down_year);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
            String str5 = String.format(Locale.getDefault(), string5, Arrays.copyOf(new Object[]{str, str2}, 2));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            return str5;
        }
        if (iI0 == 1 && getStyle() == SportStatDataCard.Style.WEEK) {
            String string6 = context.getString(R$string.sport_records_stat_speed_up_week);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            StringCompanionObject stringCompanionObject7 = StringCompanionObject.INSTANCE;
            String str6 = String.format(Locale.getDefault(), string6, Arrays.copyOf(new Object[]{str, str2}, 2));
            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
            return str6;
        }
        if (iI0 == 1 && getStyle() == SportStatDataCard.Style.MONTH) {
            String string7 = context.getString(R$string.sport_records_stat_speed_up_month);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            StringCompanionObject stringCompanionObject8 = StringCompanionObject.INSTANCE;
            String str7 = String.format(Locale.getDefault(), string7, Arrays.copyOf(new Object[]{str, str2}, 2));
            Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
            return str7;
        }
        if (iI0 == 1 && getStyle() == SportStatDataCard.Style.YEAR) {
            String string8 = context.getString(R$string.sport_records_stat_speed_up_year);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            StringCompanionObject stringCompanionObject9 = StringCompanionObject.INSTANCE;
            String str8 = String.format(Locale.getDefault(), string8, Arrays.copyOf(new Object[]{str, str2}, 2));
            Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
            return str8;
        }
        if (iI0 == 0 && getStyle() == SportStatDataCard.Style.WEEK) {
            String string9 = context.getString(R$string.sport_records_stat_speed_flat_week);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            return string9;
        }
        if (iI0 == 0 && getStyle() == SportStatDataCard.Style.MONTH) {
            String string10 = context.getString(R$string.sport_records_stat_speed_flat_month);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            return string10;
        }
        if (iI0 != 0 || getStyle() != SportStatDataCard.Style.YEAR) {
            return "";
        }
        String string11 = context.getString(R$string.sport_records_stat_speed_flat_year);
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        return string11;
    }

    public final long k0(Double value) {
        if (value == null || value.doubleValue() <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            return 0L;
        }
        return nv8.a((long) fwk.k(value.doubleValue()));
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    public int y(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getColor(R$color.sports_86D81E);
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public List<TimeStampedData> z() {
        List<Pair<Long, Double>> listB = this.statCardBean.b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(new TimeStampedData(((Number) ((Pair) it.next()).getFirst()).longValue(), k0((Double) r2.getSecond())));
        }
        return arrayList;
    }
}
