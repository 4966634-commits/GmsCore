package com.oplus.wearable.linkservice.transport.gms;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.compose.foundation.BasicTooltipDefaults;
import com.google.android.clockwork.companion.partnerapi.DeviceRemovalCallback;
import com.google.android.gms.wearable.CapabilityInfo;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.ir9;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.kz0;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nb8;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nx1;
import com.oplus.aiunit.vision.qgd;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.sy3;
import com.oplus.aiunit.vision.tfd;
import com.oplus.aiunit.vision.u9e;
import com.oplus.aiunit.vision.wz3;
import com.oplus.aiunit.vision.yw1;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.OnResultCallback;
import com.oplus.wearable.linkservice.sdk.common.IRemoveBoundCallback;
import com.oplus.wearable.linkservice.sdk.common.Module;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import com.oplus.wearable.linkservice.transport.gms.GMSProxy;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

@Keep
/* loaded from: classes12.dex */
public class GMSProxy implements ir9 {
    private static final String CAPABILITY_WATCH_NAME = "heytap/watch/capability";
    private static final String EXTRA_BOND_NODES = "extra_bond_nodes";
    private static final String EXTRA_CONNECTED_NODES = "extra_connected_nodes";
    private static final int MAX_RETRY_TIME = 4;
    private static final int REMOVE_DEVICE_FAIL = -1;
    private static final int SINGLE_TIME_OUT = 1500;
    private static final String TAG = "GMSProxy";
    private final Set<yw1> mBtDataReceivingCallbacks;
    private final Set<sy3> mConnectionStateListeners;
    private final Map<String, com.oplus.wearable.linkservice.transport.gms.c> mConnectionWrappers = new ConcurrentHashMap();
    private Context mContext = null;
    private c mDeviceConnectionChangedListener = new a();
    private d mDataReceivedCallback = new b();
    private final ExecutorService mExecutorService = iw8.e(TAG);

    public class a implements c {
        public a() {
        }

        @Override // com.oplus.wearable.linkservice.transport.gms.GMSProxy.c
        public void a(@NonNull DeviceInfo deviceInfo) {
            r6p.d(GMSProxy.TAG, "onDeviceConnected: ");
            GMSProxy.this.notifyDeviceConnected(deviceInfo);
        }

        @Override // com.oplus.wearable.linkservice.transport.gms.GMSProxy.c
        public void b(@NonNull DeviceInfo deviceInfo) {
            r6p.d(GMSProxy.TAG, "onDeviceDisconnected: ");
            GMSProxy.this.notifyDeviceDisconnected(deviceInfo);
        }
    }

    public class b implements d {
        public b() {
        }

        @Override // com.oplus.wearable.linkservice.transport.gms.GMSProxy.d
        public void a(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var) {
            GMSProxy.this.notifyMessageReceived(moduleInfo, kz0Var);
        }

        @Override // com.oplus.wearable.linkservice.transport.gms.GMSProxy.d
        public void b(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var) {
            GMSProxy.this.notifyFileReceived(moduleInfo, kz0Var);
        }
    }

    public interface c {
        void a(@NonNull DeviceInfo deviceInfo);

        void b(@NonNull DeviceInfo deviceInfo);
    }

    public interface d {
        void a(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var);

        void b(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var);
    }

