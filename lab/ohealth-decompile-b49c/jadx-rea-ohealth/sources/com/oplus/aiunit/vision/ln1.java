package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import android.util.Size;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/* loaded from: classes8.dex */
public class ln1 {
    public static Bitmap b(String str) {
        Context contextA = jf8.a();
        if (contextA != null && !TextUtils.isEmpty(str)) {
            String strTrim = str.trim();
            if (TextUtils.isEmpty(strTrim)) {
                return null;
            }
            try {
                if (!strTrim.startsWith("content://") && !strTrim.startsWith("file://")) {
                    if (strTrim.startsWith("assets:/")) {
                        return c(contextA, strTrim.substring(8).replaceFirst("^/", ""));
                    }
                    Uri uri = Uri.parse(strTrim);
                    return !TextUtils.isEmpty(uri.getScheme()) ? e(contextA, uri) : d(strTrim);
                }
                return e(contextA, Uri.parse(strTrim));
            } catch (Exception e) {
                f2b.h("BitmapUtil", "decodeBitmapFromSource failed, source=" + strTrim, e);
            }
        }
        return null;
    }

    public static Bitmap c(Context context, String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        InputStream inputStreamOpen = context.getAssets().open(str);
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return bitmapDecodeStream;
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static Bitmap d(String str) {
        return BitmapFactory.decodeFile(str);
    }

    public static Bitmap e(Context context, Uri uri) throws IOException {
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        if (!i1f.c() && DBDataCollection.CONTENT.equals(scheme)) {
            if (TextUtils.isEmpty(uri.getAuthority())) {
                f2b.v("BitmapUtil", "decodeFromUri blocked: empty authority, uri=" + uri);
                return null;
            }
            if (context.checkUriPermission(uri, Process.myPid(), Process.myUid(), 1) != 0) {
                f2b.v("BitmapUtil", "decodeFromUri blocked: no read permission, uri=" + uri);
                return null;
            }
        }
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            return null;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
            inputStreamOpenInputStream.close();
            return bitmapDecodeStream;
        } catch (Throwable th) {
            try {
                inputStreamOpenInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static Bitmap f(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        return BitmapFactory.decodeFile(str, options);
    }

    public static Bitmap g(Uri uri) {
        ContentResolver contentResolver = jf8.a().getContentResolver();
        try {
            return contentResolver.loadThumbnail(uri, new Size(512, 512), null);
        } catch (Exception e) {
            f2b.g("BitmapUtil", e.getMessage());
            try {
                return ImageDecoder.decodeBitmap(ImageDecoder.createSource(contentResolver, uri), new ImageDecoder.OnHeaderDecodedListener() { // from class: com.oplus.aiunit.vision.hn1
                    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                        imageDecoder.setTargetSize(512, 512);
                    }
                });
            } catch (Exception e2) {
                f2b.g("BitmapUtil", e2.getMessage());
                return null;
            }
        }
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public static Bitmap h(int i, int i2) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(jf8.a().getResources(), i);
        if (bitmapDecodeResource != null) {
            return bitmapDecodeResource;
        }
        Drawable drawable = jf8.a().getDrawable(i);
        Objects.requireNonNull(drawable);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = i2;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicHeight > 0) {
            i2 = intrinsicHeight;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }
}
