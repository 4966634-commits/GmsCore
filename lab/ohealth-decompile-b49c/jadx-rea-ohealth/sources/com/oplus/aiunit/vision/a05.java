package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Message;
import com.oplus.wearable.linkservice.sdk.internal.file.FileTransferTask;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes12.dex */
public class a05 extends lv4 {
    public FileTransferTask b;
    public RandomAccessFile c;
    public long d;
    public int e;
    public String f;
    public int g;

    public a05(Handler handler) {
        super(handler);
        this.d = 0L;
        this.e = -1;
    }

    @Override // com.oplus.aiunit.vision.rq9
    public synchronized void a() {
        r6p.d("DataReceiver", "clean:");
        this.e = -1;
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
                    r6p.d("DataReceiver", "onReceiveData: index=" + i + " endPoint=" + i2 + " repeat last");
                    return 0;
                }
            }
        }
        this.g = i;
        int i3 = this.e;
        if (i3 < 0 && i != 0) {
            r6p.b("DataReceiver", "onReceiveData FTChunkRequest index = " + i + " mLastIndex " + this.e);
            return 510;
        }
        if (i3 >= 0 && i3 + 1 != i) {
            r6p.b("DataReceiver", "onReceiveData ERROR_CONTENT_INDEX index = " + i + " mLastIndex " + this.e);
            e();
            return 510;
        }
        this.e = i;
        if (this.c == null) {
            r6p.b("DataReceiver", "onReceiveData mRandomAccessFile == null ");
            return 523;
        }
        if (bArr != null && bArr.length != 0) {
            return j(bArr);
        }
        r6p.b("DataReceiver", "onReceiveData buffer == null or buffer.length == 0 ");
        return 523;
    }

    @Override // com.oplus.aiunit.vision.rq9
    public synchronized int d(FileTransferTask fileTransferTask, String str) {
        long length;
        String absolutePath;
        r6p.a("DataReceiver", "prepareReceive ");
        this.b = fileTransferTask;
        File file = new File(str);
        this.d = file.length();
        length = file.length();
        absolutePath = file.getAbsolutePath();
        this.f = absolutePath;
        return i(absolutePath, length);
    }

    public final synchronized void e() {
        r6p.a("DataReceiver", "cancelReceive");
        a();
    }

    public final synchronized void f() {
        r6p.a("DataReceiver", "closeStream");
        RandomAccessFile randomAccessFile = this.c;
        if (randomAccessFile != null) {
            try {
                try {
                    randomAccessFile.close();
                } catch (IOException e) {
                    r6p.b("DataReceiver", "closeStream: " + e.getMessage());
                }
            } finally {
                this.c = null;
            }
        }
    }

    public final synchronized void g(FileTransferTask fileTransferTask, long j) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 101;
        fileTransferTask.setFileTransferSize((int) j);
        messageObtain.obj = fileTransferTask;
        fileTransferTask.setState(FileTransferTask.State.TRANSFERING);
        fileTransferTask.setProgress((int) ((j * 100) / fileTransferTask.getFileSize()));
        Handler handler = this.a;
        if (handler != null) {
            handler.sendMessage(messageObtain);
        }
    }

    public final void h(FileTransferTask fileTransferTask, long j) {
        g(fileTransferTask, j);
    }

    public final synchronized int i(String str, long j) {
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "rw");
            this.c = randomAccessFile;
            randomAccessFile.seek(j);
            return 0;
        }
        try {
            file.createNewFile();
        } catch (IOException e) {
            r6p.b("DataReceiver", "prepareStream: " + e.getMessage());
        }
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "rw");
                this.c = randomAccessFile2;
                randomAccessFile2.seek(j);
                return 0;
            } catch (IOException e2) {
                r6p.b("DataReceiver", "prepareStream: IOException: " + e2.getMessage());
                try {
                    file.delete();
                } catch (Exception e3) {
                    r6p.b("DataReceiver", "file delete: " + e3.getMessage());
                    return 501;
                }
                return 501;
            }
        } catch (FileNotFoundException e4) {
            r6p.b("DataReceiver", "prepareStream: FileNotFoundException: " + e4.getMessage());
            file.delete();
            return 501;
        }
    }

    public final synchronized int j(byte[] bArr) {
        if (this.c == null) {
            r6p.b("DataReceiver", "writeFile mRandomAccessFile == null");
            return 523;
        }
        FileTransferTask fileTransferTask = this.b;
        if (fileTransferTask == null) {
            r6p.b("DataReceiver", "writeFile mFileTransferTask == null");
            return 523;
        }
        if (fileTransferTask.getState() != FileTransferTask.State.COMPLETE && this.b.getState() != FileTransferTask.State.FAILED) {
            long fileSize = this.b.getFileSize();
            int length = bArr.length;
            try {
                this.c.write(bArr);
                long j = this.d + length;
                this.d = j;
                if (j > fileSize) {
                    r6p.b("DataReceiver", "writeFile mReceiveSize > mFileTransferTask.getFileSize() " + this.d + " > " + fileSize);
                    try {
                        if (this.c.length() > fileSize) {
                            return 512;
                        }
                    } catch (IOException e) {
                        r6p.b("DataReceiver", "writeFile: length " + e.getMessage());
                        return 501;
                    }
                }
                h(this.b, this.d);
                return 0;
            } catch (IOException e2) {
                r6p.b("DataReceiver", "writeFile: write " + e2.getMessage());
                return 501;
            }
        }
        r6p.b("DataReceiver", "writeFile state  = " + this.b.getState());
        return 523;
    }
}
