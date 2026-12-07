package com.oplus.aiunit.vision;

import androidx.annotation.BinderThread;
import androidx.annotation.WorkerThread;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/t8h;", "", "Lcom/oplus/aiunit/vision/t8h$a;", "listener", "", "b", "(Lcom/oplus/aiunit/vision/t8h$a;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", IDeviceEvent.FLAG_MAC, "", "getRunMode", "(Ljava/lang/String;)I", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface t8h {

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/t8h$a;", "", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "preMode", "currentMode", "", "onRunModeChanged", "(Lcom/oplus/wearable/linkservice/sdk/Node;II)V", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        @BinderThread
        void onRunModeChanged(@NotNull Node node, int preMode, int currentMode);
    }

    void a(@NotNull a listener);

    void b(@NotNull a listener);

    @WorkerThread
    int getRunMode(@NotNull String mac);
}
