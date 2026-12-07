package com.heytap.sports.record.details.adapter;

import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "DILUTION_HEART_RATE", "DILUTION_FREQUENCY", "DILUTION_PACE", "DILUTION_ELEVATION", "DILUTION_STAMINA", "DILUTION_STRIDE", "DILUTION_RUNNINGPOWER", "DILUTION_ROWINGFREQ", "DILUTION_ELLIPTICALFREQ", "DILUTION_KM_SPEED", "DILUTION_COUNT_SPEED", "DILUTION_CLIMB_SPEED", "DILUTION_STROKE_SPEED", "DILUTION_SWIM_PACE", "DILUTION_TREADMILL_SLOPE", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ChartUiKey {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChartUiKey[] $VALUES;

    @NotNull
    private final String key;
    public static final ChartUiKey DILUTION_HEART_RATE = new ChartUiKey("DILUTION_HEART_RATE", 0, HeytapHealthParams.HEART_RATE);
    public static final ChartUiKey DILUTION_FREQUENCY = new ChartUiKey("DILUTION_FREQUENCY", 1, "FREQUENCY");
    public static final ChartUiKey DILUTION_PACE = new ChartUiKey("DILUTION_PACE", 2, "PACE");
    public static final ChartUiKey DILUTION_ELEVATION = new ChartUiKey("DILUTION_ELEVATION", 3, "ELEVATION");
    public static final ChartUiKey DILUTION_STAMINA = new ChartUiKey("DILUTION_STAMINA", 4, "STAMINA");
    public static final ChartUiKey DILUTION_STRIDE = new ChartUiKey("DILUTION_STRIDE", 5, "STRIDE");
    public static final ChartUiKey DILUTION_RUNNINGPOWER = new ChartUiKey("DILUTION_RUNNINGPOWER", 6, "RUNNINGPOWER");
    public static final ChartUiKey DILUTION_ROWINGFREQ = new ChartUiKey("DILUTION_ROWINGFREQ", 7, "ROWINGFREQ");
    public static final ChartUiKey DILUTION_ELLIPTICALFREQ = new ChartUiKey("DILUTION_ELLIPTICALFREQ", 8, "ELLIPTICALFREQ");
    public static final ChartUiKey DILUTION_KM_SPEED = new ChartUiKey("DILUTION_KM_SPEED", 9, "KM_SPEED");
    public static final ChartUiKey DILUTION_COUNT_SPEED = new ChartUiKey("DILUTION_COUNT_SPEED", 10, "COUNT_SPEED");
    public static final ChartUiKey DILUTION_CLIMB_SPEED = new ChartUiKey("DILUTION_CLIMB_SPEED", 11, "DILUTION_CLIMB_SPEED");
    public static final ChartUiKey DILUTION_STROKE_SPEED = new ChartUiKey("DILUTION_STROKE_SPEED", 12, "STROKE_SPEED");
    public static final ChartUiKey DILUTION_SWIM_PACE = new ChartUiKey("DILUTION_SWIM_PACE", 13, "SWIM_PACE");
    public static final ChartUiKey DILUTION_TREADMILL_SLOPE = new ChartUiKey("DILUTION_TREADMILL_SLOPE", 14, "TREADMILL_SLOPE");

    private static final /* synthetic */ ChartUiKey[] $values() {
        return new ChartUiKey[]{DILUTION_HEART_RATE, DILUTION_FREQUENCY, DILUTION_PACE, DILUTION_ELEVATION, DILUTION_STAMINA, DILUTION_STRIDE, DILUTION_RUNNINGPOWER, DILUTION_ROWINGFREQ, DILUTION_ELLIPTICALFREQ, DILUTION_KM_SPEED, DILUTION_COUNT_SPEED, DILUTION_CLIMB_SPEED, DILUTION_STROKE_SPEED, DILUTION_SWIM_PACE, DILUTION_TREADMILL_SLOPE};
    }

    static {
        ChartUiKey[] chartUiKeyArr$values = $values();
        $VALUES = chartUiKeyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(chartUiKeyArr$values);
    }

    private ChartUiKey(String str, int i, String str2) {
        this.key = str2;
    }

    @NotNull
    public static EnumEntries<ChartUiKey> getEntries() {
        return $ENTRIES;
    }

    public static ChartUiKey valueOf(String str) {
        return (ChartUiKey) Enum.valueOf(ChartUiKey.class, str);
    }

    public static ChartUiKey[] values() {
        return (ChartUiKey[]) $VALUES.clone();
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
