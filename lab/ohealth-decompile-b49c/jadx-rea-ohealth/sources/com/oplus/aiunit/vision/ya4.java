package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.simpleframework.xml.strategy.Name;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/ya4;", "", "<init>", "()V", "", "data", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([B)I", TypedValues.CycleType.S_WAVE_OFFSET, Name.LENGTH, "b", "([BII)I", "", "[I", "TABLE", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ya4 {

    @NotNull
    public static final ya4 a = new ya4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final int[] TABLE;

    static {
        int[] iArr = new int[256];
        for (int i = 0; i < 256; i++) {
            int i2 = i;
            for (int i3 = 0; i3 < 8; i3++) {
                i2 = (i2 & 1) != 0 ? (i2 >>> 1) ^ (-306674912) : i2 >>> 1;
            }
            iArr[i] = i2;
        }
        TABLE = iArr;
    }

    public final int a(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return b(data, 0, data.length);
    }

    public final int b(@NotNull byte[] data, int offset, int length) {
        Intrinsics.checkNotNullParameter(data, "data");
        int iMin = Math.min(length, 8192) + offset;
        int i = -1;
        while (offset < iMin) {
            i = TABLE[(i ^ data[offset]) & 255] ^ (i >>> 8);
            offset++;
        }
        return ~i;
    }
}
