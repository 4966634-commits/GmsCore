package com.oplus.aiunit.vision;

import com.google.protobuf.InvalidProtocolBufferException;
import com.oplus.wearable.linkservice.file.data.proto.FTCancel$FTCancelRequestResponse;
import com.oplus.wearable.linkservice.file.data.proto.FTChunk$FTChunkRequestResponse;
import com.oplus.wearable.linkservice.file.data.proto.FTComplete$FTCompleteRequestResponse;
import com.oplus.wearable.linkservice.file.data.proto.FTSend$FTSendRequestResponse;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.io.File;
import java.util.Arrays;

/* loaded from: classes12.dex */
public class kd7 implements ks5 {
    public final do7 a;
    public final jd7 b;
    public final qd7 c;

    public kd7(qd7 qd7Var, do7 do7Var, jd7 jd7Var) {
        this.c = qd7Var;
        this.a = do7Var;
        this.b = jd7Var;
    }

    @Override // com.oplus.aiunit.vision.ks5
    public synchronized void a(ModuleInfo moduleInfo, byte[] bArr) {
        if (bArr == null) {
            r6p.b("FtCmdTransfer", "handlerData: data is null");
            return;
        }
        if (bArr.length < 2) {
            r6p.b("FtCmdTransfer", "handlerData: data length is " + bArr.length);
            return;
        }
        int i = bArr[0] & 255;
        int i2 = bArr[1] & 255;
        if (i != 3) {
            return;
        }
        if (moduleInfo == null) {
            r6p.b("FtCmdTransfer", "deviceInfo is null, drop sid=" + i + " cid=" + i2);
            return;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 2, bArr.length);
        r6p.d("FtCmdTransfer", "handleReceiveData sid=" + i + " cid=" + i2);
        String nodeId = moduleInfo.getNodeId();
        if (nodeId == null) {
            r6p.b("FtCmdTransfer", "handleReceiveData: nodeId is null");
            return;
        }
        if (i2 == 2) {
            e(nodeId, bArrCopyOfRange);
        } else if (i2 == 3) {
            g(nodeId, bArrCopyOfRange);
        } else if (i2 == 4) {
            i(nodeId, bArrCopyOfRange, moduleInfo);
        } else if (i2 != 5) {
            switch (i2) {
                case 130:
                    f(nodeId, bArrCopyOfRange);
                    break;
                case CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE:
                    h(nodeId, bArrCopyOfRange);
                    break;
                case 132:
                    j(nodeId, bArrCopyOfRange);
                    break;
                case CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE:
                    d(nodeId, bArrCopyOfRange);
                    break;
                default:
                    r6p.b("FtCmdTransfer", "handlerData: error cid=" + i2);
                    break;
            }
        } else {
            c(nodeId, bArrCopyOfRange);
        }
    }

    public final FileTransferTask b(String str, FTSend$FTSendRequestResponse fTSend$FTSendRequestResponse) {
        FileTransferTask fileTransferTask = new FileTransferTask();
        fileTransferTask.setTransferId(fTSend$FTSendRequestResponse.getTaskId());
        fileTransferTask.setFilePath(fTSend$FTSendRequestResponse.getFilePath());
        fileTransferTask.setFileName(new File(fTSend$FTSendRequestResponse.getFilePath()).getName());
        fileTransferTask.setUri(fTSend$FTSendRequestResponse.getUri());
        fileTransferTask.setFileSize(fTSend$FTSendRequestResponse.getFileSize());
        fileTransferTask.setMD5(fTSend$FTSendRequestResponse.getMD5().toByteArray());
        fileTransferTask.setServiceId(fTSend$FTSendRequestResponse.getServiceId());
        fileTransferTask.setNodeId(str);
        return fileTransferTask;
    }

