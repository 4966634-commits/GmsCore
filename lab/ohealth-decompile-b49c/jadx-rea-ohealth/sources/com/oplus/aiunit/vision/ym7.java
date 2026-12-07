package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.util.Function;
import com.heytap.accessory.BaseJobAgent;
import com.heytap.accessory.bean.PeerAccessory;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.accessory.utils.ByteUtils;
import com.heytap.health.oaf.impl.ConnectHandler;
import com.heytap.health.watch.oaf.wrapper.AbsFtAgent;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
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
public class ym7 {
    public final ConnectHandler b;
    public final Map<String, FileTransferTask> a = new ConcurrentHashMap();
    public final Map<String, AbsFtAgent> c = new ConcurrentHashMap();
    public final vr9 d = new a();
    public final BaseJobAgent.RequestAgentCallback e = new b();

    public class a implements vr9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.vr9
        public void a(String str) {
            Map<String, ServiceProfile> mapD;
            r6p.d("FileHandler", "onPeerAgentsUpdated: need update all profile from oaf " + d7b.a(str));
            w9d device = ym7.this.b.getDevice(str);
            if (device == null || (mapD = device.D()) == null || mapD.isEmpty()) {
                return;
            }
            r6p.d("FileHandler", "onPeerAgentsUpdated: updated all profile from oaf " + Arrays.toString(mapD.keySet().toArray()));
        }

        @Override // com.oplus.aiunit.vision.vr9
        public void b(String str, int i, int i2) throws NoSuchAlgorithmException {
            String strA = v88.a(str, i);
            if (strA == null) {
                r6p.k("FileHandler", "handleOafOnTransferCompleted: taskId is null");
                return;
            }
            FileTransferTask fileTransferTask = (FileTransferTask) ym7.this.a.get(strA);
            if (fileTransferTask != null) {
                ym7.this.n(str, fileTransferTask, i2);
                return;
            }
            r6p.b("FileHandler", "handleOafOnTransferCompleted: not find taskInfo taskId=" + strA);
        }

