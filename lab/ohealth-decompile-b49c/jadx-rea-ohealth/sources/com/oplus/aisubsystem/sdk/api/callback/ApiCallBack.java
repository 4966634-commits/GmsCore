package com.oplus.aisubsystem.sdk.api.callback;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.mkm;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0000¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aisubsystem/sdk/api/callback/ApiCallBack;", "TResult", "Lcom/oplus/aisubsystem/sdk/api/callback/ProcessCallback;", "<init>", "()V", "Lcom/oplus/aiunit/vision/mkm;", "task", "", "setTask$aiunit_sdk_aisubsystem_release", "(Lcom/oplus/aiunit/vision/mkm;)V", "setTask", "result", "onSuccess$aiunit_sdk_aisubsystem_release", "(Ljava/lang/Object;)V", "onSuccess", "", "code", "", NotificationCompat.CATEGORY_MESSAGE, "onFailure$aiunit_sdk_aisubsystem_release", "(ILjava/lang/String;)V", "onFailure", "Ljava/util/concurrent/locks/ReentrantLock;", "lock$delegate", "Lkotlin/Lazy;", "getLock", "()Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Lcom/oplus/aiunit/vision/mkm;", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public abstract class ApiCallBack<TResult> extends ProcessCallback {

    /* renamed from: lock$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lock = LazyKt.lazy(new Function0<ReentrantLock>() { // from class: com.oplus.aisubsystem.sdk.api.callback.ApiCallBack$lock$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ReentrantLock invoke() {
            return new ReentrantLock();
        }
    });

    @Nullable
    private volatile mkm<TResult> task;

    private final ReentrantLock getLock() {
        return (ReentrantLock) this.lock.getValue();
    }

    public final void onFailure$aiunit_sdk_aisubsystem_release(int code, @Nullable String msg) {
        getLock().lock();
        try {
            mkm<TResult> mkmVar = this.task;
            if (mkmVar != null) {
                mkmVar.a(code, msg);
            }
            this.task = null;
            getLock().unlock();
        } catch (Throwable th) {
            getLock().unlock();
            throw th;
        }
    }

    public final void onSuccess$aiunit_sdk_aisubsystem_release(TResult result) {
        getLock().lock();
        try {
            mkm<TResult> mkmVar = this.task;
            if (mkmVar != null) {
                mkmVar.b(result);
            }
            this.task = null;
            getLock().unlock();
        } catch (Throwable th) {
            getLock().unlock();
            throw th;
        }
    }

    public final void setTask$aiunit_sdk_aisubsystem_release(@NotNull mkm<TResult> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        getLock().lock();
        try {
            this.task = task;
        } finally {
            getLock().unlock();
        }
    }
}
