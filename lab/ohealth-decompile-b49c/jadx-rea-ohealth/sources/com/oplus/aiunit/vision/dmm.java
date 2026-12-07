package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.google.protobuf.ByteString;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.wearable.linkservice.file.data.proto.FTChunk$FTChunkRequestResponse;
import com.oplus.wearable.linkservice.file.data.proto.FTComplete$FTCompleteRequestResponse;
import com.oplus.wearable.linkservice.file.data.proto.FTSend$FTSendRequestResponse;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;

/* loaded from: classes12.dex */
public class dmm implements Handler.Callback {
    public final FileTransferTask i;
    public final jd7 j;
    public final do7 k;
    public final int l;
    public rq9 m;
    public tq9 n;
    public Handler o;
    public Handler p;
    public HandlerThread q;
    public final t88 r = new t88();
    public int s;
    public final b t;
    public final b u;
    public final b v;
    public final b w;
    public final b x;
    public final b y;

    public class a implements Runnable {
        public final /* synthetic */ int i;
        public final /* synthetic */ int j;
        public final /* synthetic */ byte[] k;

        public a(int i, int i2, byte[] bArr) {
            this.i = i;
            this.j = i2;
            this.k = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            dmm.this.x(this.i, this.j, this.k);
        }
    }

    public class b implements Runnable {
        public final int i;
        public final String j;
        public int k;

        public int a() {
            return (dmm.this.r.g() && this.i == 801) ? u88.b(dmm.this.l) * 2000 : u88.b(dmm.this.l) * 8000;
        }

        public String b() {
            return this.j;
        }

        public int c() {
            return this.k;
        }

        public void d(int i) {
            this.k = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            dmm.this.n(this, this.i, this.j);
        }

        public b(int i, String str) {
            this.i = i;
            this.j = str;
        }
    }

    public dmm(FileTransferTask fileTransferTask, do7 do7Var, jd7 jd7Var, int i) {
        this.t = new b(800, "SEND_FTSendRequest_wait_FTSendResponse");
        this.u = new b(ScreenMirrorSportProto.OPPO_SPORT_TYPE.SURFING_VALUE, "SEND_FTChunkRequest_wait_FTChunkResponse");
        this.v = new b(ScreenMirrorSportProto.OPPO_SPORT_TYPE.SAILBOAT_VALUE, "SEND_FTCompleteRequest_wait_FTCompleteResponse");
        this.w = new b(ScreenMirrorSportProto.OPPO_SPORT_TYPE.MOTORBOAT_VALUE, "RCV_FTSendResponse_wait_FTChunkRequest");
        this.x = new b(ScreenMirrorSportProto.OPPO_SPORT_TYPE.CANOE_AND_KAYAK_VALUE, "RCV_FTChunkResponse_wait_FTChunkRequest_or_FTCompleteRequest");
        this.y = new b(ScreenMirrorSportProto.OPPO_SPORT_TYPE.DRIFTING_VALUE, "RCV_FTSendRequest_wait_Receive_or_reject");
        this.i = fileTransferTask;
        this.k = do7Var;
        this.j = jd7Var;
        this.l = i;
        this.s = u88.c(i);
    }

    public int e() {
        tq9 tq9Var = this.n;
        if (tq9Var != null) {
            tq9Var.a();
        }
        rq9 rq9Var = this.m;
        if (rq9Var == null) {
            return 0;
        }
        rq9Var.a();
        return 0;
    }

    public t88 f() {
        return this.r;
    }

    public int g() {
        return this.s;
    }

