package com.heytap.health.video.internal.export.gl;

import android.opengl.GLES20;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.work.Data;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.internal.export.gl.ExportCascadedBoxDownsample;
import com.oplus.aiunit.vision.na7;
import com.oplus.aiunit.vision.ql5;
import com.oplus.aiunit.vision.tho;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0000\u0018\u0000 B2\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J)\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0003JW\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0003R\u0016\u0010'\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010&R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010&R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010+R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010&R\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010&R\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u00101\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010&R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010&R\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010&R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010&R\u0016\u00109\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010&R\u0016\u0010;\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010&R\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010&R\u0016\u0010?\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010&R\u0016\u0010A\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010&¨\u0006C"}, d2 = {"Lcom/heytap/health/video/internal/export/gl/a;", "", "<init>", "()V", "", "e", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "Lkotlin/Pair;", "d", "(II)Lkotlin/Pair;", "composeTexId", "composeWidth", "composeHeight", "outWidth", "outHeight", "b", "(IIIII)I", "g", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "program", "sourceTexId", "srcWidth", "srcHeight", "destFboId", "destWidth", "destHeight", "", "nearest", "setTexelSize", "c", "(IIIIIIIZZ)V", "useA", "f", "(ZII)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_HLS, "I", "box2xProgram", "bicubicProgram", "overlayBlitProgram", "Ljava/nio/FloatBuffer;", "Ljava/nio/FloatBuffer;", "vertexBuffer", "encoderBlitUvBuffer", "stageTexA", "stageFboA", "stageTexB", "stageFboB", "j", "stageWA", "k", "stageHA", CmcdData.STREAM_TYPE_LIVE, "stageWB", CmcdData.OBJECT_TYPE_MANIFEST, "stageHB", "n", "finalTexId", "o", "finalFboId", TtmlNode.TAG_P, "finalW", "q", "finalH", "r", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportCascadedDownsampleRunner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportCascadedDownsampleRunner.kt\ncom/heytap/health/video/internal/export/gl/ExportCascadedDownsampleRunner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,357:1\n1#2:358\n*E\n"})
/* loaded from: classes10.dex */
public final class a {

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public int box2xProgram;

    /* renamed from: b, reason: from kotlin metadata */
    public int bicubicProgram;

    /* renamed from: c, reason: from kotlin metadata */
    public int overlayBlitProgram;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer vertexBuffer;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer encoderBlitUvBuffer;

    /* renamed from: f, reason: from kotlin metadata */
    public int stageTexA;

    /* renamed from: g, reason: from kotlin metadata */
    public int stageFboA;

    /* renamed from: h, reason: from kotlin metadata */
    public int stageTexB;

    /* renamed from: i, reason: from kotlin metadata */
    public int stageFboB;

    /* renamed from: j, reason: from kotlin metadata */
    public int stageWA;

    /* renamed from: k, reason: from kotlin metadata */
    public int stageHA;

    /* renamed from: l, reason: from kotlin metadata */
    public int stageWB;

    /* renamed from: m, reason: from kotlin metadata */
    public int stageHB;

    /* renamed from: n, reason: from kotlin metadata */
    public int finalTexId;

    /* renamed from: o, reason: from kotlin metadata */
    public int finalFboId;

    /* renamed from: p, reason: from kotlin metadata */
    public int finalW;

