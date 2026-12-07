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
public class xo7 implements un4.a {
    public Map<String, e0i> i;
    public Map<String, dgd> j;

    public class a implements wr9 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.wr9
        public void a(String str, yn7 yn7Var) {
            xo7.this.m(str, yn7Var);
        }

        @Override // com.oplus.aiunit.vision.wr9
        public void b(String str, yn7 yn7Var) {
        }
    }

    public class b implements wr9 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.wr9
        public void a(String str, yn7 yn7Var) {
            xo7.this.s(str, yn7Var);
        }

        @Override // com.oplus.aiunit.vision.wr9
        public void b(String str, yn7 yn7Var) {
            xo7.this.u(str, yn7Var);
        }
    }

    public class c implements wr9 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.wr9
        public void a(String str, yn7 yn7Var) {
            xo7.this.r(str, yn7Var);
        }

        @Override // com.oplus.aiunit.vision.wr9
        public void b(String str, yn7 yn7Var) {
            xo7.this.t(str, yn7Var);
        }
    }

    public static class d {
        public static final xo7 a = new xo7();
    }

    private void i(String str, String str2, String str3, String str4, bed<zn7> bedVar) {
        e0i e0iVar = new e0i();
        e0iVar.e(str4);
        e0iVar.f(str2);
        e0iVar.d(str3);
        e0iVar.c(bedVar);
        j(str4, e0iVar);
        y(str2, str4, str3, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(String str, yn7 yn7Var) {
        dgd value;
        for (Map.Entry<String, dgd> entry : this.j.entrySet()) {
            if (TextUtils.equals(entry.getKey(), yn7Var.i()) && (value = entry.getValue()) != null) {
                lo4.devicePrimary.fileApi.receiveFile(yn7Var.h(), value.c(str));
            }
        }
    }

    public static xo7 n() {
        return d.a;
    }

    private synchronized List<String> o() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<Map.Entry<String, e0i>> it = this.i.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(String str, yn7 yn7Var) {
        dgd dgdVar = this.j.get(yn7Var.i());
        if (dgdVar != null) {
            dgdVar.b(str, yn7Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(String str, yn7 yn7Var) {
        dgd dgdVar = this.j.get(yn7Var.i());
        if (dgdVar != null) {
            dgdVar.a(str, yn7Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(String str, yn7 yn7Var) {
        String strH = yn7Var.h();
        int iA = yn7Var.a();
        String strI = yn7Var.i();
        e0i e0iVar = this.i.get(strH);
        if (e0iVar == null) {
            hnp.g("FileTransmitManager", "[onTransferCompleted] --> task uri = " + strI + " is not in task,and no handle.");
            return;
        }
        hnp.a("FileTransmitManager", "[onTransferCompleted] --> sendRecordInfo " + e0iVar);
        bed<zn7> bedVarA = e0iVar.a();
        if (iA == 0) {
            v(bedVarA);
        } else if (iA == 509) {
            hnp.g("FileTransmitManager", "[onTransferCompleted] --> send " + strI + ", cancel file send.");
            w(bedVarA, "file send cancel ");
        } else if (iA == 9) {
            hnp.a("FileTransmitManager", "[onTransferCompleted] --> user cancel file,and not need callback. ");
        } else if (iA == 515) {
            hnp.a("FileTransmitManager", "[onTransferCompleted] --> rx user cancle file and not need handle.");
        } else if (iA == 14) {
            hnp.a("FileTransmitManager", "[onTransferCompleted] --> ERROR_FT_USER_LOCKED");
            w(bedVarA, "ERROR_FT_USER_LOCKED");
        } else {
            w(bedVarA, "ErrorCode = " + yn7Var.a());
        }
        z(strH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(String str, yn7 yn7Var) {
        String strH = yn7Var.h();
        e0i e0iVar = this.i.get(strH);
        hnp.a("FileTransmitManager", "[onProgressChanged] --> sendRecordInfo " + e0iVar);
        x(e0iVar.a(), new zn7(strH, yn7Var.b(), yn7Var.f()));
    }

    private <T> void v(bed<T> bedVar) {
        if (bedVar != null) {
            bedVar.onComplete();
        }
    }

    private <T> void w(bed<T> bedVar, String str) {
        if (bedVar != null) {
            bedVar.onError(new Throwable(str));
        }
    }

    private <T> void x(bed<T> bedVar, T t) {
        if (bedVar != null) {
            bedVar.onNext(t);
        }
    }

    private void y(String str, String str2, String str3, String str4) {
        yn7 yn7Var = new yn7();
        yn7Var.l(hp7.l(str3));
        yn7Var.o(0);
        yn7Var.s(str);
        yn7Var.r(str2);
        u(str4, yn7Var);
    }

    private void z(String str) {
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

    public final void j(String str, e0i e0iVar) {
        hnp.a("FileTransmitManager", "[addPendTask] --> sendRecordInfo " + e0iVar);
        this.i.put(str, e0iVar);
    }

    public synchronized void k(String str, String str2, bed<zn7> bedVar) throws Throwable {
        Throwable th;
        xo7 xo7Var;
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
                    xo7Var = this;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                xo7Var = this;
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

    public List<e0i> p() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, e0i>> it = this.i.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return arrayList;
    }

    public final void q(String str, String str2, yn7 yn7Var, @NotNull wr9 wr9Var) {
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
            wr9Var.b(str2, yn7Var);
            return;
        }
        if (this.j.containsKey(strI)) {
            wr9Var.a(str2, yn7Var);
            return;
        }
        hnp.g("FileTransmitManager", "[" + str + "] Not register send and receiver task,and return");
    }

    public xo7() {
        this.i = new HashMap();
        this.j = new HashMap();
        xf3.a().b(this);
    }
}
