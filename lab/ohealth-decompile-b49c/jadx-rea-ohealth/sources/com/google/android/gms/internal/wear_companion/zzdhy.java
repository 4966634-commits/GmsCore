package com.google.android.gms.internal.wear_companion;

import android.telephony.SubscriptionManager;
import android.util.Log;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdhy extends SubscriptionManager.OnSubscriptionsChangedListener {
    final /* synthetic */ zzdic zza;

    public zzdhy(zzdic zzdicVar) {
        this.zza = zzdicVar;
    }

    @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
    public final void onSubscriptionsChanged() {
        String[] strArr = zzdic.zzM;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Subscriptions changed. Refresh latest active subscriptions", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzdic zzdicVar = this.zza;
        zzdicVar.zzaa(zzdicVar.getInstalledProfiles().getCurrentValue());
        zzdicVar.zzab(zzdicVar.zzu);
    }
}
