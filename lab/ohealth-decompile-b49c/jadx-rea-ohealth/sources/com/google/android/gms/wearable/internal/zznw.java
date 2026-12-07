package com.google.android.gms.wearable.internal;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.TelephonyClient;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.nkm;

/* loaded from: classes3.dex */
public final class zznw extends TelephonyClient {

    @VisibleForTesting
    final zznv zza;

    public zznw(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, aVar);
        this.zza = new zznv();
    }

    @Override // com.google.android.gms.wearable.TelephonyClient
    public final nkm<Void> acceptRingingCall() {
        zznv zznvVar = this.zza;
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.b(cVarAsGoogleApiClient.a(new zznt(zznvVar, cVarAsGoogleApiClient)));
    }

    @Override // com.google.android.gms.wearable.TelephonyClient
    public final nkm<Void> endCall() {
        zznv zznvVar = this.zza;
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.b(cVarAsGoogleApiClient.a(new zzns(zznvVar, cVarAsGoogleApiClient)));
    }

    @Override // com.google.android.gms.wearable.TelephonyClient
    public final nkm<Void> silenceRinger() {
        zznv zznvVar = this.zza;
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.b(cVarAsGoogleApiClient.a(new zznu(zznvVar, cVarAsGoogleApiClient)));
    }

    public zznw(@NonNull Context context, @NonNull b.a aVar) {
        super(context, aVar);
        this.zza = new zznv();
    }
}
