package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001\"J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\u000eJ/\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010 \u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH&¢\u0006\u0004\b \u0010!¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/np4;", "", "Lcom/oplus/aiunit/vision/tq5;", "role", "Lcom/oplus/aiunit/vision/np4$a;", "listener", "", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/aiunit/vision/np4$a;)V", "", CmcdConfiguration.KEY_SESSION_ID, "", "arouterPath", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/tq5;ILjava/lang/String;)V", CmcdData.STREAM_TYPE_LIVE, CmcdConfiguration.KEY_CONTENT_ID, "k", "(Lcom/oplus/aiunit/vision/tq5;IILcom/oplus/aiunit/vision/np4$a;)V", "q", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "message", "", "j", "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Z", IDeviceEvent.FLAG_MAC, "n", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Z", "Lcom/oplus/aiunit/vision/jp4$b;", "result", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/jp4$b;)Z", "f", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/jp4$b;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface np4 {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/np4$a;", "", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void onMessageReceived(@NotNull tq5.c role, @NotNull String mac, @NotNull MessageEvent event);
    }

    boolean f(@NotNull tq5 role, @NotNull String mac, @NotNull MessageEvent message, @Nullable jp4.b result);

    void h(@NotNull tq5 role, int sid, @NotNull String arouterPath);

    boolean i(@NotNull tq5 role, @NotNull MessageEvent message, @Nullable jp4.b result);

    boolean j(@NotNull tq5 role, @NotNull MessageEvent message);

    void k(@NotNull tq5 role, int sid, int cid, @NotNull a listener);

    void l(@NotNull tq5 role, int sid, @NotNull String arouterPath);

    boolean n(@NotNull tq5 role, @NotNull String mac, @NotNull MessageEvent message);

    @Deprecated(message = "please addMessageListener method")
    void p(@NotNull tq5 role, @NotNull a listener);

    void q(@NotNull tq5 role, int sid, int cid, @NotNull a listener);
}
