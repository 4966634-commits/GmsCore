package com.bumptech.glide.request;

import com.oplus.aiunit.vision.gxg;

/* loaded from: classes9.dex */
public interface RequestCoordinator {

    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean isComplete;

        RequestState(boolean z) {
            this.isComplete = z;
        }

        public boolean isComplete() {
            return this.isComplete;
        }
    }

    boolean a();

    boolean b(gxg gxgVar);

    void c(gxg gxgVar);

    boolean d(gxg gxgVar);

    RequestCoordinator getRoot();

    boolean h(gxg gxgVar);

    void i(gxg gxgVar);
}
