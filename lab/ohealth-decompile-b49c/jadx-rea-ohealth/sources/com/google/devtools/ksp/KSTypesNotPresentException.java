package com.google.devtools.ksp;

import com.oplus.aiunit.vision.oja;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/google/devtools/ksp/KSTypesNotPresentException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "", "Lcom/oplus/aiunit/vision/oja;", "ksTypes", "", "cause", "<init>", "(Ljava/util/List;Ljava/lang/Throwable;)V", "Ljava/util/List;", "getKsTypes", "()Ljava/util/List;", "api"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class KSTypesNotPresentException extends RuntimeException {

    @NotNull
    private final List<oja> ksTypes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public KSTypesNotPresentException(@NotNull List<? extends oja> ksTypes, @NotNull Throwable cause) {
        super(cause);
        Intrinsics.checkNotNullParameter(ksTypes, "ksTypes");
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.ksTypes = ksTypes;
    }

    @NotNull
    public final List<oja> getKsTypes() {
        return this.ksTypes;
    }
}
