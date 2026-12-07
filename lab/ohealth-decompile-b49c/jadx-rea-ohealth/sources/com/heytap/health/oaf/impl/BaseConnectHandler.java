package com.heytap.health.oaf.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.media3.session.MediaSessionService;
import com.heytap.accessory.connectivity.constant.ConnectConstant;
import com.heytap.accessory.pair.IPairManager;
import com.heytap.accessory.pair.PairManager;
import com.heytap.accessory.pair.common.ksc.KscManager;
import com.heytap.accessory.pair.seeker.device.BaseDevice;
import com.heytap.accessory.pair.utils.HexUtils;
import com.heytap.health.adaptersdk.INodeCallback;
import com.heytap.wearable.oaf.proto.OafRecorder$NodeRecode;
import com.heytap.wearable.oaf.proto.OafRecorder$OAFKscRecorde;
import com.oplus.aiunit.vision.bcd;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.e9d;
import com.oplus.aiunit.vision.hp2;
import com.oplus.aiunit.vision.hx3;
import com.oplus.aiunit.vision.jdc;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.tlf;
import com.oplus.aiunit.vision.u9d;
import com.oplus.aiunit.vision.w9d;
import com.oplus.aiunit.vision.x9d;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.Module;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public abstract class BaseConnectHandler extends INodeCallback.Stub implements tlf {
    private static final int CREATE_BOND_TIMEOUT = 100000;
    private static final int MSG_CHECK_CREATE_BOND_TIMEOUT = 1;
    private static final String TAG = "BaseConnectHandler";
    protected Context mContext;
    private u9d mOafController;
    private x9d mOafDeviceStorage;
    private final Map<String, w9d> mDevice = new ConcurrentHashMap();
    private final Map<w9d, Node> mCreateBondingNodes = new ConcurrentHashMap();
    private final HashMap<String, Long> mPairingDeviceMacMap = new HashMap<>();
    private final Handler mTimeoutHandler = new a(jdc.a());
    private final IPairManager.IPairEventListener mListener = new b();

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            if (message.what == 1) {
                w9d w9dVar = (w9d) message.obj;
                Node node = (Node) BaseConnectHandler.this.mCreateBondingNodes.remove(w9dVar);
                if (node != null) {
                    r6p.b(BaseConnectHandler.TAG, "createBound timeout " + d7b.a(w9dVar.C()));
                    node.putErrorCode(ConnectConstant.ERROR_CHANNEL_AUTH_TIMEOUT);
                    node.putErrorMsg("P-2108");
                    hp2.m().y(w9dVar.C(), node, "createBound 40s timeout", 3);
                }
            }
        }
    }

    public class b implements IPairManager.IPairEventListener {
        public b() {
        }

        @Override // com.heytap.accessory.pair.IPairManager.IPairEventListener
        public void onEvent(int i, BaseDevice baseDevice) {
            r6p.d(BaseConnectHandler.TAG, "IPairEventListener onEvent() code:" + i + " ; device:" + baseDevice);
            if (i == 0) {
                BaseConnectHandler.this.handlePairConnectedSuccess(baseDevice);
            } else if (i == 1) {
                BaseConnectHandler.this.removeFromConnectingSet(baseDevice.getMac());
                BaseConnectHandler.this.handlePairConnectedFailed(baseDevice);
                e9d.a.O(i, "ksc error");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePairConnectedFailed(BaseDevice baseDevice) {
        w9d w9dVar;
        r6p.b(TAG, "handlePairConnectedFailed");
        String mac = baseDevice.getMac();
        synchronized (this.mDevice) {
            w9dVar = this.mDevice.get(mac);
        }
        if (w9dVar == null) {
            return;
        }
        if (w9dVar.K()) {
            r6p.b(TAG, "handlePairConnectedFailed: retrying ignore");
            return;
        }
        Node nodeRemove = this.mCreateBondingNodes.remove(w9dVar);
        this.mTimeoutHandler.removeMessages(1, w9dVar);
        if (nodeRemove == null) {
            r6p.k(TAG, "handlePairConnectedFailed: node is null");
        }
        onDeviceKscPairFailed(mac);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePairConnectedSuccess(BaseDevice baseDevice) {
        String str;
        boolean z;
        r6p.d(TAG, "handlePairConnectedSuccess: ");
        int pairType = baseDevice.getPairType();
        if ((pairType & 32768) != 0) {
            str = baseDevice.getTypeAlias().get(32768);
            z = true;
        } else {
            if ((pairType & 16384) == 0) {
                r6p.d(TAG, "handlePairConnectedSuccess: alias error " + Integer.toHexString(pairType));
                handlePairConnectedFailed(baseDevice);
                return;
            }
            str = baseDevice.getTypeAlias().get(16384);
            z = false;
        }
        final String mac = baseDevice.getMac();
        final byte[] localDeviceId = baseDevice.getLocalDeviceId();
        final byte[] remoteDeviceId = baseDevice.getRemoteDeviceId();
        final byte[] bArrHexStrToByteArray = HexUtils.hexStrToByteArray(str);
        final byte[] bArr = baseDevice.getKscAlias().get(str);
        w9d device = getDevice(mac);
        if (device != null) {
            this.mCreateBondingNodes.remove(device);
            this.mTimeoutHandler.removeMessages(1, device);
        }
        Node nodeF = device != null ? device.F() : null;
        if (nodeF == null) {
            r6p.b(TAG, "handlePairConnectedSuccess: node is null");
            return;
        }
        if (remoteDeviceId == null) {
            r6p.b(TAG, "handlePairConnectedSuccess: remoteDeviceId is null");
            hp2.m().y(mac, nodeF, "empty rDevId", 1);
            return;
        }
        if (localDeviceId == null) {
            r6p.b(TAG, "handlePairConnectedSuccess: localDeviceId is null");
            hp2.m().y(mac, nodeF, "empty lDevId", 1);
            return;
        }
        if (bArrHexStrToByteArray == null) {
            r6p.b(TAG, "handlePairConnectedSuccess: kscAlias is null");
            hp2.m().y(mac, nodeF, "empty kscA", 1);
            return;
        }
        if (bArr == null) {
            r6p.b(TAG, "handlePairConnectedSuccess: ksc is null");
            hp2.m().y(mac, nodeF, "empty kscV", 1);
            return;
        }
        try {
            this.mOafController.f().setKsc(remoteDeviceId, bArrHexStrToByteArray, bArr);
            String strA = bcd.a(remoteDeviceId, localDeviceId, bArrHexStrToByteArray, bArr);
            hp2.m().x(nodeF, strA);
            if (r6p.g()) {
                r6p.d(TAG, "handlePairConnectedSuccess: set ksc success key=" + strA);
            } else {
                r6p.d(TAG, "handlePairConnectedSuccess: set ksc success.");
            }
        } catch (Throwable th) {
            r6p.k(TAG, "handlePairConnectedSuccess: error " + th);
        }
        this.mTimeoutHandler.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.q51
            @Override // java.lang.Runnable
            public final void run() {
                this.i.lambda$handlePairConnectedSuccess$0(mac, localDeviceId, remoteDeviceId, bArrHexStrToByteArray, bArr);
            }
        }, z ? 500 : 0);
    }

    public void createBond(String str, Node node, OafRecorder$OAFKscRecorde oafRecorder$OAFKscRecorde, boolean z) {
        w9d w9dVar;
        if (isDeviceInConnecting(str)) {
            r6p.k(TAG, "createBond_2: device is in paring, ignore this call");
            return;
        }
        r6p.a(TAG, "connect: ");
        Module mainModule = node.getMainModule();
        synchronized (this.mDevice) {
            try {
                w9dVar = this.mDevice.get(str);
                if (w9dVar == null) {
                    w9dVar = new w9d(str, OafRecorder$NodeRecode.newBuilder().setNodeId(node.getNodeId()).setConnectionType(mainModule.getConnectionType()), this);
                    w9dVar.I(this.mOafController, this.mOafDeviceStorage);
                    this.mDevice.put(mainModule.getMacAddress(), w9dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        w9dVar.S(oafRecorder$OAFKscRecorde.getLocalDeviceId().toByteArray(), oafRecorder$OAFKscRecorde.getRemoteDeviceId().toByteArray(), oafRecorder$OAFKscRecorde.getKscAlias().toByteArray(), oafRecorder$OAFKscRecorde.getKsc().toByteArray());
        w9dVar.t(true, z);
    }

    public void createBound(String str, Node node) {
        w9d w9dVar;
        if (isDeviceInConnecting(str)) {
            r6p.k(TAG, "createBond_1: device is in paring, ignore this call");
            return;
        }
        r6p.a(TAG, "createBound: ");
        Module mainModule = node.getMainModule();
        synchronized (this.mDevice) {
            try {
                w9dVar = this.mDevice.get(str);
                if (w9dVar == null) {
                    w9d w9dVar2 = new w9d(str, OafRecorder$NodeRecode.newBuilder().setNodeId(node.getNodeId()).setConnectionType(mainModule.getConnectionType()), this);
                    w9dVar2.I(this.mOafController, this.mOafDeviceStorage);
                    this.mDevice.put(mainModule.getMacAddress(), w9dVar2);
                    w9dVar = w9dVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mTimeoutHandler.removeMessages(1, w9dVar);
        this.mCreateBondingNodes.put(w9dVar, node);
        this.mTimeoutHandler.sendMessageDelayed(this.mTimeoutHandler.obtainMessage(1, w9dVar), SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US);
        int connectionType = mainModule.getConnectionType();
        int iC = hx3.c(connectionType);
        w9dVar.x(this.mContext, hx3.g(connectionType), iC);
    }

    public Map<String, w9d> getAllDevice() {
        Map<String, w9d> map;
        synchronized (this.mDevice) {
            map = this.mDevice;
        }
        return map;
    }

    public w9d getDevice(String str) {
        w9d w9dVar;
        synchronized (this.mDevice) {
            w9dVar = this.mDevice.get(str);
        }
        return w9dVar;
    }

    public u9d getOafController() {
        return this.mOafController;
    }

    @CallSuper
    public void init(Context context, u9d u9dVar) {
        this.mContext = context;
        this.mOafController = u9dVar;
        this.mOafDeviceStorage = new x9d(context);
        PairManager.getInstance(context).registerEventListener(this.mListener);
        Map<String, w9d> mapA = this.mOafDeviceStorage.a(u9dVar, this);
        synchronized (this.mDevice) {
            try {
                for (w9d w9dVar : mapA.values()) {
                    w9dVar.I(this.mOafController, this.mOafDeviceStorage);
                    this.mDevice.put(w9dVar.C(), w9dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        hp2.m().j(this);
    }

    public boolean isDeviceInConnecting(String str) {
        boolean z;
        synchronized (this.mPairingDeviceMacMap) {
            try {
                long jLongValue = this.mPairingDeviceMacMap.getOrDefault(str, 0L).longValue();
                if (System.currentTimeMillis() - jLongValue > MediaSessionService.DEFAULT_FOREGROUND_SERVICE_TIMEOUT_MS) {
                    r6p.d(TAG, "isDeviceInConnecting: false > last trigger connect time:" + jLongValue);
                    this.mPairingDeviceMacMap.put(str, Long.valueOf(System.currentTimeMillis()));
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public abstract void onDeviceKscPairFailed(String str);

    /* renamed from: onDeviceKscPaired, reason: merged with bridge method [inline-methods] */
    public abstract void lambda$handlePairConnectedSuccess$0(String str, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4);

    @Override // com.heytap.health.adaptersdk.INodeCallback
    public void onPeerConnected(Node node) throws RemoteException {
        r6p.d(TAG, "onPeerConnected remove from pairing set, mac=" + d7b.a(node.getNodeId()));
        removeFromConnectingSet(node.getNodeId());
    }

    @Override // com.heytap.health.adaptersdk.INodeCallback
    public void onPeerDisConnected(Node node) throws RemoteException {
        r6p.d(TAG, "onPeerDisConnected remove from pairing set, mac=" + d7b.a(node.getNodeId()));
        removeFromConnectingSet(node.getNodeId());
    }

    @Override // com.oplus.aiunit.vision.tlf
    public void onReCreateBond(String str, Node node) {
        removeFromConnectingSet(str);
        r6p.d(TAG, "onReCreateBond: " + d7b.a(str));
        createBound(str, node);
    }

    @CallSuper
    public void release() {
    }

    public void removeBond(Context context, String str) {
        removeFromConnectingSet(str);
        w9d w9dVarRemoveDevice = removeDevice(str);
        if (w9dVarRemoveDevice == null) {
            r6p.k(TAG, "removeBound: not find device");
            return;
        }
        try {
            byte[] byteArray = w9dVarRemoveDevice.G().getKscAlias().toByteArray();
            KscManager.removeKsc(HexUtils.byteArrayToHexStr(w9dVarRemoveDevice.G().getRemoteDeviceId().toByteArray()), HexUtils.byteArrayToHexStr(byteArray));
        } catch (Exception e) {
            r6p.k(TAG, "removeBound: error " + e);
        }
        w9dVarRemoveDevice.z(context, true);
        w9dVarRemoveDevice.B();
    }

    public void removeBondingDevice(w9d w9dVar) {
        this.mCreateBondingNodes.remove(w9dVar);
        this.mTimeoutHandler.removeMessages(1, w9dVar);
    }

    public w9d removeDevice(String str) {
        w9d w9dVarRemove;
        synchronized (this.mDevice) {
            w9dVarRemove = this.mDevice.remove(str);
        }
        return w9dVarRemove;
    }

    public void removeFromConnectingSet(String str) {
        synchronized (this.mPairingDeviceMacMap) {
            this.mPairingDeviceMacMap.remove(str);
        }
    }

    public void setOafModelId(String str, String str2) {
        w9d device = getDevice(str);
        if (device != null) {
            device.R(str2);
            return;
        }
        r6p.k(TAG, "setDeviceId: not find " + d7b.a(str));
    }
}
