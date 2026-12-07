package com.heytap.sports.move.moving;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/move/moving/MetricKey;", "", "<init>", "(Ljava/lang/String;I)V", "DISTANCE", "DURATION", "CALORIES", "STEPS", "PACE", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
final class MetricKey {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MetricKey[] $VALUES;
    public static final MetricKey DISTANCE = new MetricKey("DISTANCE", 0);
    public static final MetricKey DURATION = new MetricKey("DURATION", 1);
    public static final MetricKey CALORIES = new MetricKey("CALORIES", 2);
    public static final MetricKey STEPS = new MetricKey("STEPS", 3);
    public static final MetricKey PACE = new MetricKey("PACE", 4);

    private static final /* synthetic */ MetricKey[] $values() {
        return new MetricKey[]{DISTANCE, DURATION, CALORIES, STEPS, PACE};
    }

    static {
        MetricKey[] metricKeyArr$values = $values();
        $VALUES = metricKeyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(metricKeyArr$values);
    }

    private MetricKey(String str, int i) {
    }

    @NotNull
    public static EnumEntries<MetricKey> getEntries() {
        return $ENTRIES;
    }

    public static MetricKey valueOf(String str) {
        return (MetricKey) Enum.valueOf(MetricKey.class, str);
    }

    public static MetricKey[] values() {
        return (MetricKey[]) $VALUES.clone();
    }
}
