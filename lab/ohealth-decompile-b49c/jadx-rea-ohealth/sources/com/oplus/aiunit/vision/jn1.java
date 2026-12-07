package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes2.dex */
public class jn1 {
    public static void a(Bitmap bitmap) {
        int width = bitmap.getWidth();
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(13.0f);
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        float f = width >> 1;
        canvas.drawCircle(f, f, r0 - 1, paint);
        paint.setColor(Color.parseColor("#4C4C4C"));
        paint.setStrokeWidth(5.0f);
        paint.setStyle(style);
        paint.setAntiAlias(true);
        canvas.drawCircle(f, f, r0 - 2, paint);
    }

    public static void b(Bitmap bitmap) {
        int width = bitmap.getWidth();
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(14.0f);
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        float f = width >> 1;
        canvas.drawCircle(f, f, r0 - 5, paint);
        paint.setStrokeWidth(4.0f);
        paint.setColor(Color.parseColor("#4C4C4C"));
        paint.setPathEffect(new DashPathEffect(new float[]{5.0f, 4.0f}, 0.0f));
        canvas.drawCircle(f, f, r0 - 3, paint);
    }

    public static Bitmap c(String str, int i, int i2) throws IOException {
        Bitmap bitmapE = e(str, 5120);
        if (bitmapE == null) {
            hnp.g("BitmapUtil", "[adjustFdDegreeAndSize] bitmap compress failed ");
            return null;
        }
        int iK = k(str);
        hnp.a("BitmapUtil", "[adjustFdDegreeAndSize]  degree " + iK);
        return t(g(o(bitmapE, iK), i, i2), i, i2);
    }

    public static Bitmap d(Bitmap bitmap) {
        if (bitmap == null) {
            hnp.g("BitmapUtil", "[circleBitmap] --> error, bitmap is null");
            return null;
        }
        int width = bitmap.getWidth();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, width, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        float f = width / 2;
        canvas.drawCircle(f, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    public static Bitmap e(String str, int i) throws IOException {
        Bitmap bitmapDecodeFileDescriptor;
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = jf8.a().getContentResolver().openFileDescriptor(Uri.parse(str), "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    return null;
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return null;
            }
            try {
                if (parcelFileDescriptorOpenFileDescriptor.getStatSize() <= (i << 10)) {
                    bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                } else {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                    hnp.d("BitmapUtil", "width: " + options.outWidth + "height: " + options.outHeight);
                    options.inSampleSize = f(options.outWidth, options.outHeight);
                    options.inJustDecodeBounds = false;
                    bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return bitmapDecodeFileDescriptor;
            } finally {
            }
        } catch (IOException e) {
            hnp.d("BitmapUtil", "[compress] FileNotFoundException " + e.getMessage());
            return null;
        }
    }

    public static int f(int i, int i2) {
        if (i % 2 == 1) {
            i++;
        }
        if (i2 % 2 == 1) {
            i2++;
        }
        int iMax = Math.max(i, i2);
        float fMin = Math.min(i, i2) / iMax;
        if (fMin > 1.0f || fMin <= 0.5625d) {
            double d = fMin;
            if (d > 0.5625d || d <= 0.5d) {
                return (int) Math.ceil(r8 / (1280.0f / fMin));
            }
            int i3 = iMax / 1280;
            if (i3 == 0) {
                return 1;
            }
            return i3;
        }
        if (iMax < 1664) {
            return 1;
        }
        if (iMax >= 1664 && iMax < 4990) {
            return 2;
        }
        if (iMax <= 4990 || iMax >= 10240) {
            return iMax / 1280;
        }
        return 4;
    }

    public static Bitmap g(Bitmap bitmap, int i, int i2) {
        int i3;
        int i4;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width / height > i / i2) {
            i4 = (i * height) / i2;
            i3 = height;
        } else {
            i3 = (i2 * width) / i;
            i4 = width;
        }
        return Bitmap.createBitmap(bitmap, width > i4 ? (width - i4) / 2 : 0, height > i3 ? (height - i3) / 2 : 0, i4, i3, (Matrix) null, false);
    }

    public static Bitmap h(Drawable drawable) {
        return i(drawable, Bitmap.Config.ARGB_8888);
    }

    public static Bitmap i(Drawable drawable, Bitmap.Config config) {
        if (drawable == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static Bitmap j(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled()) {
            hnp.b("BitmapUtil", "[mergeBitmap] --> error");
            return null;
        }
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Canvas canvas = new Canvas(bitmapCopy);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        canvas.drawBitmap(bitmap2, new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight()), new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), (Paint) null);
        return bitmapCopy;
    }

