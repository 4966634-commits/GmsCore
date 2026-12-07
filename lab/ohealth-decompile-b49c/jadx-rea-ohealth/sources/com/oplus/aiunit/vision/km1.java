package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes9.dex */
public class km1 implements o0h<Bitmap> {
    public static final epd<Integer> b = epd.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
    public static final epd<Bitmap.CompressFormat> c = epd.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    @Nullable
    public final en0 a;

    public km1(@NonNull en0 en0Var) {
        this.a = en0Var;
    }

    @Override // com.oplus.aiunit.vision.o0h
    @NonNull
    public EncodeStrategy a(@NonNull npd npdVar) {
        return EncodeStrategy.TRANSFORMED;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0073 A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #2 {all -> 0x00c3, blocks: (B:3:0x0021, B:16:0x0052, B:29:0x006d, B:31:0x0073, B:35:0x00bf, B:36:0x00c2, B:26:0x0068), top: B:45:0x0021 }] */
    @Override // com.oplus.aiunit.vision.mw6
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean b(@NonNull d0h<Bitmap> d0hVar, @NonNull File file, @NonNull npd npdVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        Bitmap bitmap = d0hVar.get();
        Bitmap.CompressFormat compressFormatD = d(bitmap, npdVar);
        ff8.d("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatD);
        try {
            long jB = q1b.b();
            int iIntValue = ((Integer) npdVar.c(b)).intValue();
            OutputStream w22Var = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                w22Var = this.a != null ? new w22(fileOutputStream, this.a) : fileOutputStream;
                bitmap.compress(compressFormatD, iIntValue, w22Var);
                w22Var.close();
                try {
                    w22Var.close();
                } catch (IOException unused) {
                }
                z = true;
            } catch (IOException e2) {
                e = e2;
                w22Var = fileOutputStream;
                if (Log.isLoggable("BitmapEncoder", 3)) {
                    Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                }
                if (w22Var != null) {
                    try {
                        w22Var.close();
                    } catch (IOException unused2) {
                    }
                }
                z = false;
                if (Log.isLoggable("BitmapEncoder", 2)) {
                }
                return z;
            } catch (Throwable th2) {
                th = th2;
                w22Var = fileOutputStream;
                if (w22Var != null) {
                    try {
                        w22Var.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormatD + " of size " + e9o.i(bitmap) + " in " + q1b.a(jB) + ", options format: " + npdVar.c(c) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z;
        } finally {
            ff8.e();
        }
    }

    public final Bitmap.CompressFormat d(Bitmap bitmap, npd npdVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) npdVar.c(c);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }
}
