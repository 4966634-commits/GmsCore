package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.view.Surface;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.DualMaskCreateProgramPolicy;
import com.heytap.health.video.internal.export.ExportGl;
import com.heytap.health.video.render.VideoOrientation;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 }2\u00020\u0001:\u0002F Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\r2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020%¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020%¢\u0006\u0004\b+\u0010*J\r\u0010,\u001a\u00020%¢\u0006\u0004\b,\u0010*J\u001d\u0010/\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020%¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u001a¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u001a¢\u0006\u0004\b3\u00102J\u0019\u00106\u001a\u00020\u001a2\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b6\u00107J/\u0010>\u001a\u00020\r2\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\u0006\u0010&\u001a\u00020%2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u001aH\u0002¢\u0006\u0004\b@\u00102J\u000f\u0010A\u001a\u00020\u001aH\u0002¢\u0006\u0004\bA\u00102J\u0017\u0010B\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\bB\u0010CJ\u001f\u0010F\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u0004H\u0002¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u0004H\u0002¢\u0006\u0004\bH\u0010GR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010JR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010JR\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010JR\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010JR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010KR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010KR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010KR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010JR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010X\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010Z\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010WR\u0014\u0010\\\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010WR\u0014\u0010^\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010WR\u0018\u0010a\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010c\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010`R\u0018\u0010e\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010`R\u0016\u0010g\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010JR\u0016\u0010i\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010JR\u0016\u0010k\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010JR\u0016\u0010m\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010JR\u0016\u0010o\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010JR\u0016\u0010q\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010JR\u0016\u0010s\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010JR\u0016\u0010u\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010JR\u0016\u0010v\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010`R\u0014\u0010z\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010|\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010y¨\u0006~"}, d2 = {"Lcom/oplus/aiunit/vision/zl6;", "Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;", "Landroid/content/Context;", "context", "", "outWidth", "outHeight", "singleWidth", "singleHeight", "sourceRotationDegrees", "mattingRotationDegrees", "outlineRotationDegrees", "rgMaskRotationDegrees", "", "mattingEnabled", "outlineEnabled", "copyRgMode", "Lcom/oplus/aiunit/vision/bm6;", "previewGlHost", "<init>", "(Landroid/content/Context;IIIIIIIIZZZLcom/oplus/aiunit/vision/bm6;)V", "Landroid/net/Uri;", "sourceUri", "mattingUri", "outlineUri", "rgMaskUri", "", "j", "(Landroid/net/Uri;Landroid/net/Uri;Landroid/net/Uri;Landroid/net/Uri;)V", "Landroid/view/Surface;", "inputSurface", "Landroid/opengl/EGLSurface;", "b", "(Landroid/view/Surface;)Landroid/opengl/EGLSurface;", "surface", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/opengl/EGLSurface;)V", "", "exportPtsUs", "c", "(J)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()J", "k", "o", "encoderSurface", "ptsUs", "n", "(Landroid/opengl/EGLSurface;J)V", "e", "()V", CmcdData.STREAM_TYPE_LIVE, "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "onFrameAvailable", "(Landroid/graphics/SurfaceTexture;)V", "Lcom/oplus/aiunit/vision/qb3;", "decoder", "Lcom/oplus/aiunit/vision/zl6$b;", "slot", "", "label", "d", "(Lcom/oplus/aiunit/vision/qb3;Lcom/oplus/aiunit/vision/zl6$b;JLjava/lang/String;)Z", CmcdData.STREAMING_FORMAT_HLS, "f", "g", "(Lcom/oplus/aiunit/vision/zl6$b;)V", "posHandle", "uvHandle", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)V", TtmlNode.TAG_P, "Landroid/content/Context;", "I", "Z", "Lcom/heytap/health/video/api/DualMaskCreateProgramPolicy$Mode;", "q", "Lcom/heytap/health/video/api/DualMaskCreateProgramPolicy$Mode;", "createProgramMode", "r", "halfWidth", "Lcom/oplus/aiunit/vision/wa7;", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/aiunit/vision/wa7;", "egl", "t", "Lcom/oplus/aiunit/vision/zl6$b;", "sourceSlot", "u", "mattingSlot", "v", "outlineSlot", "w", "rgMaskSlot", "x", "Lcom/oplus/aiunit/vision/qb3;", "mattingDecoder", "y", "outlineDecoder", "z", "rgMaskDecoder", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "sourceProgram", "B", "sourcePosHandle", "C", "sourceUvHandle", "D", "sourceTexHandle", ExifInterface.LONGITUDE_EAST, "sourceTexMatrixHandle", UserInfo.SEX_FEMALE, "sourceVisibleHandle", "G", "sourcePanHandle", "H", "sourceRotationHandle", "sourceDecoder", "Ljava/nio/FloatBuffer;", "L", "Ljava/nio/FloatBuffer;", "vertexBuffer", "M", "uvBuffer", "Q", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDualMaskPackExportEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DualMaskPackExportEngine.kt\ncom/heytap/health/video/internal/export/DualMaskPackGlPipeline\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,725:1\n1#2:726\n*E\n"})
/* loaded from: classes10.dex */
public final class zl6 implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: A, reason: from kotlin metadata */
    public int sourceProgram;

    /* renamed from: B, reason: from kotlin metadata */
    public int sourcePosHandle;

    /* renamed from: C, reason: from kotlin metadata */
    public int sourceUvHandle;

    /* renamed from: D, reason: from kotlin metadata */
    public int sourceTexHandle;

    /* renamed from: E, reason: from kotlin metadata */
    public int sourceTexMatrixHandle;

    /* renamed from: F, reason: from kotlin metadata */
    public int sourceVisibleHandle;

    /* renamed from: G, reason: from kotlin metadata */
    public int sourcePanHandle;

    /* renamed from: H, reason: from kotlin metadata */
    public int sourceRotationHandle;

    /* renamed from: I, reason: from kotlin metadata */
    public qb3 sourceDecoder;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer vertexBuffer;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer uvBuffer;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: j, reason: from kotlin metadata */
    public final int outWidth;

    /* renamed from: k, reason: from kotlin metadata */
    public final int outHeight;

    /* renamed from: l, reason: from kotlin metadata */
    public final int singleWidth;

    /* renamed from: m, reason: from kotlin metadata */
    public final int singleHeight;

    /* renamed from: n, reason: from kotlin metadata */
    public final boolean mattingEnabled;

    /* renamed from: o, reason: from kotlin metadata */
    public final boolean outlineEnabled;

    /* renamed from: p, reason: from kotlin metadata */
    public final boolean copyRgMode;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final DualMaskCreateProgramPolicy.Mode createProgramMode;

    /* renamed from: r, reason: from kotlin metadata */
    public final int halfWidth;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final wa7 egl;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final b sourceSlot;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final b mattingSlot;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final b outlineSlot;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final b rgMaskSlot;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public qb3 mattingDecoder;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public qb3 outlineDecoder;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public qb3 rgMaskDecoder;

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R$\u0010 \u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR$\u0010%\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020!8\u0006@BX\u0086.¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R$\u0010*\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020&8\u0006@BX\u0086.¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001e\u0010)R\u0017\u0010.\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b\u001f\u0010,\u001a\u0004\b'\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00100R\u001c\u00105\u001a\n 3*\u0004\u0018\u000102028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00104R\u0016\u00107\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010\u0019R$\u0010;\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b\u001c\u0010:¨\u0006<"}, d2 = {"Lcom/oplus/aiunit/vision/zl6$b;", "", "", "label", "", "rotationDegrees", "bufferWidth", "bufferHeight", "<init>", "(Ljava/lang/String;III)V", "Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;", "listener", "", "initTexture", "(Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "", "maxWaitMs", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)Z", "j", "Ljava/lang/String;", "b", "I", "d", "()I", "c", "value", "e", CmcdData.STREAMING_FORMAT_HLS, "textureId", "Landroid/graphics/SurfaceTexture;", "f", "Landroid/graphics/SurfaceTexture;", "()Landroid/graphics/SurfaceTexture;", "surfaceTexture", "Landroid/view/Surface;", "g", "Landroid/view/Surface;", "()Landroid/view/Surface;", "surface", "", "[F", "()[F", "texMatrix", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "frameLock", "Ljava/util/concurrent/locks/Condition;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/locks/Condition;", "frameReady", "k", "pendingFrames", CmcdData.STREAM_TYPE_LIVE, "Z", "()Z", "hasValidFrame", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata */
        public final int rotationDegrees;

        /* renamed from: c, reason: from kotlin metadata */
        public final int bufferWidth;

        /* renamed from: d, reason: from kotlin metadata */
        public final int bufferHeight;

        /* renamed from: e, reason: from kotlin metadata */
        public int textureId;

        /* renamed from: f, reason: from kotlin metadata */
        public SurfaceTexture surfaceTexture;

        /* renamed from: g, reason: from kotlin metadata */
        public Surface surface;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final float[] texMatrix;

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final ReentrantLock frameLock;

        /* renamed from: j, reason: from kotlin metadata */
        public final Condition frameReady;

        /* renamed from: k, reason: from kotlin metadata */
        public int pendingFrames;

        /* renamed from: l, reason: from kotlin metadata */
        public boolean hasValidFrame;

        public b(@NotNull String label, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
            this.rotationDegrees = i;
            this.bufferWidth = i2;
            this.bufferHeight = i3;
            this.texMatrix = new float[16];
            ReentrantLock reentrantLock = new ReentrantLock();
            this.frameLock = reentrantLock;
            this.frameReady = reentrantLock.newCondition();
        }

        public static /* synthetic */ boolean b(b bVar, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = 800;
            }
            return bVar.a(j);
        }

        public final boolean a(long maxWaitMs) {
            ReentrantLock reentrantLock = this.frameLock;
            reentrantLock.lock();
            try {
                if (this.pendingFrames <= 0) {
                    this.frameReady.awaitNanos(RangesKt.coerceAtLeast(maxWaitMs, 1L) * 1000000);
                }
                if (this.pendingFrames <= 0) {
                    tho.e("DualMaskPackGlPipeline", this.label + " awaitFrame timeout");
                    reentrantLock.unlock();
                    return false;
                }
                this.pendingFrames = 0;
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
                f().updateTexImage();
                f().getTransformMatrix(this.texMatrix);
                this.hasValidFrame = true;
                return true;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }

        /* renamed from: c, reason: from getter */
        public final boolean getHasValidFrame() {
            return this.hasValidFrame;
        }

        /* renamed from: d, reason: from getter */
        public final int getRotationDegrees() {
            return this.rotationDegrees;
        }

        @NotNull
        public final Surface e() {
            Surface surface = this.surface;
            if (surface != null) {
                return surface;
            }
            Intrinsics.throwUninitializedPropertyAccessException("surface");
            return null;
        }

        @NotNull
        public final SurfaceTexture f() {
            SurfaceTexture surfaceTexture = this.surfaceTexture;
            if (surfaceTexture != null) {
                return surfaceTexture;
            }
            Intrinsics.throwUninitializedPropertyAccessException("surfaceTexture");
            return null;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final float[] getTexMatrix() {
            return this.texMatrix;
        }

        /* renamed from: h, reason: from getter */
        public final int getTextureId() {
            return this.textureId;
        }

        public final void i() {
            ReentrantLock reentrantLock = this.frameLock;
            reentrantLock.lock();
            try {
                this.pendingFrames++;
                this.frameReady.signalAll();
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }

        public final void initTexture(@NotNull SurfaceTexture.OnFrameAvailableListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.textureId = na7.a.b();
            SurfaceTexture surfaceTexture = new SurfaceTexture(this.textureId);
            surfaceTexture.setDefaultBufferSize(RangesKt.coerceAtLeast(this.bufferWidth, 1), RangesKt.coerceAtLeast(this.bufferHeight, 1));
            Handler handlerF = ExportGl.a.f();
            if (handlerF != null) {
                surfaceTexture.setOnFrameAvailableListener(listener, handlerF);
            } else {
                surfaceTexture.setOnFrameAvailableListener(listener);
            }
            surfaceTexture.getTransformMatrix(this.texMatrix);
            this.surfaceTexture = surfaceTexture;
            this.surface = new Surface(f());
        }

        public final void j() {
            e().release();
            f().release();
            int i = this.textureId;
            if (i != 0) {
                GLES20.glDeleteTextures(1, new int[]{i}, 0);
                this.textureId = 0;
            }
        }
    }

    public zl6(@NotNull Context context, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, boolean z3, @Nullable bm6 bm6Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.outWidth = i;
        this.outHeight = i2;
        this.singleWidth = i3;
        this.singleHeight = i4;
        this.mattingEnabled = z;
        this.outlineEnabled = z2;
        this.copyRgMode = z3;
        DualMaskCreateProgramPolicy dualMaskCreateProgramPolicy = DualMaskCreateProgramPolicy.a;
        DualMaskCreateProgramPolicy.Mode modeA = dualMaskCreateProgramPolicy.a(null);
        this.createProgramMode = modeA;
        dualMaskCreateProgramPolicy.b(modeA);
        this.halfWidth = i / 2;
        boolean zJ = iho.a.j();
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        Intrinsics.checkNotNull(eGLContext);
        wa7 wa7Var = new wa7(i, i2, zJ, eGLContext);
        this.egl = wa7Var;
        VideoOrientation videoOrientation = VideoOrientation.a;
        b bVar = new b("source", videoOrientation.f(i5), i3, i4);
        this.sourceSlot = bVar;
        b bVar2 = new b("matting", videoOrientation.f(i6), i3, i4);
        this.mattingSlot = bVar2;
        b bVar3 = new b("outline", videoOrientation.f(i7), i3, i4);
        this.outlineSlot = bVar3;
        b bVar4 = new b("rgMask", videoOrientation.f(i8), i3, i4);
        this.rgMaskSlot = bVar4;
        this.sourcePosHandle = -1;
        this.sourceUvHandle = -1;
        this.sourceTexHandle = -1;
        this.sourceTexMatrixHandle = -1;
        this.sourceVisibleHandle = -1;
        this.sourcePanHandle = -1;
        this.sourceRotationHandle = -1;
        na7 na7Var = na7.a;
        this.vertexBuffer = na7Var.c(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.uvBuffer = na7Var.c(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        boolean zB = dualMaskCreateProgramPolicy.b(modeA);
        tho.d("DualMaskPackGlPipeline", "intent dualMask createProgram mode=" + modeA + " viaPreview=" + zB + " share=" + zB);
        wa7Var.b();
        am6 am6Var = am6.a;
        int length = am6Var.a().length();
        StringBuilder sb = new StringBuilder();
        sb.append("OES_BLIT createProgram begin len=");
        sb.append(length);
        tho.d("DualMaskPackGlPipeline", sb.toString());
        int iE = na7Var.e(am6Var.b(), am6Var.a(), "OES_BLIT");
        tho.d("DualMaskPackGlPipeline", "OES_BLIT createProgram ok program=" + iE);
        this.sourceProgram = iE;
        wa7Var.b();
        this.sourcePosHandle = GLES20.glGetAttribLocation(this.sourceProgram, "aPosition");
        this.sourceUvHandle = GLES20.glGetAttribLocation(this.sourceProgram, "aTexCoord");
        this.sourceTexHandle = GLES20.glGetUniformLocation(this.sourceProgram, "uTexture");
        this.sourceTexMatrixHandle = GLES20.glGetUniformLocation(this.sourceProgram, "uTexMatrix");
        this.sourceVisibleHandle = GLES20.glGetUniformLocation(this.sourceProgram, "uVisible");
        this.sourcePanHandle = GLES20.glGetUniformLocation(this.sourceProgram, "uPan");
        this.sourceRotationHandle = GLES20.glGetUniformLocation(this.sourceProgram, "uRotation");
        bVar.initTexture(this);
        if (!z3) {
            bVar2.initTexture(this);
            bVar3.initTexture(this);
        }
        if (z3) {
            bVar4.initTexture(this);
        }
        tho.d("DualMaskPackGlPipeline", "OES init ok");
        this.sourceDecoder = new qb3(bVar.e(), 0L, 64, 2, null);
        if (z) {
            this.mattingDecoder = new qb3(bVar2.e(), 0L, 64, 2, null);
        }
        if (z2) {
            this.outlineDecoder = new qb3(bVar3.e(), 0L, 64, 2, null);
        }
        if (z3) {
            this.rgMaskDecoder = new qb3(bVar4.e(), 0L, 64, 2, null);
        }
        wa7Var.a();
    }

    public final void a(int posHandle, int uvHandle) {
        this.vertexBuffer.position(0);
        GLES20.glEnableVertexAttribArray(posHandle);
        GLES20.glVertexAttribPointer(posHandle, 2, 5126, false, 0, (Buffer) this.vertexBuffer);
        this.uvBuffer.position(0);
        GLES20.glEnableVertexAttribArray(uvHandle);
        GLES20.glVertexAttribPointer(uvHandle, 2, 5126, false, 0, (Buffer) this.uvBuffer);
    }

    @NotNull
    public final EGLSurface b(@NotNull Surface inputSurface) {
        Intrinsics.checkNotNullParameter(inputSurface, "inputSurface");
        this.egl.b();
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.egl.getDisplay(), this.egl.getCom.heytap.databaseengineservice.db.table.DBTableConstants.BreathRateTable.CONFIG java.lang.String(), inputSurface, new int[]{12344}, 0);
        if (Intrinsics.areEqual(eGLSurfaceEglCreateWindowSurface, EGL14.EGL_NO_SURFACE)) {
            throw new IllegalArgumentException("eglCreateWindowSurface failed");
        }
        Intrinsics.checkNotNull(eGLSurfaceEglCreateWindowSurface);
        return eGLSurfaceEglCreateWindowSurface;
    }

    public final boolean c(long exportPtsUs) {
        zl6 zl6Var;
        long j;
        boolean zD;
        boolean zD2;
        boolean zD3;
        qb3 qb3Var = this.sourceDecoder;
        if (qb3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sourceDecoder");
            qb3Var = null;
        }
        boolean z = qb3Var.d(exportPtsUs) && b.b(this.sourceSlot, 0L, 1, null);
        if (this.mattingEnabled) {
            qb3 qb3Var2 = this.mattingDecoder;
            Intrinsics.checkNotNull(qb3Var2);
            zl6Var = this;
            j = exportPtsUs;
            zD = zl6Var.d(qb3Var2, this.mattingSlot, j, "matting");
        } else {
            zl6Var = this;
            j = exportPtsUs;
            zD = true;
        }
        if (zl6Var.outlineEnabled) {
            qb3 qb3Var3 = zl6Var.outlineDecoder;
            Intrinsics.checkNotNull(qb3Var3);
            zD2 = zl6Var.d(qb3Var3, zl6Var.outlineSlot, j, "outline");
        } else {
            zD2 = true;
        }
        if (zl6Var.copyRgMode) {
            qb3 qb3Var4 = zl6Var.rgMaskDecoder;
            Intrinsics.checkNotNull(qb3Var4);
            zD3 = zl6Var.d(qb3Var4, zl6Var.rgMaskSlot, j, "rgMask");
        } else {
            zD3 = true;
        }
        return z && zD && zD2 && zD3;
    }

    public final boolean d(qb3 decoder, b slot, long exportPtsUs, String label) {
        long lastSamplePtsUs = decoder.getLastSamplePtsUs();
        if (lastSamplePtsUs <= 0) {
            throw new IllegalArgumentException((label + " mask 无有效末帧 PTS").toString());
        }
        if (exportPtsUs <= lastSamplePtsUs) {
            return decoder.d(exportPtsUs) && b.b(slot, 0L, 1, null);
        }
        if (slot.getHasValidFrame()) {
            return true;
        }
        tho.b("DualMaskPackGlPipeline", label + " hold before first frame exportPtsUs=" + exportPtsUs);
        return false;
    }

    public final void e() {
        this.egl.a();
    }

    public final void f() {
        if (this.sourceProgram == 0) {
            return;
        }
        if (this.copyRgMode) {
            GLES20.glColorMask(true, true, false, true);
            g(this.rgMaskSlot);
            GLES20.glColorMask(true, true, true, true);
            return;
        }
        if (this.mattingEnabled) {
            if (this.outlineEnabled) {
                GLES20.glColorMask(true, false, false, true);
                g(this.mattingSlot);
            } else {
                GLES20.glColorMask(true, true, false, true);
                g(this.mattingSlot);
            }
        }
        if (this.outlineEnabled) {
            GLES20.glColorMask(false, true, false, true);
            g(this.outlineSlot);
        }
        GLES20.glColorMask(true, true, true, true);
    }

    public final void g(b slot) {
        GLES20.glUseProgram(this.sourceProgram);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, slot.getTextureId());
        GLES20.glUniform1i(this.sourceTexHandle, 0);
        GLES20.glUniformMatrix4fv(this.sourceTexMatrixHandle, 1, false, slot.getTexMatrix(), 0);
        GLES20.glUniform2f(this.sourceVisibleHandle, 1.0f, 1.0f);
        GLES20.glUniform2f(this.sourcePanHandle, 0.0f, 0.0f);
        GLES20.glUniform1i(this.sourceRotationHandle, slot.getRotationDegrees());
        a(this.sourcePosHandle, this.sourceUvHandle);
        GLES20.glDrawArrays(5, 0, 4);
        p(this.sourcePosHandle, this.sourceUvHandle);
        GLES20.glBindTexture(36197, 0);
    }

    public final void h() {
        g(this.sourceSlot);
    }

    public final long i() {
        qb3 qb3Var = this.mattingDecoder;
        if (qb3Var != null) {
            return qb3Var.getLastSamplePtsUs();
        }
        return -1L;
    }

    public final void j(@NotNull Uri sourceUri, @Nullable Uri mattingUri, @Nullable Uri outlineUri, @Nullable Uri rgMaskUri) {
        qb3 qb3Var;
        qb3 qb3Var2;
        qb3 qb3Var3;
        Intrinsics.checkNotNullParameter(sourceUri, "sourceUri");
        qb3 qb3Var4 = this.sourceDecoder;
        if (qb3Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sourceDecoder");
            qb3Var4 = null;
        }
        qb3Var4.i(this.context, sourceUri);
        if (mattingUri != null && (qb3Var3 = this.mattingDecoder) != null) {
            qb3Var3.i(this.context, mattingUri);
        }
        if (outlineUri != null && (qb3Var2 = this.outlineDecoder) != null) {
            qb3Var2.i(this.context, outlineUri);
        }
        if (rgMaskUri != null && (qb3Var = this.rgMaskDecoder) != null) {
            qb3Var.i(this.context, rgMaskUri);
        }
        tho.d("DualMaskPackGlPipeline", "openDecoders done");
    }

    public final long k() {
        qb3 qb3Var = this.outlineDecoder;
        if (qb3Var != null) {
            return qb3Var.getLastSamplePtsUs();
        }
        return -1L;
    }

    public final void l() {
        this.egl.b();
        qb3 qb3Var = this.sourceDecoder;
        if (qb3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sourceDecoder");
            qb3Var = null;
        }
        qb3Var.l();
        qb3 qb3Var2 = this.mattingDecoder;
        if (qb3Var2 != null) {
            qb3Var2.l();
        }
        qb3 qb3Var3 = this.outlineDecoder;
        if (qb3Var3 != null) {
            qb3Var3.l();
        }
        qb3 qb3Var4 = this.rgMaskDecoder;
        if (qb3Var4 != null) {
            qb3Var4.l();
        }
        this.sourceSlot.j();
        if (!this.copyRgMode) {
            this.mattingSlot.j();
            this.outlineSlot.j();
        }
        if (this.copyRgMode) {
            this.rgMaskSlot.j();
        }
        int i = this.sourceProgram;
        if (i != 0) {
            GLES20.glDeleteProgram(i);
            this.sourceProgram = 0;
        }
        this.egl.i();
    }

    public final void m(@Nullable EGLSurface surface) {
        if (surface == null || Intrinsics.areEqual(surface, EGL14.EGL_NO_SURFACE)) {
            return;
        }
        this.egl.b();
        EGL14.eglDestroySurface(this.egl.getDisplay(), surface);
    }

    public final void n(@NotNull EGLSurface encoderSurface, long ptsUs) {
        Intrinsics.checkNotNullParameter(encoderSurface, "encoderSurface");
        this.egl.b();
        if (!EGL14.eglMakeCurrent(this.egl.getDisplay(), encoderSurface, encoderSurface, this.egl.getContext())) {
            throw new IllegalArgumentException("eglMakeCurrent encoder failed");
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glViewport(0, 0, this.halfWidth, this.outHeight);
        h();
        int i = this.halfWidth;
        GLES20.glViewport(i, 0, i, this.outHeight);
        f();
        EGLExt.eglPresentationTimeANDROID(this.egl.getDisplay(), encoderSurface, ptsUs * 1000);
        if (!EGL14.eglSwapBuffers(this.egl.getDisplay(), encoderSurface)) {
            throw new IllegalArgumentException("eglSwapBuffers failed");
        }
        if (!EGL14.eglMakeCurrent(this.egl.getDisplay(), this.egl.getSurface(), this.egl.getSurface(), this.egl.getContext())) {
            throw new IllegalArgumentException("eglMakeCurrent pbuffer restore failed");
        }
    }

    public final long o() {
        qb3 qb3Var = this.rgMaskDecoder;
        if (qb3Var != null) {
            return qb3Var.getLastSamplePtsUs();
        }
        return -1L;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(@Nullable SurfaceTexture surfaceTexture) {
        if (Intrinsics.areEqual(surfaceTexture, this.sourceSlot.f())) {
            this.sourceSlot.i();
            return;
        }
        if (Intrinsics.areEqual(surfaceTexture, this.mattingSlot.f())) {
            this.mattingSlot.i();
        } else if (Intrinsics.areEqual(surfaceTexture, this.outlineSlot.f())) {
            this.outlineSlot.i();
        } else if (Intrinsics.areEqual(surfaceTexture, this.rgMaskSlot.f())) {
            this.rgMaskSlot.i();
        }
    }

    public final void p(int posHandle, int uvHandle) {
        GLES20.glDisableVertexAttribArray(posHandle);
        GLES20.glDisableVertexAttribArray(uvHandle);
    }
}
