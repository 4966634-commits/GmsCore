package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u001e\b\u0000\u0018\u0000 b2\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\tJ\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010!\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0016\u0010#\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0016\u0010%\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u0016\u0010'\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001cR\u0016\u0010(\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0016\u0010*\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u001cR\u0016\u0010,\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010\u001cR\u0016\u0010.\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\u001cR\u0016\u00100\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010\u001cR\u0016\u00102\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\u001cR\u0016\u00104\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\u001cR\u0016\u00105\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0016\u00107\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010\u001cR\u0016\u00109\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010\u001cR\u0016\u0010;\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010\u001cR\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\"\u0010D\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\b\"\u0010B\"\u0004\bC\u0010\rR\"\u0010J\u001a\u00020E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\b&\u0010H\"\u0004\b:\u0010IR\"\u0010L\u001a\u00020E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010G\u001a\u0004\b$\u0010H\"\u0004\b8\u0010IR\"\u0010N\u001a\u00020E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010G\u001a\u0004\b\u001e\u0010H\"\u0004\b1\u0010IR\"\u0010P\u001a\u00020E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010G\u001a\u0004\b \u0010H\"\u0004\b3\u0010IR\"\u0010U\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010\u001c\u001a\u0004\bR\u0010S\"\u0004\b6\u0010TR\"\u0010X\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010\u001c\u001a\u0004\bW\u0010S\"\u0004\b)\u0010TR\"\u0010[\u001a\u00020E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010G\u001a\u0004\bZ\u0010H\"\u0004\b/\u0010IR\"\u0010^\u001a\u00020E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010G\u001a\u0004\b]\u0010H\"\u0004\b-\u0010IR\"\u0010a\u001a\u00020E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010G\u001a\u0004\b`\u0010H\"\u0004\b+\u0010I¨\u0006c"}, d2 = {"Lcom/oplus/aiunit/vision/qq8;", "", "Ljava/nio/FloatBuffer;", "vertexBuffer", "texCoordBuffer", "<init>", "(Ljava/nio/FloatBuffer;Ljava/nio/FloatBuffer;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "Lcom/oplus/aiunit/vision/hpe;", "spec", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/hpe;)V", "", "oesTextureId", "", "texMatrix", "viewportWidth", "viewportHeight", "b", "(I[FII)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "position", "texCoord", "c", "(II)V", "Ljava/nio/FloatBuffer;", "I", "toneMapProgram", "d", "tonePositionHandle", "e", "toneTexCoordHandle", "f", "toneTextureHandle", "g", "toneTexMatrixHandle", CmcdData.STREAMING_FORMAT_HLS, "toneVisibleHandle", "tonePanHandle", "j", "toneRotationHandle", "k", "toneColorTransferHandle", CmcdData.STREAM_TYPE_LIVE, "toneMinDisplayLuminanceHandle", CmcdData.OBJECT_TYPE_MANIFEST, "toneMaxDisplayLuminanceHandle", "n", "toneHdrPeakLuminanceHandle", "o", "toneExposureGainHandle", "toneShapeModeHandle", "q", "toneCornerRadiusHandle", "r", "toneViewSizeHandle", CmcdData.STREAMING_FORMAT_SS, "toneShapeMaskHandle", "Lcom/oplus/aiunit/vision/dwe;", "t", "Lcom/oplus/aiunit/vision/dwe;", "shapeMaskGpu", "u", "Lcom/oplus/aiunit/vision/hpe;", "()Lcom/oplus/aiunit/vision/hpe;", "setPresentationShapeSpec", "presentationShapeSpec", "", "v", UserInfo.SEX_FEMALE, "()F", "(F)V", "visibleWidth", "w", "visibleHeight", "x", "panX", "y", "panY", "z", "getRotationDegrees", "()I", "(I)V", "rotationDegrees", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getColorTransfer", "colorTransfer", "B", "getMinDisplayLuminance", "minDisplayLuminance", "C", "getMaxDisplayLuminance", "maxDisplayLuminance", "D", "getHdrPeakLuminance", "hdrPeakLuminance", ExifInterface.LONGITUDE_EAST, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class qq8 {

    /* renamed from: A, reason: from kotlin metadata */
    public int colorTransfer;

    /* renamed from: B, reason: from kotlin metadata */
    public float minDisplayLuminance;

    /* renamed from: C, reason: from kotlin metadata */
    public float maxDisplayLuminance;

    /* renamed from: D, reason: from kotlin metadata */
    public float hdrPeakLuminance;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer vertexBuffer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer texCoordBuffer;

    /* renamed from: c, reason: from kotlin metadata */
    public int toneMapProgram;

    /* renamed from: d, reason: from kotlin metadata */
    public int tonePositionHandle;

    /* renamed from: e, reason: from kotlin metadata */
    public int toneTexCoordHandle;

    /* renamed from: f, reason: from kotlin metadata */
    public int toneTextureHandle;

    /* renamed from: g, reason: from kotlin metadata */
    public int toneTexMatrixHandle;

    /* renamed from: h, reason: from kotlin metadata */
    public int toneVisibleHandle;

    /* renamed from: i, reason: from kotlin metadata */
    public int tonePanHandle;

    /* renamed from: j, reason: from kotlin metadata */
    public int toneRotationHandle;

    /* renamed from: k, reason: from kotlin metadata */
    public int toneColorTransferHandle;

    /* renamed from: l, reason: from kotlin metadata */
    public int toneMinDisplayLuminanceHandle;

    /* renamed from: m, reason: from kotlin metadata */
    public int toneMaxDisplayLuminanceHandle;

    /* renamed from: n, reason: from kotlin metadata */
    public int toneHdrPeakLuminanceHandle;

    /* renamed from: o, reason: from kotlin metadata */
    public int toneExposureGainHandle;

    /* renamed from: p, reason: from kotlin metadata */
    public int toneShapeModeHandle;

    /* renamed from: q, reason: from kotlin metadata */
    public int toneCornerRadiusHandle;

    /* renamed from: r, reason: from kotlin metadata */
    public int toneViewSizeHandle;

    /* renamed from: s, reason: from kotlin metadata */
    public int toneShapeMaskHandle;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final dwe shapeMaskGpu;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public PlayerPresentationShapeSpec presentationShapeSpec;

    /* renamed from: v, reason: from kotlin metadata */
    public float visibleWidth;

    /* renamed from: w, reason: from kotlin metadata */
    public float visibleHeight;

    /* renamed from: x, reason: from kotlin metadata */
    public float panX;

    /* renamed from: y, reason: from kotlin metadata */
    public float panY;

    /* renamed from: z, reason: from kotlin metadata */
    public int rotationDegrees;

    public qq8(@NotNull FloatBuffer vertexBuffer, @NotNull FloatBuffer texCoordBuffer) {
        Intrinsics.checkNotNullParameter(vertexBuffer, "vertexBuffer");
        Intrinsics.checkNotNullParameter(texCoordBuffer, "texCoordBuffer");
        this.vertexBuffer = vertexBuffer;
        this.texCoordBuffer = texCoordBuffer;
        this.shapeMaskGpu = new dwe();
        this.presentationShapeSpec = new PlayerPresentationShapeSpec(null, 0.0f, 3, null);
        this.visibleWidth = 1.0f;
        this.visibleHeight = 1.0f;
        this.colorTransfer = 3;
        this.minDisplayLuminance = 0.05f;
        this.maxDisplayLuminance = 1000.0f;
        this.hdrPeakLuminance = 1000.0f;
    }

    public final void a() {
        this.shapeMaskGpu.d();
        int i = this.toneMapProgram;
        if (i != 0) {
            GLES20.glDeleteProgram(i);
            this.toneMapProgram = 0;
        }
    }

    public final void b(int oesTextureId, @NotNull float[] texMatrix, int viewportWidth, int viewportHeight) {
        Intrinsics.checkNotNullParameter(texMatrix, "texMatrix");
        if (this.toneMapProgram == 0) {
            return;
        }
        GLES20.glViewport(0, 0, viewportWidth, viewportHeight);
        GLES20.glUseProgram(this.toneMapProgram);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, oesTextureId);
        GLES20.glUniform1i(this.toneTextureHandle, 0);
        GLES20.glUniformMatrix4fv(this.toneTexMatrixHandle, 1, false, texMatrix, 0);
        GLES20.glUniform2f(this.toneVisibleHandle, this.visibleWidth, this.visibleHeight);
        GLES20.glUniform2f(this.tonePanHandle, this.panX, this.panY);
        GLES20.glUniform1i(this.toneRotationHandle, this.rotationDegrees);
        GLES20.glUniform1i(this.toneColorTransferHandle, this.colorTransfer);
        GLES20.glUniform1f(this.toneMinDisplayLuminanceHandle, this.minDisplayLuminance);
        GLES20.glUniform1f(this.toneMaxDisplayLuminanceHandle, this.maxDisplayLuminance);
        GLES20.glUniform1f(this.toneHdrPeakLuminanceHandle, this.hdrPeakLuminance);
        int i = this.toneExposureGainHandle;
        if (i >= 0) {
            GLES20.glUniform1f(i, 1.0f);
        }
        int i2 = this.toneShapeModeHandle;
        if (i2 >= 0) {
            GLES20.glUniform1i(i2, cwe.a.a(this.presentationShapeSpec.getShape()));
        }
        int i3 = this.toneCornerRadiusHandle;
        if (i3 >= 0) {
            GLES20.glUniform1f(i3, RangesKt.coerceAtLeast(this.presentationShapeSpec.getCornerRadiusPx(), 0.0f));
        }
        int i4 = this.toneViewSizeHandle;
        if (i4 >= 0) {
            GLES20.glUniform2f(i4, viewportWidth, viewportHeight);
        }
        this.shapeMaskGpu.a(this.presentationShapeSpec.getShape(), viewportWidth, viewportHeight, this.presentationShapeSpec.getCornerRadiusPx(), false, 33985, this.toneShapeMaskHandle);
        GLES20.glActiveTexture(33984);
        c(this.tonePositionHandle, this.toneTexCoordHandle);
        GLES20.glBindTexture(36197, 0);
    }

    public final void c(int position, int texCoord) {
        this.vertexBuffer.position(0);
        GLES20.glEnableVertexAttribArray(position);
        GLES20.glVertexAttribPointer(position, 2, 5126, false, 0, (Buffer) this.vertexBuffer);
        this.texCoordBuffer.position(0);
        GLES20.glEnableVertexAttribArray(texCoord);
        GLES20.glVertexAttribPointer(texCoord, 2, 5126, false, 0, (Buffer) this.texCoordBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(position);
        GLES20.glDisableVertexAttribArray(texCoord);
    }

    /* renamed from: d, reason: from getter */
    public final float getPanX() {
        return this.panX;
    }

    /* renamed from: e, reason: from getter */
    public final float getPanY() {
        return this.panY;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final PlayerPresentationShapeSpec getPresentationShapeSpec() {
        return this.presentationShapeSpec;
    }

    /* renamed from: g, reason: from getter */
    public final float getVisibleHeight() {
        return this.visibleHeight;
    }

    /* renamed from: h, reason: from getter */
    public final float getVisibleWidth() {
        return this.visibleWidth;
    }

    public final void i() {
        int iB = eq8.a.b("#version 300 es\n        precision highp float;\n        in vec4 aPosition;\n        in vec4 aTexCoord;\n        out vec2 vDisplayCoord;\n        void main() {\n            gl_Position = aPosition;\n            vDisplayCoord = aTexCoord.xy;\n        }\n    ", sq8.a.d());
        this.toneMapProgram = iB;
        if (iB == 0) {
            tho.b("HdrSdrToneMapPass", "tone-map program compile/link failed (TONEMAP_FRAGMENT_SHADER_300)");
            return;
        }
        this.tonePositionHandle = GLES20.glGetAttribLocation(iB, "aPosition");
        this.toneTexCoordHandle = GLES20.glGetAttribLocation(this.toneMapProgram, "aTexCoord");
        this.toneTextureHandle = GLES20.glGetUniformLocation(this.toneMapProgram, "uTexture");
        this.toneTexMatrixHandle = GLES20.glGetUniformLocation(this.toneMapProgram, "uTexMatrix");
        this.toneVisibleHandle = GLES20.glGetUniformLocation(this.toneMapProgram, "uVisible");
        this.tonePanHandle = GLES20.glGetUniformLocation(this.toneMapProgram, "uPan");
        this.toneRotationHandle = GLES20.glGetUniformLocation(this.toneMapProgram, "uRotation");
        this.toneColorTransferHandle = GLES20.glGetUniformLocation(this.toneMapProgram, "uColorTransfer");
        this.toneMinDisplayLuminanceHandle = GLES20.glGetUniformLocation(this.toneMapProgram, "uMinDisplayLuminance");
        this.toneMaxDisplayLuminanceHandle = GLES20.glGetUniformLocation(this.toneMapProgram, "uMaxDisplayLuminance");
        this.toneHdrPeakLuminanceHandle = GLES20.glGetUniformLocation(this.toneMapProgram, "uHdrPeakLuminance");
        this.toneExposureGainHandle = GLES20.glGetUniformLocation(this.toneMapProgram, "uExposureGain");
        this.toneShapeModeHandle = GLES20.glGetUniformLocation(this.toneMapProgram, "uShapeMode");
        this.toneCornerRadiusHandle = GLES20.glGetUniformLocation(this.toneMapProgram, "uCornerRadiusPx");
        this.toneViewSizeHandle = GLES20.glGetUniformLocation(this.toneMapProgram, "uViewSize");
        this.toneShapeMaskHandle = GLES20.glGetUniformLocation(this.toneMapProgram, "uShapeMask");
    }

    public final void j(int i) {
        this.colorTransfer = i;
    }

    public final void k(float f) {
        this.hdrPeakLuminance = f;
    }

    public final void l(float f) {
        this.maxDisplayLuminance = f;
    }

    public final void m(float f) {
        this.minDisplayLuminance = f;
    }

    public final void n(float f) {
        this.panX = f;
    }

    public final void o(float f) {
        this.panY = f;
    }

    public final void p(@NotNull PlayerPresentationShapeSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.presentationShapeSpec = spec;
    }

    public final void q(int i) {
        this.rotationDegrees = i;
    }

    public final void r(float f) {
        this.visibleHeight = f;
    }

    public final void s(float f) {
        this.visibleWidth = f;
    }
}
