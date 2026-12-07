package com.oplus.pantaconnect.sdk.exception;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/pantaconnect/sdk/exception/SdkError;", "", "code", "", NotificationCompat.CATEGORY_MESSAGE, "", "(Ljava/lang/String;IILjava/lang/String;)V", "getCode", "()I", "getMsg", "()Ljava/lang/String;", "INITIALIZATION_ERROR", "BINDER_INTERFACE_EMPTY_ERROR", "METHOD_INVOKE_NULL_POINT", "METHOD_NOT_FOUND", "CALLBACK_FUNCTION_NOT_FOUND", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class SdkError {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SdkError[] $VALUES;
    private final int code;

    @NotNull
    private final String msg;
    public static final SdkError INITIALIZATION_ERROR = new SdkError("INITIALIZATION_ERROR", 0, 101, "initialization error!");
    public static final SdkError BINDER_INTERFACE_EMPTY_ERROR = new SdkError("BINDER_INTERFACE_EMPTY_ERROR", 1, 102, "ipc binder interface is null!");
    public static final SdkError METHOD_INVOKE_NULL_POINT = new SdkError("METHOD_INVOKE_NULL_POINT", 2, 103, "method invoke target object is null!");
    public static final SdkError METHOD_NOT_FOUND = new SdkError("METHOD_NOT_FOUND", 3, 104, "method not found!");
    public static final SdkError CALLBACK_FUNCTION_NOT_FOUND = new SdkError("CALLBACK_FUNCTION_NOT_FOUND", 4, 201, "callback function not found!");

    private static final /* synthetic */ SdkError[] $values() {
        return new SdkError[]{INITIALIZATION_ERROR, BINDER_INTERFACE_EMPTY_ERROR, METHOD_INVOKE_NULL_POINT, METHOD_NOT_FOUND, CALLBACK_FUNCTION_NOT_FOUND};
    }

    static {
        SdkError[] sdkErrorArr$values = $values();
        $VALUES = sdkErrorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sdkErrorArr$values);
    }

    private SdkError(String str, int i, int i2, String str2) {
        this.code = i2;
        this.msg = str2;
    }

    @NotNull
    public static EnumEntries<SdkError> getEntries() {
        return $ENTRIES;
    }

    public static SdkError valueOf(String str) {
        return (SdkError) Enum.valueOf(SdkError.class, str);
    }

    public static SdkError[] values() {
        return (SdkError[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }
}
