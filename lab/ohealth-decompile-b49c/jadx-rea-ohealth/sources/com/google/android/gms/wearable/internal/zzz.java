package com.google.android.gms.wearable.internal;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.AppClient;
import com.google.android.gms.wearable.AppRecommendations;
import com.google.android.gms.wearable.AppRecommendationsRequest;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
public final class zzz extends AppClient {
    public zzz(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, aVar);
    }

    @Override // com.google.android.gms.wearable.AppClient
    public final nkm<AppRecommendations> getAppRecommendations(final AppRecommendationsRequest appRecommendationsRequest) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzu
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzai(new zzt(this.zza, (nlm) obj2), appRecommendationsRequest);
            }
        }).d(com.google.android.gms.wearable.zzq.zza).e(24026).a());
    }

    public zzz(@NonNull Context context, @NonNull b.a aVar) {
        super(context, aVar);
    }
}
