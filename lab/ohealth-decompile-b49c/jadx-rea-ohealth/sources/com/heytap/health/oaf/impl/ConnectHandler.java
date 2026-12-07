package com.heytap.health.oaf.impl;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.accessory.accessorymanager.AccessoryManager;
import com.heytap.accessory.bean.PeerAccessory;
import com.heytap.accessory.bean.ServiceProfile;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.im8;
import com.oplus.aiunit.vision.j07;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.u9d;
import com.oplus.aiunit.vision.w9d;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.Module;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class ConnectHandler extends BaseConnectHandler {
    private static final String TAG = "ConnectHandler";
    private final u9d mOafController = new u9d();

    private boolean isNodeConnected(Node node) {
        if (node == null) {
            return false;
        }
        Module mainModule = node.getMainModule();
        Module stubModule = node.getStubModule();
        if (mainModule == null || mainModule.getState() != 2) {
            return stubModule != null && stubModule.getState() == 2;
        }
        return true;
    }

    public void associateWearOSNodeId(String str, String str2) {
        w9d device = getDevice(str);
        String strA = d7b.a(str);
        r6p.d(TAG, "associateWearOSNodeId nodeId:" + strA + " wearosId:" + str2);
        if (device != null) {
            device.r(str2);
            return;
        }
        r6p.b(TAG, "associateWearOSNodeId not find " + strA);
    }

    public void connect(String str, boolean z, boolean z2, boolean z3) {
        r6p.a(TAG, "connect: ");
        w9d device = getDevice(str);
        if (device == null) {
            r6p.b(TAG, "connect: device is null");
        } else if (z3 && isDeviceInConnecting(str)) {
            r6p.k(TAG, "connect: device is in paring, ignore this connect call");
        } else {
            device.t(z, z2);
        }
    }

    public void connectForInnerRetry(String str, String str2, boolean z) {
        r6p.d(TAG, "notifyRetry mac=" + d7b.a(str) + " reason=" + str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        w9d device = getDevice(str);
        if (device == null) {
            r6p.d(TAG, "connectForRetry: device is null");
        } else {
            j07.g(this.mContext).d(str, str2);
            device.v(false, z, true, str2);
        }
    }

    public void connectForOaf(String str, boolean z) {
        byte[] bArrB;
        w9d w9dVar = null;
        try {
            bArrB = im8.b(str);
        } catch (Exception unused) {
            bArrB = null;
        }
        if (bArrB == null || bArrB.length <= 0) {
            r6p.d(TAG, "connectForOaf: remoteDeviceId parse error");
            return;
        }
        Iterator<Map.Entry<String, w9d>> it = getAllDevice().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            w9d value = it.next().getValue();
            if (Arrays.equals(value.E(), bArrB)) {
                w9dVar = value;
                break;
            }
        }
        if (w9dVar != null) {
            j07.g(this.mContext).d(w9dVar.C(), "oaf");
            w9dVar.v(false, z, false, "oaf");
        } else {
            r6p.k(TAG, "connectForOaf: device is null " + str);
        }
    }

    public void disconnect(Context context, String str) {
        removeFromConnectingSet(str);
        w9d device = getDevice(str);
        if (device != null) {
            removeBondingDevice(device);
            device.z(context, false);
        } else {
            r6p.k(TAG, "disconnect: not find device " + d7b.a(str));
        }
    }

    public List<ServiceProfile> getAvailableServices(PeerAccessory peerAccessory) {
        AccessoryManager accessoryManagerF = this.mOafController.f();
        if (accessoryManagerF == null) {
            return null;
        }
        return accessoryManagerF.getAvailableServices(peerAccessory.getId());
    }

    public List<Node> getBoundedPeerAccessory() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, w9d>> it = getAllDevice().entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue().F());
        }
        return arrayList;
    }

    public List<PeerAccessory> getConnectedAccessories() {
        return this.mOafController.f().getConnectedAccessories();
    }

    public List<Node> getConnectedNode() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, w9d>> it = getAllDevice().entrySet().iterator();
        while (it.hasNext()) {
            w9d value = it.next().getValue();
            Node nodeF = value.F();
            if (value.J()) {
                if (!isNodeConnected(nodeF)) {
                    r6p.b(TAG, "getConnectedNode: " + Integer.toHexString(nodeF.hashCode()) + " " + nodeF);
                }
                arrayList.add(nodeF);
            } else {
                r6p.d(TAG, "getConnectedAccessories: not connect " + d7b.a(value.C()));
            }
        }
        return arrayList;
    }

    public int getRunMode(String str) {
        if (str == null) {
            r6p.k(TAG, "getRunMode: mac is null");
            return 0;
        }
        w9d device = getDevice(str);
        if (device != null) {
            return device.H();
        }
        r6p.k(TAG, "getRunMode: not find device mac=" + d7b.a(str));
        return 0;
    }

    public void init(Context context) {
        super.init(context, this.mOafController);
        this.mOafController.i(context);
    }

    public boolean isOafConnect(String str) {
        return getAllDevice().containsKey(str);
    }

    public boolean isSupportDynamicRegisterAgent() {
        return this.mOafController.f().isSupportDynamicRegisterAgent();
    }

    public void onAgentReportDisconnect(String str) {
        w9d device = getDevice(str);
        if (device != null && device.J()) {
            device.A();
        }
    }

    @Override // com.heytap.health.oaf.impl.BaseConnectHandler
    public void onDeviceKscPairFailed(String str) {
        r6p.d(TAG, "onDeviceKscPairFailed: mac=" + d7b.a(str));
        w9d device = getDevice(str);
        if (device == null) {
            r6p.k(TAG, "onDevicePaired: device is null");
        } else {
            device.L();
        }
    }

    @Override // com.heytap.health.oaf.impl.BaseConnectHandler
    /* renamed from: onDeviceKscPaired */
    public void lambda$handlePairConnectedSuccess$0(String str, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        r6p.d(TAG, "onDeviceKscPaired: mac=" + d7b.a(str) + " localDeviceId=" + d7b.a(im8.a(bArr)) + " remoteDeviceId=" + d7b.a(im8.a(bArr2)) + " ksc=" + d7b.a(im8.a(bArr4)));
        w9d device = getDevice(str);
        if (device == null) {
            r6p.k(TAG, "onDevicePaired: device is null");
        } else {
            device.S(bArr, bArr2, bArr3, bArr4);
            connect(str, true, true, false);
        }
    }

    @Override // com.heytap.health.oaf.impl.BaseConnectHandler
    public void release() {
        super.release();
    }

    public void shieldAutoConnect(PrintWriter printWriter, boolean z) {
        Iterator<w9d> it = getAllDevice().values().iterator();
        while (it.hasNext()) {
            it.next().U(printWriter, z);
        }
    }

    public void triggerAllDeviceOnce(String str) {
        Iterator<w9d> it = getAllDevice().values().iterator();
        while (it.hasNext()) {
            connectForInnerRetry(it.next().C(), str, false);
        }
    }
}
