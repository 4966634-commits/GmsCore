package com.google.android.libraries.wear.companion.odsa.push.esfcm;

import android.app.IntentService;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.internal.wear_companion.zzfdb;
import com.google.android.gms.internal.wear_companion.zzfit;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.push.esfcm.zza;
import com.google.firebase.iid.FirebaseInstanceId;

/* loaded from: classes4.dex */
public class EsFcmRegistrationService extends IntentService {
    private static final String zza = "EsFcmRegistrationService";
    private static String zzb = "";
    private static final String zzc = "com.samsung.android.hostmanager.action.FORCE_REFRESH_PUSH_TOKEN";

    public EsFcmRegistrationService() {
        super(zza);
    }

    private void zza(String str, String str2, int i) {
        OdsaLog.d("notifyTokenNotReady: ".concat(String.valueOf(str2)));
        zzfdb.zza(this).zzl(str, str2, i);
    }

    private void zzb(String str, String str2, int i) {
        OdsaLog.d("notifyTokenReady: ".concat(String.valueOf(str2)));
        zzfdb.zza(this).zzk(str, str2, i);
    }

    @Override // android.app.IntentService
    public void onHandleIntent(Intent intent) {
        String stringExtra = intent.getStringExtra(zza.zzc.zzc);
        int intExtra = intent.getIntExtra(zza.zzc.zze, 0);
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = zzfit.zzo();
            if (TextUtils.isEmpty(stringExtra)) {
                OdsaLog.d("SenderID is empty");
                return;
            }
        } else if (!zzb.equals(stringExtra)) {
            OdsaLog.d("SenderID is changed from " + zzb + " to " + stringExtra);
        }
        zzb = stringExtra;
        try {
            synchronized (zza) {
                try {
                    if (!TextUtils.isEmpty(zzb)) {
                        int i = 1;
                        if (intExtra == 1) {
                            OdsaLog.d("deleteInstanceID for refresh token");
                            FirebaseInstanceId.k().f();
                            getApplicationContext().sendBroadcast(new Intent(zzc), "com.samsung.android.hostmanager.permission.ACCESS_UNIFIED_HOST_MANAGER");
                        } else {
                            i = intExtra;
                        }
                        OdsaLog.d("Retrieve registration token for " + zzb);
                        String strQ = FirebaseInstanceId.k().q(zzb, "FCM");
                        OdsaLog.d("Registration token: " + strQ + " for " + zzb);
                        if (!TextUtils.isEmpty(strQ)) {
                            zzb(zzb, strQ, i);
                        }
                    }
                } finally {
                }
            }
        } catch (Exception e) {
            OdsaLog.e("onHandleIntent: ".concat(String.valueOf(e.getMessage())));
            zza(zzb, e.getMessage(), intExtra);
        }
    }
}
