package com.google.android.libraries.wear.companion.wificonnection;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/ConnectionError;", "", "<init>", "(Ljava/lang/String;I)V", "COMMUNICATION_ERROR", "WIFI_CONNECTION_FAILURE", "WIFI_CONNECTION_AUTH_ERROR", "INVALID_CONFIGURATION_ERROR", "EXISTING_REQUEST_IN_PROGRESS", "CONNECTION_TIME_OUT", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ConnectionError {
    public static final ConnectionError COMMUNICATION_ERROR;
    public static final ConnectionError CONNECTION_TIME_OUT;
    public static final ConnectionError EXISTING_REQUEST_IN_PROGRESS;
    public static final ConnectionError INVALID_CONFIGURATION_ERROR;
    public static final ConnectionError WIFI_CONNECTION_AUTH_ERROR;
    public static final ConnectionError WIFI_CONNECTION_FAILURE;
    private static final /* synthetic */ ConnectionError[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        ConnectionError connectionError = new ConnectionError("COMMUNICATION_ERROR", 0);
        COMMUNICATION_ERROR = connectionError;
        ConnectionError connectionError2 = new ConnectionError("WIFI_CONNECTION_FAILURE", 1);
        WIFI_CONNECTION_FAILURE = connectionError2;
        ConnectionError connectionError3 = new ConnectionError("WIFI_CONNECTION_AUTH_ERROR", 2);
        WIFI_CONNECTION_AUTH_ERROR = connectionError3;
        ConnectionError connectionError4 = new ConnectionError("INVALID_CONFIGURATION_ERROR", 3);
        INVALID_CONFIGURATION_ERROR = connectionError4;
        ConnectionError connectionError5 = new ConnectionError("EXISTING_REQUEST_IN_PROGRESS", 4);
        EXISTING_REQUEST_IN_PROGRESS = connectionError5;
        ConnectionError connectionError6 = new ConnectionError("CONNECTION_TIME_OUT", 5);
        CONNECTION_TIME_OUT = connectionError6;
        ConnectionError[] connectionErrorArr = {connectionError, connectionError2, connectionError3, connectionError4, connectionError5, connectionError6};
        zza = connectionErrorArr;
        zzb = EnumEntriesKt.enumEntries(connectionErrorArr);
    }

    private ConnectionError(String str, int i) {
    }

    public static EnumEntries<ConnectionError> getEntries() {
        return zzb;
    }

    public static ConnectionError valueOf(String str) {
        return (ConnectionError) Enum.valueOf(ConnectionError.class, str);
    }

    public static ConnectionError[] values() {
        return (ConnectionError[]) zza.clone();
    }
}
