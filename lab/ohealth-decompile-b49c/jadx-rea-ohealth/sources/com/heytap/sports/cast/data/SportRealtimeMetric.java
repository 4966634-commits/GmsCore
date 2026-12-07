package com.heytap.sports.cast.data;

import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/sports/cast/data/SportRealtimeMetric;", "", "<init>", "(Ljava/lang/String;I)V", "DURATION", "DISTANCE", HeytapHealthParams.HEART_RATE, "PACE", "SPEED", "CALORIES", "CADENCE", "CUMULATIVE_ASCENT", "FAT_GRAMS", "CARBOHYDRATE_GRAMS", "STEPS", "FLOORS", "TRIPS", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportRealtimeMetric {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportRealtimeMetric[] $VALUES;
    public static final SportRealtimeMetric DURATION = new SportRealtimeMetric("DURATION", 0);
    public static final SportRealtimeMetric DISTANCE = new SportRealtimeMetric("DISTANCE", 1);
    public static final SportRealtimeMetric HEART_RATE = new SportRealtimeMetric(HeytapHealthParams.HEART_RATE, 2);
    public static final SportRealtimeMetric PACE = new SportRealtimeMetric("PACE", 3);
    public static final SportRealtimeMetric SPEED = new SportRealtimeMetric("SPEED", 4);
    public static final SportRealtimeMetric CALORIES = new SportRealtimeMetric("CALORIES", 5);
    public static final SportRealtimeMetric CADENCE = new SportRealtimeMetric("CADENCE", 6);
    public static final SportRealtimeMetric CUMULATIVE_ASCENT = new SportRealtimeMetric("CUMULATIVE_ASCENT", 7);
    public static final SportRealtimeMetric FAT_GRAMS = new SportRealtimeMetric("FAT_GRAMS", 8);
    public static final SportRealtimeMetric CARBOHYDRATE_GRAMS = new SportRealtimeMetric("CARBOHYDRATE_GRAMS", 9);
    public static final SportRealtimeMetric STEPS = new SportRealtimeMetric("STEPS", 10);
    public static final SportRealtimeMetric FLOORS = new SportRealtimeMetric("FLOORS", 11);
    public static final SportRealtimeMetric TRIPS = new SportRealtimeMetric("TRIPS", 12);

    private static final /* synthetic */ SportRealtimeMetric[] $values() {
        return new SportRealtimeMetric[]{DURATION, DISTANCE, HEART_RATE, PACE, SPEED, CALORIES, CADENCE, CUMULATIVE_ASCENT, FAT_GRAMS, CARBOHYDRATE_GRAMS, STEPS, FLOORS, TRIPS};
    }

    static {
        SportRealtimeMetric[] sportRealtimeMetricArr$values = $values();
        $VALUES = sportRealtimeMetricArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportRealtimeMetricArr$values);
    }

    private SportRealtimeMetric(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportRealtimeMetric> getEntries() {
        return $ENTRIES;
    }

    public static SportRealtimeMetric valueOf(String str) {
        return (SportRealtimeMetric) Enum.valueOf(SportRealtimeMetric.class, str);
    }

    public static SportRealtimeMetric[] values() {
        return (SportRealtimeMetric[]) $VALUES.clone();
    }
}
