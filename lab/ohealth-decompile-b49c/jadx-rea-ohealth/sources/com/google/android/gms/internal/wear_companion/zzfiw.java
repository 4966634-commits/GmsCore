package com.google.android.gms.internal.wear_companion;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Process;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.a;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.google.android.libraries.wear.companion.odsa.push.esfcm.EsFcmRegistrationService;
import com.google.android.libraries.wear.companion.odsa.push.esfcm.zza;
import com.google.firebase.iid.FirebaseInstanceId;
import com.oplus.aiunit.vision.nr7;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class zzfiw {
    private static zzfiu zzb = null;
    private static boolean zzg = false;
    private static zzfiw zzh;
    private Context zza;
    private HashMap<String, String> zzc;
    private String zzd;
    private zza zze;
    private String zzf;

    public class zza extends BroadcastReceiver {
        private IntentFilter zzb;

        public zza() {
            this.zzb = null;
            IntentFilter intentFilter = new IntentFilter();
            this.zzb = intentFilter;
            intentFilter.addAction(zza.C0205zza.zzb);
            this.zzb.addAction(zza.C0205zza.zzc);
            this.zzb.addAction(zza.C0205zza.zza);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null) {
                return;
            }
            try {
                if (intent.getAction().equals(zza.C0205zza.zza)) {
                    OdsaLog.d("ACTION_RECEIVED_PUSH_MESSAGE");
                    String stringExtra = intent.getStringExtra(zza.zzc.zzc);
                    zzfiw.this.zzf = intent.getStringExtra(zza.zzc.zzd);
                    if (TextUtils.isEmpty(zzfiw.this.zzd)) {
                        OdsaLog.d("keep push message before getting setOperatorInfo");
                        return;
                    }
                    if (!TextUtils.isEmpty(stringExtra) && zzfiw.this.zzd.equals(stringExtra)) {
                        zzfiw zzfiwVar = zzfiw.this;
                        zzfiwVar.zzt(zzfiwVar.zzf);
                        return;
                    }
                    OdsaLog.d("Ignore push message from incorrect sender : " + stringExtra);
                    zzfiw.this.zzf = null;
                    return;
                }
                if (zzfiw.zzb == null) {
                    OdsaLog.e("unexpected intent " + intent.getAction() + " is received for pid : " + Process.myPid());
                    zzfiw.this.zza.unregisterReceiver(zzfiw.this.zze);
                    return;
                }
                if (!intent.getAction().equals(zza.C0205zza.zzb)) {
                    if (intent.getAction().equals(zza.C0205zza.zzc)) {
                        OdsaLog.d("ACTION_ESGCM_TOKEN_NOT_READY");
                        String stringExtra2 = intent.getStringExtra(zza.zzc.zzc);
                        String stringExtra3 = intent.getStringExtra(zza.zzc.zza);
                        OdsaLog.d("errorType : " + stringExtra3);
                        if (TextUtils.isEmpty(stringExtra3)) {
                            return;
                        }
                        zzfiw.this.zzc.put(stringExtra2, stringExtra3);
                        zzfhd.zza().zzbF(zzfiw.this.zzc);
                        zzfit.zzp(zzfiw.this.zzc);
                        zzfiw.zzb.zza(0);
                        return;
                    }
                    return;
                }
                OdsaLog.d("ACTION_ESGCM_TOKEN_READY");
                String stringExtra4 = intent.getStringExtra(zza.zzc.zzc);
                String stringExtra5 = intent.getStringExtra(zza.zzc.zzb);
                int intExtra = intent.getIntExtra(zza.zzc.zze, 0);
                OdsaLog.d("Retrieved GCM token: " + stringExtra5 + " for " + stringExtra4);
                if (!TextUtils.isEmpty(stringExtra5)) {
                    zzfiw.this.zzc.put(stringExtra4, stringExtra5);
                    zzfit.zzp(zzfiw.this.zzc);
                    zzfiw.zzb.zza(2);
                }
                if (intExtra == 1) {
                    zzfiw.zzb.zzb();
                }
            } catch (Exception unused) {
                OdsaLog.e("Exception on PushManager");
            }
        }

        public IntentFilter zza() {
            return this.zzb;
        }
    }

    private zzfiw() {
        this.zze = null;
    }

    public static void zza(Context context) {
        if (!zzg) {
            zzfiw zzfiwVar = zzfix.zza;
            zzh = zzfiwVar;
            zzfiwVar.zzc(context);
            zzg = true;
        }
        if (FirebaseInstanceId.k() == null) {
            try {
                nr7.q(context);
            } catch (Exception unused) {
                OdsaLog.e("init Default FirebaseApp Failure");
            }
        }
    }

    public static zzfiw zzb(Context context) {
        zza(context);
        return zzh;
    }

    private boolean zzs(Context context) {
        int iG = a.m().g(context);
        OdsaLog.e("checkPlayServices resultCode : " + iG);
        return iG == 0 || iG == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzt(String str) throws JSONException {
        OdsaLog.s("handlePushMessage : ".concat(String.valueOf(str)));
        int iZzB = zzfit.zzB();
        if (iZzB == 1) {
            OdsaLog.d("parseSamsungPushMessage");
            zzu(str);
        } else if (iZzB == 2) {
            OdsaLog.d("parseEricssonPushMessage");
            zzv(str);
        } else if (iZzB != 3) {
            OdsaLog.e("NOT Supported Vendor");
        } else {
            OdsaLog.d("parseSamsungPushMessage");
            zzw(str);
        }
        this.zzf = null;
    }

    private void zzu(String str) throws JSONException {
        if (str == null || str.isEmpty()) {
            OdsaLog.e("pushMessage is invalid");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(zzfjs.zzaA);
            OdsaLog.d("Notification Event appName : " + string);
            zzfds zzfdsVar = new zzfds();
            if (!"CompanionDevice".equals(string)) {
                OdsaLog.e("NOT Supported app");
                return;
            }
            switch (Integer.parseInt(jSONObject.getString(zzfjs.zzaB))) {
                case 0:
                    OdsaLog.e("Notification Event : AGREEMENT_COMPLETED");
                    zzfdsVar.zzb(zzfer.AGREEMENT_COMPLETED);
                    break;
                case 1:
                    OdsaLog.e("Notification Event : PLAN_SELECTION_COMPLETED");
                    zzfdsVar.zzb(zzfer.PLAN_SELECTION_COMPLETED);
                    break;
                case 2:
                    OdsaLog.e("Notification Event : SERVICE_ACTIVATED");
                    zzfdsVar.zzb(zzfer.SERVICE_ACTIVATED);
                    break;
                case 3:
                    OdsaLog.e("Notification Event : SERVICE_DEACTIVATED");
                    zzfdsVar.zzb(zzfer.SERVICE_DEACTIVATED);
                    break;
                case 4:
                    OdsaLog.e("Notification Event : CONFIG_CHANGED");
                    zzfdsVar.zzb(zzfer.CONFIG_CHANGED);
                    break;
                case 5:
                    OdsaLog.e("Notification Event : SUBSCRIPTION_UNSUBSCRIBED");
                    zzfdsVar.zzb(zzfer.SUBSCRIPTION_UNSUBSCRIBED);
                    break;
                case 6:
                    OdsaLog.e("Notification Event : SUBSCRIPTION_EXPIRED");
                    zzfdsVar.zzb(zzfer.SUBSCRIPTION_EXPIRED);
                    break;
                case 7:
                    OdsaLog.e("Notification Event : ELIGIBILITY_CHANGED");
                    zzfdsVar.zzb(zzfer.ELIGIBILITY_CHANGED);
                    break;
                case 8:
                    OdsaLog.e("Notification Event : GUIDE_TO_SUBSCRIPTION");
                    zzfdsVar.zzb(zzfer.READY_TO_DOWNLOAD_PROFILE);
                    break;
                default:
                    OdsaLog.e("NOT Supported Notification Event");
                    return;
            }
            zzfdb.zza(this.zza).zzj(zzfdsVar);
        } catch (JSONException e) {
            OdsaLog.e("JSONException: ".concat(String.valueOf(e.getMessage())));
        }
    }

    private void zzv(String str) throws JSONException {
        if (str == null || str.isEmpty()) {
            OdsaLog.e("pushMessage is invalid");
            return;
        }
        try {
            String string = new JSONObject(new JSONObject(str).getString(zzfjm.zzS)).getString(zzfjm.zzT);
            OdsaLog.d("Notification Event eventType : " + string);
            if (string.equals(zzfjm.zzX)) {
                OdsaLog.e("Notification Event : Service Activated");
                zzfdb.zza(this.zza).zzj(new zzfds(zzfer.SERVICE_ACTIVATED));
            } else if (string.equals(zzfjm.zzY)) {
                OdsaLog.e("Notification Event : Service Deactivated");
                zzfdb.zza(this.zza).zzj(new zzfds(zzfer.SERVICE_DEACTIVATED));
            }
        } catch (JSONException e) {
            OdsaLog.e("JSONException: ".concat(String.valueOf(e.getMessage())));
        }
    }

    private void zzw(String str) throws JSONException {
        if (str == null || str.isEmpty()) {
            OdsaLog.e("pushMessage is invalid");
            return;
        }
        try {
            String string = new JSONObject(str).getString(zzfjs.zzaA);
            OdsaLog.d("Notification Event appName : " + string);
            zzfds zzfdsVar = new zzfds();
            if (!zzfjs.zzP.equals(string)) {
                OdsaLog.e("NOT Supported app");
                return;
            }
            OdsaLog.d("TS43 Notification Event");
            zzfdsVar.zzb(zzfer.READY_TO_DOWNLOAD_PROFILE);
            zzfdb.zza(this.zza).zzj(zzfdsVar);
        } catch (JSONException e) {
            OdsaLog.e("JSONException: ".concat(String.valueOf(e.getMessage())));
        }
    }

    public void zzc(Context context) {
        OdsaLog.d("PushManager init");
        this.zza = context;
        this.zzc = new HashMap<>();
        this.zzd = null;
        zza zzaVar = new zza();
        this.zze = zzaVar;
        ContextCompat.registerReceiver(this.zza, zzaVar, zzaVar.zza(), "com.samsung.android.hostmanager.permission.ACCESS_UNIFIED_HOST_MANAGER", null, 2);
        this.zzf = null;
        OdsaLog.d("PushManager registerReceiver with permission");
        try {
            try {
                OdsaLog.d("Default FirebaseApp name : " + nr7.l().m());
            } catch (Exception unused) {
                OdsaLog.e("init Default FirebaseApp Failure");
            }
        } catch (Exception unused2) {
            nr7.q(this.zza);
        }
    }

    public void zzd() throws JSONException {
        OdsaLog.d("checkUnhandledPushMessage");
        if (TextUtils.isEmpty(this.zzf)) {
            return;
        }
        zzt(this.zzf);
    }

    public void zze(String str, int i) {
        OdsaLog.d("generateFcmToken");
        this.zzd = str;
        zzb.zza(0);
        if (TextUtils.isEmpty(this.zzd)) {
            OdsaLog.d("senderId is empty");
            return;
        }
        if (!zzs(this.zza)) {
            OdsaLog.d("checkPlayServices error");
            this.zzc.put(this.zzd, zza.zzb.zzi);
            zzfit.zzp(this.zzc);
        } else {
            zzb.zza(1);
            Intent intent = new Intent(this.zza, (Class<?>) EsFcmRegistrationService.class);
            intent.putExtra(zza.zzc.zzc, this.zzd);
            intent.putExtra(zza.zzc.zze, i);
            this.zza.startService(intent);
        }
    }

    public boolean zzf(String str) {
        OdsaLog.d("verifyStoredEsGcmToken for ".concat(String.valueOf(str)));
        HashMap<String, String> mapZzq = zzfit.zzq();
        if (mapZzq == null) {
            OdsaLog.d("storedEsGcmTokenMap is not exist");
            return false;
        }
        String str2 = mapZzq.get(str);
        if (str2 == null || TextUtils.isEmpty(str2)) {
            OdsaLog.d("storedEsGcmToken is not exist");
            return false;
        }
        if (str2.equals(zza.zzb.zzd) || str2.equals(zza.zzb.zzc) || str2.equals(zza.zzb.zzg) || str2.equals(zza.zzb.zze) || str2.equals(zza.zzb.zzf) || str2.equals(zza.zzb.zzb) || str2.equals(zza.zzb.zzh) || str2.equals(zza.zzb.zzi)) {
            OdsaLog.d("storedEsGcmToken is error : ".concat(str2));
            return false;
        }
        this.zzc.put(this.zzd, str2);
        OdsaLog.d("Stored EsGcmToken : ".concat(str2));
        return true;
    }

    public void zzg(zzfiu zzfiuVar) {
        OdsaLog.d("setOnPushTokenReadyListener");
        zzb = zzfiuVar;
    }

    public zzfiu zzh() {
        OdsaLog.d("getOnPushTokenReadyListener");
        return zzb;
    }

    public void zzi(String str, String str2, int i) {
        OdsaLog.d("ACTION_ESGCM_TOKEN_READY " + i);
        OdsaLog.d("Retrieved GCM token: " + str2 + " for " + str);
        if (!TextUtils.isEmpty(str2)) {
            this.zzc.put(str, str2);
            zzfit.zzp(this.zzc);
            zzb.zza(2);
        }
        if (i == 1) {
            zzb.zzb();
        }
    }

    public void zzj(String str, String str2, int i) {
        OdsaLog.d("ACTION_ESGCM_TOKEN_NOT_READY " + i);
        OdsaLog.d("errorType : ".concat(String.valueOf(str2)));
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.zzc.put(str, str2);
        zzfhd.zza().zzbF(this.zzc);
        zzfit.zzp(this.zzc);
        zzb.zza(0);
    }
}
