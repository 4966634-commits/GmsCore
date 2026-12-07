package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.view.Surface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001&B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u000bJ\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0013¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u000bJ\u0017\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u001dJ\u0017\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010\u0018J\u0017\u0010)\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010\u0018J\u0017\u0010+\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00100R\u0018\u00104\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00103R\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010.R\u0016\u00107\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010-R\u0016\u00108\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010-R\u0016\u00109\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010-R\u0016\u0010:\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010-R\u0018\u0010=\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010<R\u0011\u0010?\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b6\u0010>¨\u0006@"}, d2 = {"Lcom/oplus/aiunit/vision/qb3;", "", "Landroid/view/Surface;", "outputSurface", "", "inputTimeoutUs", "", "maxDecodeAttempts", "<init>", "(Landroid/view/Surface;JI)V", "c", "()J", "Lkotlin/Pair;", "b", "()Lkotlin/Pair;", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Landroid/net/Uri;)V", "durationUs", "o", "(J)V", "n", "j", "timeUs", CmcdData.STREAMING_FORMAT_HLS, "(J)J", "exportTimelineUs", "", "d", "(J)Z", CmcdData.STREAM_TYPE_LIVE, "()V", "f", "mappedUs", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "mappedTargetUs", "k", CmcdData.OBJECT_TYPE_MANIFEST, "targetUs", "e", "Landroid/view/Surface;", "J", "I", "Landroid/media/MediaExtractor;", "Landroid/media/MediaExtractor;", "extractor", "Landroid/media/MediaCodec;", "Landroid/media/MediaCodec;", "codec", "videoTrackIndex", "g", "lastMappedTargetUs", "loopDurationUs", "groupDurationUs", "lastSamplePtsUs", "Landroid/media/MediaFormat;", "Landroid/media/MediaFormat;", "inputFormat", "()Z", "isOpen", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCodecFrameSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CodecFrameSource.kt\ncom/heytap/health/video/playback/CodecFrameSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,286:1\n1#2:287\n*E\n"})
/* loaded from: classes10.dex */
public final class qb3 {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Surface outputSurface;

    /* renamed from: b, reason: from kotlin metadata */
    public final long inputTimeoutUs;

    /* renamed from: c, reason: from kotlin metadata */
    public final int maxDecodeAttempts;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public MediaExtractor extractor;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public MediaCodec codec;

    /* renamed from: f, reason: from kotlin metadata */
    public int videoTrackIndex;

    /* renamed from: g, reason: from kotlin metadata */
    public long lastMappedTargetUs;

    /* renamed from: h, reason: from kotlin metadata */
    public long loopDurationUs;

    /* renamed from: i, reason: from kotlin metadata */
    public long groupDurationUs;

    /* renamed from: j, reason: from kotlin metadata */
    public long lastSamplePtsUs;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public MediaFormat inputFormat;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/qb3$a;", "", "<init>", "()V", "", "lastMappedTargetUs", "mappedTargetUs", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJ)Z", "", "TAG", "Ljava/lang/String;", "", "DEFAULT_MAX_DECODE_ATTEMPTS", "I", "EXPORT_MAX_DECODE_ATTEMPTS", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.qb3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(long lastMappedTargetUs, long mappedTargetUs) {
            return lastMappedTargetUs < 0 ? mappedTargetUs > 0 : mappedTargetUs < lastMappedTargetUs;
        }

