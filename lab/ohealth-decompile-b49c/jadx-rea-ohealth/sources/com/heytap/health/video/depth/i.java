package com.heytap.health.video.depth;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.opengl.GLES20;
import android.view.Surface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.depth.g;
import com.heytap.health.video.render.VideoOrientation;
import com.oplus.aiunit.vision.pl5;
import com.oplus.aiunit.vision.qb3;
import com.oplus.aiunit.vision.tho;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0005\b\u0000\u0018\u0000 R2\u00020\u0001:\u0001\u0015B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0017R\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0017R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0017R\u0014\u0010'\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0017R\u0014\u0010)\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0017R\u0014\u0010+\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0017R\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0017R\u0014\u0010/\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0017R\u0014\u00101\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\u0017R\u0016\u00103\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010\u0018R\u0016\u00105\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010\u0018R\u0014\u00107\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010\u0017R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010JR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/heytap/health/video/depth/i;", "", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "videoRotationDegrees", "", "maskThreshold", "maskSoftness", "<init>", "(Landroid/content/Context;Landroid/net/Uri;IFF)V", "", "timeUs", "outWidth", "outHeight", "Landroid/graphics/Bitmap;", "b", "(JII)Landroid/graphics/Bitmap;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "I", UserInfo.SEX_FEMALE, "c", "Lcom/heytap/health/video/depth/g$a;", "d", "Lcom/heytap/health/video/depth/g$a;", "egl", "e", "program", "f", "positionHandle", "g", "texCoordHandle", CmcdData.STREAMING_FORMAT_HLS, "textureHandle", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "texMatrixHandle", "j", "thresholdHandle", "k", "softnessHandle", CmcdData.STREAM_TYPE_LIVE, "rotationHandle", CmcdData.OBJECT_TYPE_MANIFEST, "verticalSplitHandle", "n", "contentTexelHandle", "o", "contentTexelX", TtmlNode.TAG_P, "contentTexelY", "q", "oesTexId", "Landroid/graphics/SurfaceTexture;", "r", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "Lcom/heytap/health/video/depth/g$b;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/video/depth/g$b;", "frameGate", "Landroid/view/Surface;", "t", "Landroid/view/Surface;", "decoderSurface", "Lcom/oplus/aiunit/vision/qb3;", "u", "Lcom/oplus/aiunit/vision/qb3;", "frameSource", "Ljava/nio/FloatBuffer;", "v", "Ljava/nio/FloatBuffer;", "vertexBuffer", "w", "texCoordBuffer", "", "x", "[F", "texMatrix", "y", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSplitPortraitOffscreenFrameDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplitPortraitOffscreenFrameDecoder.kt\ncom/heytap/health/video/depth/SplitPortraitOffscreenFrameDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,162:1\n1#2:163\n*E\n"})
/* loaded from: classes10.dex */
public final class i {

    /* renamed from: a, reason: from kotlin metadata */
    public final int videoRotationDegrees;

    /* renamed from: b, reason: from kotlin metadata */
    public final float maskThreshold;

    /* renamed from: c, reason: from kotlin metadata */
    public final float maskSoftness;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final g.a egl;

    /* renamed from: e, reason: from kotlin metadata */
    public final int program;

    /* renamed from: f, reason: from kotlin metadata */
    public final int positionHandle;

    /* renamed from: g, reason: from kotlin metadata */
    public final int texCoordHandle;

    /* renamed from: h, reason: from kotlin metadata */
    public final int textureHandle;

    /* renamed from: i, reason: from kotlin metadata */
    public final int texMatrixHandle;

    /* renamed from: j, reason: from kotlin metadata */
    public final int thresholdHandle;

    /* renamed from: k, reason: from kotlin metadata */
    public final int softnessHandle;

    /* renamed from: l, reason: from kotlin metadata */
    public final int rotationHandle;

    /* renamed from: m, reason: from kotlin metadata */
    public final int verticalSplitHandle;

    /* renamed from: n, reason: from kotlin metadata */
    public final int contentTexelHandle;

    /* renamed from: o, reason: from kotlin metadata */
    public float contentTexelX;

    /* renamed from: p, reason: from kotlin metadata */
    public float contentTexelY;

    /* renamed from: q, reason: from kotlin metadata */
    public final int oesTexId;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final SurfaceTexture surfaceTexture;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final g.b frameGate;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Surface decoderSurface;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final qb3 frameSource;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer vertexBuffer;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer texCoordBuffer;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final float[] texMatrix;

