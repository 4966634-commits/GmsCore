package io.grpc;

/* loaded from: classes12.dex */
public class StatusRuntimeException extends RuntimeException {
    private static final long serialVersionUID = 1950934672280720624L;
    private final Status status;
    private final g trailers;

    public StatusRuntimeException(Status status) {
        this(status, null);
    }

    public final Status getStatus() {
        return this.status;
    }

    public final g getTrailers() {
        return this.trailers;
    }

    public StatusRuntimeException(Status status, g gVar) {
        super(Status.h(status), status.m());
        this.status = status;
        this.trailers = gVar;
    }
}
