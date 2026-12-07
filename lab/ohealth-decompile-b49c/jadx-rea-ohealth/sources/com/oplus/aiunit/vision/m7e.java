package com.oplus.aiunit.vision;

import android.os.SystemClock;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/m7e;", ExifInterface.GPS_DIRECTION_TRUE, "", "Ljava/util/concurrent/Callable;", "first", "second", "<init>", "(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)V", "", "stageOneTime", "stageTwoTime", "c", "(JJ)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/concurrent/Callable;", "getFirst", "()Ljava/util/concurrent/Callable;", "b", "getSecond", "", "Ljava/lang/String;", "TAG", "d", "Ljava/lang/Object;", "mResult", "e", TypedValues.TransitionType.S_FROM, "Ljava/util/concurrent/CountDownLatch;", "f", "Ljava/util/concurrent/CountDownLatch;", "firstWarn", "g", "doneLock", "Ljava/util/concurrent/atomic/AtomicInteger;", CmcdData.STREAMING_FORMAT_HLS, "Ljava/util/concurrent/atomic/AtomicInteger;", "atomicCount", "Lcom/oplus/aiunit/vision/k09;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/k09;", "firstThread", "j", "secondThread", "lib_apiprovider_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class m7e<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Callable<T> first;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Callable<T> second;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public volatile T mResult;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public volatile String from;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CountDownLatch firstWarn;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final CountDownLatch doneLock;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger atomicCount;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final k09 firstThread;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final k09 secondThread;

    public m7e(@NotNull Callable<T> first, @NotNull Callable<T> second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        this.first = first;
        this.second = second;
        this.TAG = "ParallelGetter";
        this.firstWarn = new CountDownLatch(1);
        this.doneLock = new CountDownLatch(1);
        this.atomicCount = new AtomicInteger(2);
        this.firstThread = new k09(new Runnable() { // from class: com.oplus.aiunit.vision.k7e
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                m7e.d(this.i);
            }
        });
        this.secondThread = new k09(new Runnable() { // from class: com.oplus.aiunit.vision.l7e
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                m7e.e(this.i);
            }
        });
    }

    public static final void d(m7e m7eVar) throws Exception {
        long jUptimeMillis = SystemClock.uptimeMillis();
        T tCall = m7eVar.first.call();
        m7eVar.mResult = tCall;
        m7eVar.firstWarn.countDown();
        int iDecrementAndGet = m7eVar.atomicCount.decrementAndGet();
        f2b.o(m7eVar.TAG, "first delay=" + (SystemClock.uptimeMillis() - jUptimeMillis) + " success=" + (tCall != null));
        if (tCall != null || iDecrementAndGet == 1) {
            m7eVar.from = "first";
            m7eVar.doneLock.countDown();
        }
    }

    public static final void e(m7e m7eVar) throws Exception {
        long jUptimeMillis = SystemClock.uptimeMillis();
        T tCall = m7eVar.second.call();
        m7eVar.mResult = tCall;
        int iDecrementAndGet = m7eVar.atomicCount.decrementAndGet();
        f2b.o(m7eVar.TAG, "second delay=" + (SystemClock.uptimeMillis() - jUptimeMillis) + " success=" + (tCall != null));
        if (tCall != null || iDecrementAndGet == 1) {
            m7eVar.from = "second";
            m7eVar.doneLock.countDown();
        }
    }

    @Nullable
    public final T c(long stageOneTime, long stageTwoTime) throws InterruptedException {
        String str;
        long jUptimeMillis;
        String str2;
        StringBuilder sb;
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        this.firstThread.start();
        try {
            this.firstWarn.await(stageOneTime, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            f2b.o(this.TAG, "firstStage with " + stageOneTime + " ex " + e);
        }
        if (this.mResult != null) {
            f2b.o(this.TAG, "call finish0 delay=" + (SystemClock.uptimeMillis() - jUptimeMillis2) + " from=" + this.from);
            return this.mResult;
        }
        this.secondThread.start();
        try {
            try {
                this.doneLock.await(stageTwoTime, TimeUnit.MILLISECONDS);
                str = this.TAG;
                jUptimeMillis = SystemClock.uptimeMillis() - jUptimeMillis2;
                str2 = this.from;
                sb = new StringBuilder();
            } catch (Exception e2) {
                f2b.o(this.TAG, "secondStage with " + stageTwoTime + " ex " + e2);
                str = this.TAG;
                jUptimeMillis = SystemClock.uptimeMillis() - jUptimeMillis2;
                str2 = this.from;
                sb = new StringBuilder();
            }
            sb.append("call finish delay=");
            sb.append(jUptimeMillis);
            sb.append(" from=");
            sb.append(str2);
            f2b.o(str, sb.toString());
            return this.mResult;
        } catch (Throwable th) {
            f2b.o(this.TAG, "call finish delay=" + (SystemClock.uptimeMillis() - jUptimeMillis2) + " from=" + this.from);
            throw th;
        }
    }
}
