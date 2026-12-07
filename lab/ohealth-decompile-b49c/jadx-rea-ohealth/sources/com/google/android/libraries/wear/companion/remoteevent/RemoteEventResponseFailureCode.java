package com.google.android.libraries.wear.companion.remoteevent;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/companion/remoteevent/RemoteEventResponseFailureCode;", "", "<init>", "(Ljava/lang/String;I)V", "RESPONSE_UNKNOWN", "RESPONSE_FAILURE", "RESPONSE_MAX_SIZE_EXCEEDED", "RESPONSE_REMOTE_NOT_REACHABLE", "RESPONSE_TIMEOUT", "RESPONSE_SECURITY_EXCEPTION", "RESPONSE_INVALID_REMOTE_EVENT_TYPE", "RESPONSE_REMOTE_EXECUTION_EXCEPTION", "RESPONSE_MAX_REMOTE_EVENT_TRIGGERS_EXCEEDED", "RESPONSE_DESERIALIZATION_EXCEPTION", "java.com.google.android.libraries.wear.companion.remoteevent_remoteevent"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class RemoteEventResponseFailureCode {
    public static final RemoteEventResponseFailureCode RESPONSE_DESERIALIZATION_EXCEPTION;
    public static final RemoteEventResponseFailureCode RESPONSE_FAILURE;
    public static final RemoteEventResponseFailureCode RESPONSE_INVALID_REMOTE_EVENT_TYPE;
    public static final RemoteEventResponseFailureCode RESPONSE_MAX_REMOTE_EVENT_TRIGGERS_EXCEEDED;
    public static final RemoteEventResponseFailureCode RESPONSE_MAX_SIZE_EXCEEDED;
    public static final RemoteEventResponseFailureCode RESPONSE_REMOTE_EXECUTION_EXCEPTION;
    public static final RemoteEventResponseFailureCode RESPONSE_REMOTE_NOT_REACHABLE;
    public static final RemoteEventResponseFailureCode RESPONSE_SECURITY_EXCEPTION;
    public static final RemoteEventResponseFailureCode RESPONSE_TIMEOUT;
    public static final RemoteEventResponseFailureCode RESPONSE_UNKNOWN;
    private static final /* synthetic */ RemoteEventResponseFailureCode[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        RemoteEventResponseFailureCode remoteEventResponseFailureCode = new RemoteEventResponseFailureCode("RESPONSE_UNKNOWN", 0);
        RESPONSE_UNKNOWN = remoteEventResponseFailureCode;
        RemoteEventResponseFailureCode remoteEventResponseFailureCode2 = new RemoteEventResponseFailureCode("RESPONSE_FAILURE", 1);
        RESPONSE_FAILURE = remoteEventResponseFailureCode2;
        RemoteEventResponseFailureCode remoteEventResponseFailureCode3 = new RemoteEventResponseFailureCode("RESPONSE_MAX_SIZE_EXCEEDED", 2);
        RESPONSE_MAX_SIZE_EXCEEDED = remoteEventResponseFailureCode3;
        RemoteEventResponseFailureCode remoteEventResponseFailureCode4 = new RemoteEventResponseFailureCode("RESPONSE_REMOTE_NOT_REACHABLE", 3);
        RESPONSE_REMOTE_NOT_REACHABLE = remoteEventResponseFailureCode4;
        RemoteEventResponseFailureCode remoteEventResponseFailureCode5 = new RemoteEventResponseFailureCode("RESPONSE_TIMEOUT", 4);
        RESPONSE_TIMEOUT = remoteEventResponseFailureCode5;
        RemoteEventResponseFailureCode remoteEventResponseFailureCode6 = new RemoteEventResponseFailureCode("RESPONSE_SECURITY_EXCEPTION", 5);
        RESPONSE_SECURITY_EXCEPTION = remoteEventResponseFailureCode6;
        RemoteEventResponseFailureCode remoteEventResponseFailureCode7 = new RemoteEventResponseFailureCode("RESPONSE_INVALID_REMOTE_EVENT_TYPE", 6);
        RESPONSE_INVALID_REMOTE_EVENT_TYPE = remoteEventResponseFailureCode7;
        RemoteEventResponseFailureCode remoteEventResponseFailureCode8 = new RemoteEventResponseFailureCode("RESPONSE_REMOTE_EXECUTION_EXCEPTION", 7);
        RESPONSE_REMOTE_EXECUTION_EXCEPTION = remoteEventResponseFailureCode8;
        RemoteEventResponseFailureCode remoteEventResponseFailureCode9 = new RemoteEventResponseFailureCode("RESPONSE_MAX_REMOTE_EVENT_TRIGGERS_EXCEEDED", 8);
        RESPONSE_MAX_REMOTE_EVENT_TRIGGERS_EXCEEDED = remoteEventResponseFailureCode9;
        RemoteEventResponseFailureCode remoteEventResponseFailureCode10 = new RemoteEventResponseFailureCode("RESPONSE_DESERIALIZATION_EXCEPTION", 9);
        RESPONSE_DESERIALIZATION_EXCEPTION = remoteEventResponseFailureCode10;
        RemoteEventResponseFailureCode[] remoteEventResponseFailureCodeArr = {remoteEventResponseFailureCode, remoteEventResponseFailureCode2, remoteEventResponseFailureCode3, remoteEventResponseFailureCode4, remoteEventResponseFailureCode5, remoteEventResponseFailureCode6, remoteEventResponseFailureCode7, remoteEventResponseFailureCode8, remoteEventResponseFailureCode9, remoteEventResponseFailureCode10};
        zza = remoteEventResponseFailureCodeArr;
        zzb = EnumEntriesKt.enumEntries(remoteEventResponseFailureCodeArr);
    }

    private RemoteEventResponseFailureCode(String str, int i) {
    }

    public static EnumEntries<RemoteEventResponseFailureCode> getEntries() {
        return zzb;
    }

    public static RemoteEventResponseFailureCode valueOf(String str) {
        return (RemoteEventResponseFailureCode) Enum.valueOf(RemoteEventResponseFailureCode.class, str);
    }

    public static RemoteEventResponseFailureCode[] values() {
        return (RemoteEventResponseFailureCode[]) zza.clone();
    }
}
