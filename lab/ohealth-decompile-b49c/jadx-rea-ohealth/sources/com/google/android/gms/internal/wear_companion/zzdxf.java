package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.util.Log;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@SuppressLint({"WrongConstant"})
/* loaded from: classes3.dex */
public final class zzdxf {
    public static final zzdxf zza = new zzdxf();
    private static final String[] zzb = {"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
    private static final String[] zzc = {"android.media.metadata.ART", "android.media.metadata.ALBUM_ART", "android.media.metadata.DISPLAY_ICON"};
    private static final String zzd;

    static {
        String strZzb = zzbne.zzb("MediaMetadataExt");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    private zzdxf() {
    }

    public final Bitmap zza(MediaMetadata mediaMetadata) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(mediaMetadata, "<this>");
        String[] strArr = zzc;
        int i = 0;
        while (true) {
            if (i >= 3) {
                return null;
            }
            try {
                bitmap = mediaMetadata.getBitmap(strArr[i]);
            } catch (OutOfMemoryError e) {
                String str = zzd;
                if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                    Iterator<String> it = StringsKt.chunked("Album art too big", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(str, it.next(), e);
                    }
                }
            }
            if (bitmap != null) {
                return bitmap;
            }
            i++;
        }
    }

    public final zzdxe zzb(MediaMetadata mediaMetadata) {
        CharSequence text;
        Intrinsics.checkNotNullParameter(mediaMetadata, "<this>");
        CharSequence text2 = mediaMetadata.getText("android.media.metadata.DISPLAY_TITLE");
        int i = 0;
        if (text2 != null && text2.length() != 0) {
            CharSequence text3 = mediaMetadata.getText("android.media.metadata.DISPLAY_SUBTITLE");
            return new zzdxe(text2.toString(), text3 != null ? text3.toString() : null);
        }
        CharSequence charSequence = null;
        while (true) {
            if (i >= 7) {
                text = null;
                break;
            }
            int i2 = i + 1;
            text = mediaMetadata.getText(zzb[i]);
            if (text != null && text.length() != 0) {
                if (charSequence != null) {
                    break;
                }
                charSequence = text;
            }
            i = i2;
        }
        return new zzdxe(charSequence != null ? charSequence.toString() : null, text != null ? text.toString() : null);
    }
}
