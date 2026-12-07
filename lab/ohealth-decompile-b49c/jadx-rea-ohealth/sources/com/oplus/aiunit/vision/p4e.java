package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010\"\u001a\b\u0018\u00010\u001fR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u0016\u0010+\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010*¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/p4e;", "", "Lcom/oplus/aiunit/vision/wze;", "packetDataProcessor", "", "fetcherName", "<init>", "(Lcom/oplus/aiunit/vision/wze;Ljava/lang/String;)V", "", "data", "", "f", "([B)V", "", "j", "()I", "", "g", "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "savingData", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/wze;", "b", "Ljava/lang/String;", "Ljava/util/concurrent/LinkedBlockingQueue;", "c", "Ljava/util/concurrent/LinkedBlockingQueue;", "saveDataQueue", "Lcom/oplus/aiunit/vision/p4e$a;", "d", "Lcom/oplus/aiunit/vision/p4e$a;", "saveDataThread", "Ljava/util/concurrent/CountDownLatch;", "e", "Ljava/util/concurrent/CountDownLatch;", "saveResultDownLatch", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "saveResultCode", "Z", "noMoreData", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class p4e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final wze packetDataProcessor;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String fetcherName;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final LinkedBlockingQueue<byte[]> saveDataQueue;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public a saveDataThread;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CountDownLatch saveResultDownLatch;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger saveResultCode;

    /* renamed from: g, reason: from kotlin metadata */
    public volatile boolean noMoreData;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0006R\u0016\u0010\r\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/p4e$a;", "Ljava/lang/Thread;", "<init>", "(Lcom/oplus/aiunit/vision/p4e;)V", "", "run", "()V", "", "b", "()Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "running", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends Thread {

        /* renamed from: i, reason: from kotlin metadata */
        public volatile boolean running = true;

        public a() {
        }

        public final void a() {
            this.running = false;
            interrupt();
        }

        public final boolean b() {
            return isAlive() && this.running;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
        
            com.oplus.aiunit.vision.f2b.o("Data-Sync", "noMore data break packet data save cycle");
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            while (true) {
                try {
                    try {
                        if (!this.running) {
                            break;
                        }
                        if (p4e.this.saveDataQueue.isEmpty() && p4e.this.noMoreData) {
                            break;
                        }
                        byte[] bArr = (byte[]) p4e.this.saveDataQueue.take();
                        p4e p4eVar = p4e.this;
                        Intrinsics.checkNotNull(bArr);
                        p4eVar.h(bArr);
                    } catch (InterruptedException e) {
                        f2b.g("Data-Sync", p4e.this.fetcherName + " run: ex " + e);
                        p4e.this.saveResultDownLatch.countDown();
                        return;
                    }
                } catch (Throwable th) {
                    p4e.this.saveResultDownLatch.countDown();
                    throw th;
                }
            }
            p4e.this.saveResultDownLatch.countDown();
        }
    }

    public p4e(@NotNull wze packetDataProcessor, @NotNull String fetcherName) {
        Intrinsics.checkNotNullParameter(packetDataProcessor, "packetDataProcessor");
        Intrinsics.checkNotNullParameter(fetcherName, "fetcherName");
        this.packetDataProcessor = packetDataProcessor;
        this.fetcherName = fetcherName;
        this.saveDataQueue = new LinkedBlockingQueue<>();
        this.saveResultDownLatch = new CountDownLatch(1);
        this.saveResultCode = new AtomicInteger(1);
    }

    public final void f(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.saveDataQueue.offer(data);
        i();
    }

    public final boolean g() {
        return this.saveResultCode.get() != 1;
    }

    public final void h(byte[] savingData) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (this.packetDataProcessor.e(savingData).getProcessCode() != 1) {
                this.saveResultCode.set(4);
                a aVar = this.saveDataThread;
                if (aVar != null) {
                    aVar.a();
                }
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.o("Data-Sync", this.fetcherName + " processHasMorePacketData error " + thM4892exceptionOrNullimpl.getMessage());
            this.saveResultCode.set(3);
        }
    }

    public final synchronized void i() {
        a aVar = this.saveDataThread;
        if (aVar == null || aVar == null || !aVar.b()) {
            this.saveResultCode.set(1);
            a aVar2 = this.saveDataThread;
            if (aVar2 != null) {
                aVar2.a();
            }
            a aVar3 = new a();
            this.saveDataThread = aVar3;
            aVar3.start();
        }
    }

    public final int j() throws InterruptedException {
        this.noMoreData = true;
        try {
            this.saveResultDownLatch.await(60L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            fjm.c("Data-Sync", "result: ex " + e);
        }
        a aVar = this.saveDataThread;
        if (aVar != null) {
            aVar.a();
        }
        return this.saveResultCode.get();
    }
}
