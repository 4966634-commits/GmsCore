package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.WorkerThread;
import com.google.android.gms.wearable.Asset;

/* loaded from: classes3.dex */
public interface zzete {
    Asset zza(Bitmap bitmap, zzetf zzetfVar);

    @WorkerThread
    Bitmap zzb(Bitmap bitmap, zzetf zzetfVar);

    @WorkerThread
    Bitmap zzc(Drawable drawable, zzetf zzetfVar);

    @WorkerThread
    Bitmap zzd(Uri uri, zzetf zzetfVar);

    @WorkerThread
    byte[] zze(Uri uri);

    boolean zzf(String str);
}
