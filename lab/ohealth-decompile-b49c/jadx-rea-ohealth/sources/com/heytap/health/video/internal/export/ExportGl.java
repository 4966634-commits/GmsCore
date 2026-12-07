package com.heytap.health.video.internal.export;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.internal.export.ExportGl;
import com.oplus.aiunit.vision.iho;
import com.oplus.aiunit.vision.tho;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.android.HandlerDispatcherKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001:\u00012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0002\b\bH\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u001c\u0010\u001d\u001a\n \u001a*\u0004\u0018\u00010\u00190\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0017\u0010-\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b#\u0010,R\u0013\u0010/\u001a\u0004\u0018\u00010\"8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010.R\u0011\u00101\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b\u001b\u00100¨\u00063"}, d2 = {"Lcom/heytap/health/video/internal/export/ExportGl;", "", "<init>", "()V", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicInteger;", "b", "Ljava/util/concurrent/atomic/AtomicInteger;", "nextSessionId", "Ljava/lang/ThreadLocal;", "Lcom/heytap/health/video/internal/export/ExportGl$a;", "c", "Ljava/lang/ThreadLocal;", "sessionTls", "activeSessions", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "e", "Ljava/util/concurrent/ExecutorService;", "sharedFallbackExecutor", "Landroid/os/HandlerThread;", "f", "Landroid/os/HandlerThread;", "sharedFallbackHandlerThread", "Landroid/os/Handler;", "g", "Landroid/os/Handler;", "sharedFallbackHandler", "Lkotlinx/coroutines/CoroutineDispatcher;", CmcdData.STREAMING_FORMAT_HLS, "Lkotlinx/coroutines/CoroutineDispatcher;", "sharedFallbackDispatcher", "", "Ljava/lang/String;", "()Ljava/lang/String;", "handlerModeLabel", "()Landroid/os/Handler;", "handler", "()Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportGl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportGl.kt\ncom/heytap/health/video/internal/export/ExportGl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
/* loaded from: classes10.dex */
public final class ExportGl {

    @NotNull
    public static final ExportGl a = new ExportGl();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicInteger nextSessionId = new AtomicInteger(0);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final ThreadLocal<a> sessionTls = new ThreadLocal<>();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final AtomicInteger activeSessions = new AtomicInteger(0);

    /* renamed from: e, reason: from kotlin metadata */
    public static final ExecutorService sharedFallbackExecutor;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final HandlerThread sharedFallbackHandlerThread;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Handler sharedFallbackHandler;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineDispatcher sharedFallbackDispatcher;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final String handlerModeLabel;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0002\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0011B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u0011\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0015\u0010\u001cR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/video/internal/export/ExportGl$a;", "", "", "id", "", "threadName", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "Landroid/os/Handler;", "handler", "Lkotlin/Function0;", "", "shutdownAction", "<init>", "(ILjava/lang/String;Lkotlinx/coroutines/CoroutineDispatcher;Landroid/os/Handler;Lkotlin/jvm/functions/Function0;)V", "e", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "()I", "b", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "Lkotlinx/coroutines/CoroutineDispatcher;", "()Lkotlinx/coroutines/CoroutineDispatcher;", "Landroid/os/Handler;", "()Landroid/os/Handler;", "Lkotlin/jvm/functions/Function0;", "f", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata */
        public final int id;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String threadName;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final CoroutineDispatcher dispatcher;

