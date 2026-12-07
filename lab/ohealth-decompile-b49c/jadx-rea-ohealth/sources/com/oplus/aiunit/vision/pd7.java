package com.oplus.aiunit.vision;

import android.os.HandlerThread;
import android.text.TextUtils;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes12.dex */
public class pd7 {
    public static pd7 e;
    public final zva<String, FileTransferTask> a = new zva<>();
    public final HashMap<String, dmm> b = new HashMap<>();
    public final HashMap<String, HandlerThread> c = new HashMap<>();
    public final Object d = new Object();

    public static pd7 e() {
        if (e == null) {
            e = new pd7();
        }
        return e;
    }

    public void a(String str, FileTransferTask fileTransferTask) {
        if (str == null) {
            r6p.b("FTTaskQueueManager", "addPendingTask: nodeId is null");
            return;
        }
        synchronized (this.d) {
            this.a.d(fileTransferTask.getTaskId(), fileTransferTask);
        }
    }

    public void b(String str, dmm dmmVar) {
        if (str == null) {
            r6p.b("FTTaskQueueManager", "addTransferringTaskOperation: nodeId is null");
            return;
        }
        synchronized (this.d) {
            try {
                HandlerThread handlerThread = this.c.get(str);
                if (handlerThread == null) {
                    handlerThread = new HandlerThread("file");
                    handlerThread.start();
                    this.c.put(str, handlerThread);
                }
                dmmVar.m(handlerThread);
                this.b.put(dmmVar.i(), dmmVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c(FileTransferTask fileTransferTask, FileTransferTask fileTransferTask2) {
        return Arrays.equals(fileTransferTask.getMD5(), fileTransferTask2.getMD5()) && fileTransferTask.getFilePath().equalsIgnoreCase(fileTransferTask2.getFilePath()) && Objects.equals(fileTransferTask.getUri(), fileTransferTask.getUri()) && Objects.equals(fileTransferTask.getNodeId(), fileTransferTask.getNodeId());
    }

    public FileTransferTask d(String str, FileTransferTask fileTransferTask) {
        if (str == null) {
            r6p.b("FTTaskQueueManager", "findExistSendTask: nodeId is null");
            return null;
        }
        if (fileTransferTask == null) {
            return null;
        }
        synchronized (this.d) {
            try {
                for (FileTransferTask fileTransferTask2 : g(str)) {
                    if (!fileTransferTask2.isReceiveTask() && c(fileTransferTask2, fileTransferTask)) {
                        return fileTransferTask2;
                    }
                }
                Iterator<dmm> it = h(str).iterator();
                while (it.hasNext()) {
                    FileTransferTask fileTransferTaskH = it.next().h();
                    if (!fileTransferTaskH.isReceiveTask() && c(fileTransferTaskH, fileTransferTask)) {
                        return fileTransferTaskH;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public FileTransferTask f(String str) {
        if (str == null) {
            r6p.b("FTTaskQueueManager", "addPendingTask: nodeId is null");
            return null;
        }
        synchronized (this.d) {
            try {
                for (FileTransferTask fileTransferTask : g(str)) {
                    if (TextUtils.equals(fileTransferTask.getNodeId(), str)) {
                        return fileTransferTask;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List<FileTransferTask> g(String str) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.d) {
            try {
                Iterator<FileTransferTask> it = this.a.b().iterator();
                while (it.hasNext()) {
                    FileTransferTask next = it.next();
                    if (TextUtils.equals(next.getNodeId(), str)) {
                        arrayList.add(next);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final List<dmm> h(String str) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.d) {
            try {
                for (dmm dmmVar : this.b.values()) {
                    if (TextUtils.equals(dmmVar.h().getNodeId(), str)) {
                        arrayList.add(dmmVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public FileTransferTask i(String str) {
        FileTransferTask fileTransferTaskC;
        if (str == null) {
            r6p.b("FTTaskQueueManager", "addPendingTask: taskId is null ");
            return null;
        }
        synchronized (this.d) {
            fileTransferTaskC = this.a.c(str);
        }
        return fileTransferTaskC;
    }

    public dmm j(String str) {
        dmm dmmVar;
        synchronized (this.d) {
            dmmVar = this.b.get(str);
        }
        return dmmVar;
    }

    public dmm k(String str, int i) throws NoSuchAlgorithmException {
        dmm dmmVar;
        if (str == null) {
            r6p.b("FTTaskQueueManager", "getTransferringTaskOperation: nodeId is null");
            return null;
        }
        String strGenerateTaskId = FileTransferTask.generateTaskId(str, i);
        if (strGenerateTaskId == null) {
            r6p.b("FTTaskQueueManager", "getTransferringTaskOperation: taskId is null ");
            return null;
        }
        synchronized (this.d) {
            dmmVar = this.b.get(strGenerateTaskId);
        }
        return dmmVar;
    }

    public int l(String str) {
        int i = 0;
        if (str == null) {
            r6p.b("FTTaskQueueManager", "getTransferringTaskSize: nodeId is null");
            return 0;
        }
        synchronized (this.d) {
            try {
                Iterator<dmm> it = h(str).iterator();
                while (it.hasNext()) {
                    if (!it.next().h().isReceiveTask()) {
                        i++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public void m(String str, int i, do7 do7Var) {
        HandlerThread handlerThreadRemove;
        if (str == null) {
            r6p.b("FTTaskQueueManager", "handleDeviceDisconnected: nodeId is null");
            return;
        }
        for (FileTransferTask fileTransferTask : g(str)) {
            fileTransferTask.setState(FileTransferTask.State.FAILED);
            fileTransferTask.setErrorCode(504);
            do7Var.onTransferComplete(fileTransferTask);
            synchronized (this.d) {
                this.a.e(fileTransferTask.getTaskId());
            }
        }
        for (dmm dmmVar : h(str)) {
            dmmVar.e();
            FileTransferTask fileTransferTaskH = dmmVar.h();
            fileTransferTaskH.setState(FileTransferTask.State.FAILED);
            fileTransferTaskH.setErrorCode(504);
            do7Var.onTransferComplete(fileTransferTaskH);
            synchronized (this.d) {
                this.b.remove(dmmVar.i());
                dmmVar.r();
            }
        }
        synchronized (this.d) {
            try {
                if (h(str).size() == 0 && (handlerThreadRemove = this.c.remove(str)) != null) {
                    handlerThreadRemove.quitSafely();
                }
            } finally {
            }
        }
    }

    public synchronized void n(do7 do7Var) {
        ArrayList<dmm> arrayList;
        try {
            ArrayList<FileTransferTask> arrayListB = this.a.b();
            synchronized (this.d) {
                arrayList = new ArrayList(this.b.values());
            }
            for (FileTransferTask fileTransferTask : arrayListB) {
                fileTransferTask.setState(FileTransferTask.State.FAILED);
                fileTransferTask.setErrorCode(ScreenMirrorSportProto.DataType.DETAIL_AVG_ROTATIONS_PER_MINUTE_VALUE);
                do7Var.onTransferComplete(fileTransferTask);
            }
            for (dmm dmmVar : arrayList) {
                dmmVar.e();
                FileTransferTask fileTransferTaskH = dmmVar.h();
                fileTransferTaskH.setState(FileTransferTask.State.FAILED);
                fileTransferTaskH.setErrorCode(ScreenMirrorSportProto.DataType.DETAIL_AVG_ROTATIONS_PER_MINUTE_VALUE);
                do7Var.onTransferComplete(fileTransferTaskH);
            }
            synchronized (this.d) {
                this.a.a();
                this.b.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void o(String str) {
        if (str == null) {
            r6p.b("FTTaskQueueManager", "removePendingTask: taskId is null ");
            return;
        }
        synchronized (this.d) {
            this.a.e(str);
        }
    }

    public void p(String str, String str2) {
        if (str == null) {
            r6p.b("FTTaskQueueManager", "removeTransferringTaskOperation: nodeId is null");
            return;
        }
        if (str2 == null) {
            r6p.b("FTTaskQueueManager", "removeTransferringTaskOperation: taskId is null ");
            return;
        }
        synchronized (this.d) {
            try {
                dmm dmmVarRemove = this.b.remove(str2);
                if (dmmVarRemove != null) {
                    dmmVarRemove.r();
                }
                if (h(str).size() == 0) {
                    this.b.remove(str);
                    HandlerThread handlerThreadRemove = this.c.remove(str);
                    if (handlerThreadRemove != null) {
                        handlerThreadRemove.quitSafely();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
