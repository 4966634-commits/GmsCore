package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTrackFrame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackFrame.kt\ncom/oplus/aiunit/vision/scan/TrackFrame\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
/* loaded from: classes11.dex */
public final class h5q {
    public int a;
    public int b;
    public int c;
    public int d;

    @Nullable
    public int[] e;

    public static boolean a(int[] b1, int[] b2) {
        if (b1 == null && b2 == null) {
            return true;
        }
        if (b1 != null && b2 != null) {
            Intrinsics.checkNotNullParameter(b1, "b1");
            Intrinsics.checkNotNullParameter(b2, "b2");
            if (b1.length != b2.length) {
                o1.c("ByteUtil", " size error");
                return false;
            }
            int length = b2.length;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                double d = (b1[i2] * 1.0f) / b2[i2];
                if (0.9d <= d && d <= 1.1d) {
                    i++;
                }
            }
            if ((i * 1.0f) / (b1.length * 1.0f) > 0.7d) {
                return true;
            }
        }
        return false;
    }
}
