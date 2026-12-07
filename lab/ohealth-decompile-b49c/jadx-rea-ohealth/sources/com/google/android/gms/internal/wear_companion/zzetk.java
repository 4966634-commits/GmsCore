package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.util.Size;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.media3.common.MimeTypes;
import com.google.android.gms.wearable.Asset;
import com.oplus.aiunit.vision.y6a;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzetk implements zzete {
    public static final zzeti zza = new zzeti(null);
    private static final Set zze = SetsKt.setOf((Object[]) new String[]{"image/gif", MimeTypes.IMAGE_WEBP});
    private final Context zzb;
    private final zzdsj zzc;
    private final String zzd;

    public zzetk(Context context, zzdsj config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.zzb = context;
        this.zzc = config;
        String strZzb = zzbne.zzb("NotifImageProcessor");
        zzbni.zzb(strZzb);
        this.zzd = strZzb;
    }

    public static /* synthetic */ void zzg(zzetk zzetkVar, int i, ImageDecoder decoder, ImageDecoder.ImageInfo info, ImageDecoder.Source source) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(source, "<unused var>");
        Size originalSize = info.getSize();
        Intrinsics.checkNotNullExpressionValue(originalSize, "getSize(...)");
        Intrinsics.checkNotNullParameter(originalSize, "originalSize");
        int iMax = Math.max(originalSize.getWidth(), originalSize.getHeight());
        if (iMax > i) {
            double dZzj = zzetkVar.zzj(iMax / i);
            originalSize = new Size((int) (originalSize.getWidth() / dZzj), (int) (originalSize.getHeight() / dZzj));
        }
        decoder.setTargetSize(originalSize.getWidth(), originalSize.getHeight());
    }

    private final Bitmap zzh(Uri uri, @Px int i) throws IOException {
        BitmapFactory.Options options;
        int i2;
        int i3;
        try {
            Context context = this.zzb;
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                options = null;
            } else {
                options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                inputStreamOpenInputStream.close();
            }
            if (options != null && (i2 = options.outWidth) != -1 && (i3 = options.outHeight) != -1) {
                int iMax = Math.max(i2, i3);
                double d = iMax > i ? iMax / i : 1.0d;
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = zzj(d);
                InputStream inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream2 != null) {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options2);
                    inputStreamOpenInputStream2.close();
                    return bitmapDecodeStream;
                }
            }
        } catch (Exception e) {
            String str = this.zzd;
            if (Log.isLoggable(str, 5)) {
                new StringBuilder(String.valueOf(uri).length() + 29);
                Objects.toString(uri);
                Iterator<String> it = StringsKt.chunked("Unable to load image at uri: ".concat(String.valueOf(uri)), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next(), e);
                }
            }
        }
        return null;
    }

    @RequiresApi(28)
    private final Bitmap zzi(Uri uri, @Px final int i) {
        try {
            ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(this.zzb.getContentResolver(), uri);
            Intrinsics.checkNotNullExpressionValue(sourceCreateSource, "createSource(...)");
            return ImageDecoder.decodeBitmap(sourceCreateSource, new ImageDecoder.OnHeaderDecodedListener() { // from class: com.google.android.gms.internal.wear_companion.zzetj
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final /* synthetic */ void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    zzetk.zzg(this.zza, i, imageDecoder, imageInfo, source);
                }
            });
        } catch (Exception e) {
            String str = this.zzd;
            if (!Log.isLoggable(str, 5)) {
                return null;
            }
            new StringBuilder(String.valueOf(uri).length() + 29);
            Objects.toString(uri);
            Iterator<String> it = StringsKt.chunked("Unable to load image at uri: ".concat(String.valueOf(uri)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next(), e);
            }
            return null;
        }
    }

    private final int zzj(double d) {
        int iHighestOneBit = Integer.highestOneBit((int) Math.floor(d));
        if (iHighestOneBit == 0) {
            return 1;
        }
        return iHighestOneBit;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzete
    public final Asset zza(Bitmap bitmap, zzetf imageType) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        if (!this.zzc.getZzb() || !imageType.zzb()) {
            String str = this.zzd;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Compression using WEBP_LOSSLESS", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            return zzche.zza.zzc(bitmap, 100);
        }
        int iZza = imageType.zza();
        String str2 = this.zzd;
        if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
            String strName = imageType.name();
            StringBuilder sb = new StringBuilder(String.valueOf(iZza).length() + 36 + String.valueOf(strName).length());
            sb.append("Compression ratio of ");
            sb.append(iZza);
            sb.append(" based on type ");
            sb.append(strName);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
        return zzche.zza.zzc(bitmap, iZza);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzete
    public final Bitmap zzb(Bitmap bitmap, zzetf imageType) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        int iZzc = this.zzc.getZzb() ? imageType.zzc() : y6a.PRIORITY_HIGH_20;
        String str = this.zzd;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(iZzc).length() + 19);
            sb.append("Resizing bitmap to ");
            sb.append(iZzc);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        return zzche.zza.zza(bitmap, iZzc, true);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzete
    public final Bitmap zzc(Drawable drawable, zzetf imageType) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        int iZzc = this.zzc.getZzb() ? imageType.zzc() : y6a.PRIORITY_HIGH_20;
        String str = this.zzd;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(iZzc).length() + 21);
            sb.append("Resizing drawable to ");
            sb.append(iZzc);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        return zzche.zza.zzb(drawable, iZzc);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzete
    public final Bitmap zzd(Uri uri, zzetf imageType) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageType, "imageType");
        int iZzc = this.zzc.getZzb() ? imageType.zzc() : y6a.PRIORITY_HIGH_20;
        String str = this.zzd;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(iZzc).length() + 16);
            sb.append("Resizing uri to ");
            sb.append(iZzc);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        return zzi(uri, iZzc);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzete
    public final byte[] zze(Uri uri) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            InputStream inputStreamOpenInputStream = this.zzb.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
                byte[] bArr = new byte[8192];
                do {
                    int i = inputStreamOpenInputStream.read(bArr);
                    if (i < 0) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } while (byteArrayOutputStream.size() <= 5000000);
                String str = this.zzd;
                if (Log.isLoggable(str, 6)) {
                    StringBuilder sb = new StringBuilder(String.valueOf(uri).length() + 55);
                    sb.append("Image at uri is too large: ");
                    sb.append(uri);
                    sb.append(". Max size is 5000000 bytes.");
                    Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str, it.next());
                    }
                }
                CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                return null;
            } finally {
            }
        } catch (Exception e) {
            String str2 = this.zzd;
            if (Log.isLoggable(str2, 6)) {
                new StringBuilder(String.valueOf(uri).length() + 29);
                Objects.toString(uri);
                Iterator<String> it2 = StringsKt.chunked("Unable to load image at uri: ".concat(String.valueOf(uri)), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next(), e);
                }
            }
            return null;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzete
    public final boolean zzf(String str) {
        return CollectionsKt.contains(zze, str);
    }
}
