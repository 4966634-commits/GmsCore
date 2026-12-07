package com.heytap.health.video.internal.export;

import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.internal.export.NormalSdrThumbnailExtractor;
import com.heytap.health.video.render.VideoOrientation;
import com.oplus.aiunit.vision.gp8;
import com.oplus.aiunit.vision.j97;
import com.oplus.aiunit.vision.jb7;
import com.oplus.aiunit.vision.jcn;
import com.oplus.aiunit.vision.qc3;
import com.oplus.aiunit.vision.tho;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001d\b\u0000\u0018\u0000 ?2\u00060\u0001j\u0002`\u0002:\u0001@B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017Jb\u0010\"\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182H\u0010!\u001aD\b\u0001\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u001aH\u0086@¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020$2\u0006\u0010'\u001a\u00020\u000bH\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00109\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00107R\u0016\u0010;\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00107R\u0016\u0010>\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lcom/heytap/health/video/internal/export/NormalSdrThumbnailExtractor;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lcom/oplus/aiunit/vision/qc3;", "pipeline", "Landroid/media/MediaCodec;", "codec", "Landroid/media/MediaExtractor;", "extractor", "Lcom/oplus/aiunit/vision/gp8$a;", "containerColor", "Landroid/media/MediaFormat;", "inputFormat", "", "retrieverFallbackRotationDegrees", "", "precise", "<init>", "(Lcom/oplus/aiunit/vision/qc3;Landroid/media/MediaCodec;Landroid/media/MediaExtractor;Lcom/oplus/aiunit/vision/gp8$a;Landroid/media/MediaFormat;IZ)V", "", "timeUs", "Landroid/graphics/Bitmap;", "S", "(J)Landroid/graphics/Bitmap;", "", "timesUs", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "index", "bitmap", "Lkotlin/coroutines/Continuation;", "", "onFrame", ExifInterface.GPS_DIRECTION_TRUE, "([JLkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "close", "()V", "outputFormat", "C", "(Landroid/media/MediaFormat;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/qc3;", "j", "Landroid/media/MediaCodec;", "k", "Landroid/media/MediaExtractor;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/gp8$a;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/media/MediaFormat;", "n", "I", "o", "Z", TtmlNode.TAG_P, "outputFormatApplied", "q", "closed", "r", "J", "lastRenderedPtsUs", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNormalSdrThumbnailExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalSdrThumbnailExtractor.kt\ncom/heytap/health/video/internal/export/NormalSdrThumbnailExtractor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
/* loaded from: classes10.dex */
public final class NormalSdrThumbnailExtractor implements AutoCloseable {

    @NotNull
    public static final a s = new a(null);

    @NotNull
    public final qc3 i;

    @NotNull
    public final MediaCodec j;

    @NotNull
    public final MediaExtractor k;

    @NotNull
    public final gp8.VideoColorInfo l;

    @NotNull
    public final MediaFormat m;
    public final int n;
    public final boolean o;
    public boolean p;
    public boolean q;
    public long r;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/video/internal/export/NormalSdrThumbnailExtractor$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "videoUri", "", "exportWidth", "exportHeight", "fallbackRotationDegrees", "", "precise", "Lcom/heytap/health/video/internal/export/NormalSdrThumbnailExtractor;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/net/Uri;IIIZ)Lcom/heytap/health/video/internal/export/NormalSdrThumbnailExtractor;", "", "TAG", "Ljava/lang/String;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNormalSdrThumbnailExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalSdrThumbnailExtractor.kt\ncom/heytap/health/video/internal/export/NormalSdrThumbnailExtractor$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
            	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
            	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
            	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
            */
        @org.jetbrains.annotations.Nullable
        public final com.heytap.health.video.internal.export.NormalSdrThumbnailExtractor a(
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r40v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
            	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
            	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
            	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
            */

        public a() {
        }
    }

    public NormalSdrThumbnailExtractor(@NotNull qc3 pipeline, @NotNull MediaCodec codec, @NotNull MediaExtractor extractor, @NotNull gp8.VideoColorInfo containerColor, @NotNull MediaFormat inputFormat, int i, boolean z) {
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        Intrinsics.checkNotNullParameter(codec, "codec");
        Intrinsics.checkNotNullParameter(extractor, "extractor");
        Intrinsics.checkNotNullParameter(containerColor, "containerColor");
        Intrinsics.checkNotNullParameter(inputFormat, "inputFormat");
        this.i = pipeline;
        this.j = codec;
        this.k = extractor;
        this.l = containerColor;
        this.m = inputFormat;
        this.n = i;
        this.o = z;
        this.r = -1L;
    }

    public static final long W(long[] jArr, int i) {
        return jArr[i];
    }

    public final void C(MediaFormat mediaFormat) {
        if (this.p) {
            return;
        }
        this.p = true;
        gp8 gp8Var = gp8.a;
        gp8.VideoColorInfo videoColorInfoD = gp8Var.d(this.l, mediaFormat);
        this.i.m1(videoColorInfoD.getColorStandard(), videoColorInfoD.getColorTransfer(), Float.valueOf(videoColorInfoD.getHdrPeakNits()));
        tho.a("NormalSdrThumbnailExtractor", "decoder output color: standard=" + videoColorInfoD.getColorStandard() + " transfer=" + videoColorInfoD.getColorTransfer() + " previewToneMap=" + gp8Var.h(videoColorInfoD) + " hdrPeak=" + videoColorInfoD.getHdrPeakNits());
        this.i.q1(mediaFormat.containsKey("rotation-degrees") ? VideoOrientation.a.i(mediaFormat) : this.n);
    }

    @Nullable
    public final Bitmap S(long j) {
        if (this.q) {
            return null;
        }
        long jCoerceAtLeast = RangesKt.coerceAtLeast(j, 0L);
        try {
            jcn jcnVar = jcn.a;
            if (jcnVar.c(this.j, this.k, jCoerceAtLeast, this.r, this.o)) {
                j97.h(j97.a, this.j, this.m, 0L, 4, null);
            }
            long jB = jcn.b(jcnVar, this.j, this.k, jCoerceAtLeast, this.o, 0, new NormalSdrThumbnailExtractor$extractAt$renderedPtsUs$1(this), 16, null);
            if (jB < 0) {
                return null;
            }
            long j2 = this.r < 0 ? 250L : 80L;
            for (int i = 0; i < 2; i++) {
                if (this.i.w(j2)) {
                    this.r = jB;
                    return this.i.O0();
                }
            }
            return null;
        } catch (Throwable th) {
            tho.e("NormalSdrThumbnailExtractor", "extractAt failed at " + (jCoerceAtLeast / 1000) + "ms: " + th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object T(@NotNull final long[] jArr, @NotNull Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function3, @NotNull Continuation<? super Integer> continuation) {
        NormalSdrThumbnailExtractor$extractInOrder$1 normalSdrThumbnailExtractor$extractInOrder$1;
        int i;
        MediaExtractor mediaExtractor;
        if (continuation instanceof NormalSdrThumbnailExtractor$extractInOrder$1) {
            normalSdrThumbnailExtractor$extractInOrder$1 = (NormalSdrThumbnailExtractor$extractInOrder$1) continuation;
            int i2 = normalSdrThumbnailExtractor$extractInOrder$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                normalSdrThumbnailExtractor$extractInOrder$1.label = i2 - Integer.MIN_VALUE;
            } else {
                normalSdrThumbnailExtractor$extractInOrder$1 = new NormalSdrThumbnailExtractor$extractInOrder$1(this, continuation);
            }
        }
        Object objB = normalSdrThumbnailExtractor$extractInOrder$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = normalSdrThumbnailExtractor$extractInOrder$1.label;
        int iIntValue = 0;
        try {
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(objB);
                    if (this.q || jArr.length == 0) {
                        return Boxing.boxInt(0);
                    }
                    long jCoerceAtLeast = RangesKt.coerceAtLeast(ArraysKt.first(jArr), 0L);
                    long jLast = ArraysKt.last(jArr) + 1000000;
                    long jLast2 = jArr.length > 1 ? (ArraysKt.last(jArr) - ArraysKt.first(jArr)) / (jArr.length - 1) : 33333L;
                    jb7 jb7Var = new jb7();
                    this.k.seekTo(jCoerceAtLeast, 0);
                    ExportFrameDecoder exportFrameDecoder = ExportFrameDecoder.a;
                    try {
                        mediaExtractor = this.k;
                    } catch (Throwable th) {
                        th = th;
                        i = 0;
                    }
                    try {
                        MediaCodec mediaCodec = this.j;
                        int length = jArr.length;
                        Function1<? super Integer, Long> function1 = new Function1() { // from class: com.oplus.aiunit.vision.fwc
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Long.valueOf(NormalSdrThumbnailExtractor.W(jArr, ((Integer) obj).intValue()));
                            }
                        };
                        NormalSdrThumbnailExtractor$extractInOrder$3 normalSdrThumbnailExtractor$extractInOrder$3 = new NormalSdrThumbnailExtractor$extractInOrder$3(null);
                        NormalSdrThumbnailExtractor$extractInOrder$4 normalSdrThumbnailExtractor$extractInOrder$4 = new NormalSdrThumbnailExtractor$extractInOrder$4(this);
                        NormalSdrThumbnailExtractor$extractInOrder$5 normalSdrThumbnailExtractor$extractInOrder$5 = new NormalSdrThumbnailExtractor$extractInOrder$5(this, null);
                        NormalSdrThumbnailExtractor$extractInOrder$6 normalSdrThumbnailExtractor$extractInOrder$6 = new NormalSdrThumbnailExtractor$extractInOrder$6(this, function3, jb7Var, null);
                        normalSdrThumbnailExtractor$extractInOrder$1.L$0 = SpillingKt.nullOutSpilledVariable(jArr);
                        normalSdrThumbnailExtractor$extractInOrder$1.L$1 = SpillingKt.nullOutSpilledVariable(function3);
                        normalSdrThumbnailExtractor$extractInOrder$1.L$2 = SpillingKt.nullOutSpilledVariable(jb7Var);
                        normalSdrThumbnailExtractor$extractInOrder$1.J$0 = jCoerceAtLeast;
                        normalSdrThumbnailExtractor$extractInOrder$1.J$1 = jLast;
                        normalSdrThumbnailExtractor$extractInOrder$1.J$2 = jLast2;
                        normalSdrThumbnailExtractor$extractInOrder$1.label = 1;
                        i = 0;
                        try {
                            objB = exportFrameDecoder.b("NormalSdrThumbnailExtractor", mediaExtractor, mediaCodec, jCoerceAtLeast, jLast, jLast2, length, function1, normalSdrThumbnailExtractor$extractInOrder$3, normalSdrThumbnailExtractor$extractInOrder$4, jb7Var, true, normalSdrThumbnailExtractor$extractInOrder$5, normalSdrThumbnailExtractor$extractInOrder$6, normalSdrThumbnailExtractor$extractInOrder$1);
                            if (objB == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            tho.e("NormalSdrThumbnailExtractor", "extractInOrder failed: " + th.getMessage());
                            iIntValue = i;
                            return Boxing.boxInt(iIntValue);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i = 0;
                        tho.e("NormalSdrThumbnailExtractor", "extractInOrder failed: " + th.getMessage());
                        iIntValue = i;
                        return Boxing.boxInt(iIntValue);
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objB);
                    i = 0;
                }
                iIntValue = ((Number) objB).intValue();
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th4) {
            th = th4;
            i = iIntValue;
        }
        return Boxing.boxInt(iIntValue);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.q) {
            return;
        }
        this.q = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            this.i.L0();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        try {
            this.j.stop();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            this.j.release();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th3));
        }
        try {
            this.k.release();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th4) {
            Result.Companion companion5 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th4));
        }
    }
}
