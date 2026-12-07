package com.oplus.wearable.linkservice;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.eo7;
import com.oplus.aiunit.vision.ive;
import com.oplus.aiunit.vision.j6c;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.p6p;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.t6p;
import com.oplus.aiunit.vision.v6p;
import com.oplus.aiunit.vision.wz3;
import com.oplus.aiunit.vision.xua;
import com.oplus.aiunit.vision.yuh;
import com.oplus.aiunit.vision.yx1;
import com.oplus.aiunit.vision.zr5;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.IWearableCallback;
import com.oplus.wearable.linkservice.sdk.IWearableListener;
import com.oplus.wearable.linkservice.sdk.IWearableService;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.OnResultCallback;
import com.oplus.wearable.linkservice.sdk.common.IRemoveBoundCallback;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.common.Module;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class WearableApiManager {
    public static WearableApiManager c;
    public static WearableServiceImpl d;
    public final Context a;
    public int b = 0;

    public final class WearableServiceImpl extends IWearableService.Stub {
        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public void addListener(String str, IWearableListener iWearableListener) throws RemoteException {
            if (v6p.b(WearableApiManager.this.a, "com.heytap.wearable.linkservice.international.permission.WEARABLE", str)) {
                WearableApiManager.this.k(str, iWearableListener);
                return;
            }
            r6p.b("Olink", "addListener: check permission failed " + str);
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public void cancelFile(String str, String str2) throws RemoteException {
            eo7.e().b(str2);
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public void connect(String str, Node node, boolean z) throws RemoteException {
            if (!yx1.a.l()) {
                r6p.b("Olink", "connect: no bt permission ");
                return;
            }
            if (v6p.b(WearableApiManager.this.a, "com.heytap.wearable.linkservice.international.permission.WEARABLE", str)) {
                WearableApiManager.this.l(str, node, z);
                return;
            }
            r6p.b("Olink", "connect: check permission failed " + str);
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public void createBond(String str, Node node, byte[] bArr) throws RemoteException {
            if (!yx1.a.l()) {
                r6p.b("Olink", "createBond: no bt permission ");
                return;
            }
            if (v6p.b(WearableApiManager.this.a, "com.heytap.wearable.linkservice.international.permission.WEARABLE", str)) {
                WearableApiManager.this.o(str, node, bArr);
                return;
            }
            r6p.b("Olink", "createBond: check permission failed " + str);
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public void disconnect(String str, Node node) throws RemoteException {
            if (!yx1.a.l()) {
                r6p.b("Olink", "disconnect: no bt permission ");
                return;
            }
            if (v6p.b(WearableApiManager.this.a, "com.heytap.wearable.linkservice.international.permission.WEARABLE", str)) {
                WearableApiManager.this.p(str, node);
                return;
            }
            r6p.b("Olink", "disconnect: check permission failed " + str);
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public List<Node> getBondNodes(String str) throws RemoteException {
            if (!yx1.a.l()) {
                r6p.b("Olink", "getBondNodes: no bt permission ");
                return new ArrayList();
            }
            if (!v6p.b(WearableApiManager.this.a, "com.heytap.wearable.linkservice.international.permission.WEARABLE", str)) {
                return new ArrayList();
            }
            List<Node> listR = WearableApiManager.this.r();
            r6p.a("Olink", "getBondNodes: callerPackage=" + str + " nodes=" + listR.size());
            return listR;
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public void getBondNodesOfWearOS(String str, OnResultCallback onResultCallback) throws RemoteException {
            if (!v6p.b(WearableApiManager.this.a, "com.heytap.wearable.linkservice.international.permission.WEARABLE", str)) {
                onResultCallback.onFailure("Not has permission:com.heytap.wearable.linkservice.international.permission.WEARABLE");
                return;
            }
            try {
                zr5.k().getBondNodesOfWearOS(onResultCallback);
            } catch (Exception e) {
                if (onResultCallback != null) {
                    onResultCallback.onFailure("e " + e);
                }
            }
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public List<Node> getConnectedNodes(String str) throws RemoteException {
            if (!v6p.b(WearableApiManager.this.a, "com.heytap.wearable.linkservice.international.permission.WEARABLE", str)) {
                return new ArrayList();
            }
            try {
                return WearableApiManager.this.s();
            } catch (Exception e) {
                r6p.b("Olink", "getConnectedNodes: e " + e);
                return new ArrayList();
            }
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public void getConnectedNodesOfWearOS(String str, OnResultCallback onResultCallback) throws RemoteException {
            if (!v6p.b(WearableApiManager.this.a, "com.heytap.wearable.linkservice.international.permission.WEARABLE", str)) {
                onResultCallback.onFailure("Not has permission:com.heytap.wearable.linkservice.international.permission.WEARABLE");
                return;
            }
            try {
                zr5.k().getConnectedNodesOfWearOS(onResultCallback);
            } catch (Exception e) {
                if (onResultCallback != null) {
                    onResultCallback.onFailure("e " + e);
                }
            }
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public String getWearOSNodeIdByMac(String str, String str2) throws RemoteException {
            if (!v6p.b(WearableApiManager.this.a, "com.heytap.wearable.linkservice.international.permission.WEARABLE", str)) {
                r6p.b("Olink", "getWearOSNodeIdByMac: check permission failed " + str);
                return null;
            }
            String nodeIdByMacCached = zr5.k().getNodeIdByMacCached(str2);
            r6p.a("Olink", "getWearOSNodeIdByMac: " + Binder.getCallingPid() + " " + d7b.a(str2) + " " + nodeIdByMacCached);
            return nodeIdByMacCached;
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public FileTransferTask olinkSendFile(String str, FileTransferTask fileTransferTask) {
            return eo7.e().l(str, fileTransferTask.getNodeId(), fileTransferTask);
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public boolean receiveFile(String str, int i, String str2, String str3, String str4) throws RemoteException {
            return eo7.e().h(i, str2, str3, str4);
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public void rejectFile(String str, String str2) throws RemoteException {
            eo7.e().j(str2);
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public void removeBond(String str, Node node, IRemoveBoundCallback iRemoveBoundCallback) throws RemoteException {
            if (!yx1.a.l()) {
                r6p.b("Olink", "removeBond: no bt permission ");
                return;
            }
            if (v6p.b(WearableApiManager.this.a, "com.heytap.wearable.linkservice.international.permission.WEARABLE", str)) {
                WearableApiManager.this.z(str, node, iRemoveBoundCallback);
                return;
            }
            r6p.b("Olink", "connect: check permission failed " + str);
            if (iRemoveBoundCallback != null) {
                iRemoveBoundCallback.onDeviceRemovalFailed(node.getNodeId(), -1);
            }
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public void removeListener(String str, IWearableListener iWearableListener) throws RemoteException {
            if (v6p.b(WearableApiManager.this.a, "com.heytap.wearable.linkservice.international.permission.WEARABLE", str)) {
                WearableApiManager.this.A(str, iWearableListener);
                return;
            }
            r6p.b("Olink", "removeListener: check permission failed " + str);
        }

        @Override // com.oplus.wearable.linkservice.sdk.IWearableService
        public boolean sendMessage(String str, String str2, MessageEvent messageEvent, IWearableCallback iWearableCallback) throws RemoteException {
            if (v6p.b(WearableApiManager.this.a, "com.heytap.wearable.linkservice.international.permission.WEARABLE", str)) {
                return WearableApiManager.this.B(str, str2, messageEvent, iWearableCallback);
            }
            r6p.b("Olink", "sendMessage: check permission failed " + str);
            return false;
        }

        private WearableServiceImpl() {
        }
    }

    public WearableApiManager(Context context) {
        this.a = context.getApplicationContext();
    }

    public static WearableApiManager v(Context context) {
        if (c == null) {
            synchronized (WearableApiManager.class) {
                try {
                    if (c == null) {
                        c = new WearableApiManager(context);
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public final void A(String str, IWearableListener iWearableListener) {
        r6p.d("Olink", "removeListener: " + str);
        t6p.l().C(str, iWearableListener);
    }

    public final boolean B(String str, String str2, MessageEvent messageEvent, IWearableCallback iWearableCallback) {
        if (TextUtils.isEmpty(str2)) {
            r6p.k("Olink", "sendMessage: mac is empty");
            return false;
        }
        ModuleInfo moduleInfoH = p6p.k().h(str2);
        if (moduleInfoH != null) {
            return j6c.d().i(moduleInfoH, str, messageEvent, iWearableCallback, messageEvent.getPriority().getPriority());
        }
        r6p.a("Olink", "sendMessage: not find node for " + str2);
        return false;
    }

    public final void k(String str, IWearableListener iWearableListener) {
        if (iWearableListener == null) {
            r6p.b("Olink", "addListener: listener is null, " + str);
            return;
        }
        r6p.d("Olink", "addListener: " + str + "#" + Integer.toHexString(iWearableListener.asBinder().hashCode()));
        t6p.l().i(str, iWearableListener);
    }

    public final void l(String str, Node node, boolean z) {
        if (node != null) {
            r6p.d("Olink", "connect: callerPackage=" + str + "\u3000" + node + " auto=" + z);
            DeviceInfo deviceInfoT = t(node);
            p6p.k().o(deviceInfoT);
            zr5.k().connectDevice(deviceInfoT, z, false, null);
        }
    }

    public final void m() {
        if (((Boolean) ive.a(this.a, "key_convert_db", Boolean.TRUE)).booleanValue()) {
            try {
                xua.c().a();
            } catch (Exception e) {
                r6p.k("Olink", "convertNotEncodeDbIfNeed: exception " + e);
                return;
            }
        }
        ive.b(this.a, "key_convert_db", Boolean.FALSE);
    }

    public final ModuleInfo n(Node node, Module module, boolean z) {
        if (module == null) {
            return null;
        }
        ModuleInfo moduleInfo = new ModuleInfo();
        moduleInfo.setNodeId(node.getNodeId());
        moduleInfo.setConnectionType(module.getConnectionType());
        moduleInfo.setMacAddress(module.getMacAddress());
        moduleInfo.setMainModule(z);
        return moduleInfo;
    }

    public final void o(String str, Node node, byte[] bArr) {
        if (node != null) {
            r6p.d("Olink", "createBond: callerPackage=" + str + "\u3000" + node);
            DeviceInfo deviceInfoT = t(node);
            p6p.k().o(deviceInfoT);
            zr5.k().connectDevice(deviceInfoT, true, true, bArr);
        }
    }

    public final void p(String str, Node node) {
        if (node != null) {
            r6p.d("Olink", "disconnect: callerPackage=" + str + "\u3000" + node);
            DeviceInfo deviceInfoT = t(node);
            p6p.k().f(deviceInfoT);
            zr5.k().disconnectDevice(deviceInfoT);
        }
    }

    public void q(PrintWriter printWriter, String[] strArr) {
        if (r6p.g()) {
            p6p.k().g(printWriter, strArr);
            zr5.k().dump(printWriter, strArr);
            t6p.l().j(printWriter, strArr);
            printWriter.flush();
        }
    }

    public final List<Node> r() {
        if (!yx1.a.l()) {
            r6p.b("Olink", "getBondNodes: no bt permission ");
            return new ArrayList();
        }
        List<DeviceInfo> listH = yuh.g().h();
        ArrayList arrayList = new ArrayList();
        Iterator<DeviceInfo> it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toNode());
        }
        return arrayList;
    }

    public final List<Node> s() {
        Collection<DeviceInfo> collectionJ = p6p.k().j();
        ArrayList arrayList = new ArrayList();
        Iterator<DeviceInfo> it = collectionJ.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toNode());
        }
        return arrayList;
    }

    public final DeviceInfo t(Node node) {
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setBleConnectTimeout(DeviceInfo.GATT_CONNECT_LONG_TIMEOUT);
        deviceInfo.setBleRetryCount(1);
        deviceInfo.setNodeId(node.getNodeId());
        deviceInfo.setMainModuleInfo(n(node, node.getMainModule(), true));
        deviceInfo.setStubModuleInfo(n(node, node.getStubModule(), false));
        return deviceInfo;
    }

    public IWearableService.Stub u() {
        r6p.d("Olink", "getBinder: ");
        if (d == null) {
            d = new WearableServiceImpl();
        }
        return d;
    }

    public synchronized void w() {
        int i = this.b + 1;
        this.b = i;
        if (i != 1) {
            r6p.d("Olink", "init: inited=" + this.b);
            return;
        }
        r6p.e(!ml0.s());
        r6p.d("Olink", "onCreate: " + this + " start ver:br:wsw/release_overseas#87dd492");
        xua.c().d(this.a);
        m();
        wz3.f().h(new e93());
        zr5.k().initialize(this.a);
        t6p.l().q(this.a);
        p6p.k().l(this.a);
        eo7.e().f(this.a);
        j6c.d().f(this.a);
        x();
    }

    @SuppressLint({"WrongConstant"})
    public final void x() {
        Intent intent = new Intent("com.heytap.wearable.linkservice.international.action.BOOT");
        intent.setPackage(this.a.getPackageName());
        this.a.sendBroadcast(intent, "com.heytap.wearable.linkservice.international.permission.WEARABLE");
    }

    public synchronized void y() {
        int i = this.b - 1;
        this.b = i;
        if (i != 0) {
            r6p.d("Olink", "release: inited=" + this.b);
            return;
        }
        p6p.k().q();
        t6p.l().A();
        j6c.d().h();
        eo7.e().k();
        zr5.k().release(this.a);
    }

    public final void z(String str, Node node, IRemoveBoundCallback iRemoveBoundCallback) {
        if (node != null) {
            r6p.d("Olink", "removeBond: callerPackage=" + str + "\u3000" + d7b.a(node.getNodeId()));
            DeviceInfo deviceInfoT = t(node);
            p6p.k().f(deviceInfoT);
            yuh.g().a(node.getNodeId());
            zr5.k().disconnectDevice(deviceInfoT);
            zr5.k().forgetDevice(deviceInfoT, iRemoveBoundCallback);
        }
    }
}
