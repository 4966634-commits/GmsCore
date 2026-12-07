package com.google.android.gms.internal.wearable_oem;

import java.io.File;

/* loaded from: classes3.dex */
public interface zzi {
    static String zzb(File file, String str, zzl zzlVar) {
        return new File(file, str).getPath();
    }

    default String zza(File file, String str) {
        return zzb(file, str, zzl.zza);
    }
}
