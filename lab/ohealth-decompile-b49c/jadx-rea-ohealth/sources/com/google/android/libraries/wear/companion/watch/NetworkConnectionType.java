package com.google.android.libraries.wear.companion.watch;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/watch/NetworkConnectionType;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "UNSUPPORTED_API", "BLUETOOTH", "WIFI", "LTE", "NOT_CONNECTED", "java.com.google.android.libraries.wear.companion.watch_watch"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class NetworkConnectionType {
    public static final NetworkConnectionType BLUETOOTH;
    public static final NetworkConnectionType LTE;
    public static final NetworkConnectionType NOT_CONNECTED;
    public static final NetworkConnectionType UNKNOWN;
    public static final NetworkConnectionType UNSUPPORTED_API;
    public static final NetworkConnectionType WIFI;
    private static final /* synthetic */ NetworkConnectionType[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        NetworkConnectionType networkConnectionType = new NetworkConnectionType("UNKNOWN", 0);
        UNKNOWN = networkConnectionType;
        NetworkConnectionType networkConnectionType2 = new NetworkConnectionType("UNSUPPORTED_API", 1);
        UNSUPPORTED_API = networkConnectionType2;
        NetworkConnectionType networkConnectionType3 = new NetworkConnectionType("BLUETOOTH", 2);
        BLUETOOTH = networkConnectionType3;
        NetworkConnectionType networkConnectionType4 = new NetworkConnectionType("WIFI", 3);
        WIFI = networkConnectionType4;
        NetworkConnectionType networkConnectionType5 = new NetworkConnectionType("LTE", 4);
        LTE = networkConnectionType5;
        NetworkConnectionType networkConnectionType6 = new NetworkConnectionType("NOT_CONNECTED", 5);
        NOT_CONNECTED = networkConnectionType6;
        NetworkConnectionType[] networkConnectionTypeArr = {networkConnectionType, networkConnectionType2, networkConnectionType3, networkConnectionType4, networkConnectionType5, networkConnectionType6};
        zza = networkConnectionTypeArr;
        zzb = EnumEntriesKt.enumEntries(networkConnectionTypeArr);
    }

    private NetworkConnectionType(String str, int i) {
    }

    public static EnumEntries<NetworkConnectionType> getEntries() {
        return zzb;
    }

    public static NetworkConnectionType valueOf(String str) {
        return (NetworkConnectionType) Enum.valueOf(NetworkConnectionType.class, str);
    }

    public static NetworkConnectionType[] values() {
        return (NetworkConnectionType[]) zza.clone();
    }
}
