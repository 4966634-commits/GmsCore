package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/nvo;", "manifest", "", "Lcom/oplus/aiunit/vision/ssl;", "c", "(Lcom/oplus/aiunit/vision/nvo;)Ljava/util/List;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/nvo;)V", "b", "(Lcom/oplus/aiunit/vision/nvo;)Lcom/oplus/aiunit/vision/ssl;", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class at6 {
    public static final void a(@NotNull WatchFaceManifest manifest) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        int size = c(manifest).size();
        if (size > 0) {
            return;
        }
        throw new IllegalStateException("styleIndex 越界：实际 N=" + size);
    }

    @NotNull
    public static final ssl b(@NotNull WatchFaceManifest manifest) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        return c(manifest).get(0);
    }

    @NotNull
    public static final List<ssl> c(@NotNull WatchFaceManifest manifest) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        return manifest.i();
    }
}
