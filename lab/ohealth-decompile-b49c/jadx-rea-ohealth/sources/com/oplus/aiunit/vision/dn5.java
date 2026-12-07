package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.view.Surface;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.render.VideoOrientation;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 W2\u00020\u0001:\u0001XBl\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012K\u0010\u0010\u001aG\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u001dJ/\u0010#\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u00132\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u0013¢\u0006\u0004\b&\u0010\u001dJ\r\u0010'\u001a\u00020\u0013¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0013¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\u000fH\u0014¢\u0006\u0004\b*\u0010\u0019J'\u0010-\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u0013H\u0002¢\u0006\u0004\b/\u00100JG\u00105\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u00132\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u00020!2\u0006\u00104\u001a\u00020!H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u000fH\u0002¢\u0006\u0004\b7\u0010\u0019J\u000f\u00108\u001a\u00020\u000fH\u0002¢\u0006\u0004\b8\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>RY\u0010\u0010\u001aG\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010FR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010F¨\u0006Y"}, d2 = {"Lcom/oplus/aiunit/vision/dn5;", "Lcom/oplus/aiunit/vision/rb3;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "videoUri", "Landroid/view/Surface;", "outputSurface", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "rotationDegrees", "", "onVideoSizeKnown", "<init>", "(Landroid/content/Context;Landroid/net/Uri;Landroid/view/Surface;Lkotlin/jvm/functions/Function3;)V", "", "playbackBaseUs", "lastPtsUs", "G", "(JJ)J", "v", "()V", "x", "positionMs", "u", "(J)V", ExifInterface.LONGITUDE_EAST, "minPtsUs", "maxPtsUs", "", "sequenceExport", "w", "(JJJZ)Z", "lastTargetMs", "D", "y", "()J", "z", "b", "targetMs", "currentMs", UserInfo.SEX_FEMALE, "(JJZ)Z", "t", "(JJJ)Z", "pumpAttempts", "lastOutputPtsUs", "inputEos", "useForwardPump", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(JJJIJZZ)V", "B", "C", "d", "Landroid/content/Context;", "e", "Landroid/net/Uri;", "f", "Landroid/view/Surface;", "g", "Lkotlin/jvm/functions/Function3;", "Ljava/util/concurrent/atomic/AtomicLong;", CmcdData.STREAMING_FORMAT_HLS, "Ljava/util/concurrent/atomic/AtomicLong;", "currentPtsUs", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "J", "durationUs", "j", "Z", "exportSequenceActive", "k", "lastExportTargetMs", "", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/Object;", "codecLock", "Ljava/util/concurrent/atomic/AtomicInteger;", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/concurrent/atomic/AtomicInteger;", "playbackClockEpoch", "n", "startPositionUs", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthStageDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthStageDecoder.kt\ncom/heytap/health/video/playback/DepthStageDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,493:1\n1#2:494\n*E\n"})
/* loaded from: classes10.dex */
public final class dn5 extends rb3 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Uri videoUri;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Surface outputSurface;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function3<Integer, Integer, Integer, Unit> onVideoSizeKnown;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong currentPtsUs;

    /* renamed from: i, reason: from kotlin metadata */
    public volatile long durationUs;

    /* renamed from: j, reason: from kotlin metadata */
    public volatile boolean exportSequenceActive;

    /* renamed from: k, reason: from kotlin metadata */
    public volatile long lastExportTargetMs;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Object codecLock;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger playbackClockEpoch;

    /* renamed from: n, reason: from kotlin metadata */
    public long startPositionUs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public dn5(@NotNull Context context, @NotNull Uri videoUri, @NotNull Surface outputSurface, @NotNull Function3<? super Integer, ? super Integer, ? super Integer, Unit> onVideoSizeKnown) {
        super("depth-composite-preview-player");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoUri, "videoUri");
        Intrinsics.checkNotNullParameter(outputSurface, "outputSurface");
        Intrinsics.checkNotNullParameter(onVideoSizeKnown, "onVideoSizeKnown");
        this.context = context;
        this.videoUri = videoUri;
        this.outputSurface = outputSurface;
        this.onVideoSizeKnown = onVideoSizeKnown;
        this.currentPtsUs = new AtomicLong(0L);
        this.lastExportTargetMs = Long.MIN_VALUE;
        this.codecLock = new Object();
        this.playbackClockEpoch = new AtomicInteger(0);
    }

    private final long G(long playbackBaseUs, long lastPtsUs) {
        if (e()) {
            return playbackBaseUs;
        }
        while (!e() && !f()) {
            s(100L);
        }
        return (System.nanoTime() / 1000) - lastPtsUs;
    }

    public final void A(long targetMs, long minPtsUs, long maxPtsUs, int pumpAttempts, long lastOutputPtsUs, boolean inputEos, boolean useForwardPump) {
        tho.e("DepthStageDecoder", "decodeSingleFrameForExport pump failed targetMs=" + targetMs + " minPtsUs=" + minPtsUs + " maxPtsUs=" + maxPtsUs + " pumpAttempts=" + pumpAttempts + " lastOutputPtsUs=" + lastOutputPtsUs + " inputEos=" + inputEos + " durationUs=" + this.durationUs + " forwardPump=" + useForwardPump + " exportSequenceActive=" + this.exportSequenceActive + " lastExportTargetMs=" + this.lastExportTargetMs + " posMs=" + (this.currentPtsUs.get() / 1000));
    }

    public final void B() throws IOException {
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(this.context, this.videoUri, (Map<String, String>) null);
        int iN = n(mediaExtractor);
        if (iN < 0) {
            throw new IllegalArgumentException("No video track found");
        }
        mediaExtractor.selectTrack(iN);
        MediaFormat trackFormat = mediaExtractor.getTrackFormat(iN);
        Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
        this.durationUs = trackFormat.containsKey("durationUs") ? trackFormat.getLong("durationUs") : 0L;
        this.onVideoSizeKnown.invoke(Integer.valueOf(trackFormat.getInteger("width")), Integer.valueOf(trackFormat.getInteger(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT)), Integer.valueOf(VideoOrientation.a.i(trackFormat)));
        String string = trackFormat.getString("mime");
        if (string == null) {
            throw new IllegalStateException("Missing mime");
        }
        MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string);
        Intrinsics.checkNotNullExpressionValue(mediaCodecCreateDecoderByType, "createDecoderByType(...)");
        p(mediaExtractor);
        o(mediaCodecCreateDecoderByType);
        mediaCodecCreateDecoderByType.configure(trackFormat, this.outputSurface, (MediaCrypto) null, 0);
        mediaCodecCreateDecoderByType.start();
        long j = this.startPositionUs;
        mediaExtractor.seekTo(j, 0);
        this.currentPtsUs.set(j);
    }

    public final void C() {
        MediaExtractor mediaExtractorD;
        MediaCodec mediaCodecC = c();
        if (mediaCodecC == null || (mediaExtractorD = d()) == null) {
            return;
        }
        mediaCodecC.flush();
        mediaExtractorD.seekTo(0L, 0);
    }

    public final void D(long lastTargetMs) {
        synchronized (this.codecLock) {
            try {
                this.exportSequenceActive = true;
                if (lastTargetMs != Long.MIN_VALUE) {
                    this.lastExportTargetMs = lastTargetMs;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void E(long positionMs) {
        Object objM4889constructorimpl;
        synchronized (this.codecLock) {
            if (f()) {
                return;
            }
            MediaCodec mediaCodecC = c();
            if (mediaCodecC == null) {
                return;
            }
            MediaExtractor mediaExtractorD = d();
            if (mediaExtractorD == null) {
                return;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                mediaCodecC.flush();
                mediaExtractorD.seekTo(RangesKt.coerceAtLeast(positionMs, 0L) * 1000, 0);
                this.currentPtsUs.set(RangesKt.coerceAtLeast(positionMs, 0L) * 1000);
                this.playbackClockEpoch.incrementAndGet();
                g();
                objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                tho.f("DepthStageDecoder", "seekTo ignored after release/flush race positionMs=" + positionMs, thM4892exceptionOrNullimpl);
            }
        }
    }

    public final boolean F(long targetMs, long currentMs, boolean sequenceExport) {
        return sequenceExport && this.lastExportTargetMs != Long.MIN_VALUE && targetMs >= this.lastExportTargetMs && currentMs <= targetMs + 150;
    }

    @Override // com.oplus.aiunit.vision.rb3
    public void b() {
        MediaCodec mediaCodecC;
        MediaExtractor mediaExtractorD;
        long j;
        long j2;
        int i;
        boolean z;
        long jNanoTime;
        int i2;
        int iDequeueInputBuffer;
        try {
            try {
                synchronized (this.codecLock) {
                    if (f()) {
                        return;
                    }
                    B();
                    Unit unit = Unit.INSTANCE;
                    long j3 = this.currentPtsUs.get();
                    long j4 = 1000;
                    long jNanoTime2 = (System.nanoTime() / 1000) - j3;
                    int i3 = this.playbackClockEpoch.get();
                    int i4 = 0;
                    boolean z2 = false;
                    while (!f()) {
                        jNanoTime2 = G(jNanoTime2, j3);
                        int i5 = this.playbackClockEpoch.get();
                        if (i5 != i3) {
                            j3 = this.currentPtsUs.get();
                            jNanoTime2 = (System.nanoTime() / j4) - j3;
                            i3 = i5;
                        }
                        synchronized (this.codecLock) {
                            try {
                                if (f() || (mediaCodecC = c()) == null || (mediaExtractorD = d()) == null) {
                                    j = j4;
                                    i = i4;
                                    z = z2;
                                    jNanoTime = 0;
                                    i2 = 1;
                                } else {
                                    j = j4;
                                    if (z2 || (iDequeueInputBuffer = mediaCodecC.dequeueInputBuffer(10000L)) < 0) {
                                        j2 = 0;
                                    } else {
                                        j2 = 0;
                                        ByteBuffer inputBuffer = mediaCodecC.getInputBuffer(iDequeueInputBuffer);
                                        if (inputBuffer != null) {
                                            int sampleData = mediaExtractorD.readSampleData(inputBuffer, i4);
                                            long sampleTime = mediaExtractorD.getSampleTime();
                                            if (sampleData < 0 || sampleTime < 0) {
                                                mediaCodecC.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                                z2 = true;
                                            } else {
                                                mediaCodecC.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, sampleTime, 0);
                                                mediaExtractorD.advance();
                                            }
                                        }
                                    }
                                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                    int iDequeueOutputBuffer = mediaCodecC.dequeueOutputBuffer(bufferInfo, 10000L);
                                    if (iDequeueOutputBuffer >= 0) {
                                        z = z2;
                                        long jCoerceAtLeast = RangesKt.coerceAtLeast(bufferInfo.presentationTimeUs, j2);
                                        if ((bufferInfo.flags & 4) != 0) {
                                            mediaCodecC.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                            C();
                                            jNanoTime2 = System.nanoTime() / j;
                                            j3 = 0;
                                            i = 0;
                                            jNanoTime = 0;
                                            i2 = 0;
                                            z = false;
                                        } else if (bufferInfo.size >= 0) {
                                            jNanoTime = jCoerceAtLeast - ((System.nanoTime() / j) - jNanoTime2);
                                            this.currentPtsUs.set(jCoerceAtLeast);
                                            mediaCodecC.releaseOutputBuffer(iDequeueOutputBuffer, true);
                                            j3 = jCoerceAtLeast;
                                            i = 0;
                                            i2 = i;
                                        } else {
                                            i = 0;
                                            mediaCodecC.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                        }
                                    } else {
                                        i = i4;
                                        z = z2;
                                    }
                                    jNanoTime = 0;
                                    i2 = i;
                                }
                                Unit unit2 = Unit.INSTANCE;
                            } finally {
                            }
                        }
                        if (i2 != 0) {
                            return;
                        }
                        if (jNanoTime > 0 && e() && !f() && this.playbackClockEpoch.get() == i3) {
                            q(jNanoTime);
                        }
                        i4 = i;
                        z2 = z;
                        j4 = j;
                    }
                }
            } catch (IOException | InterruptedException unused) {
            }
        } catch (IllegalStateException e) {
            if (f()) {
                return;
            }
            tho.f("DepthStageDecoder", "decodeLoop stopped: codec state invalid", e);
        }
    }

    public final boolean t(long minPtsUs, long maxPtsUs, long targetMs) {
        long j = this.currentPtsUs.get();
        if (j < minPtsUs) {
            return false;
        }
        if (j <= maxPtsUs + 80000) {
            return true;
        }
        return (RangesKt.coerceAtLeast(targetMs, 0L) * 1000) + 80000 >= this.durationUs && j > 0;
    }

    public final void u(long positionMs) {
        this.startPositionUs = RangesKt.coerceAtLeast(positionMs, 0L) * 1000;
    }

    public final void v() {
        synchronized (this.codecLock) {
            try {
                if (!this.exportSequenceActive) {
                    this.exportSequenceActive = true;
                    this.lastExportTargetMs = Long.MIN_VALUE;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00f3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w(long positionMs, long minPtsUs, long maxPtsUs, boolean sequenceExport) {
        Object objM4889constructorimpl;
        dn5 dn5Var;
        long j;
        int i;
        boolean z;
        MediaCodec mediaCodec;
        long j2;
        MediaCodec.BufferInfo bufferInfo;
        int iDequeueOutputBuffer;
        dn5 dn5Var2;
        long j3;
        Object objM4889constructorimpl2;
        ByteBuffer inputBuffer;
        boolean z2 = true;
        synchronized (this.codecLock) {
            if (f()) {
                return false;
            }
            MediaCodec mediaCodecC = c();
            if (mediaCodecC == null) {
                return false;
            }
            MediaExtractor mediaExtractorD = d();
            if (mediaExtractorD == null) {
                return false;
            }
            long j4 = 0;
            long jCoerceAtLeast = RangesKt.coerceAtLeast(positionMs, 0L);
            long j5 = 1000;
            boolean zF = F(jCoerceAtLeast, this.currentPtsUs.get() / 1000, sequenceExport);
            long j6 = jCoerceAtLeast;
            if (!zF) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    mediaCodecC.flush();
                    mediaExtractorD.seekTo(j6 * 1000, 0);
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                    tho.f("DepthStageDecoder", "decodeSingleFrameForExport seek failed positionMs=" + j6, thM4892exceptionOrNullimpl);
                    return false;
                }
            }
            int i2 = sequenceExport ? 128 : 32;
            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
            long j7 = -1;
            int i3 = 0;
            boolean z3 = false;
            boolean z4 = false;
            while (i3 < i2 && !f()) {
                boolean z5 = z2;
                int i4 = i3 + 1;
                long j8 = j4;
                if (z3) {
                    j = j6;
                } else {
                    j = j6;
                    int iDequeueInputBuffer = mediaCodecC.dequeueInputBuffer(10000L);
                    if (iDequeueInputBuffer >= 0 && (inputBuffer = mediaCodecC.getInputBuffer(iDequeueInputBuffer)) != null) {
                        int sampleData = mediaExtractorD.readSampleData(inputBuffer, 0);
                        long sampleTime = mediaExtractorD.getSampleTime();
                        if (sampleData < 0 || sampleTime < j8) {
                            z = z5;
                            i = i2;
                            mediaCodec = mediaCodecC;
                            j2 = j5;
                            bufferInfo = bufferInfo2;
                            mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                            z3 = z;
                        } else {
                            i = i2;
                            z = z5;
                            mediaCodec = mediaCodecC;
                            j2 = j5;
                            bufferInfo = bufferInfo2;
                            mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, sampleTime, 0);
                            mediaExtractorD.advance();
                        }
                    }
                    iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 10000L);
                    if (iDequeueOutputBuffer < 0) {
                        long jCoerceAtLeast2 = RangesKt.coerceAtLeast(bufferInfo.presentationTimeUs, j8);
                        if ((bufferInfo.flags & 4) != 0) {
                            mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                            if (sequenceExport) {
                                dn5Var2 = this;
                                long j9 = j;
                                j3 = j9;
                                if (dn5Var2.t(minPtsUs, maxPtsUs, j9)) {
                                    dn5Var2.i();
                                    dn5Var2.lastExportTargetMs = j3;
                                    return z;
                                }
                            } else {
                                dn5Var2 = this;
                                j3 = j;
                            }
                            dn5Var2.A(j3, minPtsUs, maxPtsUs, i4, jCoerceAtLeast2, true, zF);
                            return false;
                        }
                        long j10 = j;
                        if (bufferInfo.size < 0) {
                            mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        } else {
                            this.currentPtsUs.set(jCoerceAtLeast2);
                            if (jCoerceAtLeast2 >= minPtsUs) {
                                if (jCoerceAtLeast2 <= maxPtsUs) {
                                    mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, z);
                                    i();
                                    if (sequenceExport) {
                                        this.lastExportTargetMs = j10;
                                    }
                                    return true;
                                }
                                boolean z6 = z;
                                if (sequenceExport && jCoerceAtLeast2 <= maxPtsUs + 80000) {
                                    mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, z6);
                                    i();
                                    this.lastExportTargetMs = j10;
                                    return z6;
                                }
                                mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                if (zF && sequenceExport && !z4) {
                                    try {
                                        Result.Companion companion3 = Result.INSTANCE;
                                        mediaCodec.flush();
                                        mediaExtractorD.seekTo(j10 * j2, 0);
                                        j4 = 0;
                                        try {
                                            this.currentPtsUs.set(0L);
                                            objM4889constructorimpl2 = Result.m4889constructorimpl(Unit.INSTANCE);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            Result.Companion companion4 = Result.INSTANCE;
                                            objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th));
                                            if (!Result.m4896isSuccessimpl(objM4889constructorimpl2)) {
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        j4 = 0;
                                    }
                                    if (!Result.m4896isSuccessimpl(objM4889constructorimpl2)) {
                                        j7 = jCoerceAtLeast2;
                                        i3 = i4;
                                        bufferInfo2 = bufferInfo;
                                        i2 = i;
                                        z2 = true;
                                        z4 = true;
                                        j5 = j2;
                                        mediaCodecC = mediaCodec;
                                        j6 = j10;
                                    }
                                }
                                A(j10, minPtsUs, maxPtsUs, i4, jCoerceAtLeast2, z3, zF);
                                return false;
                            }
                            mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        }
                        j7 = jCoerceAtLeast2;
                        i3 = i4;
                        bufferInfo2 = bufferInfo;
                        i2 = i;
                        z2 = z;
                        j4 = 0;
                        j5 = j2;
                        mediaCodecC = mediaCodec;
                        j6 = j10;
                    } else {
                        mediaCodecC = mediaCodec;
                        i3 = i4;
                        bufferInfo2 = bufferInfo;
                        j4 = j8;
                        j6 = j;
                        i2 = i;
                        z2 = true;
                        j5 = j2;
                    }
                }
                i = i2;
                z = z5;
                mediaCodec = mediaCodecC;
                j2 = j5;
                bufferInfo = bufferInfo2;
                iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 10000L);
                if (iDequeueOutputBuffer < 0) {
                }
            }
            long j11 = j6;
            if (sequenceExport) {
                dn5Var = this;
                boolean zT = dn5Var.t(minPtsUs, maxPtsUs, j11);
                j11 = j11;
                if (zT) {
                    dn5Var.i();
                    dn5Var.lastExportTargetMs = j11;
                    return true;
                }
            } else {
                dn5Var = this;
            }
            dn5Var.A(j11, minPtsUs, maxPtsUs, i3, j7, z3, zF);
            return false;
        }
    }

    public final void x() {
        synchronized (this.codecLock) {
            this.exportSequenceActive = false;
            this.lastExportTargetMs = Long.MIN_VALUE;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final long y() {
        return this.currentPtsUs.get() / 1000;
    }

    public final long z() {
        return this.durationUs / 1000;
    }
}
