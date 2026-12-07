package com.oplus.pantaconnect.sdk.connectionservice.connection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/QrCodeType;", "", "(Ljava/lang/String;I)V", "CONNECT_PARAMS_P2P_MAC", "CONNECT_PARAMS_P2P_BT_MAC", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class QrCodeType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ QrCodeType[] $VALUES;
    public static final QrCodeType CONNECT_PARAMS_P2P_MAC = new QrCodeType("CONNECT_PARAMS_P2P_MAC", 0);
    public static final QrCodeType CONNECT_PARAMS_P2P_BT_MAC = new QrCodeType("CONNECT_PARAMS_P2P_BT_MAC", 1);

    private static final /* synthetic */ QrCodeType[] $values() {
        return new QrCodeType[]{CONNECT_PARAMS_P2P_MAC, CONNECT_PARAMS_P2P_BT_MAC};
    }

    static {
        QrCodeType[] qrCodeTypeArr$values = $values();
        $VALUES = qrCodeTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(qrCodeTypeArr$values);
    }

    private QrCodeType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<QrCodeType> getEntries() {
        return $ENTRIES;
    }

    public static QrCodeType valueOf(String str) {
        return (QrCodeType) Enum.valueOf(QrCodeType.class, str);
    }

    public static QrCodeType[] values() {
        return (QrCodeType[]) $VALUES.clone();
    }
}