        /* renamed from: d, reason: from kotlin metadata */
        @Nullable
        public final Handler handler;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final Function0<Unit> shutdownAction;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/video/internal/export/ExportGl$a$a;", "", "<init>", "()V", "", "id", "Lcom/heytap/health/video/internal/export/ExportGl$a;", "d", "(I)Lcom/heytap/health/video/internal/export/ExportGl$a;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nExportGl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportGl.kt\ncom/heytap/health/video/internal/export/ExportGl$GlSession$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
        /* renamed from: com.heytap.health.video.internal.export.ExportGl$a$a, reason: collision with other inner class name and from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static final Unit e(HandlerThread handlerThread) {
                handlerThread.quitSafely();
                return Unit.INSTANCE;
            }

            public static final Thread f(String str, Runnable runnable) {
                Thread thread = new Thread(runnable, str);
                thread.setDaemon(true);
                return thread;
            }

            public static final Unit g(ExecutorCoroutineDispatcher executorCoroutineDispatcher, ExecutorService executorService) {
                executorCoroutineDispatcher.close();
                executorService.shutdown();
                return Unit.INSTANCE;
            }

            @NotNull
            public final a d(int id) {
                final String str = "videosdk-export-gl-" + id;
                if (iho.a.h()) {
                    final HandlerThread handlerThread = new HandlerThread(str);
                    handlerThread.start();
                    Handler handler = new Handler(handlerThread.getLooper());
                    return new a(id, str, HandlerDispatcherKt.from$default(handler, null, 1, null), handler, new Function0() { // from class: com.oplus.aiunit.vision.ka7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ExportGl.a.Companion.e(handlerThread);
                        }
                    });
                }
                final ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.oplus.aiunit.vision.la7
                    @Override // java.util.concurrent.ThreadFactory
                    public final Thread newThread(Runnable runnable) {
                        return ExportGl.a.Companion.f(str, runnable);
                    }
                });
                Intrinsics.checkNotNull(executorServiceNewSingleThreadExecutor);
                final ExecutorCoroutineDispatcher executorCoroutineDispatcherFrom = ExecutorsKt.from(executorServiceNewSingleThreadExecutor);
                return new a(id, str, executorCoroutineDispatcherFrom, null, new Function0() { // from class: com.oplus.aiunit.vision.ma7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ExportGl.a.Companion.g(executorCoroutineDispatcherFrom, executorServiceNewSingleThreadExecutor);
                    }
                });
            }

            public Companion() {
            }
        }

        public a(int i, @NotNull String threadName, @NotNull CoroutineDispatcher dispatcher, @Nullable Handler handler, @NotNull Function0<Unit> shutdownAction) {
            Intrinsics.checkNotNullParameter(threadName, "threadName");
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(shutdownAction, "shutdownAction");
            this.id = i;
            this.threadName = threadName;
            this.dispatcher = dispatcher;
            this.handler = handler;
            this.shutdownAction = shutdownAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CoroutineDispatcher getDispatcher() {
            return this.dispatcher;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Handler getHandler() {
            return this.handler;
        }

        /* renamed from: c, reason: from getter */
        public final int getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getThreadName() {
            return this.threadName;
        }

