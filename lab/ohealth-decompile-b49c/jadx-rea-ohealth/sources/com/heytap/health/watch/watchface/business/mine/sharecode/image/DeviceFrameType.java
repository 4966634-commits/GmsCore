package com.heytap.health.watch.watchface.business.mine.sharecode.image;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/image/DeviceFrameType;", "", "<init>", "(Ljava/lang/String;I)V", "SQUARE", "ROUND", "GENERIC", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class DeviceFrameType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DeviceFrameType[] $VALUES;
    public static final DeviceFrameType SQUARE = new DeviceFrameType("SQUARE", 0);
    public static final DeviceFrameType ROUND = new DeviceFrameType("ROUND", 1);
    public static final DeviceFrameType GENERIC = new DeviceFrameType("GENERIC", 2);

    private static final /* synthetic */ DeviceFrameType[] $values() {
        return new DeviceFrameType[]{SQUARE, ROUND, GENERIC};
    }

    static {
        DeviceFrameType[] deviceFrameTypeArr$values = $values();
        $VALUES = deviceFrameTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(deviceFrameTypeArr$values);
    }

    private DeviceFrameType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<DeviceFrameType> getEntries() {
        return $ENTRIES;
    }

    public static DeviceFrameType valueOf(String str) {
        return (DeviceFrameType) Enum.valueOf(DeviceFrameType.class, str);
    }

    public static DeviceFrameType[] values() {
        return (DeviceFrameType[]) $VALUES.clone();
    }
}
