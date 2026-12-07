package androidx.health.platform.client.impl.ipc.internal;

import androidx.annotation.RestrictTo;
import androidx.health.platform.client.impl.ipc.internal.DefaultExecutionTracker;
import com.google.common.util.concurrent.h;
import com.google.common.util.concurrent.i;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes5.dex */
public class DefaultExecutionTracker implements ExecutionTracker {
    private final Set<i<?>> mFuturesInProgress = new HashSet();

    public static /* synthetic */ void a(DefaultExecutionTracker defaultExecutionTracker, i iVar) {
        synchronized (defaultExecutionTracker.mFuturesInProgress) {
            defaultExecutionTracker.mFuturesInProgress.remove(iVar);
        }
    }

    @Override // androidx.health.platform.client.impl.ipc.internal.ExecutionTracker
    public void cancelPendingFutures(Throwable th) {
        HashSet hashSet;
        synchronized (this.mFuturesInProgress) {
            hashSet = new HashSet(this.mFuturesInProgress);
            this.mFuturesInProgress.clear();
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((i) it.next()).setException(th);
        }
    }

    @Override // androidx.health.platform.client.impl.ipc.internal.ExecutionTracker
    public void track(final i<?> iVar) {
        synchronized (this.mFuturesInProgress) {
            this.mFuturesInProgress.add(iVar);
            iVar.addListener(new Runnable() { // from class: com.oplus.aiunit.vision.dd5
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultExecutionTracker.a(this.i, iVar);
                }
            }, h.a());
        }
    }
}
