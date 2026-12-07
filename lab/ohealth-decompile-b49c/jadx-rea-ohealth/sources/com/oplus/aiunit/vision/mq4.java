package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000e\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/mq4;", "", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "reason", "", "e", "(Lcom/oplus/wearable/linkservice/sdk/Node;Ljava/lang/String;)V", "disconnectNode", "Lcom/oplus/aiunit/vision/up4$b;", "listener", "b", "(Lcom/oplus/aiunit/vision/up4$b;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "f", "()Ljava/lang/String;", "", "c", "()Z", IDeviceEvent.FLAG_MAC, "Lcom/oplus/aiunit/vision/mvc;", "d", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/mvc;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface mq4 {
    void a(@NotNull up4.b listener);

    void b(@NotNull up4.b listener);

    boolean c();

    @NotNull
    mvc d(@Nullable String mac);

    void disconnectNode(@NotNull Node node, @NotNull String reason);

    void e(@NotNull Node node, @NotNull String reason);

    @Nullable
    String f();
}
