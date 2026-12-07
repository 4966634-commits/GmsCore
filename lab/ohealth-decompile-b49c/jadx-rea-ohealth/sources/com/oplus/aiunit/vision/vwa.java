package com.oplus.aiunit.vision;

import android.os.Message;
import android.util.ArrayMap;
import android.util.Log;
import com.heytap.health.watchpair.controller.BTDevice;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.common.Module;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class vwa {
    public static Map<Integer, List<agd>> b = new ArrayMap();
    public static final ArrayList<Message> c = new ArrayList<>();
    public List<lz0> a;

    public static class a {
        public static vwa a = new vwa();
    }

    public static vwa c() {
        return a.a;
    }

    public void a(lz0 lz0Var) {
        if (this.a.contains(lz0Var)) {
            return;
        }
        this.a.add(lz0Var);
    }

    public void b(int i, agd agdVar) {
        synchronized (b) {
            try {
                if (!b.containsKey(Integer.valueOf(i)) || b.get(Integer.valueOf(i)) == null) {
                    b.put(Integer.valueOf(i), new ArrayList());
                }
                List<agd> list = b.get(Integer.valueOf(i));
                if (list != null && !list.contains(agdVar)) {
                    list.add(agdVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(Node node) {
        hnh.l().D("init_health_data", false);
        if (node != null) {
            Module mainModule = node.getMainModule();
            Module stubModule = node.getStubModule();
            BTDevice bTDevice = new BTDevice();
            f2b.c("listenerManager", " onPeerConnected brM: " + mainModule + " bleM: " + stubModule);
            if (mainModule != null && mainModule.getState() == 2) {
                bTDevice.setMac(mainModule.getMacAddress());
                bTDevice.setBleDevice(false);
            }
            if (mainModule != null && stubModule != null && stubModule.getState() == 2) {
                bTDevice.setMac(mainModule.getMacAddress());
                bTDevice.setBleDevice(true);
            }
            bTDevice.setDeviceModel(w56.c(bTDevice.getMac()));
            f2b.c("listenerManager", " onPeerConnected，notify connectionListener " + bTDevice.getMac());
            for (int i = 0; i < this.a.size(); i++) {
                lz0 lz0Var = this.a.get(i);
                if (lz0Var != null) {
                    lz0Var.a(bTDevice);
                }
            }
        }
    }

    public void e(Node node) {
        if (node != null) {
            Module mainModule = node.getMainModule();
            Module stubModule = node.getStubModule();
            BTDevice bTDevice = new BTDevice();
            f2b.c("listenerManager", " onPeerDisconnected brM: " + mainModule + " bleM: " + stubModule);
            if (mainModule != null && mainModule.getState() != 2 && stubModule == null) {
                bTDevice.setMac(mainModule.getMacAddress());
            } else if (mainModule != null && mainModule.getState() != 2 && stubModule != null && stubModule.getState() != 2) {
                bTDevice.setMac(mainModule.getMacAddress());
            }
            bTDevice.setDeviceModel(w56.c(bTDevice.getMac()));
            f2b.c("listenerManager", " NodeListener, onPeerDisconnected " + bTDevice.getMac());
            for (int i = 0; i < this.a.size(); i++) {
                lz0 lz0Var = this.a.get(i);
                if (lz0Var != null) {
                    lz0Var.b(bTDevice);
                }
            }
        }
    }

    public void f(MessageEvent messageEvent) {
        synchronized (b) {
            try {
                if (messageEvent == null) {
                    return;
                }
                Log.d("listenerManager", "onMessageReceived msg:" + messageEvent.toString());
                byte[] data = messageEvent.getData();
                int serviceId = messageEvent.getServiceId();
                int commandId = messageEvent.getCommandId();
                List<agd> list = b.get(Integer.valueOf(serviceId));
                if (list != null && !list.isEmpty()) {
                    for (int i = 0; i < list.size(); i++) {
                        agd agdVar = list.get(i);
                        if (agdVar != null) {
                            agdVar.a(serviceId, commandId, data);
                        }
                    }
                }
            } finally {
            }
        }
    }

    public void g(MessageEvent messageEvent) {
        synchronized (b) {
            try {
                if (messageEvent == null) {
                    return;
                }
                Log.d("listenerManager", "receiTimeoutMsg msg:" + messageEvent.toString());
                byte[] data = messageEvent.getData();
                int serviceId = messageEvent.getServiceId();
                int commandId = messageEvent.getCommandId();
                List<agd> list = b.get(Integer.valueOf(serviceId));
                if (list != null && !list.isEmpty()) {
                    for (int i = 0; i < list.size(); i++) {
                        agd agdVar = list.get(i);
                        if (agdVar != null) {
                            agdVar.b(serviceId, commandId, data);
                        }
                    }
                }
            } finally {
            }
        }
    }

    public void h(int i, agd agdVar) {
        synchronized (b) {
            try {
                if (b.containsKey(Integer.valueOf(i)) && b.get(Integer.valueOf(i)) != null) {
                    b.get(Integer.valueOf(i)).remove(agdVar);
                }
            } finally {
            }
        }
    }

    public vwa() {
        this.a = new ArrayList();
    }
}
