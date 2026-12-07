package com.heytap.sports.cast.data;

import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/data/SportPrimaryMetric;", "", "<init>", "(Ljava/lang/String;I)V", "DISTANCE", "DURATION", HeytapHealthParams.HEART_RATE, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportPrimaryMetric {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportPrimaryMetric[] $VALUES;
    public static final SportPrimaryMetric DISTANCE = new SportPrimaryMetric("DISTANCE", 0);
    public static final SportPrimaryMetric DURATION = new SportPrimaryMetric("DURATION", 1);
    public static final SportPrimaryMetric HEART_RATE = new SportPrimaryMetric(HeytapHealthParams.HEART_RATE, 2);

    private static final /* synthetic */ SportPrimaryMetric[] $values() {
        return new SportPrimaryMetric[]{DISTANCE, DURATION, HEART_RATE};
    }

    static {
        SportPrimaryMetric[] sportPrimaryMetricArr$values = $values();
        $VALUES = sportPrimaryMetricArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportPrimaryMetricArr$values);
    }

    private SportPrimaryMetric(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportPrimaryMetric> getEntries() {
        return $ENTRIES;
    }

    public static SportPrimaryMetric valueOf(String str) {
        return (SportPrimaryMetric) Enum.valueOf(SportPrimaryMetric.class, str);
    }

    public static SportPrimaryMetric[] values() {
        return (SportPrimaryMetric[]) $VALUES.clone();
    }
}
