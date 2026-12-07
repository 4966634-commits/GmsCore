package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/o13;", "", "<init>", "()V", "", "duid", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)I", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class o13 {
    public static final o13 a = new o13();

    public final int a(@NotNull String duid) {
        int hash;
        Intrinsics.checkParameterIsNotNull(duid, "duid");
        try {
            hash = bp8.a.a().a(duid.hashCode()).getHash() % 100000;
        } catch (Exception unused) {
            hash = 0;
        }
        return Math.abs(hash);
    }
}
