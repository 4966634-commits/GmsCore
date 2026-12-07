package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b\u0012\u0010\u0013J5\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/jcn;", "", "<init>", "()V", "Landroid/media/MediaCodec;", "codec", "Landroid/media/MediaExtractor;", "extractor", "", "targetUs", "", "precise", "", "maxAttempts", "Lkotlin/Function1;", "Landroid/media/MediaFormat;", "", "onOutputFormatChanged", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/media/MediaCodec;Landroid/media/MediaExtractor;JZILkotlin/jvm/functions/Function1;)J", "lastRenderedPtsUs", "c", "(Landroid/media/MediaCodec;Landroid/media/MediaExtractor;JJZ)Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class jcn {

    @NotNull
    public static final jcn a = new jcn();

    public static /* synthetic */ long b(jcn jcnVar, MediaCodec mediaCodec, MediaExtractor mediaExtractor, long j, boolean z, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            i = DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_WIDTH;
        }
        return jcnVar.a(mediaCodec, mediaExtractor, j, z, i, function1);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(@NotNull MediaCodec codec, @NotNull MediaExtractor extractor, long targetUs, boolean precise, int maxAttempts, @NotNull Function1<? super MediaFormat, Unit> onOutputFormatChanged) throws MediaCodec.CryptoException {
        boolean z;
        boolean z2;
        long j;
        long j2;
        int iDequeueOutputBuffer;
        int i;
        MediaCodec codec2 = codec;
        Intrinsics.checkNotNullParameter(codec2, "codec");
        Intrinsics.checkNotNullParameter(extractor, "extractor");
        Intrinsics.checkNotNullParameter(onOutputFormatChanged, "onOutputFormatChanged");
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        long j3 = precise ? 50000L : 80000L;
        int i2 = 0;
        int i3 = 0;
        boolean z3 = false;
        while (true) {
            int i4 = i3 + 1;
            if (i3 >= maxAttempts) {
                return -1L;
            }
            if (z3) {
                z = true;
            } else {
                int iDequeueInputBuffer = codec2.dequeueInputBuffer(5000L);
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer inputBuffer = codec2.getInputBuffer(iDequeueInputBuffer);
                    if (inputBuffer == null) {
                        i3 = i4;
                    } else {
                        int sampleData = extractor.readSampleData(inputBuffer, i2);
                        long sampleTime = extractor.getSampleTime();
                        j97 j97Var = j97.a;
                        if (j97.e(j97Var, sampleData, sampleTime, 0L, 4, null)) {
                            j2 = 5000;
                            z = true;
                            j = -1;
                            codec2.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                            codec2 = codec;
                            z2 = true;
                        } else {
                            z2 = z3;
                            j2 = 5000;
                            z = true;
                            j = -1;
                            codec2 = codec;
                            codec2.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, j97Var.f(sampleTime), 0);
                            extractor.advance();
                        }
                        iDequeueOutputBuffer = codec2.dequeueOutputBuffer(bufferInfo, j2);
                        if (iDequeueOutputBuffer != -2) {
                            i = 0;
                            MediaFormat outputFormat = codec2.getOutputFormat();
                            Intrinsics.checkNotNullExpressionValue(outputFormat, "getOutputFormat(...)");
                            onOutputFormatChanged.invoke(outputFormat);
                        } else if (iDequeueOutputBuffer == -1 || iDequeueOutputBuffer < 0) {
                            i = 0;
                        } else {
                            long j4 = bufferInfo.presentationTimeUs;
                            if (bufferInfo.size <= 0) {
                                i = 0;
                                codec2.releaseOutputBuffer(iDequeueOutputBuffer, false);
                            } else {
                                i = 0;
                                if (j4 >= targetUs - j3) {
                                    codec2.releaseOutputBuffer(iDequeueOutputBuffer, z);
                                    return j4;
                                }
                                codec2.releaseOutputBuffer(iDequeueOutputBuffer, false);
                            }
                            if ((bufferInfo.flags & 4) != 0) {
                                return j;
                            }
                        }
                        i2 = i;
                        i3 = i4;
                        z3 = z2;
                    }
                } else {
                    z = true;
                }
            }
            z2 = z3;
            j = -1;
            j2 = 5000;
            iDequeueOutputBuffer = codec2.dequeueOutputBuffer(bufferInfo, j2);
            if (iDequeueOutputBuffer != -2) {
            }
            i2 = i;
            i3 = i4;
            z3 = z2;
        }
    }

    public final boolean c(@NotNull MediaCodec codec, @NotNull MediaExtractor extractor, long targetUs, long lastRenderedPtsUs, boolean precise) {
        Intrinsics.checkNotNullParameter(codec, "codec");
        Intrinsics.checkNotNullParameter(extractor, "extractor");
        int i = precise ? 2 : 0;
        long sampleTime = extractor.getSampleTime();
        boolean z = lastRenderedPtsUs >= 0 && targetUs + 50000 < lastRenderedPtsUs;
        boolean z2 = lastRenderedPtsUs >= 0 && !z && targetUs - lastRenderedPtsUs <= 5000000;
        if (z || lastRenderedPtsUs < 0) {
            codec.flush();
            extractor.seekTo(targetUs, i);
            return true;
        }
        if (z2 && sampleTime >= 0 && sampleTime > targetUs + 500000) {
            codec.flush();
            extractor.seekTo(targetUs, i);
            return true;
        }
        if (!z2 || sampleTime < 0 || sampleTime > targetUs + 50000) {
            if (!z2) {
                codec.flush();
                extractor.seekTo(targetUs, i);
                return true;
            }
            if (sampleTime < 0 || sampleTime < targetUs - 50000) {
                codec.flush();
                extractor.seekTo(targetUs, i);
                return true;
            }
        }
        return false;
    }
}
