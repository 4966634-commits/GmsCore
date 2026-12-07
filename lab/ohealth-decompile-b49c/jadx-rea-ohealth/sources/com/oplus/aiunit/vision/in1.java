package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.heytap.health.watch.watchface.business.watchfacecenter.view.ClipImageView;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class in1 {
    public static int A(String str) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = jf8.a().getContentResolver().openFileDescriptor(Uri.parse(str), "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    return 0;
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return 0;
            }
            try {
                int iX = x(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                parcelFileDescriptorOpenFileDescriptor.close();
                return iX;
            } finally {
            }
        } catch (IOException e) {
            hnp.d("BitmapUtil", "[readDegreeFromUri] FileNotFoundException " + e.getMessage());
            return 0;
        }
    }

    public static int B(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
            hnp.d("BitmapUtil", "[readPictureDegree] orientation " + attributeInt);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e) {
            hnp.g("BitmapUtil", "[readPictureDegree] IOException " + e.getMessage());
            return 0;
        }
    }

    public static void C(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    public static Bitmap D(Bitmap bitmap, int i) {
        if (i == 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static Bitmap E(Bitmap bitmap, float f) {
        if (bitmap == null) {
            return null;
        }
        int iApplyDimension = (int) TypedValue.applyDimension(1, f, jf8.a().getResources().getDisplayMetrics());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        paint.setAntiAlias(true);
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        float f2 = iApplyDimension;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        return bitmapCreateBitmap;
    }

    public static void F(Bitmap bitmap, Bitmap.CompressFormat compressFormat, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        if (bitmap == null || TextUtils.isEmpty(str)) {
            hnp.b("BitmapUtil", "[saveBitmap] --> error, bitmap or localFilePath is null");
            return;
        }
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
            ot9.a(fileOutputStream, "BitmapUtil");
        } catch (IOException e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            hnp.b("BitmapUtil", "[copyAssetsToDst]IOException " + e.getMessage());
            ot9.a(fileOutputStream2, "BitmapUtil");
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            ot9.a(fileOutputStream2, "BitmapUtil");
            throw th;
        }
    }

    public static void G(Bitmap bitmap, Bitmap.CompressFormat compressFormat, String str, int i) throws Throwable {
        FileOutputStream fileOutputStream;
        if (bitmap == null || TextUtils.isEmpty(str)) {
            hnp.b("BitmapUtil", "[saveBitmap] --> error, bitmap or localFilePath is null");
            return;
        }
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
            bitmap.compress(compressFormat, Math.max(0, Math.min(100, i)), fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            ot9.a(fileOutputStream, "BitmapUtil");
        } catch (IOException e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            hnp.b("BitmapUtil", "[copyAssetsToDst]IOException " + e.getMessage());
            ot9.a(fileOutputStream2, "BitmapUtil");
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            ot9.a(fileOutputStream2, "BitmapUtil");
            throw th;
        }
    }

    public static void H(Bitmap bitmap, String str) throws Throwable {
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
                Bitmap bitmapG = g(bitmap);
                if (bitmapG == null) {
                    hnp.g("BitmapUtil", "[saveBitmapToBmp] --> error, roundBitmap is null");
                    ot9.a(null, "BitmapUtil");
                    return;
                }
                byte[] bArr = new byte[i];
                int i2 = 0;
                for (int i3 = 0; i3 < height; i3++) {
                    for (int i4 = 0; i4 < width; i4++) {
                        int pixel = bitmapG.getPixel(i4, i3);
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
                    ot9.a(fileOutputStream2, "BitmapUtil");
                } catch (Exception e) {
                    fileOutputStream = fileOutputStream2;
                    e = e;
                    hnp.b("BitmapUtil", "[saveBitmapToBmp] --> error=" + e.getMessage());
                    ot9.a(fileOutputStream, "BitmapUtil");
                } catch (Throwable th) {
                    fileOutputStream = fileOutputStream2;
                    th = th;
                    ot9.a(fileOutputStream, "BitmapUtil");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static void I(Bitmap bitmap, String str) throws Throwable {
        if (bitmap == null || TextUtils.isEmpty(str)) {
            hnp.b("BitmapUtil", "[saveBitmapToJpg] --> error, bitmap or localFilePath is null");
        } else {
            F(bitmap, Bitmap.CompressFormat.JPEG, str);
        }
    }

    public static void J(Bitmap bitmap, String str, int i) throws Throwable {
        if (bitmap == null || TextUtils.isEmpty(str)) {
            hnp.b("BitmapUtil", "[saveBitmapToJpg] --> error, bitmap or localFilePath is null");
        } else {
            G(bitmap, Bitmap.CompressFormat.JPEG, str, i);
        }
    }

    public static void K(Bitmap bitmap, String str) throws Throwable {
        F(bitmap, Bitmap.CompressFormat.PNG, str);
    }

    public static void L(Bitmap bitmap, String str) throws Throwable {
        K(r(bitmap), str);
    }

    public static void M(Bitmap bitmap, String str) throws Throwable {
        byte[] bArr;
        FileOutputStream fileOutputStream;
        if (bitmap == null || TextUtils.isEmpty(str)) {
            hnp.b("BitmapUtil", "[saveBitmapToBmp] --> error, bitmap or localFilePath is null");
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = height * width * 2;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists()) {
                    hnp.a("BitmapUtil", file.getAbsolutePath() + " mkdirs mkStatus = " + file.getParentFile().mkdirs() + " nfStatus = " + file.createNewFile());
                }
                bArr = new byte[i];
                int i2 = 0;
                for (int i3 = 0; i3 < height; i3++) {
                    for (int i4 = 0; i4 < width; i4++) {
                        int pixel = bitmap.getPixel(i4, i3);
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
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.flush();
            fileOutputStream.close();
            ot9.a(fileOutputStream, "BitmapUtil");
        } catch (Exception e2) {
            fileOutputStream2 = fileOutputStream;
            e = e2;
            hnp.b("BitmapUtil", "[saveBitmapToBmp] --> error=" + e.getMessage());
            ot9.a(fileOutputStream2, "BitmapUtil");
        } catch (Throwable th2) {
            fileOutputStream2 = fileOutputStream;
            th = th2;
            ot9.a(fileOutputStream2, "BitmapUtil");
            throw th;
        }
    }

    public static boolean N(Bitmap bitmap, String str, Bitmap.CompressFormat compressFormat, int i) {
        return O(bitmap, str, compressFormat, i, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00e9 A[Catch: all -> 0x002c, TryCatch #4 {all -> 0x002c, blocks: (B:12:0x0017, B:14:0x0022, B:16:0x0028, B:19:0x002f, B:21:0x0035, B:23:0x003b, B:24:0x004f, B:35:0x0087, B:37:0x008d, B:39:0x0093, B:42:0x00aa, B:56:0x00ca, B:60:0x00e9, B:62:0x00ef, B:58:0x00ce), top: B:82:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean O(Bitmap bitmap, String str, Bitmap.CompressFormat compressFormat, int i, boolean z) throws Throwable {
        boolean zCompress;
        FileOutputStream fileOutputStream;
        int iMax;
        boolean z2 = false;
        if (bitmap == null || TextUtils.isEmpty(str) || compressFormat == null) {
            hnp.b("BitmapUtil", "[savePackBitmapAsDisplayP3] invalid args");
            return false;
        }
        Bitmap bitmapR = R(bitmap);
        if (bitmapR == null) {
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            if (file.exists() && !file.delete()) {
                hnp.g("BitmapUtil", "[savePackBitmapAsDisplayP3] delete existing failed: " + str);
            }
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    iMax = Math.max(0, Math.min(100, i));
                } catch (IOException e) {
                    e = e;
                    fileOutputStream2 = fileOutputStream;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = fileOutputStream;
                }
            } catch (IOException e2) {
                e = e2;
            }
            if (z && compressFormat == Bitmap.CompressFormat.JPEG && p3e.c()) {
                zCompress = p3e.a(bitmapR, iMax, fileOutputStream);
                if (!zCompress) {
                    hnp.g("BitmapUtil", "[savePackBitmapAsDisplayP3] JPEG422 failed, fallback compress: " + str);
                    ot9.a(fileOutputStream, "BitmapUtil");
                    if (file.exists() && !file.delete()) {
                        hnp.g("BitmapUtil", "[savePackBitmapAsDisplayP3] delete after 422 fail: " + str);
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(file);
                    try {
                        zCompress = bitmapR.compress(compressFormat, iMax, fileOutputStream3);
                        fileOutputStream2 = fileOutputStream3;
                    } catch (IOException e3) {
                        fileOutputStream2 = fileOutputStream3;
                        e = e3;
                        hnp.b("BitmapUtil", "[savePackBitmapAsDisplayP3] IOException " + e.getMessage());
                        zCompress = false;
                        if (zCompress) {
                        }
                        ot9.a(fileOutputStream2, "BitmapUtil");
                        if (bitmapR != bitmap) {
                        }
                        return z2;
                    } catch (Throwable th2) {
                        fileOutputStream2 = fileOutputStream3;
                        th = th2;
                        ot9.a(fileOutputStream2, "BitmapUtil");
                        if (bitmapR != bitmap && !bitmapR.isRecycled()) {
                            bitmapR.recycle();
                        }
                        throw th;
                    }
                }
                fileOutputStream2.flush();
                if (zCompress && file.isFile()) {
                    if (file.length() > 0) {
                        z2 = true;
                    }
                }
                ot9.a(fileOutputStream2, "BitmapUtil");
                if (bitmapR != bitmap && !bitmapR.isRecycled()) {
                    bitmapR.recycle();
                }
                return z2;
            }
            zCompress = bitmapR.compress(compressFormat, iMax, fileOutputStream);
            fileOutputStream2 = fileOutputStream;
            fileOutputStream2.flush();
            if (zCompress) {
                if (file.length() > 0) {
                }
            }
            ot9.a(fileOutputStream2, "BitmapUtil");
            if (bitmapR != bitmap) {
                bitmapR.recycle();
            }
            return z2;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static Bitmap P(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArrJ = j(width, height, i);
        int i2 = iArrJ[0];
        return (i2 == width && iArrJ[1] == height) ? bitmap : Bitmap.createScaledBitmap(bitmap, i2, iArrJ[1], true);
    }

    public static Bitmap Q(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        int iRed = Color.red(i);
        int iGreen = Color.green(i);
        int iBlue = Color.blue(i);
        int iAlpha = Color.alpha(i);
        if (iAlpha == 255) {
            iAlpha = 128;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        int i2 = width * height;
        int[] iArr = new int[i2];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int i3 = 0;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = iArr[i4];
            int iRed2 = Color.red(i5);
            int iGreen2 = Color.green(i5);
            int iBlue2 = Color.blue(i5);
            int iAlpha2 = Color.alpha(i5);
            if (iAlpha2 == 0) {
                iArr[i4] = i3;
            } else {
                float f = (iRed2 + iGreen2) + iBlue2 <= 8 ? iAlpha2 / 255.0f : (1.0f - ((((iRed2 * 0.299f) + (iGreen2 * 0.587f)) + (iBlue2 * 0.114f)) / 255.0f)) * (iAlpha2 / 255.0f);
                if (f < 0.0f) {
                    f = 0.0f;
                }
                if (f > 1.0f) {
                    f = 1.0f;
                }
                float f2 = 1.0f - f;
                iArr[i4] = Color.argb((int) ((iAlpha * f2) + (f * 255.0f) + 0.5f), (int) ((iRed * f2) + 0.5f), (int) ((iGreen * f2) + 0.5f), (int) ((iBlue * f2) + 0.5f));
            }
            i4++;
            i3 = 0;
        }
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    public static Bitmap R(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        return colorSpace.equals(bitmap.getColorSpace()) ? bitmap : k(bitmap, colorSpace, bitmap.getWidth(), bitmap.getHeight());
    }

    public static Bitmap S(Bitmap bitmap, int i) {
        if (bitmap == null) {
            return null;
        }
        ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        ColorSpace colorSpace2 = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        ColorSpace colorSpace3 = bitmap.getColorSpace();
        Bitmap.Config config = bitmap.getConfig();
        boolean z = config == Bitmap.Config.ARGB_8888;
        if (colorSpace.equals(colorSpace3) || colorSpace3 == null) {
            return P(bitmap, i);
        }
        if (!colorSpace2.equals(colorSpace3) || !z) {
            if (colorSpace2.equals(colorSpace3)) {
                f2b.o("BitmapUtil", "toSrgb -> P3 with config=" + config + " -> convertViaCanvas (no raw copy)");
            }
            int[] iArrJ = j(bitmap.getWidth(), bitmap.getHeight(), i);
            return k(bitmap, colorSpace, iArrJ[0], iArrJ[1]);
        }
        f2b.o("BitmapUtil", "toSrgb -> src is DISPLAY_P3 -> copy raw bytes to srgb");
        Bitmap bitmapL = l(bitmap, colorSpace);
        if (bitmapL == null) {
            return P(bitmap, i);
        }
        Bitmap bitmapP = P(bitmapL, i);
        if (bitmapP != bitmapL && !bitmapL.isRecycled()) {
            bitmapL.recycle();
        }
        return bitmapP;
    }

    public static Bitmap T(View view) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public static Bitmap U(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public static Bitmap a(String str, int i, int i2) throws IOException {
        Bitmap bitmapH = h(str, 5120);
        if (bitmapH == null) {
            hnp.g("BitmapUtil", "[adjustBitmap] bitmap compress failed ");
            return null;
        }
        int iA = A(str);
        hnp.a("BitmapUtil", "[addImageToWatch] degree " + iA);
        return U(o(D(bitmapH, iA), i, i2), i, i2);
    }

    public static Bitmap b(Bitmap bitmap, int i, int i2) {
        if (bitmap == null || bitmap.isRecycled()) {
            hnp.b("BitmapUtils", "[mergeBitmap] --> error");
            return null;
        }
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        hnp.a("BitmapUtil", "[adjustedBitmap] width " + width + " height " + height);
        if (height == i && width == i2) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect rect = new Rect(0, 0, i, i2);
        Paint paint = new Paint();
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawRect(rect, paint);
        int i3 = (int) ((i / width) * height);
        Bitmap bitmapU = U(bitmap, i, i3);
        int i4 = (i2 - i3) / 2;
        hnp.a("BitmapUtil", "[adjustedBitmap] screenWidth " + i + " screenHeight " + i2 + " scaleHeight " + i3);
        canvas.drawBitmap(bitmapU, new Rect(0, 0, i, i3), new Rect(0, i4, i, i3 + i4), (Paint) null);
        return bitmapCreateBitmap;
    }

    public static Drawable c(Bitmap bitmap) {
        return new BitmapDrawable(jf8.a().getResources(), bitmap);
    }

    public static Bitmap d(Bitmap bitmap, int i) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    public static Bitmap e(Bitmap bitmap, String str) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    public static Drawable f(Context context, @DrawableRes int i, int i2) {
        Drawable drawableWrap = DrawableCompat.wrap(ContextCompat.getDrawable(context, i).mutate());
        DrawableCompat.setTintList(drawableWrap, ColorStateList.valueOf(i2));
        return drawableWrap;
    }

    public static Bitmap g(Bitmap bitmap) {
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

    public static Bitmap h(String str, int i) throws IOException {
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
                    f2b.o("BitmapUtil", "width: " + options.outWidth + "height: " + options.outHeight);
                    options.inSampleSize = i(options.outWidth, options.outHeight);
                    options.inJustDecodeBounds = false;
                    bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return bitmapDecodeFileDescriptor;
            } finally {
            }
        } catch (IOException e) {
            f2b.o("BitmapUtil", "[compress] FileNotFoundException " + e.getMessage());
            return null;
        }
    }

    public static int i(int i, int i2) {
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

    public static int[] j(int i, int i2, int i3) {
        if (i <= 0 || i2 <= 0 || i3 <= 0) {
            return new int[]{Math.max(1, i), Math.max(1, i2)};
        }
        int iMax = Math.max(i, i2);
        if (iMax <= i3) {
            return new int[]{i, i2};
        }
        float f = i3 / iMax;
        return new int[]{Math.max(1, Math.round(i * f)), Math.max(1, Math.round(i2 * f))};
    }

    public static Bitmap k(Bitmap bitmap, ColorSpace colorSpace, int i, int i2) {
        if (bitmap != null && i > 0 && i2 > 0) {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888, bitmap.hasAlpha(), colorSpace);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = new Paint(3);
                paint.setDither(true);
                canvas.drawBitmap(bitmap, (Rect) null, new Rect(0, 0, i, i2), paint);
                return bitmapCreateBitmap;
            } catch (Throwable th) {
                f2b.w("BitmapUtil", "convertViaCanvas failed, keep src", th);
            }
        }
        return bitmap;
    }

    public static Bitmap l(Bitmap bitmap, ColorSpace colorSpace) {
        if (bitmap == null) {
            return null;
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            f2b.v("BitmapUtil", "copyRawBytesWithColorSpace skip: config=" + bitmap.getConfig() + " != ARGB_8888");
            return null;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(1, bitmap.getWidth()), Math.max(1, bitmap.getHeight()), config2, bitmap.hasAlpha(), colorSpace);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byteBufferAllocate.rewind();
            bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferAllocate);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            f2b.w("BitmapUtil", "copyRawBytesWithColorSpace failed, fallback", th);
            return bitmap;
        }
    }

    public static ClipImageView.CropParams m(String str, int i, int i2) {
        float width;
        boolean z;
        int i3;
        if (u(str) == null) {
            hnp.g("BitmapUtil", "[createDefaultCropParams] error imgPath " + str);
            return null;
        }
        float f = i;
        float f2 = i2;
        int i4 = 0;
        if (r0.getWidth() / r0.getHeight() > f / f2) {
            width = r0.getHeight() / f2;
            z = true;
        } else {
            width = r0.getWidth() / f;
            z = false;
        }
        int iRound = Math.round(r0.getWidth() / width);
        int iRound2 = Math.round(r0.getHeight() / width);
        if (z) {
            i4 = (iRound - i) / 2;
            i3 = 0;
        } else {
            i3 = (iRound2 - i2) / 2;
        }
        ClipImageView.CropParams cropParams = new ClipImageView.CropParams();
        cropParams.previewWidth = iRound;
        cropParams.previewHeight = iRound2;
        cropParams.cropPreviewWidth = i;
        cropParams.cropPreviewHeight = i2;
        cropParams.cropLeft = i4;
        cropParams.cropTop = i3;
        return cropParams;
    }

    public static Bitmap n(Bitmap bitmap, int i, int i2) {
        return U(o(bitmap, i, i2), i, i2);
    }

    public static Bitmap o(Bitmap bitmap, int i, int i2) {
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

    public static Bitmap p(Drawable drawable) {
        return q(drawable, Bitmap.Config.ARGB_8888);
    }

    public static Bitmap q(Drawable drawable, Bitmap.Config config) {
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

    public static Bitmap r(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        if (bitmap.hasAlpha() && bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
            return bitmap;
        }
        boolean zHasAlpha = bitmap.hasAlpha();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        if (!zHasAlpha) {
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    public static Bitmap s(Uri uri) throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = jf8.a().getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    return null;
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return null;
            }
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                hnp.d("BitmapUtil", "width: " + options.outWidth + "height: " + options.outHeight);
                options.inSampleSize = i(options.outWidth, options.outHeight);
                options.inJustDecodeBounds = false;
                Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                parcelFileDescriptorOpenFileDescriptor.close();
                return bitmapDecodeFileDescriptor;
            } finally {
            }
        } catch (IOException e) {
            hnp.d("BitmapUtil", "[compress] FileNotFoundException " + e.getMessage());
            return null;
        }
    }

    public static Bitmap t(Uri uri) throws IOException {
        hnp.a("BitmapUtil", "[getBitmapFromUri]  uri " + uri);
        Bitmap bitmapS = s(uri);
        if (bitmapS != null) {
            return D(bitmapS, z(uri));
        }
        hnp.g("BitmapUtil", "[adjustFdDegreeAndSize] bitmap compress failed ");
        return null;
    }

    public static Bitmap u(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        hnp.d("BitmapUtil", "width: " + options.outWidth + "height: " + options.outHeight);
        options.inSampleSize = i(options.outWidth, options.outHeight);
        options.inJustDecodeBounds = false;
        int iY = y(str);
        hnp.a("BitmapUtil", "[generateMergeRoundImage] degree " + iY);
        return D(BitmapFactory.decodeFile(str, options), iY);
    }

    public static Bitmap v(Bitmap bitmap, Bitmap bitmap2) {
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

    public static Bitmap w(Context context, int i, int i2, int i3) throws Resources.NotFoundException {
        Drawable drawable = context.getResources().getDrawable(i);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static int x(FileDescriptor fileDescriptor) {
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

    public static int y(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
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

    public static int z(Uri uri) throws IOException {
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
                int iX = x(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                parcelFileDescriptorOpenFileDescriptor.close();
                return iX;
            } finally {
            }
        } catch (IOException e) {
            hnp.d("BitmapUtil", "[readDegreeFromUri] FileNotFoundException " + e.getMessage());
            return 0;
        }
    }
}
