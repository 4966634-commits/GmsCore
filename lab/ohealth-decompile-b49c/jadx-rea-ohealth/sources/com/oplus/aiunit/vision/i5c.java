package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import androidx.core.util.Function;
import com.heytap.accessory.BaseJobAgent;
import com.heytap.accessory.bean.PeerAccessory;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.accessory.utils.ByteUtils;
import com.heytap.health.adaptersdk.IResult;
import com.heytap.health.oaf.impl.ConnectHandler;
import com.heytap.health.watch.oaf.wrapper.AbsMsgAgent;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public class i5c {
    public final ConnectHandler b;
    public final ConcurrentHashMap<String, AbsMsgAgent> a = new ConcurrentHashMap<>();
    public final et9 c = new a();
    public final BaseJobAgent.RequestAgentCallback d = new b();

    public class a implements et9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.et9
        public void a(String str) {
            Map<String, ServiceProfile> mapD;
            r6p.d("MessageHandler", "onPeerAgentsUpdated: need update all profile from oaf " + d7b.a(str));
            w9d device = i5c.this.b.getDevice(str);
            if (device == null || (mapD = device.D()) == null || mapD.isEmpty()) {
                return;
            }
            r6p.d("MessageHandler", "onPeerAgentsUpdated: updated all profile from oaf " + Arrays.toString(mapD.keySet().toArray()));
        }

        @Override // com.oplus.aiunit.vision.et9
        public void b(String str, int i, int i2, int i3, byte[] bArr) {
            r6p.a("MessageHandler", "onMessageReceive: rcvSeq=" + i3 + " address=" + d7b.a(str) + " sid=" + i + " cid=" + i2 + " data=" + im8.a(bArr));
            hp2.m().A(str, new MessageEvent(i, i2, bArr), i3);
        }
    }

    public class b implements BaseJobAgent.RequestAgentCallback {
        public b() {
        }

        @Override // com.heytap.accessory.BaseJobAgent.RequestAgentCallback
        public void onAgentAvailable(BaseJobAgent baseJobAgent) {
            String name = baseJobAgent.getClass().getName();
            r6p.d("MessageHandler", "onAgentAvailable: " + name);
            AbsMsgAgent absMsgAgent = (AbsMsgAgent) baseJobAgent;
            i5c.this.a.put(name, absMsgAgent);
            absMsgAgent.w(i5c.this.c);
        }

        @Override // com.heytap.accessory.BaseJobAgent.RequestAgentCallback
        public void onError(int i, String str) {
            r6p.b("MessageHandler", "onError: " + i + " " + str);
        }
    }

    public i5c(ConnectHandler connectHandler) {
        this.b = connectHandler;
    }

    public static /* synthetic */ int a(tt9 tt9Var, tt9 tt9Var2) {
        return tt9Var2.c() - tt9Var.c();
    }

    public void f(Context context) {
        int i = 0;
        for (zv zvVar : aad.a()) {
            if (zvVar.b()) {
                i++;
                BaseJobAgent.requestAgent(context, zvVar.c, this.d);
            }
        }
        r6p.d("MessageHandler", "init: requestAgent size " + i);
        huc hucVar = yc9.NodeApi;
        Objects.requireNonNull(hucVar);
        AbsMsgAgent.G = new vm7(hucVar);
        AbsMsgAgent.F = new Function() { // from class: com.oplus.aiunit.vision.g5c
            @Override // androidx.core.util.Function
            public final Object apply(Object obj) {
                return this.a.g((String) obj);
            }
        };
    }

    public final /* synthetic */ String g(String str) {
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            List<PeerAccessory> listH = this.b.getOafController().h();
            r6p.d("MessageHandler", "AbsMsgAgent.macTransform from connected connectAccessory size: " + listH.size());
            for (PeerAccessory peerAccessory : listH) {
                if (str.equalsIgnoreCase(ByteUtils.byteToString(peerAccessory.getDeviceId()))) {
                    String address = peerAccessory.getAddress();
                    r6p.d("MessageHandler", "AbsMsgAgent.macTransform from " + d7b.a(str) + " to " + d7b.a(address));
                    return address;
                }
            }
        }
        return str;
    }

    public void h() {
        this.a.clear();
    }

    public void i(zv zvVar, String str) {
        AbsMsgAgent absMsgAgent = this.a.get(zvVar.c);
        if (absMsgAgent != null) {
            absMsgAgent.r(str);
            return;
        }
        r6p.k("MessageHandler", "requestLongConnection: not find " + zvVar.c);
    }

    public boolean j(String str, MessageEvent messageEvent, IResult iResult) {
        boolean zH;
        boolean z;
        byte[] bArr;
        List<tt9> listG;
        Iterator<tt9> it;
        String str2 = str;
        IResult iResult2 = iResult;
        int serviceId = messageEvent.getServiceId();
        int commandId = messageEvent.getCommandId();
        int sequence = messageEvent.getSequence();
        byte[] data = messageEvent.getData();
        int encryptOption = messageEvent.getEncryptOption();
        int i = 2;
        boolean z2 = true;
        boolean z3 = false;
        if (encryptOption == 0) {
            w9d device = this.b.getDevice(str2);
            zH = hx3.h(device != null ? device.G().getConnectionType() : -1);
        } else {
            zH = encryptOption == 2;
        }
        ArrayList arrayList = new ArrayList();
        Map<String, ServiceProfile> mapG = null;
        boolean z4 = true;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                z = z2;
                break;
            }
            mapG = z4 ? this.b.getOafController().g(str2, z2) : this.b.getOafController().g(str2, z3);
            z4 = !z4;
            if (mapG == null || mapG.isEmpty()) {
                z = z2;
            } else {
                List<tt9> listH = y6h.d().h(serviceId, commandId);
                if (listH != null) {
                    Iterator<tt9> it2 = listH.iterator();
                    while (it2.hasNext()) {
                        boolean z5 = z2;
                        tt9 next = it2.next();
                        if (!mapG.containsKey(next.b)) {
                            r6p.k("MessageHandler", "sendMessage: strict remote not register oaf " + next);
                            it2.remove();
                        }
                        z2 = z5;
                    }
                    z = z2;
                    arrayList.addAll(listH);
                } else {
                    z = z2;
                }
                if (arrayList.isEmpty() && (listG = y6h.d().g(serviceId, commandId)) != null) {
                    Iterator<tt9> it3 = listG.iterator();
                    while (it3.hasNext()) {
                        tt9 next2 = it3.next();
                        if (mapG.containsKey(next2.b)) {
                            it = it3;
                        } else {
                            StringBuilder sb = new StringBuilder();
                            it = it3;
                            sb.append("sendMessage: fuzzy remote not register oaf ");
                            sb.append(next2);
                            r6p.k("MessageHandler", sb.toString());
                            it.remove();
                        }
                        it3 = it;
                    }
                    arrayList.addAll(listG);
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            i2++;
            str2 = str;
            z2 = z;
            i = 2;
            z3 = false;
        }
        boolean z6 = z4;
        if (arrayList.isEmpty()) {
            String str3 = "sendMessage: not find Olink to OAF route seq=" + sequence + " " + serviceId + " " + commandId;
            r6p.b("MessageHandler", str3);
            tv9.a(iResult2, false, -1, str3);
            return false;
        }
        r6p.d("MessageHandler", "sendMessage: find Olink to OAF route " + serviceId + " to urns:" + Arrays.toString(arrayList.toArray()));
        Collections.sort(arrayList, new Comparator() { // from class: com.oplus.aiunit.vision.h5c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return i5c.a((tt9) obj, (tt9) obj2);
            }
        });
        int size = arrayList.size();
        int size2 = mapG != null ? mapG.size() : -1;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sendMessage: seq=");
        sb2.append(sequence);
        sb2.append(" sid=");
        sb2.append(serviceId);
        boolean z7 = zH;
        sb2.append(" cid=");
        sb2.append(commandId);
        byte[] bArr2 = data;
        sb2.append(" route=");
        sb2.append(size);
        sb2.append(" ser=");
        sb2.append(size2);
        sb2.append(" e=");
        sb2.append(encryptOption);
        sb2.append(" cache=");
        sb2.append(z6);
        r6p.d("MessageHandler", sb2.toString());
        Iterator it4 = arrayList.iterator();
        int iC = -1;
        int i3 = 0;
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            tt9 tt9Var = (tt9) it4.next();
            if (iC != -1 && tt9Var.c() != iC) {
                r6p.d("MessageHandler", "sendMessage: seq=" + sequence + " break at priority=" + iC + " next=" + tt9Var.c());
                break;
            }
            String str4 = tt9Var.a;
            int iB = tt9Var.b(commandId);
            if (iB > 255) {
                r6p.d("MessageHandler", "sendMessage: seq=" + sequence + " bad cid=" + iB);
                break;
            }
            AbsMsgAgent absMsgAgent = this.a.get(str4);
            if (absMsgAgent != null) {
                if (z7) {
                    bArr = bArr2;
                    absMsgAgent.v(str, iB, sequence, bArr, iResult2);
                    iResult2 = iResult;
                } else {
                    bArr = bArr2;
                    absMsgAgent.t(str, iB, sequence, bArr, iResult2);
                }
                i3++;
                iC = tt9Var.c();
            } else {
                bArr = bArr2;
                String str5 = "sendMessage: not find OAF agent " + str4;
                r6p.b("MessageHandler", str5);
                tv9.a(iResult2, false, -1, str5);
            }
            bArr2 = bArr;
        }
        r6p.d("MessageHandler", "sendMessage: seq=" + sequence + " sid=" + serviceId + " cid=" + commandId + " fire=" + i3);
        if (i3 != 0) {
            return z;
        }
        return false;
    }

    public void k(zv zvVar, String str) {
        AbsMsgAgent absMsgAgent = this.a.get(zvVar.c);
        if (absMsgAgent != null) {
            absMsgAgent.y(str);
            return;
        }
        r6p.k("MessageHandler", "stopLongConnection: not find " + zvVar.c);
    }
}
