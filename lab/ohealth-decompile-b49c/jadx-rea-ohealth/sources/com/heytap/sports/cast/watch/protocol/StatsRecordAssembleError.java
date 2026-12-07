package com.heytap.sports.cast.watch.protocol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/StatsRecordAssembleError;", "", "<init>", "(Ljava/lang/String;I)V", "INVALID_SESSION_ID", "LENGTH_MISMATCH", "CHUNK_TOO_LARGE", "EMPTY_SAVE_DATA", "CRC_MISMATCH", "PRE_END_PARSE_FAILED", "UNSUPPORTED_STAGE", "UNSUPPORTED_SAVE_TYPE", "UNEXPECTED_NOT_SAVE_DATA", "UNEXPECTED_INDEX", "SIZE_EXCEEDED", "CACHE_WRITE_FAILED", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class StatsRecordAssembleError {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StatsRecordAssembleError[] $VALUES;
    public static final StatsRecordAssembleError INVALID_SESSION_ID = new StatsRecordAssembleError("INVALID_SESSION_ID", 0);
    public static final StatsRecordAssembleError LENGTH_MISMATCH = new StatsRecordAssembleError("LENGTH_MISMATCH", 1);
    public static final StatsRecordAssembleError CHUNK_TOO_LARGE = new StatsRecordAssembleError("CHUNK_TOO_LARGE", 2);
    public static final StatsRecordAssembleError EMPTY_SAVE_DATA = new StatsRecordAssembleError("EMPTY_SAVE_DATA", 3);
    public static final StatsRecordAssembleError CRC_MISMATCH = new StatsRecordAssembleError("CRC_MISMATCH", 4);
    public static final StatsRecordAssembleError PRE_END_PARSE_FAILED = new StatsRecordAssembleError("PRE_END_PARSE_FAILED", 5);
    public static final StatsRecordAssembleError UNSUPPORTED_STAGE = new StatsRecordAssembleError("UNSUPPORTED_STAGE", 6);
    public static final StatsRecordAssembleError UNSUPPORTED_SAVE_TYPE = new StatsRecordAssembleError("UNSUPPORTED_SAVE_TYPE", 7);
    public static final StatsRecordAssembleError UNEXPECTED_NOT_SAVE_DATA = new StatsRecordAssembleError("UNEXPECTED_NOT_SAVE_DATA", 8);
    public static final StatsRecordAssembleError UNEXPECTED_INDEX = new StatsRecordAssembleError("UNEXPECTED_INDEX", 9);
    public static final StatsRecordAssembleError SIZE_EXCEEDED = new StatsRecordAssembleError("SIZE_EXCEEDED", 10);
    public static final StatsRecordAssembleError CACHE_WRITE_FAILED = new StatsRecordAssembleError("CACHE_WRITE_FAILED", 11);

    private static final /* synthetic */ StatsRecordAssembleError[] $values() {
        return new StatsRecordAssembleError[]{INVALID_SESSION_ID, LENGTH_MISMATCH, CHUNK_TOO_LARGE, EMPTY_SAVE_DATA, CRC_MISMATCH, PRE_END_PARSE_FAILED, UNSUPPORTED_STAGE, UNSUPPORTED_SAVE_TYPE, UNEXPECTED_NOT_SAVE_DATA, UNEXPECTED_INDEX, SIZE_EXCEEDED, CACHE_WRITE_FAILED};
    }

    static {
        StatsRecordAssembleError[] statsRecordAssembleErrorArr$values = $values();
        $VALUES = statsRecordAssembleErrorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(statsRecordAssembleErrorArr$values);
    }

    private StatsRecordAssembleError(String str, int i) {
    }

    @NotNull
    public static EnumEntries<StatsRecordAssembleError> getEntries() {
        return $ENTRIES;
    }

    public static StatsRecordAssembleError valueOf(String str) {
        return (StatsRecordAssembleError) Enum.valueOf(StatsRecordAssembleError.class, str);
    }

    public static StatsRecordAssembleError[] values() {
        return (StatsRecordAssembleError[]) $VALUES.clone();
    }
}
