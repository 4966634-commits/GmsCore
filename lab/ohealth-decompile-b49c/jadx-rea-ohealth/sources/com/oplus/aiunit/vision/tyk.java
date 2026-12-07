package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sports.cast.data.SportPrimaryMetric;
import com.heytap.sports.cast.data.SportRealtimeMetric;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b \u0010\u001eJ\u001f\u0010$\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0006H\u0000¢\u0006\u0004\b$\u0010%J)\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004¢\u0006\u0004\b'\u0010(J5\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b*\u0010\u001eJ)\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u0004¢\u0006\u0004\b,\u0010(J)\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0004¢\u0006\u0004\b.\u0010(J)\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0004¢\u0006\u0004\b0\u0010(J\u001f\u00101\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b1\u0010\tJ\u0017\u00102\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b2\u0010\u000bJ7\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00104\u001a\u0002032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b5\u00106¨\u00067"}, d2 = {"Lcom/oplus/aiunit/vision/tyk;", "", "<init>", "()V", "", "sportMode", "", "isFatBurnMode", CmcdData.STREAMING_FORMAT_SS, "(IZ)Z", "u", "(I)Z", "Lcom/heytap/sports/cast/data/SportPrimaryMetric;", "r", "(IZ)Lcom/heytap/sports/cast/data/SportPrimaryMetric;", "distanceM", "Lkotlin/Triple;", "", CmcdData.STREAMING_FORMAT_HLS, "(IIZ)Lkotlin/Triple;", "caloriesStr", "Lkotlin/Pair;", "c", "(Ljava/lang/String;)Lkotlin/Pair;", RecordCombinedLineChart.KEY_PACE, "metricBritish", "k", "(IILjava/lang/Boolean;Z)Lkotlin/Pair;", "paceSecondsPerKm", CmcdData.OBJECT_TYPE_MANIFEST, "(IILjava/lang/Boolean;)Lkotlin/Pair;", "speedTenthsKmPerHour", "n", "", "paceSeconds", "british", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JZ)J", DBTableConstants.DBSportDetailTable.STEPS, TtmlNode.TAG_P, "(II)Lkotlin/Pair;", "cumulativeAscent", "f", "floorCount", "j", "cadenceRpm", "e", "trips", "q", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "d", "", "speedKmPerHour", "b", "(IDLjava/lang/Boolean;)Lkotlin/Pair;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class tyk {

    @NotNull
    public static final tyk a = new tyk();

    public static /* synthetic */ Pair g(tyk tykVar, int i, int i2, Boolean bool, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            bool = null;
        }
        return tykVar.f(i, i2, bool);
    }

    public static /* synthetic */ Pair l(tyk tykVar, int i, int i2, Boolean bool, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            bool = null;
        }
        if ((i3 & 8) != 0) {
            z = false;
        }
        return tykVar.k(i, i2, bool, z);
    }

    public static /* synthetic */ Pair o(tyk tykVar, int i, int i2, Boolean bool, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            bool = null;
        }
        return tykVar.n(i, i2, bool);
    }

    public static /* synthetic */ boolean t(tyk tykVar, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return tykVar.s(i, z);
    }

    public final long a(long paceSeconds, boolean british) {
        int i = british ? 180 : 120;
        int i2 = british ? 3600 : 3000;
        long j = i;
        if (paceSeconds < j) {
            return j;
        }
        long j2 = i2;
        return paceSeconds > j2 ? j2 : paceSeconds;
    }

    public final Pair<Boolean, String> b(int sportMode, double speedKmPerHour, Boolean metricBritish) {
        double d;
        double dCoerceAtMost;
        if (sportMode == 3) {
            d = 99.9d;
        } else {
            if (sportMode != 705) {
                return new Pair<>(Boolean.FALSE, "--");
            }
            d = 255.0d;
        }
        if (speedKmPerHour <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            return new Pair<>(Boolean.TRUE, "--");
        }
        if (metricBritish != null ? metricBritish.booleanValue() : fwk.L()) {
            double d2 = sportMode == 705 ? 160.0d : 62.5d;
            Double dQ = fwk.q(Double.valueOf(speedKmPerHour));
            if (dQ != null) {
                speedKmPerHour = dQ.doubleValue();
            }
            dCoerceAtMost = RangesKt.coerceAtMost(speedKmPerHour, d2);
        } else {
            dCoerceAtMost = RangesKt.coerceAtMost(speedKmPerHour, d);
        }
        return new Pair<>(Boolean.TRUE, d3d.a(1, dCoerceAtMost));
    }

    @NotNull
    public final Pair<String, String> c(@NotNull String caloriesStr) {
        Intrinsics.checkNotNullParameter(caloriesStr, "caloriesStr");
        Integer intOrNull = StringsKt.toIntOrNull(caloriesStr);
        int iE = fwk.e(intOrNull != null ? intOrNull.intValue() : 0);
        return new Pair<>(String.valueOf(iE), e13.a.a(iE));
    }

    public final boolean d(int sportMode) {
        return bfk.j(sportMode) || bfk.m(sportMode) || sportMode == 3 || sportMode == 705 || sportMode == 36 || sportMode == 37 || sportMode == 506 || sportMode == 505 || sportMode == 905 || sportMode == 234 || sportMode == 1001 || sportMode == 1002;
    }

    @NotNull
    public final Pair<Boolean, String> e(int sportMode, int cadenceRpm) {
        return sportMode != 32 ? new Pair<>(Boolean.FALSE, "--") : cadenceRpm <= 0 ? new Pair<>(Boolean.TRUE, "--") : new Pair<>(Boolean.TRUE, String.valueOf(cadenceRpm));
    }

    @NotNull
    public final Pair<Boolean, String> f(int sportMode, int cumulativeAscent, @Nullable Boolean metricBritish) {
        if (sportMode != 5 && sportMode != 506 && sportMode != 36 && sportMode != 37) {
            return new Pair<>(Boolean.FALSE, "--");
        }
        int iFloor = cumulativeAscent / 10;
        if (metricBritish == null) {
            iFloor = fwk.h(iFloor);
        } else if (Intrinsics.areEqual(metricBritish, Boolean.TRUE)) {
            iFloor = (int) Math.floor(iFloor * 3.2808399d);
        } else if (!Intrinsics.areEqual(metricBritish, Boolean.FALSE)) {
            throw new NoWhenBranchMatchedException();
        }
        return new Pair<>(Boolean.TRUE, String.valueOf(iFloor));
    }

    @NotNull
    public final Triple<Boolean, String, String> h(int sportMode, int distanceM, boolean isFatBurnMode) {
        if (!s(sportMode, isFatBurnMode)) {
            return new Triple<>(Boolean.FALSE, "", "");
        }
        if (!d(sportMode)) {
            if (!bfk.l(sportMode)) {
                return new Triple<>(Boolean.FALSE, "", "");
            }
            int iJ = fwk.j(distanceM);
            return new Triple<>(Boolean.TRUE, String.valueOf(iJ), e13.a.c(iJ));
        }
        BigDecimal scale = new BigDecimal(fwk.c(Double.valueOf(distanceM / 1000.0d)).toString()).setScale(2, RoundingMode.DOWN);
        String strB = e13.a.b();
        Boolean bool = Boolean.TRUE;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(scale.doubleValue())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return new Triple<>(bool, str, strB);
    }

    public final boolean i(int sportMode, boolean isFatBurnMode) {
        sjk sjkVar = sjk.a;
        return sjkVar.o(sportMode, SportRealtimeMetric.FAT_GRAMS, isFatBurnMode) && sjkVar.o(sportMode, SportRealtimeMetric.CARBOHYDRATE_GRAMS, isFatBurnMode);
    }

    @NotNull
    public final Pair<Boolean, String> j(int sportMode, int floorCount) {
        return sportMode == 5 ? new Pair<>(Boolean.TRUE, String.valueOf(RangesKt.coerceAtLeast(floorCount, 0))) : new Pair<>(Boolean.FALSE, "--");
    }

    @NotNull
    public final Pair<Boolean, String> k(int sportMode, int pace, @Nullable Boolean metricBritish, boolean isFatBurnMode) {
        if (isFatBurnMode && (sportMode == 1001 || sportMode == 1002)) {
            return new Pair<>(Boolean.FALSE, "--'--\"");
        }
        if (bfk.l(sportMode)) {
            if (pace <= 0) {
                return new Pair<>(Boolean.TRUE, "--'--\"");
            }
            return new Pair<>(Boolean.TRUE, thk.a(pace, metricBritish != null ? metricBritish.booleanValue() : fwk.L()));
        }
        if (!bfk.j(sportMode) && !bfk.m(sportMode) && sportMode != 36 && sportMode != 37 && sportMode != 506 && sportMode != 505 && sportMode != 1001 && sportMode != 1002) {
            return new Pair<>(Boolean.FALSE, "--'--\"");
        }
        if (pace <= 0) {
            return new Pair<>(Boolean.TRUE, "--'--\"");
        }
        boolean zBooleanValue = metricBritish != null ? metricBritish.booleanValue() : fwk.L();
        int iA = (int) a(zBooleanValue ? fwk.D(pace) : pace, zBooleanValue);
        Boolean bool = Boolean.TRUE;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%1$d'%2$02d\"", Arrays.copyOf(new Object[]{Integer.valueOf(iA / 60), Integer.valueOf(iA % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return new Pair<>(bool, str);
    }

    @NotNull
    public final Pair<Boolean, String> m(int sportMode, int paceSecondsPerKm, @Nullable Boolean metricBritish) {
        return b(sportMode, paceSecondsPerKm > 0 ? 3600.0d / paceSecondsPerKm : AudioStats.AUDIO_AMPLITUDE_NONE, metricBritish);
    }

    @NotNull
    public final Pair<Boolean, String> n(int sportMode, int speedTenthsKmPerHour, @Nullable Boolean metricBritish) {
        return b(sportMode, speedTenthsKmPerHour / 10.0d, metricBritish);
    }

    @NotNull
    public final Pair<Boolean, String> p(int sportMode, int steps) {
        return (bfk.j(sportMode) || bfk.m(sportMode) || sportMode == 36 || sportMode == 37 || sportMode == 506 || sportMode == 905 || sportMode == 234 || sportMode == 32) ? new Pair<>(Boolean.TRUE, String.valueOf(steps)) : new Pair<>(Boolean.FALSE, "--");
    }

    @NotNull
    public final Pair<Boolean, String> q(int sportMode, int trips) {
        return sportMode != 705 ? new Pair<>(Boolean.FALSE, "--") : new Pair<>(Boolean.TRUE, String.valueOf(RangesKt.coerceAtLeast(trips, 0)));
    }

    @NotNull
    public final SportPrimaryMetric r(int sportMode, boolean isFatBurnMode) {
        return isFatBurnMode ? SportPrimaryMetric.HEART_RATE : t(this, sportMode, false, 2, null) ? SportPrimaryMetric.DISTANCE : SportPrimaryMetric.DURATION;
    }

    public final boolean s(int sportMode, boolean isFatBurnMode) {
        if (isFatBurnMode && (sportMode == 1001 || sportMode == 1002)) {
            return false;
        }
        return d(sportMode) || bfk.l(sportMode);
    }

    public final boolean u(int sportMode) {
        return orn.a.a(sportMode);
    }
}
