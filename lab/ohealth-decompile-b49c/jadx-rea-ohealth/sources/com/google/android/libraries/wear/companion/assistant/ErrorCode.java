package com.google.android.libraries.wear.companion.assistant;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/wear/companion/assistant/ErrorCode;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN_ERROR", "UNSUPPORTED_API_ERROR", "UNSUPPORTED_LOCALE_ERROR", "java.com.google.android.libraries.wear.companion.assistant_assistant"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ErrorCode {
    public static final ErrorCode UNKNOWN_ERROR;
    public static final ErrorCode UNSUPPORTED_API_ERROR;
    public static final ErrorCode UNSUPPORTED_LOCALE_ERROR;
    private static final /* synthetic */ ErrorCode[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        ErrorCode errorCode = new ErrorCode("UNKNOWN_ERROR", 0);
        UNKNOWN_ERROR = errorCode;
        ErrorCode errorCode2 = new ErrorCode("UNSUPPORTED_API_ERROR", 1);
        UNSUPPORTED_API_ERROR = errorCode2;
        ErrorCode errorCode3 = new ErrorCode("UNSUPPORTED_LOCALE_ERROR", 2);
        UNSUPPORTED_LOCALE_ERROR = errorCode3;
        ErrorCode[] errorCodeArr = {errorCode, errorCode2, errorCode3};
        zza = errorCodeArr;
        zzb = EnumEntriesKt.enumEntries(errorCodeArr);
    }

    private ErrorCode(String str, int i) {
    }

    public static EnumEntries<ErrorCode> getEntries() {
        return zzb;
    }

    public static ErrorCode valueOf(String str) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, str);
    }

    public static ErrorCode[] values() {
        return (ErrorCode[]) zza.clone();
    }
}
