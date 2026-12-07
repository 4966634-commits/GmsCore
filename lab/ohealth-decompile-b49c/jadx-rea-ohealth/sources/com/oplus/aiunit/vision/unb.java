package com.oplus.aiunit.vision;

import android.graphics.Path;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\b\u001a\u00020\u0005*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/bp5;", "", "b", "(Lcom/oplus/aiunit/vision/bp5;)Z", "Lcom/oplus/aiunit/vision/ap5;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ap5;)Ljava/lang/String;", "localPath", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaEditActionRequests.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaEditActionRequests.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/action/MediaEditActionRequestsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
/* loaded from: classes2.dex */
public final class unb {
    @NotNull
    public static final String a(@NotNull DetectRequest detectRequest) {
        Intrinsics.checkNotNullParameter(detectRequest, "<this>");
        String str = null;
        if (detectRequest.getItem().isVideoSlot()) {
            String cover = detectRequest.getItem().getCover();
            if (cover != null) {
                if (StringsKt.isBlank(cover)) {
                    cover = null;
                }
                if (cover != null) {
                    return cover;
                }
            }
            String sourceUri = detectRequest.getItem().getSourceUri();
            if (sourceUri != null && !StringsKt.isBlank(sourceUri)) {
                str = sourceUri;
            }
            if (str != null) {
                return str;
            }
            throw new IllegalStateException("PersonDetectRequest: video cover/sourceUri/userImagePath empty");
        }
        String sourceUri2 = detectRequest.getItem().getSourceUri();
        if (sourceUri2 != null) {
            if (StringsKt.isBlank(sourceUri2)) {
                sourceUri2 = null;
            }
            if (sourceUri2 != null) {
                return sourceUri2;
            }
        }
        String userImagePath = detectRequest.getItem().getUserImagePath();
        if (userImagePath != null && !StringsKt.isBlank(userImagePath)) {
            str = userImagePath;
        }
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("PersonDetectRequest: userImagePath/sourceUri empty");
    }

    public static final boolean b(@Nullable DetectResult detectResult) {
        Path contourPath = detectResult != null ? detectResult.getContourPath() : null;
        return (contourPath == null || contourPath.isEmpty()) ? false : true;
    }
}
