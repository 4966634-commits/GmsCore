package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\"\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\u001d\u0010'\u001a\u00020#8\u0006¢\u0006\u0012\n\u0004\b \u0010$\u0012\u0004\b&\u0010\r\u001a\u0004\b\u001f\u0010%R$\u0010.\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00103\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010/\u001a\u0004\b\u0018\u00100\"\u0004\b1\u00102R$\u00109\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00105\u001a\u0004\b\u0013\u00106\"\u0004\b7\u00108R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010;¨\u0006="}, d2 = {"Lcom/oplus/aiunit/vision/vb3;", "", "", "workerThreadName", "<init>", "(Ljava/lang/String;)V", "Landroid/media/MediaExtractor;", "extractorArg", "", "j", "(Landroid/media/MediaExtractor;)I", "", CmcdData.STREAMING_FORMAT_HLS, "()V", "", "delayUs", TtmlNode.TAG_P, "(J)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "g", "()Ljava/lang/String;", "", "b", "Z", "e", "()Z", "n", "(Z)V", "released", "c", "d", CmcdData.OBJECT_TYPE_MANIFEST, "playing", "Ljava/lang/Object;", "Ljava/lang/Object;", "()Ljava/lang/Object;", "getPauseLock$annotations", "pauseLock", "Ljava/lang/Thread;", "Ljava/lang/Thread;", "f", "()Ljava/lang/Thread;", "o", "(Ljava/lang/Thread;)V", "workerThread", "Landroid/media/MediaExtractor;", "()Landroid/media/MediaExtractor;", CmcdData.STREAM_TYPE_LIVE, "(Landroid/media/MediaExtractor;)V", "extractor", "Landroid/media/MediaCodec;", "Landroid/media/MediaCodec;", "()Landroid/media/MediaCodec;", "k", "(Landroid/media/MediaCodec;)V", "codec", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "frameSleepEpoch", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCodecPreviewDecoderSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodecPreviewDecoderSession.kt\ncom/heytap/health/video/playback/CodecPreviewDecoderSession\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
/* loaded from: classes10.dex */
public final class vb3 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String workerThreadName;

    /* renamed from: b, reason: from kotlin metadata */
    public volatile boolean released;

    /* renamed from: c, reason: from kotlin metadata */
    public volatile boolean playing;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Object pauseLock;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Thread workerThread;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public MediaExtractor extractor;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public MediaCodec codec;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger frameSleepEpoch;

    public vb3(@NotNull String workerThreadName) {
        Intrinsics.checkNotNullParameter(workerThreadName, "workerThreadName");
        this.workerThreadName = workerThreadName;
        this.playing = true;
        this.pauseLock = new Object();
        this.frameSleepEpoch = new AtomicInteger(0);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final MediaCodec getCodec() {
        return this.codec;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final MediaExtractor getExtractor() {
        return this.extractor;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Object getPauseLock() {
        return this.pauseLock;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getPlaying() {
        return this.playing;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getReleased() {
        return this.released;
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final Thread getWorkerThread() {
        return this.workerThread;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getWorkerThreadName() {
        return this.workerThreadName;
    }

    public final void h() {
        this.frameSleepEpoch.incrementAndGet();
        synchronized (this.pauseLock) {
            this.pauseLock.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void i() {
        Unit unit;
        Unit unit2;
        Unit unit3;
        try {
            Result.Companion companion = Result.INSTANCE;
            MediaCodec mediaCodec = this.codec;
            if (mediaCodec != null) {
                mediaCodec.stop();
                unit3 = Unit.INSTANCE;
            } else {
                unit3 = null;
            }
            Result.m4889constructorimpl(unit3);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        try {
            MediaCodec mediaCodec2 = this.codec;
            if (mediaCodec2 != null) {
                mediaCodec2.release();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.m4889constructorimpl(unit2);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            MediaExtractor mediaExtractor = this.extractor;
            if (mediaExtractor != null) {
                mediaExtractor.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m4889constructorimpl(unit);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th3));
        }
        this.codec = null;
        this.extractor = null;
    }

    public final int j(@NotNull MediaExtractor extractorArg) {
        Intrinsics.checkNotNullParameter(extractorArg, "extractorArg");
        int trackCount = extractorArg.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            MediaFormat trackFormat = extractorArg.getTrackFormat(i);
            Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
            String string = trackFormat.getString("mime");
            if (string != null && StringsKt.startsWith$default(string, "video/", false, 2, (Object) null)) {
                return i;
            }
        }
        return -1;
    }

    public final void k(@Nullable MediaCodec mediaCodec) {
        this.codec = mediaCodec;
    }

    public final void l(@Nullable MediaExtractor mediaExtractor) {
        this.extractor = mediaExtractor;
    }

    public final void m(boolean z) {
        this.playing = z;
    }

    public final void n(boolean z) {
        this.released = z;
    }

    public final void o(@Nullable Thread thread) {
        this.workerThread = thread;
    }

    public final void p(long delayUs) {
        if (delayUs <= 0) {
            return;
        }
        int i = this.frameSleepEpoch.get();
        long jNanoTime = System.nanoTime() + (delayUs * 1000);
        synchronized (this.pauseLock) {
            while (this.playing && !this.released && this.frameSleepEpoch.get() == i) {
                try {
                    long jNanoTime2 = jNanoTime - System.nanoTime();
                    if (jNanoTime2 <= 0) {
                        return;
                    }
                    long j = jNanoTime2 / 1000000;
                    int i2 = (int) (jNanoTime2 % 1000000);
                    if (j == 0 && i2 == 0) {
                        return;
                    } else {
                        this.pauseLock.wait(j, i2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