    public i(@NotNull Context context, @NotNull Uri uri, int i, float f, float f2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.videoRotationDegrees = i;
        this.maskThreshold = f;
        this.maskSoftness = f2;
        g.a aVar = new g.a();
        this.egl = aVar;
        this.texMatrix = new float[16];
        g.a.d(aVar, 1, 1, null, 4, null);
        g gVar = g.a;
        int iC = gVar.c("\n        attribute vec4 aPosition;\n        attribute vec4 aTexCoord;\n        varying vec2 vDisplayCoord;\n        void main() {\n            gl_Position = aPosition;\n            vDisplayCoord = aTexCoord.xy;\n        }\n    ", pl5.a.i());
        this.program = iC;
        this.positionHandle = GLES20.glGetAttribLocation(iC, "aPosition");
        this.texCoordHandle = GLES20.glGetAttribLocation(iC, "aTexCoord");
        this.textureHandle = GLES20.glGetUniformLocation(iC, "uTexture");
        this.texMatrixHandle = GLES20.glGetUniformLocation(iC, "uTexMatrix");
        this.thresholdHandle = GLES20.glGetUniformLocation(iC, "uThreshold");
        this.softnessHandle = GLES20.glGetUniformLocation(iC, "uSoftness");
        this.rotationHandle = GLES20.glGetUniformLocation(iC, "uRotation");
        this.verticalSplitHandle = GLES20.glGetUniformLocation(iC, "uVerticalSplit");
        this.contentTexelHandle = GLES20.glGetUniformLocation(iC, "uContentTexel");
        int iA = gVar.a();
        this.oesTexId = iA;
        SurfaceTexture surfaceTexture = new SurfaceTexture(iA);
        surfaceTexture.setDefaultBufferSize(720, 1280);
        this.surfaceTexture = surfaceTexture;
        this.frameGate = new g.b(surfaceTexture);
        Surface surface = new Surface(surfaceTexture);
        this.decoderSurface = surface;
        qb3 qb3Var = new qb3(surface, 0L, 240, 2, null);
        this.frameSource = qb3Var;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        qb3Var.i(applicationContext, uri);
        Pair<Integer, Integer> pairB = qb3Var.b();
        if (pairB != null) {
            Pair<Float, Float> pairG = VideoOrientation.a.g(pairB.getFirst().intValue(), pairB.getSecond().intValue(), i, i);
            this.contentTexelX = pairG.getFirst().floatValue();
            this.contentTexelY = pairG.getSecond().floatValue();
        }
        this.vertexBuffer = gVar.g(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.texCoordBuffer = gVar.g(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    public final void a() {
        this.frameSource.l();
        this.frameGate.e();
        try {
            Result.Companion companion = Result.INSTANCE;
            this.decoderSurface.release();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        try {
            this.surfaceTexture.release();
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        int i = this.oesTexId;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
        }
        int i2 = this.program;
        if (i2 != 0) {
            GLES20.glDeleteProgram(i2);
        }
        this.egl.f();
    }

    @Nullable
    public final Bitmap b(long timeUs, int outWidth, int outHeight) {
        if (outWidth <= 0 || outHeight <= 0 || !this.frameSource.g()) {
            return null;
        }
        long jH = this.frameSource.h(timeUs);
        if (!this.frameSource.d(timeUs)) {
            tho.e("SplitPortraitOffscreenDec", "fact render fail reason=decode exportUs=" + timeUs + " mappedUs=" + jH + " lastSamplePtsUs=" + this.frameSource.getLastSamplePtsUs());
            return null;
        }
        this.egl.b(outWidth, outHeight);
        this.egl.a();
        GLES20.glViewport(0, 0, outWidth, outHeight);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glUseProgram(this.program);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.oesTexId);
        GLES20.glUniform1i(this.textureHandle, 0);
        if (!g.b.d(this.frameGate, 0L, 1, null)) {
            tho.e("SplitPortraitOffscreenDec", "fact render fail reason=awaitUpdateTexImage exportUs=" + timeUs + " mappedUs=" + jH + " lastSamplePtsUs=" + this.frameSource.getLastSamplePtsUs());
            return null;
        }
        this.surfaceTexture.getTransformMatrix(this.texMatrix);
        GLES20.glUniformMatrix4fv(this.texMatrixHandle, 1, false, this.texMatrix, 0);
        GLES20.glUniform1f(this.thresholdHandle, this.maskThreshold);
        GLES20.glUniform1f(this.softnessHandle, this.maskSoftness);
        GLES20.glUniform1i(this.rotationHandle, this.videoRotationDegrees);
        int i = this.verticalSplitHandle;
        if (i >= 0) {
            GLES20.glUniform1i(i, 0);
        }
        int i2 = this.contentTexelHandle;
        if (i2 >= 0) {
            GLES20.glUniform2f(i2, this.contentTexelX, this.contentTexelY);
        }
        g gVar = g.a;
        gVar.f(this.program, this.positionHandle, this.texCoordHandle, this.vertexBuffer, this.texCoordBuffer);
        return gVar.h(outWidth, outHeight);
    }
}
