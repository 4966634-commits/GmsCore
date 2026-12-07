package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0011\u0010\f\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/who;", "", "<init>", "()V", "", "b", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "COMPUTE_SAMPLE_UV_FUNCTION", "c", "DISCARD_IF_CONTENT_OUT_OF_BOUNDS_GLSL", "COMPUTE_SAMPLE_UV_GLSL", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class who {

    @NotNull
    public static final who a = new who();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String COMPUTE_SAMPLE_UV_FUNCTION = "vec2 computeContentDuDv(\n    vec2 displayCoord,\n    vec2 visible,\n    vec2 pan\n) {\n    float du = (displayCoord.x - 0.5) * visible.x + 0.5 + pan.x;\n    float dv = (displayCoord.y - 0.5) * visible.y + 0.5 + pan.y;\n    return vec2(du, dv);\n}\n\nbool isContentDuDvInBounds(vec2 duDv) {\n    return duDv.x >= 0.0 && duDv.x <= 1.0\n        && duDv.y >= 0.0 && duDv.y <= 1.0;\n}\n\nvec2 applyOesContentUv(\n    vec2 contentUv,\n    mat4 texMatrix,\n    int rotation\n) {\n    vec2 glUv = vec2(contentUv.x, 1.0 - contentUv.y);\n    vec2 sampleUv = (texMatrix * vec4(glUv.x, glUv.y, 0.0, 1.0)).xy;\n    if (rotation == 90 || rotation == 270) {\n        sampleUv = vec2(1.0 - sampleUv.x, 1.0 - sampleUv.y);\n    }\n    return sampleUv;\n}\n\nvec2 computeSampleUv(\n    vec2 displayCoord,\n    vec2 visible,\n    vec2 pan,\n    mat4 texMatrix,\n    int rotation\n) {\n    vec2 duDv = computeContentDuDv(displayCoord, visible, pan);\n    vec2 transformedUv = (texMatrix * vec4(duDv.x, duDv.y, 0.0, 1.0)).xy;\n    vec2 sampleUv = vec2(1.0 - transformedUv.x, transformedUv.y);\n    if (rotation == 0 || rotation == 180) {\n        sampleUv = vec2(1.0 - sampleUv.x, 1.0 - sampleUv.y);\n    }\n    return sampleUv;\n}\n\n/** 须在 [COMPUTE_SAMPLE_UV_FUNCTION] 之后、OES/2D texture 采样之前插入。 */\nvoid discardIfContentOutOfBounds(vec2 displayCoord, vec2 visible, vec2 pan) {\n    vec2 duDv = computeContentDuDv(displayCoord, visible, pan);\n    if (!isContentDuDvInBounds(duDv)) {\n        discard;\n    }\n}";

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final String DISCARD_IF_CONTENT_OUT_OF_BOUNDS_GLSL = "discardIfContentOutOfBounds(vDisplayCoord, uVisible, uPan);";

    @NotNull
    public final String a() {
        return COMPUTE_SAMPLE_UV_FUNCTION;
    }

    @NotNull
    public final String b() {
        return COMPUTE_SAMPLE_UV_FUNCTION;
    }

    @NotNull
    public final String c() {
        return DISCARD_IF_CONTENT_OUT_OF_BOUNDS_GLSL;
    }
}
