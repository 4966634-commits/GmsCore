package com.heytap.sports.cast.watch.routing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sports/cast/watch/routing/RejectReason;", "", "<init>", "(Ljava/lang/String;I)V", "BUSY_OTHER_ENDPOINT", "SECONDARY_PHONE_FORBIDDEN", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RejectReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RejectReason[] $VALUES;
    public static final RejectReason BUSY_OTHER_ENDPOINT = new RejectReason("BUSY_OTHER_ENDPOINT", 0);
    public static final RejectReason SECONDARY_PHONE_FORBIDDEN = new RejectReason("SECONDARY_PHONE_FORBIDDEN", 1);

    private static final /* synthetic */ RejectReason[] $values() {
        return new RejectReason[]{BUSY_OTHER_ENDPOINT, SECONDARY_PHONE_FORBIDDEN};
    }

    static {
        RejectReason[] rejectReasonArr$values = $values();
        $VALUES = rejectReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(rejectReasonArr$values);
    }

    private RejectReason(String str, int i) {
    }

    @NotNull
    public static EnumEntries<RejectReason> getEntries() {
        return $ENTRIES;
    }

    public static RejectReason valueOf(String str) {
        return (RejectReason) Enum.valueOf(RejectReason.class, str);
    }

    public static RejectReason[] values() {
        return (RejectReason[]) $VALUES.clone();
    }
}
