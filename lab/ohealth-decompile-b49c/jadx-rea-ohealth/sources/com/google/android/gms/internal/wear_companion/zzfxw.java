package com.google.android.gms.internal.wear_companion;

import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.wearable.DataMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfxw {
    public static final zzfxw zza = new zzfxw();

    private zzfxw() {
    }

    public final Intent zza(zzagc data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intent intent = new Intent();
        if (data.zzd()) {
            intent.setAction(data.zze());
        }
        if (data.zzf()) {
            intent.setData(Uri.parse(data.zzg()));
        }
        if (data.zzh()) {
            intent.setPackage(data.zzi());
        }
        if (data.zzj()) {
            intent.setType(data.zzk());
        }
        if (data.zzm()) {
            intent.putExtras(DataMap.fromByteArray(data.zzn().zza()).toBundle());
        }
        String[] stringArray = DataMap.fromByteArray(data.zza()).getStringArray("categories");
        if (stringArray != null) {
            for (String str : stringArray) {
                intent.addCategory(str);
            }
        }
        return intent;
    }
}