    public FileTransferTask h() {
        return this.i;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 100:
            case 102:
                this.j.f(this.i.getNodeId(), FTComplete$FTCompleteRequestResponse.newBuilder().setTaskId(j()).setState(h().getErrorCode()).build());
                if (h().getErrorCode() == 0) {
                    o(this.v);
                    break;
                }
                break;
            case 101:
                this.k.onTransferProgress((FileTransferTask) message.obj);
                break;
        }
        return false;
    }

    public String i() {
        return this.i.getTaskId();
    }

    public int j() {
        return this.i.getTransferId();
    }

    public int k(Context context) {
        String targetPath = this.i.getTargetPath();
        if (TextUtils.isEmpty(targetPath)) {
            r6p.k("TaskOperation", "initDataReceiver fileName isEmpty");
            return 513;
        }
        Uri uri = Uri.parse(targetPath);
        String scheme = uri.getScheme();
        r6p.a("TaskOperation", "initDataReceiver " + uri);
        if (TextUtils.isEmpty(scheme)) {
            this.m = new a05(this.o);
        } else {
            this.m = new ad7(this.o, context);
        }
        return this.m.d(this.i, targetPath);
    }

    public int l(Context context) {
        dmm dmmVar;
        String scheme = Uri.parse(this.i.getFilePath()).getScheme();
        r6p.a("TaskOperation", "initDataSender: scheme = " + scheme);
        if (TextUtils.isEmpty(scheme)) {
            this.n = new g05(this, this.o, this.j, this.q);
            dmmVar = this;
        } else {
            dmmVar = this;
            dmmVar.n = new bd7(dmmVar, this.o, context, this.j, this.q);
        }
        return dmmVar.n.d();
    }

    public void m(HandlerThread handlerThread) {
        this.q = handlerThread;
        this.o = new Handler(handlerThread.getLooper(), this);
        this.p = new Handler(handlerThread.getLooper(), this);
    }

    public final void n(b bVar, int i, String str) {
        int iC;
        if (this.r.g() && i == 801 && (iC = bVar.c()) < 3) {
            r6p.k("TaskOperation", "onTimeOut: reSendLastChunk " + iC + " taskId=" + i());
            tq9 tq9Var = this.n;
            if (tq9Var != null) {
                tq9Var.c();
                o(this.u);
            } else {
                r6p.k("TaskOperation", "onTimeOut: mIDataSender is null");
            }
            bVar.d(iC + 1);
            return;
        }
        r6p.b("TaskOperation", "onTimeOut: transferId=" + j() + " type=" + i + ", des=" + str);
        r();
        this.i.setState(FileTransferTask.State.FAILED);
        this.i.setErrorCode(503);
        this.k.onTransferComplete(this.i);
    }

    public void o(b bVar) {
        r6p.a("TaskOperation", "postTimeout: " + j() + " " + bVar.b());
        Handler handler = this.p;
        if (handler != null) {
            handler.postDelayed(bVar, bVar.a());
            return;
        }
        r6p.b("TaskOperation", "postTimeout: mTimeOutHandler is null " + j() + " " + bVar.b());
    }

    public int p() {
        this.j.i(h().getNodeId(), FTSend$FTSendRequestResponse.newBuilder().setTaskId(j()).setSupportOption(this.r.b()).setFtBufferSize(this.s).setState(this.i.getErrorCode()).build());
        if (this.i.getErrorCode() != 0) {
            return 0;
        }
        o(this.w);
        return 0;
    }

    public void q() {
        if (this.i.getState() == FileTransferTask.State.READY) {
            this.j.i(this.i.getNodeId(), FTSend$FTSendRequestResponse.newBuilder().setTaskId(j()).setState(506).setSupportOption(this.r.b()).setFtBufferSize(this.s).build());
        } else {
            r6p.d("TaskOperation", "reject: can not reject status=" + this.i.getState());
        }
    }

    public void r() {
        r6p.a("TaskOperation", "release: " + j());
        Handler handler = this.p;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.p = null;
        }
        Handler handler2 = this.o;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.o = null;
        }
        tq9 tq9Var = this.n;
        if (tq9Var != null) {
            tq9Var.a();
            this.n = null;
        }
        rq9 rq9Var = this.m;
        if (rq9Var != null) {
            rq9Var.a();
            this.m = null;
        }
    }

    public void s(b bVar) {
        r6p.a("TaskOperation", "removeTimeout: " + j() + " " + bVar.b());
        bVar.d(0);
        Handler handler = this.p;
        if (handler != null) {
            handler.removeCallbacks(bVar);
        }
    }

    public int t() {
        byte[] md5 = this.i.getMD5();
        if (md5 == null) {
            md5 = new byte[0];
        }
        this.j.h(this.i.getNodeId(), FTSend$FTSendRequestResponse.newBuilder().setMD5(ByteString.copyFrom(md5)).setTaskId(this.i.getTransferId()).setFilePath(this.i.getFileName()).setFileSize(this.i.getFileSize()).setUri(this.i.getUri()).setSupportOption(this.r.b()).setFtBufferSize(this.s).setServiceId(this.i.getServiceId()).build());
        o(this.t);
        return this.i.getTransferId();
    }

    public void u(int i) {
        if (!this.r.f()) {
            r6p.a("TaskOperation", "setBufferSize: not support FtBuffer use def=" + this.s);
            return;
        }
        r6p.d("TaskOperation", "setBufferSize: old=" + this.s + " new=" + i);
        this.s = i;
    }

    public void v() {
        r6p.d("TaskOperation", "startSendFile: " + j());
        this.n.b();
    }

    public void w(int i, int i2, byte[] bArr) {
        Handler handler = this.o;
        if (handler == null) {
            r6p.b("TaskOperation", "writeChunk: mWorkHandler is null");
        } else {
            handler.post(new a(i, i2, bArr));
        }
    }

    public final void x(int i, int i2, byte[] bArr) {
        rq9 rq9Var = this.m;
        if (rq9Var == null) {
            return;
        }
        int iC = rq9Var.c(f().g(), i, i2, bArr);
        if (iC != 0) {
            FileTransferTask fileTransferTaskH = h();
            fileTransferTaskH.setState(FileTransferTask.State.FAILED);
            fileTransferTaskH.setErrorCode(iC);
            this.k.onTransferComplete(fileTransferTaskH);
        } else {
            o(this.x);
        }
        rq9 rq9Var2 = this.m;
        this.j.e(this.i.getNodeId(), FTChunk$FTChunkRequestResponse.newBuilder().setTaskId(j()).setState(iC).setEndPoint((int) (rq9Var2 != null ? rq9Var2.b() : 0L)).setIndex(i).build());
    }

    public boolean y(int i, int i2, int i3) {
        tq9 tq9Var = this.n;
        if (tq9Var != null) {
            return tq9Var.e(f().g(), i, i2, i3);
        }
        return false;
    }
}
