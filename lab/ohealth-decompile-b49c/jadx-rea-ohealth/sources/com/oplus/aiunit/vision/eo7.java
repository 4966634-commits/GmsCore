package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.file.data.proto.FTCancel$FTCancelRequestResponse;
import com.oplus.wearable.linkservice.file.data.proto.FTComplete$FTCompleteRequestResponse;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.util.Random;

/* loaded from: classes12.dex */
public class eo7 {
    public static eo7 i;
    public Context a;
    public go7 b;
    public qd7 c;
    public kd7 d;
    public jd7 e;
    public Random f = new Random(System.currentTimeMillis());
    public sy3 g = new a();
    public final do7 h = new b();

    public class a extends sy3 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.sy3
        public void d(@NonNull DeviceInfo deviceInfo, int i) {
            ModuleInfo mainModuleInfo = deviceInfo.getMainModuleInfo();
            if (mainModuleInfo != null && mainModuleInfo.getState() == 3) {
                pd7.e().m(mainModuleInfo.getNodeId(), i, eo7.this.h);
                return;
            }
            ModuleInfo stubModuleInfo = deviceInfo.getStubModuleInfo();
            if (stubModuleInfo == null || stubModuleInfo.getState() != 3) {
                return;
            }
            pd7.e().m(stubModuleInfo.getNodeId(), i, eo7.this.h);
        }
    }

    public class b implements do7 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.do7
        public void onTransferComplete(FileTransferTask fileTransferTask) {
            r6p.d("FileTransferManager", "onTransferProgress: taskId=" + fileTransferTask.getTaskId() + " " + fileTransferTask.getTransferId() + " " + fileTransferTask.getErrorCode());
            if (!fileTransferTask.isReceiveTask() || fileTransferTask.getState() != FileTransferTask.State.CHECK) {
                if (!fileTransferTask.isReceiveTask()) {
                    pd7.e().o(fileTransferTask.getTaskId());
                }
                pd7.e().p(fileTransferTask.getNodeId(), fileTransferTask.getTaskId());
            }
            t6p.l().m(fileTransferTask);
            eo7.this.c(fileTransferTask.getNodeId());
        }

        @Override // com.oplus.aiunit.vision.do7
        public void onTransferProgress(FileTransferTask fileTransferTask) {
            r6p.d("FileTransferManager", "onTransferProgress: taskId=" + fileTransferTask.getTaskId() + " " + fileTransferTask.getTransferId() + " " + fileTransferTask.getProgress());
            t6p.l().n(fileTransferTask);
        }

        @Override // com.oplus.aiunit.vision.do7
        public void onTransferRequested(FileTransferTask fileTransferTask) {
            r6p.d("FileTransferManager", "onTransferRequested: " + fileTransferTask);
            t6p.l().o(fileTransferTask);
        }
    }

    public static eo7 e() {
        if (i == null) {
            i = new eo7();
        }
        return i;
    }

    public void b(String str) {
        FileTransferTask fileTransferTaskI = pd7.e().i(str);
        if (fileTransferTaskI != null) {
            r6p.a("FileTransferManager", "cancel: pending taskId=" + str);
            pd7.e().o(str);
            fileTransferTaskI.setState(FileTransferTask.State.CANCEL);
            fileTransferTaskI.setErrorCode(509);
            this.h.onTransferComplete(fileTransferTaskI);
            return;
        }
        dmm dmmVarJ = pd7.e().j(str);
        if (dmmVarJ == null) {
            return;
        }
        r6p.a("FileTransferManager", "cancel: sending taskId=" + str);
        dmmVarJ.s(dmmVarJ.y);
        this.e.b(dmmVarJ.h().getNodeId(), FTCancel$FTCancelRequestResponse.newBuilder().setTaskId(dmmVarJ.j()).build());
    }

    public synchronized void c(String str) {
        FileTransferTask fileTransferTaskF = pd7.e().f(str);
        if (fileTransferTaskF == null) {
            return;
        }
        int iL = pd7.e().l(str);
        ModuleInfo moduleInfoA = u88.a(str);
        if (moduleInfoA != null) {
            int connectionType = moduleInfoA.getConnectionType();
            if (iL < u88.b(connectionType)) {
                pd7.e().o(fileTransferTaskF.getTaskId());
                pd7.e().b(str, new dmm(fileTransferTaskF, this.h, this.e, connectionType));
                m(fileTransferTaskF.getTaskId());
            }
            return;
        }
        r6p.k("FileTransferManager", "checkNextTask: connectNode is null " + d7b.a(str));
        fileTransferTaskF.setState(FileTransferTask.State.FAILED);
        fileTransferTaskF.setErrorCode(504);
        this.h.onTransferComplete(fileTransferTaskF);
        pd7.e().o(fileTransferTaskF.getTaskId());
    }

    public final synchronized int d(String str) {
        int iD;
        iD = -(this.f.nextInt(2147483646) + 1);
        while (pd7.e().k(str, iD) != null) {
            r6p.d("FileTransferManager", "generateTransferId: exist id=" + iD);
            iD = d(str);
        }
        return iD;
    }

    public void f(Context context) {
        this.a = context;
        go7 go7Var = new go7();
        this.b = go7Var;
        jd7 jd7Var = new jd7(go7Var);
        this.e = jd7Var;
        rd7 rd7Var = new rd7(jd7Var, this.h);
        this.c = rd7Var;
        kd7 kd7Var = new kd7(rd7Var, this.h, this.e);
        this.d = kd7Var;
        this.b.c(kd7Var);
        zr5.k().b(this.g);
    }

    public final boolean g(int i2, FileTransferTask fileTransferTask) {
        dmm dmmVarJ = pd7.e().j(fileTransferTask.getTaskId());
        if (dmmVarJ == null) {
            r6p.b("FileTransferManager", "receiveFile: not find taskOperation for transferId=" + fileTransferTask.getTransferId());
            return false;
        }
        dmmVarJ.s(dmmVarJ.y);
        if (i2 != 0) {
            fileTransferTask.setErrorCode(i2);
            fileTransferTask.setState(FileTransferTask.State.FAILED);
            this.h.onTransferComplete(fileTransferTask);
        } else {
            i2 = dmmVarJ.k(this.a);
            if (i2 != 0) {
                fileTransferTask.setState(FileTransferTask.State.COMPLETE);
                fileTransferTask.setErrorCode(i2);
                this.h.onTransferComplete(fileTransferTask);
            }
        }
        dmmVarJ.p();
        return i2 == 0;
    }

    public boolean h(int i2, String str, String str2, String str3) {
        dmm dmmVarJ = pd7.e().j(str);
        if (dmmVarJ == null) {
            r6p.b("FileTransferManager", "transferId=" + str + " not exist");
            return false;
        }
        FileTransferTask fileTransferTaskH = dmmVarJ.h();
        synchronized (fileTransferTaskH) {
            try {
                if (fileTransferTaskH.getFinalSavePath() == null) {
                    fileTransferTaskH.setFinalSavePath(str3);
                    if (fileTransferTaskH.getState() == FileTransferTask.State.READY) {
                        fileTransferTaskH.setTargetPath(str2);
                        fileTransferTaskH.setState(FileTransferTask.State.TRANSFERING);
                        return g(i2, fileTransferTaskH);
                    }
                    r6p.b("FileTransferManager", "task has received id=" + str + " status=" + fileTransferTaskH.getState());
                    return false;
                }
                if (TextUtils.equals(fileTransferTaskH.getFinalSavePath(), str3)) {
                    r6p.k("FileTransferManager", "task has received " + str + " status=" + fileTransferTaskH.getState() + " oldPath=" + fileTransferTaskH.getFinalSavePath());
                    return true;
                }
                r6p.b("FileTransferManager", "task has received" + str + " status=" + fileTransferTaskH.getState() + " oldPath=" + fileTransferTaskH.getFinalSavePath() + " newPath=" + str3);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(String str, int i2) {
        r6p.a("FileTransferManager", "receiveFileComplete: taskId=" + str);
        dmm dmmVarJ = pd7.e().j(str);
        if (dmmVarJ != null) {
            this.e.g(dmmVarJ.h().getNodeId(), FTComplete$FTCompleteRequestResponse.newBuilder().setState(i2).setTaskId(dmmVarJ.j()).build());
            pd7.e().p(dmmVarJ.h().getNodeId(), str);
        } else {
            r6p.b("FileTransferManager", "receiveFileComplete: not find taskId=" + str);
        }
    }

    public void j(String str) {
        dmm dmmVarJ = pd7.e().j(str);
        if (dmmVarJ != null) {
            dmmVarJ.s(dmmVarJ.y);
            dmmVarJ.q();
        } else {
            r6p.b("FileTransferManager", "reject: not find taskOperation for taskId=" + str);
        }
    }

    public void k() {
        r6p.k("FileTransferManager", "release:");
        this.b.e();
        zr5.k().c(this.g);
        pd7.e().n(this.h);
    }

    public FileTransferTask l(String str, String str2, FileTransferTask fileTransferTask) {
        if (fileTransferTask == null) {
            r6p.b("FileTransferManager", "sendFile: task is null");
            return null;
        }
        m6p m6pVarK = t6p.l().k(str);
        if (m6pVarK == null || !m6pVarK.n(fileTransferTask.getServiceId())) {
            r6p.b("FileTransferManager", "sendFile: caller " + str + " not permit send file to " + fileTransferTask.getServiceId());
            return null;
        }
        FileTransferTask fileTransferTaskD = pd7.e().d(str2, fileTransferTask);
        if (fileTransferTaskD != null) {
            r6p.d("FileTransferManager", "sendFile: task exist with " + fileTransferTask);
            return fileTransferTaskD;
        }
        fileTransferTask.setTransferId(d(str2));
        fileTransferTask.setState(FileTransferTask.State.READY);
        r6p.a("FileTransferManager", "sendFile: " + fileTransferTask);
        pd7.e().a(str2, fileTransferTask);
        c(str2);
        return fileTransferTask;
    }

    public final void m(String str) {
        dmm dmmVarJ = pd7.e().j(str);
        if (dmmVarJ == null) {
            return;
        }
        int iL = dmmVarJ.l(this.a);
        FileTransferTask fileTransferTaskH = dmmVarJ.h();
        if (iL == 0) {
            dmmVarJ.t();
            return;
        }
        fileTransferTaskH.setState(FileTransferTask.State.COMPLETE);
        fileTransferTaskH.setErrorCode(iL);
        this.h.onTransferComplete(fileTransferTaskH);
    }
}
