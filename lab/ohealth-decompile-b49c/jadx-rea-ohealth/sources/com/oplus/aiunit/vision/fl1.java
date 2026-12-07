package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.cl1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/fl1;", "Lcom/oplus/aiunit/vision/cl1;", "<init>", "()V", "Lcom/oplus/aiunit/vision/cl1$a;", "listener", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/cl1$a;)V", "Lcom/oplus/aiunit/vision/wma;", "Lcom/oplus/aiunit/vision/wma;", "getLCbManager", "()Lcom/oplus/aiunit/vision/wma;", "lCbManager", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class fl1 implements cl1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final wma lCbManager = wma.INSTANCE.a();

    @Override // com.oplus.aiunit.vision.cl1
    public void a(@NotNull cl1.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.lCbManager.S1(listener);
    }
}
