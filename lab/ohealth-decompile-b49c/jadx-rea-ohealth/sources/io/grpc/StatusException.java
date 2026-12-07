package io.grpc;

/* loaded from: classes12.dex */
public class StatusException extends Exception {
    private static final long serialVersionUID = -660954903976144640L;
    private final Status status;
    private final g trailers;

    public StatusException(Status status) {
        this(status, null);
    }

    public final Status getStatus() {
        return this.status;
    }

    public final g getTrailers() {
        return this.trailers;
    }

    public StatusException(Status status, g gVar) {
        super(Status.h(status), status.m());
        this.status = status;
        this.trailers = gVar;
    }
}
