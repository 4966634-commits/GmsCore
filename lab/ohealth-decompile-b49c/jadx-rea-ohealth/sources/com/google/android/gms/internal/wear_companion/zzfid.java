package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.gms.internal.wear_companion.zzfdn;
import com.google.android.gms.internal.wear_companion.zzfea;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.AcquireConfigurationRequest;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.AcquireConfigurationResponse;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.CheckEligibilityRequest;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.CheckEligibilityResponse;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.ManageSubscriptionResponse;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.Request;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.ActivationServiceStatus;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.CompanionAppEligibility;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.FeatureStatus;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.Result;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
public class zzfid extends zzfik {
    public zzfid(Context context, int i, Looper looper, Handler handler, zzfhz zzfhzVar) {
        super(context, i, looper, handler, zzfhzVar);
    }

    private HashMap<String, AcquireConfigurationResponse.CompanionConfiguration> zzl(AcquireConfigurationResponse acquireConfigurationResponse) {
        HashMap<String, AcquireConfigurationResponse.CompanionConfiguration> map = new HashMap<>();
        List<String> listZzA = zzfhd.zza().zzA();
        AcquireConfigurationResponse.CompanionConfiguration[] companionConfigurations = acquireConfigurationResponse.getCompanionConfigurations();
        for (String str : listZzA) {
            if (companionConfigurations != null) {
                for (AcquireConfigurationResponse.CompanionConfiguration companionConfiguration : companionConfigurations) {
                    if (str.equals(companionConfiguration.getIccid())) {
                        map.put(str, companionConfiguration);
                        break;
                    }
                }
            }
            map.put(str, null);
        }
        return map;
    }

    private zzfea zzm(AcquireConfigurationResponse.CompanionConfiguration companionConfiguration) {
        int serviceStatus = companionConfiguration.getServiceStatus();
        if (ActivationServiceStatus.get(serviceStatus) == ActivationServiceStatus.UNKNOWN) {
            OdsaLog.e("Invalid service status: " + serviceStatus);
            return null;
        }
        int callForkStatus = companionConfiguration.getCallForkStatus();
        FeatureStatus featureStatus = FeatureStatus.get(callForkStatus);
        FeatureStatus featureStatus2 = FeatureStatus.UNKNOWN;
        if (featureStatus == featureStatus2) {
            OdsaLog.e("Invalid call-fork status: " + callForkStatus);
            return null;
        }
        int logSyncStatus = companionConfiguration.getLogSyncStatus();
        if (FeatureStatus.get(logSyncStatus) == featureStatus2) {
            OdsaLog.e("Invalid log-sync status: " + logSyncStatus);
            return null;
        }
        int msgSyncStatus = companionConfiguration.getMsgSyncStatus();
        if (FeatureStatus.get(msgSyncStatus) == featureStatus2) {
            OdsaLog.e("Invalid msg-sync status: " + msgSyncStatus);
            return null;
        }
        zzfea.zza zzaVarZza = zzfea.zza();
        zzaVarZza.zza(companionConfiguration.getIccid());
        zzaVarZza.zzb(zzfev.ALREADY_SUBSCRIBED);
        zzaVarZza.zzc(zzo(ActivationServiceStatus.get(serviceStatus)));
        zzaVarZza.zzd(zzp(FeatureStatus.get(callForkStatus)));
        zzaVarZza.zzf(zzp(FeatureStatus.get(logSyncStatus)));
        zzaVarZza.zze(zzp(FeatureStatus.get(msgSyncStatus)));
        return zzaVarZza.zzg();
    }

    private zzfea zzn(String str) {
        zzfea.zza zzaVarZza = zzfea.zza();
        zzaVarZza.zza(str);
        zzaVarZza.zzb(zzfev.NO_DATA);
        zzaVarZza.zzc(zzfet.NOT_SUBSCRIBED);
        zzfeu zzfeuVar = zzfeu.UNKNOWN;
        zzaVarZza.zzd(zzfeuVar);
        zzaVarZza.zzf(zzfeuVar);
        zzaVarZza.zze(zzfeuVar);
        return zzaVarZza.zzg();
    }

    private zzfet zzo(ActivationServiceStatus activationServiceStatus) {
        return activationServiceStatus == ActivationServiceStatus.ACTIVATED ? zzfet.ACTIVATED : activationServiceStatus == ActivationServiceStatus.ACTIVATING ? zzfet.ACTIVATING : zzfet.DEACTIVATED;
    }

    private zzfeu zzp(FeatureStatus featureStatus) {
        return featureStatus == FeatureStatus.SUPPORTED ? zzfeu.SUPPORT : zzfeu.NOT_SUPPORT;
    }

