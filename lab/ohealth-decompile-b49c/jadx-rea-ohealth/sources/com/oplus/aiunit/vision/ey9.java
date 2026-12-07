package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import androidx.core.util.Predicate;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.accessorymanager.AccessoryManager;
import com.heytap.accessory.bean.PeerAccessory;
import com.heytap.accessory.utils.ByteUtils;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.oaf.OafHost;
import com.oplus.aiunit.vision.u9d;
import com.oplus.pantaconnect.sdk.DeviceType;
import com.oplus.pantaconnect.sdk.PlatformInitialization;
import com.oplus.pantaconnect.sdk.connection.ConnectionType;
import com.oplus.pantaconnect.sdk.connectionservice.connection.ConnectionService;
import com.oplus.pantaconnect.sdk.connectionservice.connection.DirectDecision;
import com.oplus.pantaconnect.sdk.connectionservice.connection.DisplayDevice;
import com.oplus.pantaconnect.sdk.connectionservice.connection.GlobalDeviceConnectOptions;
import com.oplus.pantaconnect.sdk.connectionservice.connection.GlobalDeviceConnectionCallback;
import com.oplus.pantaconnect.sdk.connectionservice.connection.GlobalDeviceConnectionInfo;
import com.oplus.pantaconnect.sdk.exception.ServerRemoteException;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001.\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u001d\u0010\u001a\u001a\u00020\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0014\u0010-\u001a\u00020+8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010/¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/ey9;", "Lcom/oplus/aiunit/vision/u9d$c;", "<init>", "()V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "createBond", "", "reason", "", "n", "(Lcom/oplus/wearable/linkservice/sdk/Node;ZLjava/lang/String;)V", "removeBound", "o", "Lcom/heytap/accessory/bean/PeerAccessory;", AccessoryManager.EXTRA_ACCESSORY, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/accessory/bean/PeerAccessory;)V", "", "code", "e", "(Lcom/heytap/accessory/bean/PeerAccessory;I)V", "d", "", "connectedAccessories", "g", "(Ljava/util/List;)V", "notify", "r", "(Lcom/oplus/wearable/linkservice/sdk/Node;Z)Z", "j", "Ljava/lang/String;", "TAG", "Landroid/content/Context;", "k", "Landroid/content/Context;", "context", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/wearable/linkservice/sdk/Node;", "activeNode", CmcdData.OBJECT_TYPE_MANIFEST, "currentNode", "Lcom/oplus/aiunit/vision/u9d;", "Lcom/oplus/aiunit/vision/u9d;", "oafControl", "com/oplus/aiunit/vision/ey9$b", "Lcom/oplus/aiunit/vision/ey9$b;", "handler", "oafhost_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
/* loaded from: classes10.dex */
public final class ey9 implements u9d.c {

    @NotNull
    public static final ey9 i;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final String TAG;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Context context;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public static Node activeNode;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public static Node currentNode;

    /* renamed from: n, reason: from kotlin metadata */
    @SuppressLint({"StaticFieldLeak"})
    @NotNull
    public static final u9d oafControl;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final b handler;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/ey9$a", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectionCallback;", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;", "device", "", "reason", "", "onConnectionFailure", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;Ljava/lang/Throwable;)V", "Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectionInfo;", "connectionInfo", "onConnectionSuccess", "(Lcom/oplus/pantaconnect/sdk/connectionservice/connection/DisplayDevice;Lcom/oplus/pantaconnect/sdk/connectionservice/connection/GlobalDeviceConnectionInfo;)V", "oafhost_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements GlobalDeviceConnectionCallback {
        public final /* synthetic */ Node a;

        public a(Node node) {
            this.a = node;
        }

