package com.google.android.gms.wearable.internal;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzpu implements Runnable {
    final /* synthetic */ Uri zza;
    final /* synthetic */ ea1 zzb;
    final /* synthetic */ boolean zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzpx zze;

    public zzpu(zzpx zzpxVar, Uri uri, ea1 ea1Var, boolean z, String str) {
        this.zza = uri;
        this.zzb = ea1Var;
        this.zzc = z;
        this.zzd = str;
        Objects.requireNonNull(zzpxVar);
        this.zze = zzpxVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        if (Log.isLoggable("WearableClient", 2)) {
            Log.v("WearableClient", "Executing receiveFileFromChannelTask");
        }
        Uri uri = this.zza;
        if (!Objects.equals(uri.getScheme(), "file")) {
            Log.w("WearableClient", "Channel.receiveFile used with non-file URI");
            this.zzb.setFailedResult(new Status(10, "Channel.receiveFile used with non-file URI"));
            return;
        }
        com.google.android.gms.internal.wearable_oem.zzh.zza();
        String path = uri.getPath();
        com.google.android.gms.internal.wearable_oem.zzl zzlVar = com.google.android.gms.internal.wearable_oem.zzl.zza;
        File file = new File(path);
        try {
            ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, (true != this.zzc ? 0 : 33554432) | 671088640);
            try {
                try {
                    ((zzki) this.zze.getService()).zzR(new zzps(this.zzb), this.zzd, parcelFileDescriptorOpen);
                } finally {
                    try {
                        parcelFileDescriptorOpen.close();
                    } catch (IOException e) {
                        Log.w("WearableClient", "Failed to close targetFd", e);
                    }
                }
            } catch (RemoteException e2) {
                Log.w("WearableClient", "Channel.receiveFile failed.", e2);
                this.zzb.setFailedResult(new Status(8));
            }
        } catch (FileNotFoundException unused) {
            Log.w("WearableClient", "File couldn't be opened for Channel.receiveFile: ".concat(file.toString()));
            this.zzb.setFailedResult(new Status(13));
        }
    }
}
