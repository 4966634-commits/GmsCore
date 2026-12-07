package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.text.TextUtils;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.google.android.gms.internal.wear_companion.zzfea;
import com.google.android.gms.internal.wear_companion.zzfew;
import com.google.android.libraries.wear.companion.odsa.flow.ericsson.model.PreActivationWebSheetBody;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.DeviceInstance;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.EsimDevice;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.Euicc;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ManageServiceRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ManageServiceResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.RegisteredDevicesRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.RegisteredDevicesResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ServiceEntitlementStatusRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ServiceInstance;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ServiceItem;
import com.heytap.databaseengine.model.UserInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
public class zzfht extends zzfhp {
    public zzfht(Context context, int i, zzfhd zzfhdVar) {
        super(context, i, zzfhdVar);
        this.mActivationStatusDataList = new ArrayList();
        this.isFailureCase = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int zzcA(List<ServiceInstance> list) {
        Iterator<ServiceInstance> it = list.iterator();
        int state = -1;
        while (it.hasNext()) {
            EsimDevice esimDevice = it.next().getEsimDevice();
            Objects.toString(esimDevice);
            OdsaLog.d("EsimDevice : ".concat(String.valueOf(esimDevice)));
            Euicc euicc = esimDevice.getEuicc();
            OdsaLog.d("euicc state : " + euicc.getState());
            if (euicc.getState() == 3) {
                return 3;
            }
            String iccid = euicc.getIccid();
            if (!TextUtils.isEmpty(iccid) && zzfhd.zza().zzA() != null) {
                for (String str : zzfhd.zza().zzA()) {
                    if (iccid.equals(zzcE(str))) {
                        OdsaLog.d("matched euicc state : " + euicc.getState());
                        if (euicc.getState() == 1) {
                            this.mActivationStatusDataList.add(zzk(2, str));
                        } else if (euicc.getState() == 2) {
                            this.mActivationStatusDataList.add(zzk(3, str));
                        }
                        if (state != 1) {
                            OdsaLog.d("updated euicc state : " + euicc.getState());
                            state = euicc.getState();
                        }
                    }
                }
            }
        }
        return state;
    }

    private int zzcB(ManageServiceResponse manageServiceResponse) {
        EsimDevice esimDevice = manageServiceResponse.getServiceInstance().getEsimDevice();
        Objects.toString(esimDevice);
        OdsaLog.d("EsimDevice : ".concat(String.valueOf(esimDevice)));
        int state = -1;
        if (esimDevice != null && esimDevice.getEid().equals(zzfhd.zza().zzz())) {
            Euicc euicc = esimDevice.getEuicc();
            OdsaLog.d("euicc state : " + euicc.getState());
            if (euicc.getState() == 3) {
                return 3;
            }
            String iccid = euicc.getIccid();
            if (!TextUtils.isEmpty(iccid) && zzfhd.zza().zzA() != null) {
                Iterator<String> it = zzfhd.zza().zzA().iterator();
                while (it.hasNext()) {
                    if (iccid.equals(zzcE(it.next())) && state != 1) {
                        OdsaLog.d("matched euicc state : " + euicc.getState());
                        state = euicc.getState();
                    }
                }
            }
        }
        return state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzcC(List<ServiceInstance> list) {
        if (zzfhd.zza().zzA() == null) {
            OdsaLog.d("no installed profile");
            sendResponse(zzfeo.SUCCESS, 1013);
            return;
        }
        int i = -1;
        for (String str : zzfhd.zza().zzA()) {
            int i2 = 5;
            int iZzcD = (list == null || list.isEmpty()) ? 5 : zzcD(list, str);
            if (iZzcD == 5) {
                this.isFailureCase = true;
            } else {
                i2 = iZzcD;
            }
            this.mActivationStatusDataList.add(zzk(i2, str));
            i = iZzcD;
        }
        if (this.isFailureCase || i == 6) {
            this.mFlowHandler.sendEmptyMessage(13);
        } else {
            sendResponse(zzfeo.SUCCESS, 1000);
        }
    }

    private int zzcD(List<ServiceInstance> list, String str) {
        String strZzcE = zzcE(str);
        for (ServiceInstance serviceInstance : list) {
            if (serviceInstance.getEsimDevice() != null) {
                EsimDevice esimDevice = serviceInstance.getEsimDevice();
                OdsaLog.d("esimDevice - mode: " + esimDevice.getMode() + "- eid: " + esimDevice.getEid());
                if (esimDevice.getEid().equals(zzfhd.zza().zzz()) && esimDevice.getEuicc() != null) {
                    Euicc euicc = esimDevice.getEuicc();
                    int state = euicc.getState();
                    OdsaLog.d("esimDeive - state: " + state);
                    String iccid = euicc.getIccid();
                    if (state == 3) {
                        return 6;
                    }
                    if (state == 5) {
                        if (!strZzcE.equals(zzcE(iccid))) {
                            OdsaLog.d("transfer case");
                        }
                        state = 5;
                    }
                    if (strZzcE.equals(zzcE(iccid))) {
                        if (state == 1) {
                            return 2;
                        }
                        if (state == 2) {
                            return 3;
                        }
                        return state != 5 ? 5 : 7;
                    }
                }
            }
        }
        return 6;
    }

    private String zzcE(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        if (str.length() != 20 || !str.endsWith(UserInfo.SEX_FEMALE)) {
            return str;
        }
        OdsaLog.d("remove last padding F");
        return str.substring(0, 19);
    }

    private List<String> zzcF(List<String> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.length() == 20 && str.endsWith(UserInfo.SEX_FEMALE)) {
                OdsaLog.d("remove last padding F");
                arrayList.add(str.substring(0, 19));
            } else {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<ServiceInstance> zzcz(RegisteredDevicesResponse registeredDevicesResponse) {
        List<DeviceInstance> deviceInfos = registeredDevicesResponse.getDeviceInfos();
        ArrayList arrayList = new ArrayList();
        if (deviceInfos == null) {
            OdsaLog.d("no deviceInstances");
            return arrayList;
        }
        Iterator<DeviceInstance> it = deviceInfos.iterator();
        while (it.hasNext()) {
            List<ServiceInstance> serviceInstances = it.next().getServiceInstances();
            if (serviceInstances != null) {
                for (ServiceInstance serviceInstance : serviceInstances) {
                    EsimDevice esimDevice = serviceInstance.getEsimDevice();
                    if (esimDevice != null && esimDevice.getEid().equals(zzfhd.zza().zzz())) {
                        arrayList.add(serviceInstance);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfhp
    public void zzb() {
        try {
            this.zza.zzj(ServiceEntitlementStatusRequest.make(zzfit.zzl(), zzi(zzfit.zzl()), zzfhd.zza().zzu()), new zzfhq(this));
        } catch (Exception e) {
            OdsaLog.d("ServiceEntitlementStatusRequest is not valid : ".concat(String.valueOf(e.getMessage())));
            zzfel zzfelVar = new zzfel();
            this.mEsErrorCode = zzfelVar;
            zzfelVar.zze(zzfjm.zzk);
            this.mEsErrorCode.zzg(e.getMessage());
            sendResponse(zzfeo.FAIL, 5000);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfhp
    public void zzd() {
        zzfhr zzfhrVar = new zzfhr(this);
        try {
            this.mActivationStatusDataList.clear();
            this.zza.zzi(RegisteredDevicesRequest.make(zzfit.zzl(), zzi(zzfit.zzl()), zzfhd.zza().zzu(), Arrays.asList(zzfhd.zza().zzz())), zzfhrVar);
        } catch (Exception e) {
            OdsaLog.d("RegisteredDevicesRequest is not valid : ".concat(String.valueOf(e.getMessage())));
            zzfel zzfelVar = new zzfel();
            this.mEsErrorCode = zzfelVar;
            zzfelVar.zze(zzfjm.zzi);
            this.mEsErrorCode.zzg(e.getMessage());
            sendResponse(zzfeo.FAIL, 5000);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfhp
    public void zze(ManageServiceResponse manageServiceResponse) {
        int iZzcB = zzcB(manageServiceResponse);
        if (iZzcB == 0 || iZzcB == 4) {
            sendResponse(zzfeo.FAIL, 4010);
            return;
        }
        if (iZzcB == 5) {
            sendResponse(zzfeo.FAIL, zzfes.zzy);
            return;
        }
        this.mActivationStatusDataList = new ArrayList();
        int i = 0;
        String str = zzfhd.zza().zzA().get(0);
        int responseCode = manageServiceResponse.getResponseCode();
        if (responseCode == 1000) {
            i = 2;
        } else if (responseCode == 1500) {
            i = 3;
        }
        this.mActivationStatusDataList.add(zzk(i, str));
        sendResponse(zzfeo.SUCCESS, 1000);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfhp
    public void zzg() {
        zzfhs zzfhsVar = new zzfhs(this);
        try {
            OdsaLog.d("checkTCcase : " + this.zzd);
            ServiceItem serviceItem = new ServiceItem("esim", true);
            this.mActivationStatusDataList.clear();
            this.zzd = false;
            this.zza.zzl(ManageServiceRequest.make(zzfit.zzl(), zzi(zzfit.zzl()), zzfjm.zzr, zzfhd.zza().zzu(), zzfhd.zza().zzz(), zzfhd.zza().zzD(), zzl(zzcF(zzfhd.zza().zzA())), serviceItem), zzfhsVar);
        } catch (Exception e) {
            OdsaLog.d("ForWebSheet - ManageServiceRequest is not valid : ".concat(String.valueOf(e.getMessage())));
            zzfel zzfelVar = new zzfel();
            this.mEsErrorCode = zzfelVar;
            zzfelVar.zze(zzfjm.zzj);
            this.mEsErrorCode.zzg(e.getMessage());
            sendResponse(zzfeo.FAIL, 5000);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfhp
    public void zzh(String str) {
        HashMap<String, String> map = new HashMap<>();
        map.put("Content-type", FileSyncModel.JsonMime);
        map.put("Accept", "text/html");
        PreActivationWebSheetBody preActivationWebSheetBody = new PreActivationWebSheetBody(str, zzfhd.zza().zzz(), zzfhd.zza().zzE(), zzfhd.zza().zzD(), zzl(zzfhd.zza().zzA()), zzfhd.zza().zzH());
        zzjal zzjalVar = new zzjal();
        String managementWebSheetUrl = this.mUIMediatorRequest == 15 ? this.zzb.getManagementWebSheetUrl() : this.zzb.getWebSheetPreActivationUrl();
        zzfew.zza zzaVarZza = zzfew.zza();
        zzaVarZza.zza(zzfem.POST);
        zzaVarZza.zzc(map);
        zzaVarZza.zzb(managementWebSheetUrl);
        zzaVarZza.zzd(zzjalVar.zzd(preActivationWebSheetBody));
        this.mWebViewData = zzaVarZza.zzf();
        this.mProvisioningRequired = false;
        sendResponse(this.isFailureCase ? zzfeo.FAIL : zzfeo.SUCCESS, 1003);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfhp
    public zzfea zzk(int i, String str) {
        zzfea.zza zzaVarZza = zzfea.zza();
        zzfeu zzfeuVar = zzfeu.UNKNOWN;
        zzaVarZza.zzd(zzfeuVar);
        zzaVarZza.zzf(zzfeuVar);
        zzaVarZza.zze(zzfeuVar);
        zzaVarZza.zza(str);
        zzfea zzfeaVarZzg = zzaVarZza.zzg();
        if (i == 2) {
            zzfeaVarZzg.zzc(zzfev.ALREADY_SUBSCRIBED);
            zzfeaVarZzg.zzd(zzfet.ACTIVATED);
            if (zzfhd.zza().zzal()) {
                zzfeaVarZzg.zze(zzfeu.SUPPORT);
            }
            if (zzfhd.zza().zzam()) {
                zzfeaVarZzg.zzf(zzfeu.SUPPORT);
            }
            if (!zzfhd.zza().zzan()) {
                return zzfeaVarZzg;
            }
            zzfeaVarZzg.zzg(zzfeu.SUPPORT);
            return zzfeaVarZzg;
        }
        if (i == 3) {
            zzfeaVarZzg.zzc(zzfev.ALREADY_SUBSCRIBED);
            zzfeaVarZzg.zzd(zzfet.ACTIVATING);
            return zzfeaVarZzg;
        }
        if (i == 5 || i == 4) {
            zzfeaVarZzg.zzc(zzfev.NO_DATA);
            zzfeaVarZzg.zzd(zzfet.NOT_SUBSCRIBED);
            return zzfeaVarZzg;
        }
        if (i == 6) {
            zzfea.zza zzaVarZza2 = zzfea.zza();
            zzaVarZza2.zzb(zzfev.NEED_TO_SUBSCRIBE);
            zzaVarZza2.zzc(zzfet.DEACTIVATED);
            zzfeu zzfeuVar2 = zzfeu.NOT_SUPPORT;
            zzaVarZza2.zzd(zzfeuVar2);
            zzaVarZza2.zzf(zzfeuVar2);
            zzaVarZza2.zze(zzfeuVar2);
            zzaVarZza2.zza(str);
            return zzaVarZza2.zzg();
        }
        if (i != 7) {
            return zzfeaVarZzg;
        }
        zzfea.zza zzaVarZza3 = zzfea.zza();
        zzaVarZza3.zzb(zzfev.NO_REUSE);
        zzaVarZza3.zzc(zzfet.DEACTIVATED);
        zzfeu zzfeuVar3 = zzfeu.NOT_SUPPORT;
        zzaVarZza3.zzd(zzfeuVar3);
        zzaVarZza3.zzf(zzfeuVar3);
        zzaVarZza3.zze(zzfeuVar3);
        zzaVarZza3.zza(str);
        return zzaVarZza3.zzg();
    }
}
