package com.google.android.gms.wearable.internal;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.WifiClient;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
public final class zzqt extends WifiClient {

    @VisibleForTesting
    final zzqo zza;

    public zzqt(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, aVar);
        this.zza = new zzqo();
    }

    @Override // com.google.android.gms.wearable.WifiClient
    public final nkm<Void> syncConnectedWifiCredential(final String str) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzqr
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzV(new zzqq(this.zza, (nlm) obj2), str);
            }
        }).e(24039).d(com.google.android.gms.wearable.zzq.zzA).a());
    }

    @Override // com.google.android.gms.wearable.WifiClient
    public final nkm<Void> syncWifiCredential(final String str, final String str2) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzqs
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzU(new zzqp(this.zza, (nlm) obj2), str, str2);
            }
        }).e(24038).d(com.google.android.gms.wearable.zzq.zzA).a());
    }

    @Override // com.google.android.gms.wearable.WifiClient
    public final nkm<Void> syncWifiCredentials() {
        zzqo zzqoVar = this.zza;
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.b(cVarAsGoogleApiClient.a(new zzqn(zzqoVar, cVarAsGoogleApiClient)));
    }

    public zzqt(@NonNull Context context, @NonNull b.a aVar) {
        super(context, aVar);
        this.zza = new zzqo();
    }
}
