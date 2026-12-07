package com.google.android.libraries.wear.companion.watch;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.oplus.pantaconnect.sdk.connectionservice.lan.LanConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/watch/ConnectionState;", "", "isConnected", "", "<init>", "(Ljava/lang/String;IZ)V", "()Z", "BLUETOOTH", "CLOUD", LanConstants.STATE_DISCONNECTED, "java.com.google.android.libraries.wear.companion.watch_watch"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ConnectionState {
    public static final ConnectionState BLUETOOTH;
    public static final ConnectionState CLOUD;
    public static final ConnectionState DISCONNECTED;
    private static final /* synthetic */ ConnectionState[] zzb;
    private static final /* synthetic */ EnumEntries zzc;
    private final boolean zza;

    static {
        ConnectionState connectionState = new ConnectionState("BLUETOOTH", 0, true);
        BLUETOOTH = connectionState;
        ConnectionState connectionState2 = new ConnectionState("CLOUD", 1, true);
        CLOUD = connectionState2;
        ConnectionState connectionState3 = new ConnectionState(LanConstants.STATE_DISCONNECTED, 2, false);
        DISCONNECTED = connectionState3;
        ConnectionState[] connectionStateArr = {connectionState, connectionState2, connectionState3};
        zzb = connectionStateArr;
        zzc = EnumEntriesKt.enumEntries(connectionStateArr);
    }

    private ConnectionState(String str, int i, boolean z) {
        this.zza = z;
    }

    public static EnumEntries<ConnectionState> getEntries() {
        return zzc;
    }

    public static ConnectionState valueOf(String str) {
        return (ConnectionState) Enum.valueOf(ConnectionState.class, str);
    }

    public static ConnectionState[] values() {
        return (ConnectionState[]) zzb.clone();
    }

    /* renamed from: isConnected, reason: from getter */
    public final boolean getZza() {
        return this.zza;
    }
}
