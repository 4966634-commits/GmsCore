package com.google.android.libraries.wear.companion.odsa.flow.mnoe.api;

import com.google.android.gms.internal.wear_companion.zzfir;
import com.google.android.gms.internal.wear_companion.zzjbp;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.Result;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.SubscriptionResult;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes4.dex */
public class ManageSubscriptionResponse extends Response {

    @zzjbp(zza = "download_info")
    DownloadInfo mDownloadInfo;

    @zzjbp(zza = "result")
    int mResult;

    @zzjbp(zza = "subscription_result")
    int mSubscriptionResult;

    @zzjbp(zza = "subscription_service_content_type")
    String mSubscriptionServiceContentType;

    @zzjbp(zza = "subscription_service_url")
    String mSubscriptionServiceUrl;

    @zzjbp(zza = "subscription_service_user_data")
    String mSubscriptionServiceUserData;

    public static class DownloadInfo {

        @zzjbp(zza = "profile_activation_code")
        String mProfileActivationCode;

        @zzjbp(zza = "profile_iccid")
        String mProfileIccid;

        @zzjbp(zza = "profile_smdp_address")
        String mProfileSmdpAddress;

        public String getProfileActivationCode() {
            return this.mProfileActivationCode;
        }

        public String getProfileIccid() {
            return this.mProfileIccid;
        }

        public String getProfileSmdpAddress() {
            return this.mProfileSmdpAddress;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("");
            if (OdsaLog.isShipBuild()) {
                sb.append("[DI:");
                sb.append(String.valueOf(zzfir.zza(this.mProfileIccid, true)).concat("|"));
                sb.append(String.valueOf(zzfir.zza(this.mProfileSmdpAddress, false)).concat("|"));
                sb.append(String.valueOf(zzfir.zza(this.mProfileActivationCode, true)).concat("]"));
            } else {
                sb.append("| \tProfile Iccid ---------: " + this.mProfileIccid + "\n");
                sb.append("| \tProfile Smdp Address --: " + this.mProfileSmdpAddress + "\n");
                sb.append("| \tProfile Activation Code: " + this.mProfileActivationCode + "\n");
            }
            return sb.toString();
        }
    }

    public DownloadInfo getDownloadInfo() {
        return this.mDownloadInfo;
    }

    public int getResult() {
        return this.mResult;
    }

    public int getSubscriptionResult() {
        return this.mSubscriptionResult;
    }

    public String getSubscriptionServiceContentType() {
        return this.mSubscriptionServiceContentType;
    }

    public String getSubscriptionServiceUrl() {
        return this.mSubscriptionServiceUrl;
    }

    public String getSubscriptionServiceUserData() {
        return this.mSubscriptionServiceUserData;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("");
        if (OdsaLog.isShipBuild()) {
            sb.append("[MSRes:");
            sb.append(this.mResult + "|");
            sb.append(String.valueOf(zzfir.zza(this.mSubscriptionServiceUrl, false)).concat("|"));
            sb.append(String.valueOf(zzfir.zza(this.mSubscriptionServiceUserData, false)).concat("|"));
            sb.append(String.valueOf(zzfir.zza(this.mSubscriptionServiceContentType, false)).concat("|"));
            DownloadInfo downloadInfo = this.mDownloadInfo;
            if (downloadInfo == null) {
                sb.append("[DI:(none)]");
            } else {
                sb.append(downloadInfo);
            }
            sb.append("|" + this.mSubscriptionResult + "]");
        } else {
            sb.append("\n.--[ ManageSubscription Response ]------------------------\n");
            sb.append("| Result --------------------------: " + Result.get(this.mResult) + "\n");
            sb.append("| Subscription Service Url --------: " + this.mSubscriptionServiceUrl + "\n");
            sb.append("| Subscription Service User Data --: " + this.mSubscriptionServiceUserData + "\n");
            sb.append("| Subscription Service Content Type: " + this.mSubscriptionServiceContentType + "\n");
            if (this.mDownloadInfo == null) {
                sb.append("| Download Info -------------------: (none)\n");
            } else {
                sb.append("| Download Info -------------------:\n");
                sb.append(this.mDownloadInfo);
            }
            sb.append("| Subscription Result -------------: " + SubscriptionResult.get(this.mSubscriptionResult) + "\n");
            sb.append("'---------------------------------------------------------\n\n");
        }
        return sb.toString();
    }
}
