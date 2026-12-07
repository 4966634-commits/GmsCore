package com.heytap.sports.record.stat.card;

import android.content.Context;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.sports.R$color;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.heytap.sports.record.stat.card.SportStatDataCard;
import com.oplus.aiunit.vision.SportStatCardBean;
import com.oplus.aiunit.vision.zpk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\nJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010%R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/heytap/sports/record/stat/card/f;", "Lcom/heytap/sports/record/stat/card/SportStatDataCard;", "Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;", "style", "Lcom/oplus/aiunit/vision/lpk;", "statCardBean", "<init>", "(Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;Lcom/oplus/aiunit/vision/lpk;)V", "", "g0", "()[F", "", "curData", "lastData", "Landroid/content/Context;", "context", "", "f0", "(Lcom/heytap/sports/record/stat/card/SportStatDataCard$Style;DDLandroid/content/Context;)Ljava/lang/String;", "Q", "(Landroid/content/Context;)Ljava/lang/String;", "S", "N", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()J", ExifInterface.GPS_DIRECTION_TRUE, "", "y", "(Landroid/content/Context;)I", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "z", "()Ljava/util/List;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "K", "(Lcom/github/mikephil/charting/data/Entry;Landroid/content/Context;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/lpk;", "getStatCardBean", "()Lcom/oplus/aiunit/vision/lpk;", "setStatCardBean", "(Lcom/oplus/aiunit/vision/lpk;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class f extends SportStatDataCard {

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
    public f(@NotNull SportStatDataCard.Style style, @NotNull SportStatCardBean statCardBean) {
        super(style);
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(statCardBean, "statCardBean");
        this.statCardBean = statCardBean;
    }

    private final String f0(SportStatDataCard.Style style, double curData, double lastData, Context context) {
        String string;
        if (curData <= AudioStats.AUDIO_AMPLITUDE_NONE || lastData <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            d0(false);
            return "";
        }
        double d = curData - lastData;
        if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
            int i = a.$EnumSwitchMapping$0[style.ordinal()];
            string = i != 1 ? i != 2 ? context.getResources().getQuantityString(R$plurals.sports_compare_lastyear_up_time, (int) d, Double.valueOf(d)) : context.getResources().getQuantityString(R$plurals.sports_compare_lastmonth_up_time, (int) d, Double.valueOf(d)) : context.getResources().getQuantityString(R$plurals.sports_compare_lastweek_up_time, (int) d, Double.valueOf(d));
        } else if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
            int i2 = a.$EnumSwitchMapping$0[style.ordinal()];
            string = i2 != 1 ? i2 != 2 ? context.getResources().getQuantityString(R$plurals.sports_compare_lastyear_down_time, (int) d, Double.valueOf(d)) : context.getResources().getQuantityString(R$plurals.sports_compare_lastmonth_down_time, (int) d, Double.valueOf(d)) : context.getResources().getQuantityString(R$plurals.sports_compare_lastweek_down_time, (int) d, Double.valueOf(d));
        } else {
            int i3 = a.$EnumSwitchMapping$0[style.ordinal()];
            string = i3 != 1 ? i3 != 2 ? context.getString(R$string.sports_compare_lastyear_flat) : context.getString(R$string.sports_compare_lastmonth_flat) : context.getString(R$string.sports_compare_lastweek_flat);
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    private final float[] g0() {
        if (L(this.statCardBean) <= 0) {
            return new float[]{0.0f, 100.0f, 200.0f};
        }
        int iL = L(this.statCardBean);
        int i = iL / 10;
        if (i != 0) {
            iL = (i + 1) * 10;
        }
        return new float[]{0.0f, r6 / 2, iL + 10};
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
        String strInvoke = H().invoke(Double.valueOf(entry.getY()));
        return ((Object) strInvoke) + context.getString(R$string.sports_swing_num_unit);
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public String N(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        double dP = P(this.statCardBean);
        Double lastTotalValue = this.statCardBean.getLastTotalValue();
        return f0(getStyle(), dP, lastTotalValue != null ? lastTotalValue.doubleValue() : AudioStats.AUDIO_AMPLITUDE_NONE, context);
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
        if (dP <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            String string = context.getString(R$string.sports_no_data);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String strInvoke = H().invoke(Double.valueOf(zpk.INSTANCE.b(dP, this.statCardBean.getCardType())));
        return ((Object) strInvoke) + context.getString(R$string.sports_swing_num_unit);
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public float[] T() {
        return g0();
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    public int y(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getColor(R$color.sports_amount_barcolor);
    }

    @Override // com.heytap.sports.record.stat.card.SportStatDataCard
    @NotNull
    public List<TimeStampedData> z() {
        return w(this.statCardBean);
    }
}
