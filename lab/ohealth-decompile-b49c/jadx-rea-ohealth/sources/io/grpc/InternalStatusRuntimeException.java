package io.grpc;

/* loaded from: classes12.dex */
class InternalStatusRuntimeException extends StatusRuntimeException {
    private static final long serialVersionUID = 0;

    public InternalStatusRuntimeException(Status status, g gVar) {
        super(status, gVar);
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        return this;
    }
}
