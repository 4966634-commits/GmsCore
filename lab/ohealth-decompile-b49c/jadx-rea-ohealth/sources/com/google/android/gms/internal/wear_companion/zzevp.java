package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import com.google.android.libraries.wear.companion.notification.parser.BigPictureImage;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzevp implements zzeoi {
    private static final zzevo zza = new zzevo(null);
    private static final String zzc;
    private final zzete zzb;

    static {
        String strZzb = zzbne.zzb("BigPictureImgExtractor");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzevp(zzete notificationImageProcessor) {
        Intrinsics.checkNotNullParameter(notificationImageProcessor, "notificationImageProcessor");
        this.zzb = notificationImageProcessor;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a7  */
    @RequiresApi(31)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final BigPictureImage zzc(Bundle bundle, Context context) {
        Bitmap bitmapZzc;
        BigPictureImage.BytesImage bytesImage;
        Icon iconZzb = zza.zzb(bundle);
        if (iconZzb == null) {
            return null;
        }
        String str = zzc;
        if (Log.isLoggable(str, 3)) {
            int type = iconZzb.getType();
            StringBuilder sb = new StringBuilder(String.valueOf(type).length() + 46);
            sb.append("Extracting BigPicture Image from Icon of type ");
            sb.append(type);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Intrinsics.checkNotNullParameter(iconZzb, "<this>");
        if (iconZzb.getType() == 6) {
            zzete zzeteVar = this.zzb;
            Uri uri = iconZzb.getUri();
            Intrinsics.checkNotNullExpressionValue(uri, "getUri(...)");
            Bitmap bitmapZzd = zzeteVar.zzd(uri, zzetf.zzd);
            if (bitmapZzd != null) {
                return new BigPictureImage.BitmapImage(bitmapZzd);
            }
            return null;
        }
        Intrinsics.checkNotNullParameter(iconZzb, "<this>");
        if (iconZzb.getType() != 4) {
            Drawable drawableLoadDrawable = iconZzb.loadDrawable(context);
            if (drawableLoadDrawable == null || (bitmapZzc = this.zzb.zzc(drawableLoadDrawable, zzetf.zzd)) == null) {
                return null;
            }
            return new BigPictureImage.BitmapImage(bitmapZzc);
        }
        String type2 = context.getContentResolver().getType(iconZzb.getUri());
        zzete zzeteVar2 = this.zzb;
        if (zzeteVar2.zzf(type2)) {
            Uri uri2 = iconZzb.getUri();
            Intrinsics.checkNotNullExpressionValue(uri2, "getUri(...)");
            byte[] bArrZze = zzeteVar2.zze(uri2);
            bytesImage = bArrZze != null ? new BigPictureImage.BytesImage(bArrZze) : null;
        }
        if (bytesImage != null) {
            return bytesImage;
        }
        Uri uri3 = iconZzb.getUri();
        Intrinsics.checkNotNullExpressionValue(uri3, "getUri(...)");
        Bitmap bitmapZzd2 = zzeteVar2.zzd(uri3, zzetf.zzd);
        if (bitmapZzd2 != null) {
            return new BigPictureImage.BitmapImage(bitmapZzd2);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeoi
    @WorkerThread
    public final BigPictureImage zza(Bundle extras, Context context) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(context, "context");
        Bitmap bitmapZza = zza.zza(extras);
        if (bitmapZza != null) {
            return new BigPictureImage.BitmapImage(this.zzb.zzb(bitmapZza, zzetf.zzd));
        }
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        return zzc(extras, context);
    }
}
