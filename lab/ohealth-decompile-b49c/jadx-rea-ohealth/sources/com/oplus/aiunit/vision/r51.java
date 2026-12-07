package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0017\u001a\u00020\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001a\u001a\u00020\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/r51;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "g", "Lcom/oplus/aiunit/vision/z2b;", "f", "()Lcom/oplus/aiunit/vision/z2b;", "setFinalVisibleType", "(Lcom/oplus/aiunit/vision/z2b;)V", "finalVisibleType", "Lcom/oplus/aiunit/vision/srg;", "c", "()Lcom/oplus/aiunit/vision/srg;", "setFinalDateRange", "(Lcom/oplus/aiunit/vision/srg;)V", "finalDateRange", "", "b", "()Ljava/lang/String;", "setDeviceTitle", "(Ljava/lang/String;)V", "deviceTitle", "d", "setDeviceContent", "deviceContent", "Lcom/oplus/aiunit/vision/p88;", "e", "()Lcom/oplus/aiunit/vision/p88;", "chooserStrategy", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface r51 {
    boolean a();

    @NotNull
    String b();

    @Nullable
    RelativeDateRange c();

    @NotNull
    String d();

    @NotNull
    default p88 e() {
        return new p88();
    }

    @Nullable
    z2b f();

    boolean g();
}
