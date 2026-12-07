package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/vision/nvo;", "manifest", "", "newUuid", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/nvo;Ljava/lang/String;)Lcom/oplus/aiunit/vision/nvo;", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nManifestHelpers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManifestHelpers.kt\ncom/heytap/facekit/api/helper/ManifestHelpersKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,116:1\n1864#2,3:117\n*S KotlinDebug\n*F\n+ 1 ManifestHelpers.kt\ncom/heytap/facekit/api/helper/ManifestHelpersKt\n*L\n71#1:117,3\n*E\n"})
/* loaded from: classes8.dex */
public final class s8b {
    @NotNull
    public static final WatchFaceManifest a(@NotNull WatchFaceManifest manifest, @NotNull String newUuid) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        Intrinsics.checkNotNullParameter(newUuid, "newUuid");
        WatchFaceManifest watchFaceManifestB = WatchFaceManifest.b(manifest, null, null, newUuid, 0, 0, false, null, null, null, null, null, null, 4091, null);
        watchFaceManifestB.i().addAll(manifest.i());
        watchFaceManifestB.h().addAll(manifest.h());
        return watchFaceManifestB;
    }
}