    public GMSProxy(Set<sy3> set, Set<yw1> set2) {
        this.mConnectionStateListeners = set;
        this.mBtDataReceivingCallbacks = set2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getBondNodes, reason: merged with bridge method [inline-methods] */
    public void lambda$getBondNodesOfWearOS$1(final OnResultCallback onResultCallback) {
        r6p.d(TAG, "getBondNodes:");
        nkm<CapabilityInfo> capability = Wearable.getCapabilityClient(this.mContext).getCapability(CAPABILITY_WATCH_NAME, 0);
        capability.f(new qgd() { // from class: com.oplus.aiunit.vision.hb8
            @Override // com.oplus.aiunit.vision.qgd
            public final void onSuccess(Object obj) {
                this.a.lambda$getBondNodes$3(onResultCallback, (CapabilityInfo) obj);
            }
        });
        capability.d(new tfd() { // from class: com.oplus.aiunit.vision.ib8
            @Override // com.oplus.aiunit.vision.tfd
            public final void onFailure(Exception exc) {
                GMSProxy.i(onResultCallback, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getConnectedNodes, reason: merged with bridge method [inline-methods] */
    public void lambda$getConnectedNodesOfWearOS$0(OnResultCallback onResultCallback) {
        r6p.d(TAG, "getConnectedNodes:");
        ArrayList<Node> nodeParcelables = getNodeParcelables(getConnectedNodes());
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(EXTRA_CONNECTED_NODES, nodeParcelables);
        try {
            onResultCallback.onSuccess(bundle);
        } catch (RemoteException e) {
            r6p.b(TAG, "getConnectedNodes:" + e.getMessage());
        }
    }

    private synchronized com.oplus.wearable.linkservice.transport.gms.c getDeviceConnectionWrapper(Context context, DeviceInfo deviceInfo) {
        String nodeId = deviceInfo.getNodeId();
        com.oplus.wearable.linkservice.transport.gms.c cVar = this.mConnectionWrappers.get(nodeId);
        if (cVar != null) {
            cVar.z(deviceInfo);
            return cVar;
        }
        com.oplus.wearable.linkservice.transport.gms.c cVar2 = new com.oplus.wearable.linkservice.transport.gms.c(context, deviceInfo);
        cVar2.t(this.mDataReceivedCallback);
        cVar2.registerDeviceConnectionChangedListener(this.mDeviceConnectionChangedListener);
        cVar2.q();
        this.mConnectionWrappers.put(nodeId, cVar2);
        return cVar2;
    }

    private DeviceInfo getDeviceInfoFromNode(com.google.android.gms.wearable.Node node) {
        if (node == null) {
            r6p.b(TAG, "getDeviceInfoFromNode: Node is Null");
            return null;
        }
        String displayName = node.getDisplayName();
        String id = node.getId();
        if (TextUtils.isEmpty(displayName) || TextUtils.isEmpty(id)) {
            return null;
        }
        DeviceInfo deviceInfo = new DeviceInfo();
        ModuleInfo moduleInfo = new ModuleInfo();
        moduleInfo.setState(2);
        moduleInfo.setConnectionType(5);
        moduleInfo.setNodeId(id);
        moduleInfo.setMacAddress(id);
        deviceInfo.setDisplayName(displayName);
        deviceInfo.setNodeId(id);
        deviceInfo.setMainModuleInfo(moduleInfo);
        return deviceInfo;
    }

    private ArrayList<Node> getNodeParcelables(Collection<com.google.android.gms.wearable.Node> collection) {
        ArrayList<Node> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        Iterator<com.google.android.gms.wearable.Node> it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().getId());
        }
        Map<String, String> mapF = e.d().f(arrayList2, BasicTooltipDefaults.TooltipDuration, 4);
        for (com.google.android.gms.wearable.Node node : collection) {
            r6p.a(TAG, "getNodes: Node:" + node.toString());
            String str = mapF.get(node.getId());
            if (TextUtils.isEmpty(str)) {
                r6p.b(TAG, "getNodeParcelables: not find mac " + node);
            } else {
                Node node2 = new Node(str);
                node2.setDisplayName(node.getDisplayName());
                Module module = new Module();
                module.setMacAddress(str);
                module.setNodeId(str);
                module.setConnectionType(5);
                node2.setMainModule(module);
                arrayList.add(node2);
            }
        }
        return arrayList;
    }

    private Set<com.google.android.gms.wearable.Node> getNodesOfWatch() {
        try {
            return ((CapabilityInfo) mmm.a(Wearable.getCapabilityClient(this.mContext).getCapability(CAPABILITY_WATCH_NAME, 0))).getNodes();
        } catch (InterruptedException | ExecutionException e) {
            r6p.b(TAG, "getNodesOfWatch: Exception:" + e.toString());
            return new HashSet();
        }
    }

    public static /* synthetic */ void i(OnResultCallback onResultCallback, Exception exc) {
        try {
            onResultCallback.onFailure(exc.getMessage());
        } catch (RemoteException e) {
            r6p.b(TAG, "onFailure: RemoteException:" + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$forgetDevice$2(String str, DeviceRemovalCallback deviceRemovalCallback, IRemoveBoundCallback iRemoveBoundCallback, String str2) {
        try {
            if (u9e.e(this.mContext, str, deviceRemovalCallback)) {
                if (iRemoveBoundCallback != null) {
                    iRemoveBoundCallback.onDeviceRemovalSucceeded(str2);
                }
            } else if (iRemoveBoundCallback != null) {
                iRemoveBoundCallback.onDeviceRemovalFailed(str2, -1);
            }
        } catch (RemoteException e) {
            r6p.b(TAG, "forgetDevice " + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getBondNodes$3(OnResultCallback onResultCallback, CapabilityInfo capabilityInfo) {
        Set<com.google.android.gms.wearable.Node> nodes = capabilityInfo.getNodes();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(EXTRA_BOND_NODES, getNodeParcelables(nodes));
        try {
            onResultCallback.onSuccess(bundle);
        } catch (RemoteException e) {
            r6p.b(TAG, "onSuccess: RemoteException:" + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDeviceConnected(DeviceInfo deviceInfo) {
        r6p.d(TAG, "notifyDeviceConnected: device:" + deviceInfo.toString());
        getDeviceConnectionWrapper(this.mContext, deviceInfo);
        Iterator<sy3> it = this.mConnectionStateListeners.iterator();
        while (it.hasNext()) {
            it.next().a(deviceInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDeviceDisconnected(DeviceInfo deviceInfo) {
        r6p.d(TAG, "notifyDeviceDisconnected: device:" + deviceInfo.toString());
        Iterator<sy3> it = this.mConnectionStateListeners.iterator();
        while (it.hasNext()) {
            it.next().d(deviceInfo, 311);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFileReceived(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var) {
        Iterator<yw1> it = this.mBtDataReceivingCallbacks.iterator();
        while (it.hasNext()) {
            it.next().a(moduleInfo, kz0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMessageReceived(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var) {
        Iterator<yw1> it = this.mBtDataReceivingCallbacks.iterator();
        while (it.hasNext()) {
            it.next().b(moduleInfo, kz0Var);
        }
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void connectDevice(DeviceInfo deviceInfo, boolean z, boolean z2, byte[] bArr) {
        if (deviceInfo == null || this.mContext == null) {
            r6p.b(TAG, "connectDevice deviceInfo is Null");
            return;
        }
        r6p.a(TAG, "connectDevice: auto=" + z + " needBond=" + z2);
        if (z2) {
            wz3.f().j(deviceInfo, z2, bArr);
        }
        getDeviceConnectionWrapper(this.mContext, deviceInfo).m(z, z2);
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void disconnectDevice(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            r6p.b(TAG, "disconnectDevice deviceInfo == null");
            return;
        }
        com.oplus.wearable.linkservice.transport.gms.c cVar = this.mConnectionWrappers.get(deviceInfo.getNodeId());
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void dump(PrintWriter printWriter, String[] strArr) {
        if (nb8.b()) {
            printWriter.println("GMSProxy:");
            printWriter.println("mConnectionWrappers: " + this.mConnectionWrappers.size());
            for (Map.Entry<String, com.oplus.wearable.linkservice.transport.gms.c> entry : this.mConnectionWrappers.entrySet()) {
                printWriter.println("     " + entry.getKey() + " --> " + entry.getValue().p());
            }
        }
    }

    public void enableServerConnection(int i) {
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void forgetDevice(DeviceInfo deviceInfo, final IRemoveBoundCallback iRemoveBoundCallback) {
        final String nodeId = deviceInfo.getNodeId();
        com.oplus.wearable.linkservice.transport.gms.c cVarRemove = this.mConnectionWrappers.remove(nodeId);
        com.oplus.wearable.linkservice.transport.gms.d.f().k(nodeId);
        if (cVarRemove != null) {
            cVarRemove.o();
            cVarRemove.u();
        }
        final String strG = e.d().g(nodeId);
        if (TextUtils.isEmpty(strG) && iRemoveBoundCallback != null) {
            try {
                iRemoveBoundCallback.onDeviceRemovalFailed(nodeId, -1);
            } catch (RemoteException e) {
                r6p.b(TAG, "forgetDevice: callback " + e);
            }
        }
        final DeviceRemovalCallback.Stub stub = new DeviceRemovalCallback.Stub() { // from class: com.oplus.wearable.linkservice.transport.gms.GMSProxy.3
            @Override // com.google.android.clockwork.companion.partnerapi.DeviceRemovalCallback
            public void onDeviceRemovalFailed(String str, int i) throws RemoteException {
                r6p.b(GMSProxy.TAG, "forgetDevice: onDeviceRemovalFailed " + d7b.a(str) + " error=" + i);
                IRemoveBoundCallback iRemoveBoundCallback2 = iRemoveBoundCallback;
                if (iRemoveBoundCallback2 != null) {
                    iRemoveBoundCallback2.onDeviceRemovalFailed(nodeId, i);
                }
            }

            @Override // com.google.android.clockwork.companion.partnerapi.DeviceRemovalCallback
            public void onDeviceRemovalSucceeded(String str) throws RemoteException {
                r6p.d(GMSProxy.TAG, "forgetDevice: onDeviceRemovalSucceeded " + d7b.a(str));
                IRemoveBoundCallback iRemoveBoundCallback2 = iRemoveBoundCallback;
                if (iRemoveBoundCallback2 != null) {
                    iRemoveBoundCallback2.onDeviceRemovalSucceeded(nodeId);
                }
            }
        };
        this.mExecutorService.submit(new Runnable() { // from class: com.oplus.aiunit.vision.fb8
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$forgetDevice$2(strG, stub, iRemoveBoundCallback, nodeId);
            }
        });
        e.d().k(nodeId);
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void getBondNodesOfWearOS(final OnResultCallback onResultCallback) {
        this.mExecutorService.submit(new Runnable() { // from class: com.oplus.aiunit.vision.eb8
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$getBondNodesOfWearOS$1(onResultCallback);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void getConnectedNodesOfWearOS(final OnResultCallback onResultCallback) {
        this.mExecutorService.submit(new Runnable() { // from class: com.oplus.aiunit.vision.gb8
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$getConnectedNodesOfWearOS$0(onResultCallback);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ir9
    public DeviceInfo getDeviceInfoByNodeId(String str) {
        r6p.a(TAG, "getDeviceInfoByNodeId:");
        com.oplus.wearable.linkservice.transport.gms.c cVar = this.mConnectionWrappers.get(str);
        if (cVar != null) {
            return cVar.p();
        }
        r6p.b(TAG, "getDeviceInfoByNodeId: can not find device:" + d7b.a(str));
        return null;
    }

    @Override // com.oplus.aiunit.vision.ir9
    public String getNodeIdByMacCached(String str) {
        return e.d().g(str);
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void initialize(@NonNull Context context) {
        r6p.d(TAG, "initialize:");
        this.mContext = context;
        nx1.i().l(context);
        e.d().h(this.mContext);
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void release(@NonNull Context context) {
        r6p.d(TAG, "release:");
        if (this.mConnectionWrappers.size() > 0) {
            Iterator<Map.Entry<String, com.oplus.wearable.linkservice.transport.gms.c>> it = this.mConnectionWrappers.entrySet().iterator();
            while (it.hasNext()) {
                com.oplus.wearable.linkservice.transport.gms.c value = it.next().getValue();
                value.u();
                value.x();
                value.y();
            }
            this.mConnectionWrappers.clear();
        }
        e.d().j();
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void sendData(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var) {
        r6p.a(TAG, "sendData: moduleInfo:" + moduleInfo.toString());
        com.oplus.wearable.linkservice.transport.gms.c cVar = this.mConnectionWrappers.get(moduleInfo.getNodeId());
        if (cVar == null) {
            r6p.b(TAG, "sendData: Device Connection Wrapper is Null");
        } else {
            cVar.v(moduleInfo, kz0Var);
        }
    }

    @Override // com.oplus.aiunit.vision.ir9
    public boolean sendMessage(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var) {
        r6p.a(TAG, "sendMessage: moduleInfo:" + moduleInfo.toString());
        com.oplus.wearable.linkservice.transport.gms.c cVar = this.mConnectionWrappers.get(moduleInfo.getNodeId());
        if (cVar != null) {
            return cVar.w(moduleInfo, kz0Var);
        }
        r6p.b(TAG, "sendMessage: Device Connection Wrapper is Null");
        return false;
    }

    private List<com.google.android.gms.wearable.Node> getBondNodes() {
        nkm<List<com.google.android.gms.wearable.Node>> connectedNodes = Wearable.getNodeClient(this.mContext).getConnectedNodes();
        Set<com.google.android.gms.wearable.Node> nodesOfWatch = getNodesOfWatch();
        ArrayList arrayList = new ArrayList();
        try {
            for (com.google.android.gms.wearable.Node node : (List) mmm.a(connectedNodes)) {
                if (nodesOfWatch.contains(node)) {
                    r6p.a(TAG, "getBondNodes: is Watch Node:" + node.toString());
                    arrayList.add(node);
                }
            }
        } catch (InterruptedException | ExecutionException e) {
            r6p.b(TAG, "getConnectedNodes: Exception:" + e.getMessage());
        }
        return arrayList;
    }

    private List<com.google.android.gms.wearable.Node> getConnectedNodes() {
        ArrayList arrayList = new ArrayList();
        for (com.google.android.gms.wearable.Node node : getBondNodes()) {
            if (node.isNearby()) {
                r6p.a(TAG, "getConnectedNodes: Node:" + node.toString());
                arrayList.add(node);
            }
        }
        return arrayList;
    }
}
