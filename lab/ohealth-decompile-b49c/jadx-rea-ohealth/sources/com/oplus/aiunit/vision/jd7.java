package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.protobuf.GeneratedMessageLite;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.wearable.linkservice.file.data.proto.FTCancel$FTCancelRequestResponse;
import com.oplus.wearable.linkservice.file.data.proto.FTChunk$FTChunkRequestResponse;
import com.oplus.wearable.linkservice.file.data.proto.FTComplete$FTCompleteRequestResponse;
import com.oplus.wearable.linkservice.file.data.proto.FTSend$FTSendRequestResponse;

/* loaded from: classes12.dex */
public class jd7 {
    public ls5 a;

    public class a implements wo2<Void> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.wo2
        public void a(Throwable th, int i) {
        }

        @Override // com.oplus.aiunit.vision.wo2
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r1) {
        }
    }

    public jd7(ls5 ls5Var) {
        this.a = ls5Var;
    }

    public final void a(String str, int i, GeneratedMessageLite generatedMessageLite) {
        if (TextUtils.isEmpty(str)) {
            r6p.l("FTCommandSender", "sendCommand: node is null ", new Throwable());
            return;
        }
        byte[] byteArray = generatedMessageLite.toByteArray();
        byte[] bArr = new byte[byteArray.length + 2];
        bArr[0] = 3;
        bArr[1] = (byte) i;
        System.arraycopy(byteArray, 0, bArr, 2, byteArray.length);
        this.a.a(str, bArr, new a());
    }

    public void b(String str, FTCancel$FTCancelRequestResponse fTCancel$FTCancelRequestResponse) {
        r6p.a("FTCommandSender", "sendFTCancelRequest: " + fTCancel$FTCancelRequestResponse.getTaskId());
        a(str, 5, fTCancel$FTCancelRequestResponse);
    }

    public void c(String str, FTCancel$FTCancelRequestResponse fTCancel$FTCancelRequestResponse) {
        r6p.a("FTCommandSender", "sendFTCancelResponse: " + fTCancel$FTCancelRequestResponse.getTaskId() + " state: " + fTCancel$FTCancelRequestResponse.getState());
        a(str, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, fTCancel$FTCancelRequestResponse);
    }

    public void d(String str, FTChunk$FTChunkRequestResponse fTChunk$FTChunkRequestResponse) {
        r6p.a("FTCommandSender", "sendFTChunkRequest: " + fTChunk$FTChunkRequestResponse.getTaskId() + " " + fTChunk$FTChunkRequestResponse.getIndex() + " " + fTChunk$FTChunkRequestResponse.getEndPoint());
        a(str, 2, fTChunk$FTChunkRequestResponse);
    }

    public void e(String str, FTChunk$FTChunkRequestResponse fTChunk$FTChunkRequestResponse) {
        r6p.a("FTCommandSender", "sendFTChunkResponse: " + fTChunk$FTChunkRequestResponse.getTaskId() + " state: " + fTChunk$FTChunkRequestResponse.getState());
        a(str, 130, fTChunk$FTChunkRequestResponse);
    }

    public void f(String str, FTComplete$FTCompleteRequestResponse fTComplete$FTCompleteRequestResponse) {
        r6p.a("FTCommandSender", "sendFTCompleteRequest: " + fTComplete$FTCompleteRequestResponse.getTaskId());
        a(str, 3, fTComplete$FTCompleteRequestResponse);
    }

    public void g(String str, FTComplete$FTCompleteRequestResponse fTComplete$FTCompleteRequestResponse) {
        r6p.a("FTCommandSender", "sendFTCompleteResponse: " + fTComplete$FTCompleteRequestResponse.getTaskId() + " state: " + fTComplete$FTCompleteRequestResponse.getState());
        a(str, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, fTComplete$FTCompleteRequestResponse);
    }

    public void h(String str, FTSend$FTSendRequestResponse fTSend$FTSendRequestResponse) {
        r6p.a("FTCommandSender", "sendFTRequest: " + fTSend$FTSendRequestResponse.getTaskId());
        a(str, 4, fTSend$FTSendRequestResponse);
    }

    public void i(String str, FTSend$FTSendRequestResponse fTSend$FTSendRequestResponse) {
        r6p.a("FTCommandSender", "sendFTSendResponse: " + fTSend$FTSendRequestResponse.getTaskId() + " state: " + fTSend$FTSendRequestResponse.getState());
        a(str, 132, fTSend$FTSendRequestResponse);
    }
}
