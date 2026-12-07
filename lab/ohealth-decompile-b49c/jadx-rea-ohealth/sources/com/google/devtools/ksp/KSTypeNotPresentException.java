package com.google.devtools.ksp;

import com.oplus.aiunit.vision.oja;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/google/devtools/ksp/KSTypeNotPresentException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lcom/oplus/aiunit/vision/oja;", "ksType", "", "cause", "<init>", "(Lcom/oplus/aiunit/vision/oja;Ljava/lang/Throwable;)V", "Lcom/oplus/aiunit/vision/oja;", "getKsType", "()Lcom/oplus/aiunit/vision/oja;", "api"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class KSTypeNotPresentException extends RuntimeException {

    @NotNull
    private final oja ksType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KSTypeNotPresentException(@NotNull oja ksType, @NotNull Throwable cause) {
        super(cause);
        Intrinsics.checkNotNullParameter(ksType, "ksType");
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.ksType = ksType;
    }

    @NotNull
    public final oja getKsType() {
        return this.ksType;
    }
}
