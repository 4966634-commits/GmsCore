package com.google.android.libraries.wear.companion.setup.model;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/model/ConnectionType;", "", "<init>", "(Ljava/lang/String;I)V", "TETHERED", "UNTETHERED", "RESTRICTED", "java.com.google.android.libraries.wear.companion.setup.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ConnectionType {
    public static final ConnectionType RESTRICTED;
    public static final ConnectionType TETHERED;
    public static final ConnectionType UNTETHERED;
    private static final /* synthetic */ ConnectionType[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        ConnectionType connectionType = new ConnectionType("TETHERED", 0);
        TETHERED = connectionType;
        ConnectionType connectionType2 = new ConnectionType("UNTETHERED", 1);
        UNTETHERED = connectionType2;
        ConnectionType connectionType3 = new ConnectionType("RESTRICTED", 2);
        RESTRICTED = connectionType3;
        ConnectionType[] connectionTypeArr = {connectionType, connectionType2, connectionType3};
        zza = connectionTypeArr;
        zzb = EnumEntriesKt.enumEntries(connectionTypeArr);
    }

    private ConnectionType(String str, int i) {
    }

    public static EnumEntries<ConnectionType> getEntries() {
        return zzb;
    }

    public static ConnectionType valueOf(String str) {
        return (ConnectionType) Enum.valueOf(ConnectionType.class, str);
    }

    public static ConnectionType[] values() {
        return (ConnectionType[]) zza.clone();
    }
}
