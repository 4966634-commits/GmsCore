package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/moe;", "", "<init>", "()V", "", "buffer", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([B)V", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class moe {

    @NotNull
    public static final moe a = new moe();

    public final void a(@NotNull byte[] buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (buffer.length % 4 != 0) {
            throw new IllegalArgumentException(("buffer.size=" + buffer.length + " 不是 4 的倍数").toString());
        }
        for (int i = 0; i < buffer.length; i += 4) {
            byte b = buffer[i];
            int i2 = i + 2;
            buffer[i] = buffer[i2];
            buffer[i2] = b;
        }
    }
}
