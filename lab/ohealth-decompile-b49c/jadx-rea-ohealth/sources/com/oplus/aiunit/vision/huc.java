package com.oplus.aiunit.vision;

import android.util.ArraySet;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.IResult;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0015\bf\u0018\u00002\u00020\u0001:\u0002 \u001bJ)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u001aH&¢\u0006\u0004\b\u001d\u0010\u001cJ'\u0010 \u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\"H&¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\"H&¢\u0006\u0004\b%\u0010$J\u0019\u0010&\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b&\u0010'J\u001b\u0010)\u001a\u0004\u0018\u00010\u00062\b\u0010(\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b)\u0010*J\u001b\u0010+\u001a\u0004\u0018\u00010\u00022\b\u0010(\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b+\u0010,J\u0011\u0010-\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b/\u0010.J\u000f\u00100\u001a\u00020\u0004H&¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0004H&¢\u0006\u0004\b4\u00101J\u000f\u00105\u001a\u00020\u0004H'¢\u0006\u0004\b5\u00101J\u000f\u00106\u001a\u00020\u0004H&¢\u0006\u0004\b6\u00101¨\u00067À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/huc;", "", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "auto", "", "reason", "", "connectNode", "(Lcom/oplus/wearable/linkservice/sdk/Node;ZLjava/lang/String;)V", "disconnectNode", "(Lcom/oplus/wearable/linkservice/sdk/Node;Ljava/lang/String;)V", "", "key", "createBond", "(Lcom/oplus/wearable/linkservice/sdk/Node;[BLjava/lang/String;)V", "Lcom/heytap/health/connect/rawapi/IResult;", "result", "removeBond", "(Lcom/oplus/wearable/linkservice/sdk/Node;Ljava/lang/String;Lcom/heytap/health/connect/rawapi/IResult;)V", "Lcom/oplus/aiunit/vision/huc$a;", "listener", "d", "(Lcom/oplus/aiunit/vision/huc$a;)V", "e", "Lcom/oplus/aiunit/vision/huc$b;", "b", "(Lcom/oplus/aiunit/vision/huc$b;)V", "c", "Lcom/oplus/aiunit/vision/mvc;", "status", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "", "getBondNodes", "()Ljava/util/List;", "getConnectedNodes", "getConnectedNodesOfWearOS", "(Lcom/heytap/health/connect/rawapi/IResult;)V", IDeviceEvent.FLAG_MAC, "getWearOSNodeIdByMac", "(Ljava/lang/String;)Ljava/lang/String;", "getNodeByMac", "(Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/Node;", "getActiveNodeId", "()Ljava/lang/String;", "getCurrentConnectId", "isCurrentConnected", "()Z", "isConnected", "(Ljava/lang/String;)Z", "isStubModule", "isMainModule", "isOafEnabled", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface huc {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/huc$a;", "", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void onPeerConnected(@NotNull Node node);

        void onPeerDisconnected(@NotNull Node node);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/huc$b;", "", "Landroid/util/ArraySet;", "Lcom/oplus/aiunit/vision/mvc;", "interests", "", "getInterestingStatus", "(Landroid/util/ArraySet;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "nodeStatus", "J", "(Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        default void J(@NotNull Node node, @NotNull mvc nodeStatus) {
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
        }

        void getInterestingStatus(@NotNull ArraySet<mvc> interests);
    }

    void a(@NotNull String reason, @NotNull Node node, @NotNull mvc status);

    void b(@NotNull b listener);

    void c(@NotNull b listener);

    void connectNode(@NotNull Node node, boolean auto, @NotNull String reason);

    void createBond(@NotNull Node node, @NotNull byte[] key, @NotNull String reason);

    void d(@NotNull a listener);

    void disconnectNode(@NotNull Node node, @NotNull String reason);

    void e(@NotNull a listener);

    @Nullable
    String getActiveNodeId();

    @NotNull
    List<Node> getBondNodes();

    @NotNull
    List<Node> getConnectedNodes();

    void getConnectedNodesOfWearOS(@Nullable IResult result);

    @Nullable
    String getCurrentConnectId();

    @Nullable
    Node getNodeByMac(@Nullable String mac);

    @Nullable
    String getWearOSNodeIdByMac(@Nullable String mac);

    boolean isConnected(@Nullable String mac);

    boolean isCurrentConnected();

    @Deprecated(message = "用 !isStubModule() 代替")
    boolean isMainModule();

    boolean isOafEnabled();

    boolean isStubModule();

    void removeBond(@NotNull Node node, @NotNull String reason, @Nullable IResult result);
}
