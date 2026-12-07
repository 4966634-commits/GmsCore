package com.heytap.health.connect.rawapi.call;

import com.oplus.aiunit.vision.hz6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/connect/rawapi/call/CallException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/oplus/aiunit/vision/hz6;", "errorCode", "", "message", "<init>", "(Lcom/oplus/aiunit/vision/hz6;Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/hz6;", "getErrorCode", "()Lcom/oplus/aiunit/vision/hz6;", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CallException extends Exception {

    @NotNull
    private final hz6 errorCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallException(@NotNull hz6 errorCode, @Nullable String str) {
        super(errorCode + " ## " + str);
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.errorCode = errorCode;
    }

    @NotNull
    public final hz6 getErrorCode() {
        return this.errorCode;
    }
}
