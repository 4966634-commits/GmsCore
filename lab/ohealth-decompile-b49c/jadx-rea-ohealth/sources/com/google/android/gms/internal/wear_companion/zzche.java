package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Build;
import android.system.ErrnoException;
import android.util.Log;
import androidx.annotation.WorkerThread;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.wearable.Asset;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import com.google.common.base.Optional;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
public final class zzche {
    public static final zzche zza = new zzche();
    private static final String zzb;

    static {
        String strZzb = zzbne.zzb("WearBitmaps");
        zzbni.zzb(strZzb);
        zzb = strZzb;
    }

    private zzche() {
    }

    public static /* synthetic */ String zzi(zzche zzcheVar, Bitmap bitmap, int i, String str, int i2, Object obj) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Intrinsics.checkNotNullParameter(MessageDigestAlgorithms.SHA_1, "algorithm");
        zzjhx zzjhxVarZze = zzcheVar.zze(bitmap, 100);
        Intrinsics.checkNotNullParameter(zzjhxVarZze, "<this>");
        Intrinsics.checkNotNullParameter(MessageDigestAlgorithms.SHA_1, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_1);
        messageDigest.update(zzjhxVarZze.zzj());
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return zzcheVar.zzn(bArrDigest);
    }

    @WorkerThread
    private final void zzm(Bitmap bitmap, OutputStream outputStream, int i) {
        if (!bitmap.compress(Build.VERSION.SDK_INT >= 30 ? i == 100 ? Bitmap.CompressFormat.WEBP_LOSSLESS : Bitmap.CompressFormat.WEBP_LOSSY : Bitmap.CompressFormat.WEBP, i, outputStream)) {
            String str = zzb;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("failed to compress bitmap", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = zzb;
        if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
            String strValueOf = outputStream instanceof ByteArrayOutputStream ? String.valueOf(((ByteArrayOutputStream) outputStream).size()) : outputStream instanceof zzjhv ? String.valueOf(((zzjhv) outputStream).zzb()) : "unknown";
            int byteCount = bitmap.getByteCount();
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 40 + String.valueOf(byteCount).length() + 4 + String.valueOf(strValueOf).length());
            sb.append("Compressed bitmap using quality ");
            sb.append(i);
            sb.append(". Size: ");
            sb.append(byteCount);
            sb.append(" -> ");
            sb.append(strValueOf);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
    }

    private final String zzn(byte[] bArr) {
        return ArraysKt.joinToString$default(bArr, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) zzchc.zza, 30, (Object) null);
    }

    private final BitmapFactory.Options zzo(InputStream inputStream) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            BitmapFactory.decodeStream(inputStream, null, options);
            return options;
        } catch (FileNotFoundException e) {
            String str = zzb;
            if (Log.isLoggable(str, 6)) {
                new StringBuilder(e.toString().length() + 16);
                e.toString();
                Iterator<String> it = StringsKt.chunked("File not found: ".concat(e.toString()), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
            return null;
        } catch (Exception e2) {
            String str2 = zzb;
            if (Log.isLoggable(str2, 6)) {
                new StringBuilder(e2.toString().length() + 50);
                e2.toString();
                Iterator<String> it2 = StringsKt.chunked("Something went wrong processing photo picker URI. ".concat(e2.toString()), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next());
                }
            }
            return null;
        }
    }

    private final Integer zzp(InputStream inputStream) {
        try {
            int attributeInt = new ExifInterface(inputStream).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
            int i = 0;
            if (attributeInt != 0 && attributeInt != 1) {
                if (attributeInt == 3) {
                    i = 180;
                } else if (attributeInt == 6) {
                    i = 90;
                } else if (attributeInt == 8) {
                    i = 270;
                }
            }
            return Integer.valueOf(i);
        } catch (FileNotFoundException e) {
            String str = zzb;
            if (!Log.isLoggable(str, 6)) {
                return null;
            }
            new StringBuilder(e.toString().length() + 16);
            e.toString();
            Iterator<String> it = StringsKt.chunked("File not found: ".concat(e.toString()), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next());
            }
            return null;
        } catch (Exception e2) {
            String str2 = zzb;
            if (!Log.isLoggable(str2, 6)) {
                return null;
            }
            new StringBuilder(e2.toString().length() + 50);
            e2.toString();
            Iterator<String> it2 = StringsKt.chunked("Something went wrong processing photo picker URI. ".concat(e2.toString()), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.e(str2, it2.next());
            }
            return null;
        }
    }

    @WorkerThread
    public final Bitmap zza(Bitmap bitmap, int i, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float f = i;
        float fMin = Math.min(f / width, f / height);
        return fMin < 1.0f ? Bitmap.createScaledBitmap(bitmap, Math.max(1, MathKt.roundToInt(width * fMin)), Math.max(1, MathKt.roundToInt(fMin * height)), z) : bitmap;
    }

    @WorkerThread
    public final Bitmap zzb(Drawable drawable, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = i;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicHeight <= 0) {
            intrinsicHeight = i;
        }
        if (intrinsicWidth > i || intrinsicHeight > i) {
            float f = i;
            if (intrinsicWidth > intrinsicHeight) {
                i2 = (int) (intrinsicHeight * (f / intrinsicWidth));
            } else {
                i = (int) (intrinsicWidth * (f / intrinsicHeight));
                i2 = i;
            }
        } else {
            i = intrinsicWidth;
            i2 = intrinsicHeight;
        }
        if (i > 0 && i2 > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
            try {
                drawable.draw(canvas);
                return bitmapCreateBitmap;
            } catch (NullPointerException e) {
                String str = zzb;
                if (Log.isLoggable(str, 4)) {
                    Iterator<String> it = StringsKt.chunked("Failed to draw to bitmap", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str, it.next(), e);
                    }
                }
            }
        }
        return null;
    }

    @WorkerThread
    public final Asset zzc(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Asset assetCreateFromBytes = Asset.createFromBytes(zzd(bitmap, i));
        Intrinsics.checkNotNullExpressionValue(assetCreateFromBytes, "createFromBytes(...)");
        return assetCreateFromBytes;
    }

    @WorkerThread
    public final byte[] zzd(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        zza.zzm(bitmap, byteArrayOutputStream, i);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    @WorkerThread
    public final zzjhx zze(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        zzjhv zzjhvVarZzt = zzjhx.zzt();
        zzche zzcheVar = zza;
        Intrinsics.checkNotNull(zzjhvVarZzt);
        zzcheVar.zzm(bitmap, zzjhvVarZzt, i);
        zzjhx zzjhxVarZza = zzjhvVarZzt.zza();
        Intrinsics.checkNotNullExpressionValue(zzjhxVarZza, "toByteString(...)");
        return zzjhxVarZza;
    }

    @WorkerThread
    public final Bitmap zzf(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        String str = zzb;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("toCircularBitmap", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        int width = bitmap.getWidth() / 2;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawARGB(0, 0, 0, 0);
        float f = width;
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        bitmap.recycle();
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Returning circular bitmap", 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str, it2.next());
            }
        }
        return bitmapCreateBitmap;
    }

    @WorkerThread
    public final Drawable zzg(byte[] bArr, Resources resources) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new BitmapDrawable(resources, BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
    }

    @WorkerThread
    public final Bitmap zzh(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        int iCoerceAtMost = RangesKt.coerceAtMost(bitmap.getWidth(), bitmap.getHeight());
        Bitmap bitmapExtractThumbnail = ThumbnailUtils.extractThumbnail(bitmap, iCoerceAtMost, iCoerceAtMost, 2);
        Intrinsics.checkNotNullExpressionValue(bitmapExtractThumbnail, "extractThumbnail(...)");
        return bitmapExtractThumbnail;
    }

    @WorkerThread
    public final String zzj(byte[] bArr, String str) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(MessageDigestAlgorithms.SHA_1, "algorithm");
        byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_1).digest(bArr);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return zzn(bArrDigest);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzk(RecyclableDrawable recyclableDrawable, int i, Continuation continuation) {
        zzchd zzchdVar;
        if (continuation instanceof zzchd) {
            zzchdVar = (zzchd) continuation;
            int i2 = zzchdVar.zzd;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzchdVar.zzd = i2 - Integer.MIN_VALUE;
            } else {
                zzchdVar = new zzchd(this, continuation);
            }
        }
        Object objAwait = zzchdVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzchdVar.zzd;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objAwait);
            SingleValueStream<Optional<Drawable>> singleValueStream = recyclableDrawable.get();
            zzchdVar.zza = i;
            zzchdVar.zzd = 1;
            objAwait = singleValueStream.await(zzchdVar);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = zzchdVar.zza;
            ResultKt.throwOnFailure(objAwait);
        }
        Drawable drawable = (Drawable) ((Optional) objAwait).orNull();
        if (drawable != null) {
            return zzd(DrawableKt.toBitmap$default(drawable, 0, 0, null, 7, null), i);
        }
        throw new IllegalStateException("Drawable in RecyclableDrawable is null");
    }

    @WorkerThread
    public final Bitmap zzl(Uri uri, Context context, int i) throws IOException, ErrnoException {
        int i2;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        int i3 = zzbhs.zza;
        InputStream inputStreamZza = zzbhs.zza(context, uri, zzbhr.zza);
        Bitmap bitmapCreateBitmap = null;
        if (inputStreamZza == null) {
            return null;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStreamZza);
        try {
            try {
                bufferedInputStream.mark(16777216);
                BitmapFactory.Options optionsZzo = zzo(bufferedInputStream);
                if (optionsZzo == null) {
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e) {
                        String str = zzb;
                        if (Log.isLoggable(str, 5)) {
                            Iterator<String> it = StringsKt.chunked("Exception closing InputStream.", 4064 - str.length()).iterator();
                            while (it.hasNext()) {
                                Log.w(str, it.next(), e);
                            }
                        }
                    }
                    return null;
                }
                bufferedInputStream.reset();
                int i4 = optionsZzo.outWidth;
                if (i4 != -1 && (i2 = optionsZzo.outHeight) != -1) {
                    int iMax = Math.max(i4, i2);
                    double d = iMax > i ? iMax / i : 1.0d;
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    int iHighestOneBit = Integer.highestOneBit((int) Math.floor(d));
                    if (iHighestOneBit == 0) {
                        iHighestOneBit = 1;
                    }
                    options.inSampleSize = iHighestOneBit;
                    options.inMutable = true;
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(bufferedInputStream, null, options);
                    bufferedInputStream.reset();
                    Integer numZzp = zzp(bufferedInputStream);
                    if (bitmapDecodeStream != null) {
                        if (numZzp == null || numZzp.intValue() != 0) {
                            if (numZzp != null) {
                                Matrix matrix = new Matrix();
                                matrix.postRotate(numZzp.intValue());
                                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix, true);
                            }
                        }
                        bitmapCreateBitmap = bitmapDecodeStream;
                    }
                    try {
                        bufferedInputStream.close();
                        return bitmapCreateBitmap;
                    } catch (Exception e2) {
                        String str2 = zzb;
                        if (Log.isLoggable(str2, 5)) {
                            Iterator<String> it2 = StringsKt.chunked("Exception closing InputStream.", 4064 - str2.length()).iterator();
                            while (it2.hasNext()) {
                                Log.w(str2, it2.next(), e2);
                            }
                        }
                        return bitmapCreateBitmap;
                    }
                }
                try {
                    bufferedInputStream.close();
                } catch (Exception e3) {
                    String str3 = zzb;
                    if (Log.isLoggable(str3, 5)) {
                        Iterator<String> it3 = StringsKt.chunked("Exception closing InputStream.", 4064 - str3.length()).iterator();
                        while (it3.hasNext()) {
                            Log.w(str3, it3.next(), e3);
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                    throw th;
                } catch (Exception e4) {
                    String str4 = zzb;
                    if (!Log.isLoggable(str4, 5)) {
                        throw th;
                    }
                    Iterator<String> it4 = StringsKt.chunked("Exception closing InputStream.", 4064 - str4.length()).iterator();
                    while (it4.hasNext()) {
                        Log.w(str4, it4.next(), e4);
                    }
                    throw th;
                }
            }
        } catch (Exception e5) {
            String str5 = zzb;
            if (Log.isLoggable(str5, 5)) {
                StringBuilder sb = new StringBuilder(String.valueOf(uri).length() + 29);
                sb.append("Unable to load image at uri: ");
                sb.append(uri);
                Iterator<String> it5 = StringsKt.chunked(sb.toString(), 4064 - str5.length()).iterator();
                while (it5.hasNext()) {
                    Log.w(str5, it5.next(), e5);
                }
            }
            try {
                bufferedInputStream.close();
            } catch (Exception e6) {
                String str6 = zzb;
                if (Log.isLoggable(str6, 5)) {
                    Iterator<String> it6 = StringsKt.chunked("Exception closing InputStream.", 4064 - str6.length()).iterator();
                    while (it6.hasNext()) {
                        Log.w(str6, it6.next(), e6);
                    }
                }
            }
            return null;
        }
    }
}
