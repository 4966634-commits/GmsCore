package com.google.android.libraries.wear.companion.odsa.flow.mnoe.api;

import android.os.Build;
import com.google.android.gms.internal.wear_companion.zzfir;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzjbp;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes4.dex */
public class CheckEligibilityRequest extends Request {
    public static final String OPERATION_CHECK_ELIGIBILITY = "CheckEligibility";

    @zzjbp(zza = "companion_terminal_id")
    String mCompanionTerminalId;

    @zzjbp(zza = "companion_terminal_model")
    String mCompanionTerminalModel;

    @zzjbp(zza = "companion_terminal_vendor")
    String mCompanionTerminalVendor;

    @zzjbp(zza = "terminal_sim_slot_index")
    int mTerminalSimSlotIndex;

    @zzjbp(zza = zzfjs.zzaD)
    final String mOperation = "CheckEligibility";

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

    public CheckEligibilityRequest(int i, String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("companionTerminalId is marked non-null but is null");
        }
        if (str2 == null) {
            throw new NullPointerException("companionTerminalModel is marked non-null but is null");
        }
        if (str3 == null) {
            throw new NullPointerException("vendorName is marked non-null but is null");
        }
        this.mTerminalSimSlotIndex = i;
        this.mCompanionTerminalId = str;
        this.mCompanionTerminalVendor = str3;
        this.mCompanionTerminalModel = str2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("");
        if (OdsaLog.isShipBuild()) {
            sb.append("[CEReq:CheckEligibility|CompanionDevice|");
            sb.append(this.mVersion + "|");
            sb.append(String.valueOf(this.mTerminalVendor).concat("|"));
            sb.append(String.valueOf(this.mTerminalModel).concat("|"));
            sb.append(String.valueOf(this.mTerminalSwVersion).concat("|"));
            sb.append(this.mTerminalSimSlotIndex + "|");
            sb.append(String.valueOf(zzfir.zza(this.mCompanionTerminalId, true)).concat("|"));
            sb.append(String.valueOf(this.mCompanionTerminalVendor).concat("|"));
            sb.append(String.valueOf(this.mCompanionTerminalModel).concat("]"));
        } else {
            sb.append("\n.--[ CheckEligibility Request ]---------------------------\n| Operation ---------------: CheckEligibility\n| App ---------------------: CompanionDevice\n");
            sb.append("| Version -----------------: " + this.mVersion + "\n");
            sb.append("| Terminal Vendor ---------: " + this.mTerminalVendor + "\n");
            sb.append("| Terminal Model ----------: " + this.mTerminalModel + "\n");
            sb.append("| Terminal Sw Version -----: " + this.mTerminalSwVersion + "\n");
            sb.append("| Terminal Sim Slot Index -: " + this.mTerminalSimSlotIndex + "\n");
            sb.append("| Companion Terminal Id ---: " + this.mCompanionTerminalId + "\n");
            sb.append("| Companion Terminal Vendor: " + this.mCompanionTerminalVendor + "\n");
            sb.append("| Companion Terminal Model : " + this.mCompanionTerminalModel + "\n");
            sb.append("'---------------------------------------------------------\n\n");
        }
        return sb.toString();
    }
}
