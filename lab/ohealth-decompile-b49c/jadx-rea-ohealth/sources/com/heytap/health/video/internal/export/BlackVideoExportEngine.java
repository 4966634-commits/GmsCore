package com.heytap.health.video.internal.export;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.net.Uri;
import android.view.Surface;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.mspsdk.constants.Constants;
import com.oplus.aiunit.vision.BlackVideoExportResult;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JR\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2$\b\u0002\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\\\u0010!\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\"\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0082@¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/heytap/health/video/internal/export/BlackVideoExportEngine;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/net/Uri;", "sourceUri", "Ljava/io/File;", "outputFile", "", "targetFrameRate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onProgress", "Lcom/oplus/aiunit/vision/on1;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/net/Uri;Ljava/io/File;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/media/MediaFormat;", "format", "", "samplePtsUs", "j", "(Landroid/media/MediaFormat;[J)I", CmcdData.STREAMING_FORMAT_HLS, "([J)I", "frameRate", "", "g", "([JI)J", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "f", "(Ljava/io/File;III[JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "", "b", "Ljava/lang/String;", "tag", "c", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBlackVideoExportEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlackVideoExportEngine.kt\ncom/heytap/health/video/internal/export/BlackVideoExportEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,257:1\n1#2:258\n*E\n"})
/* loaded from: classes10.dex */
public final class BlackVideoExportEngine {
    public static final byte d = ByteCompanionObject.MIN_VALUE;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    public BlackVideoExportEngine(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.tag = "BlackVideoExportEngine";
    }

