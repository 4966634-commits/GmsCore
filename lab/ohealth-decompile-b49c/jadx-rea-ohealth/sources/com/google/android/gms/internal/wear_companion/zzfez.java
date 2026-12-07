package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.gms.internal.wear_companion.zzffn;
import com.google.android.libraries.wear.companion.odsa.auth.cnb.model.CnbResult;
import com.google.android.libraries.wear.companion.odsa.auth.eapaka.model.EapAkaResult;
import com.google.android.libraries.wear.companion.odsa.auth.oauth2.model.OAuth2Result;
import com.google.android.libraries.wear.companion.odsa.auth.smsotp.model.SmsOtpResult;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.EapAkaTokenMessage;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
public class zzfez {
    private static final int zza = 1;
    private final Handler zzb;
    private zzffa zzc;
    private zzfki zzd;
    private zzffe zze = new zzffe();

    public zzfez(Context context, zzfki zzfkiVar, zzfjx zzfjxVar) {
        zzfey zzfeyVar = new zzfey(this, zzfkiVar.getLooper());
        this.zzb = zzfeyVar;
        this.zzd = zzfkiVar;
        try {
            this.zzc = new zzffd().zza(context, zzfeyVar, zzfjxVar);
        } catch (IllegalArgumentException unused) {
            zzfki zzfkiVar2 = this.zzd;
            zzffn.zza zzaVarZza = zzffn.zza();
            zzaVarZza.zza(zzffo.NOT_VALID_REQUEST);
            zzfkiVar2.obtainMessage(1, zzaVarZza.zze()).sendToTarget();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void zzA(Message message) {
        char c;
        if (this.zzc.zzn() == null) {
            this.zze.zzb();
            zzz();
            return;
        }
        int i = message.what;
        if (i == 0) {
            OdsaLog.d("START_SHARED_TOKEN");
            this.zzc.zzn().zzb();
            this.zzb.obtainMessage(1, this.zzc.zzn().zza()).sendToTarget();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                OdsaLog.d("RECEIVE_IMS_INTENT");
                this.zzb.obtainMessage(1, this.zzc.zzn().zza()).sendToTarget();
                return;
            } else {
                if (i != 3) {
                    return;
                }
                this.zze.zzb();
                this.zzc.zzn().zzc();
                if (zzfgp.zza.equals((String) message.obj)) {
                    this.zze.zzf(zzffp.EAP_AKA);
                }
                zzz();
                return;
            }
        }
        String str = (String) message.obj;
        OdsaLog.s("RECEIVE_SHARED_TOKEN - token : ".concat(String.valueOf(str)));
        int iHashCode = str.hashCode();
        if (iHashCode != 248847163) {
            if (iHashCode != 450536508) {
                c = (iHashCode == 646453906 && str.equals(zzfgp.zzc)) ? (char) 2 : (char) 65535;
            } else if (str.equals(zzfgp.zzb)) {
                c = 1;
            }
        } else if (str.equals(zzfgp.zza)) {
            c = 0;
        }
        if (c == 0 || c == 1) {
            OdsaLog.d("RECEIVE_SHARED_TOKEN - not supported : ".concat(str));
            this.zzb.obtainMessage(3, zzfgp.zza).sendToTarget();
        } else {
            if (c == 2) {
                OdsaLog.d("InProgress, wait for response");
                return;
            }
            OdsaLog.d("SUCCESS_SHARED_TOKEN");
            this.zzc.zzn().zzc();
            try {
                zzfit.zzb(str);
                zzJ();
            } catch (zzfge unused) {
                this.zzb.sendEmptyMessage(3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzB(Message message) {
        if (this.zzc.zzb() == null) {
            this.zze.zzb();
            zzz();
        }
        switch (message.what) {
            case 10:
                OdsaLog.d("START_EAP_AKA_SERVICE");
                zzfit.zzx();
                this.zzc.zzb().initialAuthN();
                break;
            case 11:
                OdsaLog.d("SUCCESS_INIT_REQUEST");
                this.zzc.zzb().eapPayloadAuthN(5, (String) message.obj);
                break;
            case 12:
                OdsaLog.d("EAP_PAYLD_WITH_USIM");
                this.zzc.zzb().eapPayloadAuthN(2, (String) message.obj);
                break;
            case 13:
                OdsaLog.d("FAIL_EAP_AKA");
                this.zze.zzb();
                if (message.arg1 != 1) {
                    zzz();
                    break;
                } else {
                    this.zzb.obtainMessage(message.arg2, message.obj).sendToTarget();
                    break;
                }
            case 14:
                OdsaLog.d("SUCCESS_EAP_AKA");
                try {
                    zzfit.zzb(((EapAkaResult) message.obj).getAccessToken());
                    zzJ();
                    break;
                } catch (zzfge unused) {
                    this.zzb.sendEmptyMessage(13);
                    return;
                }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzC(Message message) {
        if (this.zzc.zzd() == null) {
            this.zze.zzb();
            zzz();
        }
        switch (message.what) {
            case 20:
                OdsaLog.d("START_OPEN_ID");
                zzfit.zzx();
                this.zzc.zzd().executeOpenId();
                break;
            case 21:
                OdsaLog.d("SEND_WEB_DATA_FOR_OPEN_ID");
                zzffn zzffnVar = (zzffn) message.obj;
                zzffnVar.zzg(this.zzd.getState());
                this.zzd.obtainMessage(1, zzffnVar).sendToTarget();
                break;
            case 22:
                OdsaLog.d("REQUEST_OPEN_ID_ACCESS_TOKEN");
                this.zzc.zzd().requestAccessToken((zzfgl) message.obj);
                break;
            case 23:
                OdsaLog.d("REQUEST_OPEN_ID_TOKEN");
                this.zzc.zzd().requestToken((String) message.obj);
                break;
            case 24:
                OdsaLog.d("SUCCESS_OPEN_ID");
                try {
                    zzfit.zzb((String) message.obj);
                    zzJ();
                    break;
                } catch (zzfge unused) {
                    this.zzb.sendEmptyMessage(25);
                    return;
                }
            case 25:
                OdsaLog.d("FAIL_OPEN_ID");
                this.zze.zzb();
                if (message.arg1 != 1) {
                    zzz();
                    break;
                } else {
                    this.zzb.obtainMessage(message.arg2, message.obj).sendToTarget();
                    break;
                }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzD(Message message) {
        if (this.zzc.zzf() == null) {
            this.zze.zzb();
            zzz();
        }
        switch (message.what) {
            case 30:
                OdsaLog.d("START_OAUTH2");
                zzfit.zzx();
                this.zzc.zzf().zza();
                break;
            case 31:
                OdsaLog.d("SEND_WEB_DATA_FOR_OAUTH2");
                zzffn zzffnVar = (zzffn) message.obj;
                zzffnVar.zzg(this.zzd.getState());
                this.zzd.obtainMessage(1, zzffnVar).sendToTarget();
                break;
            case 32:
                OdsaLog.d("REQUEST_OAUTH2_ACCESS_TOKEN");
                this.zzc.zzf().zzb((String) message.obj);
                break;
            case 33:
                OdsaLog.d("SUCCESS_OAUTH2");
                OAuth2Result oAuth2Result = (OAuth2Result) message.obj;
                zzfit.zzk(zzffr.OAUTH_2);
                zzfit.zze(oAuth2Result.getAccessToken());
                zzfit.zzi(oAuth2Result.getValidity());
                zzfit.zzg(oAuth2Result.getRefreshToken());
                zzfit.zzc(oAuth2Result.getTokenMessage());
                zzJ();
                break;
            case 34:
                OdsaLog.d("FAIL_OAUTH2");
                this.zze.zzb();
                if (message.arg1 != 1) {
                    zzz();
                    break;
                } else {
                    this.zzb.obtainMessage(message.arg2, message.obj).sendToTarget();
                    break;
                }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzE(Message message) {
        if (this.zzc.zzh() == null) {
            this.zze.zzb();
            zzz();
        }
        switch (message.what) {
            case 40:
                OdsaLog.d("START_CNB");
                zzfit.zzx();
                if (!zzfhd.zza().zzac()) {
                    this.zzc.zzh().zza(41, 43, 44);
                    break;
                } else {
                    this.zzb.sendEmptyMessage(41);
                    break;
                }
            case 41:
                OdsaLog.d("CNB_NETWORK_READY");
                String strZzY = zzfhd.zza().zzY();
                OdsaLog.d("CNB port : ".concat(String.valueOf(strZzY)));
                this.zzc.zzh().zzb(strZzY);
                this.zzc.zzh().zzd();
                break;
            case 42:
                OdsaLog.d("SUCCESS_HHE");
                if (!zzfhd.zza().zzac()) {
                    this.zzc.zzh().zzf();
                }
                this.zzc.zzh().zzc(null);
                try {
                    zzfit.zzb(((CnbResult) message.obj).getToken());
                    zzJ();
                    break;
                } catch (zzfge unused) {
                    this.zzb.sendEmptyMessage(43);
                    return;
                }
            case 43:
                OdsaLog.d("FAIL_CNB");
                if (!zzfhd.zza().zzac()) {
                    this.zzc.zzh().zzf();
                }
                this.zzc.zzh().zzc(null);
                this.zze.zzb();
                if (message.arg1 != 1) {
                    zzz();
                    break;
                } else {
                    this.zzb.obtainMessage(message.arg2, message.obj).sendToTarget();
                    break;
                }
            case 44:
                OdsaLog.d("NEED_MOBILE_DATA_ON_FOR_CNB");
                zzffn.zza zzaVarZza = zzffn.zza();
                zzaVarZza.zza(zzffo.MOBILE_DATA_REQUIRED);
                zzaVarZza.zzd(this.zzd.getState());
                this.zzd.obtainMessage(1, zzaVarZza.zze()).sendToTarget();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzF(Message message) {
        if (this.zzc.zzj() == null) {
            this.zze.zzb();
            zzz();
        }
        switch (message.what) {
            case 50:
                OdsaLog.d("START_SMS_OTP");
                zzfit.zzx();
                zzffn.zza zzaVarZza = zzffn.zza();
                zzaVarZza.zza(zzffo.SMS_OTP_MSISDN_REQUIRED);
                zzffn zzffnVarZze = zzaVarZza.zze();
                zzffnVarZze.zzg(this.zzd.getState());
                this.zzd.obtainMessage(1, zzffnVarZze).sendToTarget();
                break;
            case 51:
                OdsaLog.d("REQUEST_SMS_OTP_MSISDN");
                zzffn zzffnVar = (zzffn) message.obj;
                zzffnVar.zzg(this.zzd.getState());
                this.zzd.obtainMessage(1, zzffnVar).sendToTarget();
                break;
            case 52:
                OdsaLog.d("RECEIVE_SMS_OTP_MSISDN");
                this.zzc.zzj().zzb((String) message.obj);
                break;
            case 53:
                OdsaLog.d("REQUEST_SMS_OTP_CODE");
                zzffn zzffnVar2 = (zzffn) message.obj;
                zzffnVar2.zzg(this.zzd.getState());
                this.zzd.obtainMessage(1, zzffnVar2).sendToTarget();
                break;
            case 54:
                OdsaLog.d("RECEIVE_SMS_OTP_CODE");
                this.zzc.zzj().zzc((String) message.obj);
                break;
            case 55:
                OdsaLog.d("SUCCESS_SMS_OTP");
                try {
                    zzfit.zzb(((SmsOtpResult) message.obj).getToken());
                    zzK();
                    break;
                } catch (zzfge unused) {
                    this.zzb.sendEmptyMessage(56);
                    return;
                }
            case 56:
                OdsaLog.d("FAIL_SMS_OTP");
                this.zze.zzb();
                if (message.arg1 != 1) {
                    zzz();
                    break;
                } else {
                    this.zzb.obtainMessage(message.arg2, message.obj).sendToTarget();
                    break;
                }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzG(Message message) {
        if (this.zzc.zzl() == null) {
            this.zze.zzb();
            zzz();
        }
        switch (message.what) {
            case 60:
                OdsaLog.d("START_IP_AUTH");
                zzfit.zzx();
                if (!zzfhd.zza().zzac()) {
                    this.zzc.zzl().zzb(63, 62, 64);
                    break;
                } else {
                    this.zzb.sendEmptyMessage(63);
                    break;
                }
            case 61:
                OdsaLog.d("SUCCESS_IP_AUTH");
                if (!zzfhd.zza().zzac()) {
                    this.zzc.zzl().zzc();
                }
                try {
                    zzfit.zzb((String) message.obj);
                    zzJ();
                    break;
                } catch (zzfge unused) {
                    this.zzb.sendEmptyMessage(62);
                    return;
                }
            case 62:
                if (!zzfhd.zza().zzac()) {
                    this.zzc.zzl().zzc();
                }
                this.zze.zzb();
                if (message.arg1 != 1) {
                    zzz();
                    break;
                } else {
                    this.zzb.obtainMessage(message.arg2, message.obj).sendToTarget();
                    break;
                }
            case 63:
                OdsaLog.d("Network ready, starting IP auth");
                this.zzc.zzl().zza();
                break;
            case 64:
                OdsaLog.d("NEED_MOBILE_DATA_ON_FOR_IP_AUTH");
                zzffn.zza zzaVarZza = zzffn.zza();
                zzaVarZza.zza(zzffo.MOBILE_DATA_REQUIRED);
                zzaVarZza.zzd(this.zzd.getState());
                this.zzd.obtainMessage(1, zzaVarZza.zze()).sendToTarget();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0073 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void zzH(List<zzfei> list) {
        char c;
        OdsaLog.d("setAuthTypeListForSamsungDevice");
        for (zzfei zzfeiVar : list) {
            if (zzfeiVar.zzb()) {
                OdsaLog.s("auth name[" + zzfeiVar.zza() + "]");
                String strZza = zzfeiVar.zza();
                int iHashCode = strZza.hashCode();
                if (iHashCode == -1286567761) {
                    if (strZza.equals("OpenID Connect")) {
                        c = 2;
                    }
                    if (c != 0) {
                    }
                } else if (iHashCode != -1250573506) {
                    c = (iHashCode == 733271646 && strZza.equals(zzffm.zza)) ? (char) 0 : (char) 65535;
                    if (c != 0) {
                        if (c == 1) {
                            zzfhd.zza().zzk();
                            if (!this.zze.zzd(zzffp.SHARED_TOKEN)) {
                                this.zze.zzc(zzffp.EAP_AKA);
                            }
                        } else if (c == 2 && zzfhd.zza().zzq()) {
                            this.zze.zzc(zzffp.OPEN_ID);
                        }
                    } else if (zzfhd.zza().zzl()) {
                        this.zze.zzc(zzffp.SHARED_TOKEN);
                    } else {
                        OdsaLog.d("sharedtoken is not supported under android P : " + Build.VERSION.SDK_INT);
                    }
                } else {
                    if (strZza.equals("EAP-AKA")) {
                        c = 1;
                    }
                    if (c != 0) {
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void zzI(List<zzfei> list) {
        char c;
        OdsaLog.d("setAuthTypeListForNonSamsungDevice");
        for (zzfei zzfeiVar : list) {
            if (zzfeiVar.zzb()) {
                OdsaLog.s("auth name[" + zzfeiVar.zza() + "]");
                String strZza = zzfeiVar.zza();
                switch (strZza.hashCode()) {
                    case -1609770719:
                        if (strZza.equals("IP Auth")) {
                            c = 5;
                            break;
                        } else {
                            c = 65535;
                            break;
                        }
                    case -1364477020:
                        if (strZza.equals("SMS OTP")) {
                            c = 4;
                            break;
                        }
                        break;
                    case -1286567761:
                        if (strZza.equals("OpenID Connect")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -1250573506:
                        if (strZza.equals("EAP-AKA")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -588734741:
                        if (strZza.equals("Cellular Network Based")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 1261147005:
                        if (strZza.equals("OAuth2.0")) {
                            c = 2;
                            break;
                        }
                        break;
                }
                if (c == 0) {
                    zzfhd.zza().zzk();
                    if (!this.zze.zzd(zzffp.SHARED_TOKEN)) {
                        this.zze.zzc(zzffp.EAP_AKA);
                    }
                } else if (c == 1) {
                    this.zze.zzc(zzffp.OPEN_ID);
                } else if (c == 2) {
                    zzffe zzffeVar = this.zze;
                    zzffp zzffpVar = zzffp.EAP_AKA;
                    if (!zzffeVar.zzd(zzffpVar)) {
                        this.zze.zzc(zzffpVar);
                    }
                    this.zze.zzc(zzffp.OAUTH2);
                } else if (c == 3) {
                    this.zze.zzc(zzffp.CNB);
                } else if (c == 4) {
                    this.zze.zzc(zzffp.SMS_OTP);
                } else if (c == 5) {
                    this.zze.zzc(zzffp.IP_AUTH);
                }
            }
        }
    }

    private void zzJ() {
        OdsaLog.d("SUCCESS_AUTH");
        zzfki zzfkiVar = this.zzd;
        zzffn.zza zzaVarZza = zzffn.zza();
        zzaVarZza.zza(zzffo.SUCCESS);
        zzaVarZza.zzd(this.zzd.getState());
        zzfkiVar.obtainMessage(1, zzaVarZza.zze()).sendToTarget();
    }

    private void zzK() {
        OdsaLog.d("SUCCESS SMS OTP AUTH");
        zzfki zzfkiVar = this.zzd;
        zzffn.zza zzaVarZza = zzffn.zza();
        zzaVarZza.zza(zzffo.SMS_OTP_SUCCESS_NOTI);
        zzaVarZza.zzd(this.zzd.getState());
        zzfkiVar.obtainMessage(1, zzaVarZza.zze()).sendToTarget();
    }

    private boolean zzx() {
        return zzfit.zzl() == zzffr.OAUTH_2.ordinal() ? zzfit.zzf() != null : zzfit.zzd() != null;
    }

    private void zzy() {
        OdsaLog.d("startAuthFlow");
        zzfit.zzm();
        try {
            zzl();
            zzz();
        } catch (Exception e) {
            OdsaLog.d("authPriorityList information is wrong : ".concat(String.valueOf(e.getMessage())));
            this.zzb.sendEmptyMessage(71);
        }
    }

    private void zzz() {
        zzffp zzffpVarZza = this.zze.zza();
        if (zzffpVarZza != null) {
            this.zzb.sendEmptyMessage(zzffpVarZza.zzb(zzffpVarZza));
        } else {
            this.zzb.sendEmptyMessage(71);
        }
        Objects.toString(zzffpVarZza);
        OdsaLog.s("runNextAuthType - AuthType : ".concat(String.valueOf(zzffpVarZza)));
    }

    public void zza() {
        zzy();
    }

    public void zzb() {
        OdsaLog.d("AuthManager - requestAuthenticate");
        if (!zzx()) {
            zzy();
        } else {
            OdsaLog.d("Use the saved token");
            zzJ();
        }
    }

    public void zzc(int i, zzfel zzfelVar) {
        zzffp zzffpVarZza = this.zze.zza();
        if (zzffpVarZza == null) {
            this.zzb.obtainMessage(i, zzfelVar).sendToTarget();
        } else if (this.zze.zzg() == 1) {
            this.zzb.obtainMessage(zzffpVarZza.zzc(zzffpVarZza), 1, i, zzfelVar).sendToTarget();
        } else {
            this.zzb.sendEmptyMessage(zzffpVarZza.zzc(zzffpVarZza));
        }
    }

    public void zzd(String str) {
        try {
            zzl();
            this.zzb.obtainMessage(11, str).sendToTarget();
        } catch (Exception e) {
            OdsaLog.d("authPriorityList information is wrong : ".concat(String.valueOf(e.getMessage())));
            this.zzb.sendEmptyMessage(71);
        }
    }

    public void zze(String str) {
        this.zzb.obtainMessage(32, str).sendToTarget();
    }

    public void zzf(zzfgl zzfglVar) {
        this.zzb.obtainMessage(22, zzfglVar).sendToTarget();
    }

    public void zzg(String str) {
        this.zzb.obtainMessage(23, str).sendToTarget();
    }

    public void zzh(String str) {
        this.zzb.obtainMessage(52, str).sendToTarget();
    }

    public void zzi(String str) {
        this.zzb.obtainMessage(54, str).sendToTarget();
    }

    public void zzj() {
        this.zzb.sendEmptyMessage(56);
    }

    public void zzk(zzfjh zzfjhVar) {
        this.zzc.zza(zzfjhVar);
    }

    public void zzl() {
        List<zzfei> listZzN = zzfhd.zza().zzN();
        this.zze.zze();
        zzI(listZzN);
    }

    public boolean zzm(String str) {
        try {
            EapAkaTokenMessage eapAkaTokenMessage = (EapAkaTokenMessage) new zzjal().zzi(str, zzjgu.zzd(EapAkaTokenMessage.class));
            if (TextUtils.isEmpty(eapAkaTokenMessage.getAkaToken())) {
                OdsaLog.e("akaToken is empty");
                zzfit.zzm();
                return false;
            }
            String deviceId = eapAkaTokenMessage.getDeviceId();
            String strZzf = zzfkj.zzf(zzfhd.zza().zzu());
            OdsaLog.s("device id : aka : " + deviceId + " / cur : " + strZzf);
            if (deviceId.equals(strZzf)) {
                return true;
            }
            OdsaLog.e("device id is changed. Aka toke is invalid. Need re-auth");
            zzfit.zzm();
            return false;
        } catch (Exception e) {
            OdsaLog.e("Exception : ".concat(String.valueOf(e.getMessage())));
            zzfit.zzm();
            return false;
        }
    }

    public Handler zzn() {
        return this.zzb;
    }

    public zzffe zzo() {
        return this.zze;
    }
}
