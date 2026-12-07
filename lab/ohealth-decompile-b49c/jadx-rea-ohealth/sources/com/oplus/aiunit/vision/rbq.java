package com.oplus.aiunit.vision;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.images.ImageManager;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes3.dex */
public final class rbq implements Runnable {
    public final Uri i;

    @Nullable
    public final AssetFileDescriptor j;

    public rbq(ImageManager imageManager, @Nullable Uri uri, AssetFileDescriptor assetFileDescriptor) {
        throw null;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        Bitmap bitmapDecodeStream;
        boolean z;
        Bitmap bitmap;
        xn0.b("LoadBitmapFromDiskRunnable can't be executed in the main thread");
        AssetFileDescriptor assetFileDescriptor = this.j;
        boolean z2 = false;
        if (assetFileDescriptor != null) {
            try {
                FileInputStream fileInputStreamCreateInputStream = assetFileDescriptor.createInputStream();
                if (fileInputStreamCreateInputStream != null) {
                    try {
                        bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStreamCreateInputStream);
                    } catch (Throwable th) {
                        try {
                            fileInputStreamCreateInputStream.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } else {
                    bitmapDecodeStream = null;
                }
                if (fileInputStreamCreateInputStream != null) {
                    try {
                        fileInputStreamCreateInputStream.close();
                    } catch (IOException | OutOfMemoryError e) {
                        e = e;
                        Log.e("ImageManager", "Error loading bitmap for uri: ".concat(String.valueOf(this.i)), e);
                        z2 = e instanceof OutOfMemoryError;
                        z = z2;
                        bitmap = bitmapDecodeStream;
                        new com.google.android.gms.common.images.a(null, this.i, bitmap, z, new CountDownLatch(1));
                        throw null;
                    }
                }
            } catch (IOException | OutOfMemoryError e2) {
                e = e2;
                bitmapDecodeStream = null;
            }
            z = z2;
            bitmap = bitmapDecodeStream;
        } else {
            z = false;
            bitmap = null;
        }
        new com.google.android.gms.common.images.a(null, this.i, bitmap, z, new CountDownLatch(1));
        throw null;
    }
}
