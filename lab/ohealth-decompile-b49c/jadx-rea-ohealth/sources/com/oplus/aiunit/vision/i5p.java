package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.oplus.aiunit.vision.huc;
import com.oplus.aiunit.vision.mvc;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010 \u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/i5p;", "", "<init>", "()V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "reason", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/wearable/linkservice/sdk/Node;Ljava/lang/String;)V", "b", "Lcom/oplus/aiunit/vision/huc$b;", "listener", "g", "(Lcom/oplus/aiunit/vision/huc$b;)V", CmcdData.STREAMING_FORMAT_HLS, "c", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/mvc;", "d", "()Lcom/oplus/aiunit/vision/mvc;", "", "f", "()Z", IDeviceEvent.FLAG_MAC, "e", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/mvc;", "Lcom/oplus/aiunit/vision/wma;", "Lcom/oplus/aiunit/vision/wma;", "getLCbManager", "()Lcom/oplus/aiunit/vision/wma;", "lCbManager", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class i5p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final wma lCbManager = wma.INSTANCE.a();

    public final void a(@NotNull Node node, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.lCbManager.q1(node, reason);
    }

    public final void b(@NotNull Node node, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.lCbManager.s1(node, reason);
    }

    @Nullable
    public final String c() {
        return this.lCbManager.v1();
    }

    @NotNull
    public final mvc d() {
        return this.lCbManager.y1();
    }

    @NotNull
    public final mvc e(@Nullable String mac) {
        return this.lCbManager.z1(mac);
    }

    public final boolean f() {
        return Intrinsics.areEqual(d(), mvc.l.e);
    }

    public final void g(@NotNull huc.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.lCbManager.B1(listener);
    }

    public final void h(@NotNull huc.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.lCbManager.Q1(listener);
    }
}
