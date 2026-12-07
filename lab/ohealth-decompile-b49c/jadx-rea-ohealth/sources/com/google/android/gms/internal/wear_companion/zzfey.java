package com.google.android.gms.internal.wear_companion;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.wear_companion.zzffn;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
final class zzfey extends Handler {
    final /* synthetic */ zzfez zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfey(zzfez zzfezVar, Looper looper) {
        super(looper);
        this.zza = zzfezVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        super.handleMessage(message);
        int i = message.what;
        if (i == 0 || i == 1 || i == 2 || i == 3) {
            this.zza.zzA(message);
            return;
        }
        if (i == 71) {
            OdsaLog.d("FAIL_AUTH");
            zzfez zzfezVar = this.zza;
            zzfki zzfkiVar = zzfezVar.zzd;
            zzffn.zza zzaVarZza = zzffn.zza();
            zzaVarZza.zza(zzffo.AUTH_FAIL);
            zzaVarZza.zzd(zzfezVar.zzd.getState());
            zzaVarZza.zzc((zzfel) message.obj);
            zzfkiVar.obtainMessage(1, zzaVarZza.zze()).sendToTarget();
            return;
        }
        if (i == 72) {
            OdsaLog.d("FAIL_SERVER_ERROR");
            zzfez zzfezVar2 = this.zza;
            zzfki zzfkiVar2 = zzfezVar2.zzd;
            zzffn.zza zzaVarZza2 = zzffn.zza();
            zzaVarZza2.zza(zzffo.SERVER_FAIL);
            zzaVarZza2.zzd(zzfezVar2.zzd.getState());
            zzaVarZza2.zzc((zzfel) message.obj);
            zzfkiVar2.obtainMessage(1, zzaVarZza2.zze()).sendToTarget();
            return;
        }
        switch (i) {
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                this.zza.zzB(message);
                break;
            default:
                switch (i) {
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                        this.zza.zzC(message);
                        break;
                    default:
                        switch (i) {
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                                this.zza.zzD(message);
                                break;
                            default:
                                switch (i) {
                                    case 40:
                                    case 41:
                                    case 42:
                                    case 43:
                                    case 44:
                                        this.zza.zzE(message);
                                        break;
                                    default:
                                        switch (i) {
                                            case 50:
                                            case 51:
                                            case 52:
                                            case 53:
                                            case 54:
                                            case 55:
                                            case 56:
                                                this.zza.zzF(message);
                                                break;
                                            default:
                                                switch (i) {
                                                    case 60:
                                                    case 61:
                                                    case 62:
                                                    case 63:
                                                    case 64:
                                                        this.zza.zzG(message);
                                                        break;
                                                }
                                        }
                                }
                        }
                }
        }
    }
}