    public final synchronized void c(String str, byte[] bArr) {
        FTCancel$FTCancelRequestResponse from;
        try {
            from = FTCancel$FTCancelRequestResponse.parseFrom(bArr);
        } catch (InvalidProtocolBufferException unused) {
            r6p.b("FtCmdTransfer", "handleFTCancelRequest: proto convert error ");
            from = null;
        }
        if (from == null) {
            r6p.b("FtCmdTransfer", "handleFTCancelRequest ftCancelRequest == null");
            return;
        }
        int taskId = from.getTaskId();
        dmm dmmVarK = pd7.e().k(str, taskId);
        if (dmmVarK == null) {
            r6p.k("FtCmdTransfer", "handleFTCancelRequest not find receive taskId=" + taskId);
            dmmVarK = pd7.e().k(str, taskId);
            if (dmmVarK == null) {
                r6p.b("FtCmdTransfer", "handleFTCancelRequest not find taskId=" + taskId);
                return;
            }
        }
        r6p.d("FtCmdTransfer", "handleFTCancelRequest: tid=" + from.getTaskId() + " st=" + from.getState() + " msg=" + from.getErrorMsg());
        this.c.b(dmmVarK);
    }

    public final synchronized void d(String str, byte[] bArr) {
        FTCancel$FTCancelRequestResponse from;
        try {
            from = FTCancel$FTCancelRequestResponse.parseFrom(bArr);
        } catch (InvalidProtocolBufferException unused) {
            r6p.b("FtCmdTransfer", "handleFTCancelResponse: proto convert error ");
            from = null;
        }
        if (from == null) {
            r6p.b("FtCmdTransfer", "handleFTCancelResponse ftCancelResponse == null");
            return;
        }
        int taskId = from.getTaskId();
        int state = from.getState();
        dmm dmmVarK = pd7.e().k(str, taskId);
        if ((dmmVarK != null ? dmmVarK.h() : null) == null) {
            r6p.k("FtCmdTransfer", "handleFTCancelResponse not find send taskId=" + taskId);
            dmmVarK = pd7.e().k(str, taskId);
            if (dmmVarK == null) {
                r6p.b("FtCmdTransfer", "handleFTCancelResponse not find taskId=" + taskId);
                return;
            }
        }
        r6p.d("FtCmdTransfer", "handleFTCancelResponse: tid=" + from.getTaskId() + " st=" + from.getState() + " msg=" + from.getErrorMsg());
        this.c.e(dmmVarK, state);
    }

    public final synchronized void e(String str, byte[] bArr) {
        FTChunk$FTChunkRequestResponse from;
        try {
            from = FTChunk$FTChunkRequestResponse.parseFrom(bArr);
        } catch (InvalidProtocolBufferException unused) {
            r6p.b("FtCmdTransfer", "handleFTChunkRequest: proto convert error ");
            from = null;
        }
        if (from == null) {
            r6p.b("FtCmdTransfer", "handleFTChunkRequest ftChunkRequest == null");
            return;
        }
        int taskId = from.getTaskId();
        dmm dmmVarK = pd7.e().k(str, taskId);
        if (dmmVarK == null) {
            r6p.b("FtCmdTransfer", "handleFTChunkRequest not find receive taskId=" + taskId);
            return;
        }
        r6p.d("FtCmdTransfer", "handleFTChunkRequest: tid=" + from.getTaskId() + " st=" + from.getState() + " msg=" + from.getErrorMsg());
        this.c.d(dmmVarK, from.getIndex(), from.getEndPoint(), from.getContent().toByteArray());
    }

    public final synchronized void f(String str, byte[] bArr) {
        FTChunk$FTChunkRequestResponse from;
        try {
            from = FTChunk$FTChunkRequestResponse.parseFrom(bArr);
        } catch (InvalidProtocolBufferException unused) {
            r6p.b("FtCmdTransfer", "handleFTChunkResponse: proto convert error ");
            from = null;
        }
        if (from == null) {
            r6p.b("FtCmdTransfer", "handleFTChunkResponse ftChunkResponse == null");
            return;
        }
        int taskId = from.getTaskId();
        dmm dmmVarK = pd7.e().k(str, taskId);
        if (dmmVarK == null) {
            r6p.b("FtCmdTransfer", "handleFTChunkResponse not find send taskId=" + taskId);
            return;
        }
        r6p.d("FtCmdTransfer", "handleFTChunkResponse: tid=" + from.getTaskId() + " st=" + from.getState() + " msg=" + from.getErrorMsg());
        this.c.c(dmmVarK, from.getIndex(), from.getEndPoint(), from.getState());
    }

