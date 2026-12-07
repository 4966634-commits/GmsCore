package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.protobuf.ByteString;
import com.oplus.wearable.linkservice.file.data.proto.FTChunk$FTChunkRequestResponse;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes12.dex */
public class bd7 extends mv4 implements tq9 {
    public jd7 b;
    public Handler c;
    public Runnable d;
    public FileTransferTask e;
    public byte[] f;
    public long g;
    public int h;
    public long i;
    public Context j;
    public ParcelFileDescriptor.AutoCloseInputStream k;
    public HandlerThread l;
    public ContentProviderClient m;
    public FTChunk$FTChunkRequestResponse n;
    public boolean o;

    public class a implements Runnable {
        public final /* synthetic */ dmm i;

        public a(dmm dmmVar) {
            this.i = dmmVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            bd7.this.p(this.i);
        }
    }

    public bd7(Handler handler) {
        super(handler);
        this.h = 0;
        this.o = false;
    }

    private synchronized void g(int i) {
        try {
            byte[] bArr = this.f;
            if (bArr == null || bArr.length != i) {
                this.f = new byte[i];
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void i() {
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = this.k;
        if (autoCloseInputStream != null) {
            try {
                autoCloseInputStream.close();
            } catch (IOException e) {
                r6p.b("FDDataSenderImpl", "closeStream: " + e.getMessage());
            }
            this.k = null;
        }
    }

    private synchronized void l(int i) {
        if (this.o) {
            r6p.k("FDDataSenderImpl", "notifyError already has notify complete, ignore");
            return;
        }
        this.o = true;
        FileTransferTask fileTransferTask = this.e;
        if (fileTransferTask == null) {
            r6p.k("FDDataSenderImpl", "notifyError mTask is null");
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 100;
        messageObtain.obj = fileTransferTask;
        fileTransferTask.setErrorCode(i);
        fileTransferTask.setState(FileTransferTask.State.FAILED);
        Handler handler = this.a;
        if (handler != null) {
            handler.sendMessage(messageObtain);
        }
    }

    private synchronized void o() {
        r6p.a("FDDataSenderImpl", "releaseHandler");
        Handler handler = this.c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void p(dmm dmmVar) {
        int i;
        FileTransferTask fileTransferTask = this.e;
        if (fileTransferTask == null) {
            r6p.b("FDDataSenderImpl", "sendChunk: mFileTransferTask == null");
            l(501);
            return;
        }
        FileTransferTask.State state = fileTransferTask.getState();
        FileTransferTask.State state2 = FileTransferTask.State.COMPLETE;
        if (state == state2) {
            r6p.d("FDDataSenderImpl", "sendChunk: state COMPLETE");
            k(this.e);
            return;
        }
        if (this.e.getState() == FileTransferTask.State.FAILED) {
            r6p.b("FDDataSenderImpl", "sendChunk mFileTransferTask.getState() " + this.e.getState());
            l(501);
            o();
            return;
        }
        if (this.k == null) {
            r6p.b("FDDataSenderImpl", "sendChunk: mInputStream == null");
            l(501);
            return;
        }
        g(dmmVar.g());
        try {
            i = this.k.read(this.f);
        } catch (IOException e) {
            r6p.b("FDDataSenderImpl", "sendChunk IOException =" + e.getMessage());
            l(501);
        }
        if (i < 0) {
            r6p.b("FDDataSenderImpl", "sendChunk read == -1");
            l(501);
            return;
        }
        this.g += i;
        long fileSize = this.e.getFileSize();
        r6p.a("FDDataSenderImpl", "sendChunk mSendSize " + this.g + " ,fileSize " + fileSize);
        if (this.g > fileSize) {
            r6p.b("FDDataSenderImpl", "sendChunk mSendSize > fileSize ," + this.g + " > " + fileSize);
            l(501);
            return;
        }
        FTChunk$FTChunkRequestResponse fTChunk$FTChunkRequestResponseBuild = FTChunk$FTChunkRequestResponse.newBuilder().setContent(ByteString.copyFrom(Arrays.copyOf(this.f, i))).setIndex(j()).setTaskId(this.e.getTransferId()).setEndPoint((int) this.g).build();
        this.n = fTChunk$FTChunkRequestResponseBuild;
        this.b.d(this.e.getNodeId(), fTChunk$FTChunkRequestResponseBuild);
        dmmVar.o(dmmVar.u);
        this.h++;
        long j = this.g;
        if (j >= fileSize) {
            m(this.e, j, i);
            this.e.setState(state2);
            r6p.a("FDDataSenderImpl", "sendChunk mIsCompleted time " + (System.currentTimeMillis() - this.i) + " fileSize " + fileSize);
            i();
        } else {
            m(this.e, j, i);
        }
    }

    @Override // com.oplus.aiunit.vision.tq9
    public synchronized void a() {
        r6p.a("FDDataSenderImpl", "clean");
        this.g = 0L;
        o();
        i();
        h();
        this.e = null;
        this.n = null;
        this.o = true;
    }

    @Override // com.oplus.aiunit.vision.tq9
    public synchronized void b() {
        try {
            this.i = System.currentTimeMillis();
            r6p.a("FDDataSenderImpl", "startSend mStartTime " + this.i);
            this.h = 0;
            this.e.setState(FileTransferTask.State.TRANSFERING);
            Handler handler = this.c;
            if (handler != null) {
                handler.post(this.d);
            } else {
                r6p.b("FDDataSenderImpl", "startSend not initialize");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.tq9
    public synchronized void c() {
        try {
            if (this.n != null) {
                this.b.d(this.e.getNodeId(), this.n);
            } else {
                r6p.k("FDDataSenderImpl", "reSendLastChunk: mLastChunkRequest is null");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.tq9
    public synchronized int d() {
        r6p.a("FDDataSenderImpl", "prepareToSend ");
        this.e.setReceiveTask(false);
        o();
        this.c = new Handler(this.l.getLooper());
        return n(this.e.getFilePath(), this.e.getFileAndroidUri());
    }

    @Override // com.oplus.aiunit.vision.tq9
    public synchronized boolean e(boolean z, int i, int i2, int i3) {
        if (z) {
            FTChunk$FTChunkRequestResponse fTChunk$FTChunkRequestResponse = this.n;
            if (fTChunk$FTChunkRequestResponse != null && i == fTChunk$FTChunkRequestResponse.getIndex() - 1) {
                r6p.k("FDDataSenderImpl", "sendNextChunk: same position of last send,ignore mIndex=" + this.h + " mSend=" + this.g + " index=" + i + " eP=" + i2);
                return true;
            }
        }
        if (i + 1 == this.h) {
            Handler handler = this.c;
            if (handler != null) {
                handler.post(this.d);
                return true;
            }
        } else {
            r6p.b("FDDataSenderImpl", "sendNextChunk: mIndexCount=" + this.h + " rcvIndex=" + i);
        }
        return false;
    }

    public final synchronized void h() {
        ContentProviderClient contentProviderClient = this.m;
        if (contentProviderClient != null) {
            try {
                contentProviderClient.close();
            } catch (Exception e) {
                r6p.b("FDDataSenderImpl", "CloseContentProviderClient Exception: " + e.getMessage());
            }
            this.m = null;
        }
    }

    public int j() {
        return this.h;
    }

    public final synchronized void k(FileTransferTask fileTransferTask) {
        r6p.d("FDDataSenderImpl", "notifyComplete " + fileTransferTask + " " + fileTransferTask.getErrorCode());
        if (this.o) {
            r6p.k("FDDataSenderImpl", "notifyComplete already has notify complete, ignore");
            return;
        }
        this.o = true;
        Message messageObtain = Message.obtain();
        messageObtain.what = 102;
        messageObtain.obj = fileTransferTask;
        this.o = true;
        Handler handler = this.a;
        if (handler != null) {
            handler.sendMessage(messageObtain);
        }
    }

    public final void m(FileTransferTask fileTransferTask, long j, int i) {
        Message messageObtain = Message.obtain();
        fileTransferTask.setFileTransferSize((int) j);
        messageObtain.what = 101;
        fileTransferTask.setState(FileTransferTask.State.TRANSFERING);
        fileTransferTask.setProgress((int) ((j * 100) / fileTransferTask.getFileSize()));
        messageObtain.obj = fileTransferTask;
        Handler handler = this.a;
        if (handler != null) {
            handler.sendMessage(messageObtain);
        }
    }

    public synchronized int n(String str, Uri uri) {
        if (uri == null) {
            try {
                uri = Uri.parse(str);
                r6p.d("FDDataSenderImpl", "prepareStream: use android uri");
            } catch (Throwable th) {
                throw th;
            }
        }
        h();
        try {
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = this.j.getContentResolver().acquireUnstableContentProviderClient(uri);
            this.m = contentProviderClientAcquireUnstableContentProviderClient;
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                return 516;
            }
            try {
                this.k = new ParcelFileDescriptor.AutoCloseInputStream(contentProviderClientAcquireUnstableContentProviderClient.openFile(uri, "r"));
                return 0;
            } catch (RemoteException e) {
                r6p.b("FDDataSenderImpl", "RemoteException: " + e.getMessage());
                return 501;
            } catch (FileNotFoundException e2) {
                r6p.b("FDDataSenderImpl", "prepareStream FileNotFoundException " + e2.getMessage() + " mFilePath :" + str);
                return 501;
            }
        } catch (Exception unused) {
            r6p.b("FDDataSenderImpl", "prepareStream: no file provider permission " + str);
            return 515;
        }
    }

    public bd7(dmm dmmVar, Handler handler, Context context, @NonNull jd7 jd7Var, HandlerThread handlerThread) {
        this(handler);
        this.j = context.getApplicationContext();
        this.e = dmmVar.h();
        this.b = jd7Var;
        this.l = handlerThread;
        this.d = new a(dmmVar);
    }
}
