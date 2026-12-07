package io.reactivex.rxjava3.internal.subscriptions;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.ktl;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public class SubscriptionArbiter extends AtomicInteger implements ktl {
    private static final long serialVersionUID = -2189523197179400958L;
    ktl actual;
    final boolean cancelOnReplace;
    volatile boolean cancelled;
    long requested;
    protected boolean unbounded;
    final AtomicReference<ktl> missedSubscription = new AtomicReference<>();
    final AtomicLong missedRequested = new AtomicLong();
    final AtomicLong missedProduced = new AtomicLong();

    public SubscriptionArbiter(boolean z) {
        this.cancelOnReplace = z;
    }

    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        drain();
    }

    public final void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
    }

    public final void drainLoop() {
        int iAddAndGet = 1;
        long jC = 0;
        ktl ktlVar = null;
        do {
            ktl andSet = this.missedSubscription.get();
            if (andSet != null) {
                andSet = this.missedSubscription.getAndSet(null);
            }
            long andSet2 = this.missedRequested.get();
            if (andSet2 != 0) {
                andSet2 = this.missedRequested.getAndSet(0L);
            }
            long andSet3 = this.missedProduced.get();
            if (andSet3 != 0) {
                andSet3 = this.missedProduced.getAndSet(0L);
            }
            ktl ktlVar2 = this.actual;
            if (this.cancelled) {
                if (ktlVar2 != null) {
                    ktlVar2.cancel();
                    this.actual = null;
                }
                if (andSet != null) {
                    andSet.cancel();
                }
            } else {
                long jC2 = this.requested;
                if (jC2 != Long.MAX_VALUE) {
                    jC2 = b01.c(jC2, andSet2);
                    if (jC2 != Long.MAX_VALUE) {
                        jC2 -= andSet3;
                        if (jC2 < 0) {
                            SubscriptionHelper.reportMoreProduced(jC2);
                            jC2 = 0;
                        }
                    }
                    this.requested = jC2;
                }
                if (andSet != null) {
                    if (ktlVar2 != null && this.cancelOnReplace) {
                        ktlVar2.cancel();
                    }
                    this.actual = andSet;
                    if (jC2 != 0) {
                        jC = b01.c(jC, jC2);
                        ktlVar = andSet;
                    }
                } else if (ktlVar2 != null && andSet2 != 0) {
                    jC = b01.c(jC, andSet2);
                    ktlVar = ktlVar2;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
        if (jC != 0) {
            ktlVar.request(jC);
        }
    }

    public final boolean isCancelled() {
        return this.cancelled;
    }

    public final boolean isUnbounded() {
        return this.unbounded;
    }

    public final void produced(long j) {
        if (this.unbounded) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            b01.a(this.missedProduced, j);
            drain();
            return;
        }
        long j2 = this.requested;
        if (j2 != Long.MAX_VALUE) {
            long j3 = j2 - j;
            if (j3 < 0) {
                SubscriptionHelper.reportMoreProduced(j3);
                j3 = 0;
            }
            this.requested = j3;
        }
        if (decrementAndGet() == 0) {
            return;
        }
        drainLoop();
    }

    @Override // com.oplus.aiunit.vision.ktl
    public final void request(long j) {
        if (!SubscriptionHelper.validate(j) || this.unbounded) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            b01.a(this.missedRequested, j);
            drain();
            return;
        }
        long j2 = this.requested;
        if (j2 != Long.MAX_VALUE) {
            long jC = b01.c(j2, j);
            this.requested = jC;
            if (jC == Long.MAX_VALUE) {
                this.unbounded = true;
            }
        }
        ktl ktlVar = this.actual;
        if (decrementAndGet() != 0) {
            drainLoop();
        }
        if (ktlVar != null) {
            ktlVar.request(j);
        }
    }

    public final void setSubscription(ktl ktlVar) {
        if (this.cancelled) {
            ktlVar.cancel();
            return;
        }
        Objects.requireNonNull(ktlVar, "s is null");
        if (get() != 0 || !compareAndSet(0, 1)) {
            ktl andSet = this.missedSubscription.getAndSet(ktlVar);
            if (andSet != null && this.cancelOnReplace) {
                andSet.cancel();
            }
            drain();
            return;
        }
        ktl ktlVar2 = this.actual;
        if (ktlVar2 != null && this.cancelOnReplace) {
            ktlVar2.cancel();
        }
        this.actual = ktlVar;
        long j = this.requested;
        if (decrementAndGet() != 0) {
            drainLoop();
        }
        if (j != 0) {
            ktlVar.request(j);
        }
    }
}
