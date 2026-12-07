package io.grpc;

import com.oplus.aiunit.vision.jse;
import io.grpc.Status;
import java.util.concurrent.TimeoutException;

/* loaded from: classes12.dex */
public final class d {
    public static Status a(Context context) {
        jse.t(context, "context must not be null");
        if (!context.h()) {
            return null;
        }
        Throwable thC = context.c();
        if (thC == null) {
            return Status.f.r("io.grpc.Context was cancelled without error");
        }
        if (thC instanceof TimeoutException) {
            return Status.i.r(thC.getMessage()).q(thC);
        }
        Status statusL = Status.l(thC);
        return (Status.Code.UNKNOWN.equals(statusL.n()) && statusL.m() == thC) ? Status.f.r("Context cancelled").q(thC) : statusL.q(thC);
    }
}
