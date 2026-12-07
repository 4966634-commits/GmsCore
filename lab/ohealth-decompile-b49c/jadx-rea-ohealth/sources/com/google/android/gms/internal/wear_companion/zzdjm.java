package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.telephony.SubscriptionManager;
import com.google.android.libraries.wear.companion.esim.EsimProfile;
import com.google.android.libraries.wear.companion.esim.PhoneSubscription;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import com.google.android.libraries.wear.companion.esim.carrier.CarrierConfigurations;
import com.google.android.libraries.wear.companion.esim.carrier.Configuration;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes3.dex */
public interface zzdjm {
    boolean zza(String str);

    boolean zzb(String str);

    URL zzc(String str);

    Pair zzd(String str);

    boolean zze(WatchProfileInfo watchProfileInfo, com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar);

    boolean zzf(String str, Context context);

    List zzg(CarrierConfigurations carrierConfigurations);

    void zzh(SubscriptionManager.OnSubscriptionsChangedListener onSubscriptionsChangedListener);

    void zzi(SubscriptionManager.OnSubscriptionsChangedListener onSubscriptionsChangedListener);

    boolean zzj(WatchProfileInfo watchProfileInfo, PhoneSubscription phoneSubscription, CarrierConfigurations carrierConfigurations, Map map);

    boolean zzk(CarrierConfigurations carrierConfigurations, PhoneSubscription phoneSubscription);

    boolean zzl(int i, List list, List list2, int i2, String str, String str2);

    boolean zzm(EsimProfile esimProfile, PhoneSubscription phoneSubscription, CarrierConfigurations carrierConfigurations);

    boolean zzn(EsimProfile esimProfile);

    boolean zzo();

    boolean zzp(Configuration configuration, PhoneSubscription phoneSubscription);

    String zzq(String str);
}
