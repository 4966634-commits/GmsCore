package com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_13;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.internal.wear_companion.zzfdt;
import com.google.android.gms.internal.wear_companion.zzfec;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfit;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzfkg;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.AcquireConfigurationRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.CheckEligibilityRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.ManageServiceRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.ManageSubscriptionRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;

/* loaded from: classes4.dex */
public class FlowSamsung extends com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_12.FlowSamsung {
    public static final zzfkg VERSION = new zzfkg("1.13");

    public FlowSamsung(Context context, int i, zzfhd zzfhdVar) {
        this(context, i, zzfhdVar, VERSION);
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public zzjxu<Rcc14Response> checkEligibilityCallback() {
        OdsaLog.d("SAMSUNG - v1_13/FlowSamsung");
        return new zza(this);
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public AcquireConfigurationRequest createAcquireConfigurationRequest(boolean z) throws IllegalArgumentException {
        AcquireConfigurationRequest.Builder builder = new AcquireConfigurationRequest.Builder();
        builder.setVers(Integer.valueOf(zzfhd.zza().zzaj()));
        builder.setTerminalId(zzfhd.zza().zzu());
        builder.setSubscriptionId(this.mSubscriptionId);
        builder.setTerminalIccid(this.mTerminal_iccid);
        builder.setTerminalImsi(this.mTerminal_Imsi);
        builder.setCompanionTerminalId(zzfhd.zza().zzD());
        builder.setCompanionTerminalVendor(zzfhd.zza().zzF());
        builder.setCompanionTerminalModel(zzfhd.zza().zzE());
        builder.setCompanionTerminalSwVersion(zzfhd.zza().zzG());
        builder.setCompanionCustomName(zzfhd.zza().zzH());
        builder.setToken(zzfit.zzd());
        if (!zzfhd.zza().zzX()) {
            builder.setCompanionTerminalIccids(zzfhd.zza().zzA());
        }
        AcquireConfigurationRequest acquireConfigurationRequestBuild = builder.build();
        acquireConfigurationRequestBuild.isValid();
        return acquireConfigurationRequestBuild;
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public CheckEligibilityRequest createCheckEligibilityRequest() throws IllegalArgumentException {
        String str;
        this.mCompanionAppEligibility = 2;
        CheckEligibilityRequest.Builder builder = new CheckEligibilityRequest.Builder();
        builder.setVers(Integer.valueOf(zzfhd.zza().zzaj()));
        builder.setTerminalId(zzfhd.zza().zzu());
        builder.setSubscriptionId(this.mSubscriptionId);
        builder.setTerminalIccid(this.mTerminal_iccid);
        builder.setTerminalImsi(this.mTerminal_Imsi);
        builder.setCompanionTerminalId(zzfhd.zza().zzD());
        builder.setCompanionTerminalVendor(zzfhd.zza().zzF());
        builder.setCompanionTerminalModel(zzfhd.zza().zzE());
        builder.setCompanionTerminalSwVersion(zzfhd.zza().zzG());
        builder.setCompanionCustomName(zzfhd.zza().zzH());
        builder.setToken(zzfit.zzd());
        if (zzfhd.zza().zzat() == 2) {
            str = zzfit.zzq().get(zzfhd.zza().zzO());
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            builder.setNotifClient(zzfjs.zzR);
            builder.setNotifAction(2);
            builder.setNotifToken(str);
        }
        if (!zzfhd.zza().zzX()) {
            builder.setCompanionTerminalIccids(zzfhd.zza().zzA());
        }
        builder.build().isValid();
        return builder.build();
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_12.FlowSamsung, com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public ManageServiceRequest createManageServiceRequest() throws IllegalArgumentException {
        ManageServiceRequest.Builder builder = new ManageServiceRequest.Builder();
        builder.setVers(Integer.valueOf(zzfhd.zza().zzaj()));
        builder.setOperationType(10);
        builder.setTerminalId(zzfhd.zza().zzu());
        builder.setSubscriptionId(this.mSubscriptionId);
        builder.setTerminalIccid(this.mTerminal_iccid);
        builder.setTerminalImsi(this.mTerminal_Imsi);
        builder.setCompanionTerminalId(zzfhd.zza().zzD());
        builder.setCompanionTerminalVendor(zzfhd.zza().zzF());
        builder.setCompanionTerminalModel(zzfhd.zza().zzE());
        builder.setCompanionTerminalIccids(zzfhd.zza().zzA());
        builder.setCompanionTerminalSwVersion(zzfhd.zza().zzG());
        builder.setCompanionCustomName(zzfhd.zza().zzH());
        builder.setCompanionDeviceService(this.mCompanionServiceType);
        builder.setToken(zzfit.zzd());
        ManageServiceRequest manageServiceRequestBuild = builder.build();
        manageServiceRequestBuild.isValid();
        return manageServiceRequestBuild;
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public ManageSubscriptionRequest createManageSubscriptionRequest() throws IllegalArgumentException {
        int i = zzfhd.zza().zzaB() == zzfec.UNSUBSCRIBE ? 1 : zzfhd.zza().zzaB() == zzfec.CHANGE_SUBSCRIPTION ? 2 : 0;
        ManageSubscriptionRequest.Builder builder = new ManageSubscriptionRequest.Builder();
        builder.setOperationType(Integer.valueOf(i));
        builder.setVers(Integer.valueOf(zzfhd.zza().zzaj()));
        builder.setTerminalId(zzfhd.zza().zzu());
        builder.setSubscriptionId(this.mSubscriptionId);
        builder.setTerminalIccid(this.mTerminal_iccid);
        builder.setTerminalImsi(this.mTerminal_Imsi);
        builder.setEid(zzfhd.zza().zzz());
        builder.setCompanionTerminalId(zzfhd.zza().zzD());
        builder.setCompanionTerminalVendor(zzfhd.zza().zzF());
        builder.setCompanionTerminalModel(zzfhd.zza().zzE());
        builder.setCompanionTerminalIccids(zzfhd.zza().zzA());
        builder.setCompanionTerminalSwVersion(zzfhd.zza().zzG());
        builder.setCompanionCustomName(zzfhd.zza().zzH());
        builder.setToken(zzfit.zzd());
        ManageSubscriptionRequest manageSubscriptionRequestBuild = builder.build();
        manageSubscriptionRequestBuild.isValid();
        return manageSubscriptionRequestBuild;
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public void refreshPushToken() {
        OdsaLog.d("send checkEligibility for refreshPushToken");
        checkEligible();
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung, com.google.android.gms.internal.wear_companion.zzfgz
    public void registerPushToken(zzfdt zzfdtVar) {
        if (zzfdtVar == null) {
            refreshPushToken();
        } else {
            this.mUIMediatorRequest = 19;
            this.mFlowHandler.obtainMessage(18, zzfdtVar).sendToTarget();
        }
    }

    public FlowSamsung(Context context, int i, zzfhd zzfhdVar, zzfkg zzfkgVar) {
        super(context, i, zzfhdVar, zzfkgVar);
    }
}
