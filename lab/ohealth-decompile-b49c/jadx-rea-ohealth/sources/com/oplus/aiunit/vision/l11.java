package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.heytap.health.watchpair.controller.BTDevice;
import com.oplus.aiunit.vision.jjc;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.wearable.linkservice.sdk.common.Module;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class l11 implements j11, up4.a, jjc {
    public gz0 i;
    public jp4.a j;

    public class a implements jp4.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.jp4.a
        public void onMessageReceived(String str, MessageEvent messageEvent) {
            f2b.c("BandBtClientImpl", "onMessageReceived:" + messageEvent.toString());
            try {
                f2b.c("BandBtClientImpl", "onMessageReceived ==" + u1f.i(messageEvent));
                vwa.c().f(messageEvent);
            } catch (Exception e) {
                f2b.v("BandBtClientImpl", "onMessageReceived Exception " + e);
            }
        }
    }

    public static class b {
        public static final l11 a = new l11();
    }

    public static l11 n() {
        return b.a;
    }

    @Override // com.oplus.aiunit.vision.j11
    public List<BTDevice> a() {
        ArrayList arrayList = new ArrayList();
        List<Node> listU = this.i.u();
        if (listU != null && listU.size() != 0) {
            for (Node node : listU) {
                Module mainModule = node.getMainModule();
                Module stubModule = node.getStubModule();
                BTDevice bTDevice = new BTDevice();
                if (mainModule != null && mainModule.getState() == 2) {
                    f2b.c("BandBtClientImpl", " getConnectedDevicesDefferentiateBrBle,brModule:" + mainModule.toString());
                    bTDevice.setMac(mainModule.getMacAddress());
                    bTDevice.setBleDevice(false);
                } else if (stubModule != null && stubModule.getState() == 2) {
                    f2b.c("BandBtClientImpl", " getConnectedDevicesDefferentiateBrBle,bleModule:" + stubModule.toString());
                    bTDevice.setBleDevice(true);
                    bTDevice.setMac(stubModule.getNodeId());
                }
                bTDevice.setDeviceModel(w56.c(bTDevice.getMac()));
                arrayList.add(bTDevice);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.j11
    public boolean b(MessageEvent messageEvent) {
        if (messageEvent == null) {
            return false;
        }
        f2b.c("BandBtClientImpl", "sendBtMessage --> " + messageEvent.toString());
        try {
            f2b.c("BandBtClientImpl", "Band sendBtMessage() --> " + u1f.e(messageEvent));
        } catch (Exception e) {
            f2b.g("BandBtClientImpl", "Band sendBtMessage() -->  ProtoPrintUtils.msgEventStr() ,error=" + e.getMessage());
        }
        gt2 gt2VarM = this.i.M(messageEvent, this);
        if (gt2VarM == null) {
            f2b.g("BandBtClientImpl", "Band sendBtMessage() -->  failed");
        }
        return gt2VarM != null;
    }

    @Override // com.oplus.aiunit.vision.j11
    public void c(int i, agd agdVar) {
        vwa.c().b(i, agdVar);
    }

    @Override // com.oplus.aiunit.vision.j11
    public boolean cancelFile(String str) {
        return this.i.n(str);
    }

    @Override // com.oplus.aiunit.vision.j11
    public gt2 d(MessageEvent messageEvent, jjc jjcVar) {
        return this.i.M(messageEvent, jjcVar);
    }

    @Override // com.oplus.aiunit.vision.jjc
    public void e(jjc.a aVar) {
        f2b.c("BandBtClientImpl", "onResult：" + aVar.toString());
        if (aVar.e()) {
            return;
        }
        vwa.c().g(aVar.c());
    }

    @Override // com.oplus.aiunit.vision.j11
    public String f(String str, String str2, int i, c0i c0iVar) {
        return this.i.I(str, str2, i, c0iVar);
    }

    @Override // com.oplus.aiunit.vision.j11
    public boolean g(boolean z) {
        return b(e5c.c(z));
    }

    @Override // com.oplus.aiunit.vision.j11
    public boolean h(MessageEvent messageEvent) {
        return b(messageEvent);
    }

    @Override // com.oplus.aiunit.vision.j11
    public void i(int i, agd agdVar) {
        vwa.c().h(i, agdVar);
    }

    @Override // com.oplus.aiunit.vision.j11
    public String j() {
        BTDevice bTDevice;
        List<BTDevice> listA = a();
        return (listA == null || listA.isEmpty() || (bTDevice = listA.get(0)) == null) ? "" : bTDevice.getMac();
    }

    @Override // com.oplus.aiunit.vision.j11
    public void k(String str) {
        this.i.p(str);
    }

    @Override // com.oplus.aiunit.vision.j11
    public void l(lz0 lz0Var) {
        vwa.c().a(lz0Var);
    }

    @Override // com.oplus.aiunit.vision.j11
    public List<String> m(Context context) {
        ArrayList arrayList = new ArrayList();
        List<Node> listU = this.i.u();
        if (listU != null && listU.size() != 0) {
            for (Node node : listU) {
                Module mainModule = node.getMainModule();
                Module stubModule = node.getStubModule();
                if (mainModule != null) {
                    f2b.c("BandBtClientImpl", " getConnectedNodes,brModule:" + mainModule.toString());
                    arrayList.add(mainModule.getMacAddress());
                }
                if (stubModule != null) {
                    f2b.c("BandBtClientImpl", " getConnectedNodes,bleModule:" + stubModule.toString());
                }
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerConnected(@NonNull Node node) {
        if (node.getMainModule().getConnectionType() == 3) {
            vwa.c().d(node);
        }
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerDisconnected(@NonNull Node node) {
        if (node.getMainModule().getConnectionType() == 3) {
            vwa.c().e(node);
        }
    }

    public l11() {
        this.j = new a();
        gz0 gz0VarS = gz0.s();
        this.i = gz0VarS;
        gz0VarS.l(this);
        this.i.k(this.j);
    }
}
