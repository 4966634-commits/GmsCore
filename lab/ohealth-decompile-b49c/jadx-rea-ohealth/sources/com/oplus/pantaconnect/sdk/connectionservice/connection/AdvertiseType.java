package com.oplus.pantaconnect.sdk.connectionservice.connection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/AdvertiseType;", "", "(Ljava/lang/String;I)V", "DISCOVERY_MODEL_ID", "FAST_PAIR_MODEL_ID", "FAST_PAIR_ACCOUNT", "FAST_PAIR_DEVICE_ID", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class AdvertiseType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdvertiseType[] $VALUES;
    public static final AdvertiseType DISCOVERY_MODEL_ID = new AdvertiseType("DISCOVERY_MODEL_ID", 0);
    public static final AdvertiseType FAST_PAIR_MODEL_ID = new AdvertiseType("FAST_PAIR_MODEL_ID", 1);
    public static final AdvertiseType FAST_PAIR_ACCOUNT = new AdvertiseType("FAST_PAIR_ACCOUNT", 2);
    public static final AdvertiseType FAST_PAIR_DEVICE_ID = new AdvertiseType("FAST_PAIR_DEVICE_ID", 3);

    private static final /* synthetic */ AdvertiseType[] $values() {
        return new AdvertiseType[]{DISCOVERY_MODEL_ID, FAST_PAIR_MODEL_ID, FAST_PAIR_ACCOUNT, FAST_PAIR_DEVICE_ID};
    }

    static {
        AdvertiseType[] advertiseTypeArr$values = $values();
        $VALUES = advertiseTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(advertiseTypeArr$values);
    }

    private AdvertiseType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<AdvertiseType> getEntries() {
        return $ENTRIES;
    }

    public static AdvertiseType valueOf(String str) {
        return (AdvertiseType) Enum.valueOf(AdvertiseType.class, str);
    }

    public static AdvertiseType[] values() {
        return (AdvertiseType[]) $VALUES.clone();
    }
}
