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
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import com.oplus.aiunit.vision.zpk;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\nJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b'\u0010(R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/heytap/sports/record/stat/card/e;", "Lcom/heytap/sports/record/stat/card/SportStatDataCard;", "Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;", "style", "Lcom/oplus/aiunit/vision/lpk;", "statCardBean", "<init>", "(Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;Lcom/oplus/aiunit/vision/lpk;)V", "", "h0", "()[F", "", "curData", "lastData", "Landroid/content/Context;", "context", "", "g0", "(Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;DDLandroid/content/Context;)Ljava/lang/String;", "Q", "(Landroid/content/Context;)Ljava/lang/String;", "S", "N", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()J", ExifInterface.GPS_DIRECTION_TRUE, "", "y", "(Landroid/content/Context;)I", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "z", "()Ljava/util/List;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "K", "(Lcom/github/mikephil/charting/data/Entry;Landroid/content/Context;)Ljava/lang/String;", "time", "j0", "(JLandroid/content/Context;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/lpk;", "getStatCardBean", "()Lcom/oplus/aiunit/vision/lpk;", "setStatCardBean", "(Lcom/oplus/aiunit/vision/lpk;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class e extends SportStatDataCard {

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
    public e(@NotNull SportStatDataCard.Style style, @NotNull SportStatCardBean statCardBean) {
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
        if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
            int i = a.$EnumSwitchMapping$0[style.ordinal()];
            string = i != 1 ? i != 2 ? context.getString(R$string.sports_compare_lastyear_up_minute, strH) : context.getString(R$string.sports_compare_lastmonth_up_minute, strH) : context.getString(R$string.sports_compare_lastweek_up_minute, strH);
        } else if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
            int i2 = a.$EnumSwitchMapping$0[style.ordinal()];
            string = i2 != 1 ? i2 != 2 ? context.getString(R$string.sports_compare_lastyear_down_minute, strH) : context.getString(R$string.sports_compare_lastmonth_down_minute, strH) : context.getString(R$string.sports_compare_lastweek_down_minute, strH);
        } else {
            int i3 = a.$EnumSwitchMapping$0[style.ordinal()];
            string = i3 != 1 ? i3 != 2 ? context.getString(R$string.sports_compare_lastyear_flat) : context.getString(R$string.sports_compare_lastmonth_flat) : context.getString(R$string.sports_compare_lastweek_flat);
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    private final float[] h0() {
        HealthTimeXBarChart mChart = getMChart();
        if (mChart != null) {
            mChart.setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.k8k
                @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
                public final String getAxisLabel(int i, double d) {
                    return com.heytap.sports.record.stat.card.e.i0(i, d);
                }
            });
        }
        if (L(this.statCardBean) <= 0) {
            return new float[]{0.0f, 3600000.0f, 7200000.0f};
        }
        int iL = L(this.statCardBean) / 60000;
        int i = 60;
        if (iL > 60) {
            if (61 <= iL && iL < 121) {
                i = 120;
            } else if (121 <= iL && iL < 241) {
                i = 240;
            } else if (241 <= iL && iL < 481) {
                i = DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_WIDTH;
            } else if (481 <= iL && iL < 961) {
                i = 960;
            } else if (961 <= iL && iL < 2001) {
                i = 2000;
            } else if (2001 <= iL && iL < 4001) {
                i = 4000;
            } else if (4001 <= iL && iL < 8001) {
                i = 8000;
            } else if (8001 > iL || iL >= 15001) {
                if (iL % 10000 != 0) {
                    iL = (int) (((float) Math.ceil(iL / 10000.0f)) * 10000);
                }
                i = iL;
            } else {
                i = 15000;
            }
        }
        return new float[]{0.0f, r4 / 2, i * 60000};
    }

    public static final String i0(int i, double d) {
        return c3d.h((int) (d / 60000));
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
        return j0((long) entry.getY(), context);
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public String N(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        zpk.Companion companion = zpk.INSTANCE;
        double dB = companion.b(P(this.statCardBean), this.statCardBean.getCardType());
        Double lastTotalValue = this.statCardBean.getLastTotalValue();
        return g0(getStyle(), dB, companion.b(lastTotalValue != null ? lastTotalValue.doubleValue() : AudioStats.AUDIO_AMPLITUDE_NONE, this.statCardBean.getCardType()), context);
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
        double dP = P(this.statCardBean);
        if (dP > AudioStats.AUDIO_AMPLITUDE_NONE) {
            return j0((long) dP, context);
        }
        String string = context.getString(R$string.sports_no_data);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public float[] T() {
        return h0();
    }

    public final String j0(long time, Context context) {
        int i = (int) (time / 3600000);
        int i2 = (int) ((time / 60000) % 60);
        if (i <= 0) {
            String string = context.getString(R$string.sports_record_recovery_time_unit_min);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(string, Arrays.copyOf(new Object[]{c3d.h(i2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (i2 == 0) {
            String string2 = context.getString(R$string.sports_record_recovery_time_unit_hour);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{c3d.h(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        String string3 = context.getString(R$string.sports_record_recovery_time_unit_hour_min);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String str3 = String.format(string3, Arrays.copyOf(new Object[]{c3d.h(i), c3d.h(i2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    public int y(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getColor(R$color.sports_86D81E);
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public List<TimeStampedData> z() {
        return w(this.statCardBean);
    }
}
