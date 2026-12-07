package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableCollection;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.v1o;
import com.oplus.aiunit.vision.vsa;

/* loaded from: classes4.dex */
public abstract class AggregateFuture<InputT, OutputT> extends b<OutputT> {
    public static final vsa l = new vsa(AggregateFuture.class);
    public ImmutableCollection<? extends dwa<? extends InputT>> k;

    public enum ReleaseResourcesReason {
        OUTPUT_FUTURE_DONE,
        ALL_INPUT_FUTURES_PROCESSED
    }

    public void a(ReleaseResourcesReason releaseResourcesReason) {
        jse.s(releaseResourcesReason);
        this.k = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void afterDone() {
        super.afterDone();
        ImmutableCollection<? extends dwa<? extends InputT>> immutableCollection = this.k;
        a(ReleaseResourcesReason.OUTPUT_FUTURE_DONE);
        if (isCancelled() && (immutableCollection != null)) {
            boolean zWasInterrupted = wasInterrupted();
            v1o<? extends dwa<? extends InputT>> it = immutableCollection.iterator();
            while (it.hasNext()) {
                it.next().cancel(zWasInterrupted);
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String pendingToString() {
        ImmutableCollection<? extends dwa<? extends InputT>> immutableCollection = this.k;
        if (immutableCollection == null) {
            return super.pendingToString();
        }
        return "futures=" + immutableCollection;
    }
}
