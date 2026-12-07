package com.google.android.libraries.wear.companion.odsa.flow.mnoe.api;

import com.google.android.gms.internal.wear_companion.zzfir;
import com.google.android.gms.internal.wear_companion.zzjbp;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.ActivationServiceStatus;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.CallFwdStatus;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.FeatureStatus;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.result.Result;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes4.dex */
public class AcquireConfigurationResponse extends Response {

    @zzjbp(zza = "companion_configurations")
    CompanionConfiguration[] mCompanionConfigurations;

    @zzjbp(zza = "result")
    int mResult;

    public static class CompanionConfiguration {

        @zzjbp(zza = "call_fork_status")
        int mCallForkStatus;

        @zzjbp(zza = "call_fwd_status")
        int mCallFwdStatus;

        @zzjbp(zza = "companion_device_service")
        String mCompanionDeviceService;

        @zzjbp(zza = "iccid")
        String mIccid;

        @zzjbp(zza = "log_sync_status")
        int mLogSyncStatus;

        @zzjbp(zza = "msg_sync_status")
        int mMsgSyncStatus;

        @zzjbp(zza = "service_expiration")
        String mServiceExpiration;

        @zzjbp(zza = "service_status")
        int mServiceStatus;

        public int getCallForkStatus() {
            return this.mCallForkStatus;
        }

        public int getCallFwdStatus() {
            return this.mCallFwdStatus;
        }

        public String getCompanionDeviceService() {
            return this.mCompanionDeviceService;
        }

        public String getIccid() {
            return this.mIccid;
        }

        public int getLogSyncStatus() {
            return this.mLogSyncStatus;
        }

        public int getMsgSyncStatus() {
            return this.mMsgSyncStatus;
        }

        public String getServiceExpiration() {
            return this.mServiceExpiration;
        }

        public int getServiceStatus() {
            return this.mServiceStatus;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("");
            if (OdsaLog.isShipBuild()) {
                sb.append("[CC:");
                sb.append(String.valueOf(zzfir.zza(this.mIccid, true)).concat("|"));
                sb.append(String.valueOf(this.mCompanionDeviceService).concat("|"));
                sb.append(this.mServiceStatus + "|");
                sb.append(this.mCallForkStatus + "|");
                sb.append(this.mMsgSyncStatus + "|");
                sb.append(this.mLogSyncStatus + "|");
                sb.append(this.mCallFwdStatus + "|");
                sb.append(String.valueOf(this.mServiceExpiration).concat("]"));
            } else {
                sb.append("| \tIccid ------------------: " + this.mIccid + "\n");
                sb.append("| \tCompanion Device Service: " + this.mCompanionDeviceService + "\n");
                sb.append("| \tService Status ---------: " + ActivationServiceStatus.get(this.mServiceStatus) + "\n");
                sb.append("| \tCall Fork Status -------: " + FeatureStatus.get(this.mCallForkStatus) + "\n");
                sb.append("| \tMsg Sync Status --------: " + FeatureStatus.get(this.mMsgSyncStatus) + "\n");
                sb.append("| \tLog Sync Status --------: " + FeatureStatus.get(this.mLogSyncStatus) + "\n");
                sb.append("| \tCall Fwd Status --------: " + CallFwdStatus.get(this.mCallFwdStatus) + "\n");
                sb.append("| \tService Expiration -----: " + this.mServiceExpiration + "\n");
            }
            return sb.toString();
        }
    }

    public CompanionConfiguration[] getCompanionConfigurations() {
        return this.mCompanionConfigurations;
    }

    public int getResult() {
        return this.mResult;
    }

    public String toString() {
        int length;
        StringBuilder sb = new StringBuilder("");
        int i = 0;
        if (OdsaLog.isShipBuild()) {
            sb.append("[ACRes:");
            sb.append(this.mResult + "|");
            CompanionConfiguration[] companionConfigurationArr = this.mCompanionConfigurations;
            if (companionConfigurationArr == null || (length = companionConfigurationArr.length) == 0) {
                sb.append("[CC:(none)]");
            } else {
                while (i < length) {
                    sb.append(companionConfigurationArr[i]);
                    i++;
                }
            }
            sb.append("]");
        } else {
            sb.append("\n.--[ AcquireConfiguration Response ]----------------------\n");
            sb.append("| Result -----------------: " + Result.get(this.mResult) + "\n");
            CompanionConfiguration[] companionConfigurationArr2 = this.mCompanionConfigurations;
            if (companionConfigurationArr2 == null || companionConfigurationArr2.length == 0) {
                sb.append("| Companion Configurations: (none)\n");
            } else {
                sb.append("| Companion Configurations:\n");
                CompanionConfiguration[] companionConfigurationArr3 = this.mCompanionConfigurations;
                int length2 = companionConfigurationArr3.length;
                while (i < length2) {
                    sb.append(companionConfigurationArr3[i]);
                    sb.append("|\t----\n");
                    i++;
                }
            }
            sb.append("'---------------------------------------------------------\n\n");
        }
        return sb.toString();
    }
}