    /* renamed from: q, reason: from kotlin metadata */
    public int finalH;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/video/internal/export/gl/a$a;", "", "<init>", "()V", "", "renderW", "renderH", "outW", "outH", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IIII)V", "", "TAG", "Ljava/lang/String;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.internal.export.gl.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(int renderW, int renderH, int outW, int outH) {
            if (renderW > outW || renderH > outH) {
                tho.d("ExportCascadedDownsampleRunner", "previewGl supersample compose=" + renderW + "x" + renderH + " final=" + outW + "x" + outH + " downsample=cascadedBox2x");
            }
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExportCascadedBoxDownsample.Kind.values().length];
            try {
                iArr[ExportCascadedBoxDownsample.Kind.BOX_HALF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportCascadedBoxDownsample.Kind.BICUBIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportCascadedBoxDownsample.Kind.BILINEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public a() {
        na7 na7Var = na7.a;
        this.vertexBuffer = na7Var.c(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.encoderBlitUvBuffer = na7Var.c(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
    }

    public final void a() {
        this.stageTexA = 0;
        this.stageFboA = 0;
        this.stageTexB = 0;
        this.stageFboB = 0;
        this.stageWA = 0;
        this.stageHA = 0;
        this.stageWB = 0;
        this.stageHB = 0;
        this.finalTexId = 0;
        this.finalFboId = 0;
        this.finalW = 0;
        this.finalH = 0;
        this.box2xProgram = 0;
        this.bicubicProgram = 0;
        this.overlayBlitProgram = 0;
    }

    public final int b(int composeTexId, int composeWidth, int composeHeight, int outWidth, int outHeight) {
        int i;
        int i2;
        int i3;
        int i4;
        a aVar = this;
        aVar.e();
        int iIntValue = aVar.d(outWidth, outHeight).component1().intValue();
        List<ExportCascadedBoxDownsample.Pass> listC = ExportCascadedBoxDownsample.a.c(composeWidth, composeHeight, outWidth, outHeight);
        if (listC.isEmpty()) {
            return 0;
        }
        int i5 = composeTexId;
        int destWidth = composeWidth;
        int destHeight = composeHeight;
        int i6 = 0;
        boolean z = true;
        for (ExportCascadedBoxDownsample.Pass pass : listC) {
            int i7 = i6 + 1;
            boolean z2 = i6 == CollectionsKt.getLastIndex(listC);
            if (z2) {
                i3 = aVar.finalTexId;
                i4 = iIntValue;
            } else {
                aVar.f(z, pass.getDestWidth(), pass.getDestHeight());
                if (z) {
                    i = aVar.stageFboA;
                    i2 = aVar.stageTexA;
                } else {
                    i = aVar.stageFboB;
                    i2 = aVar.stageTexB;
                }
                i3 = i2;
                i4 = i;
            }
            int i8 = b.$EnumSwitchMapping$0[pass.getKind().ordinal()];
            if (i8 == 1) {
                aVar.c(aVar.box2xProgram, i5, destWidth, destHeight, i4, pass.getDestWidth(), pass.getDestHeight(), true, true);
            } else if (i8 == 2) {
                aVar.c(aVar.bicubicProgram, i5, destWidth, destHeight, i4, pass.getDestWidth(), pass.getDestHeight(), true, true);
            } else {
                if (i8 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar.c(aVar.overlayBlitProgram, i5, destWidth, destHeight, i4, pass.getDestWidth(), pass.getDestHeight(), false, false);
            }
            if (z2) {
                aVar = this;
                i6 = i7;
            } else {
                destWidth = pass.getDestWidth();
                destHeight = pass.getDestHeight();
                z = !z;
                aVar = this;
                i6 = i7;
                i5 = i3;
            }
        }
        return iIntValue;
    }

    public final void c(int program, int sourceTexId, int srcWidth, int srcHeight, int destFboId, int destWidth, int destHeight, boolean nearest, boolean setTexelSize) {
        if (program == 0) {
            throw new IllegalArgumentException("downsample program not linked");
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(destWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(destHeight, 1);
        GLES20.glBindFramebuffer(36160, destFboId);
        GLES20.glViewport(0, 0, iCoerceAtLeast, iCoerceAtLeast2);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glUseProgram(program);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(program, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(program, "aTexCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(program, "uTexture");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(program, "uTexelSize");
        int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(program, "uAlpha");
        int iGlGetUniformLocation4 = GLES20.glGetUniformLocation(program, "uStraightSource");
        int iGlGetUniformLocation5 = GLES20.glGetUniformLocation(program, "uOpaqueInsideSlotMask");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, sourceTexId);
        int i = nearest ? 9728 : 9729;
        GLES20.glTexParameteri(3553, 10241, i);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, i);
        GLES20.glUniform1i(iGlGetUniformLocation, 0);
        if (iGlGetUniformLocation3 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation3, 1.0f);
        }
        if (iGlGetUniformLocation4 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation4, 0.0f);
        }
        if (iGlGetUniformLocation5 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation5, 0.0f);
        }
        if (setTexelSize && iGlGetUniformLocation2 >= 0) {
            GLES20.glUniform2f(iGlGetUniformLocation2, 1.0f / RangesKt.coerceAtLeast(srcWidth, 1), 1.0f / RangesKt.coerceAtLeast(srcHeight, 1));
        }
        this.vertexBuffer.position(0);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 0, (Buffer) this.vertexBuffer);
        this.encoderBlitUvBuffer.position(0);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 0, (Buffer) this.encoderBlitUvBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glTexParameteri(3553, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    @NotNull
    public final Pair<Integer, Integer> d(int width, int height) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(width, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(height, 1);
        if (this.finalTexId != 0 && this.finalW == iCoerceAtLeast && this.finalH == iCoerceAtLeast2) {
            return TuplesKt.to(Integer.valueOf(this.finalFboId), Integer.valueOf(this.finalTexId));
        }
        h();
        na7 na7Var = na7.a;
        int iG = na7Var.g(iCoerceAtLeast, iCoerceAtLeast2);
        this.finalTexId = iG;
        int iD = na7Var.d(iG);
        this.finalFboId = iD;
        this.finalW = iCoerceAtLeast;
        this.finalH = iCoerceAtLeast2;
        return TuplesKt.to(Integer.valueOf(iD), Integer.valueOf(this.finalTexId));
    }

    public final void e() {
        int i = this.box2xProgram;
        if (i == 0 || this.bicubicProgram == 0 || this.overlayBlitProgram == 0) {
            if (i == 0) {
                this.box2xProgram = na7.a.e("\n            attribute vec2 aPosition;\n            attribute vec2 aTexCoord;\n            varying vec2 vTexCoord;\n            void main() {\n        gl_Position = vec4(aPosition, 0.0, 1.0);\n        vTexCoord = aTexCoord;\n            }\n        ", "\n            precision mediump float;\n            uniform sampler2D uTexture;\n            uniform vec2 uTexelSize;\n            varying vec2 vTexCoord;\n            vec4 premulTap(vec2 uv) {\n                return texture2D(uTexture, uv);\n            }\n            void main() {\n                vec2 t = uTexelSize * 0.5;\n                vec4 c =\n                    premulTap(vTexCoord + vec2(-t.x, -t.y)) +\n                    premulTap(vTexCoord + vec2( t.x, -t.y)) +\n                    premulTap(vTexCoord + vec2(-t.x,  t.y)) +\n                    premulTap(vTexCoord + vec2( t.x,  t.y));\n                gl_FragColor = c * 0.25;\n            }\n        ", "previewExportBox2x");
            }
            if (this.bicubicProgram == 0) {
                this.bicubicProgram = na7.a.e("\n            attribute vec2 aPosition;\n            attribute vec2 aTexCoord;\n            varying vec2 vTexCoord;\n            void main() {\n        gl_Position = vec4(aPosition, 0.0, 1.0);\n        vTexCoord = aTexCoord;\n            }\n        ", "\n            #ifdef GL_FRAGMENT_PRECISION_HIGH\n            precision highp float;\n            #else\n            precision mediump float;\n            #endif\n            uniform sampler2D uTexture;\n            uniform vec2 uTexelSize;\n            varying vec2 vTexCoord;\n\n            float crWeight(float x) {\n                float ax = abs(x);\n                float ax2 = ax * ax;\n                float ax3 = ax2 * ax;\n                float w1 = 1.5 * ax3 - 2.5 * ax2 + 1.0;\n                float w2 = -0.5 * ax3 + 2.5 * ax2 - 4.0 * ax + 2.0;\n                float s1 = step(ax, 1.0);\n                float s2 = step(ax, 2.0) * (1.0 - s1);\n                return w1 * s1 + w2 * s2;\n            }\n\n            vec4 tapPremul(vec2 basePx, float ix, float iy) {\n                vec2 uv = (basePx + vec2(ix, iy) + 0.5) * uTexelSize;\n                return texture2D(uTexture, uv);\n            }\n\n            void main() {\n                vec2 pixel = vTexCoord / uTexelSize - 0.5;\n                vec2 base = floor(pixel);\n                vec2 f = pixel - base;\n                float wx0 = crWeight(f.x + 1.0);\n                float wx1 = crWeight(f.x);\n                float wx2 = crWeight(f.x - 1.0);\n                float wx3 = crWeight(f.x - 2.0);\n                float wy0 = crWeight(f.y + 1.0);\n                float wy1 = crWeight(f.y);\n                float wy2 = crWeight(f.y - 1.0);\n                float wy3 = crWeight(f.y - 2.0);\n                vec4 c =\n                    tapPremul(base, -1.0, -1.0) * (wx0 * wy0) +\n                    tapPremul(base,  0.0, -1.0) * (wx1 * wy0) +\n                    tapPremul(base,  1.0, -1.0) * (wx2 * wy0) +\n                    tapPremul(base,  2.0, -1.0) * (wx3 * wy0) +\n                    tapPremul(base, -1.0,  0.0) * (wx0 * wy1) +\n                    tapPremul(base,  0.0,  0.0) * (wx1 * wy1) +\n                    tapPremul(base,  1.0,  0.0) * (wx2 * wy1) +\n                    tapPremul(base,  2.0,  0.0) * (wx3 * wy1) +\n                    tapPremul(base, -1.0,  1.0) * (wx0 * wy2) +\n                    tapPremul(base,  0.0,  1.0) * (wx1 * wy2) +\n                    tapPremul(base,  1.0,  1.0) * (wx2 * wy2) +\n                    tapPremul(base,  2.0,  1.0) * (wx3 * wy2) +\n                    tapPremul(base, -1.0,  2.0) * (wx0 * wy3) +\n                    tapPremul(base,  0.0,  2.0) * (wx1 * wy3) +\n                    tapPremul(base,  1.0,  2.0) * (wx2 * wy3) +\n                    tapPremul(base,  2.0,  2.0) * (wx3 * wy3);\n                float wsum = (wx0 + wx1 + wx2 + wx3) * (wy0 + wy1 + wy2 + wy3);\n                vec4 avg = c / max(wsum, 0.0001);\n                // Catmull-Rom 负瓣可使 alpha/RGB 越界；钳制后仍是预乘。\n                float a = clamp(avg.a, 0.0, 1.0);\n                vec3 rgb = clamp(avg.rgb, 0.0, 1.0);\n                gl_FragColor = vec4(rgb, a);\n            }\n        ", "previewExportBicubic");
            }
            if (this.overlayBlitProgram == 0) {
                this.overlayBlitProgram = na7.a.e("\n            attribute vec2 aPosition;\n            attribute vec2 aTexCoord;\n            varying vec2 vTexCoord;\n            void main() {\n        gl_Position = vec4(aPosition, 0.0, 1.0);\n        vTexCoord = aTexCoord;\n            }\n        ", ql5.a.h(), "previewExportBlit");
            }
        }
    }

    public final void f(boolean useA, int width, int height) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(width, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(height, 1);
        if (useA) {
            int i = this.stageTexA;
            if (i == 0) {
                na7 na7Var = na7.a;
                int iG = na7Var.g(iCoerceAtLeast, iCoerceAtLeast2);
                this.stageTexA = iG;
                this.stageFboA = na7Var.d(iG);
                this.stageWA = iCoerceAtLeast;
                this.stageHA = iCoerceAtLeast2;
                return;
            }
            if (this.stageWA == iCoerceAtLeast && this.stageHA == iCoerceAtLeast2) {
                return;
            }
            na7.a.i(i, iCoerceAtLeast, iCoerceAtLeast2);
            GLES20.glBindFramebuffer(36160, this.stageFboA);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.stageTexA, 0);
            GLES20.glBindFramebuffer(36160, 0);
            this.stageWA = iCoerceAtLeast;
            this.stageHA = iCoerceAtLeast2;
            return;
        }
        int i2 = this.stageTexB;
        if (i2 == 0) {
            na7 na7Var2 = na7.a;
            int iG2 = na7Var2.g(iCoerceAtLeast, iCoerceAtLeast2);
            this.stageTexB = iG2;
            this.stageFboB = na7Var2.d(iG2);
            this.stageWB = iCoerceAtLeast;
            this.stageHB = iCoerceAtLeast2;
            return;
        }
        if (this.stageWB == iCoerceAtLeast && this.stageHB == iCoerceAtLeast2) {
            return;
        }
        na7.a.i(i2, iCoerceAtLeast, iCoerceAtLeast2);
        GLES20.glBindFramebuffer(36160, this.stageFboB);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.stageTexB, 0);
        GLES20.glBindFramebuffer(36160, 0);
        this.stageWB = iCoerceAtLeast;
        this.stageHB = iCoerceAtLeast2;
    }

    public final void g() {
        i();
        h();
        int i = this.box2xProgram;
        if (i != 0) {
            GLES20.glDeleteProgram(i);
            this.box2xProgram = 0;
        }
        int i2 = this.bicubicProgram;
        if (i2 != 0) {
            GLES20.glDeleteProgram(i2);
            this.bicubicProgram = 0;
        }
        int i3 = this.overlayBlitProgram;
        if (i3 != 0) {
            GLES20.glDeleteProgram(i3);
            this.overlayBlitProgram = 0;
        }
    }

    public final void h() {
        int i = this.finalTexId;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            GLES20.glDeleteFramebuffers(1, new int[]{this.finalFboId}, 0);
            this.finalTexId = 0;
            this.finalFboId = 0;
            this.finalW = 0;
            this.finalH = 0;
        }
    }

    public final void i() {
        int i = this.stageTexA;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            GLES20.glDeleteFramebuffers(1, new int[]{this.stageFboA}, 0);
            this.stageTexA = 0;
            this.stageFboA = 0;
            this.stageWA = 0;
            this.stageHA = 0;
        }
        int i2 = this.stageTexB;
        if (i2 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            GLES20.glDeleteFramebuffers(1, new int[]{this.stageFboB}, 0);
            this.stageTexB = 0;
            this.stageFboB = 0;
            this.stageWB = 0;
            this.stageHB = 0;
        }
    }
}
