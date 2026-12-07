package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\u0003*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "Lcom/oplus/aiunit/vision/tq5;", "role", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILcom/oplus/aiunit/vision/tq5;)Z", "d", "(ILcom/oplus/aiunit/vision/tq5;)I", "c", "b", "(I)Z", "device_manager_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class uq5 {
    public static final boolean a(int i, @NotNull tq5 role) {
        Intrinsics.checkNotNullParameter(role, "role");
        return (i & role.getValue()) == role.getValue();
    }

    public static final boolean b(int i) {
        return i == 0;
    }

    public static final int c(int i, @NotNull tq5 role) {
        Intrinsics.checkNotNullParameter(role, "role");
        return i & (~role.getValue());
    }

    public static final int d(int i, @NotNull tq5 role) {
        Intrinsics.checkNotNullParameter(role, "role");
        return i & role.getValue();
    }
}
