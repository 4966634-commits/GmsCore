package com.oplus.pantaconnect.sdk.connectionservice.connection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ChannelType;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "CHANNEL_TYPE_LOGICAL", "CHANNEL_TYPE_PHYSICAL", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class ChannelType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ChannelType[] $VALUES;
    public static final ChannelType CHANNEL_TYPE_LOGICAL = new ChannelType("CHANNEL_TYPE_LOGICAL", 0, 0);
    public static final ChannelType CHANNEL_TYPE_PHYSICAL = new ChannelType("CHANNEL_TYPE_PHYSICAL", 1, 1);
    private final int type;

    private static final /* synthetic */ ChannelType[] $values() {
        return new ChannelType[]{CHANNEL_TYPE_LOGICAL, CHANNEL_TYPE_PHYSICAL};
    }

    static {
        ChannelType[] channelTypeArr$values = $values();
        $VALUES = channelTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(channelTypeArr$values);
    }

    private ChannelType(String str, int i, int i2) {
        this.type = i2;
    }

    @NotNull
    public static EnumEntries<ChannelType> getEntries() {
        return $ENTRIES;
    }

    public static ChannelType valueOf(String str) {
        return (ChannelType) Enum.valueOf(ChannelType.class, str);
    }

    public static ChannelType[] values() {
        return (ChannelType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
