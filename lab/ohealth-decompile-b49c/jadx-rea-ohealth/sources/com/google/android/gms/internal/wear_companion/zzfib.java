package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.gms.internal.wear_companion.zzfdl;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.AcquireConfigurationResponse;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.CheckEligibilityRequest;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.CheckEligibilityResponse;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.ManageSubscriptionResponse;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.Request;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.CompanionAppEligibility;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.Result;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.util.Objects;

/* loaded from: classes3.dex */
public class zzfib extends zzfik {
    public zzfib(Context context, int i, Looper looper, Handler handler, zzfhz zzfhzVar) {
        super(context, i, looper, handler, zzfhzVar);
    }

    private void zzl(zzfeo zzfeoVar, int i, zzfel zzfelVar) {
        Handler handler = this.zzr;
        zzfdl.zza zzaVarZza = zzfdl.zza();
        zzaVarZza.zza(zzfeoVar);
        zzaVarZza.zzb(i);
        zzaVarZza.zzd(zzfelVar);
        handler.obtainMessage(101, 14, 0, zzaVarZza.zze()).sendToTarget();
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
                if (i != 100) {
                    if (i == 13) {
                        zzl(zzfeo.FAIL, 4002, new zzfel("CheckEligibility", null, null));
                        return;
                    } else {
                        if (i != 14) {
                            return;
                        }
                        zzl(zzfeo.FAIL, 5000, new zzfel("CheckEligibility", null, null));
                        return;
                    }
                }
            }
        }
        zzl(zzfeo.FAIL, 4001, new zzfel("CheckEligibility", null, null));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfik
    public Request zza(zzfij zzfijVar) {
        if (!zzg(zzfhd.zza().zzD(), zzfhd.zza().zzE())) {
            zzl(zzfeo.FAIL, 5000, new zzfel("CheckEligibility", null, null));
            return null;
        }
        if (zzfia.zza[zzfijVar.ordinal()] != 1) {
            return null;
        }
        return new CheckEligibilityRequest(this.zzq, zzfhd.zza().zzD(), zzfhd.zza().zzE(), zzfhd.zza().zzI());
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
            zzl(zzfeo.SUCCESS, 3011, new zzfel("CheckEligibility", null, null));
            return;
        }
        if (TextUtils.isEmpty(checkEligibilityResponse.getNotEnabledUrl())) {
            zzl(zzfeo.FAIL, 3010, new zzfel("CheckEligibility", null, null));
            return;
        }
        Handler handler = this.zzr;
        zzfdl.zza zzaVarZza = zzfdl.zza();
        zzaVarZza.zza(zzfeo.FAIL);
        zzaVarZza.zzb(3010);
        zzaVarZza.zzc(zzk(checkEligibilityResponse.getNotEnabledContentType(), checkEligibilityResponse.getNotEnabledUrl(), checkEligibilityResponse.getNotEnabledUserData()));
        zzaVarZza.zzd(new zzfel("CheckEligibility", null, null));
        handler.obtainMessage(101, 14, 0, zzaVarZza.zze()).sendToTarget();
        sendEmptyMessage(6);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfik
    public void zzc(AcquireConfigurationResponse acquireConfigurationResponse) {
        throw new IllegalStateException("Response for AcquireConfiguration called from CheckEligibleOnly!!");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfik
    public void zzd(ManageSubscriptionResponse manageSubscriptionResponse) {
        throw new IllegalStateException("Response for ManageSubscription called from CheckEligibleOnly!!");
    }
}
