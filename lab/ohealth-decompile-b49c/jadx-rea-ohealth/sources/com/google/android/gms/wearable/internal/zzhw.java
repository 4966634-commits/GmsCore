package com.google.android.gms.wearable.internal;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.wearable.AppTheme;
import com.google.android.gms.wearable.ExperienceClient;
import com.google.android.gms.wearable.Wearable;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
public final class zzhw extends b implements ExperienceClient {
    public static final /* synthetic */ int zza = 0;

    public zzhw(@NonNull Context context, @NonNull b.a aVar) {
        super(context, Wearable.API, Wearable.WearableOptions.zza, aVar);
    }

    @Override // com.google.android.gms.wearable.ExperienceClient
    public final nkm<AppTheme> getAppTheme(final String str) {
        if (Log.isLoggable("ExperienceClient", 3)) {
            Log.d("ExperienceClient", "Getting app theme for".concat(String.valueOf(str)));
        }
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzht
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzak(new zzhr(this.zza, (nlm) obj2), str);
            }
        }).d(com.google.android.gms.wearable.zzq.zzz).e(24033).a());
    }

    @Override // com.google.android.gms.wearable.ExperienceClient
    public final nkm<AppTheme> getCanonicalAppTheme(final AppTheme appTheme) {
        if (Log.isLoggable("ExperienceClient", 3)) {
            Log.d("ExperienceClient", "Getting canonical app theme for provided app theme from ".concat(String.valueOf(getApplicationContext().getPackageName())));
        }
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzhu
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzaC(new zzhs(this.zza, (nlm) obj2), appTheme);
            }
        }).d(com.google.android.gms.wearable.zzq.zzD).e(24051).a());
    }

    @Override // com.google.android.gms.wearable.ExperienceClient
    public final nkm<Void> setAppTheme(final AppTheme appTheme) {
        if (Log.isLoggable("ExperienceClient", 3)) {
            String strValueOf = String.valueOf(appTheme);
            String packageName = getApplicationContext().getPackageName();
            StringBuilder sb = new StringBuilder(strValueOf.length() + 22 + String.valueOf(packageName).length());
            sb.append("Setting app theme");
            sb.append(strValueOf);
            sb.append(" for ");
            sb.append(packageName);
            Log.d("ExperienceClient", sb.toString());
        }
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzhv
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzaj(new zzpr(new zznr((nlm) obj2)), appTheme);
            }
        }).d(com.google.android.gms.wearable.zzq.zzz).e(24032).a());
    }
}