        public Companion() {
        }
    }

    public qb3(@NotNull Surface outputSurface, long j, int i) {
        Intrinsics.checkNotNullParameter(outputSurface, "outputSurface");
        this.outputSurface = outputSurface;
        this.inputTimeoutUs = j;
        this.maxDecodeAttempts = i;
        this.videoTrackIndex = -1;
        this.lastMappedTargetUs = -1L;
    }

    public final long a(long mappedUs) {
        long j = this.lastSamplePtsUs;
        if (j > 0 && mappedUs > j) {
            tho.e("CodecFrameSource", "mappedUs exceeds lastSample mappedUs=" + mappedUs + " lastSamplePtsUs=" + j + " loopDurationUs=" + this.loopDurationUs);
        }
        return mappedUs;
    }

    @Nullable
    public final Pair<Integer, Integer> b() {
        MediaFormat mediaFormat = this.inputFormat;
        if (mediaFormat != null && mediaFormat.containsKey("width") && mediaFormat.containsKey(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT)) {
            int integer = mediaFormat.getInteger("width");
            int integer2 = mediaFormat.getInteger(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT);
            if (integer > 0 && integer2 > 0) {
                return TuplesKt.to(Integer.valueOf(integer), Integer.valueOf(integer2));
            }
        }
        return null;
    }

    /* renamed from: c, reason: from getter */
    public final long getLastSamplePtsUs() {
        return this.lastSamplePtsUs;
    }

    public final boolean d(long exportTimelineUs) throws MediaCodec.CryptoException {
        long jH = h(exportTimelineUs);
        k(jH);
        if (e(jH)) {
            return true;
        }
        tho.e("CodecFrameSource", "decode retry after underrun mappedUs=" + jH + " exportUs=" + exportTimelineUs + " lastMappedUs=" + this.lastMappedTargetUs + " lastSamplePtsUs=" + this.lastSamplePtsUs + " loopDurationUs=" + f());
        m(jH);
        if (e(jH)) {
            return true;
        }
        if (jH > 0) {
            tho.e("CodecFrameSource", "decode failed mappedUs=" + jH + " exportUs=" + exportTimelineUs);
            return false;
        }
        tho.e("CodecFrameSource", "decode retry from head mappedUs=" + jH + " exportUs=" + exportTimelineUs);
        m(0L);
        return e(jH);
    }

    public final boolean e(long targetUs) throws MediaCodec.CryptoException {
        MediaExtractor mediaExtractor;
        int iDequeueInputBuffer;
        MediaCodec mediaCodec = this.codec;
        if (mediaCodec == null || (mediaExtractor = this.extractor) == null) {
            return false;
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int i = 0;
        boolean z = false;
        while (true) {
            int i2 = i + 1;
            if (i >= this.maxDecodeAttempts) {
                break;
            }
            if (!z && (iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(this.inputTimeoutUs)) >= 0) {
                ByteBuffer inputBuffer = mediaCodec.getInputBuffer(iDequeueInputBuffer);
                if (inputBuffer == null) {
                    continue;
                    i = i2;
                } else {
                    int sampleData = mediaExtractor.readSampleData(inputBuffer, 0);
                    long sampleTime = mediaExtractor.getSampleTime();
                    if (sampleData < 0 || sampleTime < 0) {
                        mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                        z = true;
                    } else {
                        mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, sampleTime, 0);
                        mediaExtractor.advance();
                    }
                }
            }
            int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, this.inputTimeoutUs);
            if (iDequeueOutputBuffer >= 0) {
                long j = bufferInfo.presentationTimeUs;
                int i3 = bufferInfo.flags;
                boolean z2 = (i3 & 4) != 0;
                if ((i3 & 2) == 0 && bufferInfo.size > 0 && j >= targetUs) {
                    mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, true);
                    return true;
                }
                mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if (z2) {
                    break;
                }
            } else {
                continue;
            }
            i = i2;
        }
        return false;
    }

    public final long f() {
        int i;
        Object objM4889constructorimpl;
        long jLongValue = this.loopDurationUs;
        if (jLongValue <= 0) {
            MediaExtractor mediaExtractor = this.extractor;
            if (mediaExtractor == null || (i = this.videoTrackIndex) < 0) {
                return 0L;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(Long.valueOf(mediaExtractor.getTrackFormat(i).getLong("durationUs")));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = 0L;
            }
            jLongValue = ((Number) objM4889constructorimpl).longValue();
        }
        long j = this.lastSamplePtsUs;
        return (j <= 0 || jLongValue <= 0) ? jLongValue : Math.min(jLongValue, j + 1);
    }

    public final boolean g() {
        return (this.codec == null || this.extractor == null) ? false : true;
    }

    public final long h(long timeUs) {
        long jF = f();
        long j = this.groupDurationUs;
        if (j > 0 && jF > 0) {
            timeUs = ozd.a.b(timeUs, jF, j);
        } else if (jF > 0) {
            timeUs %= jF;
        }
        return a(timeUs);
    }

    public final void i(@NotNull Context context, @NotNull Uri uri) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        l();
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(context.getApplicationContext(), uri, (Map<String, String>) null);
        mb7 mb7Var = mb7.a;
        int iB = mb7Var.B(mediaExtractor);
        if (iB < 0) {
            throw new IllegalArgumentException("无视频轨");
        }
        mediaExtractor.selectTrack(iB);
        MediaFormat trackFormat = mediaExtractor.getTrackFormat(iB);
        Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
        String string = trackFormat.getString("mime");
        if (string == null) {
            throw new IllegalStateException("无 MIME");
        }
        MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string);
        mediaCodecCreateDecoderByType.configure(trackFormat, this.outputSurface, (MediaCrypto) null, 0);
        mediaCodecCreateDecoderByType.start();
        Intrinsics.checkNotNullExpressionValue(mediaCodecCreateDecoderByType, "apply(...)");
        this.lastSamplePtsUs = mb7Var.q(mediaExtractor, iB);
        this.extractor = mediaExtractor;
        this.codec = mediaCodecCreateDecoderByType;
        this.videoTrackIndex = iB;
        this.inputFormat = trackFormat;
        this.lastMappedTargetUs = -1L;
        this.loopDurationUs = 0L;
        this.groupDurationUs = 0L;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Long.valueOf(trackFormat.getLong("durationUs")));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = 0L;
        }
        long jLongValue = ((Number) objM4889constructorimpl).longValue();
        tho.d("CodecFrameSource", "fact open lastSamplePtsUs=" + this.lastSamplePtsUs + " keyedDurationUs=" + jLongValue + " effectiveLoopUs=" + f() + " uri=" + uri.getLastPathSegment());
    }

    public final long j() {
        return f();
    }

    public final void k(long mappedTargetUs) throws MediaCodec.CryptoException {
        if (INSTANCE.a(this.lastMappedTargetUs, mappedTargetUs)) {
            m(mappedTargetUs);
        } else {
            this.lastMappedTargetUs = mappedTargetUs;
        }
    }

    public final void l() {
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
        this.videoTrackIndex = -1;
        this.lastMappedTargetUs = -1L;
        this.loopDurationUs = 0L;
        this.groupDurationUs = 0L;
        this.lastSamplePtsUs = 0L;
        this.inputFormat = null;
    }

    public final void m(long mappedTargetUs) throws MediaCodec.CryptoException {
        MediaExtractor mediaExtractor = this.extractor;
        if (mediaExtractor != null) {
            mediaExtractor.seekTo(mappedTargetUs, 0);
        }
        MediaCodec mediaCodec = this.codec;
        if (mediaCodec != null) {
            mediaCodec.flush();
        }
        MediaFormat mediaFormat = this.inputFormat;
        if (mediaCodec != null && mediaFormat != null) {
            j97.a.g(mediaCodec, mediaFormat, this.inputTimeoutUs);
        }
        this.lastMappedTargetUs = mappedTargetUs;
    }

    public final void n(long durationUs) {
        this.groupDurationUs = RangesKt.coerceAtLeast(durationUs, 0L);
    }

    public final void o(long durationUs) {
        this.loopDurationUs = RangesKt.coerceAtLeast(durationUs, 0L);
    }

    public /* synthetic */ qb3(Surface surface, long j, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(surface, (i2 & 2) != 0 ? 10000L : j, (i2 & 4) != 0 ? DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_WIDTH : i);
    }
}
