package com.google.android.libraries.wear.companion.odsa.flow.samsung.v5_00;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzfdi;
import com.google.android.gms.internal.wear_companion.zzfea;
import com.google.android.gms.internal.wear_companion.zzfec;
import com.google.android.gms.internal.wear_companion.zzfet;
import com.google.android.gms.internal.wear_companion.zzfeu;
import com.google.android.gms.internal.wear_companion.zzfev;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfhf;
import com.google.android.gms.internal.wear_companion.zzfhg;
import com.google.android.gms.internal.wear_companion.zzfit;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzfkg;
import com.google.android.gms.internal.wear_companion.zzfkj;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung;
import com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_13.FlowSamsung;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.AcquireConfigurationRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.ManageSubscriptionRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class FlowTS43 extends FlowSamsung {
    public static final String TS43_IMSI_NAI = "nai";
    public static final String TS43_IMSI_NONE = "none";
    public static final String TS43_IMSI_PLAIN = "plain";
    public static final zzfkg VERSION = new zzfkg("5.00");

    public FlowTS43(Context context, int i, zzfhd zzfhdVar, zzfkg zzfkgVar) {
        super(context, i, zzfhdVar, zzfkgVar);
        if ("none".equals(zzfhd.zza().zzae())) {
            OdsaLog.d("no IMSI for TS43");
            this.mTerminal_Imsi = null;
        } else if (!TS43_IMSI_PLAIN.equals(zzfhd.zza().zzae())) {
            OdsaLog.d("NAI base64 for TS43");
        } else {
            OdsaLog.d("plain IMSI for TS43");
            this.mTerminal_Imsi = this.mTelephonyManagerWrapper.zzb();
        }
    }

    private void fetchCompanionConfigurationCharacteristics(List<Rcc14Response.Characteristic> list) {
        if (list != null) {
            for (Rcc14Response.Characteristic characteristic : list) {
                try {
                    if (zzd.zzc[FlowSamsung.CharacteristicTypes.valueOf(characteristic.getType()).ordinal()] == 1) {
                        fetchDownloadInfo(characteristic.getParms());
                    }
                } catch (IllegalArgumentException unused) {
                    OdsaLog.e("unknown characteristic type : ".concat(String.valueOf(characteristic.getType())));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<zzfea> populateServiceStatusData() {
        ArrayList arrayList = new ArrayList();
        List<zzfhf> listZzaw = zzfhd.zza().zzaw();
        if (listZzaw != null && !listZzaw.isEmpty()) {
            for (zzfhf zzfhfVar : listZzaw) {
                String strNormalizedIccid = normalizedIccid(zzfhfVar.zzb());
                zzfea.zza zzaVarZza = zzfea.zza();
                zzaVarZza.zza(strNormalizedIccid);
                zzaVarZza.zzb(zzfev.NO_DATA);
                zzaVarZza.zzc(zzfet.NOT_SUBSCRIBED);
                zzfeu zzfeuVar = zzfeu.UNKNOWN;
                zzaVarZza.zzd(zzfeuVar);
                zzaVarZza.zze(zzfeuVar);
                zzaVarZza.zzf(zzfeuVar);
                zzfea zzfeaVarZzg = zzaVarZza.zzg();
                if (zzfjs.zzY.equals(zzfhfVar.zzc())) {
                    if (zzfhd.zza().zzal()) {
                        zzfeaVarZzg.zze(zzfeu.SUPPORT);
                    }
                    if (zzfhd.zza().zzam()) {
                        zzfeaVarZzg.zzf(zzfeu.SUPPORT);
                    }
                    if (zzfhd.zza().zzan()) {
                        zzfeaVarZzg.zzg(zzfeu.SUPPORT);
                    }
                }
                int iZzd = zzfhfVar.zzd();
                if (iZzd == 1) {
                    zzfeaVarZzg.zzc(zzfev.ALREADY_SUBSCRIBED);
                    zzfeaVarZzg.zzd(zzfet.ACTIVATED);
                } else if (iZzd == 2) {
                    zzfeaVarZzg.zzc(zzfev.ALREADY_SUBSCRIBED);
                    zzfeaVarZzg.zzd(zzfet.ACTIVATING);
                } else if (iZzd == 3) {
                    zzfeaVarZzg.zzc(zzfev.ALREADY_SUBSCRIBED);
                    zzfeaVarZzg.zzd(zzfet.DEACTIVATED);
                } else if (iZzd == 4) {
                    zzfeaVarZzg.zzc(zzfev.NO_REUSE);
                    zzfeaVarZzg.zzd(zzfet.DEACTIVATED);
                }
                arrayList.add(zzfeaVarZzg);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public zzjxu<Rcc14Response> acquireConfigurationCallback() {
        return new zzc(this);
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public zzjxu<Rcc14Response> acquireConfigurationForSubscriptionCallback() {
        OdsaLog.d("SAMSUNG - v5_00/FlowTS43");
        return new zza(this);
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung, com.google.android.gms.internal.wear_companion.zzfgz
    public void checkDownloadInfo(zzfdi zzfdiVar) {
        this.mUIMediatorRequest = 11;
        this.mFlowHandler.obtainMessage(18, zzfdiVar).sendToTarget();
    }

    public zzfhg compareSecondaryDeviceIccidsTs43() {
        zzfhg zzfhgVar = zzfhg.NOT_SUBSCRIBED;
        if (!zzfhd.zza().zzb()) {
            OdsaLog.d("No Installed Iccid");
            return zzfhgVar;
        }
        OdsaLog.d("eSIM profile is exist");
        List<String> listZzA = zzfhd.zza().zzA();
        List<zzfhf> listZzaw = zzfhd.zza().zzaw();
        for (String str : listZzA) {
            String strNormalizedIccid = normalizedIccid(str);
            for (zzfhf zzfhfVar : listZzaw) {
                if (strNormalizedIccid.equals(normalizedIccid(zzfhfVar.zzb()))) {
                    if (zzfhfVar.zzd() == 1) {
                        OdsaLog.d("Secondary device service is already activated");
                        return zzfhg.ACTIVATED;
                    }
                    if (zzfhfVar.zzd() == 2) {
                        OdsaLog.d("Secondary device service is activating");
                        return zzfhg.ACTIVATING;
                    }
                    if (zzfhfVar.zzd() == 3) {
                        OdsaLog.d("Secondary device service is deactivated");
                        return zzfhg.DEACTIVATED;
                    }
                    if (zzfhfVar.zzd() == 4) {
                        OdsaLog.d("Secondary device service is deactivated no reuse");
                        zzfhd.zza().zzg(str);
                        return zzfhg.DEACTIVATED_NO_REUSE;
                    }
                }
            }
        }
        OdsaLog.d("Installed Iccid is not found from ES");
        return zzfhgVar;
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public List<zzfea> compareServiceConfiguration() {
        if (!zzfhd.zza().zzb()) {
            OdsaLog.d("No Installed Iccid");
            return null;
        }
        OdsaLog.d("eSIM profile is exist");
        ArrayList arrayList = new ArrayList();
        List<String> listZzA = zzfhd.zza().zzA();
        List<zzfhf> listZzaw = zzfhd.zza().zzaw();
        for (String str : listZzA) {
            zzfea.zza zzaVarZza = zzfea.zza();
            zzaVarZza.zza(str);
            zzaVarZza.zzb(zzfev.NO_DATA);
            zzaVarZza.zzc(zzfet.NOT_SUBSCRIBED);
            zzfeu zzfeuVar = zzfeu.UNKNOWN;
            zzaVarZza.zzd(zzfeuVar);
            zzaVarZza.zze(zzfeuVar);
            zzaVarZza.zzf(zzfeuVar);
            zzfea zzfeaVarZzg = zzaVarZza.zzg();
            String strNormalizedIccid = normalizedIccid(str);
            if (listZzaw != null && !listZzaw.isEmpty()) {
                for (zzfhf zzfhfVar : listZzaw) {
                    if (strNormalizedIccid.equals(normalizedIccid(zzfhfVar.zzb()))) {
                        zzfeu zzfeuVar2 = zzfeu.NOT_SUPPORT;
                        zzfeaVarZzg.zze(zzfeuVar2);
                        zzfeaVarZzg.zzf(zzfeuVar2);
                        zzfeaVarZzg.zzg(zzfeuVar2);
                        if (zzfjs.zzY.equals(zzfhfVar.zzc())) {
                            if (zzfhd.zza().zzal()) {
                                zzfeaVarZzg.zze(zzfeu.SUPPORT);
                            }
                            if (zzfhd.zza().zzam()) {
                                zzfeaVarZzg.zzf(zzfeu.SUPPORT);
                            }
                            if (zzfhd.zza().zzan()) {
                                zzfeaVarZzg.zzg(zzfeu.SUPPORT);
                            }
                        }
                        int iZzd = zzfhfVar.zzd();
                        if (iZzd == 1) {
                            zzfeaVarZzg.zzc(zzfev.ALREADY_SUBSCRIBED);
                            zzfeaVarZzg.zzd(zzfet.ACTIVATED);
                        } else if (iZzd == 2) {
                            zzfeaVarZzg.zzc(zzfev.ALREADY_SUBSCRIBED);
                            zzfeaVarZzg.zzd(zzfet.ACTIVATING);
                        } else if (iZzd == 3) {
                            zzfeaVarZzg.zzc(zzfev.ALREADY_SUBSCRIBED);
                            zzfeaVarZzg.zzd(zzfet.DEACTIVATED);
                        } else if (iZzd == 4) {
                            zzfeaVarZzg.zzc(zzfev.NO_REUSE);
                            zzfeaVarZzg.zzd(zzfet.DEACTIVATED);
                        }
                    }
                }
            }
            arrayList.add(zzfeaVarZzg);
        }
        return arrayList;
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_13.FlowSamsung, com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public AcquireConfigurationRequest createAcquireConfigurationRequest(boolean z) throws IllegalArgumentException {
        AcquireConfigurationRequest.Builder builder = new AcquireConfigurationRequest.Builder();
        builder.setVers(Integer.valueOf(zzfhd.zza().zzaj()));
        builder.setTerminalId(zzfhd.zza().zzu());
        builder.setSubscriptionId(this.mSubscriptionId);
        builder.setTerminalImsi(this.mTerminal_Imsi);
        builder.setCompanionTerminalId(zzfhd.zza().zzD());
        builder.setCompanionTerminalVendor(zzfhd.zza().zzF());
        builder.setCompanionTerminalModel(zzfhd.zza().zzE());
        builder.setCompanionTerminalSwVersion(zzfhd.zza().zzG());
        builder.setCompanionCustomName(zzfhd.zza().zzH());
        builder.setEid(zzfhd.zza().zzz());
        builder.setToken(zzfit.zzd());
        if (!zzfhd.zza().zzX()) {
            builder.setCompanionTerminalIccids(zzfhd.zza().zzA());
        }
        AcquireConfigurationRequest acquireConfigurationRequestBuild = builder.build();
        acquireConfigurationRequestBuild.isValid();
        return acquireConfigurationRequestBuild;
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_13.FlowSamsung, com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public ManageSubscriptionRequest createManageSubscriptionRequest() throws IllegalArgumentException {
        int i = zzfhd.zza().zzaB() == zzfec.UNSUBSCRIBE ? 1 : zzfhd.zza().zzaB() == zzfec.CHANGE_SUBSCRIPTION ? 2 : 0;
        ManageSubscriptionRequest.Builder builder = new ManageSubscriptionRequest.Builder();
        builder.setOperationType(Integer.valueOf(i));
        builder.setVers(Integer.valueOf(zzfhd.zza().zzaj()));
        builder.setTerminalId(zzfhd.zza().zzu());
        builder.setSubscriptionId(this.mSubscriptionId);
        builder.setTerminalImsi(this.mTerminal_Imsi);
        builder.setCompanionTerminalId(zzfhd.zza().zzD());
        builder.setEid(zzfhd.zza().zzz());
        builder.setCompanionTerminalIccids(zzfhd.zza().zzA());
        builder.setCompanionDeviceService(this.mCompanionServiceType);
        builder.setCompanionTerminalVendor(zzfhd.zza().zzF());
        builder.setCompanionTerminalModel(zzfhd.zza().zzE());
        builder.setCompanionTerminalSwVersion(zzfhd.zza().zzG());
        builder.setToken(zzfit.zzd());
        builder.setCompanionCustomName(zzfhd.zza().zzH());
        return builder.build();
    }

    public void excludeDeactivatedNoReuseICCID() {
        Iterator<String> it = zzfhd.zza().zzB().iterator();
        while (it.hasNext()) {
            zzfhd.zza().zzf(it.next());
            OdsaLog.d("no reuse ICCID is removed from installed ICCID list");
        }
        zzfhd.zza().zzh();
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public void fetchApplicationCharacteristics(List<Rcc14Response.Characteristic> list) {
        if (list != null) {
            for (Rcc14Response.Characteristic characteristic : list) {
                try {
                    int i = zzd.zzc[FlowSamsung.CharacteristicTypes.valueOf(characteristic.getType()).ordinal()];
                    if (i == 1) {
                        fetchDownloadInfo(characteristic.getParms());
                    } else if (i == 2 && characteristic.getCharacteristics() != null) {
                        for (Rcc14Response.Characteristic characteristic2 : characteristic.getCharacteristics()) {
                            fetchCompanionConfiguration(characteristic2.getParms());
                            fetchCompanionConfigurationCharacteristics(characteristic2.getCharacteristics());
                        }
                    }
                } catch (IllegalArgumentException unused) {
                    OdsaLog.e("unknown characteristic type : ".concat(String.valueOf(characteristic.getType())));
                }
            }
        }
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public void fetchCompanionConfiguration(List<Rcc14Response.Parm> list) throws NumberFormatException {
        if (list == null) {
            OdsaLog.d("Empty CompanionConfiguration");
            return;
        }
        String value = "";
        int i = 0;
        String value2 = "";
        for (Rcc14Response.Parm parm : list) {
            OdsaLog.d("name=\"" + parm.getName() + "\" value=\"" + parm.getValue() + "\"");
            try {
                int i2 = zzd.zzb[FlowSamsung.ResponseParmTypes.valueOf(parm.getName()).ordinal()];
                if (i2 == 1) {
                    value = parm.getValue();
                } else if (i2 == 2) {
                    value2 = parm.getValue();
                } else if (i2 == 3) {
                    i = Integer.parseInt(parm.getValue());
                } else if (i2 == 4) {
                    this.mPollingInterval = Integer.parseInt(parm.getValue());
                }
            } catch (IllegalArgumentException unused) {
                OdsaLog.e("unknown parameter : ".concat(String.valueOf(parm.getName())));
            }
        }
        zzfhf.zza zzaVarZza = zzfhf.zza();
        zzaVarZza.zza(value);
        zzaVarZza.zzb(value2);
        zzaVarZza.zzc(i);
        zzfhd.zza().zzd(zzaVarZza.zzd());
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public void fetchDownloadInfo(List<Rcc14Response.Parm> list) {
        if (list != null) {
            for (Rcc14Response.Parm parm : list) {
                if (FlowSamsung.ResponseParmTypes.valueOf(parm.getName()) == FlowSamsung.ResponseParmTypes.ProfileActivationCode) {
                    try {
                        parm.value = zzfkj.zzg(parm.getValue());
                    } catch (IllegalArgumentException unused) {
                        OdsaLog.d("activation code is not encoded in base64 format : ".concat(String.valueOf(parm.getValue())));
                    }
                }
            }
        }
        super.fetchDownloadInfo(list);
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public String makeSubscriptionUrl() {
        if (this.mSubscriptionServiceUrlParams == null) {
            return this.mSubscriptionServiceUrl;
        }
        return this.mSubscriptionServiceUrl + "?" + this.mSubscriptionServiceUrlParams;
    }

    @Override // com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11.FlowSamsung
    public zzjxu<Rcc14Response> manageSubscriptionCallback() {
        return new zzb(this);
    }
}
