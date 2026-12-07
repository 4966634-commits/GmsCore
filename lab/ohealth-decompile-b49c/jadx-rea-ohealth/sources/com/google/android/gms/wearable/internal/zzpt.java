package com.google.android.gms.wearable.internal;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
final class zzpt implements Callable {
    final /* synthetic */ ParcelFileDescriptor zza;
    final /* synthetic */ byte[] zzb;

    public zzpt(zzpx zzpxVar, ParcelFileDescriptor parcelFileDescriptor, byte[] bArr) {
        this.zza = parcelFileDescriptor;
        this.zzb = bArr;
        Objects.requireNonNull(zzpxVar);
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        if (Log.isLoggable("WearableClient", 3)) {
            Log.d("WearableClient", "processAssets: writing data to FD : ".concat(String.valueOf(this.zza)));
        }
        ParcelFileDescriptor parcelFileDescriptor = this.zza;
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(parcelFileDescriptor);
        try {
            try {
                autoCloseOutputStream.write(this.zzb);
                autoCloseOutputStream.flush();
                if (Log.isLoggable("WearableClient", 3)) {
                    String strValueOf = String.valueOf(parcelFileDescriptor);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 27);
                    sb.append("processAssets: wrote data: ");
                    sb.append(strValueOf);
                    Log.d("WearableClient", sb.toString());
                }
                Boolean bool = Boolean.TRUE;
                try {
                    if (Log.isLoggable("WearableClient", 3)) {
                        String strValueOf2 = String.valueOf(this.zza);
                        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 24);
                        sb2.append("processAssets: closing: ");
                        sb2.append(strValueOf2);
                        Log.d("WearableClient", sb2.toString());
                    }
                    autoCloseOutputStream.close();
                    return bool;
                } catch (IOException unused) {
                    return bool;
                }
            } catch (Throwable th) {
                try {
                    if (Log.isLoggable("WearableClient", 3)) {
                        String strValueOf3 = String.valueOf(this.zza);
                        StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 24);
                        sb3.append("processAssets: closing: ");
                        sb3.append(strValueOf3);
                        Log.d("WearableClient", sb3.toString());
                    }
                    autoCloseOutputStream.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (IOException unused3) {
            String strValueOf4 = String.valueOf(this.zza);
            StringBuilder sb4 = new StringBuilder(strValueOf4.length() + 36);
            sb4.append("processAssets: writing data failed: ");
            sb4.append(strValueOf4);
            Log.w("WearableClient", sb4.toString());
            try {
                if (Log.isLoggable("WearableClient", 3)) {
                    String strValueOf5 = String.valueOf(this.zza);
                    StringBuilder sb5 = new StringBuilder(strValueOf5.length() + 24);
                    sb5.append("processAssets: closing: ");
                    sb5.append(strValueOf5);
                    Log.d("WearableClient", sb5.toString());
                }
                autoCloseOutputStream.close();
            } catch (IOException unused4) {
            }
            return Boolean.FALSE;
        }
    }
}
