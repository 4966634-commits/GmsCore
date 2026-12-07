package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.gms.internal.wear_companion.zzfdw;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.AcquireConfigurationRequest;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.AcquireConfigurationResponse;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.CheckEligibilityRequest;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.CheckEligibilityResponse;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.ManageSubscriptionRequest;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.ManageSubscriptionResponse;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.Request;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.ActivationServiceStatus;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.CompanionAppEligibility;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.OperationType;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.Result;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.SubscriptionResult;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
public class zzfiq extends zzfik {
    public zzfiq(Context context, int i, Looper looper, Handler handler, zzfhz zzfhzVar) {
        super(context, i, looper, handler, zzfhzVar);
    }

    private void zzl(zzfeo zzfeoVar, int i, zzfel zzfelVar) {
        Handler handler = this.zzr;
        zzfdw.zza zzaVarZza = zzfdw.zza();
        zzaVarZza.zza(zzfeoVar);
        zzaVarZza.zzb(i);
        zzaVarZza.zzf(zzfelVar);
        handler.obtainMessage(101, 4, 0, zzaVarZza.zzg()).sendToTarget();
        sendEmptyMessage(6);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfik, android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 6 && this.zzt == zzfii.CANCELED) {
            OdsaLog.d("Not processing as execution is canceled");
            return;
        }
        super.handleMessage(message);
        int i = message.what;
        if (i != 2) {
            if (i == 3) {
                sendEmptyMessage(7);
                return;
            }
            if (i != 4 && i != 5) {
                if (i == 8) {
                    Object obj = message.obj;
                    if (obj == null) {
                        zzl(zzfeo.FAIL, 4001, new zzfel("CheckEligibility", null, null));
                        return;
                    } else {
                        zzb((CheckEligibilityResponse) obj);
                        return;
                    }
                }
                if (i == 10) {
                    Object obj2 = message.obj;
                    if (obj2 == null) {
                        zzl(zzfeo.FAIL, 4001, new zzfel("AcquireConfiguration", null, null));
                        return;
                    } else {
                        zzc((AcquireConfigurationResponse) obj2);
                        return;
                    }
                }
                if (i != 100) {
                    switch (i) {
                        case 12:
                            Object obj3 = message.obj;
                            if (obj3 != null) {
                                zzd((ManageSubscriptionResponse) obj3);
                                break;
                            } else {
                                zzl(zzfeo.FAIL, 4001, new zzfel("ManageSubscription", null, null));
                                break;
                            }
                        case 13:
                            zzl(zzfeo.FAIL, 4002, new zzfel("CheckEligibility", null, null));
                            break;
                        case 14:
                            zzl(zzfeo.FAIL, 5000, new zzfel("CheckEligibility", null, null));
                            break;
                    }
                    return;
                }
            }
        }
        zzl(zzfeo.FAIL, 4001, new zzfel("CheckEligibility", null, null));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfik
    public Request zza(zzfij zzfijVar) {
        if (!zzg(zzfhd.zza().zzD(), zzfhd.zza().zzE(), zzfhd.zza().zzz())) {
            zzl(zzfeo.FAIL, 5000, new zzfel("CheckEligibility", null, null));
            return null;
        }
        int i = zzfip.zza[zzfijVar.ordinal()];
        if (i == 1) {
            return new CheckEligibilityRequest(this.zzq, zzfhd.zza().zzD(), zzfhd.zza().zzE(), zzfhd.zza().zzI());
        }
        if (i == 2) {
            return new AcquireConfigurationRequest(this.zzq, zzfhd.zza().zzD());
        }
        if (i != 3) {
            return null;
        }
        ArrayList arrayList = new ArrayList(zzfhd.zza().zzA());
        String[] strArr = zzfhd.zza().zzao() != null ? (String[]) zzfhd.zza().zzao().toArray(new String[0]) : null;
        if (!arrayList.isEmpty() && strArr != null && strArr.length > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!zzjxj.zzb.zza((String) it.next(), strArr)) {
                    it.remove();
                }
            }
        }
        return new ManageSubscriptionRequest(OperationType.SUBSCRIBE.getValue(), this.zzq, zzfhd.zza().zzD(), zzfhd.zza().zzE(), (String[]) arrayList.toArray(new String[0]), zzfhd.zza().zzI(), zzfhd.zza().zzz());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfik
    public void zzb(CheckEligibilityResponse checkEligibilityResponse) {
        if (this.zzt == zzfii.CANCELED) {
            OdsaLog.e("Response received after timeout. Ignore");
            return;
        }
        if (checkEligibilityResponse == null) {
            OdsaLog.e("Invalid response received");
            zzl(zzfeo.FAIL, 4001, new zzfel("CheckEligibility", null, null));
            return;
        }
        int result = checkEligibilityResponse.getResult();
        Result result2 = Result.get(result);
        Objects.toString(result2);
        OdsaLog.d("Result: ".concat(String.valueOf(result2)));
        if (result != Result.SUCCESS.getValue()) {
            if (zzh()) {
                zzi(7);
                return;
            } else {
                zzl(zzfeo.FAIL, 4001, new zzfel("CheckEligibility", String.valueOf(result), null));
                return;
            }
        }
        zzj();
        int companionAppEligibility = checkEligibilityResponse.getCompanionAppEligibility();
        CompanionAppEligibility companionAppEligibility2 = CompanionAppEligibility.get(companionAppEligibility);
        Objects.toString(companionAppEligibility2);
        OdsaLog.d("Companion app eligibility: ".concat(String.valueOf(companionAppEligibility2)));
        if (companionAppEligibility == CompanionAppEligibility.ENABLED.getValue()) {
            sendEmptyMessage(9);
            return;
        }
        if (TextUtils.isEmpty(checkEligibilityResponse.getNotEnabledUrl())) {
            zzl(zzfeo.FAIL, 3010, new zzfel("CheckEligibility", null, null));
            return;
        }
        Handler handler = this.zzr;
        zzfdw.zza zzaVarZza = zzfdw.zza();
        zzaVarZza.zza(zzfeo.FAIL);
        zzaVarZza.zzb(3010);
        zzaVarZza.zzc(zzk(checkEligibilityResponse.getNotEnabledContentType(), checkEligibilityResponse.getNotEnabledUrl(), checkEligibilityResponse.getNotEnabledUserData()));
        zzaVarZza.zze(false);
        zzaVarZza.zzf(new zzfel("CheckEligibility", null, null));
        handler.obtainMessage(101, 4, 0, zzaVarZza.zzg()).sendToTarget();
        sendEmptyMessage(6);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2  */
    @Override // com.google.android.gms.internal.wear_companion.zzfik
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void zzc(AcquireConfigurationResponse acquireConfigurationResponse) {
        AcquireConfigurationResponse.CompanionConfiguration companionConfiguration;
        if (this.zzt == zzfii.CANCELED) {
            OdsaLog.e("Response received after timeout. Ignore");
            return;
        }
        if (acquireConfigurationResponse == null) {
            OdsaLog.e("Invalid response received");
            zzl(zzfeo.FAIL, 4001, new zzfel("AcquireConfiguration", null, null));
            return;
        }
        int result = acquireConfigurationResponse.getResult();
        Result result2 = Result.get(result);
        Objects.toString(result2);
        OdsaLog.d("Result: ".concat(String.valueOf(result2)));
        if (result != Result.SUCCESS.getValue()) {
            zzl(zzfeo.FAIL, 4001, new zzfel("AcquireConfiguration", String.valueOf(result), null));
            return;
        }
        List<String> listZzA = zzfhd.zza().zzA();
        AcquireConfigurationResponse.CompanionConfiguration[] companionConfigurations = acquireConfigurationResponse.getCompanionConfigurations();
        String str = "";
        if (listZzA == null || companionConfigurations == null) {
            OdsaLog.d("Gear iccid empty and no companion configurations received");
        } else {
            if (listZzA.size() != 0) {
                OdsaLog.d("Gear iccid present. Find matching companion configuration");
                companionConfiguration = null;
                for (String str2 : listZzA) {
                    int i = 0;
                    while (true) {
                        if (i >= companionConfigurations.length) {
                            break;
                        }
                        AcquireConfigurationResponse.CompanionConfiguration companionConfiguration2 = companionConfigurations[i];
                        if (str2.equals(companionConfiguration2.getIccid())) {
                            OdsaLog.d("Matching companion configuration found. Send corresponding service status");
                            str = str2;
                            companionConfiguration = companionConfiguration2;
                            break;
                        }
                        i++;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        break;
                    }
                }
                if (str == null) {
                    OdsaLog.d("No matching companion configurations found");
                }
                if (!TextUtils.isEmpty(str)) {
                    sendEmptyMessage(11);
                    return;
                }
                ActivationServiceStatus activationServiceStatus = ActivationServiceStatus.get(companionConfiguration.getServiceStatus());
                int i2 = zzfip.zzb[activationServiceStatus.ordinal()];
                if (i2 == 1) {
                    zzl(zzfeo.SUCCESS, 1005, new zzfel("AcquireConfiguration", null, null));
                    return;
                }
                if (i2 == 2 || i2 == 3) {
                    sendEmptyMessage(11);
                    return;
                }
                if (i2 == 4) {
                    zzl(zzfeo.SUCCESS, 1002, new zzfel("AcquireConfiguration", null, null));
                    return;
                }
                OdsaLog.d("Invalid service status: " + activationServiceStatus.name() + "(" + companionConfiguration.getServiceStatus() + ")");
                zzl(zzfeo.FAIL, 4001, new zzfel("AcquireConfiguration", null, null));
                return;
            }
            OdsaLog.d("Gear iccid empty");
        }
        companionConfiguration = null;
        if (!TextUtils.isEmpty(str)) {
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfik
    public void zzd(ManageSubscriptionResponse manageSubscriptionResponse) {
        if (this.zzt == zzfii.CANCELED) {
            OdsaLog.e("Response received after timeout. Ignore");
            return;
        }
        if (manageSubscriptionResponse == null) {
            OdsaLog.e("Invalid response received");
            zzl(zzfeo.FAIL, 4001, new zzfel("ManageSubscription", null, null));
            return;
        }
        int result = manageSubscriptionResponse.getResult();
        Result result2 = Result.get(result);
        Objects.toString(result2);
        OdsaLog.d("Result: ".concat(String.valueOf(result2)));
        if (result != Result.SUCCESS.getValue()) {
            zzl(zzfeo.FAIL, 4001, new zzfel("ManageSubscription", String.valueOf(result), null));
            return;
        }
        SubscriptionResult subscriptionResult = SubscriptionResult.get(manageSubscriptionResponse.getSubscriptionResult());
        if (subscriptionResult == SubscriptionResult.USER_TO_SUBSCRIBE) {
            Handler handler = this.zzr;
            zzfdw.zza zzaVarZza = zzfdw.zza();
            zzaVarZza.zza(zzfeo.SUCCESS);
            zzaVarZza.zzb(1003);
            zzaVarZza.zzc(zzk(manageSubscriptionResponse.getSubscriptionServiceContentType(), manageSubscriptionResponse.getSubscriptionServiceUrl(), manageSubscriptionResponse.getSubscriptionServiceUserData()));
            zzaVarZza.zze(true);
            zzaVarZza.zzf(new zzfel("ManageSubscription", null, null));
            handler.obtainMessage(101, 4, 0, zzaVarZza.zzg()).sendToTarget();
            sendEmptyMessage(6);
            return;
        }
        if (subscriptionResult != SubscriptionResult.DOWNLOAD_PROFILE) {
            OdsaLog.e("Invalid subscription result");
            zzl(zzfeo.FAIL, 4001, new zzfel("ManageSubscription", null, null));
            return;
        }
        zzfeg zzfegVar = new zzfeg();
        zzfegVar.zzd(manageSubscriptionResponse.getDownloadInfo().getProfileSmdpAddress());
        zzfegVar.zze(manageSubscriptionResponse.getDownloadInfo().getProfileActivationCode());
        zzfegVar.zzf(manageSubscriptionResponse.getDownloadInfo().getProfileIccid());
        Handler handler2 = this.zzr;
        zzfdw.zza zzaVarZza2 = zzfdw.zza();
        zzaVarZza2.zza(zzfeo.SUCCESS);
        zzaVarZza2.zzb(1004);
        zzaVarZza2.zzd(zzfegVar);
        zzaVarZza2.zze(false);
        zzaVarZza2.zzf(new zzfel("ManageSubscription", null, null));
        handler2.obtainMessage(101, 4, 0, zzaVarZza2.zzg()).sendToTarget();
        sendEmptyMessage(6);
    }
}
