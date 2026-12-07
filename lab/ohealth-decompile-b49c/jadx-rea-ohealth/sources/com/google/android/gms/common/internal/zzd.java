package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.BinderThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.ise;

@VisibleForTesting
/* loaded from: classes3.dex */
public final class zzd extends zzz {

    @Nullable
    private a zza;
    private final int zzb;

    public zzd(@NonNull a aVar, int i) {
        this.zza = aVar;
        this.zzb = i;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    @BinderThread
    public final void onPostInitComplete(int i, @NonNull IBinder iBinder, @Nullable Bundle bundle) {
        ise.m(this.zza, "onPostInitComplete can be called only once per call to getRemoteService");
        this.zza.onPostInitHandler(i, iBinder, bundle, this.zzb);
        this.zza = null;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    @BinderThread
    public final void zzb(int i, @Nullable Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    @BinderThread
    public final void zzc(int i, @NonNull IBinder iBinder, @NonNull zzj zzjVar) {
        a aVar = this.zza;
        ise.m(aVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        ise.l(zzjVar);
        aVar.zzc(zzjVar);
        onPostInitComplete(i, iBinder, zzjVar.zza);
    }
}
