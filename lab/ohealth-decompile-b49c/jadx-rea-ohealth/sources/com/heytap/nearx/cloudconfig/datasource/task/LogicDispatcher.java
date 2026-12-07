package com.heytap.nearx.cloudconfig.datasource.task;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.imf;
import com.oplus.aiunit.vision.npc;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001!B\u0013\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u000b2\u0010\u0010\r\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u000e2\u0012\u0010\r\u001a\u000e0\u0011R\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u000e2\u000e\u0010\r\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f¢\u0006\u0004\b\u0014\u0010\u0010J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\u0010\u0018\u00010\u0011R\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010&R&\u0010*\u001a\u0014\u0012\u0010\u0012\u000e0\u0011R\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010)R&\u0010+\u001a\u0014\u0012\u0010\u0012\u000e0\u0011R\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010)R\"\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010-¨\u0006."}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/task/LogicDispatcher;", "", "Ljava/util/concurrent/ExecutorService;", "executorService", "<init>", "(Ljava/util/concurrent/ExecutorService;)V", "", "moduleId", "", "c", "(Ljava/lang/String;)Z", "Out", "Lcom/oplus/aiunit/vision/imf;", NotificationCompat.CATEGORY_CALL, "", "b", "(Lcom/oplus/aiunit/vision/imf;)V", "Lcom/oplus/aiunit/vision/imf$a;", "e", "(Lcom/oplus/aiunit/vision/imf$a;)V", "f", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()I", "d", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/imf$a;", CmcdData.STREAMING_FORMAT_HLS, "()Z", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/util/Deque;", "calls", "g", "(Ljava/util/Deque;Ljava/lang/Object;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "maxRequests", "maxRequestsPerModule", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "idleCallback", "Ljava/util/ArrayDeque;", "Ljava/util/ArrayDeque;", "readyAsyncLogics", "runningAsyncLogics", "runningSyncCalls", "Ljava/util/concurrent/ExecutorService;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class LogicDispatcher {

    /* renamed from: a, reason: from kotlin metadata */
    public int maxRequests;

    /* renamed from: b, reason: from kotlin metadata */
    public int maxRequestsPerModule;

    /* renamed from: c, reason: from kotlin metadata */
    public Runnable idleCallback;

    /* renamed from: d, reason: from kotlin metadata */
    public final ArrayDeque<imf<?, ?>.a> readyAsyncLogics;

    /* renamed from: e, reason: from kotlin metadata */
    public final ArrayDeque<imf<?, ?>.a> runningAsyncLogics;

    /* renamed from: f, reason: from kotlin metadata */
    public final ArrayDeque<imf<?, ?>> runningSyncCalls;

    /* renamed from: g, reason: from kotlin metadata */
    public ExecutorService executorService;

    /* renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy h = LazyKt.lazy(new Function0<LogicDispatcher>() { // from class: com.heytap.nearx.cloudconfig.datasource.task.LogicDispatcher$Companion$instance$2
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final LogicDispatcher invoke() {
            return new LogicDispatcher(null, 1, 0 == true ? 1 : 0);
        }
    });

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/task/LogicDispatcher$a;", "", "<init>", "()V", "Ljava/util/concurrent/ExecutorService;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/concurrent/ExecutorService;", "Lcom/heytap/nearx/cloudconfig/datasource/task/LogicDispatcher;", "instance$delegate", "Lkotlin/Lazy;", "b", "()Lcom/heytap/nearx/cloudconfig/datasource/task/LogicDispatcher;", "instance", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.nearx.cloudconfig.datasource.task.LogicDispatcher$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/lang/Thread;", "it", "Ljava/lang/Runnable;", "kotlin.jvm.PlatformType", "newThread"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.heytap.nearx.cloudconfig.datasource.task.LogicDispatcher$a$a, reason: collision with other inner class name */
        public static final class ThreadFactoryC0468a implements ThreadFactory {
            public static final ThreadFactoryC0468a i = new ThreadFactoryC0468a();

            @Override // java.util.concurrent.ThreadFactory
            @NotNull
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, "Config Logic");
                thread.setDaemon(true);
                return thread;
            }
        }

        public Companion() {
        }

        @NotNull
        public final ExecutorService a() {
            return new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), ThreadFactoryC0468a.i);
        }

        @NotNull
        public final LogicDispatcher b() {
            return (LogicDispatcher) LogicDispatcher.h.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public LogicDispatcher(ExecutorService executorService) {
        this.executorService = executorService;
        this.maxRequests = 64;
        this.maxRequestsPerModule = 5;
        this.readyAsyncLogics = new ArrayDeque<>();
        this.runningAsyncLogics = new ArrayDeque<>();
        this.runningSyncCalls = new ArrayDeque<>();
    }

    public final synchronized <Out> void b(@NotNull imf<?, Out> call) {
        Intrinsics.checkParameterIsNotNull(call, "call");
        this.runningSyncCalls.add(call);
    }

    public final boolean c(@NotNull String moduleId) {
        Intrinsics.checkParameterIsNotNull(moduleId, "moduleId");
        return d(moduleId) != null;
    }

    public final imf<?, ?>.a d(String moduleId) {
        Iterator<imf<?, ?>.a> it = this.runningAsyncLogics.iterator();
        while (it.hasNext()) {
            imf<?, ?>.a next = it.next();
            if (Intrinsics.areEqual(next.getId(), moduleId)) {
                return next;
            }
        }
        Iterator<imf<?, ?>.a> it2 = this.readyAsyncLogics.iterator();
        while (it2.hasNext()) {
            imf<?, ?>.a next2 = it2.next();
            if (Intrinsics.areEqual(next2.getId(), moduleId)) {
                return next2;
            }
        }
        return null;
    }

    public final void e(@NotNull imf<?, ?>.a call) {
        Intrinsics.checkParameterIsNotNull(call, "call");
        call.getLogicPerModule().decrementAndGet();
        g(this.runningAsyncLogics, call);
    }

    public final void f(@NotNull imf<?, ?> call) {
        Intrinsics.checkParameterIsNotNull(call, "call");
        g(this.runningSyncCalls, call);
    }

    public final <T> void g(Deque<T> calls, T call) {
        Runnable runnable;
        synchronized (this) {
            if (!calls.remove(call)) {
                throw new AssertionError("ILogic wasn't in-flight!");
            }
            runnable = this.idleCallback;
            Unit unit = Unit.INSTANCE;
        }
        if (h() || runnable == null) {
            return;
        }
        runnable.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [T, com.oplus.aiunit.vision.imf$a] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.oplus.aiunit.vision.imf$a] */
    public final boolean h() {
        int i;
        boolean z;
        Thread.holdsLock(this);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this) {
            try {
                Iterator<imf<?, ?>.a> it = this.readyAsyncLogics.iterator();
                Intrinsics.checkExpressionValueIsNotNull(it, "this.readyAsyncLogics.iterator()");
                while (it.hasNext()) {
                    npc next = it.next();
                    if (next == null) {
                        throw new TypeCastException("null cannot be cast to non-null type com.heytap.nearx.cloudconfig.datasource.task.RealExecutor<*, *>.AsyncLogic");
                    }
                    objectRef.element = (imf.a) next;
                    if (this.runningAsyncLogics.size() >= this.maxRequests) {
                        break;
                    }
                    if (((imf.a) objectRef.element).getLogicPerModule().get() < this.maxRequestsPerModule) {
                        it.remove();
                        ((imf.a) objectRef.element).getLogicPerModule().incrementAndGet();
                        copyOnWriteArrayList.add((imf.a) objectRef.element);
                        this.runningAsyncLogics.add((imf.a) objectRef.element);
                    }
                }
                z = i() > 0;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = copyOnWriteArrayList.size();
        for (i = 0; i < size; i++) {
            Object obj = copyOnWriteArrayList.get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "executableCalls.get(i)");
            ?? r6 = (imf.a) obj;
            objectRef.element = r6;
            r6.b(this.executorService);
        }
        return z;
    }

    public final synchronized int i() {
        return this.runningAsyncLogics.size() + this.runningSyncCalls.size();
    }

    public /* synthetic */ LogicDispatcher(ExecutorService executorService, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? INSTANCE.a() : executorService);
    }
}
