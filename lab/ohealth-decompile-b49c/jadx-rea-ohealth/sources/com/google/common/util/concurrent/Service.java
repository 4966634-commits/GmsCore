package com.google.common.util.concurrent;

/* loaded from: classes4.dex */
public interface Service {

    public enum State {
        NEW,
        STARTING,
        RUNNING,
        STOPPING,
        TERMINATED,
        FAILED
    }

    Throwable a();
}