    private void zzq(zzfeo zzfeoVar, int i, zzfel zzfelVar) {
        Handler handler = this.zzr;
        zzfdn.zza zzaVarZza = zzfdn.zza();
        zzaVarZza.zza(zzfeoVar);
        zzaVarZza.zzb(i);
        zzaVarZza.zzc(zzfelVar);
        handler.obtainMessage(101, 10, 0, zzaVarZza.zzg()).sendToTarget();
        sendEmptyMessage(6);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfik, android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 6 && this.zzt == zzfii.CANCELED) {
            OdsaLog.d("Not processing " + message.what + " as execution is canceled");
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
                        zzq(zzfeo.FAIL, 4001, new zzfel("CheckEligibility", null, null));
                        return;
                    } else {
                        zzb((CheckEligibilityResponse) obj);
                        return;
                    }
                }
                if (i == 10) {
                    Object obj2 = message.obj;
                    if (obj2 == null) {
                        zzq(zzfeo.FAIL, 4001, new zzfel("AcquireConfiguration", null, null));
                        return;
                    } else {
                        zzc((AcquireConfigurationResponse) obj2);
                        return;
                    }
                }
                if (i != 100) {
                    if (i == 13) {
                        zzq(zzfeo.FAIL, 4002, new zzfel("AcquireConfiguration", null, null));
                        return;
                    } else {
                        if (i != 14) {
                            return;
                        }
                        zzq(zzfeo.FAIL, 5000, new zzfel("AcquireConfiguration", null, null));
                        return;
                    }
                }
            }
        }
        zzq(zzfeo.FAIL, 4001, new zzfel("AcquireConfiguration", null, null));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfik
    public Request zza(zzfij zzfijVar) {
        if (!zzg(zzfhd.zza().zzD())) {
            zzq(zzfeo.FAIL, 5000, new zzfel("AcquireConfiguration", null, null));
            return null;
        }
        if (zzfhd.zza().zzA() == null || zzfhd.zza().zzA().isEmpty()) {
            zzq(zzfeo.FAIL, 5000, new zzfel("AcquireConfiguration", null, null));
            return null;
        }
        int i = zzfic.zza[zzfijVar.ordinal()];
        if (i == 1) {
            return new CheckEligibilityRequest(this.zzq, zzfhd.zza().zzD(), zzfhd.zza().zzE(), zzfhd.zza().zzI());
        }
        if (i != 2) {
            return null;
        }
        return new AcquireConfigurationRequest(this.zzq, zzfhd.zza().zzD());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfik
    public void zzb(CheckEligibilityResponse checkEligibilityResponse) {
        if (this.zzt == zzfii.CANCELED) {
            OdsaLog.e("Response received after timeout. Ignore");
            return;
        }
        if (checkEligibilityResponse == null) {
            OdsaLog.e("Invalid response received");
            zzq(zzfeo.FAIL, 4001, new zzfel("CheckEligibility", null, null));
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
                zzq(zzfeo.FAIL, 4001, new zzfel("CheckEligibility", String.valueOf(result), null));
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
            zzq(zzfeo.FAIL, 3010, new zzfel("CheckEligibility", null, null));
            return;
        }
        Handler handler = this.zzr;
        zzfdn.zza zzaVarZza = zzfdn.zza();
        zzaVarZza.zza(zzfeo.FAIL);
        zzaVarZza.zzb(3010);
        zzaVarZza.zze(zzk(checkEligibilityResponse.getNotEnabledContentType(), checkEligibilityResponse.getNotEnabledUrl(), checkEligibilityResponse.getNotEnabledUserData()));
        zzaVarZza.zzc(new zzfel("CheckEligibility", null, null));
        handler.obtainMessage(101, 10, 0, zzaVarZza.zzg()).sendToTarget();
        sendEmptyMessage(6);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfik
    public void zzc(AcquireConfigurationResponse acquireConfigurationResponse) {
        zzfea zzfeaVarZzn;
        if (this.zzt == zzfii.CANCELED) {
            OdsaLog.e("Response received after timeout. Ignore");
            return;
        }
        if (acquireConfigurationResponse == null) {
            OdsaLog.e("Invalid response received");
            zzq(zzfeo.FAIL, 4001, new zzfel("AcquireConfiguration", null, null));
            return;
        }
        int result = acquireConfigurationResponse.getResult();
        Result result2 = Result.get(result);
        Objects.toString(result2);
        OdsaLog.d("Result: ".concat(String.valueOf(result2)));
        if (result != Result.SUCCESS.getValue()) {
            zzq(zzfeo.FAIL, 4001, new zzfel("AcquireConfiguration", String.valueOf(result), null));
            return;
        }
        HashMap<String, AcquireConfigurationResponse.CompanionConfiguration> mapZzl = zzl(acquireConfigurationResponse);
        ArrayList arrayList = new ArrayList();
        for (String str : mapZzl.keySet()) {
            AcquireConfigurationResponse.CompanionConfiguration companionConfiguration = mapZzl.get(str);
            if (companionConfiguration != null) {
                zzfeaVarZzn = zzm(companionConfiguration);
                if (zzfeaVarZzn == null) {
                    zzq(zzfeo.FAIL, 4001, new zzfel("AcquireConfiguration", null, null));
                    return;
                }
            } else {
                zzfeaVarZzn = zzn(str);
            }
            arrayList.add(zzfeaVarZzn);
        }
        Handler handler = this.zzr;
        zzfdn.zza zzaVarZza = zzfdn.zza();
        zzaVarZza.zza(zzfeo.SUCCESS);
        zzaVarZza.zzb(1000);
        zzaVarZza.zzd(arrayList);
        zzaVarZza.zze(null);
        zzaVarZza.zzc(new zzfel("AcquireConfiguration", null, null));
        handler.obtainMessage(101, 10, 0, zzaVarZza.zzg()).sendToTarget();
        sendEmptyMessage(6);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfik
    public void zzd(ManageSubscriptionResponse manageSubscriptionResponse) {
        throw new IllegalStateException("Response for ManageSubscription called from CheckOneNumber!!");
    }
}
