package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.view.Surface;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 52\u00020\u0001:\u0001\u0017BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001f\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010'R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u0011018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/iyl;", "", "Ljava/io/File;", "outputFile", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "fps", "Landroid/media/MediaFormat;", "sourceFormat", "", "outputSdr", "bitrateBps", "allowHevcFallback", "packSourceProfile", "<init>", "(Ljava/io/File;IIILandroid/media/MediaFormat;ZLjava/lang/Integer;ZZ)V", "", "ptsUs", "", "b", "(J)V", "endOfStream", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)V", "d", "()V", "Landroid/view/Surface;", "Landroid/view/Surface;", "c", "()Landroid/view/Surface;", "inputSurface", "Landroid/media/MediaCodec;", "Landroid/media/MediaCodec;", "codec", "Landroid/media/MediaMuxer;", "Landroid/media/MediaMuxer;", "muxer", "Landroid/media/MediaCodec$BufferInfo;", "Landroid/media/MediaCodec$BufferInfo;", "bufferInfo", "e", "I", "trackIndex", "f", "Z", "muxerStarted", "g", "released", "Lkotlin/collections/ArrayDeque;", CmcdData.STREAMING_FORMAT_HLS, "Lkotlin/collections/ArrayDeque;", "pendingMuxPtsUs", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSurfaceVideoEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SurfaceVideoEncoder.kt\ncom/heytap/health/video/internal/export/SurfaceVideoEncoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,246:1\n1#2:247\n*E\n"})
/* loaded from: classes10.dex */
public final class iyl {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Surface inputSurface;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final MediaCodec codec;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final MediaMuxer muxer;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final MediaCodec.BufferInfo bufferInfo;

    /* renamed from: e, reason: from kotlin metadata */
    public int trackIndex;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean muxerStarted;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean released;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<Long> pendingMuxPtsUs;

    public iyl(@NotNull File outputFile, int i, int i2, int i3, @NotNull MediaFormat sourceFormat, boolean z, @Nullable Integer num, boolean z2, boolean z3) throws IOException {
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        Intrinsics.checkNotNullParameter(sourceFormat, "sourceFormat");
        this.muxer = new MediaMuxer(outputFile.getAbsolutePath(), 0);
        this.bufferInfo = new MediaCodec.BufferInfo();
        this.trackIndex = -1;
        this.pendingMuxPtsUs = new ArrayDeque<>();
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i3, 1);
        int iIntValue = num != null ? num.intValue() : tb7.a.a(i, i2, iCoerceAtLeast, z3);
        tho.d("SurfaceVideoEncoder", "fact encoder bitrateBps=" + iIntValue + " size=" + i + "x" + i2 + " fps=" + iCoerceAtLeast + " allIntra=" + z3 + " mime=" + (z ? MimeTypes.VIDEO_H264 : MimeTypes.VIDEO_H265) + " override=" + (num != null) + " hevcFallback=" + z2);
        MediaCodec mediaCodecG = aa7.a.g(i, i2, iCoerceAtLeast, sourceFormat, z, iIntValue, z2 && !z3, z3);
        this.codec = mediaCodecG;
        Surface surfaceCreateInputSurface = mediaCodecG.createInputSurface();
        Intrinsics.checkNotNullExpressionValue(surfaceCreateInputSurface, "createInputSurface(...)");
        this.inputSurface = surfaceCreateInputSurface;
        mediaCodecG.start();
    }

    public final void a(boolean endOfStream) {
        if (this.released) {
            return;
        }
        if (endOfStream) {
            try {
                Result.Companion companion = Result.INSTANCE;
                this.codec.signalEndOfInputStream();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
        }
        while (true) {
            int iDequeueOutputBuffer = this.codec.dequeueOutputBuffer(this.bufferInfo, endOfStream ? 10000L : 0L);
            if (iDequeueOutputBuffer == -1) {
                if (!endOfStream) {
                    return;
                }
            } else if (iDequeueOutputBuffer == -2) {
                if (!this.muxerStarted) {
                    this.trackIndex = this.muxer.addTrack(this.codec.getOutputFormat());
                    this.muxer.start();
                    this.muxerStarted = true;
                }
            } else if (iDequeueOutputBuffer < 0) {
                continue;
            } else {
                ByteBuffer outputBuffer = this.codec.getOutputBuffer(iDequeueOutputBuffer);
                if (outputBuffer != null) {
                    MediaCodec.BufferInfo bufferInfo = this.bufferInfo;
                    if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                        Long lRemoveFirstOrNull = this.pendingMuxPtsUs.removeFirstOrNull();
                        if (lRemoveFirstOrNull == null) {
                            this.codec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                            if ((this.bufferInfo.flags & 4) != 0) {
                                return;
                            }
                        } else {
                            this.bufferInfo.presentationTimeUs = lRemoveFirstOrNull.longValue();
                            outputBuffer.position(this.bufferInfo.offset);
                            MediaCodec.BufferInfo bufferInfo2 = this.bufferInfo;
                            outputBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                            if (this.muxerStarted) {
                                this.muxer.writeSampleData(this.trackIndex, outputBuffer, this.bufferInfo);
                            }
                        }
                    }
                }
                this.codec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if ((this.bufferInfo.flags & 4) != 0) {
                    return;
                }
            }
        }
    }

    public final void b(long ptsUs) {
        this.pendingMuxPtsUs.addLast(Long.valueOf(ptsUs));
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Surface getInputSurface() {
        return this.inputSurface;
    }

    public final void d() {
        if (this.released) {
            return;
        }
        this.released = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            this.inputSurface.release();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        try {
            this.codec.stop();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            this.codec.release();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th3));
        }
        if (this.muxerStarted) {
            try {
                this.muxer.stop();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion5 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th4));
            }
        }
        try {
            this.muxer.release();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th5) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th5));
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ iyl(java.io.File r13, int r14, int r15, int r16, android.media.MediaFormat r17, boolean r18, java.lang.Integer r19, boolean r20, boolean r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r12 = this;
            r0 = r22
            r1 = r0 & 64
            if (r1 == 0) goto L9
            r1 = 0
            r9 = r1
            goto Lb
        L9:
            r9 = r19
        Lb:
            r1 = r0 & 128(0x80, float:1.8E-43)
            r2 = 0
            if (r1 == 0) goto L12
            r10 = r2
            goto L14
        L12:
            r10 = r20
        L14:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L24
            r11 = r2
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r2 = r12
            goto L30
        L24:
            r11 = r21
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
        L30:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.iyl.<init>(java.io.File, int, int, int, android.media.MediaFormat, boolean, java.lang.Integer, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
