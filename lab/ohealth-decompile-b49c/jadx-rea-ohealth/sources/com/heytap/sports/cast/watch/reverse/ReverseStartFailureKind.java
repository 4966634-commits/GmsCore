package com.heytap.sports.cast.watch.reverse;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/watch/reverse/ReverseStartFailureKind;", "", "<init>", "(Ljava/lang/String;I)V", "WATCH_ALREADY_RECORDING", "RETRYABLE_ON_PHONE", "UNSUPPORTED_LINKAGE", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ReverseStartFailureKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ReverseStartFailureKind[] $VALUES;
    public static final ReverseStartFailureKind WATCH_ALREADY_RECORDING = new ReverseStartFailureKind("WATCH_ALREADY_RECORDING", 0);
    public static final ReverseStartFailureKind RETRYABLE_ON_PHONE = new ReverseStartFailureKind("RETRYABLE_ON_PHONE", 1);
    public static final ReverseStartFailureKind UNSUPPORTED_LINKAGE = new ReverseStartFailureKind("UNSUPPORTED_LINKAGE", 2);

    private static final /* synthetic */ ReverseStartFailureKind[] $values() {
        return new ReverseStartFailureKind[]{WATCH_ALREADY_RECORDING, RETRYABLE_ON_PHONE, UNSUPPORTED_LINKAGE};
    }

    static {
        ReverseStartFailureKind[] reverseStartFailureKindArr$values = $values();
        $VALUES = reverseStartFailureKindArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(reverseStartFailureKindArr$values);
    }

    private ReverseStartFailureKind(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ReverseStartFailureKind> getEntries() {
        return $ENTRIES;
    }

    public static ReverseStartFailureKind valueOf(String str) {
        return (ReverseStartFailureKind) Enum.valueOf(ReverseStartFailureKind.class, str);
    }

    public static ReverseStartFailureKind[] values() {
        return (ReverseStartFailureKind[]) $VALUES.clone();
    }
}
