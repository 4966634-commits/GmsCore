package com.google.android.gms.internal.wear_companion;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.wear_companion.zzfel;
import com.google.android.gms.internal.wear_companion.zzfjj;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
public class zzfju extends zzfjj {
    private static final int zze = 3;
    private static final int zzf = 1;
    private static final int zzg = 2;
    private final zzfjj.zza zzh;

    public class zza extends zzfjj.zza {
        public zza(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                OdsaLog.d("START_TIMER");
                sendMessageDelayed(obtainMessage(2), message.arg1);
            } else {
                if (i != 2) {
                    return;
                }
                OdsaLog.d("SEND_REQUEST_AFTER_5_SEC");
                this.zza.clone().zza(this.zzb);
            }
        }
    }

    public zzfju(zzfki zzfkiVar, zzfez zzfezVar) {
        super(zzfkiVar, zzfezVar);
        this.zzh = new zza(zzfkiVar.getLooper());
    }

    private int zzl(@NonNull zzkac zzkacVar) {
        String str = zzkacVar.zzf().get("Retry-After");
        OdsaLog.d("Retry-After : ".concat(String.valueOf(str)));
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            OdsaLog.e("failed to parse retry-after value");
            return 0;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjj
    public boolean zzc(String str, @NonNull zzkac zzkacVar, zzjxr zzjxrVar, zzjxu zzjxuVar) {
        if (zzfhd.zza().zzJ() == 3) {
            int iZzd = zzkacVar.zzd();
            if (iZzd != 503) {
                if (iZzd == 511) {
                    this.zzc.zza();
                    return true;
                }
            } else if (zzl(zzkacVar) > 0) {
                this.zzh.zza(zzjxrVar, zzjxuVar);
                this.zzh.obtainMessage(1, zzl(zzkacVar), 0).sendToTarget();
                return true;
            }
        } else {
            int iZzd2 = zzkacVar.zzd();
            if (iZzd2 == 500 || iZzd2 == 501) {
                zzjxrVar.clone().zza(zzjxuVar);
                return true;
            }
            if (iZzd2 == 511) {
                this.zzc.zza();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjj
    public int zzd(zzkac zzkacVar) {
        int iZzd;
        if (zzh(zzkacVar) || (iZzd = zzkacVar.zzd()) == 403 || iZzd == 500) {
            return 2001;
        }
        return iZzd != 503 ? 4001 : 2002;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjj
    public zzfel zze(String str, zzkac zzkacVar) {
        if (zzh(zzkacVar)) {
            zzfel.zza zzaVarZza = zzfel.zza();
            zzaVarZza.zza(str);
            zzaVarZza.zzc("Server connection fail");
            return zzaVarZza.zzd();
        }
        zzfel.zza zzaVarZza2 = zzfel.zza();
        zzaVarZza2.zza(str);
        zzaVarZza2.zzb(String.valueOf(zzkacVar.zzd()));
        return zzaVarZza2.zzd();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjj
    public int zzf(zzkac zzkacVar) {
        return (zzkacVar == null || !zzkacVar.zzg()) ? 72 : 71;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjj
    public boolean zzg() {
        if (this.zzd < 3) {
            return false;
        }
        OdsaLog.d("Rest retry count exceeded");
        return true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjj
    public void zzi() {
        zzfjj.zza zzaVar = this.zzh;
        if (zzaVar == null || !zzaVar.hasMessages(2)) {
            return;
        }
        OdsaLog.d("remove timer msg : SEND_REQUEST_AFTER_5_SEC");
        this.zzh.removeMessages(2);
    }
}
