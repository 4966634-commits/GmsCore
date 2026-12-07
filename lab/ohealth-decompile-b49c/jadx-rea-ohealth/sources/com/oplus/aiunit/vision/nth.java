package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes8.dex */
public class nth {
    public final String a = "ScreenStateRepository";

    public File a() {
        return new File(jf8.a().getFilesDir(), "screen_state_data");
    }

    public final void b(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                f2b.g("ScreenStateRepository", "saveClose: ex " + e);
            }
        }
    }

    public synchronized void c(int i, int i2) {
        RandomAccessFile randomAccessFile;
        Closeable closeable = null;
        try {
            randomAccessFile = new RandomAccessFile(a(), "rw");
        } catch (Throwable unused) {
        }
        try {
            if (randomAccessFile.length() > 524288) {
                long filePointer = 0;
                boolean z = false;
                while (randomAccessFile.getFilePointer() < randomAccessFile.length()) {
                    String line = randomAccessFile.readLine();
                    long filePointer2 = randomAccessFile.getFilePointer();
                    String[] strArrSplit = line.split(Consistents.CONTACT_DOS);
                    if (strArrSplit.length > 1) {
                        try {
                            if (Integer.parseInt(strArrSplit[1]) < d() - 86400) {
                                z = true;
                            } else if (z) {
                                randomAccessFile.seek(filePointer);
                                randomAccessFile.writeBytes(line + "\n");
                                filePointer = randomAccessFile.getFilePointer();
                                randomAccessFile.seek(filePointer2);
                            }
                        } catch (Throwable th) {
                            f2b.g("ScreenStateRepository", "Parse screen data item fail, error=" + th);
                        }
                    }
                }
                if (z) {
                    randomAccessFile.setLength(filePointer);
                    f2b.o("ScreenStateRepository", "ReWrite screen data file success, length=" + randomAccessFile.length());
                } else {
                    f2b.o("ScreenStateRepository", "All screen data item is ok");
                }
            } else {
                f2b.o("ScreenStateRepository", "Screen file cache not full, length=" + randomAccessFile.length());
            }
            randomAccessFile.seek(randomAccessFile.length());
            randomAccessFile.writeBytes(i + Consistents.CONTACT_DOS + i2 + "\n");
            b(randomAccessFile);
        } catch (Throwable unused2) {
            closeable = randomAccessFile;
            try {
                f2b.g("ScreenStateRepository", "Save screen state fail, state=" + i + " time=" + i2);
            } finally {
                b(closeable);
            }
        }
    }

    public final int d() {
        return (int) (System.currentTimeMillis() / 1000);
    }
}