    public static int k(String str) {
        return m(Uri.parse(str));
    }

    public static int l(FileDescriptor fileDescriptor) {
        try {
            int attributeInt = new ExifInterface(fileDescriptor).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
            hnp.d("BitmapUtil", "[readPictureDegree] orientation " + attributeInt);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e) {
            hnp.d("BitmapUtil", "[readPictureDegree] IOException " + e.getMessage());
            return 0;
        }
    }

    public static int m(Uri uri) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = jf8.a().getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    return 0;
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return 0;
            }
            try {
                int iL = l(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                parcelFileDescriptorOpenFileDescriptor.close();
                return iL;
            } finally {
            }
        } catch (IOException e) {
            hnp.d("BitmapUtil", "[readDegreeFromUri] FileNotFoundException " + e.getMessage());
            return 0;
        }
    }

    public static void n(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    public static Bitmap o(Bitmap bitmap, int i) {
        if (i == 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static void p(Bitmap bitmap, Bitmap.CompressFormat compressFormat, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists()) {
                    hnp.a("BitmapUtil", file.getAbsolutePath() + " mkdirs mkStatus = " + file.getParentFile().mkdirs() + " nfStatus = " + file.createNewFile());
                }
                fileOutputStream = new FileOutputStream(file);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            bitmap.compress(compressFormat, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            pt9.a(fileOutputStream, "BitmapUtil");
        } catch (IOException e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            hnp.b("BitmapUtil", "[copyAssetsToDst]IOException " + e.getMessage());
            pt9.a(fileOutputStream2, "BitmapUtil");
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            pt9.a(fileOutputStream2, "BitmapUtil");
            throw th;
        }
    }

    public static void q(Bitmap bitmap, String str) throws Throwable {
        if (bitmap == null || TextUtils.isEmpty(str)) {
            hnp.b("BitmapUtil", "[saveBitmapToBmp] --> error, bitmap or localFilePath is null");
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = height * width * 2;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists()) {
                    hnp.a("BitmapUtil", file.getAbsolutePath() + " mkdirs mkStatus = " + file.getParentFile().mkdirs() + " nfStatus = " + file.createNewFile());
                }
                Bitmap bitmapD = d(bitmap);
                if (bitmapD == null) {
                    hnp.g("BitmapUtil", "[saveBitmapToBmp] --> error, roundBitmap is null");
                    pt9.a(null, "BitmapUtil");
                    return;
                }
                byte[] bArr = new byte[i];
                int i2 = 0;
                for (int i3 = 0; i3 < height; i3++) {
                    for (int i4 = 0; i4 < width; i4++) {
                        int pixel = bitmapD.getPixel(i4, i3);
                        if (Color.alpha(pixel) == 0) {
                            bArr[i2 + 1] = 0;
                            bArr[i2] = 0;
                        } else {
                            int iRed = Color.red(pixel);
                            int iGreen = Color.green(pixel);
                            int iBlue = Color.blue(pixel);
                            bArr[i2 + 1] = (byte) ((iRed & 248) | ((iGreen >> 5) & 7));
                            bArr[i2] = (byte) (((iBlue >> 3) & 31) | ((iGreen << 3) & 224));
                        }
                        i2 += 2;
                    }
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(bArr);
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    pt9.a(fileOutputStream2, "BitmapUtil");
                } catch (Exception e) {
                    fileOutputStream = fileOutputStream2;
                    e = e;
                    hnp.b("BitmapUtil", "[saveBitmapToBmp] --> error=" + e.getMessage());
                    pt9.a(fileOutputStream, "BitmapUtil");
                } catch (Throwable th) {
                    fileOutputStream = fileOutputStream2;
                    th = th;
                    pt9.a(fileOutputStream, "BitmapUtil");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static void r(Bitmap bitmap, String str) throws Throwable {
        p(bitmap, Bitmap.CompressFormat.JPEG, str);
    }

    public static void s(Bitmap bitmap, String str) throws Throwable {
        p(bitmap, Bitmap.CompressFormat.PNG, str);
    }

    public static Bitmap t(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }
}
