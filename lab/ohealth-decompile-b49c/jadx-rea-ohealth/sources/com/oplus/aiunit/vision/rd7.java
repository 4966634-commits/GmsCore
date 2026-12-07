package com.oplus.aiunit.vision;

import com.oplus.wearable.linkservice.file.data.proto.FTCancel$FTCancelRequestResponse;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes12.dex */
public class rd7 implements qd7 {
    public final jd7 a;
    public final do7 b;

    public rd7(jd7 jd7Var, do7 do7Var) {
        this.a = jd7Var;
        this.b = do7Var;
    }

    @Override // com.oplus.aiunit.vision.qd7
    public void a(dmm dmmVar) {
        r6p.a("FTCmdListen", "handleFTCompleteRequest: " + dmmVar.j());
        FileTransferTask fileTransferTaskH = dmmVar.h();
        dmmVar.s(dmmVar.x);
        fileTransferTaskH.setState(FileTransferTask.State.CHECK);
        this.b.onTransferComplete(fileTransferTaskH);
    }

    @Override // com.oplus.aiunit.vision.qd7
    public void b(dmm dmmVar) {
        int i;
        r6p.a("FTCmdListen", "handleFTCancelRequest: " + dmmVar.j());
        FileTransferTask fileTransferTaskH = dmmVar.h();
        if (fileTransferTaskH.getState() == FileTransferTask.State.COMPLETE) {
            i = 0;
        } else {
            dmmVar.e();
            fileTransferTaskH.setState(FileTransferTask.State.CANCEL);
            i = 509;
            fileTransferTaskH.setErrorCode(509);
            this.b.onTransferComplete(fileTransferTaskH);
        }
        this.a.c(fileTransferTaskH.getNodeId(), FTCancel$FTCancelRequestResponse.newBuilder().setState(i).setTaskId(fileTransferTaskH.getTransferId()).build());
    }

    @Override // com.oplus.aiunit.vision.qd7
    public void c(dmm dmmVar, int i, int i2, int i3) {
        r6p.a("FTCmdListen", "handleFTChunkResponse: " + dmmVar.j() + " index=" + i + " endPoint=" + i2 + " state=" + i3);
        dmmVar.s(dmmVar.u);
        if (i3 == 0 ? dmmVar.y(i, i2, i3) : false) {
            return;
        }
        FileTransferTask fileTransferTaskH = dmmVar.h();
        fileTransferTaskH.setState(FileTransferTask.State.FAILED);
        fileTransferTaskH.setErrorCode(i3);
        this.b.onTransferComplete(fileTransferTaskH);
    }

    @Override // com.oplus.aiunit.vision.qd7
    public void d(dmm dmmVar, int i, int i2, byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("handleFTChunkRequest: ");
        sb.append(dmmVar.j());
        sb.append(" index=");
        sb.append(i);
        sb.append(" dataLen=");
        sb.append(bArr == null ? AbstractJsonLexerKt.NULL : Integer.valueOf(bArr.length));
        r6p.a("FTCmdListen", sb.toString());
        if (i == 0) {
            dmmVar.s(dmmVar.w);
        } else {
            dmmVar.s(dmmVar.x);
        }
        dmmVar.w(i, i2, bArr);
    }

    @Override // com.oplus.aiunit.vision.qd7
    public void e(dmm dmmVar, int i) {
        r6p.a("FTCmdListen", "handleFTCancelResponse: " + dmmVar.j() + " state=" + i);
        if (i != 509) {
            r6p.k("FTCmdListen", "handleFTCancelResponse: not need cancel " + i);
            return;
        }
        dmmVar.e();
        FileTransferTask fileTransferTaskH = dmmVar.h();
        fileTransferTaskH.setState(FileTransferTask.State.CANCEL);
        fileTransferTaskH.setErrorCode(509);
        this.b.onTransferComplete(fileTransferTaskH);
    }

    @Override // com.oplus.aiunit.vision.qd7
    public void f(dmm dmmVar, int i) {
        r6p.a("FTCmdListen", "handleFTSendResponse: " + dmmVar.j() + " state=" + i);
        dmmVar.s(dmmVar.t);
        if (i == 0) {
            dmmVar.h().setState(FileTransferTask.State.TRANSFERING);
            dmmVar.v();
            return;
        }
        r6p.k("FTCmdListen", "handleFTSendResponse: response error " + i);
        dmmVar.h().setState(FileTransferTask.State.COMPLETE);
        dmmVar.h().setErrorCode(i);
        this.b.onTransferComplete(dmmVar.h());
    }

    @Override // com.oplus.aiunit.vision.qd7
    public void g(dmm dmmVar, int i) {
        r6p.a("FTCmdListen", "handleFTCompleteResponse: " + dmmVar.j() + " state=" + i);
        dmmVar.s(dmmVar.v);
        FileTransferTask fileTransferTaskH = dmmVar.h();
        fileTransferTaskH.setState(FileTransferTask.State.COMPLETE);
        fileTransferTaskH.setErrorCode(i);
        this.b.onTransferComplete(fileTransferTaskH);
    }

    @Override // com.oplus.aiunit.vision.qd7
    public void h(String str, dmm dmmVar) {
        r6p.a("FTCmdListen", "handleFTSendRequest: " + dmmVar.j());
        pd7.e().b(str, dmmVar);
        dmmVar.o(dmmVar.y);
        this.b.onTransferRequested(dmmVar.h());
    }
}
