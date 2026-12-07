package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.datasource.task.LogicDispatcher;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003:\u0001\u0011B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/imf;", "In", "Out", "", "Lcom/oplus/aiunit/vision/zp9;", "stepTask", "<init>", "(Lcom/oplus/aiunit/vision/zp9;)V", "c", "()Ljava/lang/Object;", "Lcom/heytap/nearx/cloudconfig/datasource/task/LogicDispatcher;", "b", "()Lcom/heytap/nearx/cloudconfig/datasource/task/LogicDispatcher;", "", "e", "()V", "Ljava/util/concurrent/atomic/AtomicBoolean;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/concurrent/atomic/AtomicBoolean;", "executedFlag", "Lcom/oplus/aiunit/vision/zp9;", "d", "()Lcom/oplus/aiunit/vision/zp9;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public abstract class imf<In, Out> {

    /* renamed from: a, reason: from kotlin metadata */
    public AtomicBoolean executedFlag;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final zp9<In, Out> stepTask;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/imf$a;", "Lcom/oplus/aiunit/vision/npc;", "Ljava/util/concurrent/atomic/AtomicInteger;", "c", "()Ljava/util/concurrent/atomic/AtomicInteger;", "", "d", "()Ljava/lang/String;", "Ljava/util/concurrent/ExecutorService;", "executorService", "", "b", "(Ljava/util/concurrent/ExecutorService;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "j", "Ljava/util/concurrent/atomic/AtomicInteger;", "logicPerModule", "k", "Ljava/lang/String;", "id", "Lcom/oplus/aiunit/vision/zo2;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/zo2;", "responseCallback", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public final class a extends npc {

        /* renamed from: j, reason: from kotlin metadata */
        public volatile AtomicInteger logicPerModule;

        /* renamed from: k, reason: from kotlin metadata */
        public final String id;

        /* renamed from: l, reason: from kotlin metadata */
        public final zo2<Out> responseCallback;
        public final /* synthetic */ imf m;

        @Override // com.oplus.aiunit.vision.npc
        public void a() {
            boolean z;
            try {
                try {
                    z = true;
                } catch (IOException e) {
                    e = e;
                    z = false;
                }
                try {
                    this.responseCallback.onResult(this.m.d().a());
                } catch (IOException e2) {
                    e = e2;
                    if (z) {
                        b2b b2bVar = b2b.b;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "executeError";
                        }
                        b2bVar.h("RealExecutor", message, e, new Object[0]);
                    } else {
                        this.responseCallback.onFailure(e);
                    }
                }
            } finally {
                this.m.b().e(this);
            }
        }

        public final void b(@NotNull ExecutorService executorService) {
            Intrinsics.checkParameterIsNotNull(executorService, "executorService");
            Thread.holdsLock(this.m.b());
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    this.responseCallback.onFailure(interruptedIOException);
                    this.m.b().e(this);
                }
            } catch (Throwable th) {
                this.m.b().e(this);
                throw th;
            }
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final AtomicInteger getLogicPerModule() {
            return this.logicPerModule;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getId() {
            return this.id;
        }
    }

    public imf(@NotNull zp9<In, Out> stepTask) {
        Intrinsics.checkParameterIsNotNull(stepTask, "stepTask");
        this.stepTask = stepTask;
        this.executedFlag = new AtomicBoolean(false);
    }

    public final LogicDispatcher b() {
        return LogicDispatcher.INSTANCE.b();
    }

    public Out c() {
        e();
        try {
            b().b(this);
            return this.stepTask.a();
        } finally {
            b().f(this);
        }
    }

    @NotNull
    public final zp9<In, Out> d() {
        return this.stepTask;
    }

    public final void e() {
        if (!this.executedFlag.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
    }
}
