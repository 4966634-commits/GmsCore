package com.google.android.libraries.wear.companion.odsa.flow.mnoe.api;

import com.google.android.gms.internal.wear_companion.zzfir;
import com.google.android.gms.internal.wear_companion.zzjbp;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.CompanionAppEligibility;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.Result;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes4.dex */
public class CheckEligibilityResponse extends Response {

    @zzjbp(zza = "companion_app_eligibility")
    int mCompanionAppEligibility;

    @zzjbp(zza = "companion_device_services")
    String mCompanionDeviceServices;

    @zzjbp(zza = "not_enabled_content_type")
    String mNotEnabledContentType;

    @zzjbp(zza = "not_enabled_url")
    String mNotEnabledUrl;

    @zzjbp(zza = "not_enabled_user_data")
    String mNotEnabledUserData;

    @zzjbp(zza = "result")
    int mResult;

    public int getCompanionAppEligibility() {
        return this.mCompanionAppEligibility;
    }

    public String getCompanionDeviceServices() {
        return this.mCompanionDeviceServices;
    }

    public String getNotEnabledContentType() {
        return this.mNotEnabledContentType;
    }

    public String getNotEnabledUrl() {
        return this.mNotEnabledUrl;
    }

    public String getNotEnabledUserData() {
        return this.mNotEnabledUserData;
    }

    public int getResult() {
        return this.mResult;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("");
        if (OdsaLog.isShipBuild()) {
            sb.append("[CERes:");
            sb.append(this.mResult + "|");
            sb.append(this.mCompanionAppEligibility + "|");
            sb.append(String.valueOf(zzfir.zza(this.mNotEnabledUrl, false)).concat("|"));
            sb.append(String.valueOf(zzfir.zza(this.mNotEnabledUserData, false)).concat("|"));
            sb.append(String.valueOf(zzfir.zza(this.mNotEnabledContentType, false)).concat("|"));
            sb.append(String.valueOf(this.mCompanionDeviceServices).concat("]"));
        } else {
            sb.append("\n.--[ CheckEligibility Response ]--------------------------\n");
            sb.append("| Result ------------------: " + Result.get(this.mResult) + "\n");
            sb.append("| Companion App Eligibility: " + CompanionAppEligibility.get(this.mCompanionAppEligibility) + "\n");
            sb.append("| Not Enabled Url ---------: " + this.mNotEnabledUrl + "\n");
            sb.append("| Not Enabled User Data ---: " + this.mNotEnabledUserData + "\n");
            sb.append("| Not Enabled Content Type : " + this.mNotEnabledContentType + "\n");
            sb.append("| Companion Device Services: " + this.mCompanionDeviceServices + "\n");
            sb.append("'---------------------------------------------------------\n\n");
        }
        return sb.toString();
    }
}
