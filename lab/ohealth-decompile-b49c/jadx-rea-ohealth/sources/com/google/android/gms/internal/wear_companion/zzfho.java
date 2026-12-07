package com.google.android.gms.internal.wear_companion;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
final class zzfho extends zzfki {
    final /* synthetic */ zzfhp zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfho(zzfhp zzfhpVar, Looper looper) {
        super(looper);
        this.zza = zzfhpVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfki, android.os.Handler
    public final void handleMessage(Message message) {
        super.handleMessage(message);
        int i = message.what;
        if (i == 0) {
            zzfdy zzfdyVar = (zzfdy) message.obj;
            if (!zzfdyVar.zzh()) {
                this.zza.mAuthManager.zzb();
                return;
            }
            zzfeb zzfebVarZzi = zzfdyVar.zzi();
            if (zzfebVarZzi.zza()) {
                this.zza.mAuthManager.zze(zzfebVarZzi.zzf());
                return;
            } else {
                this.zza.mAuthManager.zzb();
                return;
            }
        }
        if (i == 1) {
            zzffn zzffnVar = (zzffn) message.obj;
            zzfhp zzfhpVar = this.zza;
            zzfhpVar.mEsErrorCode = zzffnVar.zzd();
            switch (zzfhn.zza[zzffnVar.zzb().ordinal()]) {
                case 1:
                    zzfhpVar.sendResponse(zzfeo.FAIL, 5000);
                    break;
                case 2:
                    int i2 = zzfhpVar.zzc;
                    if (i2 != 1000 && i2 != 1047) {
                        sendEmptyMessage(10);
                        break;
                    } else {
                        sendEmptyMessage(19);
                        break;
                    }
                case 3:
                    zzfhpVar.sendResponse(zzfeo.FAIL, 3001);
                    break;
                case 4:
                    zzfhpVar.sendResponse(zzfeo.FAIL, 4001);
                    break;
                case 5:
                    zzfhpVar.mWebViewData = zzffnVar.zzc();
                    zzfhpVar.sendResponse(zzfeo.SUCCESS, 1001);
                    break;
                case 6:
                    zzfhpVar.sendResponse(zzfeo.SUCCESS, 3002);
                    break;
            }
        }
        switch (i) {
            case 10:
                this.zza.zzb();
                break;
            case 11:
                this.zza.zzd();
                break;
            case 12:
                if (zzfhd.zza().zzat() == 2) {
                    this.zza.zzbc(zzfkj.zzf(zzfit.zzq().get(zzfhd.zza().zzO())));
                    break;
                }
                break;
            case 13:
                this.zza.zzg();
                break;
            default:
                switch (i) {
                    case 18:
                        zzfdy zzfdyVar2 = (zzfdy) message.obj;
                        zzfhp zzfhpVar2 = this.zza;
                        zzfhpVar2.mAuthManager.zzk(zzfhpVar2.zza);
                        String strZzd = zzfit.zzd();
                        if (!TextUtils.isEmpty(strZzd)) {
                            if (!zzfhpVar2.mAuthManager.zzm(strZzd)) {
                                OdsaLog.d("invalid format");
                                obtainMessage(0, zzfdyVar2).sendToTarget();
                                break;
                            } else {
                                int i3 = zzfhpVar2.zzc;
                                if (i3 != 1000 && i3 != 1047) {
                                    sendEmptyMessage(10);
                                    break;
                                } else {
                                    sendEmptyMessage(19);
                                    break;
                                }
                            }
                        } else {
                            OdsaLog.d("authToken is empty");
                            obtainMessage(0, zzfdyVar2).sendToTarget();
                            break;
                        }
                    case 19:
                        int i4 = this.zza.mUIMediatorRequest;
                        if (i4 != 3 && i4 != 7 && i4 != 9 && i4 != 15) {
                            if (i4 == 19) {
                                sendEmptyMessage(12);
                                break;
                            }
                        } else {
                            sendEmptyMessage(11);
                            break;
                        }
                        break;
                    case 20:
                        this.zza.mFlowManager.zzc().sendEmptyMessage(22);
                        break;
                }
        }
    }
}
