package com.google.android.gms.wearable.internal;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.DataApi;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public final class zzgr implements DataApi.GetFdForAssetResult {
    private final Status zza;
    private volatile ParcelFileDescriptor zzb;
    private volatile InputStream zzc;
    private volatile boolean zzd = false;

    public zzgr(Status status, ParcelFileDescriptor parcelFileDescriptor) {
        this.zza = status;
        this.zzb = parcelFileDescriptor;
    }

    @Override // com.google.android.gms.wearable.DataApi.GetFdForAssetResult
    public final ParcelFileDescriptor getFd() {
        if (this.zzd) {
            throw new IllegalStateException("Cannot access the file descriptor after release().");
        }
        return this.zzb;
    }

    @Override // com.google.android.gms.wearable.DataApi.GetFdForAssetResult
    public final InputStream getInputStream() {
        if (this.zzd) {
            throw new IllegalStateException("Cannot access the input stream after release().");
        }
        if (this.zzb == null) {
            return null;
        }
        if (this.zzc == null) {
            this.zzc = new ParcelFileDescriptor.AutoCloseInputStream(this.zzb);
        }
        return this.zzc;
    }

    @Override // com.google.android.gms.wearable.DataApi.GetFdForAssetResult, com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.zza;
    }

    @Override // com.google.android.gms.wearable.DataApi.GetFdForAssetResult, com.oplus.aiunit.vision.sug
    public final void release() throws IOException {
        if (this.zzb == null) {
            return;
        }
        if (this.zzd) {
            throw new IllegalStateException("releasing an already released result.");
        }
        try {
            if (this.zzc != null) {
                this.zzc.close();
            } else {
                this.zzb.close();
            }
            this.zzd = true;
            this.zzb = null;
            this.zzc = null;
        } catch (IOException unused) {
        }
    }
}
