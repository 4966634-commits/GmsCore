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
final class zzpv implements Runnable {
    final /* synthetic */ Uri zza;
    final /* synthetic */ ea1 zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzpx zzf;

    public zzpv(zzpx zzpxVar, Uri uri, ea1 ea1Var, String str, long j, long j2) {
        this.zza = uri;
        this.zzb = ea1Var;
        this.zzc = str;
        this.zzd = j;
        this.zze = j2;
        Objects.requireNonNull(zzpxVar);
        this.zzf = zzpxVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        if (Log.isLoggable("WearableClient", 2)) {
            Log.v("WearableClient", "Executing sendFileToChannelTask");
        }
        Uri uri = this.zza;
        if (!Objects.equals(uri.getScheme(), "file")) {
            Log.w("WearableClient", "Channel.sendFile used with non-file URI");
            this.zzb.setFailedResult(new Status(10, "Channel.sendFile used with non-file URI"));
            return;
        }
        com.google.android.gms.internal.wearable_oem.zzh.zza();
        String path = uri.getPath();
        com.google.android.gms.internal.wearable_oem.zzl zzlVar = com.google.android.gms.internal.wearable_oem.zzl.zza;
        File file = new File(path);
        try {
            ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, 268435456);
            try {
                try {
                    ((zzki) this.zzf.getService()).zzS(new zzpn(this.zzb), this.zzc, parcelFileDescriptorOpen, this.zzd, this.zze);
                } catch (RemoteException e) {
                    Log.w("WearableClient", "Channel.sendFile failed.", e);
                    this.zzb.setFailedResult(new Status(8));
                }
                try {
                    parcelFileDescriptorOpen.close();
                } catch (IOException e2) {
                    Log.w("WearableClient", "Failed to close sourceFd", e2);
                }
            } finally {
            }
        } catch (FileNotFoundException unused) {
            Log.w("WearableClient", "File couldn't be opened for Channel.sendFile: ".concat(file.toString()));
            this.zzb.setFailedResult(new Status(13));
        }
    }
}