        @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.GlobalDeviceConnectionCallback
        public void onConnectionFailure(DisplayDevice device, Throwable reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            ey9.handler.removeMessages(1);
            Throwable cause = reason.getCause();
            f2b.g(ey9.TAG, "connect -> GlobalDeviceConnectionCallback#onConnectionFailure:" + reason + " => " + cause);
            int i = -1;
            if (cause instanceof ServerRemoteException) {
                ServerRemoteException serverRemoteException = (ServerRemoteException) cause;
                f2b.g(ey9.TAG, "connect -> GlobalDeviceConnectionCallback#onConnectionFailure:" + serverRemoteException.getCode() + " -> " + serverRemoteException.getMsg());
                if ((StringsKt.contains$default((CharSequence) serverRemoteException.getMsg(), (CharSequence) "bond reject", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) serverRemoteException.getMsg(), (CharSequence) "bond timeout", false, 2, (Object) null)) && ey9.s(ey9.i, this.a, false, 2, null)) {
                    f2b.g(ey9.TAG, "connect -> failure:" + serverRemoteException.getMsg() + "，notify iwatch reject pair by 156");
                    yc9.MessageApi.b(new MessageEvent(1, 156, null));
                    i = -10001;
                }
            }
            Node nodeC = bcd.c(this.a.getNodeId(), this.a.getDisplayName(), 9, this.a.getNodeId(), false, false);
            nodeC.putErrorCode(i);
            hp2.m().y(this.a.getNodeId(), nodeC, i + " onConnectionFailure", 1);
        }

        @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.GlobalDeviceConnectionCallback
        public void onConnectionInitiated(DisplayDevice displayDevice) {
            GlobalDeviceConnectionCallback.DefaultImpls.onConnectionInitiated(this, displayDevice);
        }

        @Override // com.oplus.pantaconnect.sdk.connectionservice.connection.GlobalDeviceConnectionCallback
        public void onConnectionSuccess(DisplayDevice device, GlobalDeviceConnectionInfo connectionInfo) {
            Intrinsics.checkNotNullParameter(device, "device");
            Intrinsics.checkNotNullParameter(connectionInfo, "connectionInfo");
            f2b.o(ey9.TAG, "connect -> GlobalDeviceConnectionCallback#onConnectionSuccess:" + (ey9.activeNode != null));
            ey9.i.r(this.a, true);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/ey9$b", "Landroid/os/Handler;", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "", "handleMessage", "(Landroid/os/Message;)V", "oafhost_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            f2b.o(ey9.TAG, "timeout checker -> oaf rsp timeout " + msg.what);
            if (ey9.currentNode != null) {
                hp2 hp2VarM = hp2.m();
                Node node = ey9.currentNode;
                Intrinsics.checkNotNull(node);
                hp2VarM.y(node.getNodeId(), ey9.currentNode, "time out", 1);
                ey9.currentNode = null;
            }
        }
    }

    static {
        ey9 ey9Var = new ey9();
        i = ey9Var;
        TAG = "IWatch";
        Application applicationB = jf8.b();
        Intrinsics.checkNotNullExpressionValue(applicationB, "getApplication(...)");
        context = applicationB;
        handler = new b(Looper.getMainLooper());
        PlatformInitialization.init$default(jf8.b(), null, 2, null);
        u9d oafController = OafHost.k(applicationB).j().getOafController();
        Intrinsics.checkNotNullExpressionValue(oafController, "getOafController(...)");
        oafControl = oafController;
        oafController.d(ey9Var);
    }

    public static final void p(final Node node, String str, boolean z) throws IOException {
        String str2 = TAG;
        f2b.o(str2, "disConnect " + d7b.a(node.getNodeId()) + "-> reason:" + str);
        Context context2 = context;
        j07.g(context2).e(node.getNodeId(), z);
        j07.g(context2).f(node.getNodeId(), str);
        String REASON_DEVICEINFO = j07.e;
        Intrinsics.checkNotNullExpressionValue(REASON_DEVICEINFO, "REASON_DEVICEINFO");
        if (StringsKt.startsWith$default(str, REASON_DEVICEINFO, false, 2, (Object) null)) {
            u9d u9dVar = oafControl;
            PeerAccessory peerAccessoryE = u9dVar.e(new Predicate() { // from class: com.oplus.aiunit.vision.by9
                @Override // androidx.core.util.Predicate
                public final boolean test(Object obj) {
                    return ey9.q(node, (PeerAccessory) obj);
                }
            });
            f2b.o(str2, "disConnect by accessorManager ->" + peerAccessoryE);
            if (peerAccessoryE != null) {
                u9dVar.f().disconnect(peerAccessoryE.getAddress(), peerAccessoryE.getTransportType());
                return;
            }
            return;
        }
        activeNode = null;
        String nodeId = node.getNodeId();
        Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
        DisplayDevice displayDevice = new DisplayDevice(nodeId, null, DeviceType.APPLE_WATCH, null, null, null, false, 0, null, 0, null, null, null, 8186, null);
        if (z) {
            boolean zUnbindDevice = ConnectionService.INSTANCE.create().unbindDevice(displayDevice.getProtocolDeviceId());
            f2b.o(str2, "disConnect " + d7b.a(node.getNodeId()) + "-> unbindDevice:" + zUnbindDevice);
        } else {
            displayDevice.closeConnection(new GlobalDeviceConnectOptions(ConnectionType.GATT, null, null, new DirectDecision(null, null, null, null, node.getExtra().getString(Node.I_TAG), null, null, node.getExtra().getString("key"), null, null, 879, null), 6, null));
        }
        b bVar = handler;
        bVar.removeMessages(1);
        bVar.sendEmptyMessageDelayed(1, 22000L);
    }

    public static final boolean q(Node node, PeerAccessory peerAccessory) {
        return StringsKt.equals(ByteUtils.byteToString(peerAccessory.getDeviceId()), node.getNodeId(), true);
    }

    public static /* synthetic */ boolean s(ey9 ey9Var, Node node, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return ey9Var.r(node, z);
    }

    public static final boolean t(Node node, PeerAccessory peerAccessory) {
        return StringsKt.equals(ByteUtils.byteToString(peerAccessory.getDeviceId()), node.getNodeId(), true);
    }

    @Override // com.oplus.aiunit.vision.u9d.c
    public void a(@NotNull PeerAccessory accessory) {
        Intrinsics.checkNotNullParameter(accessory, "accessory");
        if (activeNode == null) {
            f2b.o(TAG, "onAccessoryConnect -> ignore because no activeNode -> " + accessory.getName());
            return;
        }
        String strByteToString = ByteUtils.byteToString(accessory.getDeviceId());
        Intrinsics.checkNotNullExpressionValue(strByteToString, "byteToString(...)");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = strByteToString.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = TAG;
        f2b.c(str, "onAccessoryConnect -> " + accessory.getName() + " dxd:" + lowerCase);
        Node node = activeNode;
        if (StringsKt.equals(lowerCase, node != null ? node.getNodeId() : null, true)) {
            currentNode = activeNode;
            handler.removeMessages(1);
            f2b.o(str, "onAccessoryConnect -> notifyConnected " + d7b.a(lowerCase));
            Node node2 = activeNode;
            Intrinsics.checkNotNull(node2);
            String nodeId = node2.getNodeId();
            Node nodeC = bcd.c(nodeId, accessory.getName(), 9, nodeId, true, false);
            nodeC.putAddress(accessory.getAddress());
            hp2.m().v(nodeId, nodeC, 1, 0, "OAF Conn");
        }
    }

    @Override // com.oplus.aiunit.vision.u9d.c
    public void d(@NotNull PeerAccessory accessory) {
        Intrinsics.checkNotNullParameter(accessory, "accessory");
        if (activeNode == null) {
            return;
        }
        f2b.c(TAG, "onAccessoryKscError -> " + accessory.getName());
    }

    @Override // com.oplus.aiunit.vision.u9d.c
    public void e(@NotNull PeerAccessory accessory, int code) {
        Intrinsics.checkNotNullParameter(accessory, "accessory");
        if (currentNode == null) {
            f2b.c(TAG, "onAccessoryDisconnect -> ignore no currentNode -> " + accessory.getName());
            return;
        }
        String strByteToString = ByteUtils.byteToString(accessory.getDeviceId());
        Intrinsics.checkNotNullExpressionValue(strByteToString, "byteToString(...)");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = strByteToString.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = TAG;
        f2b.c(str, "onAccessoryDisconnect -> " + accessory.getName() + " dxd:" + lowerCase);
        Node node = currentNode;
        if (StringsKt.equals(lowerCase, node != null ? node.getNodeId() : null, true)) {
            handler.removeMessages(1);
            f2b.o(str, "onAccessoryDisconnect -> notifyDisConnected");
            Node node2 = currentNode;
            Intrinsics.checkNotNull(node2);
            node2.putErrorCode(code);
            hp2 hp2VarM = hp2.m();
            Node node3 = currentNode;
            Intrinsics.checkNotNull(node3);
            hp2VarM.y(node3.getNodeId(), currentNode, String.valueOf(code), 1);
            currentNode = null;
        }
    }

    @Override // com.oplus.aiunit.vision.u9d.c
    public void g(@NotNull List<PeerAccessory> connectedAccessories) {
        String nodeId;
        Intrinsics.checkNotNullParameter(connectedAccessories, "connectedAccessories");
        if ((activeNode == null && currentNode == null) || connectedAccessories.size() < 1) {
            f2b.c(TAG, "onAccessoryCrash -> ignore no activeNode no currentNode");
            return;
        }
        handler.removeMessages(1);
        Node node = activeNode;
        if (node == null || (nodeId = node.getNodeId()) == null) {
            Node node2 = currentNode;
            nodeId = node2 != null ? node2.getNodeId() : null;
        }
        f2b.o(TAG, "onAccessoryCrash -> notifyDisConnected");
        hp2 hp2VarM = hp2.m();
        Node node3 = activeNode;
        if (node3 == null) {
            node3 = currentNode;
        }
        hp2VarM.y(nodeId, node3, "oaf crash", 1);
        try {
            AccessoryManager accessoryManagerF = oafControl.f();
            Intrinsics.checkNotNull(nodeId);
            byte[] bytes = nodeId.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            accessoryManagerF.checkKscExist(bytes);
        } catch (Exception e) {
            f2b.o(TAG, "connect checkKscExist error -> " + e);
        }
        Node node4 = activeNode;
        if (node4 == null) {
            node4 = currentNode;
            Intrinsics.checkNotNull(node4);
        }
        n(node4, false, "onAccessoryCrash");
    }

    public final void n(@NotNull Node node, boolean createBond, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(reason, "reason");
        String str = TAG;
        f2b.o(str, "connect " + d7b.a(node.getNodeId()) + "-> reason:" + reason);
        f2b.c(str, "connect -> reason:" + reason + " deviceId:" + node.getNodeId() + " extra:" + node.getExtra() + " ");
        activeNode = node;
        currentNode = node;
        Context context2 = context;
        j07.g(context2).c(node.getNodeId(), createBond);
        j07.g(context2).d(node.getNodeId(), reason);
        b bVar = handler;
        bVar.removeMessages(1);
        String nodeId = node.getNodeId();
        Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
        new DisplayDevice(nodeId, null, DeviceType.APPLE_WATCH, null, null, null, false, 0, null, 0, null, null, null, 8186, null).requestConnection(new GlobalDeviceConnectOptions(ConnectionType.GATT, null, null, new DirectDecision(null, null, null, null, node.getExtra().getString(Node.I_TAG), null, null, node.getExtra().getString("key"), null, null, 879, null), 6, null), new a(node));
        bVar.sendEmptyMessageDelayed(1, 44000L);
    }

    public final void o(@NotNull final Node node, final boolean removeBound, @NotNull final String reason) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(reason, "reason");
        ThreadUtils.doInBackground("iwatch", new Runnable() { // from class: com.oplus.aiunit.vision.ay9
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                ey9.p(node, reason, removeBound);
            }
        });
    }

    public final boolean r(final Node node, boolean notify) {
        PeerAccessory peerAccessoryE = oafControl.e(new Predicate() { // from class: com.oplus.aiunit.vision.cy9
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return ey9.t(node, (PeerAccessory) obj);
            }
        });
        if (peerAccessoryE == null) {
            return false;
        }
        handler.removeMessages(1);
        String nodeId = node.getNodeId();
        String str = TAG;
        f2b.o(str, "findConnectedAccessory -> already connected:" + nodeId);
        if (notify) {
            Node nodeC = bcd.c(nodeId, peerAccessoryE.getName(), 9, nodeId, true, false);
            f2b.o(str, "findConnectedAccessory -> already connected -> notify connected:" + nodeId + " => " + d7b.a(peerAccessoryE.getAddress()));
            nodeC.putAddress(peerAccessoryE.getAddress());
            hp2.m().v(nodeId, nodeC, 1, 0, "PTC Conn");
        }
        return true;
    }
}
