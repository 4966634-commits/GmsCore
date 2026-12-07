package com.heytap.nearx.cloudconfig.observable;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.nearx.cloudconfig.observable.Scheduler;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00112\u00020\u0001:\u0004\n\u000f\u0007\fB\u0013\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/nearx/cloudconfig/observable/Scheduler;", "", "", "onMain", "<init>", "(Z)V", "Lcom/heytap/nearx/cloudconfig/observable/Scheduler$d;", "c", "()Lcom/heytap/nearx/cloudconfig/observable/Scheduler$d;", "Lcom/heytap/nearx/cloudconfig/observable/Scheduler$c;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "d", "()Lcom/heytap/nearx/cloudconfig/observable/Scheduler$c;", "mainWorker", "b", "Z", "f", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class Scheduler {
    public static final Scheduler d;

    /* renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    /* renamed from: a, reason: from kotlin metadata */
    public final Lazy mainWorker;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean onMain;
    public static ExecutorService c = Executors.newFixedThreadPool(5);
    public static final Scheduler e = new Scheduler(true);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001e\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/nearx/cloudconfig/observable/Scheduler$a;", "", "<init>", "()V", "Lcom/heytap/nearx/cloudconfig/observable/Scheduler;", "b", "()Lcom/heytap/nearx/cloudconfig/observable/Scheduler;", "Ljava/lang/Runnable;", "task", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Runnable;)V", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "ioExecutor", "Ljava/util/concurrent/ExecutorService;", "ioScheduler", "Lcom/heytap/nearx/cloudconfig/observable/Scheduler;", "mainScheduler", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.nearx.cloudconfig.observable.Scheduler$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        public final void a(@NotNull Runnable task) {
            Intrinsics.checkParameterIsNotNull(task, "task");
            Scheduler.c.execute(task);
        }

        @JvmStatic
        @NotNull
        public final Scheduler b() {
            return Scheduler.d;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/observable/Scheduler$b;", "Lcom/heytap/nearx/cloudconfig/observable/Scheduler$d;", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Ljava/util/concurrent/Executor;)V", "Ljava/lang/Runnable;", Constants.EXTRA_INTENT_ACTION, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Runnable;)V", "Ljava/util/concurrent/Executor;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class b implements d {

        /* renamed from: a, reason: from kotlin metadata */
        public final Executor executor;

        public b(@NotNull Executor executor) {
            Intrinsics.checkParameterIsNotNull(executor, "executor");
            this.executor = executor;
        }

        @Override // com.heytap.nearx.cloudconfig.observable.Scheduler.d
        public void a(@NotNull Runnable action) {
            Intrinsics.checkParameterIsNotNull(action, "action");
            this.executor.execute(action);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/observable/Scheduler$c;", "Lcom/heytap/nearx/cloudconfig/observable/Scheduler$d;", "<init>", "()V", "Ljava/lang/Runnable;", Constants.EXTRA_INTENT_ACTION, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Runnable;)V", "Landroid/os/Handler;", "Landroid/os/Handler;", "mainHandler", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class c implements d {

        /* renamed from: a, reason: from kotlin metadata */
        public final Handler mainHandler = new Handler(Looper.getMainLooper());

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        public static final class a implements Runnable {
            public final /* synthetic */ Runnable i;

            public a(Runnable runnable) {
                this.i = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.i.run();
            }
        }

        @Override // com.heytap.nearx.cloudconfig.observable.Scheduler.d
        public void a(@NotNull Runnable action) {
            Intrinsics.checkParameterIsNotNull(action, "action");
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                action.run();
            } else {
                this.mainHandler.post(new a(action));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/nearx/cloudconfig/observable/Scheduler$d;", "", "Ljava/lang/Runnable;", Constants.EXTRA_INTENT_ACTION, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Runnable;)V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public interface d {
        void a(@NotNull Runnable action);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        d = new Scheduler(false, 1, defaultConstructorMarker);
    }

    public Scheduler(boolean z) {
        this.onMain = z;
        this.mainWorker = LazyKt.lazy(new Function0<c>() { // from class: com.heytap.nearx.cloudconfig.observable.Scheduler$mainWorker$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Scheduler.c invoke() {
                return new Scheduler.c();
            }
        });
    }

    @NotNull
    public final d c() {
        if (this.onMain) {
            return d();
        }
        ExecutorService ioExecutor = c;
        Intrinsics.checkExpressionValueIsNotNull(ioExecutor, "ioExecutor");
        return new b(ioExecutor);
    }

    public final c d() {
        return (c) this.mainWorker.getValue();
    }

    public /* synthetic */ Scheduler(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
