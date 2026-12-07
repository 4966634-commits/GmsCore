package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.preference.PreferenceManager;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.util.HashMap;
import java.util.List;
import okhttp3.Cookie;

/* loaded from: classes3.dex */
public class zzfit {
    public static final String zza = "ES_ADDRESS";
    public static final String zzb = "ES_SENDERID";
    public static final String zzc = "PUSH_TOKEN";
    public static final String zzd = "APP_META_DATA";
    public static final String zze = "COOKIEJAR";
    public static final String zzf = "STRING_COOKIE_LIST";
    public static final String zzg = "COMPANION_DEVICE_IMEI";
    public static final String zzh = "ES_PROTOCOL_VERSION";
    private static final String zzi = "LAST_TOKEN_TYPE";
    private static final String zzj = "AUTH_TOKEN";
    private static final String zzk = "OAUTH_ACCESS_TOKEN";
    private static final String zzl = "OAUTH_REFRESH_TOKEN";
    private static final String zzm = "OAUTH_TOKEN_VALIDITY";
    private static final String zzn = "ES_PROTOCOL";
    private static final String zzo = "PREV_SUBSCRIPTION_ID";
    private static final String zzp = "DEFAULTKEY";
    private static SharedPreferences zzq;

    public static void zzA(int i) {
        zzJ(zzn, i);
    }

    public static int zzB() {
        return zzq.getInt(zzn, 0);
    }

    public static void zzC(String str) {
        zzI(zzo, str);
    }

    public static String zzD() {
        return zzq.getString(zzo, null);
    }

    public static void zzE() {
        OdsaLog.d("clear Previous subscriptionId");
        zzK(zzo);
    }

    public static SharedPreferences zzF() {
        return zzq;
    }

    private static HashMap<String, String> zzG() {
        try {
            return (HashMap) new zzjal().zzi(zzq.getString(zzj, null), zzjgu.zzc(new zzjgu<HashMap<String, String>>() { // from class: com.google.android.gms.internal.wear_companion.zzfit.1
            }.zzb()));
        } catch (Exception unused) {
            OdsaLog.d("The old format of token is saved");
            return null;
        }
    }

    private static void zzH(HashMap<String, String> map) {
        SharedPreferences.Editor editorEdit = zzq.edit();
        editorEdit.putString(zzj, new zzjal().zzd(map));
        editorEdit.apply();
    }

    private static void zzI(String str, String str2) {
        SharedPreferences.Editor editorEdit = zzq.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    private static void zzJ(String str, int i) {
        SharedPreferences.Editor editorEdit = zzq.edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    private static void zzK(String str) {
        SharedPreferences.Editor editorEdit = zzq.edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public static void zza(Context context) {
        zzq = PreferenceManager.getDefaultSharedPreferences(context);
    }

    public static void zzb(String str) {
        zzfhd.zza().zzi(str);
        zzk(zzffr.AUTH_TOKEN);
        HashMap<String, String> mapZzG = zzG();
        if (mapZzG == null) {
            mapZzG = new HashMap<>();
        }
        String strZza = zzfkh.zza(zzp);
        if (zzfhd.zza().zzw() != null) {
            strZza = zzfkh.zza(zzfhd.zza().zzw());
        } else if (zzfhd.zza().zzx() != null) {
            strZza = zzfkh.zza(zzfhd.zza().zzx());
        } else {
            OdsaLog.d("saved token with default key");
        }
        mapZzG.put(strZza, str);
        zzH(mapZzG);
    }

    public static void zzc(String str) {
        zzfhd.zza().zzi(str);
    }

    public static String zzd() {
        String strZzj = zzfhd.zza().zzj();
        if (strZzj != null) {
            return strZzj;
        }
        HashMap<String, String> mapZzG = zzG();
        if (mapZzG == null) {
            mapZzG = new HashMap<>();
        }
        return mapZzG.get(zzfkh.zza(zzfhd.zza().zzw() != null ? zzfhd.zza().zzw() : zzfhd.zza().zzx() != null ? zzfhd.zza().zzx() : zzp));
    }

    public static void zze(String str) {
        zzI(zzk, str);
    }

    public static String zzf() {
        return zzq.getString(zzk, null);
    }

    public static void zzg(String str) {
        zzI(zzl, str);
    }

    public static String zzh() {
        return zzq.getString(zzl, null);
    }

    public static void zzi(String str) {
        zzI(zzm, str);
    }

    public static String zzj() {
        return zzq.getString(zzm, null);
    }

    public static void zzk(zzffr zzffrVar) {
        zzJ(zzi, zzffrVar.ordinal());
    }

    public static int zzl() {
        return zzq.getInt(zzi, zzffr.AUTH_TOKEN.ordinal());
    }

    public static void zzm() {
        OdsaLog.d("clearAuthData");
        zzfhd.zza().zzi(null);
        zzK(zzi);
        zzK(zzj);
        zzK(zzk);
        zzK(zzl);
        zzK(zzm);
    }

    public static void zzn(String str) {
        SharedPreferences.Editor editorEdit = zzq.edit();
        editorEdit.putString(zzb, str);
        editorEdit.apply();
    }

    public static String zzo() {
        return zzq.getString(zzb, null);
    }

    public static void zzp(Object obj) {
        SharedPreferences.Editor editorEdit = zzq.edit();
        editorEdit.putString(zzc, new zzjal().zzd(obj));
        editorEdit.apply();
    }

    public static HashMap<String, String> zzq() {
        return (HashMap) new zzjal().zzi(zzq.getString(zzc, null), zzjgu.zzc(new zzjgu<HashMap<String, String>>() { // from class: com.google.android.gms.internal.wear_companion.zzfit.2
        }.zzb()));
    }

    public static void zzr(String str) {
        zzI(zzd, str);
    }

    public static String zzs() {
        return zzq.getString(zzd, null);
    }

    public static void zzt(List<Cookie> list) {
        SharedPreferences.Editor editorEdit = zzq.edit();
        editorEdit.putString(zze, new zzjal().zzd(list));
        editorEdit.apply();
    }

    public static List<Cookie> zzu() {
        List<Cookie> list = (List) new zzjal().zzi(zzq.getString(zze, null), zzjgu.zzc(new zzjgu<List<Cookie>>() { // from class: com.google.android.gms.internal.wear_companion.zzfit.3
        }.zzb()));
        if (list == null) {
            OdsaLog.d("cookies is null");
        }
        return list;
    }

    public static void zzv(@NonNull List<String> list) {
        SharedPreferences.Editor editorEdit = zzq.edit();
        editorEdit.putString(zzf, new zzjal().zzd(list));
        editorEdit.apply();
    }

    public static List<String> zzw() {
        List<String> list = (List) new zzjal().zzi(zzq.getString(zzf, null), zzjgu.zzc(new zzjgu<List<String>>() { // from class: com.google.android.gms.internal.wear_companion.zzfit.4
        }.zzb()));
        if (list == null) {
            OdsaLog.d("cookie list is null");
        }
        return list;
    }

    public static void zzx() {
        zzK(zze);
        zzK(zzf);
    }

    public static void zzy(String str) {
        zzI(zza, str);
    }

    public static String zzz() {
        return zzq.getString(zza, null);
    }
}