        @Override // com.oplus.aiunit.vision.vr9
        public void c(int i, int i2) {
            Iterator it = ym7.this.a.entrySet().iterator();
            while (it.hasNext()) {
                FileTransferTask fileTransferTask = (FileTransferTask) ((Map.Entry) it.next()).getValue();
                if (Integer.valueOf(i).equals(fileTransferTask.getExtra().get("transactionId"))) {
                    ym7.this.n((String) fileTransferTask.getExtra().get(IDeviceEvent.FLAG_MAC), fileTransferTask, i2);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.vr9
        public void d(String str, int i, int i2) throws NoSuchAlgorithmException {
            r6p.d("FileHandler", "handleOafOnProgressChanged: mac = " + d7b.a(str) + ", transactionId = " + i + ", progress = " + i2);
            String strA = v88.a(str, i);
            if (strA == null) {
                r6p.k("FileHandler", "handleOafOnProgressChanged: taskId is null");
                return;
            }
            FileTransferTask fileTransferTask = (FileTransferTask) ym7.this.a.get(strA);
            if (fileTransferTask != null) {
                ym7.this.o(str, fileTransferTask, i2);
                return;
            }
            r6p.b("FileHandler", "handleOafOnProgressChanged: not find taskInfo taskId=" + strA);
        }

        @Override // com.oplus.aiunit.vision.vr9
        public void e(AbsFtAgent absFtAgent, String str, int i, int i2, String str2, FileTransferTask fileTransferTask) throws NoSuchAlgorithmException {
            if (str2 == null) {
                r6p.b("FileHandler", "handleOafOnTransferRequested: not found olinkUri");
                return;
            }
            String strA = v88.a(str, i);
            if (strA == null) {
                r6p.k("FileHandler", "handleOafOnTransferRequested: taskId is null");
                return;
            }
            fileTransferTask.setTaskId(strA);
            fileTransferTask.setServiceId(i2);
            fileTransferTask.setUri(str2);
            ym7.this.a.put(fileTransferTask.getTaskId(), fileTransferTask);
            ym7.this.p(str, fileTransferTask);
        }
    }

    public class b implements BaseJobAgent.RequestAgentCallback {
        public b() {
        }

        @Override // com.heytap.accessory.BaseJobAgent.RequestAgentCallback
        public void onAgentAvailable(BaseJobAgent baseJobAgent) {
            String name = baseJobAgent.getClass().getName();
            r6p.d("FileHandler", "onAgentAvailable: " + name);
            AbsFtAgent absFtAgent = (AbsFtAgent) baseJobAgent;
            ym7.this.c.put(name, absFtAgent);
            absFtAgent.D(ym7.this.d);
        }

        @Override // com.heytap.accessory.BaseJobAgent.RequestAgentCallback
        public void onError(int i, String str) {
            r6p.b("FileHandler", "onError: " + i + " " + str);
        }
    }

    public ym7(ConnectHandler connectHandler) {
        this.b = connectHandler;
    }

    public static /* synthetic */ int a(cd7 cd7Var, cd7 cd7Var2) {
        return cd7Var2.c() - cd7Var.c();
    }

    public void j(String str) {
        Object obj;
        r6p.d("FileHandler", "cancelFile: " + str);
        FileTransferTask fileTransferTask = this.a.get(str);
        if (fileTransferTask == null) {
            r6p.b("FileHandler", "cancelFile: not find taskId=" + str);
            return;
        }
        AbsFtAgent absFtAgent = (AbsFtAgent) fileTransferTask.getExtra().get("FileTransferAgent");
        if (absFtAgent != null) {
            long jLongValue = (!fileTransferTask.isReceiveTask() || (obj = fileTransferTask.getExtra().get("connectionId")) == null) ? 0L : ((Long) obj).longValue();
            Object obj2 = fileTransferTask.getExtra().get("transactionId");
            absFtAgent.o(jLongValue, obj2 != null ? ((Integer) obj2).intValue() : 0);
        } else {
            r6p.b("FileHandler", "cancelFile: send task FileTransferAgent is null" + str);
        }
    }

    public final boolean k(String str) throws IOException {
        boolean zCreateNewFile;
        if (TextUtils.isEmpty(str)) {
            r6p.b("FileHandler", "filePath is empty");
            return false;
        }
        if (str.startsWith("content://")) {
            r6p.a("FileHandler", "createFile: filePath is uri " + str);
            return true;
        }
        File file = new File(str);
        if (file.exists()) {
            r6p.a("FileHandler", "createFile: try delete exist file " + str);
            if (!file.delete()) {
                r6p.d("FileHandler", "createFile: delete exist file failed " + str);
            }
        }
        if (file.exists()) {
            return true;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null || (parentFile.exists() && !parentFile.isFile())) {
            zCreateNewFile = false;
        } else {
            zCreateNewFile = parentFile.mkdirs();
            if (!zCreateNewFile) {
                r6p.b("FileHandler", "createFile: create parentFile failed ");
                return false;
            }
        }
        try {
            zCreateNewFile = file.createNewFile();
        } catch (IOException e) {
            r6p.b("FileHandler", "createFile: ex " + e);
        }
        if (zCreateNewFile) {
            r6p.d("FileHandler", "createFile: create rcv file ");
            return true;
        }
        r6p.b("FileHandler", "createFile: create rcv file failed " + str);
        return false;
    }

    public void l(Context context) {
        int i = 0;
        for (zv zvVar : aad.a()) {
            if (zvVar.a()) {
                i++;
                BaseJobAgent.requestAgent(context, zvVar.c, this.e);
            }
        }
        r6p.d("FileHandler", "init: requestAgent size " + i);
        huc hucVar = yc9.NodeApi;
        Objects.requireNonNull(hucVar);
        AbsFtAgent.J = new vm7(hucVar);
        AbsFtAgent.I = new Function() { // from class: com.oplus.aiunit.vision.wm7
            @Override // androidx.core.util.Function
            public final Object apply(Object obj) {
                return this.a.m((String) obj);
            }
        };
    }

    public final /* synthetic */ String m(String str) {
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            List<PeerAccessory> listH = this.b.getOafController().h();
            r6p.d("FileHandler", "AbsFtAgent.macTransform connectAccessory size：" + listH.size());
            for (PeerAccessory peerAccessory : listH) {
                if (str.equalsIgnoreCase(ByteUtils.byteToString(peerAccessory.getDeviceId()))) {
                    String address = peerAccessory.getAddress();
                    r6p.d("FileHandler", "AbsFtAgent.macTransform from " + d7b.a(str) + " to " + d7b.a(address));
                    return address;
                }
            }
        }
        return str;
    }

    public final void n(String str, FileTransferTask fileTransferTask, int i) {
        fileTransferTask.setErrorCode(i);
        hp2.m().E(str, fileTransferTask);
    }

    public final void o(String str, FileTransferTask fileTransferTask, int i) {
        fileTransferTask.setProgress(i);
        hp2.m().C(str, fileTransferTask);
    }

    public final void p(String str, FileTransferTask fileTransferTask) {
        hp2.m().G(str, fileTransferTask);
    }

    public boolean q(String str, String str2) {
        r6p.a("FileHandler", "receiveFile: taskId=" + str + " filePath=" + str2);
        FileTransferTask fileTransferTask = this.a.get(str);
        if (fileTransferTask == null) {
            r6p.b("FileHandler", "receiveFile: not find taskId=" + str);
            return false;
        }
        if (!fileTransferTask.isReceiveTask()) {
            r6p.b("FileHandler", "receiveFile: send task can not receive" + str);
            return false;
        }
        AbsFtAgent absFtAgent = (AbsFtAgent) fileTransferTask.getExtra().get("FileTransferAgent");
        if (absFtAgent == null) {
            r6p.b("FileHandler", "receiveFile: send task FileTransferAgent is null" + str);
            return false;
        }
        Object obj = fileTransferTask.getExtra().get("connectionId");
        long jLongValue = obj != null ? ((Long) obj).longValue() : 0L;
        Object obj2 = fileTransferTask.getExtra().get("transactionId");
        int iIntValue = obj2 != null ? ((Integer) obj2).intValue() : 0;
        if (k(str2)) {
            return absFtAgent.x(jLongValue, iIntValue, str2);
        }
        return false;
    }

    public void r(String str) {
        FileTransferTask fileTransferTask = this.a.get(str);
        if (fileTransferTask == null) {
            r6p.b("FileHandler", "receiveFile: not find taskId=" + str);
            return;
        }
        AbsFtAgent absFtAgent = (AbsFtAgent) fileTransferTask.getExtra().get("FileTransferAgent");
        if (absFtAgent == null) {
            r6p.b("FileHandler", "receiveFile: send task FileTransferAgent is null" + str);
            return;
        }
        Object obj = fileTransferTask.getExtra().get("connectionId");
        long jLongValue = obj != null ? ((Long) obj).longValue() : 0L;
        Object obj2 = fileTransferTask.getExtra().get("transactionId");
        absFtAgent.y(jLongValue, obj2 != null ? ((Integer) obj2).intValue() : 0);
    }

    public void s() {
        this.a.clear();
    }

    public void t(zv zvVar, String str) {
        AbsFtAgent absFtAgent = this.c.get(zvVar.c);
        if (absFtAgent != null) {
            absFtAgent.z(str);
            return;
        }
        r6p.k("FileHandler", "requestLongConnection: not find " + zvVar.c);
    }

    public String u(String str, String str2, int i, String str3, Uri uri) throws NoSuchAlgorithmException {
        String str4;
        List<cd7> listE;
        r6p.d("FileHandler", "sendFile: mac = " + d7b.a(str) + ", uri = " + str2 + ", sid = " + i + ", filePath = " + str3);
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        int iB = 0;
        boolean z2 = true;
        int i2 = 0;
        Map<String, ServiceProfile> mapG = null;
        while (true) {
            if (i2 >= 2) {
                str4 = null;
                break;
            }
            mapG = z2 ? this.b.getOafController().g(str, z) : this.b.getOafController().g(str, false);
            z2 = !z2;
            if (mapG != null && !mapG.isEmpty()) {
                List<cd7> listF = y6h.d().f(i, str2);
                if (listF != null) {
                    Iterator<cd7> it = listF.iterator();
                    while (it.hasNext()) {
                        cd7 next = it.next();
                        if (!mapG.containsKey(next.b)) {
                            r6p.k("FileHandler", "sendFile: strict remote not register oaf " + next);
                            it.remove();
                        }
                    }
                    str4 = null;
                    arrayList.addAll(listF);
                } else {
                    str4 = null;
                }
                if (arrayList.isEmpty() && (listE = y6h.d().e(i, str2)) != null) {
                    Iterator<cd7> it2 = listE.iterator();
                    while (it2.hasNext()) {
                        cd7 next2 = it2.next();
                        if (!mapG.containsKey(next2.b)) {
                            r6p.k("FileHandler", "sendFile: fuzzy remote not register oaf " + next2);
                            it2.remove();
                        }
                    }
                    arrayList.addAll(listE);
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            i2++;
            z = true;
        }
        if (arrayList.isEmpty()) {
            r6p.b("FileHandler", "sendMessage: not find Olink to OAF route " + i + " " + str2);
            return str4;
        }
        r6p.d("FileHandler", "sendMessage: fond Olink to OAF route " + i + " to urns:" + Arrays.toString(arrayList.toArray()));
        Collections.sort(arrayList, new Comparator() { // from class: com.oplus.aiunit.vision.xm7
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ym7.a((cd7) obj, (cd7) obj2);
            }
        });
        r6p.d("FileHandler", "sendMessage: sid=" + i + " uri=" + str2 + " route=" + arrayList.size() + " ser=" + (mapG != null ? mapG.size() : -1));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            cd7 cd7Var = (cd7) it3.next();
            String str5 = cd7Var.a;
            Iterator it4 = it3;
            String strB = cd7Var.b(str2);
            AbsFtAgent absFtAgent = this.c.get(str5);
            if (absFtAgent != null) {
                FileTransferTask fileTransferTask = new FileTransferTask();
                fileTransferTask.setUri(str2);
                fileTransferTask.setNodeId(str);
                fileTransferTask.setServiceId(i);
                fileTransferTask.setFileName(new File(str3).getName());
                fileTransferTask.setReceiveTask(false);
                fileTransferTask.getExtra().put("FileTransferAgent", absFtAgent);
                r6p.d("FileHandler", "sendFile: start 1 send " + str3);
                try {
                    iB = absFtAgent.B(str, str3, strB, fileTransferTask, uri);
                } catch (Exception e) {
                    r6p.c("FileHandler", "sendFile: 3 exception ", e);
                }
                r6p.d("FileHandler", "sendFile: start 2 end " + str3 + " transactionId=" + iB + " priority=" + cd7Var.c());
                fileTransferTask.getExtra().put("transactionId", Integer.valueOf(iB));
                fileTransferTask.getExtra().put(IDeviceEvent.FLAG_MAC, str);
                if (iB == -1) {
                    r6p.b("FileHandler", "sendFile: failed invalid id");
                    return str4;
                }
                String strA = v88.a(str, iB);
                if (strA == null) {
                    r6p.k("FileHandler", "sendFile: taskId is null");
                    return str4;
                }
                r6p.d("FileHandler", "sendFile: taskId=" + strA);
                fileTransferTask.setTaskId(strA);
                this.a.put(strA, fileTransferTask);
                return strA;
            }
            it3 = it4;
        }
        r6p.d("FileHandler", "sendMessage: sid=" + i + " uri=" + str2 + " fire=0");
        return str4;
    }

    public void v(zv zvVar, String str) {
        AbsFtAgent absFtAgent = this.c.get(zvVar.c);
        if (absFtAgent != null) {
            absFtAgent.F(str);
            return;
        }
        r6p.k("FileHandler", "stopLongConnection: not find " + zvVar.c);
    }
}
