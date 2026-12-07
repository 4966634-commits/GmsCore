package com.google.android.gms.internal.wearable_oem;

import android.content.res.AssetFileDescriptor;
import android.os.ParcelFileDescriptor;
import androidx.annotation.VisibleForTesting;
import androidx.work.Data;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

@VisibleForTesting
/* loaded from: classes3.dex */
public final class zzr {
    /* JADX WARN: Multi-variable type inference failed */
    public static File zza(ParcelFileDescriptor parcelFileDescriptor, File file) throws IOException {
        IOException e;
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
        try {
            file.mkdirs();
            File fileCreateTempFile = File.createTempFile("asset", ".tmp", file);
            AssetFileDescriptor.AutoCloseInputStream autoCloseInputStream2 = 0;
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                    try {
                        byte[] bArr = new byte[Data.MAX_DATA_BYTES];
                        while (true) {
                            int i = autoCloseInputStream.read(bArr);
                            if (i < 0) {
                                zzb(autoCloseInputStream);
                                zzb(fileOutputStream);
                                return fileCreateTempFile;
                            }
                            fileOutputStream.write(bArr, 0, i);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        throw new RuntimeException(e);
                    }
                } catch (Throwable th) {
                    th = th;
                    autoCloseInputStream2 = ".tmp";
                    zzb(autoCloseInputStream);
                    zzb(autoCloseInputStream2);
                    fileCreateTempFile.delete();
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                zzb(autoCloseInputStream);
                zzb(autoCloseInputStream2);
                fileCreateTempFile.delete();
                throw th;
            }
        } finally {
            zzb(autoCloseInputStream);
        }
    }

    private static void zzb(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }
}
