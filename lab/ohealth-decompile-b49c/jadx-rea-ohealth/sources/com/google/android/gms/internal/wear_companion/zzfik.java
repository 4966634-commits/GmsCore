package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.gms.internal.wear_companion.zzfew;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.AcquireConfigurationResponse;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.CheckEligibilityResponse;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.ManageSubscriptionResponse;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.Request;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public abstract class zzfik extends Handler implements zzfim {
    protected static final int zza = 1;
    protected static final int zzb = 2;
    protected static final int zzc = 3;
    protected static final int zzd = 4;
    protected static final int zze = 5;
    protected static final int zzf = 6;
    protected static final int zzg = 7;
    protected static final int zzh = 8;
    protected static final int zzi = 9;
    protected static final int zzj = 10;
    protected static final int zzk = 11;
    protected static final int zzl = 12;
    protected static final int zzm = 13;
    protected static final int zzn = 14;
    protected static final int zzo = 100;
    private static final String zzx = "Content-type";
    private static final int zzy = 5000;
    private int zzA;
    private AtomicBoolean zzB;
    private int zzC;
    protected Context zzp;
    protected int zzq;
    protected Handler zzr;
    protected zzfhz zzs;
    protected zzfii zzt;
    protected zzjse zzu;
    protected zzjse zzv;
    protected zzjse zzw;
    private zzfio zzz;

    public zzfik(Context context, int i, Looper looper, Handler handler, zzfhz zzfhzVar) {
        super(looper);
        boolean z = false;
        this.zzB = new AtomicBoolean(false);
        this.zzu = new zzfif(this);
        this.zzv = new zzfig(this);
        this.zzw = new zzfih(this);
        this.zzp = context;
        this.zzq = i;
        this.zzr = handler;
        this.zzs = zzfhzVar;
        zzfio zzfioVar = new zzfio(context, this, zzfhzVar);
        this.zzz = zzfioVar;
        zzfie zzfieVarZzb = zzfioVar.zzb();
        AtomicBoolean atomicBoolean = this.zzB;
        if (zzfieVarZzb != null && !zzfieVarZzb.areAllRequiredPermissionsGranted(this.zzp)) {
            z = true;
        }
        atomicBoolean.set(z);
        this.zzC = this.zzs.zze();
        this.zzA = this.zzs.zzd();
        this.zzt = zzfii.NOT_STARTED;
    }

    private void zzl() {
        if (this.zzt == zzfii.CANCELED) {
            OdsaLog.e("Execution already canceled");
            sendEmptyMessage(8);
        } else {
            if (this.zzz == null) {
                OdsaLog.e("Invalid service interface");
                sendEmptyMessage(8);
                return;
            }
            sendEmptyMessageDelayed(100, this.zzA);
            OdsaLog.d("Sending checkEligibility request...");
            Request requestZza = zza(zzfij.CHECK_ELIGIBILITY);
            if (requestZza != null) {
                this.zzz.zzd(requestZza.toJson(), this.zzu);
            }
        }
    }

    private void zzm() {
        if (this.zzt == zzfii.CANCELED) {
            OdsaLog.e("Execution already canceled");
            sendEmptyMessage(10);
        } else {
            if (this.zzz == null) {
                OdsaLog.e("Invalid service interface");
                sendEmptyMessage(10);
                return;
            }
            sendEmptyMessageDelayed(100, this.zzA);
            OdsaLog.d("Sending acquireConfiguration request...");
            Request requestZza = zza(zzfij.ACQUIRE_CONFIGURATION);
            if (requestZza != null) {
                this.zzz.zzd(requestZza.toJson(), this.zzv);
            }
        }
    }

    private void zzn() {
        if (this.zzt == zzfii.CANCELED) {
            OdsaLog.e("Execution already canceled");
            sendEmptyMessage(12);
        } else {
            if (this.zzz == null) {
                OdsaLog.e("Invalid service interface");
                sendEmptyMessage(12);
                return;
            }
            sendEmptyMessageDelayed(100, this.zzA);
            OdsaLog.d("Sending manageSubscription request...");
            Request requestZza = zza(zzfij.MANAGE_SUBSCRIPTION);
            if (requestZza != null) {
                this.zzz.zzd(requestZza.toJson(), this.zzw);
            }
        }
    }

    private void zzo() {
        zzfio zzfioVar = this.zzz;
        if (zzfioVar != null) {
            zzfioVar.zzc();
            this.zzz = null;
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            this.zzz.zza();
            return;
        }
        if (i == 4) {
            this.zzt = zzfii.CANCELED;
            zzo();
            return;
        }
        if (i == 9) {
            zzm();
            return;
        }
        if (i == 11) {
            zzn();
            return;
        }
        if (i == 100) {
            OdsaLog.e("Timeout occurred");
            this.zzt = zzfii.CANCELED;
        } else if (i == 6) {
            zzo();
        } else {
            if (i != 7) {
                return;
            }
            zzl();
        }
    }

    public abstract Request zza(zzfij zzfijVar);

    public abstract void zzb(CheckEligibilityResponse checkEligibilityResponse);

    public abstract void zzc(AcquireConfigurationResponse acquireConfigurationResponse);

    public abstract void zzd(ManageSubscriptionResponse manageSubscriptionResponse);

    @Override // com.google.android.gms.internal.wear_companion.zzfim
    public void zze() {
        zzfii zzfiiVar = this.zzt;
        zzfii zzfiiVar2 = zzfii.RUNNING;
        if (zzfiiVar != zzfiiVar2 && zzfiiVar != zzfii.CANCELED) {
            this.zzt = zzfiiVar2;
            sendEmptyMessageDelayed(1, 1000L);
        } else {
            zzfii zzfiiVar3 = this.zzt;
            Objects.toString(zzfiiVar3);
            OdsaLog.e("Execution already ".concat(String.valueOf(zzfiiVar3)));
            sendEmptyMessage(2);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfim
    public void zzf() {
        zzfii zzfiiVar = this.zzt;
        zzfii zzfiiVar2 = zzfii.CANCELED;
        if (zzfiiVar == zzfiiVar2 || zzfiiVar == zzfii.NOT_STARTED) {
            zzfii zzfiiVar3 = this.zzt;
            Objects.toString(zzfiiVar3);
            OdsaLog.e("Execution already ".concat(String.valueOf(zzfiiVar3)));
        } else {
            OdsaLog.e("Canceling...");
            this.zzt = zzfiiVar2;
            removeCallbacksAndMessages(null);
            sendEmptyMessage(6);
        }
    }

    public boolean zzg(String... strArr) {
        for (int i = 0; i < strArr.length; i++) {
            if (TextUtils.isEmpty(strArr[i])) {
                OdsaLog.e(String.format("Parameter %d is invalid", Integer.valueOf(i)));
                return false;
            }
        }
        return true;
    }

    public final boolean zzh() {
        return this.zzB.get() && this.zzC > 0;
    }

    public final void zzi(int i) {
        OdsaLog.d(String.format("Retry after %d seconds", 5));
        sendEmptyMessageDelayed(i, 5000L);
        this.zzC--;
    }

    public final void zzj() {
        this.zzC = 0;
        this.zzB.set(false);
    }

    public zzfew zzk(String str, String str2, String str3) {
        zzfem zzfemVar = zzfem.GET;
        HashMap<String, String> map = new HashMap<>();
        if (!TextUtils.isEmpty(str)) {
            zzfemVar = zzfem.POST;
            map.put(zzx, str);
        } else if (!TextUtils.isEmpty(str3)) {
            str2 = str2 + "?" + str3;
            str3 = null;
        }
        zzfew.zza zzaVarZza = zzfew.zza();
        zzaVarZza.zza(zzfemVar);
        zzaVarZza.zzc(map);
        zzaVarZza.zzb(str2);
        zzaVarZza.zzd(str3);
        return zzaVarZza.zzf();
    }
}
