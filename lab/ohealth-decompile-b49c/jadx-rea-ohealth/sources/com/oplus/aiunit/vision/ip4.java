package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.devicemanager.client.params.ConnectParams;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\tJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\u0011\u0010\tJ-\u0010\u0014\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0017\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\nH&¢\u0006\u0004\b\u0017\u0010\u0015J'\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\nH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0018H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\nH&¢\u0006\u0004\b\u001f\u0010\rJ\u001f\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\nH&¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH&¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\nH&¢\u0006\u0004\b%\u0010\u000fJ\u0011\u0010'\u001a\u0004\u0018\u00010&H&¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020)H&¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u0004\u0018\u00010&2\u0006\u0010*\u001a\u00020)H&¢\u0006\u0004\b-\u0010.J'\u00101\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u00100\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\nH&¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b3\u0010\rJ\u000f\u00104\u001a\u00020\nH&¢\u0006\u0004\b4\u0010\u000fJ\u0019\u00105\u001a\u00020\u00182\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0018H&¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0018H&¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\u0018H&¢\u0006\u0004\b:\u00108J\u000f\u0010;\u001a\u00020\u0018H&¢\u0006\u0004\b;\u00108J\u0011\u0010<\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b<\u0010\u000fJ\u0011\u0010=\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b=\u0010\u000fJ\u0015\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>H&¢\u0006\u0004\b@\u0010AJ\u001b\u0010B\u001a\u0004\u0018\u00010?2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\bB\u0010CJ'\u0010G\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010D\u001a\u00020?2\u0006\u0010F\u001a\u00020EH&¢\u0006\u0004\bG\u0010HJ\u001b\u0010I\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\u00042\u0006\u0010L\u001a\u00020KH&¢\u0006\u0004\bM\u0010N¨\u0006OÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ip4;", "Lcom/oplus/aiunit/vision/jn4;", "Lcom/heytap/health/devicemanager/client/params/ConnectParams;", "dmParams", "", "connectDeviceByMac", "(Lcom/heytap/health/devicemanager/client/params/ConnectParams;)V", "Lcom/heytap/health/devicemanager/client/params/DMPairParams;", "connectDeviceByPair", "(Lcom/heytap/health/devicemanager/client/params/DMPairParams;)V", "", IDeviceEvent.FLAG_MAC, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;)V", "r", "()Ljava/lang/String;", "disconnectDeviceByMac", "d", "bleMac", "model", "x", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "reason", "w", "", "intercept", "setInterceptDevice", "(Ljava/lang/String;ZLjava/lang/String;)V", "autoCreate", "k", "(Ljava/lang/String;Z)V", "b", XmlReader.VALUE_DISABLE, "disableTryConnect", "(ZLjava/lang/String;)Z", "setCurrActiveMac", "(Ljava/lang/String;Ljava/lang/String;)V", "getCurrActiveMac", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "Lcom/oplus/aiunit/vision/tq5;", "deviceRole", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/tq5;)Ljava/lang/String;", "f", "(Lcom/oplus/aiunit/vision/tq5;)Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "", ServiceNodeBundleKeys.CONNECT_STATE, "updateDeviceConnectState", "(Ljava/lang/String;ILjava/lang/String;)V", "y", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "isConnected", "(Ljava/lang/String;)Z", "isCurrentConnected", "()Z", "isMainModule", "isStubModule", "isOafEnabled", "getActiveNodeId", "getCurrentConnectId", "", "Lcom/oplus/wearable/linkservice/sdk/Node;", "getConnectedNodes", "()Ljava/util/List;", "getNodeByMac", "(Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "Lcom/oplus/aiunit/vision/mvc;", "status", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "getWearOSNodeIdByMac", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/mo4;", "result", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/mo4;)V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface ip4 extends jn4 {
    void A(@Nullable String mac);

    void a(@NotNull String reason, @NotNull Node node, @NotNull mvc status);

    void b(@NotNull String reason);

    void connectDeviceByMac(@NotNull ConnectParams dmParams);

    void connectDeviceByPair(@NotNull DMPairParams dmParams);

    void d(@NotNull DMPairParams dmParams);

    boolean disableTryConnect(boolean disable, @NotNull String reason);

    void disconnectDeviceByMac(@NotNull DMPairParams dmParams);

    @Nullable
    UserDeviceInfo f(@NotNull tq5 deviceRole);

    @Nullable
    String getActiveNodeId();

    @NotNull
    List<Node> getConnectedNodes();

    @NotNull
    String getCurrActiveMac();

    @Nullable
    String getCurrentConnectId();

    @Nullable
    Node getNodeByMac(@Nullable String mac);

    @Nullable
    String getWearOSNodeIdByMac(@Nullable String mac);

    @Nullable
    UserDeviceInfo h();

    @NotNull
    String i();

    boolean isConnected(@Nullable String mac);

    boolean isCurrentConnected();

    boolean isMainModule();

    boolean isOafEnabled();

    boolean isStubModule();

    void k(@NotNull String reason, boolean autoCreate);

    @NotNull
    String p(@NotNull tq5 deviceRole);

    @NotNull
    String r();

    void s(@NotNull mo4 result);

    void setCurrActiveMac(@NotNull String mac, @NotNull String reason);

    void setInterceptDevice(@NotNull String mac, boolean intercept, @NotNull String reason);

    void updateDeviceConnectState(@NotNull String mac, int connectState, @NotNull String reason);

    void w(@Nullable String mac, @Nullable String model, @NotNull String reason);

    void x(@Nullable String mac, @Nullable String bleMac, @Nullable String model);

    void y(@NotNull String mac);
}
