package com.google.android.libraries.wear.companion.odsa.flow.mnoe.api;

import android.os.Build;
import com.google.android.gms.internal.wear_companion.zzfir;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzjbp;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes4.dex */
public class AcquireConfigurationRequest extends Request {
    public static final String OPERATION_ACQUIRE_CONFIGURATION = "AcquireConfiguration";

    @zzjbp(zza = "companion_terminal_id")
    String mCompanionTerminalId;

    @zzjbp(zza = "terminal_sim_slot_index")
    int mTerminalSimSlotIndex;

    @zzjbp(zza = zzfjs.zzaD)
    final String mOperation = "AcquireConfiguration";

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

    public AcquireConfigurationRequest(int i, String str) {
        if (str == null) {
            throw new NullPointerException("companionTerminalId is marked non-null but is null");
        }
        this.mTerminalSimSlotIndex = i;
        this.mCompanionTerminalId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("");
        if (OdsaLog.isShipBuild()) {
            sb.append("[ACReq:AcquireConfiguration|CompanionDevice|");
            sb.append(this.mVersion + "|");
            sb.append(String.valueOf(this.mTerminalVendor).concat("|"));
            sb.append(String.valueOf(this.mTerminalModel).concat("|"));
            sb.append(String.valueOf(this.mTerminalSwVersion).concat("|"));
            sb.append(String.valueOf(zzfir.zza(this.mCompanionTerminalId, true)).concat("|"));
            sb.append(this.mTerminalSimSlotIndex + "]");
        } else {
            sb.append("\n.--[ AcquireConfiguration Request ]-----------------------\n| Operation -------------: AcquireConfiguration\n| App -------------------: CompanionDevice\n");
            sb.append("| Version ---------------: " + this.mVersion + "\n");
            sb.append("| Terminal Vendor -------: " + this.mTerminalVendor + "\n");
            sb.append("| Terminal Model --------: " + this.mTerminalModel + "\n");
            sb.append("| Terminal Sw Version ---: " + this.mTerminalSwVersion + "\n");
            sb.append("| Companion Terminal Id -: " + this.mCompanionTerminalId + "\n");
            sb.append("| Terminal Sim Slot Index: " + this.mTerminalSimSlotIndex + "\n");
            sb.append("'---------------------------------------------------------\n\n");
        }
        return sb.toString();
    }
}
