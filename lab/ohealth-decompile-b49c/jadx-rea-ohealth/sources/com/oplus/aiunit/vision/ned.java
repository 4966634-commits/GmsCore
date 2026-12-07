package com.oplus.aiunit.vision;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/ned;", "", "<init>", "()V", "", "namePrefix", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "b", "(Ljava/lang/String;)Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "seq", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOffscreenOverlayExportDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OffscreenOverlayExportDispatcher.kt\ncom/heytap/health/video/depth/OffscreenOverlayExportDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1#2:23\n*E\n"})
/* loaded from: classes10.dex */
public final class ned {

    @NotNull
    public static final ned a = new ned();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicInteger seq = new AtomicInteger(0);

    public static /* synthetic */ ExecutorCoroutineDispatcher c(ned nedVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "videosdk-overlay-offscreen";
        }
        return nedVar.b(str);
    }

    public static final Thread d(String str, int i, Runnable runnable) {
        Thread thread = new Thread(runnable, str + "-" + i);
        thread.setDaemon(true);
        return thread;
    }

    @NotNull
    public final ExecutorCoroutineDispatcher b(@NotNull final String namePrefix) {
        Intrinsics.checkNotNullParameter(namePrefix, "namePrefix");
        final int iIncrementAndGet = seq.incrementAndGet();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.oplus.aiunit.vision.med
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return ned.d(namePrefix, iIncrementAndGet, runnable);
            }
        });
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        return ExecutorsKt.from(executorServiceNewSingleThreadExecutor);
    }
}
