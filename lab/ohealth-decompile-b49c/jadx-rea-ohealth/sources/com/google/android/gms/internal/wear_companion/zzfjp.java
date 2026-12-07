package com.google.android.gms.internal.wear_companion;

import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.wear_companion.zzfel;
import com.google.android.gms.internal.wear_companion.zzfjj;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.rest.ericsson.model.ResponseBase;
import java.util.List;

/* loaded from: classes3.dex */
public class zzfjp extends zzfjj {
    private static final int zze = 4;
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
                sendMessageDelayed(obtainMessage(2), 5000L);
            } else {
                if (i != 2) {
                    return;
                }
                OdsaLog.d("SEND_REQUEST_AFTER_5_SEC");
                this.zza.clone().zza(this.zzb);
            }
        }
    }

    public zzfjp(zzfki zzfkiVar, zzfki zzfkiVar2, zzfez zzfezVar) {
        super(zzfkiVar, zzfezVar);
        this.zzh = new zza(zzfkiVar2.getLooper());
    }

    private zzfel zzl(zzkac zzkacVar) {
        for (ResponseBase responseBase : (List) zzkacVar.zzh()) {
            int messageId = responseBase.getMessageId();
            if (messageId == 1 || messageId == 2) {
                zzfel.zza zzaVarZza = zzfel.zza();
                zzaVarZza.zza(zzfjm.zzg);
                zzaVarZza.zzb(String.valueOf(responseBase.getResponseCode()));
                return zzaVarZza.zzd();
            }
        }
        zzfel.zza zzaVarZza2 = zzfel.zza();
        zzaVarZza2.zza(zzfjm.zzg);
        zzaVarZza2.zzc("The message id received is wrong");
        return zzaVarZza2.zzd();
    }

    private int zzm(int i) {
        if (i == 1004) {
            return 2001;
        }
        if (i != 1006) {
            return (i == 1029 || i == 1046) ? 2001 : 4001;
        }
        return 3001;
    }

    private int zzn(int i) {
        if (i == 1004) {
            return 2001;
        }
        if (i != 1006) {
            return (i == 1024 || i == 1029) ? 2001 : 4001;
        }
        return 3001;
    }

    private int zzo(int i) {
        if (i != 1004) {
            return i != 1006 ? 4001 : 3001;
        }
        return 2001;
    }

    private int zzp(int i) {
        if (i != 1004) {
            return i != 1006 ? 4001 : 3001;
        }
        return 2001;
    }

    private boolean zzq(zzkac zzkacVar, zzjxr zzjxrVar, zzjxu zzjxuVar) {
        try {
            if (((ResponseBase) ((List) zzkacVar.zzh()).get(0)).getResponseCode() == 1111) {
                this.zzh.zza(zzjxrVar, zzjxuVar);
                this.zzh.sendEmptyMessage(1);
                return true;
            }
        } catch (Exception unused) {
            OdsaLog.d("Server response format is invalid");
        }
        throw new zzfjr();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjj
    public boolean zzc(String str, @NonNull zzkac zzkacVar, zzjxr zzjxrVar, zzjxu zzjxuVar) throws zzfjr {
        if (zzfjj.zza.equals(str)) {
            zzq(zzkacVar, zzjxrVar, zzjxuVar);
            return true;
        }
        for (ResponseBase responseBase : (List) zzkacVar.zzh()) {
            if (responseBase.getResponseCode() == 1026 || responseBase.getResponseCode() == 1001 || responseBase.getResponseCode() == 1005) {
                this.zzc.zza();
                return true;
            }
            if (responseBase.getResponseCode() == 1003) {
                this.zzc.zzd(responseBase.getAkaChallenge());
                return true;
            }
            if (responseBase.getResponseCode() == 1111) {
                this.zzh.zza(zzjxrVar, zzjxuVar);
                this.zzh.sendEmptyMessage(1);
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjj
    public int zzd(zzkac zzkacVar) {
        if (zzh(zzkacVar) || !zzkacVar.zzg()) {
            return 4001;
        }
        for (ResponseBase responseBase : (List) zzkacVar.zzh()) {
            int messageId = responseBase.getMessageId();
            if (messageId == 1200) {
                return zzm(responseBase.getResponseCode());
            }
            switch (messageId) {
                case zzfjm.zzp /* 1231 */:
                    return zzp(responseBase.getResponseCode());
                case zzfjm.zzq /* 1232 */:
                    return zzo(responseBase.getResponseCode());
                case zzfjm.zzr /* 1233 */:
                    return zzn(responseBase.getResponseCode());
            }
        }
        return 4001;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjj
    public zzfel zze(String str, zzkac zzkacVar) {
        if (zzh(zzkacVar)) {
            zzfel.zza zzaVarZza = zzfel.zza();
            zzaVarZza.zza(str);
            zzaVarZza.zzc("Server connection fail");
            return zzaVarZza.zzd();
        }
        if (!zzkacVar.zzg()) {
            zzfel.zza zzaVarZza2 = zzfel.zza();
            zzaVarZza2.zza(str);
            zzaVarZza2.zzb(String.valueOf(zzkacVar.zzd()));
            return zzaVarZza2.zzd();
        }
        if (zzfjj.zza.equals(str)) {
            return zzl(zzkacVar);
        }
        for (ResponseBase responseBase : (List) zzkacVar.zzh()) {
            int messageId = responseBase.getMessageId();
            if (messageId != 1200) {
                switch (messageId) {
                }
            }
            zzfel.zza zzaVarZza3 = zzfel.zza();
            zzaVarZza3.zza(str);
            zzaVarZza3.zzb(String.valueOf(responseBase.getResponseCode()));
            return zzaVarZza3.zzd();
        }
        zzfel.zza zzaVarZza4 = zzfel.zza();
        zzaVarZza4.zza(str);
        zzaVarZza4.zzc("The message id received is wrong");
        return zzaVarZza4.zzd();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjj
    public int zzf(zzkac zzkacVar) {
        if (zzkacVar == null || !zzkacVar.zzg()) {
            return 72;
        }
        try {
            int responseCode = ((ResponseBase) ((List) zzkacVar.zzh()).get(0)).getResponseCode();
            return (responseCode == 1001 || responseCode == 1020 || responseCode == 1005 || responseCode == 1006) ? 71 : 72;
        } catch (Exception unused) {
            return 72;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjj
    public boolean zzg() {
        if (this.zzd < 4) {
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
