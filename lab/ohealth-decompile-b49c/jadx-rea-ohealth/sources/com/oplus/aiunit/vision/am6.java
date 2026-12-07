package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/am6;", "", "<init>", "()V", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "OES_BLIT_VERTEX", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "OES_BLIT_FRAGMENT", "d", "getRIGHT_HALF_VERTEX", "RIGHT_HALF_VERTEX", "e", "getRIGHT_HALF_FRAGMENT", "RIGHT_HALF_FRAGMENT", "f", "getRIGHT_HALF_COPY_RG_FRAGMENT", "RIGHT_HALF_COPY_RG_FRAGMENT", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class am6 {

    @NotNull
    public static final am6 a = new am6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String OES_BLIT_VERTEX = "\n            attribute vec4 aPosition;\n            attribute vec4 aTexCoord;\n            varying vec2 vDisplayCoord;\n            void main() {\n                gl_Position = aPosition;\n                vDisplayCoord = aTexCoord.xy;\n            }\n        ";

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final String OES_BLIT_FRAGMENT;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final String RIGHT_HALF_VERTEX;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final String RIGHT_HALF_FRAGMENT;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final String RIGHT_HALF_COPY_RG_FRAGMENT;

    static {
        who whoVar = who.a;
        OES_BLIT_FRAGMENT = StringsKt.trimIndent("\n        #extension GL_OES_EGL_image_external : require\n        precision highp float;\n        uniform samplerExternalOES uTexture;\n        uniform mat4 uTexMatrix;\n        uniform vec2 uVisible;\n        uniform vec2 uPan;\n        uniform int uRotation;\n        varying vec2 vDisplayCoord;\n\n        " + whoVar.b() + "\n\n        void main() {\n            vec2 uv = computeSampleUv(vDisplayCoord, uVisible, uPan, uTexMatrix, uRotation);\n            gl_FragColor = texture2D(uTexture, uv);\n        }\n    ");
        RIGHT_HALF_VERTEX = "\n            attribute vec4 aPosition;\n            attribute vec4 aTexCoord;\n            varying vec2 vDisplayCoord;\n            void main() {\n                gl_Position = aPosition;\n                vDisplayCoord = aTexCoord.xy;\n            }\n        ";
        RIGHT_HALF_FRAGMENT = StringsKt.trimIndent("\n        #extension GL_OES_EGL_image_external : require\n        precision mediump float;\n        uniform samplerExternalOES uMattingTexture;\n        uniform samplerExternalOES uOutlineTexture;\n        uniform mat4 uMattingTexMatrix;\n        uniform mat4 uOutlineTexMatrix;\n        uniform int uMattingRotation;\n        uniform int uOutlineRotation;\n        uniform float uMattingEnabled;\n        uniform float uOutlineEnabled;\n        varying vec2 vDisplayCoord;\n\n        " + whoVar.b() + "\n\n        float maskLum(samplerExternalOES tex, vec2 displayCoord, mat4 texMatrix, int rotation) {\n            vec2 uv = computeSampleUv(\n                displayCoord, vec2(1.0, 1.0), vec2(0.0, 0.0), texMatrix, rotation\n            );\n            vec3 rgb = texture2D(tex, uv).rgb;\n            return max(max(rgb.r, rgb.g), rgb.b);\n        }\n\n        void main() {\n            float portrait = 0.0;\n            float outline = 0.0;\n            if (uMattingEnabled > 0.5) {\n                portrait = maskLum(uMattingTexture, vDisplayCoord, uMattingTexMatrix, uMattingRotation);\n            }\n            if (uOutlineEnabled > 0.5) {\n                outline = maskLum(uOutlineTexture, vDisplayCoord, uOutlineTexMatrix, uOutlineRotation);\n            }\n            gl_FragColor = vec4(portrait, outline, 0.0, 1.0);\n        }\n    ");
        RIGHT_HALF_COPY_RG_FRAGMENT = StringsKt.trimIndent("\n        #extension GL_OES_EGL_image_external : require\n        precision mediump float;\n        uniform samplerExternalOES uRgMaskTexture;\n        uniform mat4 uRgMaskTexMatrix;\n        uniform int uRgMaskRotation;\n        varying vec2 vDisplayCoord;\n\n        " + whoVar.b() + "\n\n        void main() {\n            vec2 uv = computeSampleUv(\n                vDisplayCoord, vec2(1.0, 1.0), vec2(0.0, 0.0), uRgMaskTexMatrix, uRgMaskRotation\n            );\n            vec3 rgb = texture2D(uRgMaskTexture, uv).rgb;\n            gl_FragColor = vec4(rgb.r, rgb.g, 0.0, 1.0);\n        }\n    ");
    }

    @NotNull
    public final String a() {
        return OES_BLIT_FRAGMENT;
    }

    @NotNull
    public final String b() {
        return OES_BLIT_VERTEX;
    }
}