        public final void e() {
            this.shutdownAction.invoke();
        }
    }

    static {
        CoroutineDispatcher coroutineDispatcherFrom;
        ExecutorService sharedFallbackExecutor2 = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.oplus.aiunit.vision.ja7
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return ExportGl.h(runnable);
            }
        });
        sharedFallbackExecutor = sharedFallbackExecutor2;
        HandlerThread handlerThread = new HandlerThread("videosdk-export-gl-fallback-ht");
        handlerThread.start();
        sharedFallbackHandlerThread = handlerThread;
        Handler handler = new Handler(handlerThread.getLooper());
        sharedFallbackHandler = handler;
        iho ihoVar = iho.a;
        if (ihoVar.h()) {
            coroutineDispatcherFrom = HandlerDispatcherKt.from$default(handler, null, 1, null);
        } else {
            Intrinsics.checkNotNullExpressionValue(sharedFallbackExecutor2, "sharedFallbackExecutor");
            coroutineDispatcherFrom = ExecutorsKt.from(sharedFallbackExecutor2);
        }
        sharedFallbackDispatcher = coroutineDispatcherFrom;
        String str = ihoVar.h() ? "handlerThread" : "plainExecutor";
        handlerModeLabel = str;
        tho.d("ExportGl", "exportGlHandler=" + str + " concurrentMax=" + ihoVar.g());
    }

    public static final Thread h(Runnable runnable) {
        Thread thread = new Thread(runnable, "videosdk-export-gl-fallback");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Continuation<? super Unit> continuation) {
        ExportGl$acquireSessionPermit$1 exportGl$acquireSessionPermit$1;
        if (continuation instanceof ExportGl$acquireSessionPermit$1) {
            exportGl$acquireSessionPermit$1 = (ExportGl$acquireSessionPermit$1) continuation;
            int i = exportGl$acquireSessionPermit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                exportGl$acquireSessionPermit$1.label = i - Integer.MIN_VALUE;
            } else {
                exportGl$acquireSessionPermit$1 = new ExportGl$acquireSessionPermit$1(this, continuation);
            }
        }
        Object obj = exportGl$acquireSessionPermit$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = exportGl$acquireSessionPermit$1.label;
        if (i2 != 0 && i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            int iCoerceIn = RangesKt.coerceIn(iho.a.g(), 1, 16);
            AtomicInteger atomicInteger = activeSessions;
            int i3 = atomicInteger.get();
            if (i3 < iCoerceIn && atomicInteger.compareAndSet(i3, i3 + 1)) {
                return Unit.INSTANCE;
            }
            exportGl$acquireSessionPermit$1.I$0 = iCoerceIn;
            exportGl$acquireSessionPermit$1.I$1 = i3;
            exportGl$acquireSessionPermit$1.label = 1;
        } while (DelayKt.delay(20L, exportGl$acquireSessionPermit$1) != coroutine_suspended);
        return coroutine_suspended;
    }

    @NotNull
    public final CoroutineDispatcher e() {
        CoroutineDispatcher dispatcher;
        a aVar = sessionTls.get();
        return (aVar == null || (dispatcher = aVar.getDispatcher()) == null) ? sharedFallbackDispatcher : dispatcher;
    }

    @Nullable
    public final Handler f() {
        a aVar = sessionTls.get();
        if (aVar != null) {
            return aVar.getHandler();
        }
        if (iho.a.h()) {
            return sharedFallbackHandler;
        }
        return null;
    }

    @NotNull
    public final String g() {
        return handlerModeLabel;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e3, code lost:
    
        if (r11 == r1) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.String] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> Object i(@NotNull Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        ExportGl$withSession$1 exportGl$withSession$1;
        a aVarD;
        if (continuation instanceof ExportGl$withSession$1) {
            exportGl$withSession$1 = (ExportGl$withSession$1) continuation;
            int i = exportGl$withSession$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                exportGl$withSession$1.label = i - Integer.MIN_VALUE;
            } else {
                exportGl$withSession$1 = new ExportGl$withSession$1(this, continuation);
            }
        }
        Object objWithContext = exportGl$withSession$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = exportGl$withSession$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objWithContext);
                a aVar = sessionTls.get();
                if (aVar != null) {
                    exportGl$withSession$1.L$0 = SpillingKt.nullOutSpilledVariable(function2);
                    exportGl$withSession$1.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
                    exportGl$withSession$1.I$0 = 0;
                    exportGl$withSession$1.label = 1;
                    Object objCoroutineScope = CoroutineScopeKt.coroutineScope(function2, exportGl$withSession$1);
                    if (objCoroutineScope != coroutine_suspended) {
                        return objCoroutineScope;
                    }
                } else {
                    exportGl$withSession$1.L$0 = function2;
                    exportGl$withSession$1.label = 2;
                    if (d(exportGl$withSession$1) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                ResultKt.throwOnFailure(objWithContext);
                return objWithContext;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVarD = (a) exportGl$withSession$1.L$1;
                ResultKt.throwOnFailure(objWithContext);
                return objWithContext;
            }
            function2 = (Function2) exportGl$withSession$1.L$0;
            ResultKt.throwOnFailure(objWithContext);
            aVarD = a.INSTANCE.d(nextSessionId.getAndIncrement());
            tho.d("ExportGl", "session#" + aVarD.getId() + " start thread=" + aVarD.getThreadName() + " active=" + activeSessions.get());
            CoroutineDispatcher dispatcher = aVarD.getDispatcher();
            ExportGl$withSession$3 exportGl$withSession$3 = new ExportGl$withSession$3(aVarD, function2, null);
            exportGl$withSession$1.L$0 = SpillingKt.nullOutSpilledVariable(function2);
            exportGl$withSession$1.L$1 = aVarD;
            exportGl$withSession$1.label = 3;
            objWithContext = BuildersKt.withContext(dispatcher, exportGl$withSession$3, exportGl$withSession$1);
        } finally {
            this.e();
            int iDecrementAndGet = activeSessions.decrementAndGet();
            tho.d("ExportGl", "session#" + this.getId() + " end active=" + iDecrementAndGet);
        }
    }
}