    /* JADX WARN: Path cross not found for [B:79:0x02fb, B:99:0x0380], limit reached: 161 */
    /* JADX WARN: Path cross not found for [B:99:0x0380, B:79:0x02fb], limit reached: 161 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0483 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0430 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x01cc -> B:65:0x0297). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x026e -> B:22:0x00dc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x02d7 -> B:151:0x02f4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(File file, int i, int i2, int i3, long[] jArr, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) throws Throwable {
        BlackVideoExportEngine$encodeBlackVideo$1 blackVideoExportEngine$encodeBlackVideo$1;
        int i4;
        int i5;
        long[] jArr2;
        int length;
        String str;
        int i6;
        MediaFormat mediaFormat;
        BlackVideoExportEngine$encodeBlackVideo$1 blackVideoExportEngine$encodeBlackVideo$12;
        Object obj;
        MediaCodec.BufferInfo bufferInfo;
        byte[] bArr;
        int i7;
        int i8;
        Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function22;
        int i9;
        MediaCodec mediaCodec;
        MediaMuxer mediaMuxer;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Object obj2;
        int i15;
        MediaMuxer mediaMuxer2;
        MediaCodec mediaCodec2;
        Throwable th;
        Throwable th2;
        int i16;
        int i17;
        long[] jArr3;
        int i18;
        MediaMuxer mediaMuxer3;
        int i19;
        MediaCodec mediaCodec3;
        BlackVideoExportEngine$encodeBlackVideo$1 blackVideoExportEngine$encodeBlackVideo$13;
        long[] jArr4;
        MediaCodec.BufferInfo bufferInfo2;
        long j;
        MediaCodec mediaCodec4;
        BlackVideoExportEngine$encodeBlackVideo$1 blackVideoExportEngine$encodeBlackVideo$14;
        long[] jArr5;
        int i20;
        if (continuation instanceof BlackVideoExportEngine$encodeBlackVideo$1) {
            blackVideoExportEngine$encodeBlackVideo$1 = (BlackVideoExportEngine$encodeBlackVideo$1) continuation;
            int i21 = blackVideoExportEngine$encodeBlackVideo$1.label;
            if ((i21 & Integer.MIN_VALUE) != 0) {
                blackVideoExportEngine$encodeBlackVideo$1.label = i21 - Integer.MIN_VALUE;
            } else {
                blackVideoExportEngine$encodeBlackVideo$1 = new BlackVideoExportEngine$encodeBlackVideo$1(this, continuation);
            }
        }
        Object obj3 = blackVideoExportEngine$encodeBlackVideo$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i22 = blackVideoExportEngine$encodeBlackVideo$1.label;
        if (i22 == 0) {
            i4 = 4;
            ResultKt.throwOnFailure(obj3);
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(MimeTypes.VIDEO_H264, i, i2);
            mediaFormatCreateVideoFormat.setInteger("color-format", 21);
            mediaFormatCreateVideoFormat.setInteger("bitrate", Constants.APP_2_0_VERSIONCODE);
            i5 = i3;
            mediaFormatCreateVideoFormat.setInteger("frame-rate", i5);
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
            mediaFormatCreateVideoFormat.setInteger("color-standard", 1);
            mediaFormatCreateVideoFormat.setInteger("color-transfer", 3);
            mediaFormatCreateVideoFormat.setInteger("color-range", 2);
            Intrinsics.checkNotNullExpressionValue(mediaFormatCreateVideoFormat, "apply(...)");
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(MimeTypes.VIDEO_H264);
            Intrinsics.checkNotNullExpressionValue(mediaCodecCreateEncoderByType, "createEncoderByType(...)");
            mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            mediaCodecCreateEncoderByType.start();
            MediaMuxer mediaMuxer4 = new MediaMuxer(file.getAbsolutePath(), 0);
            MediaCodec.BufferInfo bufferInfo3 = new MediaCodec.BufferInfo();
            int i23 = i * i2;
            int i24 = (3 * i23) / 2;
            byte[] bArr2 = new byte[i24];
            ArraysKt.fill(bArr2, d, i23, i24);
            jArr2 = jArr;
            length = jArr2.length;
            str = MimeTypes.VIDEO_H264;
            i6 = i24;
            mediaFormat = mediaFormatCreateVideoFormat;
            blackVideoExportEngine$encodeBlackVideo$12 = blackVideoExportEngine$encodeBlackVideo$1;
            obj = coroutine_suspended;
            bufferInfo = bufferInfo3;
            bArr = bArr2;
            i7 = -1;
            i8 = 0;
            function22 = function2;
            i9 = i2;
            mediaCodec = mediaCodecCreateEncoderByType;
            mediaMuxer = mediaMuxer4;
            i10 = 0;
            i11 = 0;
            i12 = i;
            i13 = 0;
            if (i11 != 0) {
            }
            return obj2;
        }
        if (i22 == 1) {
            int i25 = blackVideoExportEngine$encodeBlackVideo$1.I$12;
            int i26 = blackVideoExportEngine$encodeBlackVideo$1.I$9;
            int i27 = blackVideoExportEngine$encodeBlackVideo$1.I$8;
            int i28 = blackVideoExportEngine$encodeBlackVideo$1.I$7;
            int i29 = blackVideoExportEngine$encodeBlackVideo$1.I$6;
            i4 = 4;
            int i30 = blackVideoExportEngine$encodeBlackVideo$1.I$5;
            int i31 = blackVideoExportEngine$encodeBlackVideo$1.I$4;
            int i32 = blackVideoExportEngine$encodeBlackVideo$1.I$3;
            int i33 = blackVideoExportEngine$encodeBlackVideo$1.I$2;
            int i34 = blackVideoExportEngine$encodeBlackVideo$1.I$1;
            int i35 = blackVideoExportEngine$encodeBlackVideo$1.I$0;
            byte[] bArr3 = (byte[]) blackVideoExportEngine$encodeBlackVideo$1.L$8;
            MediaCodec.BufferInfo bufferInfo4 = (MediaCodec.BufferInfo) blackVideoExportEngine$encodeBlackVideo$1.L$7;
            MediaMuxer mediaMuxer5 = (MediaMuxer) blackVideoExportEngine$encodeBlackVideo$1.L$6;
            MediaCodec mediaCodec5 = (MediaCodec) blackVideoExportEngine$encodeBlackVideo$1.L$5;
            MediaFormat mediaFormat2 = (MediaFormat) blackVideoExportEngine$encodeBlackVideo$1.L$4;
            String str2 = (String) blackVideoExportEngine$encodeBlackVideo$1.L$3;
            Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function23 = (Function2) blackVideoExportEngine$encodeBlackVideo$1.L$2;
            long[] jArr6 = (long[]) blackVideoExportEngine$encodeBlackVideo$1.L$1;
            File file2 = (File) blackVideoExportEngine$encodeBlackVideo$1.L$0;
            try {
                ResultKt.throwOnFailure(obj3);
                String str3 = str2;
                MediaCodec.BufferInfo bufferInfo5 = bufferInfo4;
                i6 = i30;
                int i36 = i34;
                MediaMuxer mediaMuxer6 = mediaMuxer5;
                MediaCodec mediaCodec6 = mediaCodec5;
                MediaFormat mediaFormat3 = mediaFormat2;
                int i37 = i26;
                int i38 = i35;
                byte[] bArr4 = bArr3;
                int i39 = i29;
                blackVideoExportEngine$encodeBlackVideo$12 = blackVideoExportEngine$encodeBlackVideo$1;
                int i40 = i33;
                int i41 = i31;
                int i42 = 1;
                obj2 = coroutine_suspended;
                int i43 = i32;
                int i44 = i27;
                int i45 = i28;
                int i46 = i25;
                function22 = function23;
                try {
                    int i47 = i38;
                    jArr5 = jArr6;
                    i12 = i47;
                    int i48 = i46;
                    i10 = i41;
                    int i49 = i44;
                    MediaFormat mediaFormat4 = mediaFormat3;
                    String str4 = str3;
                    i9 = i36;
                    blackVideoExportEngine$encodeBlackVideo$14 = blackVideoExportEngine$encodeBlackVideo$12;
                    i20 = i37;
                    int i50 = i45;
                    int i51 = i39;
                    file = file2;
                    int i52 = i12;
                    int i53 = i9;
                    Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function24 = function22;
                    if ((i48 & 4) != 0) {
                        i50 = i42;
                    }
                    int iDequeueOutputBuffer = mediaCodec3.dequeueOutputBuffer(bufferInfo2, j);
                    if (iDequeueOutputBuffer != -1) {
                        if (iDequeueOutputBuffer == -2) {
                            if (i10 != 0) {
                                throw new IllegalStateException("编码器输出格式重复变更");
                            }
                            int iAddTrack = mediaMuxer3.addTrack(mediaCodec3.getOutputFormat());
                            mediaMuxer3.start();
                            i12 = i52;
                            function22 = function24;
                            str = str4;
                            obj = obj2;
                            i11 = i49;
                            mediaMuxer = mediaMuxer3;
                            i10 = 1;
                            bufferInfo = bufferInfo2;
                            i7 = iAddTrack;
                            mediaCodec = mediaCodec3;
                            i8 = i51;
                            i13 = i50;
                            i5 = i40;
                            jArr2 = jArr4;
                            length = i19;
                            blackVideoExportEngine$encodeBlackVideo$12 = blackVideoExportEngine$encodeBlackVideo$13;
                            i9 = i53;
                            mediaFormat = mediaFormat4;
                            bArr = bArr4;
                            if (i11 != 0) {
                            }
                            return obj2;
                        }
                        if (iDequeueOutputBuffer >= 0) {
                            ByteBuffer outputBuffer = mediaCodec3.getOutputBuffer(iDequeueOutputBuffer);
                            if (outputBuffer != null && bufferInfo2.size > 0 && i10 != 0) {
                                outputBuffer.position(bufferInfo2.offset);
                                outputBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                                mediaMuxer3.writeSampleData(i43, outputBuffer, bufferInfo2);
                            }
                            mediaCodec3.releaseOutputBuffer(iDequeueOutputBuffer, false);
                            if ((bufferInfo2.flags & 4) != 0) {
                                i12 = i52;
                                i9 = i53;
                                function22 = function24;
                                str = str4;
                                mediaCodec = mediaCodec3;
                                mediaFormat = mediaFormat4;
                                i8 = i51;
                                obj = obj2;
                                i7 = i43;
                                i5 = i40;
                                mediaMuxer = mediaMuxer3;
                                length = i19;
                                bArr = bArr4;
                                i11 = 1;
                                bufferInfo = bufferInfo2;
                                i13 = i50;
                                jArr2 = jArr4;
                            }
                            blackVideoExportEngine$encodeBlackVideo$12 = blackVideoExportEngine$encodeBlackVideo$13;
                            if (i11 != 0) {
                                int i54 = i8;
                                byte[] bArr5 = bArr;
                                i14 = i10;
                                int i55 = i11;
                                long[] jArr7 = jArr2;
                                int i56 = length;
                                MediaCodec.BufferInfo bufferInfo6 = bufferInfo;
                                obj2 = obj;
                                int i57 = i5;
                                Integer numBoxInt = Boxing.boxInt(100);
                                blackVideoExportEngine$encodeBlackVideo$12.L$0 = SpillingKt.nullOutSpilledVariable(file);
                                blackVideoExportEngine$encodeBlackVideo$12.L$1 = SpillingKt.nullOutSpilledVariable(jArr7);
                                blackVideoExportEngine$encodeBlackVideo$12.L$2 = SpillingKt.nullOutSpilledVariable(function22);
                                blackVideoExportEngine$encodeBlackVideo$12.L$3 = SpillingKt.nullOutSpilledVariable(str);
                                blackVideoExportEngine$encodeBlackVideo$12.L$4 = SpillingKt.nullOutSpilledVariable(mediaFormat);
                                blackVideoExportEngine$encodeBlackVideo$12.L$5 = mediaCodec;
                                blackVideoExportEngine$encodeBlackVideo$12.L$6 = mediaMuxer;
                                blackVideoExportEngine$encodeBlackVideo$12.L$7 = SpillingKt.nullOutSpilledVariable(bufferInfo6);
                                blackVideoExportEngine$encodeBlackVideo$12.L$8 = SpillingKt.nullOutSpilledVariable(bArr5);
                                blackVideoExportEngine$encodeBlackVideo$12.L$9 = null;
                                blackVideoExportEngine$encodeBlackVideo$12.I$0 = i12;
                                blackVideoExportEngine$encodeBlackVideo$12.I$1 = i9;
                                blackVideoExportEngine$encodeBlackVideo$12.I$2 = i57;
                                blackVideoExportEngine$encodeBlackVideo$12.I$3 = i7;
                                blackVideoExportEngine$encodeBlackVideo$12.I$4 = i14;
                                blackVideoExportEngine$encodeBlackVideo$12.I$5 = i6;
                                blackVideoExportEngine$encodeBlackVideo$12.I$6 = i54;
                                blackVideoExportEngine$encodeBlackVideo$12.I$7 = i13;
                                blackVideoExportEngine$encodeBlackVideo$12.I$8 = i55;
                                blackVideoExportEngine$encodeBlackVideo$12.I$9 = i56;
                                blackVideoExportEngine$encodeBlackVideo$12.label = 2;
                                if (function22.invoke(numBoxInt, blackVideoExportEngine$encodeBlackVideo$12) != obj2) {
                                    i15 = i14;
                                    mediaMuxer2 = mediaMuxer;
                                    mediaCodec2 = mediaCodec;
                                    Result.Companion companion = Result.INSTANCE;
                                    mediaCodec2.stop();
                                    Result.m4889constructorimpl(Unit.INSTANCE);
                                    mediaCodec2.release();
                                    Result.m4889constructorimpl(Unit.INSTANCE);
                                    if (i15 != 0) {
                                    }
                                    mediaMuxer2.release();
                                    Result.m4889constructorimpl(Unit.INSTANCE);
                                    return Unit.INSTANCE;
                                }
                            } else {
                                if (i13 == 0) {
                                    int i58 = i10;
                                    int i59 = i5;
                                    i17 = i11;
                                    try {
                                        int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(10000L);
                                        if (iDequeueInputBuffer < 0) {
                                            bArr4 = bArr;
                                            i16 = i58;
                                            jArr3 = jArr2;
                                            i18 = length;
                                            i40 = i59;
                                        } else {
                                            try {
                                                try {
                                                    ByteBuffer inputBuffer = mediaCodec.getInputBuffer(iDequeueInputBuffer);
                                                    if (inputBuffer != null) {
                                                        inputBuffer.clear();
                                                    }
                                                    if (inputBuffer != null) {
                                                        inputBuffer.put(bArr);
                                                    }
                                                    int i60 = i8 >= length + (-1) ? 1 : 0;
                                                    long j2 = jArr2[i8];
                                                    i48 = i60 != 0 ? i4 : 0;
                                                    mediaCodec4.queueInputBuffer(iDequeueInputBuffer, 0, i6, j2, i48);
                                                    mediaCodec = mediaCodec4;
                                                    int i61 = i6;
                                                    int i62 = i60;
                                                    i51 = i8 + 1;
                                                    if (length > 1 && i51 % 16 != 0 && i62 == 0) {
                                                        bArr4 = bArr;
                                                        i6 = i61;
                                                        mediaMuxer6 = mediaMuxer;
                                                        mediaCodec6 = mediaCodec;
                                                        bufferInfo5 = bufferInfo;
                                                        blackVideoExportEngine$encodeBlackVideo$14 = blackVideoExportEngine$encodeBlackVideo$12;
                                                        obj2 = obj;
                                                        i42 = 1;
                                                        mediaFormat4 = mediaFormat;
                                                        i10 = i58;
                                                        i49 = i17;
                                                        i43 = i7;
                                                        jArr5 = jArr2;
                                                        i20 = length;
                                                        str4 = str;
                                                        i40 = i59;
                                                        i50 = i13;
                                                        file2 = file;
                                                        file = file2;
                                                        int i522 = i12;
                                                        int i532 = i9;
                                                        Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function242 = function22;
                                                        if ((i48 & 4) != 0) {
                                                        }
                                                        i19 = i20;
                                                        blackVideoExportEngine$encodeBlackVideo$13 = blackVideoExportEngine$encodeBlackVideo$14;
                                                        bufferInfo2 = bufferInfo5;
                                                        mediaCodec3 = mediaCodec6;
                                                        j = 10000;
                                                        jArr4 = jArr5;
                                                        mediaMuxer3 = mediaMuxer6;
                                                        int iDequeueOutputBuffer2 = mediaCodec3.dequeueOutputBuffer(bufferInfo2, j);
                                                        if (iDequeueOutputBuffer2 != -1) {
                                                        }
                                                    }
                                                    int i63 = length;
                                                    int iCoerceIn = RangesKt.coerceIn((RangesKt.coerceAtMost(i51, length) * 100) / length, 0, 99);
                                                    Integer numBoxInt2 = Boxing.boxInt(iCoerceIn);
                                                    blackVideoExportEngine$encodeBlackVideo$12.L$0 = SpillingKt.nullOutSpilledVariable(file);
                                                    blackVideoExportEngine$encodeBlackVideo$12.L$1 = jArr2;
                                                    blackVideoExportEngine$encodeBlackVideo$12.L$2 = function22;
                                                    blackVideoExportEngine$encodeBlackVideo$12.L$3 = SpillingKt.nullOutSpilledVariable(str);
                                                    blackVideoExportEngine$encodeBlackVideo$12.L$4 = SpillingKt.nullOutSpilledVariable(mediaFormat);
                                                    blackVideoExportEngine$encodeBlackVideo$12.L$5 = mediaCodec;
                                                    blackVideoExportEngine$encodeBlackVideo$12.L$6 = mediaMuxer;
                                                    blackVideoExportEngine$encodeBlackVideo$12.L$7 = bufferInfo;
                                                    blackVideoExportEngine$encodeBlackVideo$12.L$8 = bArr;
                                                    blackVideoExportEngine$encodeBlackVideo$12.L$9 = SpillingKt.nullOutSpilledVariable(inputBuffer);
                                                    blackVideoExportEngine$encodeBlackVideo$12.I$0 = i12;
                                                    blackVideoExportEngine$encodeBlackVideo$12.I$1 = i9;
                                                    i40 = i59;
                                                    blackVideoExportEngine$encodeBlackVideo$12.I$2 = i40;
                                                    blackVideoExportEngine$encodeBlackVideo$12.I$3 = i7;
                                                    blackVideoExportEngine$encodeBlackVideo$12.I$4 = i14;
                                                    blackVideoExportEngine$encodeBlackVideo$12.I$5 = i61;
                                                    blackVideoExportEngine$encodeBlackVideo$12.I$6 = i51;
                                                    blackVideoExportEngine$encodeBlackVideo$12.I$7 = i13;
                                                    blackVideoExportEngine$encodeBlackVideo$12.I$8 = i17;
                                                    jArr6 = jArr2;
                                                    i37 = i63;
                                                    blackVideoExportEngine$encodeBlackVideo$12.I$9 = i37;
                                                    bufferInfo5 = bufferInfo;
                                                    blackVideoExportEngine$encodeBlackVideo$12.I$10 = iDequeueInputBuffer;
                                                    blackVideoExportEngine$encodeBlackVideo$12.I$11 = i62;
                                                    i6 = i61;
                                                    blackVideoExportEngine$encodeBlackVideo$12.J$0 = j2;
                                                    i46 = i48;
                                                    blackVideoExportEngine$encodeBlackVideo$12.I$12 = i46;
                                                    blackVideoExportEngine$encodeBlackVideo$12.I$13 = iCoerceIn;
                                                    i42 = 1;
                                                    blackVideoExportEngine$encodeBlackVideo$12.label = 1;
                                                    Object objInvoke = function22.invoke(numBoxInt2, blackVideoExportEngine$encodeBlackVideo$12);
                                                    obj2 = obj;
                                                    if (objInvoke != obj2) {
                                                        i39 = i51;
                                                        i45 = i13;
                                                        i38 = i12;
                                                        i36 = i9;
                                                        mediaMuxer6 = mediaMuxer;
                                                        mediaCodec6 = mediaCodec;
                                                        file2 = file;
                                                        str3 = str;
                                                        i43 = i7;
                                                        i41 = i14;
                                                        mediaFormat3 = mediaFormat;
                                                        i44 = i17;
                                                        int i472 = i38;
                                                        jArr5 = jArr6;
                                                        i12 = i472;
                                                        int i482 = i46;
                                                        i10 = i41;
                                                        int i492 = i44;
                                                        MediaFormat mediaFormat42 = mediaFormat3;
                                                        String str42 = str3;
                                                        i9 = i36;
                                                        blackVideoExportEngine$encodeBlackVideo$14 = blackVideoExportEngine$encodeBlackVideo$12;
                                                        i20 = i37;
                                                        int i502 = i45;
                                                        int i512 = i39;
                                                        file = file2;
                                                        int i5222 = i12;
                                                        int i5322 = i9;
                                                        Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2422 = function22;
                                                        if ((i482 & 4) != 0) {
                                                        }
                                                        i19 = i20;
                                                        blackVideoExportEngine$encodeBlackVideo$13 = blackVideoExportEngine$encodeBlackVideo$14;
                                                        bufferInfo2 = bufferInfo5;
                                                        mediaCodec3 = mediaCodec6;
                                                        j = 10000;
                                                        jArr4 = jArr5;
                                                        mediaMuxer3 = mediaMuxer6;
                                                        int iDequeueOutputBuffer22 = mediaCodec3.dequeueOutputBuffer(bufferInfo2, j);
                                                        if (iDequeueOutputBuffer22 != -1) {
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    th2 = th;
                                                    mediaMuxer2 = mediaMuxer;
                                                    mediaCodec2 = mediaCodec;
                                                    Result.Companion companion2 = Result.INSTANCE;
                                                    mediaCodec2.stop();
                                                    Result.m4889constructorimpl(Unit.INSTANCE);
                                                    mediaCodec2.release();
                                                    Result.m4889constructorimpl(Unit.INSTANCE);
                                                    if (i14 != 0) {
                                                    }
                                                    mediaMuxer2.release();
                                                    Result.m4889constructorimpl(Unit.INSTANCE);
                                                    throw th2;
                                                }
                                                bArr4 = bArr;
                                                i14 = i58;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                i14 = i58;
                                                mediaCodec = mediaCodec4;
                                                th2 = th;
                                                mediaMuxer2 = mediaMuxer;
                                                mediaCodec2 = mediaCodec;
                                                Result.Companion companion22 = Result.INSTANCE;
                                                mediaCodec2.stop();
                                                Result.m4889constructorimpl(Unit.INSTANCE);
                                                mediaCodec2.release();
                                                Result.m4889constructorimpl(Unit.INSTANCE);
                                                if (i14 != 0) {
                                                }
                                                mediaMuxer2.release();
                                                Result.m4889constructorimpl(Unit.INSTANCE);
                                                throw th2;
                                            }
                                            mediaCodec4 = mediaCodec;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        i14 = i58;
                                    }
                                } else {
                                    bArr4 = bArr;
                                    i16 = i10;
                                    i17 = i11;
                                    jArr3 = jArr2;
                                    i18 = length;
                                    i40 = i5;
                                }
                                int i64 = i8;
                                MediaCodec.BufferInfo bufferInfo7 = bufferInfo;
                                obj2 = obj;
                                function2422 = function22;
                                i10 = i16;
                                mediaMuxer3 = mediaMuxer;
                                i19 = i18;
                                mediaCodec3 = mediaCodec;
                                blackVideoExportEngine$encodeBlackVideo$13 = blackVideoExportEngine$encodeBlackVideo$12;
                                i512 = i64;
                                mediaFormat42 = mediaFormat;
                                jArr4 = jArr3;
                                i492 = i17;
                                i502 = i13;
                                i5322 = i9;
                                i43 = i7;
                                bufferInfo2 = bufferInfo7;
                                str42 = str;
                                i5222 = i12;
                                j = 10000;
                                int iDequeueOutputBuffer222 = mediaCodec3.dequeueOutputBuffer(bufferInfo2, j);
                                if (iDequeueOutputBuffer222 != -1) {
                                }
                            }
                            return obj2;
                        }
                        i12 = i5222;
                        i9 = i5322;
                        function22 = function2422;
                        str = str42;
                        mediaFormat = mediaFormat42;
                        obj = obj2;
                        i7 = i43;
                        i11 = i492;
                        mediaMuxer = mediaMuxer3;
                        bArr = bArr4;
                        bufferInfo = bufferInfo2;
                        mediaCodec = mediaCodec3;
                        i8 = i512;
                        i13 = i502;
                        i5 = i40;
                        jArr2 = jArr4;
                        length = i19;
                        blackVideoExportEngine$encodeBlackVideo$12 = blackVideoExportEngine$encodeBlackVideo$13;
                        if (i11 != 0) {
                        }
                        return obj2;
                    }
                    i12 = i5222;
                    i9 = i5322;
                    function22 = function2422;
                    str = str42;
                    mediaFormat = mediaFormat42;
                    obj = obj2;
                    i7 = i43;
                    i11 = i492;
                    mediaMuxer = mediaMuxer3;
                    bArr = bArr4;
                    bufferInfo = bufferInfo2;
                    mediaCodec = mediaCodec3;
                    i8 = i512;
                    i13 = i502;
                    i5 = i40;
                    jArr2 = jArr4;
                    length = i19;
                    blackVideoExportEngine$encodeBlackVideo$12 = blackVideoExportEngine$encodeBlackVideo$13;
                    if (i11 != 0) {
                    }
                    return obj2;
                } catch (Throwable th6) {
                    th2 = th6;
                    mediaCodec2 = mediaCodec3;
                    i14 = i10;
                    mediaMuxer2 = mediaMuxer3;
                }
                i19 = i20;
                blackVideoExportEngine$encodeBlackVideo$13 = blackVideoExportEngine$encodeBlackVideo$14;
                bufferInfo2 = bufferInfo5;
                mediaCodec3 = mediaCodec6;
                j = 10000;
                jArr4 = jArr5;
                mediaMuxer3 = mediaMuxer6;
            } catch (Throwable th7) {
                th2 = th7;
                i14 = i31;
                mediaMuxer2 = mediaMuxer5;
                mediaCodec2 = mediaCodec5;
            }
        } else {
            if (i22 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i15 = blackVideoExportEngine$encodeBlackVideo$1.I$4;
            mediaMuxer2 = (MediaMuxer) blackVideoExportEngine$encodeBlackVideo$1.L$6;
            mediaCodec2 = (MediaCodec) blackVideoExportEngine$encodeBlackVideo$1.L$5;
            try {
                ResultKt.throwOnFailure(obj3);
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    mediaCodec2.stop();
                    Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th8) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th8));
                }
                try {
                    mediaCodec2.release();
                    Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th9) {
                    Result.Companion companion5 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th9));
                }
                if (i15 != 0) {
                    try {
                        mediaMuxer2.stop();
                        Result.m4889constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th10) {
                        Result.Companion companion6 = Result.INSTANCE;
                        Result.m4889constructorimpl(ResultKt.createFailure(th10));
                    }
                }
                try {
                    mediaMuxer2.release();
                    Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th11) {
                    Result.Companion companion7 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th11));
                }
                return Unit.INSTANCE;
            } catch (Throwable th12) {
                i14 = i15;
                th2 = th12;
            }
        }
        try {
            Result.Companion companion222 = Result.INSTANCE;
            mediaCodec2.stop();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th13) {
            Result.Companion companion8 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th13));
        }
        try {
            mediaCodec2.release();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th14) {
            Result.Companion companion9 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th14));
        }
        if (i14 != 0) {
            try {
                mediaMuxer2.stop();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th15) {
                Result.Companion companion10 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th15));
            }
        }
        try {
            mediaMuxer2.release();
            Result.m4889constructorimpl(Unit.INSTANCE);
            throw th2;
        } catch (Throwable th16) {
            Result.Companion companion11 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th16));
            throw th2;
        }
    }

    public final long g(long[] samplePtsUs, int frameRate) {
        long jLast = ArraysKt.last(samplePtsUs);
        if (samplePtsUs.length < 2) {
            return jLast + (1000000 / RangesKt.coerceAtLeast(frameRate, 1));
        }
        int length = samplePtsUs.length;
        int i = 0;
        long j = 0;
        for (int i2 = 1; i2 < length; i2++) {
            long j2 = samplePtsUs[i2] - samplePtsUs[i2 - 1];
            if (j2 > 0) {
                j += j2;
                i++;
            }
        }
        return jLast + (i > 0 ? RangesKt.coerceAtLeast(j / i, 1L) : 1000000 / RangesKt.coerceAtLeast(frameRate, 1));
    }

    public final int h(long[] samplePtsUs) {
        if (samplePtsUs.length < 2) {
            throw new IllegalArgumentException(("无法从 sample 估算帧率：sampleCount=" + samplePtsUs.length).toString());
        }
        int length = samplePtsUs.length;
        int i = 0;
        long j = 0;
        for (int i2 = 1; i2 < length; i2++) {
            long j2 = samplePtsUs[i2] - samplePtsUs[i2 - 1];
            if (j2 > 0) {
                j += j2;
                i++;
            }
        }
        if (i <= 0 || j <= 0) {
            throw new IllegalArgumentException("无法从 sample PTS 估算帧率");
        }
        return RangesKt.coerceAtLeast(MathKt.roundToInt(1000000.0d / (j / i)), 1);
    }

    @Nullable
    public final Object i(@NotNull Uri uri, @NotNull File file, @Nullable Integer num, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super BlackVideoExportResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new BlackVideoExportEngine$export$3(file, this, uri, num, function2, null), continuation);
    }

    public final int j(MediaFormat format, long[] samplePtsUs) {
        if (format.containsKey("frame-rate")) {
            Integer numValueOf = Integer.valueOf(format.getInteger("frame-rate"));
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return h(samplePtsUs);
    }
}
