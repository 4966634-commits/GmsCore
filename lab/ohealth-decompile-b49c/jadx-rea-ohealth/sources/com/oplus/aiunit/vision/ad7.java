package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.io.IOException;

/* loaded from: classes12.dex */
public class ad7 extends lv4 {
    public Context b;
    public FileTransferTask c;
    public long d;
    public int e;
    public String f;
    public ParcelFileDescriptor.AutoCloseOutputStream g;
    public int h;
    public ContentProviderClient i;

    public ad7(Handler handler) {
        super(handler);
        this.d = 0L;
        this.e = -1;
    }

    private void e() {
        r6p.a("FDDataReceiverImpl", "cancelReceive");
        a();
    }

    private void g() throws IOException {
        r6p.a("FDDataReceiverImpl", "closeStream");
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = this.g;
        if (autoCloseOutputStream != null) {
            try {
                autoCloseOutputStream.close();
            } catch (IOException e) {
                r6p.b("FDDataReceiverImpl", "closeStream: " + e.getMessage());
            }
            this.g = null;
        }
    }

    private synchronized int j(byte[] bArr) {
        FileTransferTask fileTransferTask = this.c;
        if (fileTransferTask == null) {
            r6p.b("FDDataReceiverImpl", "writeFile mFileTransferTask == null");
            return 523;
        }
        if (fileTransferTask.getState() != FileTransferTask.State.FAILED && this.c.getState() != FileTransferTask.State.COMPLETE) {
            ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = this.g;
            if (autoCloseOutputStream == null) {
                r6p.b("FDDataReceiverImpl", "writeFile mOutputStream == null");
                return 523;
            }
            try {
                autoCloseOutputStream.write(bArr);
                int length = bArr.length;
                long j = this.d + length;
                this.d = j;
                h(this.c, j, length);
                return 0;
            } catch (IOException e) {
                r6p.b("FDDataReceiverImpl", "writeFile: write " + e.getMessage());
                return 501;
            }
        }
        r6p.b("FDDataReceiverImpl", "writeFile state = " + this.c.getState());
        return 523;
    }

    @Override // com.oplus.aiunit.vision.rq9
    public synchronized void a() {
        r6p.a("FDDataReceiverImpl", "clean");
        this.e = -1;
        this.c = null;
        g();
        f();
    }

    @Override // com.oplus.aiunit.vision.rq9
    public synchronized long b() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.rq9
    public synchronized int c(boolean z, int i, int i2, byte[] bArr) {
        if (z) {
            if (this.e == i) {
                long j = i2;
                long j2 = this.d;
                if (j == j2 && j2 != 0) {
                    r6p.d("FDDataReceiverImpl", "onReceiveData: index=" + i + " endPoint=" + i2 + " repeat last");
                    return 0;
                }
            }
        }
        this.h = i;
        int i3 = this.e;
        if (i3 < 0 && i != 0) {
            r6p.b("FDDataReceiverImpl", "onReceiveData FTChunkRequest index = " + i + " mLastIndex " + this.e);
            return 510;
        }
        if (i3 >= 0 && i3 + 1 != i) {
            r6p.b("FDDataReceiverImpl", "onReceiveData ERROR_CONTENT_INDEX index = " + i + " mLastIndex " + this.e);
            e();
            return 510;
        }
        this.e = i;
        if (bArr != null && bArr.length != 0) {
            int iJ = j(bArr);
            if (!z || this.d == i2) {
                return iJ;
            }
            r6p.k("FDDataReceiverImpl", "onReceiveData: mReceiveSize=" + this.d + " endPoint=" + i2);
            return 501;
        }
        r6p.b("FDDataReceiverImpl", "onReceiveData buffer == null or buffer.length == 0 ");
        return 523;
    }

    @Override // com.oplus.aiunit.vision.rq9
    public synchronized int d(FileTransferTask fileTransferTask, String str) {
        r6p.a("FDDataReceiverImpl", "prepareReceive ");
        try {
            this.c = fileTransferTask;
            fileTransferTask.setReceiveTask(true);
            if (TextUtils.isEmpty(str)) {
                r6p.b("FDDataReceiverImpl", "prepareReceive:fileName == null ");
                return ScreenMirrorSportProto.DataType.DETAIL_AVG_VERTICAL_OSCILLATION_VALUE;
            }
            this.d = 0L;
            this.f = str;
            return i(str);
        } catch (Exception e) {
            r6p.b("FDDataReceiverImpl", "prepareStream Exception: " + e.getMessage());
            return 0;
        }
    }

    public final void f() {
        ContentProviderClient contentProviderClient = this.i;
        if (contentProviderClient != null) {
            contentProviderClient.close();
        }
    }

    public final void h(FileTransferTask fileTransferTask, long j, int i) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 101;
        messageObtain.obj = fileTransferTask;
        fileTransferTask.setFileTransferSize((int) j);
        fileTransferTask.setProgress((int) ((j * 100) / fileTransferTask.getFileSize()));
        fileTransferTask.setState(FileTransferTask.State.TRANSFERING);
        Handler handler = this.a;
        if (handler != null) {
            handler.sendMessage(messageObtain);
        }
    }

    public final synchronized int i(String str) {
        if (TextUtils.isEmpty(str)) {
            return ScreenMirrorSportProto.DataType.DETAIL_AVG_VERTICAL_OSCILLATION_VALUE;
        }
        f();
        Uri uri = Uri.parse(str);
        try {
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = this.b.getContentResolver().acquireUnstableContentProviderClient(uri);
            this.i = contentProviderClientAcquireUnstableContentProviderClient;
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                return 516;
            }
            try {
                this.g = new ParcelFileDescriptor.AutoCloseOutputStream(contentProviderClientAcquireUnstableContentProviderClient.openFile(uri, "w"));
                return 0;
            } catch (Exception e) {
                r6p.b("FDDataReceiverImpl", "CloseStream Exception: " + e.getMessage());
                return 501;
            }
        } catch (Exception e2) {
            r6p.b("FDDataReceiverImpl", "prepareStream: no file provider permission " + str + " " + e2.getMessage());
            return ScreenMirrorSportProto.DataType.DETAIL_SKI_MAX_SLOPE_VALUE;
        }
    }

    public ad7(Handler handler, Context context) {
        this(handler);
        this.b = context;
    }
}
