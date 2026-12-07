package com.heytap.sports.cast.watch.protocol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/StatsRecordCompletion;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "RECORD_FILE", "NO_RECORD", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class StatsRecordCompletion {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StatsRecordCompletion[] $VALUES;
    public static final StatsRecordCompletion NONE = new StatsRecordCompletion("NONE", 0);
    public static final StatsRecordCompletion RECORD_FILE = new StatsRecordCompletion("RECORD_FILE", 1);
    public static final StatsRecordCompletion NO_RECORD = new StatsRecordCompletion("NO_RECORD", 2);

    private static final /* synthetic */ StatsRecordCompletion[] $values() {
        return new StatsRecordCompletion[]{NONE, RECORD_FILE, NO_RECORD};
    }

    static {
        StatsRecordCompletion[] statsRecordCompletionArr$values = $values();
        $VALUES = statsRecordCompletionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(statsRecordCompletionArr$values);
    }

    private StatsRecordCompletion(String str, int i) {
    }

    @NotNull
    public static EnumEntries<StatsRecordCompletion> getEntries() {
        return $ENTRIES;
    }

    public static StatsRecordCompletion valueOf(String str) {
        return (StatsRecordCompletion) Enum.valueOf(StatsRecordCompletion.class, str);
    }

    public static StatsRecordCompletion[] values() {
        return (StatsRecordCompletion[]) $VALUES.clone();
    }
}
