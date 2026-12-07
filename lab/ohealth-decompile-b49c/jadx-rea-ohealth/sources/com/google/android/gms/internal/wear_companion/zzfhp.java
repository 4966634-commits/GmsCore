package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.google.android.gms.internal.wear_companion.zzfea;
import com.google.android.gms.internal.wear_companion.zzfew;
import com.google.android.libraries.wear.companion.odsa.flow.ericsson.model.PreActivationWebSheetBody;
import com.google.android.libraries.wear.companion.odsa.flow.ericsson.model.WebSheetInfo;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.AuthorizeDeviceMessage;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.DeviceInstance;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.EapAkaTokenMessage;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.EsimDevice;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.Euicc;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ManagePushTokenRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ManageServiceRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ManageServiceResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.RegisteredDevicesRequest;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.RegisteredDevicesResponse;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.RequestBase;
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
public class zzfhp extends zzfgz {
    protected zzfjq zza;
    protected WebSheetInfo zzb;
    protected int zzc;
    protected boolean zzd;

    public zzfhp(Context context, int i, zzfhd zzfhdVar) {
        super(context, i, zzfhdVar);
        zza(context, zzfhdVar.zzc().getLooper());
    }

    private void zzbb() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Content-type", FileSyncModel.JsonMime);
        map.put("Accept", "text/html");
        zzfew.zza zzaVarZza = zzfew.zza();
        zzaVarZza.zza(zzfem.GET);
        zzaVarZza.zzc(map);
        zzaVarZza.zzb(this.zzb.getTcUrl());
        this.mWebViewData = zzaVarZza.zzf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzbc(String str) {
        try {
            this.zza.zzk(ManagePushTokenRequest.make(zzfit.zzl(), zzi(zzfit.zzl()), zzfjm.zzo, zzfhd.zza().zzu(), 0, str), new zzfhm(this));
        } catch (Exception e) {
            OdsaLog.d("managePushTokenRequest is not valid : ".concat(String.valueOf(e.getMessage())));
            if (this.mUIMediatorRequest == 19) {
                zzfel zzfelVar = new zzfel();
                this.mEsErrorCode = zzfelVar;
                zzfelVar.zze(zzfjm.zzl);
                this.mEsErrorCode.zzg(e.getMessage());
                sendResponse(zzfeo.FAIL, 5000);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean zzbd(RegisteredDevicesResponse registeredDevicesResponse) {
        List<DeviceInstance> deviceInfos;
        Euicc euicc;
        if (registeredDevicesResponse != null && (deviceInfos = registeredDevicesResponse.getDeviceInfos()) != null) {
            Iterator<DeviceInstance> it = deviceInfos.iterator();
            while (it.hasNext()) {
                List<ServiceInstance> serviceInstances = it.next().getServiceInstances();
                if (serviceInstances != null) {
                    Iterator<ServiceInstance> it2 = serviceInstances.iterator();
                    while (it2.hasNext()) {
                        EsimDevice esimDevice = it2.next().getEsimDevice();
                        Objects.toString(esimDevice);
                        OdsaLog.d("handleDownloadInfo, EsimDevice : ".concat(String.valueOf(esimDevice)));
                        if (esimDevice != null && esimDevice.getEid().equals(zzfhd.zza().zzz()) && (euicc = esimDevice.getEuicc()) != null && euicc.isValidState()) {
                            OdsaLog.d("handleDownloadInfo, euicc state : " + euicc.getState());
                            String smdpFqdn = euicc.getSmdpFqdn();
                            if (smdpFqdn != null) {
                                this.mDownloadInfo = new zzfeg();
                                String matchingId = euicc.getMatchingId();
                                if (TextUtils.isEmpty(matchingId)) {
                                    OdsaLog.d("handleDownloadInfo, smdpFqdn : ".concat(smdpFqdn));
                                    this.mDownloadInfo.zzd(smdpFqdn);
                                    return true;
                                }
                                String str = "1$" + smdpFqdn + "$" + matchingId;
                                OdsaLog.d("handleDownloadInfo, activation code : ".concat(str));
                                this.mDownloadInfo.zze(str);
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private String zzbe(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        if (str.length() != 20 || !str.endsWith(UserInfo.SEX_FEMALE)) {
            return str;
        }
        OdsaLog.d("remove last padding F");
        return str.substring(0, 19);
    }

    private List<String> zzbf(List<String> list) {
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

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void activateService(zzfdc zzfdcVar) {
        this.mUIMediatorRequest = 7;
        zzfeh zzfehVarZzb = zzfdcVar.zzb();
        this.mDownloadType = zzfehVarZzb;
        OdsaLog.d("DownloadType : ".concat(String.valueOf(zzfehVarZzb.name())));
        this.mFlowHandler.obtainMessage(18, zzfdcVar).sendToTarget();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void cancel() {
        super.cancel();
        this.zza.zzm();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void changeSubscription(zzfdg zzfdgVar) {
        this.mUIMediatorRequest = 15;
        this.mChangeSubscriptionType = zzfdgVar.zzb();
        this.mFlowHandler.obtainMessage(18, zzfdgVar).sendToTarget();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void checkDownloadInfo(zzfdi zzfdiVar) {
        this.mUIMediatorRequest = 11;
        OdsaLog.d("not support this api");
        sendResponse(zzfeo.FAIL, 5000);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void checkEligibleOnly(zzfdk zzfdkVar) {
        this.mUIMediatorRequest = 13;
        this.mFlowHandler.obtainMessage(18, zzfdkVar).sendToTarget();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void checkOneNumber(zzfdm zzfdmVar) {
        this.mUIMediatorRequest = 9;
        this.mFlowHandler.obtainMessage(18, zzfdmVar).sendToTarget();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void registerPushToken(zzfdt zzfdtVar) {
        if (zzfdtVar == null) {
            this.mFlowHandler.sendEmptyMessage(12);
        } else {
            this.mUIMediatorRequest = 19;
            this.mFlowHandler.obtainMessage(18, zzfdtVar).sendToTarget();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void startSubscription(zzfdv zzfdvVar) {
        this.mUIMediatorRequest = 3;
        this.mFlowHandler.obtainMessage(18, zzfdvVar).sendToTarget();
    }

    public void zza(Context context, Looper looper) {
        zzfho zzfhoVar = new zzfho(this, looper);
        this.mFlowHandler = zzfhoVar;
        this.mAuthManager = new zzfez(context, zzfhoVar, this.mTelephonyManagerWrapper);
        this.zza = new zzfjq(this);
        this.zzc = 0;
        this.mDownloadInfo = null;
        this.zzd = false;
        this.mProvisioningRequired = false;
    }

    public void zzb() {
        try {
            this.zza.zzj(ServiceEntitlementStatusRequest.make(zzfit.zzl(), zzi(zzfit.zzl()), zzfhd.zza().zzu()), new zzfhj(this));
        } catch (Exception e) {
            OdsaLog.d("ServiceEntitlementStatusRequest is not valid : ".concat(String.valueOf(e.getMessage())));
            zzfel zzfelVar = new zzfel();
            this.mEsErrorCode = zzfelVar;
            zzfelVar.zze(zzfjm.zzk);
            this.mEsErrorCode.zzg(e.getMessage());
            sendResponse(zzfeo.FAIL, 5000);
        }
    }

    public void zzc(RegisteredDevicesResponse registeredDevicesResponse) {
        int iZzj;
        if (zzfhd.zza().zzA() == null) {
            sendResponse(zzfeo.SUCCESS, 1013);
            return;
        }
        this.mActivationStatusDataList = new ArrayList();
        for (String str : zzfhd.zza().zzA()) {
            if (registeredDevicesResponse.getDeviceInfos() != null) {
                iZzj = zzj(registeredDevicesResponse.getDeviceInfos(), str);
                OdsaLog.d("secondaryIccidFromInfoManager - " + str + " mode: " + iZzj);
            } else {
                iZzj = 4;
            }
            this.mActivationStatusDataList.add(zzk(iZzj, str));
        }
        sendResponse(zzfeo.SUCCESS, 1000);
    }

    public void zzd() {
        try {
            this.zza.zzi(RegisteredDevicesRequest.make(zzfit.zzl(), zzi(zzfit.zzl()), zzfhd.zza().zzu(), Arrays.asList(zzfhd.zza().zzz())), new zzfhk(this));
        } catch (Exception e) {
            OdsaLog.d("RegisteredDevicesRequest is not valid : ".concat(String.valueOf(e.getMessage())));
            zzfel zzfelVar = new zzfel();
            this.mEsErrorCode = zzfelVar;
            zzfelVar.zze(zzfjm.zzi);
            this.mEsErrorCode.zzg(e.getMessage());
            sendResponse(zzfeo.FAIL, 5000);
        }
    }

    public void zze(ManageServiceResponse manageServiceResponse) {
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

    public String zzf(RegisteredDevicesResponse registeredDevicesResponse) {
        String mgmtToken = null;
        if (registeredDevicesResponse.getDeviceInfos() != null) {
            for (DeviceInstance deviceInstance : registeredDevicesResponse.getDeviceInfos()) {
                if (deviceInstance.getServiceInstances() != null) {
                    for (ServiceInstance serviceInstance : deviceInstance.getServiceInstances()) {
                        if (serviceInstance.getEsimDevice() != null) {
                            EsimDevice esimDevice = serviceInstance.getEsimDevice();
                            OdsaLog.d("esimDevice - eid: ".concat(String.valueOf(esimDevice.getEid())));
                            if (esimDevice.getEid().equals(zzfhd.zza().zzz())) {
                                mgmtToken = esimDevice.getMgmtToken();
                            }
                        }
                    }
                }
            }
        }
        return mgmtToken;
    }

    public void zzg() {
        zzfhl zzfhlVar = new zzfhl(this);
        try {
            new ArrayList();
            List<String> listZzbf = zzfhd.zza().zzS() ? zzbf(zzfhd.zza().zzA()) : zzfhd.zza().zzA();
            OdsaLog.d("checkTCcase : " + this.zzd);
            ServiceItem serviceItem = (this.zzd || this.mDownloadType == zzfeh.OTHER_CHANNEL) ? new ServiceItem("esim", true) : new ServiceItem("esim");
            this.zzd = false;
            this.zza.zzl(ManageServiceRequest.make(zzfit.zzl(), zzi(zzfit.zzl()), zzfjm.zzr, zzfhd.zza().zzu(), zzfhd.zza().zzz(), zzfhd.zza().zzD(), zzl(listZzbf), serviceItem), zzfhlVar);
        } catch (Exception e) {
            OdsaLog.d("ForWebSheet - ManageServiceRequest is not valid : ".concat(String.valueOf(e.getMessage())));
            zzfel zzfelVar = new zzfel();
            this.mEsErrorCode = zzfelVar;
            zzfelVar.zze(zzfjm.zzj);
            this.mEsErrorCode.zzg(e.getMessage());
            sendResponse(zzfeo.FAIL, 5000);
        }
    }

    public void zzh(String str) {
        HashMap<String, String> map = new HashMap<>();
        map.put("Content-type", FileSyncModel.JsonMime);
        map.put("Accept", "text/html");
        new ArrayList();
        PreActivationWebSheetBody preActivationWebSheetBody = new PreActivationWebSheetBody(str, zzfhd.zza().zzz(), zzfhd.zza().zzE(), zzfhd.zza().zzD(), zzl(zzfhd.zza().zzS() ? zzbf(zzfhd.zza().zzA()) : zzfhd.zza().zzA()), zzfhd.zza().zzH());
        zzjal zzjalVar = new zzjal();
        int i = this.mUIMediatorRequest;
        String webSheetPreActivationUrl = i == 3 ? this.zzb.getWebSheetPreActivationUrl() : i == 15 ? this.zzb.getManagementWebSheetUrl() : "";
        zzfew.zza zzaVarZza = zzfew.zza();
        zzaVarZza.zza(zzfem.POST);
        zzaVarZza.zzc(map);
        zzaVarZza.zzb(webSheetPreActivationUrl);
        zzaVarZza.zzd(zzjalVar.zzd(preActivationWebSheetBody));
        this.mWebViewData = zzaVarZza.zzf();
        this.mProvisioningRequired = false;
        sendResponse(zzfeo.SUCCESS, 1003);
    }

    public RequestBase zzi(int i) {
        zzjal zzjalVar = new zzjal();
        if (i == zzffr.AUTH_TOKEN.ordinal()) {
            return (RequestBase) zzjalVar.zzi(zzfit.zzd(), zzjgu.zzd(EapAkaTokenMessage.class));
        }
        if (i == zzffr.OAUTH_2.ordinal()) {
            return (RequestBase) zzjalVar.zzi(zzfit.zzd(), zzjgu.zzd(AuthorizeDeviceMessage.class));
        }
        return null;
    }

    public int zzj(List<DeviceInstance> list, String str) {
        String strZzbe = zzbe(str);
        for (DeviceInstance deviceInstance : list) {
            if (deviceInstance.getServiceInstances() != null) {
                for (ServiceInstance serviceInstance : deviceInstance.getServiceInstances()) {
                    if (serviceInstance.getEsimDevice() != null) {
                        EsimDevice esimDevice = serviceInstance.getEsimDevice();
                        OdsaLog.d("esimDevice - mode: " + esimDevice.getMode() + "- eid: " + esimDevice.getEid());
                        if (esimDevice.getEid().equals(zzfhd.zza().zzz()) && esimDevice.getEuicc() != null) {
                            Euicc euicc = esimDevice.getEuicc();
                            int state = euicc.getState();
                            OdsaLog.d("esimDeive - state: " + state);
                            if (strZzbe.equals(zzbe(euicc.getIccid()))) {
                                if (esimDevice.getMode() == null) {
                                    if (state == 1) {
                                        return 2;
                                    }
                                    return state != 2 ? 4 : 3;
                                }
                                if (esimDevice.getMode().intValue() == 0) {
                                    if (state == 1) {
                                        return 0;
                                    }
                                    return state != 2 ? 4 : 1;
                                }
                                if (esimDevice.getMode().intValue() != 1) {
                                    return 4;
                                }
                                if (state == 1) {
                                    return 2;
                                }
                                return state != 2 ? 4 : 3;
                            }
                            OdsaLog.d("iccid is not matced");
                        }
                    }
                }
            }
        }
        return 4;
    }

    public zzfea zzk(int i, String str) {
        if (i == 2) {
            zzfea.zza zzaVarZza = zzfea.zza();
            zzaVarZza.zzb(zzfev.ALREADY_SUBSCRIBED);
            zzaVarZza.zzc(zzfet.ACTIVATED);
            zzfeu zzfeuVar = zzfeu.UNKNOWN;
            zzaVarZza.zzd(zzfeuVar);
            zzaVarZza.zzf(zzfeuVar);
            zzaVarZza.zze(zzfeuVar);
            zzaVarZza.zza(str);
            zzfea zzfeaVarZzg = zzaVarZza.zzg();
            if (zzfhd.zza().zzal()) {
                zzfeaVarZzg.zze(zzfeu.SUPPORT);
            }
            if (zzfhd.zza().zzam()) {
                zzfeaVarZzg.zzf(zzfeu.SUPPORT);
            }
            if (zzfhd.zza().zzan()) {
                zzfeaVarZzg.zzg(zzfeu.SUPPORT);
            }
            return zzfeaVarZzg;
        }
        if (i == 3) {
            zzfea.zza zzaVarZza2 = zzfea.zza();
            zzaVarZza2.zzb(zzfev.ALREADY_SUBSCRIBED);
            zzaVarZza2.zzc(zzfet.ACTIVATING);
            zzfeu zzfeuVar2 = zzfeu.UNKNOWN;
            zzaVarZza2.zzd(zzfeuVar2);
            zzaVarZza2.zzf(zzfeuVar2);
            zzaVarZza2.zze(zzfeuVar2);
            zzaVarZza2.zza(str);
            return zzaVarZza2.zzg();
        }
        if (i == 0) {
            zzfea.zza zzaVarZza3 = zzfea.zza();
            zzaVarZza3.zzb(zzfev.ALREADY_SUBSCRIBED);
            zzaVarZza3.zzc(zzfet.ACTIVATED);
            zzfeu zzfeuVar3 = zzfeu.NOT_SUPPORT;
            zzaVarZza3.zzd(zzfeuVar3);
            zzaVarZza3.zzf(zzfeuVar3);
            zzaVarZza3.zze(zzfeuVar3);
            zzaVarZza3.zza(str);
            return zzaVarZza3.zzg();
        }
        if (i == 1) {
            zzfea.zza zzaVarZza4 = zzfea.zza();
            zzaVarZza4.zzb(zzfev.ALREADY_SUBSCRIBED);
            zzaVarZza4.zzc(zzfet.ACTIVATING);
            zzfeu zzfeuVar4 = zzfeu.NOT_SUPPORT;
            zzaVarZza4.zzd(zzfeuVar4);
            zzaVarZza4.zzf(zzfeuVar4);
            zzaVarZza4.zze(zzfeuVar4);
            zzaVarZza4.zza(str);
            return zzaVarZza4.zzg();
        }
        if (i != 4) {
            return null;
        }
        zzfea.zza zzaVarZza5 = zzfea.zza();
        zzaVarZza5.zzb(zzfev.NO_DATA);
        zzaVarZza5.zza(str);
        zzaVarZza5.zzc(zzfet.NOT_SUBSCRIBED);
        zzfeu zzfeuVar5 = zzfeu.UNKNOWN;
        zzaVarZza5.zzd(zzfeuVar5);
        zzaVarZza5.zzf(zzfeuVar5);
        zzaVarZza5.zze(zzfeuVar5);
        return zzaVarZza5.zzg();
    }

    public List<String> zzl(List<String> list) {
        List<String> listZzao = zzfhd.zza().zzao();
        if (list == null || listZzao == null || listZzao.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!zzjxj.zzb.zza((String) it.next(), (CharSequence[]) listZzao.toArray(new String[0]))) {
                it.remove();
            }
        }
        return arrayList;
    }

    public void zzm(String str, zzjxr zzjxrVar, zzjxu zzjxuVar, zzkac zzkacVar) {
        this.mFlowRetryCount++;
        if (!isRetryMaxCountReached()) {
            this.zza.zzc(str, zzjxrVar, zzjxuVar, zzkacVar);
        } else {
            zzjxrVar.zzb();
            sendResponse(zzfeo.FAIL, 4001);
        }
    }
}
