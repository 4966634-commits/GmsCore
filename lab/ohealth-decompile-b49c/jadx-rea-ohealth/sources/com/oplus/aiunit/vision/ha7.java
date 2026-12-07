package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010\"\u001a\n  *\u0004\u0018\u00010\u001f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u001e\u0010'\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010)R\u001c\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00100¨\u00062"}, d2 = {"Lcom/oplus/aiunit/vision/ha7;", "", "", "parallelism", "maxInFlight", "Lkotlin/Function0;", "", "cancelCheck", "<init>", "(IILkotlin/jvm/functions/Function0;)V", "", "block", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function0;)V", "f", "()V", CmcdData.STREAMING_FORMAT_HLS, "", "timeoutMs", "d", "(J)V", "g", "()Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Lkotlin/jvm/functions/Function0;", "", "c", "Ljava/lang/String;", "tag", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "executor", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/Future;", "e", "Ljava/util/concurrent/CopyOnWriteArrayList;", "pending", "Ljava/util/concurrent/Semaphore;", "Ljava/util/concurrent/Semaphore;", "semaphore", "Ljava/util/concurrent/atomic/AtomicReference;", "", "Ljava/util/concurrent/atomic/AtomicReference;", "writeError", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "aborted", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportFrameWritePool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportFrameWritePool.kt\ncom/heytap/health/video/internal/export/ExportFrameWritePool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n1#2:120\n1869#3,2:121\n1869#3,2:123\n*S KotlinDebug\n*F\n+ 1 ExportFrameWritePool.kt\ncom/heytap/health/video/internal/export/ExportFrameWritePool\n*L\n78#1:121,2\n99#1:123,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ha7 {

    /* renamed from: a, reason: from kotlin metadata */
    public final int maxInFlight;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> cancelCheck;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    /* renamed from: d, reason: from kotlin metadata */
    public final ExecutorService executor;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CopyOnWriteArrayList<Future<?>> pending;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Semaphore semaphore;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<Throwable> writeError;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean aborted;

    public ha7() {
        this(0, 0, null, 7, null);
    }

    public static final boolean c() {
        return false;
    }

    public static /* synthetic */ void e(ha7 ha7Var, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 15000;
        }
        ha7Var.d(j);
    }

    public static final void j(ha7 ha7Var, Function0 function0) {
        try {
            if (!ha7Var.g()) {
                function0.invoke();
            }
        } catch (Throwable th) {
            try {
                if (!ha7Var.g()) {
                    qxe.a(ha7Var.writeError, null, th);
                    tho.c(ha7Var.tag, "async frame write failed", th);
                }
            } finally {
                ha7Var.semaphore.release();
            }
        }
    }

    public final void d(long timeoutMs) {
        this.aborted.set(true);
        Iterator<T> it = this.pending.iterator();
        while (it.hasNext()) {
            ((Future) it.next()).cancel(true);
        }
        this.executor.shutdownNow();
        long jNanoTime = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(timeoutMs);
        Iterator<Future<?>> it2 = this.pending.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Future<?> next = it2.next();
            long jNanoTime2 = jNanoTime - System.nanoTime();
            if (jNanoTime2 <= 0) {
                break;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m4889constructorimpl(next.get(jNanoTime2, TimeUnit.NANOSECONDS));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.pending.clear();
        if (this.executor.awaitTermination(Math.max(0L, TimeUnit.NANOSECONDS.toMillis(jNanoTime - System.nanoTime())), TimeUnit.MILLISECONDS)) {
            return;
        }
        tho.e(this.tag, "write pool awaitTermination timed out after abort");
        this.executor.shutdownNow();
    }

    public final void f() throws Throwable {
        Iterator<T> it = this.pending.iterator();
        while (it.hasNext()) {
            ((Future) it.next()).get();
        }
        Throwable th = this.writeError.get();
        if (th != null) {
            throw th;
        }
    }

    public final boolean g() {
        return this.aborted.get() || this.cancelCheck.invoke().booleanValue();
    }

    public final void h() {
        this.aborted.set(true);
        try {
            Result.Companion companion = Result.INSTANCE;
            this.executor.shutdown();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        try {
            if (!this.executor.awaitTermination(30L, TimeUnit.SECONDS)) {
                this.executor.shutdownNow();
            }
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        this.pending.clear();
    }

    public final void i(@NotNull final Function0<Unit> block) throws Throwable {
        Intrinsics.checkNotNullParameter(block, "block");
        Throwable th = this.writeError.get();
        if (th != null) {
            throw th;
        }
        if (g()) {
            return;
        }
        this.semaphore.acquire();
        if (g()) {
            this.semaphore.release();
            return;
        }
        Throwable th2 = this.writeError.get();
        if (th2 != null) {
            this.semaphore.release();
            throw th2;
        }
        this.pending.add(this.executor.submit(new Runnable() { // from class: com.oplus.aiunit.vision.ga7
            @Override // java.lang.Runnable
            public final void run() {
                ha7.j(this.i, block);
            }
        }));
        Throwable th3 = this.writeError.get();
        if (th3 != null) {
            throw th3;
        }
    }

    public ha7(int i, int i2, @NotNull Function0<Boolean> cancelCheck) {
        Intrinsics.checkNotNullParameter(cancelCheck, "cancelCheck");
        this.maxInFlight = i2;
        this.cancelCheck = cancelCheck;
        this.tag = "ExportFrameWritePool";
        this.executor = Executors.newFixedThreadPool(i);
        this.pending = new CopyOnWriteArrayList<>();
        this.semaphore = new Semaphore(i2);
        this.writeError = new AtomicReference<>(null);
        this.aborted = new AtomicBoolean(false);
    }

    public /* synthetic */ ha7(int i, int i2, Function0 function0, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? Math.max(2, Runtime.getRuntime().availableProcessors() / 2) : i, (i3 & 2) != 0 ? 4 : i2, (i3 & 4) != 0 ? new Function0() { // from class: com.oplus.aiunit.vision.fa7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ha7.c());
            }
        } : function0);
    }
}