    public final synchronized void g(String str, byte[] bArr) {
        FTComplete$FTCompleteRequestResponse from;
        try {
            from = FTComplete$FTCompleteRequestResponse.parseFrom(bArr);
        } catch (InvalidProtocolBufferException unused) {
            r6p.b("FtCmdTransfer", "handleFTCompleteRequest: proto convert error ");
            from = null;
        }
        if (from == null) {
            r6p.b("FtCmdTransfer", "handleFTCompleteRequest ftCompleteRequest == null");
            return;
        }
        int taskId = from.getTaskId();
        dmm dmmVarK = pd7.e().k(str, taskId);
        if (dmmVarK == null) {
            r6p.b("FtCmdTransfer", "handleFTCompleteRequest not find receive taskId=" + taskId);
            return;
        }
        r6p.d("FtCmdTransfer", "handleFTCompleteRequest: tid=" + from.getTaskId() + " st=" + from.getState() + " msg=" + from.getErrorMsg());
        this.c.a(dmmVarK);
    }

    public final synchronized void h(String str, byte[] bArr) {
        FTComplete$FTCompleteRequestResponse from;
        try {
            from = FTComplete$FTCompleteRequestResponse.parseFrom(bArr);
        } catch (InvalidProtocolBufferException unused) {
            r6p.b("FtCmdTransfer", "handleFTCompleteResponse: proto convert error ");
            from = null;
        }
        if (from == null) {
            r6p.b("FtCmdTransfer", "handleFTCompleteResponse ftCompleteResponse == null");
            return;
        }
        int taskId = from.getTaskId();
        int state = from.getState();
        dmm dmmVarK = pd7.e().k(str, taskId);
        if (dmmVarK == null) {
            r6p.b("FtCmdTransfer", "handleFTCompleteResponse not find send taskId=" + taskId);
            return;
        }
        r6p.d("FtCmdTransfer", "handleFTCompleteResponse: tid=" + from.getTaskId() + " st=" + from.getState() + " msg=" + from.getErrorMsg());
        this.c.g(dmmVarK, state);
    }

    public final synchronized void i(String str, byte[] bArr, ModuleInfo moduleInfo) {
        FTSend$FTSendRequestResponse from;
        try {
            from = FTSend$FTSendRequestResponse.parseFrom(bArr);
        } catch (InvalidProtocolBufferException unused) {
            r6p.b("FtCmdTransfer", "handleFTSendRequest: proto convert error ");
            from = null;
        }
        if (from == null) {
            return;
        }
        FileTransferTask fileTransferTaskB = b(str, from);
        fileTransferTaskB.setReceiveTask(true);
        fileTransferTaskB.setState(FileTransferTask.State.READY);
        dmm dmmVar = new dmm(fileTransferTaskB, this.a, this.b, moduleInfo.getConnectionType());
        dmmVar.f().e(from.getSupportOption());
        r6p.d("FtCmdTransfer", "handleFTSendRequest: tid=" + from.getTaskId() + " st=" + from.getState() + " msg=" + from.getErrorMsg() + " " + dmmVar.f());
        if (dmmVar.f().f()) {
            dmmVar.u(Math.min(from.getFtBufferSize(), 102400));
        }
        this.c.h(str, dmmVar);
    }

    public final synchronized void j(String str, byte[] bArr) {
        FTSend$FTSendRequestResponse from;
        try {
            from = FTSend$FTSendRequestResponse.parseFrom(bArr);
        } catch (InvalidProtocolBufferException unused) {
            r6p.b("FtCmdTransfer", "handleFTSendResponse: proto convert error ");
            from = null;
        }
        if (from == null) {
            return;
        }
        int taskId = from.getTaskId();
        int state = from.getState();
        dmm dmmVarK = pd7.e().k(str, taskId);
        if (dmmVarK == null) {
            r6p.b("FtCmdTransfer", "handleFTSendResponse not find send taskId=" + taskId);
            return;
        }
        dmmVarK.f().e(from.getSupportOption());
        if (dmmVarK.f().f()) {
            dmmVarK.u(from.getFtBufferSize());
        } else {
            r6p.a("FtCmdTransfer", "handleFTSendResponse: not support FtBuffer use def=" + dmmVarK.g());
        }
        r6p.d("FtCmdTransfer", "handleFTSendResponse: tid=" + from.getTaskId() + " st=" + from.getState() + " msg=" + from.getErrorMsg() + " " + dmmVarK.f());
        this.c.f(dmmVarK, state);
    }
}
