package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.health.watchpair.controller.BTDevice;
import com.oplus.aiunit.vision.np4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.common.Module;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class yr5 implements wr5 {
    public static volatile yr5 f;
    public Context a;
    public boolean b;
    public ykd c;
    public a d = new a(this, Looper.getMainLooper());
    public final np4.a e = new np4.a() { // from class: com.oplus.aiunit.vision.xr5
        @Override // com.oplus.aiunit.vision.np4.a
        public final void onMessageReceived(tq5.c cVar, String str, MessageEvent messageEvent) {
            this.i.n(cVar, str, messageEvent);
        }
    };

    public static class a extends Handler {
        public WeakReference<yr5> a;

        public a(yr5 yr5Var, Looper looper) {
            super(looper);
            this.a = new WeakReference<>(yr5Var);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            yr5 yr5Var = this.a.get();
            if (message.what != 1 || yr5Var == null || yr5Var.c == null) {
                return;
            }
            yr5Var.c.a(p1f.f((byte[]) message.obj));
        }
    }

    public static yr5 m() {
        if (f == null) {
            synchronized (yr5.class) {
                try {
                    if (f == null) {
                        f = new yr5();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    @Override // com.oplus.aiunit.vision.wr5
    public List<BTDevice> a() {
        List<Node> connectedNodes;
        ArrayList arrayList = new ArrayList();
        ip4 ip4Var = lo4.managerApi;
        if (ip4Var.isCurrentConnected() && (connectedNodes = ip4Var.getConnectedNodes()) != null && connectedNodes.size() > 0) {
            gp4.a("DeviceConnectionImpl", " getConnectedDevicesDefferentiateBrBle, list:" + connectedNodes.size());
            for (Node node : connectedNodes) {
                Module mainModule = node.getMainModule();
                Module stubModule = node.getStubModule();
                BTDevice bTDevice = new BTDevice();
                if (mainModule != null) {
                    bTDevice.setMac(mainModule.getMacAddress());
                }
                if (stubModule != null) {
                    bTDevice.setBleMac(stubModule.getMacAddress());
                }
                if (mainModule != null && mainModule.getState() == 2) {
                    gp4.a("DeviceConnectionImpl", " getConnectedDevicesDefferentiateBrBle,brModule:" + mainModule);
                    bTDevice.setBleDevice(false);
                } else if (stubModule != null && stubModule.getState() == 2) {
                    gp4.a("DeviceConnectionImpl", " getConnectedDevicesDefferentiateBrBle,bleModule:" + stubModule);
                    bTDevice.setBleDevice(true);
                }
                bTDevice.setDeviceModel(w56.c(bTDevice.getMac()));
                arrayList.add(bTDevice);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.wr5
    public boolean b(MessageEvent messageEvent) {
        Node node;
        if (messageEvent == null) {
            return false;
        }
        gp4.a("DeviceConnectionImpl", "stat send msg ServiceId:" + messageEvent.getServiceId() + " cid:" + messageEvent.getCommandId() + " data:" + im8.a(messageEvent.getData()));
        try {
            List<Node> connectedNodes = lo4.managerApi.getConnectedNodes();
            if (connectedNodes == null || connectedNodes.size() <= 0 || (node = connectedNodes.get(0)) == null) {
                return false;
            }
            Module mainModule = node.getMainModule();
            Module stubModule = node.getStubModule();
            if (mainModule != null && mainModule.getState() == 2) {
                lo4.devicePrimary.messageApi.a(mainModule.getMacAddress(), messageEvent);
            } else if (stubModule != null && stubModule.getState() == 2) {
                lo4.devicePrimary.messageApi.a(stubModule.getMacAddress(), messageEvent);
            }
            gp4.d("DeviceConnectionImpl", "send msg : " + messageEvent.getServiceId() + ":" + messageEvent.getCommandId());
            sz5.h().f(messageEvent);
            return true;
        } catch (IllegalStateException e) {
            gp4.b("DeviceConnectionImpl", e.getMessage());
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.wr5
    public List<String> c() {
        ArrayList arrayList = new ArrayList();
        List<Node> connectedNodes = lo4.managerApi.getConnectedNodes();
        if (connectedNodes != null && connectedNodes.size() > 0) {
            gp4.a("DeviceConnectionImpl", " getConnectedNodes, list:" + connectedNodes.size());
            for (Node node : connectedNodes) {
                Module mainModule = node.getMainModule();
                Module stubModule = node.getStubModule();
                if (mainModule != null) {
                    gp4.a("DeviceConnectionImpl", " getConnectedNodes,brModule:" + mainModule.toString());
                    arrayList.add(mainModule.getMacAddress());
                }
                if (stubModule != null) {
                    gp4.a("DeviceConnectionImpl", " getConnectedNodes,bleModule:" + stubModule.toString());
                }
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.wr5
    public void d(t1 t1Var) {
    }

    @Override // com.oplus.aiunit.vision.wr5
    public void e(ykd ykdVar) {
        gp4.a("DeviceConnectionImpl", "addOobeStatusNotifyListener  listener:" + ykdVar);
        this.c = ykdVar;
    }

    @Override // com.oplus.aiunit.vision.wr5
    public void f(@NonNull f22 f22Var) {
    }

    @Override // com.oplus.aiunit.vision.wr5
    public void g(f22 f22Var) {
    }

    @Override // com.oplus.aiunit.vision.wr5
    public void h(String str, String str2, String str3) {
        lo4.managerApi.x(str2, str3, str);
    }

    @Override // com.oplus.aiunit.vision.wr5
    public String i(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return lo4.managerApi.getWearOSNodeIdByMac(str);
    }

    @Override // com.oplus.aiunit.vision.wr5
    public void init(Context context) {
        if (this.b) {
            gp4.a("DeviceConnectionImpl", " API has init");
            return;
        }
        gp4.a("DeviceConnectionImpl", " API start connect");
        this.a = context.getApplicationContext();
        gp4.a("DeviceConnectionImpl", " ColorosApiClient build");
        lo4.devicePrimary.messageApi.m(sz5.h());
        lo4.deviceMultiple.messageApi.p(tq5.a.c, this.e);
        this.b = true;
    }

    @Override // com.oplus.aiunit.vision.wr5
    public void j(ykd ykdVar) {
        this.c = null;
    }

    public final /* synthetic */ void n(tq5.c cVar, String str, MessageEvent messageEvent) {
        gp4.a("DeviceConnectionImpl", "onMessageReceived  ServiceId:" + messageEvent.getServiceId() + " cid: " + messageEvent.getCommandId());
        if (11 == messageEvent.getServiceId()) {
            if (12 == messageEvent.getCommandId() || 11 == messageEvent.getCommandId()) {
                Message message = new Message();
                message.obj = messageEvent.getData();
                message.what = 1;
                this.d.sendMessage(message);
            }
        }
    }
}
