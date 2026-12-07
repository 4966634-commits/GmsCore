package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.platform.Lz4Compressor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/k6b;", "", "<init>", "()V", "", "src", "", "acceleration", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([BI)[B", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class k6b {

    @NotNull
    public static final k6b a = new k6b();

    @NotNull
    public final byte[] a(@NotNull byte[] src, int acceleration) throws IllegalStateException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(src, "src");
        return Lz4Compressor.a.a(src, acceleration);
    }
}
