package com.oplus.aiunit.vision;

import android.util.SparseArray;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.common.Module;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class rxk {
    public ConcurrentHashMap<String, Boolean> a;
    public final ArrayList<up4.a> b;
    public final SparseArray<e6> c;
    public final SparseArray<e6> d;
    public volatile Node e;
    public up4.a f;

    public class a implements up4.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerConnected(Node node) {
            fjm.d("onPeerConnected:" + node.toString());
            rxk.this.e = node;
            Boolean bool = (Boolean) rxk.this.a.get(node.getNodeId());
            if (bool == null || !bool.booleanValue()) {
                rxk.this.a.put(node.getNodeId(), Boolean.TRUE);
                rxk.this.l(node);
            }
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerDisconnected(Node node) {
            fjm.c("onPeerDisconnected ----> SportWatchManager " + node.getDisplayName());
            rxk.this.e = null;
            Boolean bool = (Boolean) rxk.this.a.get(node.getNodeId());
            if (bool == null || bool.booleanValue()) {
                rxk.this.a.put(node.getNodeId(), Boolean.FALSE);
                rxk.this.m(node);
            }
            int size = rxk.this.c.size();
            for (int i = 0; i < size; i++) {
                e6 e6Var = (e6) rxk.this.c.valueAt(i);
                if (e6Var != null) {
                    fjm.c("onPeerDisconnected: notify courier:" + e6Var.toString());
                    e6Var.p(node);
                }
            }
        }
    }

    public static class b {
        public static rxk a = new rxk();
    }

    public static rxk i() {
        return b.a;
    }

    public void f(MessageEvent messageEvent) {
        int serviceId;
        e6 e6Var;
        synchronized (this.c) {
            try {
                serviceId = (messageEvent.getServiceId() << 8) | messageEvent.getCommandId();
                e6Var = this.c.get(serviceId);
                if (e6Var == null) {
                    fjm.d("DMMessageApi.MessageListener ===Stable Check ===onMessageReceived ==>SID: " + messageEvent.getServiceId() + " ==>CID: " + messageEvent.getCommandId());
                    e6Var = this.d.get(serviceId);
                    if (e6Var == null) {
                        fjm.c("DMMessageApi.MessageListener ===Stable===onMessageReceived===>" + this.c);
                        fjm.c("DMMessageApi.MessageListener ======>have no courier to handle this type : " + serviceId + "  mCouriers.size->" + this.c.size() + " ==>SID: " + messageEvent.getServiceId() + " ==>CID: " + messageEvent.getCommandId());
                        for (int i = 0; i < this.c.size(); i++) {
                            fjm.c(this.c.keyAt(i) + "-->" + this.c.valueAt(i));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (e6Var != null) {
            fjm.a("DMMessageApi.MessageListener ======onMessageReceived===>" + serviceId + " ==>SID: " + messageEvent.getServiceId() + " ==>CID: " + messageEvent.getCommandId());
            e6Var.n(messageEvent);
        }
    }

    public String g() {
        Module mainModule;
        List<Node> connectedNodes = lo4.managerApi.getConnectedNodes();
        String macAddress = null;
        if (connectedNodes == null || connectedNodes.size() <= 0) {
            fjm.d("ColorConnectManager getConnectedDeviceAddress nodeList is empty!");
            return null;
        }
        if (this.e == null) {
            fjm.d("ColorConnectManager getConnectedDeviceAddress node is null!");
            return null;
        }
        if (k()) {
            macAddress = this.e.getStubModule().getMacAddress();
        } else if (this.e != null && (mainModule = this.e.getMainModule()) != null) {
            macAddress = mainModule.getMacAddress();
        }
        fjm.a("ColorConnectManager getConnectedDeviceAddress macAddress = " + macAddress);
        return macAddress;
    }

    public e6 h(int i) {
        e6 e6Var;
        synchronized (this.c) {
            e6Var = this.c.get(i);
        }
        return e6Var;
    }

    public boolean j() {
        List<Node> connectedNodes = lo4.managerApi.getConnectedNodes();
        if (connectedNodes == null || connectedNodes.size() <= 0) {
            fjm.d("ColorConnectManager isHasNodeConnected nodeList is empty!  false");
            return false;
        }
        if (this.e == null) {
            this.e = connectedNodes.get(0);
        }
        fjm.b("ColorConnectManager isHasNodeConnected true -->" + this.e);
        return true;
    }

    public boolean k() {
        Module stubModule;
        return (!j() || this.e == null || (stubModule = this.e.getStubModule()) == null || stubModule.getState() != 2 || stubModule.getMacAddress() == null) ? false : true;
    }

    public final void l(Node node) {
        synchronized (this.b) {
            try {
                fjm.a("notifyonPeerConnected======> " + this.b);
                Iterator<up4.a> it = this.b.iterator();
                while (it.hasNext()) {
                    it.next().onPeerConnected(node);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(Node node) {
        synchronized (this.b) {
            try {
                Iterator<up4.a> it = this.b.iterator();
                while (it.hasNext()) {
                    it.next().onPeerDisconnected(node);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n(e6 e6Var) {
        synchronized (this.c) {
            try {
                if (e6Var.g() == null) {
                    fjm.c("unRegestCourier -> courier.getTypes() == null");
                    return;
                }
                fjm.a("regestCourier " + e6Var);
                for (int i : e6Var.g()) {
                    fjm.d(i + " --> regestCourier " + e6Var);
                    this.c.put(i, e6Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(e6 e6Var) {
        synchronized (this.c) {
            try {
                if (e6Var.g() == null) {
                    fjm.c("unRegestCourier -> courier.getTypes() == null");
                    return;
                }
                fjm.a("unRegestCourier " + e6Var);
                for (int i : e6Var.g()) {
                    this.c.remove(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public rxk() {
        this.a = new ConcurrentHashMap<>();
        this.b = new ArrayList<>();
        this.c = new SparseArray<>();
        this.d = new SparseArray<>();
        this.f = new a();
    }
}
