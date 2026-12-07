package com.heytap.sports.cast.watch.routing;

import androidx.health.connect.client.records.metadata.DeviceTypes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", DeviceTypes.PHONE, "TABLET", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CastEndpoint {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CastEndpoint[] $VALUES;
    public static final CastEndpoint NONE = new CastEndpoint("NONE", 0);
    public static final CastEndpoint PHONE = new CastEndpoint(DeviceTypes.PHONE, 1);
    public static final CastEndpoint TABLET = new CastEndpoint("TABLET", 2);

    private static final /* synthetic */ CastEndpoint[] $values() {
        return new CastEndpoint[]{NONE, PHONE, TABLET};
    }

    static {
        CastEndpoint[] castEndpointArr$values = $values();
        $VALUES = castEndpointArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(castEndpointArr$values);
    }

    private CastEndpoint(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CastEndpoint> getEntries() {
        return $ENTRIES;
    }

    public static CastEndpoint valueOf(String str) {
        return (CastEndpoint) Enum.valueOf(CastEndpoint.class, str);
    }

    public static CastEndpoint[] values() {
        return (CastEndpoint[]) $VALUES.clone();
    }
}
