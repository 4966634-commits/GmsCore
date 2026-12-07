package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.NonNull;
import com.google.protobuf.ByteString;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.wearable.linkservice.file.data.proto.FTChunk$FTChunkRequestResponse;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* loaded from: classes12.dex */
public class g05 extends mv4 implements tq9 {
    public jd7 b;
    public RandomAccessFile c;
    public Handler d;
    public Runnable e;
    public FileTransferTask f;
    public byte[] g;
    public long h;
    public int i;
    public long j;
    public HandlerThread k;
    public FTChunk$FTChunkRequestResponse l;

    public class a implements Runnable {
        public final /* synthetic */ dmm i;

        public a(dmm dmmVar) {
            this.i = dmmVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g05.this.n(this.i);
        }
    }

    public g05(dmm dmmVar, Handler handler, @NonNull jd7 jd7Var, HandlerThread handlerThread) {
        super(handler);
        this.i = 0;
        this.b = jd7Var;
        this.f = dmmVar.h();
        this.k = handlerThread;
        this.e = new a(dmmVar);
    }

    @Override // com.oplus.aiunit.vision.tq9
    public synchronized void a() {
        r6p.a("DataSenderImpl", "clean");
        m();
        this.h = 0L;
        h();
        this.f = null;
        this.l = null;
    }

    @Override // com.oplus.aiunit.vision.tq9
    public synchronized void b() {
        try {
            this.j = System.currentTimeMillis();
            r6p.a("DataSenderImpl", "startSend mStartTime " + this.j);
            this.f.setState(FileTransferTask.State.TRANSFERING);
            this.i = 0;
            Handler handler = this.d;
            if (handler != null) {
                handler.post(this.e);
            } else {
                r6p.b("DataSenderImpl", "startSend not initialize");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.tq9
    public synchronized void c() {
        try {
            if (this.l != null) {
                this.b.d(this.f.getNodeId(), this.l);
            } else {
                r6p.k("DataSenderImpl", "reSendLastChunk: mLastChunkRequest is null");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.tq9
    public synchronized int d() {
        r6p.a("DataSenderImpl", "prepareToSend ");
        m();
        this.d = new Handler(this.k.getLooper());
        return l(this.f.getFilePath());
    }

    @Override // com.oplus.aiunit.vision.tq9
    public synchronized boolean e(boolean z, int i, int i2, int i3) {
        if (z) {
            FTChunk$FTChunkRequestResponse fTChunk$FTChunkRequestResponse = this.l;
            if (fTChunk$FTChunkRequestResponse != null && i == fTChunk$FTChunkRequestResponse.getIndex() - 1) {
                r6p.k("DataSenderImpl", "sendNextChunk: same position of last send,ignore mIndex=" + this.i + " mSend=" + this.h + " index=" + i + " eP=" + i2);
                return true;
            }
        }
        if (i + 1 == this.i) {
            Handler handler = this.d;
            if (handler != null) {
                handler.post(this.e);
                return true;
            }
        } else {
            r6p.b("DataSenderImpl", "sendNextChunk: mIndexCount=" + this.i + " rcvIndex=" + i);
        }
        return false;
    }

    public final synchronized void g(int i) {
        try {
            byte[] bArr = this.g;
            if (bArr == null || bArr.length != i) {
                this.g = new byte[i];
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void h() throws IOException {
        RandomAccessFile randomAccessFile = this.c;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException e) {
                r6p.b("DataSenderImpl", "closeStream: " + e.getMessage());
            }
            this.c = null;
        }
    }

    public int i() {
        return this.i;
    }

    public final synchronized void j(int i) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        FileTransferTask fileTransferTask = this.f;
        messageObtain.obj = fileTransferTask;
        fileTransferTask.setState(FileTransferTask.State.FAILED);
        this.f.setErrorCode(i);
        Handler handler = this.a;
        if (handler != null) {
            handler.sendMessage(messageObtain);
        }
    }

    public final void k(FileTransferTask fileTransferTask, long j) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 101;
        messageObtain.obj = fileTransferTask;
        fileTransferTask.setProgress((int) ((j * 100) / fileTransferTask.getFileSize()));
        fileTransferTask.setState(FileTransferTask.State.TRANSFERING);
        Handler handler = this.a;
        if (handler != null) {
            handler.sendMessage(messageObtain);
        }
    }

    public synchronized int l(String str) {
        try {
            this.c = new RandomAccessFile(str, "r");
        } catch (FileNotFoundException e) {
            r6p.b("DataSenderImpl", "prepareStream: " + e.getMessage() + " mFilePath :" + str);
            return ScreenMirrorSportProto.DataType.DETAIL_AVG_STROKES_PER_MINUTE_VALUE;
        }
        return 0;
    }

    public final synchronized void m() {
        r6p.a("DataSenderImpl", "releaseHandler");
        Handler handler = this.d;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.d = null;
        }
    }

    public final synchronized void n(dmm dmmVar) {
        int i;
        if (this.c == null) {
            r6p.b("DataSenderImpl", "sendChunk mRandomAccessFile == null");
            return;
        }
        FileTransferTask fileTransferTask = this.f;
        if (fileTransferTask == null) {
            r6p.b("DataSenderImpl", "sendChunk: task == null");
            return;
        }
        FileTransferTask.State state = fileTransferTask.getState();
        FileTransferTask.State state2 = FileTransferTask.State.COMPLETE;
        if (state != state2 && this.f.getState() != FileTransferTask.State.FAILED) {
            g(dmmVar.g());
            try {
                i = this.c.read(this.g);
            } catch (IOException e) {
                r6p.b("DataSenderImpl", "sendChunk =" + e.getMessage());
                j(501);
            }
            if (i < 0) {
                r6p.b("DataSenderImpl", "sendChunk read == -1");
                return;
            }
            this.h += i;
            long fileSize = this.f.getFileSize();
            if (this.h > fileSize) {
                r6p.b("DataSenderImpl", "sendChunk mTotalSize > fileSize ," + this.h + " > " + fileSize);
                return;
            }
            FTChunk$FTChunkRequestResponse fTChunk$FTChunkRequestResponseBuild = FTChunk$FTChunkRequestResponse.newBuilder().setContent(ByteString.copyFrom(Arrays.copyOf(this.g, i))).setIndex(i()).setTaskId(this.f.getTransferId()).build();
            this.l = fTChunk$FTChunkRequestResponseBuild;
            this.b.d(this.f.getNodeId(), fTChunk$FTChunkRequestResponseBuild);
            dmmVar.o(dmmVar.u);
            this.i++;
            k(this.f, this.h);
            if (this.h == fileSize) {
                this.f.setState(state2);
                r6p.a("DataSenderImpl", "sendChunk mIsCompleted time " + (System.currentTimeMillis() - this.j) + " fileSize " + fileSize);
                h();
            }
            return;
        }
        r6p.b("DataSenderImpl", "sendChunk state " + this.f.getState());
        m();
    }
}
