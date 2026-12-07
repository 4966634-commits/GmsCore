package com.heytap.health.watch.watchface.business.outfits.transfor.algorithm;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.SparseArray;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.v9k;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class StripeSVMClassifier {
    public static final String d = v9k.a().getFilesDir() + "/WatchFace/StripeModel";
    public int a;
    public SparseArray<String> b;
    public Context c;

    public static class a {
        public static final StripeSVMClassifier a = new StripeSVMClassifier();
    }

    static {
        System.loadLibrary("stripe-process");
    }

    public static StripeSVMClassifier d() {
        return a.a;
    }

    public static byte[] g(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        int length = byteBufferAllocate.array().length / 4;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 4;
            bArr[i] = (byte) ((r10[i2 + 2] * 0.114d) + (r10[i2 + 1] * 0.587d) + (r10[i2] * 0.2989d));
        }
        return bArr;
    }

    public static Bitmap h(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public final byte[] a(Bitmap bitmap) {
        return g(h(bitmap, 64, 64));
    }

    public final boolean b(Context context) throws Throwable {
        String str = d;
        File file = new File(str);
        if (!file.exists()) {
            f2b.g("WFL.StripeSVMClassifier", "[checkModelFile] --> mkdirs=" + file.mkdirs());
        }
        File file2 = new File(str + "/StripeModel");
        if (file2.exists()) {
            return true;
        }
        c(context, "stripe/StripeModel", file2.getAbsolutePath());
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0097 A[Catch: IOException -> 0x0093, TRY_LEAVE, TryCatch #3 {IOException -> 0x0093, blocks: (B:40:0x008f, B:44:0x0097), top: B:48:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Context context, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        StringBuilder sb;
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        try {
            File file = new File(str2);
            inputStreamOpen = context.getAssets().open(str);
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e) {
                e = e;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (i == -1) {
                    fileOutputStream.flush();
                    inputStreamOpen.close();
                    fileOutputStream.close();
                    try {
                        inputStreamOpen.close();
                        fileOutputStream.close();
                        return;
                    } catch (IOException e3) {
                        e = e3;
                        sb = new StringBuilder();
                        sb.append("[copyAssetsToDst]IOException ");
                        sb.append(e.getMessage());
                        f2b.f(sb.toString());
                        return;
                    }
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (Exception e4) {
            e = e4;
            inputStream = inputStreamOpen;
            try {
                f2b.f("[copyAssetsToDst]Exception " + e.getMessage());
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e5) {
                        e = e5;
                        sb = new StringBuilder();
                        sb.append("[copyAssetsToDst]IOException ");
                        sb.append(e.getMessage());
                        f2b.f(sb.toString());
                        return;
                    }
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
            } catch (Throwable th3) {
                th = th3;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e6) {
                        f2b.f("[copyAssetsToDst]IOException " + e6.getMessage());
                        throw th;
                    }
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = inputStreamOpen;
            if (inputStream != null) {
            }
            if (fileOutputStream != null) {
            }
            throw th;
        }
    }

    public void e(Context context) {
        this.c = context.getApplicationContext();
        this.b = new SparseArray<>();
    }

    public int f(Bitmap bitmap) throws Throwable {
        b(this.c);
        return predict(d + "/StripeModel", a(bitmap));
    }

    public native int predict(String str, byte[] bArr);

    public StripeSVMClassifier() {
        this.a = 1;
    }
}
