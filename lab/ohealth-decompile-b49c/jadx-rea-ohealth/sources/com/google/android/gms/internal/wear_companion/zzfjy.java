package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import androidx.autofill.HintConstants;
import com.google.android.gms.wearable.Wearable;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.oplus.aiunit.vision.mmm;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class zzfjy implements zzfjx {
    public static final int zza = 1;
    public static final int zzb = 0;
    private static final String zzi = "310000";
    private static final int zzj = 1;
    private static final int zzk = 29;
    private static final long zzl = 5000;
    private Context zzc;
    private TelephonyManager zzd;
    private SubscriptionManager zze;
    private SubscriptionInfo zzf;
    private int zzg;
    private int zzh;

    public zzfjy(Context context, int i) {
        this.zzc = context;
        this.zzg = i;
        try {
            zzc(i);
        } catch (Exception e) {
            OdsaLog.d("TelephonyManager Setup exception occured : ".concat(String.valueOf(e.getMessage())));
            this.zzd = (TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
        }
    }

    private String zzl(int i, String str) {
        if (i == 2) {
            OdsaLog.d("Authentication API for USIM is called under Android_N");
            try {
                return zzfkj.zze((String) this.zzd.getClass().getMethod("getIccSimChallengeResponse", Integer.TYPE, String.class).invoke(this.zzd, Integer.valueOf(i), str));
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e) {
                throw new zzfgd(e);
            }
        }
        if (i == 5) {
            OdsaLog.d("Authentication API for ISIM is called under Android_N");
            try {
                return (String) this.zzd.getClass().getMethod("getIsimChallengeResponse", String.class).invoke(this.zzd, str);
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e2) {
                throw new zzfgd(e2);
            }
        }
        throw new IllegalArgumentException("Do not support appType : " + i);
    }

    private String zzm(String str) {
        StringBuilder sb = new StringBuilder(str.substring(3));
        if (sb.length() == 2) {
            sb.insert(0, "0");
        }
        String str2 = "nai.epc.mnc" + ((Object) sb) + ".mcc" + str.substring(0, 3) + ".3gppnetwork.org";
        if (zzfhd.zza().zzT()) {
            str2 = zzfhd.zza().zzU() + ".mnc" + ((Object) sb) + ".mcc" + str.substring(0, 3) + ".3gppnetwork.org";
        }
        OdsaLog.s("realm : ".concat(str2));
        return str2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjx
    @SuppressLint({"HardwareIds", "MissingPermission"})
    public String zza() {
        try {
            String imei = this.zzd.getImei(this.zzg);
            if (!TextUtils.isEmpty(imei)) {
                return imei;
            }
            String string = Settings.Secure.getString(this.zzc.getContentResolver(), "android_id");
            OdsaLog.d("use Alternative terminal ID");
            OdsaLog.s("Alternative terminal ID : " + string);
            return string;
        } catch (Exception e) {
            OdsaLog.d("exception : ".concat(String.valueOf(e.getMessage())));
            String string2 = Settings.Secure.getString(this.zzc.getContentResolver(), "android_id");
            OdsaLog.d("use Alternative terminal ID");
            OdsaLog.s("Alternative terminal ID : ".concat(String.valueOf(string2)));
            return string2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c3 A[RETURN] */
    @Override // com.google.android.gms.internal.wear_companion.zzfjx
    @SuppressLint({"HardwareIds", "MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String zzb() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String subscriberId;
        Exception e;
        String str;
        try {
            int i = this.zzg;
            Class cls = Integer.TYPE;
            if (i == 1) {
                OdsaLog.d("mSubId : " + this.zzh);
                try {
                    subscriberId = (String) this.zzd.getClass().getMethod("getSubscriberId", cls).invoke(this.zzd, Integer.valueOf(this.zzh));
                } catch (Exception e2) {
                    OdsaLog.d("getSubscriberId cannot be executed : " + e2.toString());
                    subscriberId = null;
                }
            } else {
                subscriberId = this.zzd.getSubscriberId();
            }
            if (subscriberId != null && subscriberId.startsWith(zzi)) {
                try {
                    str = (String) this.zzd.getClass().getMethod("getSubscriberIdForUiccAppType", cls).invoke(this.zzd, 2);
                } catch (Exception e3) {
                    e = e3;
                    str = null;
                }
                try {
                    OdsaLog.d("subscriberId obtained from getSubscriberIdForUiccAppType : " + str);
                } catch (Exception e4) {
                    e = e4;
                    OdsaLog.d("getSubscriberIdForUiccAppType cannot be executed : " + e.toString());
                    if (str == null) {
                        return subscriberId;
                    }
                }
                if (str == null) {
                    return str;
                }
            }
            return subscriberId;
        } catch (Exception e5) {
            OdsaLog.d("exception : ".concat(String.valueOf(e5.getMessage())));
            return null;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjx
    public void zzc(int i) {
        SubscriptionManager subscriptionManager = (SubscriptionManager) this.zzc.getSystemService("telephony_subscription_service");
        this.zze = subscriptionManager;
        SubscriptionInfo activeSubscriptionInfoForSimSlotIndex = subscriptionManager.getActiveSubscriptionInfoForSimSlotIndex(i);
        this.zzf = activeSubscriptionInfoForSimSlotIndex;
        if (activeSubscriptionInfoForSimSlotIndex == null) {
            throw new IllegalArgumentException("There is no TelephonyManager of slot[" + i + "]");
        }
        TelephonyManager telephonyManager = (TelephonyManager) this.zzc.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
        int subscriptionId = this.zzf.getSubscriptionId();
        this.zzh = subscriptionId;
        this.zzd = telephonyManager.createForSubscriptionId(subscriptionId);
        OdsaLog.d("created telephonyManager. slotIndex : " + i + "subscriptionId : " + this.zzh);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjx
    public String zzd(int i, String str) {
        return zzfkj.zze(this.zzd.getIccAuthentication(i, 129, zzfkj.zzd(str)));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjx
    public int zze() {
        return this.zzd.getSimState();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjx
    @SuppressLint({"HardwareIds", "MissingPermission"})
    public String zzf() {
        try {
            return this.zzd.getSimSerialNumber();
        } catch (Exception e) {
            OdsaLog.d("exception : ".concat(String.valueOf(e.getMessage())));
            return null;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjx
    @SuppressLint({"MissingPermission", "NewApi"})
    public String zzg() {
        return this.zzd.getGroupIdLevel1();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjx
    @WorkerThread
    public String zzh() throws NumberFormatException {
        try {
            return (String) mmm.b(Wearable.getCarrierAuthClient(this.zzc).getEapId(Integer.parseInt(zzj())), 5000L, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            OdsaLog.e("Get EAP ID failed with ".concat(String.valueOf(e.getMessage())));
            return "";
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjx
    @WorkerThread
    public String zzi(String str) throws NumberFormatException {
        try {
            return (String) mmm.b(Wearable.getCarrierAuthClient(this.zzc).performEapAka(Integer.parseInt(zzj()), str), 5000L, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            OdsaLog.e("Get EAP AKA challenge failed with".concat(String.valueOf(e.getMessage())));
            return "";
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjx
    public String zzj() {
        int defaultSubscriptionId;
        SubscriptionInfo subscriptionInfo = this.zzf;
        if (subscriptionInfo != null) {
            defaultSubscriptionId = subscriptionInfo.getSubscriptionId();
        } else {
            OdsaLog.d("subscription info is null. try to get default subscription id");
            defaultSubscriptionId = SubscriptionManager.getDefaultSubscriptionId();
        }
        if (defaultSubscriptionId == -1) {
            OdsaLog.d("getSubscriptionId : -1. return 0");
            return Integer.toString(0);
        }
        OdsaLog.d("getSubscriptionId : " + defaultSubscriptionId);
        return Integer.toString(defaultSubscriptionId);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfjx
    public boolean zzk() {
        return this.zzd.isDataEnabled();
    }
}
