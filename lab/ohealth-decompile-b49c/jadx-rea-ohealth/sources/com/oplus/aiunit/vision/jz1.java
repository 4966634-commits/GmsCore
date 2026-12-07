package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.health.band.widget.ucrop.MinBitmapLoadTask;
import com.yalantis.ucrop.callback.BitmapLoadCallback;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Random;

/* loaded from: classes8.dex */
public class jz1 {
    public static final Bitmap.CompressFormat a = Bitmap.CompressFormat.JPEG;

    public static String a(byte[] bArr) {
        try {
            return Base64.encodeToString(bArr, 2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b(Uri uri, sie sieVar, Activity activity) {
        return c(f(j(uri, sieVar, activity), sieVar));
    }

    public static String c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return a(bArr);
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            str = Environment.getExternalStorageDirectory().getPath();
        }
        return str + "/" + System.currentTimeMillis() + "_" + new Random().nextInt(10000) + ".bmp";
    }

    public static Bitmap e(Uri uri, sie sieVar, Activity activity) {
        return g(f(j(uri, sieVar, activity), sieVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] f(Bitmap bitmap, sie sieVar) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        if (sieVar == null || bitmap == null) {
            return null;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                    if (sieVar.a() == 1) {
                        compressFormat = Bitmap.CompressFormat.PNG;
                    } else if (sieVar.a() == 2) {
                        compressFormat = Bitmap.CompressFormat.WEBP;
                    }
                    bitmap.compress(compressFormat, sieVar.b(), byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                        return byteArray;
                    } catch (IOException e) {
                        f2b.g("BpUtil", "compressBitmap close catch exception = " + e.getMessage());
                        return byteArray;
                    }
                } catch (Exception e2) {
                    e = e2;
                    f2b.g("BpUtil", "compressBitmap catch exception = " + e.getMessage());
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e3) {
                            f2b.g("BpUtil", "compressBitmap close catch exception = " + e3.getMessage());
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (IOException e4) {
                        f2b.g("BpUtil", "compressBitmap close catch exception = " + e4.getMessage());
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            byteArrayOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (byteArrayOutputStream2 != null) {
            }
            throw th;
        }
    }

    public static Bitmap g(byte[] bArr) {
        try {
            return BitmapFactory.decodeStream(new ByteArrayInputStream(bArr), null, null);
        } catch (Exception e) {
            f2b.g("BpUtil", "createBitmapByBytes catch exception = " + e.getMessage());
            return null;
        }
    }

    public static File h(String str) {
        File parentFile;
        File file = new File(str);
        if (!file.exists() && (parentFile = file.getParentFile()) != null) {
            parentFile.mkdirs();
        }
        return file;
    }

    public static void i(@NonNull Context context, @NonNull Uri uri, @Nullable Uri uri2, int i, int i2, BitmapLoadCallback bitmapLoadCallback) {
        new MinBitmapLoadTask(context, uri, uri2, i, i2, bitmapLoadCallback).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap j(Uri uri, sie sieVar, Activity activity) throws Throwable {
        InputStream inputStream;
        StringBuilder sb;
        BitmapFactory.Options options;
        InputStream inputStreamOpenInputStream;
        InputStream inputStream2 = null;
        bitmapDecodeStream = null;
        bitmapDecodeStream = null;
        Bitmap bitmapDecodeStream = null;
        try {
            options = new BitmapFactory.Options();
            options.inDither = true;
            if (sieVar == null || sieVar.a() != 0) {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            } else {
                options.inPreferredConfig = Bitmap.Config.RGB_565;
            }
            inputStreamOpenInputStream = activity.getContentResolver().openInputStream(uri);
        } catch (Exception e) {
            e = e;
            inputStream = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (Exception e2) {
                    e = e2;
                    sb = new StringBuilder();
                    sb.append("decodeUriAsBitmap close catch exception = ");
                    sb.append(e.getMessage());
                    f2b.g("BpUtil", sb.toString());
                    return bitmapDecodeStream;
                }
            }
        } catch (Exception e3) {
            inputStream = inputStreamOpenInputStream;
            e = e3;
            try {
                f2b.g("BpUtil", "decodeUriAsBitmap catch exception = " + e.getMessage());
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e4) {
                        e = e4;
                        sb = new StringBuilder();
                        sb.append("decodeUriAsBitmap close catch exception = ");
                        sb.append(e.getMessage());
                        f2b.g("BpUtil", sb.toString());
                        return bitmapDecodeStream;
                    }
                }
                return bitmapDecodeStream;
            } catch (Throwable th2) {
                th = th2;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (Exception e5) {
                        f2b.g("BpUtil", "decodeUriAsBitmap close catch exception = " + e5.getMessage());
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            inputStream2 = inputStreamOpenInputStream;
            th = th3;
            if (inputStream2 != null) {
            }
            throw th;
        }
        return bitmapDecodeStream;
    }

    public static String k(String str) {
        if (TextUtils.isEmpty(str)) {
            str = Environment.getExternalStorageDirectory().getPath();
        }
        return str + "/" + System.currentTimeMillis() + "_" + new Random().nextInt(10000) + ".jpg";
    }

    public static Uri l(Bitmap bitmap, String str) throws IOException {
        if (bitmap == null || TextUtils.isEmpty(str)) {
            f2b.g("photoer", "saveBmp bitmap and filename must not be null");
            return null;
        }
        f2b.c("photoer", "fileName = " + str);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        f2b.c("photoer", "size=" + width + ";" + height);
        int i = height * width * 2;
        try {
            File fileH = h(str);
            byte[] bArr = new byte[i];
            int i2 = 0;
            for (int i3 = 0; i3 < height; i3++) {
                for (int i4 = 0; i4 < width; i4++) {
                    int pixel = bitmap.getPixel(i4, i3);
                    int iRed = Color.red(pixel);
                    int iGreen = Color.green(pixel);
                    int iBlue = Color.blue(pixel);
                    bArr[i2] = (byte) ((iRed & 248) | ((iGreen >> 5) & 7));
                    bArr[i2 + 1] = (byte) (((iBlue >> 3) & 31) | ((iGreen << 3) & 224));
                    i2 += 2;
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(fileH);
            fileOutputStream.write(bArr);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e) {
            f2b.g("BpUtil", "saveBmp catch exception = " + e.getMessage());
        }
        return Uri.parse(str);
    }

    public static Uri m(Uri uri, Activity activity) {
        return l(j(uri, new sie(), activity), d(hp7.f));
    }
}
