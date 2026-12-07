package com.oplus.pantaconnect.sdk.connection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connection/VLinkType;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "UNKNOWN", "CLOUD", "P2P", "WLAN", "USB", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class VLinkType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VLinkType[] $VALUES;
    private final int type;
    public static final VLinkType UNKNOWN = new VLinkType("UNKNOWN", 0, 0);
    public static final VLinkType CLOUD = new VLinkType("CLOUD", 1, 1);
    public static final VLinkType P2P = new VLinkType("P2P", 2, 2);
    public static final VLinkType WLAN = new VLinkType("WLAN", 3, 3);
    public static final VLinkType USB = new VLinkType("USB", 4, 4);

    private static final /* synthetic */ VLinkType[] $values() {
        return new VLinkType[]{UNKNOWN, CLOUD, P2P, WLAN, USB};
    }

    static {
        VLinkType[] vLinkTypeArr$values = $values();
        $VALUES = vLinkTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(vLinkTypeArr$values);
    }

    private VLinkType(String str, int i, int i2) {
        this.type = i2;
    }

    @NotNull
    public static EnumEntries<VLinkType> getEntries() {
        return $ENTRIES;
    }

    public static VLinkType valueOf(String str) {
        return (VLinkType) Enum.valueOf(VLinkType.class, str);
    }

    public static VLinkType[] values() {
        return (VLinkType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
