package com.heytap.sports.realtimeui;

import androidx.health.connect.client.records.metadata.DeviceTypes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;", "", "<init>", "(Ljava/lang/String;I)V", DeviceTypes.PHONE, "TABLET", "TABLET_PORTRAIT", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RealtimeLayoutProfile {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RealtimeLayoutProfile[] $VALUES;
    public static final RealtimeLayoutProfile PHONE = new RealtimeLayoutProfile(DeviceTypes.PHONE, 0);
    public static final RealtimeLayoutProfile TABLET = new RealtimeLayoutProfile("TABLET", 1);
    public static final RealtimeLayoutProfile TABLET_PORTRAIT = new RealtimeLayoutProfile("TABLET_PORTRAIT", 2);

    private static final /* synthetic */ RealtimeLayoutProfile[] $values() {
        return new RealtimeLayoutProfile[]{PHONE, TABLET, TABLET_PORTRAIT};
    }

    static {
        RealtimeLayoutProfile[] realtimeLayoutProfileArr$values = $values();
        $VALUES = realtimeLayoutProfileArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(realtimeLayoutProfileArr$values);
    }

    private RealtimeLayoutProfile(String str, int i) {
    }

    @NotNull
    public static EnumEntries<RealtimeLayoutProfile> getEntries() {
        return $ENTRIES;
    }

    public static RealtimeLayoutProfile valueOf(String str) {
        return (RealtimeLayoutProfile) Enum.valueOf(RealtimeLayoutProfile.class, str);
    }

    public static RealtimeLayoutProfile[] values() {
        return (RealtimeLayoutProfile[]) $VALUES.clone();
    }
}
