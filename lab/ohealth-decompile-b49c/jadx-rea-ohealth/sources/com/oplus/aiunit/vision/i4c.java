package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u000e\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ3\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u000fJ-\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u000fJ\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u001dJ)\u0010\"\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u001dR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010&\u001a\u0004\b*\u0010(R\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b,\u0010(¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/i4c;", "", "<init>", "()V", "", "displayCoordExpr", "resultVar", "thresholdExpr", "softnessExpr", "centerVar", "rDilatedVar", "rCenterVar", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "rgbVar", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "mixedRgbVar", "gCoverageExpr", "fgMaskExpr", "bgMaskExpr", CmcdData.STREAM_TYPE_LIVE, "leftRgbVar", "personMaskExpr", TtmlNode.TAG_P, "assignClipA", "c", "(Ljava/lang/String;)Ljava/lang/String;", "source", "f", "", "accumulateR", "n", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "j", "b", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "BG_FRAGMENT", "getPORTRAIT_COMPOSITE_OUTLINE_UNIFORMS", "PORTRAIT_COMPOSITE_OUTLINE_UNIFORMS", "e", "OUTLINE_FRAGMENT", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class i4c {

    @NotNull
    public static final i4c a;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String BG_FRAGMENT;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final String PORTRAIT_COMPOSITE_OUTLINE_UNIFORMS;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final String OUTLINE_FRAGMENT;

    static {
        i4c i4cVar = new i4c();
        a = i4cVar;
        who whoVar = who.a;
        BG_FRAGMENT = StringsKt.trimIndent("\n        #extension GL_OES_EGL_image_external : require\n        precision mediump float;\n        uniform samplerExternalOES uTexture;\n        uniform mat4 uTexMatrix;\n        uniform vec2 uVisible;\n        uniform vec2 uPan;\n        uniform int uRotation;\n        uniform float uCutoutEnabled;\n        uniform float uThreshold;\n        uniform float uSoftness;\n        varying vec2 vDisplayCoord;\n\n        " + whoVar.b() + "\n\n        void main() {\n            vec2 baseUv = computeSampleUv(\n                vDisplayCoord, uVisible, uPan, uTexMatrix, uRotation\n            );\n            vec2 colorUv = vec2(baseUv.x * 0.5, baseUv.y);\n            vec2 maskUv = vec2(0.5 + baseUv.x * 0.5, baseUv.y);\n            vec2 safeMaskUv = vec2(clamp(maskUv.x, 0.5, 1.0), clamp(maskUv.y, 0.0, 1.0));\n            vec3 color = texture2D(uTexture, colorUv).rgb;\n            if (uCutoutEnabled < 0.5) {\n                gl_FragColor = vec4(color, 1.0);\n                return;\n            }\n            float maskValue = texture2D(uTexture, safeMaskUv).r;\n            float alpha = smoothstep(\n                uThreshold - uSoftness,\n                uThreshold + uSoftness,\n                maskValue\n            );\n            gl_FragColor = vec4(color * alpha, 1.0);\n        }\n    ");
        PORTRAIT_COMPOSITE_OUTLINE_UNIFORMS = "uniform float uCompositeOutline;\nuniform float uOutlineThreshold;\nuniform float uOutlineSoftness;\nuniform vec2 uMorphRadiusDisplay;\nuniform float uMorphSign;\nuniform vec4 uOutlineColor;";
        OUTLINE_FRAGMENT = StringsKt.trimIndent("\n        #extension GL_OES_EGL_image_external : require\n        precision mediump float;\n        uniform samplerExternalOES uTexture;\n        uniform mat4 uTexMatrix;\n        uniform float uThreshold;\n        uniform float uSoftness;\n        uniform vec2 uVisible;\n        uniform vec2 uPan;\n        uniform int uRotation;\n        uniform vec2 uMorphRadiusDisplay;\n        uniform float uMorphSign;\n        uniform vec4 uColor;\n        uniform sampler2D uSlotMask;\n        uniform sampler2D uSlotBgMask;\n        uniform float uSlotMaskMode;\n        uniform float uSlotBgMaskMode;\n        varying vec2 vDisplayCoord;\n\n        " + whoVar.b() + "\n\n        \n            uniform int uRingActive;\n            uniform vec4 uRingBBounds;\n\n            vec2 ringRemapContent(vec2 disp) {\n                vec2 lb = uRingBBounds.xy; // L, B\n                vec2 rt = uRingBBounds.zw; // R, T\n                vec2 size = rt - lb;\n                return (disp - lb) / max(size, vec2(1e-5));\n            }\n\n            bool ringInContent(vec2 contentCoord) {\n                return all(greaterThanEqual(contentCoord, vec2(0.0))) &&\n                       all(lessThanEqual(contentCoord, vec2(1.0)));\n            }\n        \n\n        float slotMaskAlphaFrom(sampler2D tex, vec2 coord) {\n            vec4 um = texture2D(tex, coord);\n            return max(max(um.r, um.g), um.b) * um.a;\n        }\n\n        float slotMaskAlpha(vec2 coord) {\n            float primary = slotMaskAlphaFrom(uSlotMask, coord);\n            if (uSlotBgMaskMode > 0.5) {\n                float secondary = slotMaskAlphaFrom(uSlotBgMask, coord);\n                return min(primary, secondary);\n            }\n            return primary;\n        }\n\n        void main() {\n            vec2 contentCoord = vDisplayCoord;\n            if (uRingActive > 0) {\n                contentCoord = ringRemapContent(vDisplayCoord);\n                if (!ringInContent(contentCoord)) {\n                    discard;\n                }\n            }\n            " + h(i4cVar, "contentCoord", null, null, null, 14, null) + "\n            float alpha = morph * uColor.a;\n            if (uSlotMaskMode > 0.5) {\n                alpha *= slotMaskAlpha(contentCoord);\n            }\n            if (alpha < 0.004) {\n                discard;\n            }\n            // 合成 FBO 是预乘，混合只有 GL_ONE。直通 (rgb, a) 再配 SRC_ALPHA 会把描边中线乘暗。\n            gl_FragColor = vec4(uColor.rgb * alpha, alpha);\n        }\n    ");
    }

    public static /* synthetic */ String h(i4c i4cVar, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "morph";
        }
        if ((i & 4) != 0) {
            str3 = "uThreshold";
        }
        if ((i & 8) != 0) {
            str4 = "uSoftness";
        }
        return i4cVar.g(str, str2, str3, str4);
    }

    public static final CharSequence k(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return StringsKt.trimIndent("\n            {\n                vec2 sInnerDc = sInnerDc0 + vec2(" + ((Number) pair.component1()).doubleValue() + Consistents.SPLIT_DOS + ((Number) pair.component2()).doubleValue() + ") * uMorphRadiusDisplay * 0.2;\n                vec2 sInnerDuDv = computeContentDuDv(sInnerDc, uVisible, uPan);\n                if (isContentDuDvInBounds(sInnerDuDv)) {\n                    vec2 sInnerBaseUv = computeSampleUv(\n                        sInnerDc, uVisible, uPan, uTexMatrix, uRotation\n                    );\n                    vec2 sInnerMaskUv = vec2(0.5 + sInnerBaseUv.x * 0.5, sInnerBaseUv.y);\n                    if (sInnerMaskUv.x >= 0.5 && sInnerMaskUv.x <= 1.0\n                            && sInnerMaskUv.y >= 0.0 && sInnerMaskUv.y <= 1.0) {\n                        rInnerNear = max(rInnerNear, texture2D(uTexture, sInnerMaskUv).r);\n                    }\n                }\n            }\n            ");
    }

    public static final CharSequence o(boolean z, String str, String str2, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return StringsKt.trimIndent("\n                        {\n                            /* __morphTap */\n                            vec2 sTapDc = sOutlineDc + vec2(" + ((Number) pair.component1()).doubleValue() + Consistents.SPLIT_DOS + ((Number) pair.component2()).doubleValue() + ") * uMorphRadiusDisplay;\n                            vec2 sTapDuDv = computeContentDuDv(sTapDc, uVisible, uPan);\n                            if (isContentDuDvInBounds(sTapDuDv)) {\n                                vec2 sTapBaseUv = computeSampleUv(\n                                    sTapDc, uVisible, uPan, uTexMatrix, uRotation\n                                );\n                                vec2 sTapMaskUv = vec2(0.5 + sTapBaseUv.x * 0.5, sTapBaseUv.y);\n                                if (sTapMaskUv.x >= 0.5 && sTapMaskUv.x <= 1.0\n                                        && sTapMaskUv.y >= 0.0 && sTapMaskUv.y <= 1.0) {\n                                    " + (z ? "vec4 sTapTex = texture2D(uTexture, sTapMaskUv);\n                                    float sTapLum = sTapTex.g;" : "float sTapLum = texture2D(uTexture, sTapMaskUv).g;") + "\n                                    float sTapA = (" + str + " <= 0.0)\n                                        ? step(" + str2 + ", sTapLum)\n                                        : smoothstep(\n                                            " + str2 + " - " + str + ",\n                                            " + str2 + " + " + str + ",\n                                            sTapLum\n                                        );\n                                    if (uMorphSign > 0.0) {\n                                        sAcc = max(sAcc, sTapA);\n                                    } else {\n                                        sAcc = min(sAcc, sTapA);\n                                    }\n                                    " + (z ? "sAccR = max(sAccR, sTapTex.r);" : "") + "\n                                }\n                            }\n                        }\n            ");
    }

    @NotNull
    public final String c(@NotNull String assignClipA) {
        Intrinsics.checkNotNullParameter(assignClipA, "assignClipA");
        return StringsKt.trimIndent("\n        if (uClipToSubjectAndStroke > 0.5) {\n            float clipA = max(rNear, morph);\n            " + assignClipA + ";\n            if (clipA < 0.004) discard;\n        }\n    ");
    }

    @NotNull
    public final String d() {
        return BG_FRAGMENT;
    }

    @NotNull
    public final String e() {
        return OUTLINE_FRAGMENT;
    }

    @NotNull
    public final String f(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return StringsKt.replace$default(source, "varying vec2 vDisplayCoord;", StringsKt.trimIndent("\n            varying vec2 vDisplayCoord;\n            " + who.a.b() + "\n            "), false, 4, (Object) null);
    }

    @NotNull
    public final String g(@NotNull String displayCoordExpr, @NotNull String resultVar, @NotNull String thresholdExpr, @NotNull String softnessExpr) {
        Intrinsics.checkNotNullParameter(displayCoordExpr, "displayCoordExpr");
        Intrinsics.checkNotNullParameter(resultVar, "resultVar");
        Intrinsics.checkNotNullParameter(thresholdExpr, "thresholdExpr");
        Intrinsics.checkNotNullParameter(softnessExpr, "softnessExpr");
        return StringsKt.trimIndent("\n        float gCenter = 0.0;\n        float rDilated = 0.0;\n        float rCenter = 0.0;\n        " + i(displayCoordExpr, resultVar, thresholdExpr, softnessExpr, "gCenter", "rDilated", "rCenter") + "\n        float rNear = max(rCenter, rDilated);\n        float personOutside = clamp(4.0 * rNear * (1.0 - rCenter), 0.0, 1.0);\n        float inStroke = smoothstep(0.04, 0.22, gCenter);\n        " + resultVar + " = mix(gCenter, " + resultVar + ", personOutside * inStroke);\n        float rInnerNear = rCenter;\n        " + j(displayCoordExpr) + "\n    ");
    }

    @NotNull
    public final String i(@NotNull String displayCoordExpr, @NotNull String resultVar, @NotNull String thresholdExpr, @NotNull String softnessExpr, @Nullable String centerVar, @Nullable String rDilatedVar, @Nullable String rCenterVar) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(displayCoordExpr, "displayCoordExpr");
        Intrinsics.checkNotNullParameter(resultVar, "resultVar");
        Intrinsics.checkNotNullParameter(thresholdExpr, "thresholdExpr");
        Intrinsics.checkNotNullParameter(softnessExpr, "softnessExpr");
        if (centerVar != null) {
            str = centerVar + " = sCenterSoft;";
        } else {
            str = "";
        }
        boolean z = (rDilatedVar == null && rCenterVar == null) ? false : true;
        if (rDilatedVar != null) {
            str2 = rDilatedVar + " = sTex.r;";
        } else {
            str2 = "";
        }
        if (rCenterVar != null) {
            str3 = rCenterVar + " = sTex.r;";
        } else {
            str3 = "";
        }
        if (rDilatedVar != null) {
            str4 = rDilatedVar + " = sAccR;";
        } else {
            str4 = "";
        }
        String str5 = rDilatedVar != null ? "float sAccR = sTex.r;" : "";
        return StringsKt.trimIndent("\n        float " + resultVar + " = 0.0;\n        {\n            vec2 sOutlineDc = " + displayCoordExpr + ";\n            vec2 sDuDv = computeContentDuDv(sOutlineDc, uVisible, uPan);\n            if (isContentDuDvInBounds(sDuDv)) {\n                vec2 sBaseUv = computeSampleUv(\n                    sOutlineDc, uVisible, uPan, uTexMatrix, uRotation\n                );\n                vec2 sMaskUv = vec2(0.5 + sBaseUv.x * 0.5, sBaseUv.y);\n                if (sMaskUv.x >= 0.5 && sMaskUv.x <= 1.0\n                        && sMaskUv.y >= 0.0 && sMaskUv.y <= 1.0) {\n                    " + (z ? "vec4 sTex = texture2D(uTexture, sMaskUv);\n                    float sLum = sTex.g;" : "float sLum = texture2D(uTexture, sMaskUv).g;") + "\n                    float sCenterSoft = (" + softnessExpr + " <= 0.0)\n                        ? sLum\n                        : smoothstep(\n                            " + thresholdExpr + " - " + softnessExpr + ",\n                            " + thresholdExpr + " + " + softnessExpr + ",\n                            sLum\n                        );\n                    " + str + "\n                    " + str3 + "\n                    " + str2 + "\n                    float sRLen = length(uMorphRadiusDisplay);\n                    if (sRLen <= 0.0005) {\n                        " + resultVar + " = sCenterSoft;\n                    } else {\n                        float sAcc = (" + softnessExpr + " <= 0.0)\n                            ? step(" + thresholdExpr + ", sLum)\n                            : sCenterSoft;\n                        " + str5 + "\n                        " + n(thresholdExpr, softnessExpr, rDilatedVar != null) + "\n                        " + resultVar + " = sAcc;\n                        " + str4 + "\n                    }\n                }\n            }\n        }\n    ");
    }

    public final String j(String displayCoordExpr) {
        Double dValueOf = Double.valueOf(1.0d);
        Double dValueOf2 = Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE);
        Pair pair = TuplesKt.to(dValueOf, dValueOf2);
        Pair pair2 = TuplesKt.to(dValueOf2, dValueOf);
        Double dValueOf3 = Double.valueOf(-1.0d);
        return StringsKt.trimIndent("\n            {\n                vec2 sInnerDc0 = " + displayCoordExpr + ";\n                " + CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new Pair[]{pair, pair2, TuplesKt.to(dValueOf3, dValueOf2), TuplesKt.to(dValueOf2, dValueOf3)}), "\n", null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.g4c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i4c.k((Pair) obj);
            }
        }, 30, null) + "\n            }\n        ");
    }

    @NotNull
    public final String l(@NotNull String mixedRgbVar, @NotNull String gCoverageExpr, @NotNull String fgMaskExpr, @NotNull String bgMaskExpr) {
        Intrinsics.checkNotNullParameter(mixedRgbVar, "mixedRgbVar");
        Intrinsics.checkNotNullParameter(gCoverageExpr, "gCoverageExpr");
        Intrinsics.checkNotNullParameter(fgMaskExpr, "fgMaskExpr");
        Intrinsics.checkNotNullParameter(bgMaskExpr, "bgMaskExpr");
        return StringsKt.trimIndent("\n        float sFgM = clamp(" + fgMaskExpr + ", 0.0, 1.0);\n        if (sFgM < 0.004) discard;\n        float sGA = clamp(" + gCoverageExpr + ", 0.0, 1.0);\n        float sCov = sGA * sFgM;\n        float sInner = smoothstep(0.04, 0.22, rInnerNear);\n        float sHole = (1.0 - smoothstep(0.0, 0.22, gCenter))\n            * smoothstep(0.22, 0.45, morph) * sInner * sFgM;\n        float sStroke = max(sCov, sHole);\n        if (sStroke < 0.004) discard;\n        float sFuse = max(clamp(" + bgMaskExpr + ", 0.0, 1.0), sInner);\n        vec4 sFused = vec4(" + mixedRgbVar + ", 1.0);\n        vec4 sAlphaOut = vec4(uOutlineColor.rgb, sCov);\n        gl_FragColor = mix(sAlphaOut, sFused, sFuse);\n    ");
    }

    @NotNull
    public final String m(@NotNull String displayCoordExpr, @NotNull String rgbVar) {
        Intrinsics.checkNotNullParameter(displayCoordExpr, "displayCoordExpr");
        Intrinsics.checkNotNullParameter(rgbVar, "rgbVar");
        return StringsKt.trimIndent("\n        " + h(this, displayCoordExpr, null, null, null, 14, null) + "\n        " + rgbVar + " = mix(" + rgbVar + ", uOutlineColor.rgb, clamp(morph * uOutlineColor.a, 0.0, 1.0));\n    ");
    }

    public final String n(final String thresholdExpr, final String softnessExpr, final boolean accumulateR) {
        Double dValueOf = Double.valueOf(1.0d);
        Double dValueOf2 = Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE);
        Pair pair = TuplesKt.to(dValueOf, dValueOf2);
        Double dValueOf3 = Double.valueOf(0.70710678d);
        Pair pair2 = TuplesKt.to(dValueOf3, dValueOf3);
        Pair pair3 = TuplesKt.to(dValueOf2, dValueOf);
        Double dValueOf4 = Double.valueOf(-0.70710678d);
        Pair pair4 = TuplesKt.to(dValueOf4, dValueOf3);
        Double dValueOf5 = Double.valueOf(-1.0d);
        return CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to(dValueOf5, dValueOf2), TuplesKt.to(dValueOf4, dValueOf4), TuplesKt.to(dValueOf2, dValueOf5), TuplesKt.to(dValueOf3, dValueOf4)}), "\n", null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.h4c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i4c.o(accumulateR, softnessExpr, thresholdExpr, (Pair) obj);
            }
        }, 30, null);
    }

    @NotNull
    public final String p(@NotNull String leftRgbVar, @NotNull String personMaskExpr, @NotNull String bgMaskExpr, @NotNull String fgMaskExpr) {
        Intrinsics.checkNotNullParameter(leftRgbVar, "leftRgbVar");
        Intrinsics.checkNotNullParameter(personMaskExpr, "personMaskExpr");
        Intrinsics.checkNotNullParameter(bgMaskExpr, "bgMaskExpr");
        Intrinsics.checkNotNullParameter(fgMaskExpr, "fgMaskExpr");
        return StringsKt.trimIndent("\n        float sSlotM = (uOutlineBgSlotMask > 0.5)\n            ? clamp(" + bgMaskExpr + ", 0.0, 1.0)\n            : clamp(" + fgMaskExpr + ", 0.0, 1.0);\n        float sPersonA = smoothstep(\n            uPersonThreshold - uPersonSoftness,\n            uPersonThreshold + uPersonSoftness,\n            " + personMaskExpr + "\n        ) * sSlotM;\n        float sStrokeA = clamp(morph * uOutlineColor.a, 0.0, 1.0) * sSlotM;\n        if (sStrokeA < 0.004) discard;\n        float sOutA = sStrokeA + sPersonA * (1.0 - sStrokeA);\n        vec3 sPremul = uOutlineColor.rgb * sStrokeA\n            + " + leftRgbVar + " * sPersonA * (1.0 - sStrokeA);\n        gl_FragColor = vec4(sPremul, sOutA);\n    ");
    }
}
