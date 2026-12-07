package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.google.android.libraries.wear.companion.esim.EsimProfile;
import com.google.android.libraries.wear.companion.esim.PhoneSubscription;
import com.google.android.libraries.wear.companion.esim.ProfileActivation;
import com.google.android.libraries.wear.companion.esim.WatchProfileInfo;
import com.google.android.libraries.wear.companion.esim.carrier.CarrierConfigurations;
import com.google.android.libraries.wear.companion.esim.carrier.Configuration;
import com.google.android.libraries.wear.companion.optin.permissions.PermissionApi;
import com.google.common.collect.ImmutableList;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdjo implements zzdjm {
    public static final zzdjn zza = new zzdjn(null);
    private static final List zzf = CollectionsKt.listOf((Object[]) new String[]{"Google Fi", "Fi Network"});
    private static final String[] zzg = zzbni.zza(zzdgx.zza(), "[EsimSetupHelperImpl]");
    private final PermissionApi zzb;
    private final SubscriptionManager zzc;
    private final TelephonyManager zzd;
    private final Pattern zze;

    public zzdjo(PermissionApi permissionApi, SubscriptionManager subscriptionManager, TelephonyManager telephonyManager) {
        Intrinsics.checkNotNullParameter(permissionApi, "permissionApi");
        Intrinsics.checkNotNullParameter(subscriptionManager, "subscriptionManager");
        Intrinsics.checkNotNullParameter(telephonyManager, "telephonyManager");
        this.zzb = permissionApi;
        this.zzc = subscriptionManager;
        this.zzd = telephonyManager;
        Pattern patternCompile = Pattern.compile("^(?:LPA:)?(1\\$([0-9a-zA-Z\\s%*+\\-./:]+)\\$([0-9A-Z\\-]*)(?:\\$([0-9.]*))?(?:\\$(1))?)$");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        this.zze = patternCompile;
    }

    private final boolean zzs(WatchProfileInfo watchProfileInfo, PhoneSubscription phoneSubscription, Map map) {
        Object next;
        String[] strArr = zzg;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int carrierId = watchProfileInfo.getCarrierId();
            int carrierId2 = phoneSubscription.getCarrierId();
            int subscriptionId = phoneSubscription.getSubscriptionId();
            StringBuilder sb = new StringBuilder(String.valueOf(carrierId).length() + 122 + String.valueOf(carrierId2).length() + 18 + String.valueOf(subscriptionId).length() + 1);
            sb.append("isPhoneSubscriptionMatchingWatchProfileWithNonPrimaryIccids: Matching watch [carrier: ");
            sb.append(carrierId);
            sb.append("] with phone subscription [carrier: ");
            sb.append(carrierId2);
            sb.append(", subscriptionId: ");
            sb.append(subscriptionId);
            sb.append("]");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        Iterator it = map.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual((String) next, String.valueOf(phoneSubscription.getSubscriptionId()))) {
                break;
            }
        }
        Set set = (Set) map.get((String) next);
        if (set != null) {
            Set set2 = set;
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                return false;
            }
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual((String) it2.next(), watchProfileInfo.getIccid())) {
                    return true;
                }
            }
        }
        return false;
    }

    private final Configuration zzt(CarrierConfigurations carrierConfigurations, PhoneSubscription phoneSubscription) {
        Configuration next;
        ImmutableList<Configuration> configs = carrierConfigurations.getConfigs();
        Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
        Iterator<Configuration> it = configs.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Configuration configuration = next;
            int carrierId = configuration.getCarrierId();
            ImmutableList<String> serviceProviderNames = configuration.getServiceProviderNames();
            Intrinsics.checkNotNullExpressionValue(serviceProviderNames, "getServiceProviderNames(...)");
            ImmutableList<String> mccmncTuples = configuration.getMccmncTuples();
            Intrinsics.checkNotNullExpressionValue(mccmncTuples, "getMccmncTuples(...)");
            zzdjo zzdjoVar = this;
            if (zzdjoVar.zzl(carrierId, serviceProviderNames, mccmncTuples, phoneSubscription.getCarrierId(), phoneSubscription.getServiceProviderName(), phoneSubscription.getMccMnc())) {
                break;
            }
            this = zzdjoVar;
        }
        return next;
    }

    private final boolean zzu(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Iterator it2 = zzf.iterator();
            while (it2.hasNext()) {
                if (StringsKt.equals(str, (String) it2.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final boolean zza(String activationCode) {
        Intrinsics.checkNotNullParameter(activationCode, "activationCode");
        Matcher matcher = this.zze.matcher(activationCode);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        if (!matcher.matches()) {
            return false;
        }
        String strGroup = matcher.group(1);
        Intrinsics.checkNotNull(strGroup);
        return strGroup.length() <= 255;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final boolean zzb(String activationCode) {
        Intrinsics.checkNotNullParameter(activationCode, "activationCode");
        Matcher matcher = this.zze.matcher(activationCode);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        return matcher.matches() && Intrinsics.areEqual("1", matcher.group(5));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final URL zzc(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            return new URL(path);
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final Pair zzd(String str) {
        String str2;
        Pair pair = null;
        if (str != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = StringsKt.split$default((CharSequence) StringsKt.substringAfter$default(str, "?", (String) null, 2, (Object) null), new String[]{SmartXAxisRenderer.STR}, false, 0, 6, (Object) null).iterator();
            while (true) {
                str2 = "";
                if (!it.hasNext()) {
                    break;
                }
                List listSplit$default = StringsKt.split$default((CharSequence) it.next(), new String[]{zzfjs.zzaO}, false, 0, 6, (Object) null);
                Object obj = listSplit$default.get(0);
                if (listSplit$default.size() > 1) {
                    str2 = listSplit$default.get(1);
                }
                linkedHashMap.put(obj, str2);
            }
            if (linkedHashMap.containsKey("code") && linkedHashMap.containsKey("state")) {
                String str3 = (String) linkedHashMap.get("code");
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = (String) linkedHashMap.get("state");
                pair = new Pair(str3, str4 != null ? str4 : "");
            }
        }
        return pair;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final boolean zze(WatchProfileInfo profile, com.google.android.libraries.wear.companion.esim.carrier.zzf carrierConfigurationProvider) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(carrierConfigurationProvider, "carrierConfigurationProvider");
        return zzl(carrierConfigurationProvider.zzc(), carrierConfigurationProvider.zze(), carrierConfigurationProvider.zzd(), profile.getCarrierId(), profile.getCarrierName(), profile.getMccMnc());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final boolean zzf(String url, Context context) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        return (StringsKt.isBlank(url) || new Intent("android.intent.action.VIEW", Uri.parse(zzq(url))).resolveActivity(context.getPackageManager()) == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final List zzg(CarrierConfigurations carrierConfigurations) {
        String string;
        Configuration next;
        zzdjo zzdjoVar = this;
        Intrinsics.checkNotNullParameter(carrierConfigurations, "carrierConfigurations");
        ArrayList arrayList = new ArrayList();
        if (zzdjoVar.zzo()) {
            List<SubscriptionInfo> activeSubscriptionInfoList = zzdjoVar.zzc.getActiveSubscriptionInfoList();
            if (activeSubscriptionInfoList != null) {
                for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
                    if (zzdjoVar.zzd.getSimState(subscriptionInfo.getSimSlotIndex()) == 5) {
                        String mccString = subscriptionInfo.getMccString();
                        String mncString = subscriptionInfo.getMncString();
                        String strValueOf = String.valueOf(mccString);
                        String strValueOf2 = String.valueOf(mncString);
                        int carrierId = subscriptionInfo.getCarrierId();
                        String strConcat = strValueOf.concat(strValueOf2);
                        ImmutableList<Configuration> configs = carrierConfigurations.getConfigs();
                        Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
                        Iterator<Configuration> it = configs.iterator();
                        while (true) {
                            string = "";
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            Configuration configuration = next;
                            int carrierId2 = configuration.getCarrierId();
                            ImmutableList<String> serviceProviderNames = configuration.getServiceProviderNames();
                            Intrinsics.checkNotNullExpressionValue(serviceProviderNames, "getServiceProviderNames(...)");
                            ImmutableList<String> mccmncTuples = configuration.getMccmncTuples();
                            Intrinsics.checkNotNullExpressionValue(mccmncTuples, "getMccmncTuples(...)");
                            CharSequence displayName = subscriptionInfo.getDisplayName();
                            String str = strConcat;
                            strConcat = str;
                            if (zzdjoVar.zzl(carrierId2, serviceProviderNames, mccmncTuples, carrierId, displayName != null ? displayName.toString() : "", str)) {
                                break;
                            }
                            zzdjoVar = this;
                        }
                        Configuration configuration2 = next;
                        int subscriptionId = subscriptionInfo.getSubscriptionId();
                        CharSequence displayName2 = subscriptionInfo.getDisplayName();
                        if (displayName2 != null) {
                            string = displayName2.toString();
                        } else {
                            String displayName3 = configuration2 != null ? configuration2.getDisplayName() : null;
                            if (displayName3 != null) {
                                string = displayName3;
                            }
                        }
                        arrayList.add(new PhoneSubscription(subscriptionId, strConcat, string, subscriptionInfo.getSimSlotIndex(), carrierId, configuration2 != null ? configuration2.getMessageTwinningEnabled() : false, configuration2 != null ? configuration2.getVoiceTwinningEnabled() : false, null));
                    }
                    zzdjoVar = this;
                }
            }
            String[] strArr = zzg;
            String str2 = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                int size = arrayList.size();
                StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 36);
                sb.append("Found active subscriptions, count = ");
                sb.append(size);
                for (String str3 : StringsKt.chunked(sb.toString(), length)) {
                    String str4 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.d(strArr[0], sb2.toString());
                }
            }
        } else {
            String[] strArr2 = zzg;
            String str5 = strArr2[0];
            if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                for (String str6 : StringsKt.chunked("Active subscription info not available!", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str7 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb3.append(str7);
                    sb3.append(" ");
                    sb3.append(str6);
                    Log.d(strArr2[0], sb3.toString());
                }
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final void zzh(SubscriptionManager.OnSubscriptionsChangedListener onSubscriptionsChangedListener) {
        Intrinsics.checkNotNullParameter(onSubscriptionsChangedListener, "onSubscriptionsChangedListener");
        String[] strArr = zzg;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("registerSubscriptionChangedListener", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        try {
            if (this.zzb.isPermissionGranted(PermissionApi.PermissionType.PHONE)) {
                if (Build.VERSION.SDK_INT >= 30) {
                    this.zzc.addOnSubscriptionsChangedListener(Executors.newSingleThreadExecutor(), onSubscriptionsChangedListener);
                } else {
                    this.zzc.addOnSubscriptionsChangedListener(onSubscriptionsChangedListener);
                }
            }
        } catch (IllegalStateException e) {
            String[] strArr2 = zzg;
            if (Log.isLoggable(strArr2[0], 6)) {
                for (String str3 : StringsKt.chunked("Cannot register onSubscriptionChangedListener due to ".concat(String.valueOf(e.getMessage())), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.e(strArr2[0], sb2.toString());
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final void zzi(SubscriptionManager.OnSubscriptionsChangedListener onSubscriptionsChangedListener) {
        Intrinsics.checkNotNullParameter(onSubscriptionsChangedListener, "onSubscriptionsChangedListener");
        String[] strArr = zzg;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("unregisterSubscriptionChangedListener", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        this.zzc.removeOnSubscriptionsChangedListener(onSubscriptionsChangedListener);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final boolean zzj(WatchProfileInfo profile, PhoneSubscription subscription, CarrierConfigurations carrierConfigurations, Map map) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        Intrinsics.checkNotNullParameter(carrierConfigurations, "carrierConfigurations");
        if (map != null && zzk(carrierConfigurations, subscription)) {
            return zzs(profile, subscription, map);
        }
        String[] strArr = zzg;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(map).length() + 35);
            Objects.toString(map);
            for (String str : StringsKt.chunked("subscriptionIdToNonPrimaryIccids = ".concat(String.valueOf(map)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return zzr(profile, subscription, carrierConfigurations);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final boolean zzk(CarrierConfigurations carrierConfigurations, PhoneSubscription subscription) {
        Intrinsics.checkNotNullParameter(carrierConfigurations, "carrierConfigurations");
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        Configuration configurationZzt = zzt(carrierConfigurations, subscription);
        return StringsKt.equals$default(configurationZzt != null ? configurationZzt.getSpecification() : null, "TS43_V1", false, 2, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final boolean zzl(int i, List targetServiceProviderNames, List targetMccMncValues, int i2, String serviceProviderName, String mccMnc) {
        Intrinsics.checkNotNullParameter(targetServiceProviderNames, "targetServiceProviderNames");
        Intrinsics.checkNotNullParameter(targetMccMncValues, "targetMccMncValues");
        Intrinsics.checkNotNullParameter(serviceProviderName, "serviceProviderName");
        Intrinsics.checkNotNullParameter(mccMnc, "mccMnc");
        return (i == 1989 || zzu(targetServiceProviderNames)) ? targetServiceProviderNames.contains(serviceProviderName) : (i2 == -1 || i == -1) ? !Intrinsics.areEqual(mccMnc, "0") && targetMccMncValues.contains(mccMnc) : i == i2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final boolean zzm(EsimProfile profile, PhoneSubscription subscription, CarrierConfigurations carrierConfigs) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        Intrinsics.checkNotNullParameter(carrierConfigs, "carrierConfigs");
        return zzk(carrierConfigs, subscription) && zzr(profile.getWatchInfo(), subscription, carrierConfigs);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final boolean zzn(EsimProfile profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        return profile.getActivation().getStatus() != ProfileActivation.Status.DEACTIVATED_NO_REUSE && profile.getWatchInfo().getDownloaded();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final boolean zzo() {
        return this.zzb.isPermissionGranted(PermissionApi.PermissionType.PHONE);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    @RequiresApi(29)
    public final boolean zzp(Configuration config, PhoneSubscription subscription) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        return subscription.getCarrierId() != -1 ? config.getCarrierId() == subscription.getCarrierId() : config.getServiceProviderNames().contains(subscription.getServiceProviderName()) && config.getMccmncTuples().contains(subscription.getMccMnc());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdjm
    public final String zzq(String str) {
        Uri uri = Uri.parse(str);
        String queryParameter = uri.isHierarchical() ? uri.getQueryParameter("link") : null;
        return queryParameter == null ? str : queryParameter;
    }

    public final boolean zzr(WatchProfileInfo profile, PhoneSubscription subscription, CarrierConfigurations carrierConfigurations) {
        List listListOf;
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        Intrinsics.checkNotNullParameter(carrierConfigurations, "carrierConfigurations");
        String[] strArr = zzg;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int carrierId = profile.getCarrierId();
            int carrierId2 = subscription.getCarrierId();
            int subscriptionId = subscription.getSubscriptionId();
            StringBuilder sb = new StringBuilder(String.valueOf(carrierId).length() + 123 + String.valueOf(carrierId2).length() + 18 + String.valueOf(subscriptionId).length() + 1);
            sb.append("isPhoneSubscriptionMatchingWatchProfileWithMccMncOrCarrierId: Matching watch [carrier: ");
            sb.append(carrierId);
            sb.append("] with phone subscription [carrier: ");
            sb.append(carrierId2);
            sb.append(", subscriptionId: ");
            sb.append(subscriptionId);
            sb.append("]");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        Configuration configurationZzt = zzt(carrierConfigurations, subscription);
        if (configurationZzt == null || (listListOf = configurationZzt.getMccmncTuples()) == null) {
            listListOf = CollectionsKt.listOf(subscription.getMccMnc());
        }
        return zzl(subscription.getCarrierId(), CollectionsKt.listOf(subscription.getServiceProviderName()), listListOf, profile.getCarrierId(), profile.getCarrierName(), profile.getMccMnc());
    }
}
