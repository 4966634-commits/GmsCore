package com.oplus.pantaconnect.sdk.connectionservice.connection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/pantaconnect/sdk/connectionservice/connection/ConfirmType;", "", "(Ljava/lang/String;I)V", "CONFIRM_FOR_ADVERTISE", "CONFIRM_FOR_QR_CODE", "CONFIRM_FOR_QR_CODE_COMPAT_P2P", "connectionservice_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class ConfirmType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ConfirmType[] $VALUES;
    public static final ConfirmType CONFIRM_FOR_ADVERTISE = new ConfirmType("CONFIRM_FOR_ADVERTISE", 0);
    public static final ConfirmType CONFIRM_FOR_QR_CODE = new ConfirmType("CONFIRM_FOR_QR_CODE", 1);
    public static final ConfirmType CONFIRM_FOR_QR_CODE_COMPAT_P2P = new ConfirmType("CONFIRM_FOR_QR_CODE_COMPAT_P2P", 2);

    private static final /* synthetic */ ConfirmType[] $values() {
        return new ConfirmType[]{CONFIRM_FOR_ADVERTISE, CONFIRM_FOR_QR_CODE, CONFIRM_FOR_QR_CODE_COMPAT_P2P};
    }

    static {
        ConfirmType[] confirmTypeArr$values = $values();
        $VALUES = confirmTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(confirmTypeArr$values);
    }

    private ConfirmType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<ConfirmType> getEntries() {
        return $ENTRIES;
    }

    public static ConfirmType valueOf(String str) {
        return (ConfirmType) Enum.valueOf(ConfirmType.class, str);
    }

    public static ConfirmType[] values() {
        return (ConfirmType[]) $VALUES.clone();
    }
}
