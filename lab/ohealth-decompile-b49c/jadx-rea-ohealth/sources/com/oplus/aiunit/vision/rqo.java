package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/rqo;", "", "<init>", "()V", "", "requiresVideo", "isMultiImage", "previewReady", "renderCompleted", "needsGpuRecreate", "samePageRendered", "bindInFlight", "videoPreviewActive", "hasVideoUri", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZZZZZZZZ)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class rqo {

    @NotNull
    public static final rqo a = new rqo();

    public final boolean a(boolean requiresVideo, boolean isMultiImage, boolean previewReady, boolean renderCompleted, boolean needsGpuRecreate, boolean samePageRendered, boolean bindInFlight, boolean videoPreviewActive, boolean hasVideoUri) {
        return requiresVideo && !isMultiImage && previewReady && renderCompleted && !needsGpuRecreate && samePageRendered && !bindInFlight && videoPreviewActive && hasVideoUri;
    }
}
