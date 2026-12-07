package com.google.android.libraries.wear.companion.odsa.flow.mnoe.api;

import android.os.Build;
import com.google.android.gms.internal.wear_companion.zzfir;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzjbp;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes4.dex */
public class ManageSubscriptionRequest extends Request {
    public static final String OPERATION_MANAGE_SUBSCRIPTION = "ManageSubscription";

    @zzjbp(zza = "companion_iccids")
    String[] mCompanionIccids;

    @zzjbp(zza = "companion_terminal_id")
    String mCompanionTerminalId;

    @zzjbp(zza = "companion_terminal_model")
    String mCompanionTerminalModel;

    @zzjbp(zza = "companion_terminal_vendor")
    String mCompanionTerminalVendor;

    @zzjbp(zza = "eid")
    String mEid;

    @zzjbp(zza = "operation_type")
    int mOperationType;

    @zzjbp(zza = "terminal_sim_slot_index")
    int mTerminalSimSlotIndex;

    @zzjbp(zza = zzfjs.zzaD)
    final String mOperation = "ManageSubscription";

    @zzjbp(zza = zzfjs.zzaA)
    final String mApp = "CompanionDevice";

    @zzjbp(zza = "vers")
    int mVersion = 1;

    @zzjbp(zza = "terminal_vendor")
    String mTerminalVendor = Build.MANUFACTURER;

    @zzjbp(zza = "terminal_model")
    String mTerminalModel = Build.MODEL;

    @zzjbp(zza = "terminal_sw_version")
    String mTerminalSwVersion = Build.VERSION.RELEASE;

    public ManageSubscriptionRequest(int i, int i2, String str, String str2, String[] strArr, String str3, String str4) {
        if (str == null) {
            throw new NullPointerException("companionTerminalId is marked non-null but is null");
        }
        if (str2 == null) {
            throw new NullPointerException("companionTerminalModel is marked non-null but is null");
        }
        if (strArr == null) {
            throw new NullPointerException("companionIccids is marked non-null but is null");
        }
        if (str3 == null) {
            throw new NullPointerException("vendorName is marked non-null but is null");
        }
        if (str4 == null) {
            throw new NullPointerException("eid is marked non-null but is null");
        }
        this.mOperationType = i;
        this.mTerminalSimSlotIndex = i2;
        this.mCompanionTerminalId = str;
        this.mCompanionTerminalVendor = str3;
        this.mCompanionTerminalModel = str2;
        this.mCompanionIccids = strArr;
        this.mEid = str4;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("");
        int i = 0;
        if (OdsaLog.isShipBuild()) {
            sb.append("[MSReq:ManageSubscription|CompanionDevice|");
            sb.append(this.mOperationType + "|");
            sb.append(this.mVersion + "|");
            sb.append(this.mTerminalSimSlotIndex + "|");
            sb.append(String.valueOf(this.mTerminalVendor).concat("|"));
            sb.append(String.valueOf(this.mTerminalModel).concat("|"));
            sb.append(String.valueOf(this.mTerminalSwVersion).concat("|"));
            sb.append(String.valueOf(zzfir.zza(this.mCompanionTerminalId, true)).concat("|"));
            sb.append(String.valueOf(this.mCompanionTerminalVendor).concat("|"));
            sb.append(String.valueOf(this.mCompanionTerminalModel).concat("|"));
            String[] strArr = this.mCompanionIccids;
            if (strArr == null || strArr.length == 0) {
                sb.append("[Iccids:(none)]");
            } else {
                sb.append("[Iccids:");
                String[] strArr2 = this.mCompanionIccids;
                int length = strArr2.length;
                while (i < length) {
                    sb.append(String.valueOf(zzfir.zza(strArr2[i], true)).concat("|"));
                    i++;
                }
                sb.append("]");
            }
            sb.append("|" + zzfir.zza(this.mEid, true) + "]");
        } else {
            sb.append("\n.--[ ManageSubscription Request ]-------------------------\n| Operation ----------------: ManageSubscription\n| App ----------------------: CompanionDevice\n");
            sb.append("| Operation Type -----------: " + this.mOperationType + "\n");
            sb.append("| Version ------------------: " + this.mVersion + "\n");
            sb.append("| Terminal Sim Slot Index --: " + this.mTerminalSimSlotIndex + "\n");
            sb.append("| Terminal Vendor ----------: " + this.mTerminalVendor + "\n");
            sb.append("| Terminal Model -----------: " + this.mTerminalModel + "\n");
            sb.append("| Terminal Sw Version ------: " + this.mTerminalSwVersion + "\n");
            sb.append("| Companion Terminal Id ----: " + this.mCompanionTerminalId + "\n");
            sb.append("| Companion Terminal Vendor : " + this.mCompanionTerminalVendor + "\n");
            sb.append("| Companion Terminal Model -: " + this.mCompanionTerminalModel + "\n");
            sb.append("| Companion Iccids ---------:\n");
            String[] strArr3 = this.mCompanionIccids;
            int length2 = strArr3.length;
            while (i < length2) {
                sb.append("| \t" + strArr3[i] + "\n");
                i++;
            }
            sb.append("| Eid ----------------------: " + this.mEid + "\n");
            sb.append("'---------------------------------------------------------\n\n");
        }
        return sb.toString();
    }
}
