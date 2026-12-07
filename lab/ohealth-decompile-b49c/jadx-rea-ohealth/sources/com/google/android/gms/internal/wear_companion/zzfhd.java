package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.gms.internal.wear_companion.zzfdd;
import com.google.android.gms.internal.wear_companion.zzfdf;
import com.google.android.gms.internal.wear_companion.zzfdh;
import com.google.android.gms.internal.wear_companion.zzfdj;
import com.google.android.gms.internal.wear_companion.zzfdl;
import com.google.android.gms.internal.wear_companion.zzfdn;
import com.google.android.gms.internal.wear_companion.zzfdp;
import com.google.android.gms.internal.wear_companion.zzfdr;
import com.google.android.gms.internal.wear_companion.zzfdu;
import com.google.android.gms.internal.wear_companion.zzfdw;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class zzfhd {
    private static zzfis zzj = new zzfis();
    private Context zza;
    private zza zzb;
    private Handler zzc;
    private zzffh zzd;
    private zzfjy zze;
    private ConnectivityManager zzf;
    private zzfdy zzh;
    private zzfgz zzi;
    private zzfiu zzk = new zzfhc(this);
    private int zzg = -1;

    public class zza extends zzfki {
        zzfdz zza;

        public zza(Looper looper) {
            super(looper);
        }

        @Override // com.google.android.gms.internal.wear_companion.zzfki, android.os.Handler
        public void handleMessage(Message message) throws JSONException {
            super.handleMessage(message);
            int i = message.what;
            if (i == 1) {
                OdsaLog.d("EVENT : INIT_REQUEST");
                zzfdq zzfdqVar = (zzfdq) message.obj;
                if (!zzfdqVar.zza()) {
                    zzfdz zzfdzVarZzx = zzfhd.this.zzx(1, 5000);
                    this.zza = zzfdzVarZzx;
                    obtainMessage(101, 2, 0, zzfdzVarZzx).sendToTarget();
                    return;
                }
                zzfhd.zzj.zza(zzfdqVar);
                zzfit.zzx();
                zzfhd.this.zzi = new zzfhb().zza(zzfhd.this.zza, zzfhd.zzj.zzs(), zzfhd.this);
                if (zzfhd.zzj.zzO() != null) {
                    zzfiw.zzb(zzfhd.this.zza).zzg(zzfhd.this.zzk);
                    zzfiw.zzb(zzfhd.this.zza).zze(zzfhd.zzj.zzO(), 0);
                    zzfiw.zzb(zzfhd.this.zza).zzd();
                }
                zzfdr.zza zzaVarZza = zzfdr.zza();
                zzaVarZza.zza(zzfeo.SUCCESS);
                zzaVarZza.zzb(1000);
                obtainMessage(2, zzaVarZza.zzd()).sendToTarget();
                return;
            }
            if (i == 2) {
                OdsaLog.d("EVENT : INIT_RESPONSE");
                zzfdr zzfdrVar = (zzfdr) message.obj;
                if (zzfhd.zzj.zzat() == 1) {
                    OdsaLog.d("wait until getting push token");
                    zzfhd.zzj.zzbJ(zzfdrVar);
                    return;
                } else {
                    zzfhd.zzj.zzbJ(null);
                    obtainMessage(101, 2, 0, message.obj).sendToTarget();
                    return;
                }
            }
            if (i == 3) {
                OdsaLog.d("EVENT : START_SUBSCRIPTION_REQUEST");
                zzfdv zzfdvVar = (zzfdv) message.obj;
                zzfhd.zzj.zzbN(null);
                if (zzfdvVar.zza()) {
                    zzfhd.zzj.zzbM(zzfdvVar.zzb());
                    zzfhd.this.zzi.startSubscription(zzfdvVar);
                    return;
                } else {
                    zzfdz zzfdzVarZzx2 = zzfhd.this.zzx(3, 5000);
                    this.zza = zzfdzVarZzx2;
                    obtainMessage(101, 4, 0, zzfdzVarZzx2).sendToTarget();
                    return;
                }
            }
            if (i == 5) {
                OdsaLog.d("EVENT : CANCEL_SUBSCRIPTION_REQUEST");
                zzfhd.this.zzb();
                zzfdf.zza zzaVarZza2 = zzfdf.zza();
                zzaVarZza2.zza(zzfeo.SUCCESS);
                zzaVarZza2.zzb(1000);
                zzfdf zzfdfVarZzd = zzaVarZza2.zzd();
                this.zza = zzfdfVarZzd;
                obtainMessage(101, 6, 0, zzfdfVarZzd).sendToTarget();
                return;
            }
            if (i == 7) {
                OdsaLog.d("EVENT : ACTIVATE_SERVICE_REQUEST");
                zzfdc zzfdcVar = (zzfdc) message.obj;
                zzfhd.zzj.zzbL(zzfdcVar.zzb());
                if (!zzfdcVar.zza()) {
                    zzfdz zzfdzVarZzx3 = zzfhd.this.zzx(7, 5000);
                    this.zza = zzfdzVarZzx3;
                    obtainMessage(101, 8, 0, zzfdzVarZzx3).sendToTarget();
                    return;
                }
                zzfhd.zzj.zzbM(zzfdcVar.zzc());
                zzfhd.zzj.zzn(zzfdcVar.zzd());
                if (zzfdcVar.zzb() != zzfeh.OTHER_CHANNEL || zzfhd.zzj.zzQ()) {
                    zzfhd.this.zzi.activateService(zzfdcVar);
                    return;
                }
                OdsaLog.d("This operator do not support this api");
                zzfdz zzfdzVarZzx4 = zzfhd.this.zzx(7, zzfes.zzC);
                this.zza = zzfdzVarZzx4;
                obtainMessage(101, 8, 0, zzfdzVarZzx4).sendToTarget();
                return;
            }
            if (i == 9) {
                OdsaLog.d("EVENT : CHECK_ONE_NUMBER_REQUEST");
                zzfdm zzfdmVar = (zzfdm) message.obj;
                if (!zzfdmVar.zza()) {
                    zzfdz zzfdzVarZzx5 = zzfhd.this.zzx(9, 5000);
                    this.zza = zzfdzVarZzx5;
                    obtainMessage(101, 10, 0, zzfdzVarZzx5).sendToTarget();
                    return;
                }
                zzfhd.zzj.zzm(zzfdmVar.zzb());
                if (zzfhd.zzj.zzP()) {
                    zzfhd.this.zzi.checkOneNumber(zzfdmVar);
                    return;
                }
                OdsaLog.d("This operator do not support this api");
                zzfdz zzfdzVarZzx6 = zzfhd.this.zzx(9, zzfes.zzC);
                this.zza = zzfdzVarZzx6;
                obtainMessage(101, 10, 0, zzfdzVarZzx6).sendToTarget();
                return;
            }
            if (i == 11) {
                OdsaLog.d("EVENT : CHECK_DOWNLOAD_INFO_REQUEST");
                zzfdi zzfdiVar = (zzfdi) message.obj;
                if (zzfdiVar.zza() && zzfhd.zzj.zzJ() == 3) {
                    zzfhd.zzj.zzm(zzfdiVar.zzb());
                    zzfhd.this.zzi.checkDownloadInfo(zzfdiVar);
                    return;
                } else {
                    zzfdz zzfdzVarZzx7 = zzfhd.this.zzx(11, zzfes.zzC);
                    this.zza = zzfdzVarZzx7;
                    obtainMessage(101, 12, 0, zzfdzVarZzx7).sendToTarget();
                    return;
                }
            }
            if (i == 13) {
                OdsaLog.d("EVENT : CHECK_ELIGIBLE_ONLY_REQUEST");
                zzfhd.this.zzi.checkEligibleOnly((zzfdk) message.obj);
                return;
            }
            if (i == 15) {
                OdsaLog.d("EVENT : CHANGE_SUBSCRIPTION_REQUEST");
                zzfdg zzfdgVar = (zzfdg) message.obj;
                zzfhd.zzj.zzbN(zzfdgVar.zzb());
                if (zzfdgVar.zza()) {
                    zzfhd.zzj.zzn(zzfdgVar.zzc());
                    zzfhd.this.zzi.changeSubscription(zzfdgVar);
                    return;
                } else {
                    zzfdz zzfdzVarZzx8 = zzfhd.this.zzx(15, 5000);
                    this.zza = zzfdzVarZzx8;
                    obtainMessage(101, 16, 0, zzfdzVarZzx8).sendToTarget();
                    return;
                }
            }
            if (i == 17) {
                OdsaLog.d("EVENT : DELETE_TOKEN_REQUEST");
                zzfit.zzm();
                zzfdp.zza zzaVarZza3 = zzfdp.zza();
                zzaVarZza3.zza(zzfeo.SUCCESS);
                zzaVarZza3.zzb(1000);
                zzfdp zzfdpVarZzd = zzaVarZza3.zzd();
                this.zza = zzfdpVarZzd;
                obtainMessage(101, 18, 0, zzfdpVarZzd).sendToTarget();
                return;
            }
            if (i == 19) {
                OdsaLog.d("EVENT : REFRESH_PUSH_TOKEN_REQUEST");
                String strZzw = zzfhd.zzj.zzw();
                String strZzD = zzfit.zzD();
                if (TextUtils.isEmpty(strZzw) || TextUtils.isEmpty(strZzD) || !strZzw.equals(strZzD)) {
                    OdsaLog.d("prevSubscriptionId : ".concat(String.valueOf(strZzD)));
                    zzfdz zzfdzVarZzx9 = zzfhd.this.zzx(19, 5000);
                    this.zza = zzfdzVarZzx9;
                    obtainMessage(101, 20, 0, zzfdzVarZzx9).sendToTarget();
                    return;
                }
                zzfdt zzfdtVar = (zzfdt) message.obj;
                if (zzfdtVar.zza() && zzfhd.zzj.zzat() == 2) {
                    zzfhd.this.zzi.registerPushToken(zzfdtVar);
                    return;
                }
                OdsaLog.d("pushTokenStatus : " + zzfhd.zzj.zzat());
                OdsaLog.d("not ready to refresh push token");
                zzfdz zzfdzVarZzx10 = zzfhd.this.zzx(19, 5000);
                this.zza = zzfdzVarZzx10;
                obtainMessage(101, 20, 0, zzfdzVarZzx10).sendToTarget();
                return;
            }
            if (i == 101) {
                OdsaLog.d("EVENT : SEND_RESPONSE : " + message.arg1);
                if (zzfhd.zzj.zzac()) {
                    zzfhd.this.zzw();
                }
                zzfdz zzfdzVar = (zzfdz) message.obj;
                zzfhd.this.zzv(zzfdzVar);
                zzfhd.this.zzc.obtainMessage(message.arg1, zzfdzVar).sendToTarget();
                return;
            }
            switch (i) {
                case 24:
                    OdsaLog.d("EVENT : CHECK_MOBILE_DATA_CONNECTION");
                    if (zzfhd.this.zzi != null) {
                        zzfhd.this.zzg = message.arg1;
                        zzfhd.this.zzh = (zzfdy) message.obj;
                        if (!zzfhd.zzj.zzac()) {
                            zzfhd zzfhdVar = zzfhd.this;
                            obtainMessage(zzfhdVar.zzg, zzfhdVar.zzh).sendToTarget();
                            zzfhd.this.zzg = -1;
                            break;
                        } else {
                            OdsaLog.d("need to check mobile data connection");
                            zzfhd zzfhdVar2 = zzfhd.this;
                            zzfhdVar2.zze = new zzfjy(zzfhdVar2.zza, zzfhd.zzj.zzs());
                            zzfhd zzfhdVar3 = zzfhd.this;
                            zzfhdVar3.zzd = new zzffh(zzfhdVar3.zza, zzfhdVar3.zzb, zzfhdVar3.zze);
                            zzfhd.this.zzd.zza(25, 26, 27);
                            break;
                        }
                    } else {
                        OdsaLog.d("NOT_INITIALIZED");
                        this.zza = zzfhd.this.zzx(message.arg1, zzfes.zzD);
                        obtainMessage(101, zzfhi.zza(message.arg1), 0, this.zza).sendToTarget();
                        break;
                    }
                case 25:
                    OdsaLog.d("EVENT : SUCCESS_BIND_MOBILE_DATA");
                    zzfhd zzfhdVar4 = zzfhd.this;
                    obtainMessage(zzfhdVar4.zzg, zzfhdVar4.zzh).sendToTarget();
                    zzfhd.this.zzg = -1;
                    break;
                case 26:
                    OdsaLog.d("EVENT : FAIL_BIND_MOBILE_DATA");
                    zzfhd zzfhdVar5 = zzfhd.this;
                    this.zza = zzfhdVar5.zzx(zzfhdVar5.zzg, 3002);
                    obtainMessage(101, zzfhi.zza(zzfhd.this.zzg), 0, this.zza).sendToTarget();
                    zzfhd.this.zzg = -1;
                    break;
                case 27:
                    OdsaLog.d("EVENT : NEED_MOBILE_DATA_ON");
                    zzfhd zzfhdVar6 = zzfhd.this;
                    this.zza = zzfhdVar6.zzx(zzfhdVar6.zzg, 3002);
                    obtainMessage(101, zzfhi.zza(zzfhd.this.zzg), 0, this.zza).sendToTarget();
                    zzfhd.this.zzg = -1;
                    break;
            }
        }
    }

    public zzfhd(Context context, Looper looper, Handler handler) {
        this.zza = context;
        this.zzb = new zza(looper);
        this.zzc = handler;
        this.zzf = (ConnectivityManager) context.getSystemService("connectivity");
        zzfit.zza(context);
    }

    public static zzfis zza() {
        return zzj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzv(zzfdz zzfdzVar) {
        if (zzfdzVar == null) {
            OdsaLog.e("response is null");
            return;
        }
        OdsaLog.d("response result : " + zzfdzVar.zzf() + " resultCode : " + zzfdzVar.zzg());
        if (zzfdzVar.zzh() != null) {
            OdsaLog.d("EsErrorCode api : " + zzfdzVar.zzh().zzb() + " ErrCode : " + zzfdzVar.zzh().zzc());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzw() {
        if (this.zzd == null) {
            OdsaLog.d("networkManager is null");
        } else {
            OdsaLog.d("release mobile data connection");
            this.zzd.zzb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public zzfdz zzx(int i, int i2) {
        OdsaLog.d("makeFailResponse - event : " + i);
        if (i == 1) {
            zzfdr.zza zzaVarZza = zzfdr.zza();
            zzaVarZza.zza(zzfeo.FAIL);
            zzaVarZza.zzb(i2);
            return zzaVarZza.zzd();
        }
        if (i == 3) {
            zzfdw.zza zzaVarZza2 = zzfdw.zza();
            zzaVarZza2.zza(zzfeo.FAIL);
            zzaVarZza2.zzb(i2);
            return zzaVarZza2.zzg();
        }
        if (i == 7) {
            zzfdd.zza zzaVarZza3 = zzfdd.zza();
            zzaVarZza3.zza(zzfeo.FAIL);
            zzaVarZza3.zzb(i2);
            zzaVarZza3.zzd(zza().zzaz());
            return zzaVarZza3.zzg();
        }
        if (i == 9) {
            zzfdn.zza zzaVarZza4 = zzfdn.zza();
            zzaVarZza4.zza(zzfeo.FAIL);
            zzaVarZza4.zzb(i2);
            return zzaVarZza4.zzg();
        }
        if (i == 11) {
            zzfdj.zza zzaVarZza5 = zzfdj.zza();
            zzaVarZza5.zza(zzfeo.FAIL);
            zzaVarZza5.zzb(i2);
            return zzaVarZza5.zzf();
        }
        if (i == 13) {
            zzfdl.zza zzaVarZza6 = zzfdl.zza();
            zzaVarZza6.zza(zzfeo.FAIL);
            zzaVarZza6.zzb(i2);
            return zzaVarZza6.zze();
        }
        if (i == 15) {
            zzfdh.zza zzaVarZza7 = zzfdh.zza();
            zzaVarZza7.zza(zzfeo.FAIL);
            zzaVarZza7.zzb(i2);
            zzaVarZza7.zzc(zza().zzaB());
            return zzaVarZza7.zzf();
        }
        if (i != 19) {
            return null;
        }
        zzfdu.zza zzaVarZza8 = zzfdu.zza();
        zzaVarZza8.zza(zzfeo.SUCCESS);
        zzaVarZza8.zzb(i2);
        return zzaVarZza8.zze();
    }

    public void zzb() {
        zzfgz zzfgzVar = this.zzi;
        if (zzfgzVar != null) {
            zzfgzVar.cancel();
        }
    }

    public zza zzc() {
        return this.zzb;
    }
}
