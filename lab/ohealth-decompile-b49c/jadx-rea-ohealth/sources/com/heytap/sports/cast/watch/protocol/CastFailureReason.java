package com.heytap.sports.cast.watch.protocol;

import com.google.android.libraries.wear.companion.odsa.push.esfcm.zza;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/CastFailureReason;", "", "<init>", "(Ljava/lang/String;I)V", "ALREADY_RECORDING", "IN_LOCKED", "LACK_PERMISSION", "LOCATION_DISABLED", "UNSUPPORTED", zza.zzb.zzh, "REMOTE_REJECTED", "UNKNOWN", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CastFailureReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CastFailureReason[] $VALUES;
    public static final CastFailureReason ALREADY_RECORDING = new CastFailureReason("ALREADY_RECORDING", 0);
    public static final CastFailureReason IN_LOCKED = new CastFailureReason("IN_LOCKED", 1);
    public static final CastFailureReason LACK_PERMISSION = new CastFailureReason("LACK_PERMISSION", 2);
    public static final CastFailureReason LOCATION_DISABLED = new CastFailureReason("LOCATION_DISABLED", 3);
    public static final CastFailureReason UNSUPPORTED = new CastFailureReason("UNSUPPORTED", 4);
    public static final CastFailureReason TIMEOUT = new CastFailureReason(zza.zzb.zzh, 5);
    public static final CastFailureReason REMOTE_REJECTED = new CastFailureReason("REMOTE_REJECTED", 6);
    public static final CastFailureReason UNKNOWN = new CastFailureReason("UNKNOWN", 7);

    private static final /* synthetic */ CastFailureReason[] $values() {
        return new CastFailureReason[]{ALREADY_RECORDING, IN_LOCKED, LACK_PERMISSION, LOCATION_DISABLED, UNSUPPORTED, TIMEOUT, REMOTE_REJECTED, UNKNOWN};
    }

    static {
        CastFailureReason[] castFailureReasonArr$values = $values();
        $VALUES = castFailureReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(castFailureReasonArr$values);
    }

    private CastFailureReason(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CastFailureReason> getEntries() {
        return $ENTRIES;
    }

    public static CastFailureReason valueOf(String str) {
        return (CastFailureReason) Enum.valueOf(CastFailureReason.class, str);
    }

    public static CastFailureReason[] values() {
        return (CastFailureReason[]) $VALUES.clone();
    }
}
