package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u001d\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0016\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0018\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u001a\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0011\u0010\u001c\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000fR\u0011\u0010\u001e\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000fR\u0011\u0010 \u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000fR\u0011\u0010\"\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b!\u0010\u000fR\u0011\u0010$\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b#\u0010\u000fR\u0011\u0010&\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b%\u0010\u000fR\u0011\u0010(\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b'\u0010\u000f¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/ob7;", "", "<init>", "()V", "", "source", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", "b", "c", "", "isPortrait", "q", "(Ljava/lang/String;Z)Ljava/lang/String;", TtmlNode.TAG_P, "()Ljava/lang/String;", "VERTEX_SHADER", "d", "BG_FRAGMENT_SHADER", CmcdData.OBJECT_TYPE_MANIFEST, "PORTRAIT_FRAGMENT_SHADER", CmcdData.STREAMING_FORMAT_HLS, "NORMAL_FRAGMENT_SHADER", "j", "OES_RAW_COPY_FRAGMENT_SHADER", "e", "BG_SDR_FRAGMENT_SHADER", "n", "PORTRAIT_SDR_FRAGMENT_SHADER", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "NORMAL_SDR_FRAGMENT_SHADER", CmcdData.STREAM_TYPE_LIVE, "OVERLAY_BLIT_VERTEX_SHADER", "k", "OVERLAY_BLIT_FRAGMENT_SHADER", "g", "BOX_2X_DOWNSAMPLE_FRAGMENT_SHADER", "f", "BICUBIC_DOWNSAMPLE_FRAGMENT_SHADER", "o", "PRESENTATION_SHAPE_BLIT_FRAGMENT_SHADER", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ob7 {

    @NotNull
    public static final ob7 a = new ob7();

    @NotNull
    public final String a(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return ql5.a.a(source);
    }

    @NotNull
    public final String b(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return ql5.a.b(source);
    }

    @NotNull
    public final String c(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return ql5.a.c(source);
    }

    @NotNull
    public final String d() {
        return ql5.a.d();
    }

    @NotNull
    public final String e() {
        return ql5.a.e();
    }

    @NotNull
    public final String f() {
        return "\n            #ifdef GL_FRAGMENT_PRECISION_HIGH\n            precision highp float;\n            #else\n            precision mediump float;\n            #endif\n            uniform sampler2D uTexture;\n            uniform vec2 uTexelSize;\n            varying vec2 vTexCoord;\n\n            float crWeight(float x) {\n                float ax = abs(x);\n                float ax2 = ax * ax;\n                float ax3 = ax2 * ax;\n                float w1 = 1.5 * ax3 - 2.5 * ax2 + 1.0;\n                float w2 = -0.5 * ax3 + 2.5 * ax2 - 4.0 * ax + 2.0;\n                float s1 = step(ax, 1.0);\n                float s2 = step(ax, 2.0) * (1.0 - s1);\n                return w1 * s1 + w2 * s2;\n            }\n\n            vec4 tapPremul(vec2 basePx, float ix, float iy) {\n                vec2 uv = (basePx + vec2(ix, iy) + 0.5) * uTexelSize;\n                return texture2D(uTexture, uv);\n            }\n\n            void main() {\n                vec2 pixel = vTexCoord / uTexelSize - 0.5;\n                vec2 base = floor(pixel);\n                vec2 f = pixel - base;\n                float wx0 = crWeight(f.x + 1.0);\n                float wx1 = crWeight(f.x);\n                float wx2 = crWeight(f.x - 1.0);\n                float wx3 = crWeight(f.x - 2.0);\n                float wy0 = crWeight(f.y + 1.0);\n                float wy1 = crWeight(f.y);\n                float wy2 = crWeight(f.y - 1.0);\n                float wy3 = crWeight(f.y - 2.0);\n                vec4 c =\n                    tapPremul(base, -1.0, -1.0) * (wx0 * wy0) +\n                    tapPremul(base,  0.0, -1.0) * (wx1 * wy0) +\n                    tapPremul(base,  1.0, -1.0) * (wx2 * wy0) +\n                    tapPremul(base,  2.0, -1.0) * (wx3 * wy0) +\n                    tapPremul(base, -1.0,  0.0) * (wx0 * wy1) +\n                    tapPremul(base,  0.0,  0.0) * (wx1 * wy1) +\n                    tapPremul(base,  1.0,  0.0) * (wx2 * wy1) +\n                    tapPremul(base,  2.0,  0.0) * (wx3 * wy1) +\n                    tapPremul(base, -1.0,  1.0) * (wx0 * wy2) +\n                    tapPremul(base,  0.0,  1.0) * (wx1 * wy2) +\n                    tapPremul(base,  1.0,  1.0) * (wx2 * wy2) +\n                    tapPremul(base,  2.0,  1.0) * (wx3 * wy2) +\n                    tapPremul(base, -1.0,  2.0) * (wx0 * wy3) +\n                    tapPremul(base,  0.0,  2.0) * (wx1 * wy3) +\n                    tapPremul(base,  1.0,  2.0) * (wx2 * wy3) +\n                    tapPremul(base,  2.0,  2.0) * (wx3 * wy3);\n                float wsum = (wx0 + wx1 + wx2 + wx3) * (wy0 + wy1 + wy2 + wy3);\n                vec4 avg = c / max(wsum, 0.0001);\n                // Catmull-Rom 负瓣可使 alpha/RGB 越界；钳制后仍是预乘。\n                float a = clamp(avg.a, 0.0, 1.0);\n                vec3 rgb = clamp(avg.rgb, 0.0, 1.0);\n                gl_FragColor = vec4(rgb, a);\n            }\n        ";
    }

    @NotNull
    public final String g() {
        return "\n            precision mediump float;\n            uniform sampler2D uTexture;\n            uniform vec2 uTexelSize;\n            varying vec2 vTexCoord;\n            vec4 premulTap(vec2 uv) {\n                return texture2D(uTexture, uv);\n            }\n            void main() {\n                vec2 t = uTexelSize * 0.5;\n                vec4 c =\n                    premulTap(vTexCoord + vec2(-t.x, -t.y)) +\n                    premulTap(vTexCoord + vec2( t.x, -t.y)) +\n                    premulTap(vTexCoord + vec2(-t.x,  t.y)) +\n                    premulTap(vTexCoord + vec2( t.x,  t.y));\n                gl_FragColor = c * 0.25;\n            }\n        ";
    }

    @NotNull
    public final String h() {
        return ql5.a.f();
    }

    @NotNull
    public final String i() {
        return ql5.a.g();
    }

    @NotNull
    public final String j() {
        return "\n            #extension GL_OES_EGL_image_external : require\n            precision mediump float;\n            uniform samplerExternalOES uTexture;\n            uniform mat4 uTexMatrix;\n            varying vec2 vDisplayCoord;\n            void main() {\n        vec2 uv = (uTexMatrix * vec4(vDisplayCoord, 0.0, 1.0)).xy;\n        gl_FragColor = texture2D(uTexture, uv);\n            }\n        ";
    }

    @NotNull
    public final String k() {
        return ql5.a.h();
    }

    @NotNull
    public final String l() {
        return "\n            attribute vec2 aPosition;\n            attribute vec2 aTexCoord;\n            varying vec2 vTexCoord;\n            void main() {\n        gl_Position = vec4(aPosition, 0.0, 1.0);\n        vTexCoord = aTexCoord;\n            }\n        ";
    }

    @NotNull
    public final String m() {
        return ql5.a.i();
    }

    @NotNull
    public final String n() {
        return ql5.a.j();
    }

    @NotNull
    public final String o() {
        return ql5.a.k();
    }

    @NotNull
    public final String p() {
        return "\n            attribute vec4 aPosition;\n            attribute vec2 aTexCoord;\n            varying vec2 vDisplayCoord;\n            void main() {\n        gl_Position = aPosition;\n        vDisplayCoord = aTexCoord.xy;\n            }\n        ";
    }

    @NotNull
    public final String q(@NotNull String source, boolean isPortrait) {
        Intrinsics.checkNotNullParameter(source, "source");
        return ql5.a.n(source, isPortrait);
    }
}
