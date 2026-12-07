package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import android.media.MediaFormat;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b!\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/j97;", "", "<init>", "()V", "", "trackMime", "c", "(Ljava/lang/String;)Ljava/lang/String;", "", "sampleSize", "", "sampleTimeUs", "endUs", "", "d", "(IJJ)Z", "f", "(J)J", "Landroid/media/MediaCodec;", "codec", "Landroid/media/MediaFormat;", "format", "dequeueTimeoutUs", "", "g", "(Landroid/media/MediaCodec;Landroid/media/MediaFormat;J)V", "colorStandard", "colorTransfer", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(II)I", "value", "b", "(I)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "Ljava/util/List;", "CSD_KEYS", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class j97 {

    @NotNull
    public static final j97 a = new j97();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> CSD_KEYS = CollectionsKt.listOf((Object[]) new String[]{"csd-0", "csd-1"});

    public static /* synthetic */ boolean e(j97 j97Var, int i, long j, long j2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            j2 = Long.MAX_VALUE;
        }
        return j97Var.d(i, j, j2);
    }

    public static /* synthetic */ void h(j97 j97Var, MediaCodec mediaCodec, MediaFormat mediaFormat, long j, int i, Object obj) throws MediaCodec.CryptoException {
        if ((i & 4) != 0) {
            j = 10000;
        }
        j97Var.g(mediaCodec, mediaFormat, j);
    }

    @NotNull
    public final String a(int value) {
        return value != 1 ? value != 2 ? value != 4 ? value != 6 ? "UNKNOWN" : "BT2020" : "BT601_NTSC" : "BT601_PAL" : "BT709";
    }

    @NotNull
    public final String b(int value) {
        return value != 3 ? value != 6 ? value != 7 ? "UNKNOWN" : "HLG" : "PQ" : "SDR";
    }

    @NotNull
    public final String c(@NotNull String trackMime) {
        Intrinsics.checkNotNullParameter(trackMime, "trackMime");
        return StringsKt.equals(trackMime, MimeTypes.VIDEO_DOLBY_VISION, true) ? MimeTypes.VIDEO_H265 : trackMime;
    }

    public final boolean d(int sampleSize, long sampleTimeUs, long endUs) {
        if (sampleSize < 0) {
            return true;
        }
        return sampleTimeUs >= 0 && sampleTimeUs >= endUs;
    }

    public final long f(long sampleTimeUs) {
        return RangesKt.coerceAtLeast(sampleTimeUs, 0L);
    }

    public final void g(@NotNull MediaCodec codec, @NotNull MediaFormat format, long dequeueTimeoutUs) throws MediaCodec.CryptoException {
        ByteBuffer byteBuffer;
        Intrinsics.checkNotNullParameter(codec, "codec");
        Intrinsics.checkNotNullParameter(format, "format");
        for (String str : CSD_KEYS) {
            if (format.containsKey(str) && (byteBuffer = format.getByteBuffer(str)) != null) {
                int iDequeueInputBuffer = codec.dequeueInputBuffer(dequeueTimeoutUs);
                if (iDequeueInputBuffer < 0) {
                    return;
                }
                ByteBuffer inputBuffer = codec.getInputBuffer(iDequeueInputBuffer);
                if (inputBuffer != null) {
                    inputBuffer.clear();
                    inputBuffer.put(byteBuffer.duplicate());
                    codec.queueInputBuffer(iDequeueInputBuffer, 0, inputBuffer.position(), 0L, 2);
                }
            }
        }
    }

    public final int i(int colorStandard, int colorTransfer) {
        if (colorStandard != 6) {
            return 3;
        }
        if (colorTransfer == 6 || colorTransfer == 7) {
            return colorTransfer;
        }
        return 3;
    }
}
