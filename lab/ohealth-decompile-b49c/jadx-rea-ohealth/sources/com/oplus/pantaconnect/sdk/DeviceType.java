package com.oplus.pantaconnect.sdk;

import androidx.health.connect.client.records.metadata.DeviceTypes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/pantaconnect/sdk/DeviceType;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "ALL", "SMART_WATCH", "TWS_HEADPHONES", "NECK_MOUNTED_HEADPHONES", "TV", "PC", "BRACELET", DeviceTypes.PHONE, "PAD", "MACBOOK", "IMAC", "IPHONE", "APPLE_WATCH", "UNSPECIFIED", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class DeviceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DeviceType[] $VALUES;
    private final int type;
    public static final DeviceType ALL = new DeviceType("ALL", 0, 0);
    public static final DeviceType SMART_WATCH = new DeviceType("SMART_WATCH", 1, 1);
    public static final DeviceType TWS_HEADPHONES = new DeviceType("TWS_HEADPHONES", 2, 3);
    public static final DeviceType NECK_MOUNTED_HEADPHONES = new DeviceType("NECK_MOUNTED_HEADPHONES", 3, 4);
    public static final DeviceType TV = new DeviceType("TV", 4, 5);
    public static final DeviceType PC = new DeviceType("PC", 5, 6);
    public static final DeviceType BRACELET = new DeviceType("BRACELET", 6, 7);
    public static final DeviceType PHONE = new DeviceType(DeviceTypes.PHONE, 7, 8);
    public static final DeviceType PAD = new DeviceType("PAD", 8, 10);
    public static final DeviceType MACBOOK = new DeviceType("MACBOOK", 9, 11);
    public static final DeviceType IMAC = new DeviceType("IMAC", 10, 12);
    public static final DeviceType IPHONE = new DeviceType("IPHONE", 11, 13);
    public static final DeviceType APPLE_WATCH = new DeviceType("APPLE_WATCH", 12, 14);
    public static final DeviceType UNSPECIFIED = new DeviceType("UNSPECIFIED", 13, -82);

    private static final /* synthetic */ DeviceType[] $values() {
        return new DeviceType[]{ALL, SMART_WATCH, TWS_HEADPHONES, NECK_MOUNTED_HEADPHONES, TV, PC, BRACELET, PHONE, PAD, MACBOOK, IMAC, IPHONE, APPLE_WATCH, UNSPECIFIED};
    }

    static {
        DeviceType[] deviceTypeArr$values = $values();
        $VALUES = deviceTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(deviceTypeArr$values);
    }

    private DeviceType(String str, int i, int i2) {
        this.type = i2;
    }

    @NotNull
    public static EnumEntries<DeviceType> getEntries() {
        return $ENTRIES;
    }

    public static DeviceType valueOf(String str) {
        return (DeviceType) Enum.valueOf(DeviceType.class, str);
    }

    public static DeviceType[] values() {
        return (DeviceType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
