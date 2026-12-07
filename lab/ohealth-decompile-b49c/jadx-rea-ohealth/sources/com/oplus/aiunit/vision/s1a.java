package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import androidx.annotation.RequiresApi;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes8.dex */
public class s1a {
    public static bpb a(y2a y2aVar) {
        f2b.o("ImageMediaFileUtil", "get image media file begin");
        return xl7.a(MediaStore.Images.ImageColumns.class, y2aVar);
    }

    @RequiresApi(api = 29)
    @SuppressLint({"ObsoleteSdkInt"})
    public static Uri b(y2a y2aVar, Bitmap bitmap) throws Throwable {
        StringBuilder sb;
        FileOutputStream fileOutputStream;
        f2b.o("ImageMediaFileUtil", "save image begin");
        Uri uriA = a(y2aVar).a();
        ParcelFileDescriptor parcelFileDescriptorC = bpb.c(uriA);
        if (parcelFileDescriptorC == null) {
            f2b.o("ImageMediaFileUtil", "save image,file descriptor is null");
            return uriA;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(parcelFileDescriptorC.getFileDescriptor());
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            f2b.o("ImageMediaFileUtil", "save image end");
            try {
                fileOutputStream.close();
                parcelFileDescriptorC.close();
                return uriA;
            } catch (IOException e2) {
                e = e2;
                sb = new StringBuilder();
                sb.append("save image fail in file stream close, message: ");
                sb.append(e.getMessage());
                f2b.g("ImageMediaFileUtil", sb.toString());
                return uriA;
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            f2b.g("ImageMediaFileUtil", "save image failed, file not found, message:" + e.getMessage());
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    e = e4;
                    sb = new StringBuilder();
                    sb.append("save image fail in file stream close, message: ");
                    sb.append(e.getMessage());
                    f2b.g("ImageMediaFileUtil", sb.toString());
                    return uriA;
                }
            }
            parcelFileDescriptorC.close();
            return uriA;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e5) {
                    f2b.g("ImageMediaFileUtil", "save image fail in file stream close, message: " + e5.getMessage());
                    throw th;
                }
            }
            parcelFileDescriptorC.close();
            throw th;
        }
    }
}
