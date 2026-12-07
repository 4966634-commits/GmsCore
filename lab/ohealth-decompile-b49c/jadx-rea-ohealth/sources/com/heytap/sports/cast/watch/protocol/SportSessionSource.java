package com.heytap.sports.cast.watch.protocol;

import androidx.health.connect.client.records.metadata.DeviceTypes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;", "", "<init>", "(Ljava/lang/String;I)V", DeviceTypes.WATCH, DeviceTypes.PHONE, "SECONDARY_PHONE", "TABLET", "UNKNOWN", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportSessionSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportSessionSource[] $VALUES;
    public static final SportSessionSource WATCH = new SportSessionSource(DeviceTypes.WATCH, 0);
    public static final SportSessionSource PHONE = new SportSessionSource(DeviceTypes.PHONE, 1);
    public static final SportSessionSource SECONDARY_PHONE = new SportSessionSource("SECONDARY_PHONE", 2);
    public static final SportSessionSource TABLET = new SportSessionSource("TABLET", 3);
    public static final SportSessionSource UNKNOWN = new SportSessionSource("UNKNOWN", 4);

    private static final /* synthetic */ SportSessionSource[] $values() {
        return new SportSessionSource[]{WATCH, PHONE, SECONDARY_PHONE, TABLET, UNKNOWN};
    }

    static {
        SportSessionSource[] sportSessionSourceArr$values = $values();
        $VALUES = sportSessionSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportSessionSourceArr$values);
    }

    private SportSessionSource(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportSessionSource> getEntries() {
        return $ENTRIES;
    }

    public static SportSessionSource valueOf(String str) {
        return (SportSessionSource) Enum.valueOf(SportSessionSource.class, str);
    }

    public static SportSessionSource[] values() {
        return (SportSessionSource[]) $VALUES.clone();
    }
}
