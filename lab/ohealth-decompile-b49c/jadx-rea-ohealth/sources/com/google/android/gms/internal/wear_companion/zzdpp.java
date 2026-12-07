package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.util.Log;
import com.google.android.libraries.barhopper.Barcode;
import com.google.android.libraries.barhopper.Barhopper;
import com.google.android.libraries.barhopper.companion.RecognitionOptions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdpp {
    private final RecognitionOptions zza;
    private final String[] zzb;

    public zzdpp() {
        RecognitionOptions recognitionOptions = new RecognitionOptions();
        recognitionOptions.a(256);
        this.zza = recognitionOptions;
        this.zzb = zzbni.zza(zzdgx.zzd(), "[BarhopperWapper]");
    }

    public final Barcode[] zza(int i, int i2, byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String[] strArr = this.zzb;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("recognize ByteArray", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return Barhopper.a(i, i2, data, this.zza);
    }

    public final Barcode[] zzb(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String[] strArr = this.zzb;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("recognize Bitmap", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return Barhopper.b(bitmap, this.zza);
    }
}
