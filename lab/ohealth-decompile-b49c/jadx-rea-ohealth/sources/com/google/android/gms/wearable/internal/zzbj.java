package com.google.android.gms.wearable.internal;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.CarrierAuthClient;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
public final class zzbj extends CarrierAuthClient {
    public zzbj(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, aVar);
    }

    @Override // com.google.android.gms.wearable.CarrierAuthClient
    public final nkm<String> getEapId(final int i) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzbg
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzab(new zzpg(new zzbd(this.zza, (nlm) obj2)), i);
            }
        }).e(24021).d(com.google.android.gms.wearable.zzq.zzb).a());
    }

    @Override // com.google.android.gms.wearable.CarrierAuthClient
    public final nkm<String> performEapAka(final int i, final String str) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzbf
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzac(new zzpl(new zzbe(this.zza, (nlm) obj2)), i, str);
            }
        }).e(24022).d(com.google.android.gms.wearable.zzq.zzb).a());
    }

    public zzbj(@NonNull Context context, @NonNull b.a aVar) {
        super(context, aVar);
    }
}
