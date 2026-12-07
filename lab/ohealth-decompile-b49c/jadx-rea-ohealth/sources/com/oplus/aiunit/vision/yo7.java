package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.aiunit.vision.un4;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class yo7 implements un4.a {
    public static final yo7 k = new yo7();
    public Map<String, f0i> i = new HashMap();
    public Map<String, egd> j = new HashMap();

    public class a implements xr9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.xr9
        public void a(String str, yn7 yn7Var) {
            yo7.this.m(str, yn7Var);
        }

        @Override // com.oplus.aiunit.vision.xr9
        public void b(String str, yn7 yn7Var) {
        }
    }

    public class b implements xr9 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.xr9
        public void a(String str, yn7 yn7Var) {
            yo7.this.s(str, yn7Var);
        }

        @Override // com.oplus.aiunit.vision.xr9
        public void b(String str, yn7 yn7Var) {
            yo7.this.u(str, yn7Var);
        }
    }

    public class c implements xr9 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.xr9
        public void a(String str, yn7 yn7Var) {
            yo7.this.r(str, yn7Var);
        }

        @Override // com.oplus.aiunit.vision.xr9
        public void b(String str, yn7 yn7Var) {
            yo7.this.t(str, yn7Var);
        }
    }

    public yo7() {
        yf3.a(this);
    }

    public static yo7 n() {
        return k;
    }

    public final void A(String str) {
        hnp.a("FileTransmitManager", "[removePendTask] --> taskId " + str);
        this.i.remove(str);
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public synchronized void a(String str, yn7 yn7Var) {
        q("onProgressChanged", str, yn7Var, new b());
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public synchronized void b(String str, yn7 yn7Var) {
        q("onTransferCompleted", str, yn7Var, new c());
    }

    @Override // com.oplus.aiunit.vision.un4.a
    public synchronized void c(String str, yn7 yn7Var) {
        q("onTransferRequested", str, yn7Var, new a());
    }

    public final void i(String str, String str2, String str3, String str4, bed<ao7> bedVar) {
        f0i f0iVar = new f0i();
        f0iVar.e(str4);
        f0iVar.f(str2);
        f0iVar.d(str3);
        f0iVar.c(bedVar);
        j(str4, f0iVar);
        y(str2, str4, str3, str);
    }

    public final void j(String str, f0i f0iVar) {
        hnp.a("FileTransmitManager", "[addPendTask] --> sendRecordInfo " + f0iVar);
        this.i.put(str, f0iVar);
    }

    public synchronized void k(String str, String str2, bed<ao7> bedVar) throws Throwable {
        Throwable th;
        yo7 yo7Var;
        try {
            if (str2 == null || str == null) {
                hnp.b("FileTransmitManager", "[sendFile] -->failed: apiClient == null) || (filePath == null");
                w(bedVar, "apiClient == null");
                return;
            }
            try {
                List<Node> connectedNodes = lo4.managerApi.getConnectedNodes();
                if (connectedNodes == null || connectedNodes.size() == 0 || connectedNodes.get(0) == null) {
                    hnp.b("FileTransmitManager", "[sendFile] --> nodeList size error");
                    w(bedVar, "No Connected Watch");
                    return;
                }
                hnp.a("FileTransmitManager", "[sendFile] --> start send file: uri=" + str + ",filePath=" + str2);
                Node node = connectedNodes.get(0);
                String strA = lo4.devicePrimary.fileApi.a(node.getMainModule().getMacAddress(), str, 13, str2);
                if (!TextUtils.isEmpty(strA)) {
                    hnp.a("FileTransmitManager", "[sendFile] --> mCurrentTaskId=" + strA);
                    i(node.getNodeId(), str, str2, strA, bedVar);
                    return;
                }
                try {
                    w(bedVar, "task id is empty");
                } catch (Throwable th2) {
                    th = th2;
                    yo7Var = this;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                yo7Var = this;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public synchronized void l(String str, bed<String> bedVar) {
        hnp.a("FileTransmitManager", "[cancelSendAddWf] --> cancel success taskId=" + str);
        lo4.devicePrimary.fileApi.cancelFile(str);
        x(bedVar, str);
    }

    public final void m(String str, yn7 yn7Var) {
        egd value;
        for (Map.Entry<String, egd> entry : this.j.entrySet()) {
            if (TextUtils.equals(entry.getKey(), yn7Var.i()) && (value = entry.getValue()) != null) {
                String strC = value.c(str, yn7Var);
                if (TextUtils.isEmpty(strC)) {
                    hnp.g("FileTransmitManager", "[dispatchRecFileMsg] no handle rec and return. fileTaskInfo " + yn7Var);
                } else {
                    lo4.devicePrimary.fileApi.receiveFile(yn7Var.h(), strC);
                }
            }
        }
    }

    public final synchronized List<String> o() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<Map.Entry<String, f0i>> it = this.i.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey());
        }
        return arrayList;
    }

    public List<f0i> p() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, f0i>> it = this.i.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return arrayList;
    }

    public final void q(String str, String str2, yn7 yn7Var, @NotNull xr9 xr9Var) {
        hnp.a("FileTransmitManager", "[" + str + "] nodeId = " + str2);
        if (yn7Var == null) {
            hnp.a("FileTransmitManager", "[filter] fileTaskInfo = null.");
            return;
        }
        hnp.a("FileTransmitManager", "[" + str + "] -->  taskId  = " + yn7Var.h() + " uri  = " + yn7Var.i() + " nodeId  = " + str2 + " fileName  = " + yn7Var.b() + " progress  = " + yn7Var.f() + " errorCode  = " + yn7Var.a());
        String strI = yn7Var.i();
        if (strI == null) {
            hnp.a("FileTransmitManager", "[" + str + "] fileTaskInfo Uri = null.");
            return;
        }
        List<String> listO = o();
        hnp.a("FileTransmitManager", "[" + str + "] fileTaskInfo uri list" + listO);
        if (listO.contains(yn7Var.h())) {
            xr9Var.b(str2, yn7Var);
            return;
        }
        if (this.j.containsKey(strI)) {
            xr9Var.a(str2, yn7Var);
            return;
        }
        hnp.g("FileTransmitManager", "[" + str + "] Not register send and receiver task,and return");
    }

    public final void r(String str, yn7 yn7Var) {
        egd egdVar = this.j.get(yn7Var.i());
        if (egdVar != null) {
            egdVar.b(str, yn7Var);
        }
    }

    public final void s(String str, yn7 yn7Var) {
        egd egdVar = this.j.get(yn7Var.i());
        if (egdVar != null) {
            egdVar.a(str, yn7Var);
        }
    }

    public final void t(String str, yn7 yn7Var) {
        String strH = yn7Var.h();
        int iA = yn7Var.a();
        String strI = yn7Var.i();
        f0i f0iVar = this.i.get(strH);
        if (f0iVar == null) {
            hnp.g("FileTransmitManager", "[onTransferCompleted] --> task uri = " + strI + " is not in task,and no handle.");
            return;
        }
        hnp.a("FileTransmitManager", "[onTransferCompleted] --> sendRecordInfo " + f0iVar);
        bed<ao7> bedVarA = f0iVar.a();
        if (iA == 0) {
            v(bedVarA);
        } else if (iA == 509) {
            hnp.g("FileTransmitManager", "[onTransferCompleted] --> send " + strI + ", cancel file send.");
            w(bedVarA, "file send cancel ");
        } else if (iA == 9) {
            hnp.a("FileTransmitManager", "[onTransferCompleted] --> user cancel file,and not need callback. ");
        } else if (iA == 14) {
            hnp.a("FileTransmitManager", "[onTransferCompleted] --> ERROR_FT_USER_LOCKED");
            w(bedVarA, "ERROR_FT_USER_LOCKED");
        } else {
            w(bedVarA, "ErrorCode = " + yn7Var.a());
        }
        A(strH);
    }

    public final void u(String str, yn7 yn7Var) {
        String strH = yn7Var.h();
        f0i f0iVar = this.i.get(strH);
        hnp.a("FileTransmitManager", "[onProgressChanged] --> sendRecordInfo " + f0iVar);
        x(f0iVar.a(), new ao7(strH, yn7Var.b(), yn7Var.f()));
    }

    public final <T> void v(bed<T> bedVar) {
        if (bedVar != null) {
            bedVar.onComplete();
        }
    }

    public final <T> void w(bed<T> bedVar, String str) {
        if (bedVar != null) {
            bedVar.onError(new Throwable(str));
        }
    }

    public final <T> void x(bed<T> bedVar, T t) {
        if (bedVar != null) {
            bedVar.onNext(t);
        }
    }

    public final void y(String str, String str2, String str3, String str4) {
        yn7 yn7Var = new yn7();
        yn7Var.l(hp7.l(str3));
        yn7Var.o(0);
        yn7Var.s(str);
        yn7Var.r(str2);
        u(str4, yn7Var);
    }

    public void z(String str, egd egdVar) {
        this.j.put(str, egdVar);
    }
}
