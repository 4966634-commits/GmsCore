package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001a\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0007J\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0007J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0007J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u0017\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013R\u001a\u0010 \u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u001f\u0010\u0011\u001a\u0004\b\u001f\u0010\u0013R\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b!\u0010\u0013¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/ql5;", "", "<init>", "()V", "", "source", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_MANIFEST, "", "isPortrait", "n", "(Ljava/lang/String;Z)Ljava/lang/String;", "b", "c", "o", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/String;", "d", "()Ljava/lang/String;", "BG_FRAGMENT_SHADER", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "PORTRAIT_FRAGMENT_SHADER", "f", "NORMAL_FRAGMENT_SHADER", "e", "BG_SDR_FRAGMENT_SHADER", "j", "PORTRAIT_SDR_FRAGMENT_SHADER", "g", "NORMAL_SDR_FRAGMENT_SHADER", CmcdData.STREAMING_FORMAT_HLS, "OVERLAY_BLIT_FRAGMENT_SHADER", "k", "PRESENTATION_SHAPE_BLIT_FRAGMENT_SHADER", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ql5 {

    @NotNull
    public static final ql5 a = new ql5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String BG_FRAGMENT_SHADER;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final String PORTRAIT_FRAGMENT_SHADER;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final String NORMAL_FRAGMENT_SHADER;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final String BG_SDR_FRAGMENT_SHADER;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final String PORTRAIT_SDR_FRAGMENT_SHADER;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final String NORMAL_SDR_FRAGMENT_SHADER;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final String OVERLAY_BLIT_FRAGMENT_SHADER;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final String PRESENTATION_SHAPE_BLIT_FRAGMENT_SHADER;

    static {
        who whoVar = who.a;
        BG_FRAGMENT_SHADER = "\n            #extension GL_OES_EGL_image_external : require\n            precision mediump float;\n            uniform samplerExternalOES uTexture;\n            uniform mat4 uTexMatrix;\n            uniform vec2 uVisible;\n            uniform vec2 uPan;\n            uniform int uRotation;\n            uniform float uSplitHalfMode;\n            varying vec2 vDisplayCoord;\n            " + whoVar.b() + "\n            void main() {\n        " + whoVar.c() + "\n        vec2 sampleUv = computeSampleUv(vDisplayCoord, uVisible, uPan, uTexMatrix, uRotation);\n        float uCoord = (uSplitHalfMode > 0.5) ? (sampleUv.x * 0.5) : sampleUv.x;\n        vec2 uv = vec2(uCoord, sampleUv.y);\n        gl_FragColor = texture2D(uTexture, uv);\n            }\n        ";
        PORTRAIT_FRAGMENT_SHADER = "\n            #extension GL_OES_EGL_image_external : require\n            precision mediump float;\n            uniform samplerExternalOES uTexture;\n            uniform mat4 uTexMatrix;\n            uniform vec2 uVisible;\n            uniform vec2 uPan;\n            uniform int uRotation;\n            varying vec2 vDisplayCoord;\n            " + whoVar.b() + "\n            void main() {\n        " + whoVar.c() + "\n        vec2 baseUv = computeSampleUv(vDisplayCoord, uVisible, uPan, uTexMatrix, uRotation);\n        vec2 colorUv = vec2(baseUv.x * 0.5, baseUv.y);\n        vec2 maskUv = vec2(0.5 + baseUv.x * 0.5, baseUv.y);\n        vec3 color = texture2D(uTexture, colorUv).rgb;\n        float alpha = texture2D(uTexture, maskUv).r;\n        gl_FragColor = vec4(color, alpha);\n            }\n        ";
        NORMAL_FRAGMENT_SHADER = "\n            #extension GL_OES_EGL_image_external : require\n            precision mediump float;\n            uniform samplerExternalOES uTexture;\n            uniform mat4 uTexMatrix;\n            uniform vec2 uVisible;\n            uniform vec2 uPan;\n            uniform int uRotation;\n            varying vec2 vDisplayCoord;\n            " + whoVar.b() + "\n            void main() {\n        " + whoVar.c() + "\n        vec2 sampleUv = computeSampleUv(vDisplayCoord, uVisible, uPan, uTexMatrix, uRotation);\n        gl_FragColor = texture2D(uTexture, sampleUv);\n            }\n        ";
        BG_SDR_FRAGMENT_SHADER = "\n            #extension GL_OES_EGL_image_external : require\n            precision highp float;\n            uniform samplerExternalOES uTexture;\n            uniform mat4 uTexMatrix;\n            uniform vec2 uVisible;\n            uniform vec2 uPan;\n            uniform int uRotation;\n            uniform float uSplitHalfMode;\n            uniform int uColorTransfer;\n            varying vec2 vDisplayCoord;\n            " + whoVar.b() + "\n            const int COLOR_TRANSFER_SDR = 3;\n            const int COLOR_TRANSFER_ST2084 = 6;\n            const int COLOR_TRANSFER_HLG = 7;\n            const float HDR_REFERENCE_WHITE = 203.0;\n            const float PQ_MAX_LUMINANCE = 10000.0;\n            const float HLG_MAX_LUMINANCE = 1000.0;\n            const mat3 BT2020_TO_BT709 = mat3(\n        1.660491, -0.12455047, -0.01815076,\n        -0.58764114, 1.1328999, -0.1005789,\n        -0.07284986, -0.00834942, 1.11872966\n            );\n            float pqEotf(float c) {\n        c = clamp(c, 0.0, 1.0);\n        float m1 = 0.1593017578125;\n        float m2 = 78.84375;\n        float c1 = 0.8359375;\n        float c2 = 18.8515625;\n        float c3 = 18.6875;\n        float p = pow(c, 1.0 / m2);\n        return pow(max((p - c1) / (c2 - c3 * p), 0.0), 1.0 / m1);\n            }\n            vec3 hlgInverseOetf(vec3 x) {\n        vec3 low = x * x / 3.0;\n        vec3 high = (exp((x - 0.55991073) / 0.17883277) + 0.28466892) / 12.0;\n        return mix(low, high, step(vec3(0.5), x));\n            }\n            vec3 hlgDisplayEotf(vec3 x) {\n        vec3 coeff = vec3(0.262700, 0.677998, 0.059302);\n        float lw = max(1000.0, 500.0);\n        float gamma = 1.2 + 0.42 * log(lw / 1000.0) / log(10.0);\n        float beta = sqrt(3.0 * pow(0.005, 1.0 / gamma));\n        vec3 blackLift = max(vec3(0.0), (1.0 - beta) * x + beta);\n        vec3 inv = hlgInverseOetf(blackLift);\n        float Y = dot(coeff, inv);\n        return inv * pow(max(Y, 1e-6), gamma - 1.0);\n            }\n            float hable(float x) {\n        float A = 0.15;\n        float B = 0.50;\n        float C = 0.10;\n        float D = 0.20;\n        float E = 0.02;\n        float F = 0.30;\n        return ((x * (A * x + C * B) + D * E) / (x * (A * x + B) + D * F)) - E / F;\n            }\n            vec3 bt709Oetf(vec3 x) {\n        vec3 cut = vec3(0.018053968510807);\n        vec3 linear = x * 4.5;\n        vec3 nonlinear = 1.09929682680944 * pow(max(x, vec3(0.0)), vec3(0.45)) - 0.09929682680944;\n        return mix(linear, nonlinear, step(cut, x));\n            }\n            vec3 applyChromaCorrection(vec3 linear, int transfer) {\n        float peak = transfer == COLOR_TRANSFER_ST2084 ? PQ_MAX_LUMINANCE : HLG_MAX_LUMINANCE;\n        vec3 coeff = vec3(0.262700, 0.677998, 0.059302);\n        vec3 absColor = linear * peak;\n        float Y = dot(coeff, absColor);\n        if (Y > HDR_REFERENCE_WHITE) {\n            float sat = max(1.0 - 0.05 * (Y - HDR_REFERENCE_WHITE) / max(peak - HDR_REFERENCE_WHITE, 1.0), 0.0);\n            vec3 neutral = vec3(Y);\n            absColor = mix(neutral, absColor, sat);\n        }\n        return absColor / peak;\n            }\n            vec3 toSdr(vec3 color) {\n        if (uColorTransfer == COLOR_TRANSFER_SDR) {\n            return color;\n        }\n        vec3 linear = color;\n        if (uColorTransfer == COLOR_TRANSFER_ST2084) {\n            linear = vec3(pqEotf(color.r), pqEotf(color.g), pqEotf(color.b));\n        } else if (uColorTransfer == COLOR_TRANSFER_HLG) {\n            linear = hlgDisplayEotf(color);\n        }\n        if (uColorTransfer != COLOR_TRANSFER_SDR) {\n            linear = applyChromaCorrection(linear, uColorTransfer);\n        }\n        float peak = uColorTransfer == COLOR_TRANSFER_ST2084\n            ? (PQ_MAX_LUMINANCE / HDR_REFERENCE_WHITE)\n            : (HLG_MAX_LUMINANCE / HDR_REFERENCE_WHITE);\n        float sigOrig = max(max(linear.r, linear.g), linear.b);\n        float sig = hable(sigOrig) / hable(peak);\n        linear = linear * sig / max(sigOrig, 1e-6);\n        vec3 bt709 = clamp(BT2020_TO_BT709 * linear, 0.0, 1.0);\n        return bt709Oetf(bt709);\n            }\n            void main() {\n        " + whoVar.c() + "\n        vec2 sampleUv = computeSampleUv(vDisplayCoord, uVisible, uPan, uTexMatrix, uRotation);\n        float uCoord = (uSplitHalfMode > 0.5) ? (sampleUv.x * 0.5) : sampleUv.x;\n        vec2 uv = vec2(uCoord, sampleUv.y);\n        vec3 color = texture2D(uTexture, uv).rgb;\n        gl_FragColor = vec4(toSdr(color), 1.0);\n            }\n        ";
        String strB = whoVar.b();
        pl5 pl5Var = pl5.a;
        PORTRAIT_SDR_FRAGMENT_SHADER = "\n            #extension GL_OES_EGL_image_external : require\n            precision highp float;\n            uniform samplerExternalOES uTexture;\n            uniform mat4 uTexMatrix;\n            uniform vec2 uVisible;\n            uniform vec2 uPan;\n            uniform int uRotation;\n            uniform int uColorTransfer;\n            uniform float uThreshold;\n            uniform float uSoftness;\n            uniform vec2 uContentTexel;\n            varying vec2 vDisplayCoord;\n            " + strB + "\n            " + pl5Var.b() + "\n            " + pl5Var.k() + "\n            const int COLOR_TRANSFER_SDR = 3;\n            const int COLOR_TRANSFER_ST2084 = 6;\n            const int COLOR_TRANSFER_HLG = 7;\n            const float HDR_REFERENCE_WHITE = 203.0;\n            const float PQ_MAX_LUMINANCE = 10000.0;\n            const float HLG_MAX_LUMINANCE = 1000.0;\n            const mat3 BT2020_TO_BT709 = mat3(\n        1.660491, -0.12455047, -0.01815076,\n        -0.58764114, 1.1328999, -0.1005789,\n        -0.07284986, -0.00834942, 1.11872966\n            );\n            float pqEotf(float c) {\n        c = clamp(c, 0.0, 1.0);\n        float m1 = 0.1593017578125;\n        float m2 = 78.84375;\n        float c1 = 0.8359375;\n        float c2 = 18.8515625;\n        float c3 = 18.6875;\n        float p = pow(c, 1.0 / m2);\n        return pow(max((p - c1) / (c2 - c3 * p), 0.0), 1.0 / m1);\n            }\n            vec3 hlgInverseOetf(vec3 x) {\n        vec3 low = x * x / 3.0;\n        vec3 high = (exp((x - 0.55991073) / 0.17883277) + 0.28466892) / 12.0;\n        return mix(low, high, step(vec3(0.5), x));\n            }\n            vec3 hlgDisplayEotf(vec3 x) {\n        vec3 coeff = vec3(0.262700, 0.677998, 0.059302);\n        float lw = max(1000.0, 500.0);\n        float gamma = 1.2 + 0.42 * log(lw / 1000.0) / log(10.0);\n        float beta = sqrt(3.0 * pow(0.005, 1.0 / gamma));\n        vec3 blackLift = max(vec3(0.0), (1.0 - beta) * x + beta);\n        vec3 inv = hlgInverseOetf(blackLift);\n        float Y = dot(coeff, inv);\n        return inv * pow(max(Y, 1e-6), gamma - 1.0);\n            }\n            float hable(float x) {\n        float A = 0.15;\n        float B = 0.50;\n        float C = 0.10;\n        float D = 0.20;\n        float E = 0.02;\n        float F = 0.30;\n        return ((x * (A * x + C * B) + D * E) / (x * (A * x + B) + D * F)) - E / F;\n            }\n            vec3 bt709Oetf(vec3 x) {\n        vec3 cut = vec3(0.018053968510807);\n        vec3 linear = x * 4.5;\n        vec3 nonlinear = 1.09929682680944 * pow(max(x, vec3(0.0)), vec3(0.45)) - 0.09929682680944;\n        return mix(linear, nonlinear, step(cut, x));\n            }\n            vec3 applyChromaCorrection(vec3 linear, int transfer) {\n        float peak = transfer == COLOR_TRANSFER_ST2084 ? PQ_MAX_LUMINANCE : HLG_MAX_LUMINANCE;\n        vec3 coeff = vec3(0.262700, 0.677998, 0.059302);\n        vec3 absColor = linear * peak;\n        float Y = dot(coeff, absColor);\n        if (Y > HDR_REFERENCE_WHITE) {\n            float sat = max(1.0 - 0.05 * (Y - HDR_REFERENCE_WHITE) / max(peak - HDR_REFERENCE_WHITE, 1.0), 0.0);\n            vec3 neutral = vec3(Y);\n            absColor = mix(neutral, absColor, sat);\n        }\n        return absColor / peak;\n            }\n            vec3 toSdr(vec3 color) {\n        if (uColorTransfer == COLOR_TRANSFER_SDR) {\n            return color;\n        }\n        vec3 linear = color;\n        if (uColorTransfer == COLOR_TRANSFER_ST2084) {\n            linear = vec3(pqEotf(color.r), pqEotf(color.g), pqEotf(color.b));\n        } else if (uColorTransfer == COLOR_TRANSFER_HLG) {\n            linear = hlgDisplayEotf(color);\n        }\n        if (uColorTransfer != COLOR_TRANSFER_SDR) {\n            linear = applyChromaCorrection(linear, uColorTransfer);\n        }\n        float peak = uColorTransfer == COLOR_TRANSFER_ST2084\n            ? (PQ_MAX_LUMINANCE / HDR_REFERENCE_WHITE)\n            : (HLG_MAX_LUMINANCE / HDR_REFERENCE_WHITE);\n        float sigOrig = max(max(linear.r, linear.g), linear.b);\n        float sig = hable(sigOrig) / hable(peak);\n        linear = linear * sig / max(sigOrig, 1e-6);\n        vec3 bt709 = clamp(BT2020_TO_BT709 * linear, 0.0, 1.0);\n        return bt709Oetf(bt709);\n            }\n            void main() {\n        vec2 duDv = computeContentDuDv(vDisplayCoord, uVisible, uPan);\n        float inContent = isContentDuDvInBounds(duDv) ? 1.0 : 0.0;\n        vec2 baseUv = computeSampleUv(vDisplayCoord, uVisible, uPan, uTexMatrix, uRotation);\n        vec2 colorUv = vec2(baseUv.x * 0.5, baseUv.y);\n        vec2 maskUv = vec2(0.5 + baseUv.x * 0.5, baseUv.y);\n        vec3 color = texture2D(uTexture, colorUv).rgb;\n        float maskValue = texture2D(uTexture, maskUv).r;\n        float alpha = smoothstep(\n            uThreshold - uSoftness,\n            uThreshold + uSoftness,\n            maskValue\n        );\n        if (inContent > 0.5) {\n            vec4 filled = applyPortraitEdgeFill(duDv, color, alpha);\n            color = filled.rgb;\n            alpha = filled.a;\n        }\n        if (inContent < 0.5) discard;\n        // 预乘写出。叠到已有内容时混合必须是 GL_ONE。\n        gl_FragColor = vec4(toSdr(color) * alpha, alpha);\n            }\n        ";
        NORMAL_SDR_FRAGMENT_SHADER = "\n            #extension GL_OES_EGL_image_external : require\n            precision highp float;\n            uniform samplerExternalOES uTexture;\n            uniform mat4 uTexMatrix;\n            uniform vec2 uVisible;\n            uniform vec2 uPan;\n            uniform int uRotation;\n            uniform int uColorTransfer;\n            varying vec2 vDisplayCoord;\n            " + whoVar.b() + "\n            const int COLOR_TRANSFER_SDR = 3;\n            const int COLOR_TRANSFER_ST2084 = 6;\n            const int COLOR_TRANSFER_HLG = 7;\n            const float HDR_REFERENCE_WHITE = 203.0;\n            const float PQ_MAX_LUMINANCE = 10000.0;\n            const float HLG_MAX_LUMINANCE = 1000.0;\n            const mat3 BT2020_TO_BT709 = mat3(\n        1.660491, -0.12455047, -0.01815076,\n        -0.58764114, 1.1328999, -0.1005789,\n        -0.07284986, -0.00834942, 1.11872966\n            );\n            float pqEotf(float c) {\n        c = clamp(c, 0.0, 1.0);\n        float m1 = 0.1593017578125;\n        float m2 = 78.84375;\n        float c1 = 0.8359375;\n        float c2 = 18.8515625;\n        float c3 = 18.6875;\n        float p = pow(c, 1.0 / m2);\n        return pow(max((p - c1) / (c2 - c3 * p), 0.0), 1.0 / m1);\n            }\n            vec3 hlgInverseOetf(vec3 x) {\n        vec3 low = x * x / 3.0;\n        vec3 high = (exp((x - 0.55991073) / 0.17883277) + 0.28466892) / 12.0;\n        return mix(low, high, step(vec3(0.5), x));\n            }\n            vec3 hlgDisplayEotf(vec3 x) {\n        vec3 coeff = vec3(0.262700, 0.677998, 0.059302);\n        float lw = max(1000.0, 500.0);\n        float gamma = 1.2 + 0.42 * log(lw / 1000.0) / log(10.0);\n        float beta = sqrt(3.0 * pow(0.005, 1.0 / gamma));\n        vec3 blackLift = max(vec3(0.0), (1.0 - beta) * x + beta);\n        vec3 inv = hlgInverseOetf(blackLift);\n        float Y = dot(coeff, inv);\n        return inv * pow(max(Y, 1e-6), gamma - 1.0);\n            }\n            float hable(float x) {\n        float A = 0.15;\n        float B = 0.50;\n        float C = 0.10;\n        float D = 0.20;\n        float E = 0.02;\n        float F = 0.30;\n        return ((x * (A * x + C * B) + D * E) / (x * (A * x + B) + D * F)) - E / F;\n            }\n            vec3 bt709Oetf(vec3 x) {\n        vec3 cut = vec3(0.018053968510807);\n        vec3 linear = x * 4.5;\n        vec3 nonlinear = 1.09929682680944 * pow(max(x, vec3(0.0)), vec3(0.45)) - 0.09929682680944;\n        return mix(linear, nonlinear, step(cut, x));\n            }\n            vec3 applyChromaCorrection(vec3 linear, int transfer) {\n        float peak = transfer == COLOR_TRANSFER_ST2084 ? PQ_MAX_LUMINANCE : HLG_MAX_LUMINANCE;\n        vec3 coeff = vec3(0.262700, 0.677998, 0.059302);\n        vec3 absColor = linear * peak;\n        float Y = dot(coeff, absColor);\n        if (Y > HDR_REFERENCE_WHITE) {\n            float sat = max(1.0 - 0.05 * (Y - HDR_REFERENCE_WHITE) / max(peak - HDR_REFERENCE_WHITE, 1.0), 0.0);\n            vec3 neutral = vec3(Y);\n            absColor = mix(neutral, absColor, sat);\n        }\n        return absColor / peak;\n            }\n            vec3 toSdr(vec3 color) {\n        if (uColorTransfer == COLOR_TRANSFER_SDR) {\n            return color;\n        }\n        vec3 linear = color;\n        if (uColorTransfer == COLOR_TRANSFER_ST2084) {\n            linear = vec3(pqEotf(color.r), pqEotf(color.g), pqEotf(color.b));\n        } else if (uColorTransfer == COLOR_TRANSFER_HLG) {\n            linear = hlgDisplayEotf(color);\n        }\n        if (uColorTransfer != COLOR_TRANSFER_SDR) {\n            linear = applyChromaCorrection(linear, uColorTransfer);\n        }\n        float peak = uColorTransfer == COLOR_TRANSFER_ST2084\n            ? (PQ_MAX_LUMINANCE / HDR_REFERENCE_WHITE)\n            : (HLG_MAX_LUMINANCE / HDR_REFERENCE_WHITE);\n        float sigOrig = max(max(linear.r, linear.g), linear.b);\n        float sig = hable(sigOrig) / hable(peak);\n        linear = linear * sig / max(sigOrig, 1e-6);\n        vec3 bt709 = clamp(BT2020_TO_BT709 * linear, 0.0, 1.0);\n        return bt709Oetf(bt709);\n            }\n            void main() {\n        " + whoVar.c() + "\n        vec2 sampleUv = computeSampleUv(vDisplayCoord, uVisible, uPan, uTexMatrix, uRotation);\n        vec3 color = texture2D(uTexture, sampleUv).rgb;\n        gl_FragColor = vec4(toSdr(color), 1.0);\n            }\n        ";
        OVERLAY_BLIT_FRAGMENT_SHADER = "\n            precision mediump float;\n            uniform sampler2D uTexture;\n            uniform float uAlpha;\n            uniform float uStraightSource;\n            uniform float uOpaqueInsideSlotMask;\n            varying vec2 vTexCoord;\n            void main() {\n        vec4 c = texture2D(uTexture, vTexCoord);\n        if (uOpaqueInsideSlotMask > 0.5 && c.a >= 0.004) {\n            c.a = 1.0;\n        }\n        if (uStraightSource > 0.5) {\n            c.rgb *= c.a;\n        }\n        gl_FragColor = vec4(c.rgb * uAlpha, c.a * uAlpha);\n            }\n        ";
        PRESENTATION_SHAPE_BLIT_FRAGMENT_SHADER = "    precision mediump float;\n    uniform sampler2D uTexture;\n    varying vec2 vTexCoord;\n    \nuniform int uShapeMode;\nuniform float uCornerRadiusPx;\nuniform vec2 uViewSize;\nuniform sampler2D uShapeMask;\n\n    \nfloat presentationShapeAlpha() {\n    if (uShapeMode == 0) {\n        return 1.0;\n    }\n    // CIRCLE(2) 与 CORNER_PATH(3) 均采样 uShapeMask（CIRCLE 绑内接圆蒙版，对齐 FUNCTIONS_AT）。\n    if (uShapeMode == 2 || uShapeMode == 3) {\n        vec2 viewSize = max(uViewSize, vec2(1.0));\n        vec2 maskUv = vec2(\n            gl_FragCoord.x / viewSize.x,\n            (viewSize.y - gl_FragCoord.y) / viewSize.y\n        );\n        return texture2D(uShapeMask, clamp(maskUv, 0.0, 1.0)).a;\n    }\n    return 1.0;\n}\n\n    void main() {\n        float shapeAlpha = presentationShapeAlpha();\n        if (shapeAlpha <= 0.001) {\n            discard;\n        }\n        vec4 color = texture2D(uTexture, vTexCoord);\n        float outA = color.a * shapeAlpha;\n        gl_FragColor = vec4(color.rgb * shapeAlpha, outA);\n    }";
    }

    @NotNull
    public final String a(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return StringsKt.replace$default(StringsKt.replace$default(m(source), "uniform float uSlotMaskMode;", "uniform float uSlotMaskMode;\nuniform float uGreenCutout;\nuniform vec3 uCutoutColor;", false, 4, (Object) null), "void main() {", "    void main() {\nif (uGreenCutout > 0.5) {\n    vec4 outColor = vec4(uCutoutColor, 1.0);\n    if (uSlotMaskMode > 0.5) {\n        float m = slotMaskInside(vDisplayCoord);\n        outColor.a *= m;\n        if (outColor.a < 0.004) discard;\n    }\n    outColor.rgb *= outColor.a;\n    gl_FragColor = outColor;\n    return;\n}", false, 4, (Object) null);
    }

    @NotNull
    public final String b(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return o(l(source));
    }

    @NotNull
    public final String c(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return m(o(l(source)));
    }

    @NotNull
    public final String d() {
        return BG_FRAGMENT_SHADER;
    }

    @NotNull
    public final String e() {
        return BG_SDR_FRAGMENT_SHADER;
    }

    @NotNull
    public final String f() {
        return NORMAL_FRAGMENT_SHADER;
    }

    @NotNull
    public final String g() {
        return NORMAL_SDR_FRAGMENT_SHADER;
    }

    @NotNull
    public final String h() {
        return OVERLAY_BLIT_FRAGMENT_SHADER;
    }

    @NotNull
    public final String i() {
        return PORTRAIT_FRAGMENT_SHADER;
    }

    @NotNull
    public final String j() {
        return PORTRAIT_SDR_FRAGMENT_SHADER;
    }

    @NotNull
    public final String k() {
        return PRESENTATION_SHAPE_BLIT_FRAGMENT_SHADER;
    }

    public final String l(String source) {
        if (!StringsKt.contains$default((CharSequence) source, (CharSequence) "sOutlineDc", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) source, (CharSequence) "vec2 computeSampleUv(", false, 2, (Object) null)) {
            source = i4c.a.f(source);
        }
        return !StringsKt.contains$default((CharSequence) source, (CharSequence) "uOutlineColor", false, 2, (Object) null) ? new Regex("uniform float uSplitHalfMode;").replaceFirst(source, "uniform float uSplitHalfMode;\nuniform float uThreshold;\nuniform float uSoftness;\nuniform vec2 uMorphRadiusDisplay;\nuniform float uMorphSign;\nuniform vec4 uOutlineColor;") : source;
    }

    @NotNull
    public final String m(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return StringsKt.replace$default(StringsKt.replace$default(source, "varying vec2 vDisplayCoord;", "varying vec2 vDisplayCoord;\n\n            uniform sampler2D uSlotMask;\n            uniform sampler2D uSlotFgMask;\n            uniform float uSlotMaskMode;\n            uniform float uSlotFgMaskMode;\n            float slotMaskAlphaFrom(sampler2D maskTex, vec2 coord) {\n        vec4 um = texture2D(maskTex, coord);\n        return max(max(um.r, um.g), um.b) * um.a;\n            }\n            float slotMaskInside(vec2 coord) {\n                float bgM = slotMaskAlphaFrom(uSlotMask, coord);\n                float inside = bgM;\n                if (uSlotFgMaskMode > 0.5) {\n                    float fgM = slotMaskAlphaFrom(uSlotFgMask, coord);\n                    inside = min(bgM, fgM);\n                }\n                return inside;\n            }\n            ", false, 4, (Object) null), "gl_FragColor = vec4(toSdr(color), 1.0);", "vec4 outColor = vec4(toSdr(color), 1.0);\nif (uSlotMaskMode > 0.5) {\n    float slotM = slotMaskInside(vDisplayCoord);\n    outColor.a *= slotM;\n    if (outColor.a < 0.004) discard;\n}\noutColor.rgb *= outColor.a;\ngl_FragColor = outColor;", false, 4, (Object) null);
    }

    @NotNull
    public final String n(@NotNull String source, boolean isPortrait) {
        Intrinsics.checkNotNullParameter(source, "source");
        String strReplace$default = StringsKt.replace$default(source, "varying vec2 vDisplayCoord;", "varying vec2 vDisplayCoord;\n\n            uniform sampler2D uSlotMask;\n            uniform float uSlotMaskMode;\n            float slotMaskAlpha(vec2 coord) {\n        vec4 um = texture2D(uSlotMask, coord);\n        return max(max(um.r, um.g), um.b) * um.a;\n            }\n            ", false, 4, (Object) null);
        return isPortrait ? StringsKt.replace$default(strReplace$default, "gl_FragColor = vec4(toSdr(color) * alpha, alpha);", "vec4 outColor = vec4(toSdr(color), alpha);\nif (uSlotMaskMode > 0.5) {\n    float slotM = slotMaskAlpha(vDisplayCoord);\n    outColor.a *= slotM;\n    if (outColor.a < 0.004) discard;\n}\noutColor.rgb *= outColor.a;\ngl_FragColor = outColor;", false, 4, (Object) null) : StringsKt.replace$default(strReplace$default, "gl_FragColor = vec4(toSdr(color), 1.0);", "vec4 outColor = vec4(toSdr(color), 1.0);\nif (uSlotMaskMode > 0.5) {\n    float slotM = slotMaskAlpha(vDisplayCoord);\n    outColor.a *= slotM;\n    if (outColor.a < 0.004) discard;\n}\noutColor.rgb *= outColor.a;\ngl_FragColor = outColor;", false, 4, (Object) null);
    }

    public final String o(String source) {
        if (StringsKt.contains$default((CharSequence) source, (CharSequence) "leftUv = vec2(sampleUv.x * 0.5", false, 2, (Object) null)) {
            return source;
        }
        String strC = who.a.c();
        i4c i4cVar = i4c.a;
        String strTrimIndent = StringsKt.trimIndent("\n        " + strC + "\n        vec2 sampleUv = computeSampleUv(vDisplayCoord, uVisible, uPan, uTexMatrix, uRotation);\n        vec2 leftUv = vec2(sampleUv.x * 0.5, sampleUv.y);\n        vec3 color = texture2D(uTexture, leftUv).rgb;\n        " + i4cVar.m("vDisplayCoord", "color") + "\n        ");
        String strReplace = new Regex("vec2 sampleUv = computeSampleUv\\(vDisplayCoord, uVisible, uPan, uTexMatrix, uRotation\\);\\s*vec3 color = texture2D\\(uTexture, sampleUv\\)\\.rgb;").replace(source, strTrimIndent);
        if (!Intrinsics.areEqual(strReplace, source)) {
            return strReplace;
        }
        String strReplace2 = new Regex("vec2 sampleUv = computeSampleUv\\(vDisplayCoord, uVisible, uPan, uTexMatrix, uRotation\\);\\s*float uCoord = \\(uSplitHalfMode > 0\\.5\\) \\? \\(sampleUv\\.x \\* 0\\.5\\) : sampleUv\\.x;\\s*vec2 uv = vec2\\(uCoord, sampleUv\\.y\\);\\s*vec3 color = texture2D\\(uTexture, uv\\)\\.rgb;").replace(source, strTrimIndent);
        if (!Intrinsics.areEqual(strReplace2, source)) {
            return strReplace2;
        }
        return new Regex("float uCoord = \\(uSplitHalfMode > 0\\.5\\) \\? \\(sampleUv\\.x \\* 0\\.5\\) : sampleUv\\.x;\\s*vec2 uv = vec2\\(uCoord, sampleUv\\.y\\);\\s*vec3 color = texture2D\\(uTexture, uv\\)\\.rgb;").replace(source, StringsKt.trimIndent("\n        vec2 leftUv = vec2(sampleUv.x * 0.5, sampleUv.y);\n        vec3 color = texture2D(uTexture, leftUv).rgb;\n        " + i4cVar.m("vDisplayCoord", "color") + "\n        "));
    }
}
