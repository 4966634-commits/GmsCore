package com.google.android.libraries.wear.companion.odsa.flow.samsung.v1_11;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.wear_companion.zzfdc;
import com.google.android.gms.internal.wear_companion.zzfdg;
import com.google.android.gms.internal.wear_companion.zzfdi;
import com.google.android.gms.internal.wear_companion.zzfdk;
import com.google.android.gms.internal.wear_companion.zzfdm;
import com.google.android.gms.internal.wear_companion.zzfdt;
import com.google.android.gms.internal.wear_companion.zzfdv;
import com.google.android.gms.internal.wear_companion.zzfdy;
import com.google.android.gms.internal.wear_companion.zzfea;
import com.google.android.gms.internal.wear_companion.zzfeb;
import com.google.android.gms.internal.wear_companion.zzfec;
import com.google.android.gms.internal.wear_companion.zzfef;
import com.google.android.gms.internal.wear_companion.zzfeg;
import com.google.android.gms.internal.wear_companion.zzfeh;
import com.google.android.gms.internal.wear_companion.zzfel;
import com.google.android.gms.internal.wear_companion.zzfeo;
import com.google.android.gms.internal.wear_companion.zzfet;
import com.google.android.gms.internal.wear_companion.zzfeu;
import com.google.android.gms.internal.wear_companion.zzfev;
import com.google.android.gms.internal.wear_companion.zzfez;
import com.google.android.gms.internal.wear_companion.zzffn;
import com.google.android.gms.internal.wear_companion.zzfge;
import com.google.android.gms.internal.wear_companion.zzfgl;
import com.google.android.gms.internal.wear_companion.zzfgz;
import com.google.android.gms.internal.wear_companion.zzfhd;
import com.google.android.gms.internal.wear_companion.zzfhe;
import com.google.android.gms.internal.wear_companion.zzfhg;
import com.google.android.gms.internal.wear_companion.zzfit;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.android.gms.internal.wear_companion.zzfjv;
import com.google.android.gms.internal.wear_companion.zzfkg;
import com.google.android.gms.internal.wear_companion.zzfki;
import com.google.android.gms.internal.wear_companion.zzfkj;
import com.google.android.gms.internal.wear_companion.zzjxr;
import com.google.android.gms.internal.wear_companion.zzjxu;
import com.google.android.gms.internal.wear_companion.zzkac;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.AcquireConfigurationRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.CheckEligibilityRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.ManageServiceRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.ManageSubscriptionRequest;
import com.google.android.libraries.wear.companion.odsa.rest.samsung.model.Rcc14Response;
import com.heytap.databaseengine.model.UserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public class FlowSamsung extends zzfgz {
    public static final zzfkg VERSION = new zzfkg("1.11");
    protected String mAuthenticationErrorURL;
    protected String mAuthenticationErrorUserData;
    protected int mCompanionAppEligibility;
    protected String mCompanionDeviceServices;
    protected String mCompanionServiceType;
    protected String mNotEnabledContentsType;
    protected String mNotEnabledURL;
    protected String mNotEnabledUserData;
    protected int mParseResponseBodyResult;
    protected zzfjv mRestService;
    protected String mSubscriptionId;
    protected String mSubscriptionIdPolicy;
    protected int mSubscriptionResult;
    protected String mSubscriptionServiceContentsType;
    protected String mSubscriptionServiceUrl;
    protected String mSubscriptionServiceUrlParams;
    protected zzfkg mTargetVersion;
    protected String mTerminal_Imsi;
    protected String mTerminal_iccid;

    public enum CharacteristicTypes {
        VERS,
        TOKEN,
        APPLICATION,
        DownloadInfo,
        CompanionConfigurations,
        CompanionConfiguration
    }

    public class FlowSamsungHandler extends zzfki {
        public FlowSamsungHandler(Looper looper) {
            super(looper);
        }

        @Override // com.google.android.gms.internal.wear_companion.zzfki, android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 0) {
                zzfdy zzfdyVar = (zzfdy) message.obj;
                if (!zzfdyVar.zzh()) {
                    ((zzfgz) FlowSamsung.this).mAuthManager.zzb();
                    return;
                }
                zzfeb zzfebVarZzi = zzfdyVar.zzi();
                if (zzfebVarZzi.zza()) {
                    zzfgl zzfglVar = new zzfgl();
                    zzfglVar.zzd(zzfebVarZzi.zzf());
                    if (zzfebVarZzi.zzc()) {
                        zzfglVar.zze(zzfebVarZzi.zzh());
                    } else {
                        zzfglVar.zze(null);
                    }
                    zzfglVar.zzf(zzfebVarZzi.zzi());
                    ((zzfgz) FlowSamsung.this).mAuthManager.zzf(zzfglVar);
                    return;
                }
                if (zzfebVarZzi.zzb()) {
                    ((zzfgz) FlowSamsung.this).mAuthManager.zzg(zzfebVarZzi.zzg());
                    return;
                }
                if (!zzfebVarZzi.zzd() || zzfebVarZzi.zze()) {
                    if (zzfebVarZzi.zze()) {
                        ((zzfgz) FlowSamsung.this).mAuthManager.zzi(zzfebVarZzi.zzk());
                        return;
                    } else {
                        ((zzfgz) FlowSamsung.this).mAuthManager.zzb();
                        return;
                    }
                }
                if (zzfgz.SMS_OTP_CANCEL.equals(zzfebVarZzi.zzj()) && zzfgz.SMS_OTP_CANCEL.equals(zzfebVarZzi.zzk())) {
                    ((zzfgz) FlowSamsung.this).mAuthManager.zzj();
                    return;
                } else {
                    ((zzfgz) FlowSamsung.this).mAuthManager.zzh(zzfebVarZzi.zzj());
                    return;
                }
            }
            if (i == 1) {
                if (((zzfgz) FlowSamsung.this).mUIMediatorRequest != 0) {
                    zzffn zzffnVar = (zzffn) message.obj;
                    ((zzfgz) FlowSamsung.this).mEsErrorCode = zzffnVar.zzd();
                    switch (zzf.zza[zzffnVar.zzb().ordinal()]) {
                        case 1:
                            FlowSamsung.this.sendResponse(zzfeo.FAIL, 5000);
                            break;
                        case 2:
                            FlowSamsung flowSamsung = FlowSamsung.this;
                            if (flowSamsung.mCompanionAppEligibility == 1) {
                                sendEmptyMessage(19);
                                break;
                            } else {
                                flowSamsung.checkEligible();
                                break;
                            }
                        case 3:
                            FlowSamsung.this.sendResponse(zzfeo.FAIL, 3001);
                            break;
                        case 4:
                            FlowSamsung.this.sendResponse(zzfeo.FAIL, 4001);
                            break;
                        case 5:
                            ((zzfgz) FlowSamsung.this).mWebViewData = zzffnVar.zzc();
                            FlowSamsung.this.sendResponse(zzfeo.SUCCESS, 1001);
                            break;
                        case 6:
                            FlowSamsung.this.sendResponse(zzfeo.SUCCESS, 3002);
                            break;
                        case 7:
                            FlowSamsung.this.sendResponse(zzfeo.SUCCESS, 1008);
                            break;
                        case 8:
                            FlowSamsung.this.sendResponse(zzfeo.FAIL, 1008);
                            break;
                        case 9:
                            FlowSamsung.this.sendResponse(zzfeo.SUCCESS, 1009);
                            break;
                        case 10:
                            FlowSamsung.this.sendResponse(zzfeo.FAIL, 1009);
                            break;
                        case 11:
                            FlowSamsung.this.sendResponse(zzfeo.SUCCESS, 1010);
                            break;
                    }
                    return;
                }
                return;
            }
            if (i == 18) {
                zzfdy zzfdyVar2 = (zzfdy) message.obj;
                FlowSamsung flowSamsung2 = FlowSamsung.this;
                ((zzfgz) flowSamsung2).mAuthManager.zzk(flowSamsung2.mRestService);
                OdsaLog.d("CompanionAppEligibility : " + FlowSamsung.this.mCompanionAppEligibility);
                if (zzfit.zzd() == null) {
                    obtainMessage(0, zzfdyVar2).sendToTarget();
                    return;
                }
                FlowSamsung flowSamsung3 = FlowSamsung.this;
                if (flowSamsung3.mCompanionAppEligibility != 1) {
                    flowSamsung3.checkEligible();
                    return;
                } else {
                    sendEmptyMessage(19);
                    return;
                }
            }
            if (i != 19) {
                if (i != 22) {
                    return;
                }
                ((zzfgz) FlowSamsung.this).mFlowManager.zzc().sendEmptyMessage(22);
                return;
            }
            int i2 = ((zzfgz) FlowSamsung.this).mUIMediatorRequest;
            if (i2 != 3) {
                if (i2 == 7) {
                    if (((zzfgz) FlowSamsung.this).mDownloadType == zzfeh.ODSA_PORTAL) {
                        FlowSamsung.this.manageService();
                        return;
                    } else {
                        if (((zzfgz) FlowSamsung.this).mDownloadType == zzfeh.OTHER_CHANNEL) {
                            FlowSamsung.this.acquireConfigurationForSubscription();
                            return;
                        }
                        return;
                    }
                }
                if (i2 == 9) {
                    FlowSamsung.this.acquireConfiguration();
                    return;
                }
                if (i2 != 11) {
                    if (i2 == 15) {
                        FlowSamsung.this.manageSubscription();
                        return;
                    } else {
                        if (i2 != 19) {
                            return;
                        }
                        FlowSamsung.this.refreshPushToken();
                        return;
                    }
                }
            }
            FlowSamsung.this.acquireConfigurationForSubscription();
        }
    }

    public enum ResponseParmTypes {
        AppID,
        CompanionAppEligibility,
        NotEnabledURL,
        NotEnabledUserData,
        NotEnabledContentsType,
        AuthenticationErrorURL,
        AuthenticationErrorUserData,
        CompanionDeviceServices,
        CompanionDeviceService,
        CompanionDeviceStatus,
        OperationResult,
        SubscriptionServiceURL,
        SubscriptionServiceUserData,
        SubscriptionServiceContentsType,
        ProfileIccid,
        ProfileSmdpAddress,
        ProfileActivationCode,
        SubscriptionResult,
        ServiceResult,
        ICCID,
        ServiceStatus,
        CallForkStatus,
        MsgSyncStatus,
        LogSyncStatus,
        CallFwdSupplStatus,
        ServiceExpiration,
        RegisterNotifStatus,
        PollingInterval
    }

    public FlowSamsung(Context context, int i, zzfhd zzfhdVar) {
        this(context, i, zzfhdVar, VERSION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void acquireConfiguration() {
        try {
            this.mRestService.zzw(createAcquireConfigurationRequest(false), acquireConfigurationCallback());
        } catch (Exception e) {
            OdsaLog.d("AcquireConfigurationRequest is not valid : ".concat(String.valueOf(e.getMessage())));
            if (zzfit.zzd() == null) {
                this.mAuthManager.zzb();
                return;
            }
            zzfel zzfelVar = new zzfel();
            this.mEsErrorCode = zzfelVar;
            zzfelVar.zze("AcquireConfiguration");
            sendResponse(zzfeo.FAIL, 5000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void acquireConfigurationForSubscription() {
        try {
            this.mRestService.zzw(createAcquireConfigurationRequest(true), acquireConfigurationForSubscriptionCallback());
        } catch (Exception e) {
            OdsaLog.d("For subscription, AcquireConfigurationRequest is not valid : ".concat(String.valueOf(e.getMessage())));
            if (zzfit.zzd() == null) {
                this.mAuthManager.zzb();
                return;
            }
            zzfel zzfelVar = new zzfel();
            this.mEsErrorCode = zzfelVar;
            zzfelVar.zze("AcquireConfiguration");
            sendResponse(zzfeo.FAIL, 5000);
        }
    }

    private void setCompanionServiceType(zzfef zzfefVar) {
        int i = zzf.zze[zzfefVar.ordinal()];
        this.mCompanionServiceType = i != 1 ? i != 2 ? zzfjs.zzZ : zzfjs.zzaa : zzfjs.zzY;
    }

    public zzjxu<Rcc14Response> acquireConfigurationCallback() {
        return new zze(this);
    }

    public zzjxu<Rcc14Response> acquireConfigurationForSubscriptionCallback() {
        return new zzb(this);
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
    public void changeSubscription(zzfdg zzfdgVar) {
        this.mUIMediatorRequest = 15;
        clearWebviewInfo();
        zzfec zzfecVarZzb = zzfdgVar.zzb();
        this.mChangeSubscriptionType = zzfecVarZzb;
        OdsaLog.d("ChangeSubscriptionType : ".concat(String.valueOf(zzfecVarZzb.name())));
        zzfef zzfefVarZzd = zzfdgVar.zzd();
        Objects.toString(zzfefVarZzd);
        OdsaLog.d("ChangeSubscriptionRequest - companionDeviceService: ".concat(String.valueOf(zzfefVarZzd)));
        setCompanionServiceType(zzfdgVar.zzd());
        this.mFlowHandler.obtainMessage(18, zzfdgVar).sendToTarget();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void checkDownloadInfo(zzfdi zzfdiVar) {
        this.mUIMediatorRequest = 11;
        OdsaLog.d("not support this api");
        sendResponse(zzfeo.FAIL, 5000);
    }

    public zzjxu<Rcc14Response> checkEligibilityCallback() {
        return new zza(this);
    }

    public void checkEligible() {
        try {
            this.mRestService.zzt(createCheckEligibilityRequest(), checkEligibilityCallback());
        } catch (Exception e) {
            OdsaLog.d("CheckEligibilityRequest is not valid : ".concat(String.valueOf(e.getMessage())));
            if (zzfit.zzd() == null) {
                this.mAuthManager.zzb();
                return;
            }
            zzfel zzfelVar = new zzfel();
            this.mEsErrorCode = zzfelVar;
            zzfelVar.zze("CheckEligibility");
            sendResponse(zzfeo.FAIL, 5000);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void checkEligibleOnly(zzfdk zzfdkVar) {
        this.mUIMediatorRequest = 13;
        clearWebviewInfo();
        this.mCompanionAppEligibility = 0;
        this.mFlowHandler.obtainMessage(18, zzfdkVar).sendToTarget();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void checkOneNumber(zzfdm zzfdmVar) {
        this.mUIMediatorRequest = 9;
        this.mFlowHandler.obtainMessage(18, zzfdmVar).sendToTarget();
    }

    public void clearWebviewInfo() {
        this.mSubscriptionServiceUrl = null;
        this.mSubscriptionServiceUrlParams = null;
        this.mSubscriptionServiceContentsType = null;
        this.mNotEnabledURL = null;
        this.mNotEnabledUserData = null;
        this.mNotEnabledContentsType = null;
    }

    public zzfhg compareSecondaryDeviceIccids() {
        zzfhg zzfhgVar = zzfhg.NOT_SUBSCRIBED;
        if (!zzfhd.zza().zzb()) {
            OdsaLog.d("No Installed Iccid");
            return zzfhgVar;
        }
        OdsaLog.d("eSIM profile is exist");
        List<String> listZzA = zzfhd.zza().zzA();
        List<zzfhe> listZzav = zzfhd.zza().zzav();
        Iterator<String> it = listZzA.iterator();
        while (it.hasNext()) {
            String strNormalizedIccid = normalizedIccid(it.next());
            for (zzfhe zzfheVar : listZzav) {
                if (strNormalizedIccid.equals(normalizedIccid(zzfheVar.zza()))) {
                    if (zzfheVar.zzb() == 1) {
                        OdsaLog.d("Secondary device service is already activated");
                        return zzfhg.ACTIVATED;
                    }
                    if (zzfheVar.zzb() == 2) {
                        OdsaLog.d("Secondary device service is activating");
                        return zzfhg.ACTIVATING;
                    }
                    if (zzfheVar.zzb() == 3) {
                        OdsaLog.d("Secondary device service is deactivated");
                        return zzfhg.DEACTIVATED;
                    }
                }
            }
        }
        OdsaLog.d("Installed Iccid is not found from ES");
        return zzfhgVar;
    }

    public List<zzfea> compareServiceConfiguration() {
        if (!zzfhd.zza().zzb()) {
            OdsaLog.d("No Installed Iccid");
            return null;
        }
        OdsaLog.d("eSIM profile is exist");
        ArrayList arrayList = new ArrayList();
        List<String> listZzA = zzfhd.zza().zzA();
        List<zzfhe> listZzav = zzfhd.zza().zzav();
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
            if (listZzav != null && !listZzav.isEmpty()) {
                for (zzfhe zzfheVar : listZzav) {
                    if (strNormalizedIccid.equals(normalizedIccid(zzfheVar.zza()))) {
                        if (zzfheVar.zzc() == 1) {
                            zzfeaVarZzg.zze(zzfeu.SUPPORT);
                        } else if (zzfheVar.zzc() == 0) {
                            zzfeaVarZzg.zze(zzfeu.NOT_SUPPORT);
                        }
                        if (zzfheVar.zzd() == 1) {
                            zzfeaVarZzg.zzf(zzfeu.SUPPORT);
                        } else if (zzfheVar.zzd() == 0) {
                            zzfeaVarZzg.zzf(zzfeu.NOT_SUPPORT);
                        }
                        if (zzfheVar.zze() == 1) {
                            zzfeaVarZzg.zzg(zzfeu.SUPPORT);
                        } else if (zzfheVar.zze() == 0) {
                            zzfeaVarZzg.zzg(zzfeu.NOT_SUPPORT);
                        }
                        int iZzb = zzfheVar.zzb();
                        if (iZzb == 1) {
                            zzfeaVarZzg.zzc(zzfev.ALREADY_SUBSCRIBED);
                            zzfeaVarZzg.zzd(zzfet.ACTIVATED);
                        } else if (iZzb == 2) {
                            zzfeaVarZzg.zzc(zzfev.ALREADY_SUBSCRIBED);
                            zzfeaVarZzg.zzd(zzfet.ACTIVATING);
                        } else if (iZzb == 3) {
                            zzfeaVarZzg.zzc(zzfev.ALREADY_SUBSCRIBED);
                            zzfeaVarZzg.zzd(zzfet.DEACTIVATED);
                        } else if (iZzb == 4) {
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

    public AcquireConfigurationRequest createAcquireConfigurationRequest(boolean z) throws IllegalArgumentException {
        String str;
        Integer num;
        String str2;
        if (z && zzfhd.zza().zzat() == 2) {
            str = zzfit.zzq().get(zzfhd.zza().zzO());
            num = 2;
            str2 = zzfjs.zzR;
        } else {
            str = null;
            num = null;
            str2 = null;
        }
        return AcquireConfigurationRequest.make(zzfhd.zza().zzaj(), zzfhd.zza().zzu(), this.mSubscriptionId, this.mTerminal_iccid, this.mTerminal_Imsi, zzfhd.zza().zzD(), zzfhd.zza().zzE(), zzfhd.zza().zzG(), null, zzfit.zzd(), str, num, str2);
    }

    public CheckEligibilityRequest createCheckEligibilityRequest() throws IllegalArgumentException {
        String str;
        this.mCompanionAppEligibility = 2;
        if (zzfhd.zza().zzat() == 2) {
            str = zzfit.zzq().get(zzfhd.zza().zzO());
        } else {
            str = null;
        }
        return CheckEligibilityRequest.make(zzfhd.zza().zzaj(), zzfhd.zza().zzu(), this.mSubscriptionId, this.mTerminal_iccid, this.mTerminal_Imsi, zzfhd.zza().zzD(), zzfhd.zza().zzE(), zzfhd.zza().zzG(), zzfit.zzd(), str);
    }

    public ManageServiceRequest createManageServiceRequest() throws IllegalArgumentException {
        return ManageServiceRequest.make(zzfhd.zza().zzaj(), 3, zzfhd.zza().zzu(), this.mSubscriptionId, this.mTerminal_iccid, this.mTerminal_Imsi, zzfhd.zza().zzD(), zzfhd.zza().zzA(), null, this.mCompanionServiceType, zzfhd.zza().zzE(), zzfhd.zza().zzG(), zzfit.zzd());
    }

    public ManageSubscriptionRequest createManageSubscriptionRequest() throws IllegalArgumentException {
        zzfec zzfecVar = this.mChangeSubscriptionType;
        return ManageSubscriptionRequest.make(zzfecVar == zzfec.UNSUBSCRIBE ? 1 : zzfecVar == zzfec.CHANGE_SUBSCRIPTION ? 2 : 0, zzfhd.zza().zzaj(), zzfhd.zza().zzu(), this.mSubscriptionId, this.mTerminal_iccid, this.mTerminal_Imsi, zzfhd.zza().zzD(), zzfhd.zza().zzz(), zzfhd.zza().zzA(), zzfhd.zza().zzE(), zzfhd.zza().zzG(), zzfit.zzd());
    }

    public void errorHandle(String str, zzjxr zzjxrVar, zzjxu zzjxuVar, zzkac zzkacVar) {
        this.mFlowRetryCount++;
        if (!isRetryMaxCountReached()) {
            this.mRestService.zzc(str, zzjxrVar, zzjxuVar, zzkacVar);
        } else {
            zzjxrVar.zzb();
            sendResponse(zzfeo.FAIL, 4001);
        }
    }

    public String extractEncodedBody(String str) {
        return (str == null || !str.startsWith(zzfjs.zzaN)) ? str : zzfkj.zzg(str.split("encodedValue=")[1]);
    }

    public void fetchApplicationCharacteristics(List<Rcc14Response.Characteristic> list) {
        if (list != null) {
            for (Rcc14Response.Characteristic characteristic : list) {
                try {
                    int i = zzf.zzd[CharacteristicTypes.valueOf(characteristic.getType()).ordinal()];
                    if (i == 1) {
                        fetchDownloadInfo(characteristic.getParms());
                    } else if (i == 2 && characteristic.getCharacteristics() != null) {
                        Iterator<Rcc14Response.Characteristic> it = characteristic.getCharacteristics().iterator();
                        while (it.hasNext()) {
                            fetchCompanionConfiguration(it.next().getParms());
                        }
                    }
                } catch (Exception e) {
                    OdsaLog.e("unknown characteristic type : ".concat(String.valueOf(e.getMessage())));
                }
            }
        }
    }

    public int fetchApplicationParams(List<Rcc14Response.Parm> list) {
        if (list == null) {
            OdsaLog.d("Empty ApplicationParams");
            return 100;
        }
        int iIntValue = 1;
        for (Rcc14Response.Parm parm : list) {
            OdsaLog.d(zzg.zza(parm));
            try {
            } catch (Exception e) {
                OdsaLog.e("unknown characteristic type : ".concat(String.valueOf(e.getMessage())));
            }
            switch (zzf.zzc[ResponseParmTypes.valueOf(parm.getName()).ordinal()]) {
                case 10:
                    this.mCompanionAppEligibility = Integer.valueOf(parm.getValue()).intValue();
                    continue;
                case 11:
                    this.mNotEnabledURL = parm.getValue();
                    continue;
                case 12:
                    this.mNotEnabledUserData = parm.getValue();
                    continue;
                case 13:
                    this.mNotEnabledContentsType = parm.getValue();
                    continue;
                case 14:
                    this.mAuthenticationErrorURL = parm.getValue();
                    continue;
                case 15:
                    this.mAuthenticationErrorUserData = parm.getValue();
                    continue;
                case 16:
                    this.mCompanionDeviceServices = parm.getValue();
                    continue;
                case 17:
                    iIntValue = Integer.valueOf(parm.getValue()).intValue();
                    continue;
                case 18:
                    this.mSubscriptionServiceUrl = parm.getValue();
                    continue;
                case 19:
                    this.mSubscriptionServiceUrlParams = parm.getValue();
                    continue;
                case 20:
                    this.mSubscriptionServiceContentsType = parm.getValue();
                    continue;
                case 21:
                    this.mSubscriptionResult = Integer.valueOf(parm.getValue()).intValue();
                    continue;
                case 22:
                    if (parm.getValue() == null || parm.getValue().isEmpty()) {
                        OdsaLog.d("RegisterPushStatus value is null or empty");
                        continue;
                    } else {
                        OdsaLog.d("RegisterPushStatus = " + Integer.valueOf(parm.getValue()));
                        if (Integer.valueOf(parm.getValue()).intValue() == 2 || Integer.valueOf(parm.getValue()).intValue() == 3) {
                            if (zzfhd.zza().zzat() == 2) {
                                zzfit.zzE();
                                return 3;
                            }
                        }
                        zzfit.zzC(zzfhd.zza().zzx());
                    }
                    break;
                default:
                    continue;
            }
            OdsaLog.e("unknown characteristic type : ".concat(String.valueOf(e.getMessage())));
        }
        OdsaLog.d("fetchApplicationParams result : " + iIntValue);
        return iIntValue;
    }

    public void fetchCompanionConfiguration(List<Rcc14Response.Parm> list) {
        if (list == null) {
            OdsaLog.d("Empty CompanionConfiguration");
            return;
        }
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        int iIntValue5 = 0;
        String value = "";
        for (Rcc14Response.Parm parm : list) {
            OdsaLog.d(zzg.zza(parm));
            try {
            } catch (Exception e) {
                OdsaLog.e("unknown characteristic type : ".concat(String.valueOf(e.getMessage())));
            }
            switch (zzf.zzc[ResponseParmTypes.valueOf(parm.getName()).ordinal()]) {
                case 4:
                    value = parm.getValue();
                    continue;
                case 5:
                    iIntValue = Integer.valueOf(parm.getValue()).intValue();
                    continue;
                case 6:
                    iIntValue2 = Integer.valueOf(parm.getValue()).intValue();
                    continue;
                case 7:
                    iIntValue3 = Integer.valueOf(parm.getValue()).intValue();
                    continue;
                case 8:
                    iIntValue4 = Integer.valueOf(parm.getValue()).intValue();
                    continue;
                case 9:
                    iIntValue5 = Integer.valueOf(parm.getValue()).intValue();
                    continue;
                default:
                    continue;
            }
            OdsaLog.e("unknown characteristic type : ".concat(String.valueOf(e.getMessage())));
        }
        zzfhd.zza().zzc(new zzfhe(value, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5));
    }

    public void fetchDownloadInfo(List<Rcc14Response.Parm> list) {
        if (list == null) {
            OdsaLog.d("Empty DownloadInfo");
            this.mDownloadInfo = null;
            return;
        }
        this.mDownloadInfo = new zzfeg();
        for (Rcc14Response.Parm parm : list) {
            OdsaLog.d(zzg.zza(parm));
            try {
                int i = zzf.zzc[ResponseParmTypes.valueOf(parm.getName()).ordinal()];
                if (i == 1) {
                    this.mDownloadInfo.zzd(parm.getValue());
                } else if (i == 2) {
                    this.mDownloadInfo.zze(parm.getValue());
                } else if (i == 3) {
                    this.mDownloadInfo.zzf(parm.getValue());
                }
            } catch (Exception e) {
                OdsaLog.e("unknown characteristic type : ".concat(String.valueOf(e.getMessage())));
            }
        }
    }

    public void fetchTokenParams(List<Rcc14Response.Parm> list) throws zzfge {
        for (Rcc14Response.Parm parm : list) {
            OdsaLog.d(zzg.zza(parm));
            if (parm.getName().equals(zzfjs.zzad)) {
                zzfit.zzb(parm.getValue());
            }
        }
    }

    public zzfkg getVersion() {
        return this.mTargetVersion;
    }

    public void init(Context context, Looper looper) {
        OdsaLog.d("SAMSUNG - v1_11/FlowSamsung");
        FlowSamsungHandler flowSamsungHandler = new FlowSamsungHandler(looper);
        this.mFlowHandler = flowSamsungHandler;
        this.mAuthManager = new zzfez(context, flowSamsungHandler, this.mTelephonyManagerWrapper);
        this.mRestService = new zzfjv(this);
        String strZzap = zzfhd.zza().zzap();
        this.mSubscriptionIdPolicy = strZzap;
        OdsaLog.d("SubscriptionIdPolicy : ".concat(String.valueOf(strZzap)));
        this.mTerminal_iccid = null;
        this.mTerminal_Imsi = null;
        String str = this.mSubscriptionIdPolicy;
        if (str == null || str.equals(zzfjs.zzaR)) {
            this.mSubscriptionId = null;
        } else if (this.mSubscriptionIdPolicy.equals("ICCID")) {
            this.mSubscriptionId = zzfhd.zza().zzv();
        } else if (this.mSubscriptionIdPolicy.equals(zzfjs.zzaT)) {
            this.mSubscriptionId = zzfkj.zzf(this.mTelephonyManagerWrapper.zzh());
        }
        this.mCompanionAppEligibility = 0;
        this.mUIMediatorRequest = 0;
        this.mProvisioningRequired = true;
        this.mCompanionServiceType = null;
    }

    public String makeNotEnabledUrl() {
        if (this.mNotEnabledUserData == null) {
            return this.mNotEnabledURL;
        }
        return this.mNotEnabledURL + "?" + this.mNotEnabledUserData;
    }

    public String makeSubscriptionUrl() {
        String strExtractEncodedBody = extractEncodedBody(this.mSubscriptionServiceUrlParams);
        if (strExtractEncodedBody == null) {
            return this.mSubscriptionServiceUrl;
        }
        return this.mSubscriptionServiceUrl + "?" + strExtractEncodedBody;
    }

    public void manageService() {
        try {
            this.mRestService.zzv(createManageServiceRequest(), manageServiceCallback());
        } catch (Exception e) {
            OdsaLog.d("ManageServiceRequest is not valid : ".concat(String.valueOf(e.getMessage())));
            if (zzfit.zzd() == null) {
                this.mAuthManager.zzb();
                return;
            }
            zzfel zzfelVar = new zzfel();
            this.mEsErrorCode = zzfelVar;
            zzfelVar.zze(zzfjs.zzL);
            sendResponse(zzfeo.FAIL, 5000);
        }
    }

    public zzjxu<Rcc14Response> manageServiceCallback() {
        return new zzd(this);
    }

    public void manageSubscription() {
        try {
            this.mRestService.zzu(createManageSubscriptionRequest(), manageSubscriptionCallback());
        } catch (Exception e) {
            OdsaLog.d("ManageSubscriptionRequest is not valid : ".concat(String.valueOf(e.getMessage())));
            if (zzfit.zzd() == null) {
                this.mAuthManager.zzb();
                return;
            }
            zzfel zzfelVar = new zzfel();
            this.mEsErrorCode = zzfelVar;
            zzfelVar.zze("ManageSubscription");
            sendResponse(zzfeo.FAIL, 5000);
        }
    }

    public zzjxu<Rcc14Response> manageSubscriptionCallback() {
        return new zzc(this);
    }

    public String normalizedIccid(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() != 20 || !str.endsWith(UserInfo.SEX_FEMALE)) {
            return str;
        }
        OdsaLog.d("remove last padding F");
        return str.substring(0, 19);
    }

    public int parseResponseBody(zzkac<Rcc14Response> zzkacVar) {
        this.mParseResponseBodyResult = 2;
        Iterator<Rcc14Response.Characteristic> it = ((Rcc14Response) zzkacVar.zzh()).getCharacteristics().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Rcc14Response.Characteristic next = it.next();
            OdsaLog.d("type=\"" + next.getType() + "\"");
            try {
                int i = zzf.zzd[CharacteristicTypes.valueOf(next.getType()).ordinal()];
                if (i == 3) {
                    fetchTokenParams(next.getParms());
                } else if (i == 4) {
                    int iFetchApplicationParams = fetchApplicationParams(next.getParms());
                    this.mParseResponseBodyResult = iFetchApplicationParams;
                    if (iFetchApplicationParams == 1) {
                        fetchApplicationCharacteristics(next.getCharacteristics());
                    }
                }
            } catch (Exception e) {
                if (e instanceof zzfge) {
                    OdsaLog.e("TokenCanNotBeSavedException");
                    this.mParseResponseBodyResult = 2;
                    break;
                }
                OdsaLog.e("unknown characteristic type");
            }
        }
        OdsaLog.d("parseResponseBody result : " + this.mParseResponseBodyResult);
        zzfel zzfelVar = this.mEsErrorCode;
        if (zzfelVar != null) {
            zzfelVar.zzf(Integer.toString(this.mParseResponseBodyResult));
        }
        return this.mParseResponseBodyResult;
    }

    public void refreshPushToken() {
        OdsaLog.d("send acquireConfiguration for refreshPushToken");
        acquireConfigurationForSubscription();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void registerPushToken(zzfdt zzfdtVar) {
        if (zzfdtVar == null) {
            refreshPushToken();
        } else {
            this.mUIMediatorRequest = 19;
            this.mFlowHandler.obtainMessage(18, zzfdtVar).sendToTarget();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void startSubscription(zzfdv zzfdvVar) {
        this.mUIMediatorRequest = 3;
        clearWebviewInfo();
        setCompanionServiceType(zzfdvVar.zzb());
        this.mFlowHandler.obtainMessage(18, zzfdvVar).sendToTarget();
    }

    public FlowSamsung(Context context, int i, zzfhd zzfhdVar, zzfkg zzfkgVar) {
        super(context, i, zzfhdVar);
        init(context, zzfhdVar.zzc().getLooper());
        this.mTargetVersion = zzfkgVar;
    }
}
