package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.yalantis.ucrop.util.BitmapLoadUtils;
import java.io.IOException;

/* loaded from: classes2.dex */
public class m30 {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0037 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap a(String str, int i) throws IOException {
        Exception exc;
        Uri uri;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        try {
            uri = Uri.parse(str);
        } catch (Exception e) {
            exc = e;
            uri = null;
        }
        try {
            parcelFileDescriptorOpenFileDescriptor = jf8.a().getContentResolver().openFileDescriptor(Uri.parse(str), "r");
        } catch (Exception e2) {
            exc = e2;
            hnp.g("AlbumImageUtil", "[adjustFdBestPosToBitmap] Exception " + exc);
            parcelFileDescriptorOpenFileDescriptor = null;
            if (parcelFileDescriptorOpenFileDescriptor != null) {
            }
        }
        if (parcelFileDescriptorOpenFileDescriptor != null) {
            return null;
        }
        int iExifToDegrees = BitmapLoadUtils.exifToDegrees(BitmapLoadUtils.getExifOrientation(jf8.a(), uri));
        boolean z = iExifToDegrees == 90 || iExifToDegrees == 270;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
        int iB = b(z ? options.outHeight : options.outWidth, i);
        options.inJustDecodeBounds = false;
        options.inSampleSize = iB;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
        if (bitmapDecodeFileDescriptor == null) {
            bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
        }
        Bitmap bitmap = bitmapDecodeFileDescriptor;
        if (iExifToDegrees != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(iExifToDegrees);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
            if (bitmapCreateBitmap != bitmap && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            bitmap = bitmapCreateBitmap;
        }
        try {
            parcelFileDescriptorOpenFileDescriptor.close();
        } catch (Exception unused) {
        }
        return bitmap;
    }

    public static int b(int i, int i2) {
        int i3 = 1;
        for (int i4 = i / 2; i4 > i2; i4 /= 2) {
            i3 *= 2;
        }
        return i3;
    }
}
