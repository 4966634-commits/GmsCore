package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.pm.PackageManager;
import android.telephony.TelephonyManager;
import android.telephony.emergency.EmergencyNumber;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.libraries.wear.companion.optin.permissions.PermissionApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdcf implements zzdbv {
    public static final zzdce zza = new zzdce(null);
    private static final String zze;
    private final PackageManager zzb;
    private final TelephonyManager zzc;
    private final PermissionApi zzd;

    static {
        String strZzb = zzbne.zzb("TelephonyEmerNumDataSrc");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzdcf(PackageManager packageManager, TelephonyManager telephonyManager, PermissionApi permissionApi) {
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(telephonyManager, "telephonyManager");
        Intrinsics.checkNotNullParameter(permissionApi, "permissionApi");
        this.zzb = packageManager;
        this.zzc = telephonyManager;
        this.zzd = permissionApi;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbv
    @SuppressLint({"MissingPermission"})
    @WorkerThread
    public final List zza() {
        String simCountryIso;
        if (zzb()) {
            try {
                TelephonyManager telephonyManager = this.zzc;
                Map<Integer, List<EmergencyNumber>> emergencyNumberList = telephonyManager.getEmergencyNumberList();
                Intrinsics.checkNotNullExpressionValue(emergencyNumberList, "getEmergencyNumberList(...)");
                ArrayList arrayList = new ArrayList();
                String str = "";
                if (this.zzb.hasSystemFeature("android.hardware.telephony.subscription") && (simCountryIso = telephonyManager.getSimCountryIso()) != null) {
                    str = simCountryIso;
                }
                for (Map.Entry<Integer, List<EmergencyNumber>> entry : emergencyNumberList.entrySet()) {
                    Integer key = entry.getKey();
                    List<EmergencyNumber> value = entry.getValue();
                    Intrinsics.checkNotNull(value);
                    for (EmergencyNumber emergencyNumber : value) {
                        Intrinsics.checkNotNull(emergencyNumber);
                        Intrinsics.checkNotNull(key);
                        int iIntValue = key.intValue();
                        zzanr zzanrVarZza = zzans.zza();
                        zzanrVarZza.zza(emergencyNumber.getNumber());
                        zzanrVarZza.zzb(emergencyNumber.getEmergencyServiceCategories());
                        zzanrVarZza.zzc(emergencyNumber.getEmergencyNumberSources());
                        zzanrVarZza.zze(emergencyNumber.getEmergencyUrns());
                        zzanrVarZza.zzf(emergencyNumber.getMnc());
                        String countryIso = emergencyNumber.getCountryIso();
                        if (countryIso.length() == 0) {
                            countryIso = str;
                        }
                        zzanrVarZza.zzh(countryIso);
                        zzanrVarZza.zzd(emergencyNumber.getEmergencyCallRouting());
                        zzanrVarZza.zzg(iIntValue);
                        zzjjo zzjjoVarZzR = zzanrVarZza.zzR();
                        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                        arrayList.add((zzans) zzjjoVarZzR);
                    }
                }
                return arrayList;
            } catch (IllegalStateException e) {
                String str2 = zze;
                if (Log.isLoggable(str2, 6)) {
                    Iterator<String> it = StringsKt.chunked("Telephony service not started in telephony supported phone", 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str2, it.next(), e);
                    }
                }
            } catch (SecurityException e2) {
                String str3 = zze;
                if (Log.isLoggable(str3, 6)) {
                    Iterator<String> it2 = StringsKt.chunked("Permission to read emergency number is not granted yet", 4064 - str3.length()).iterator();
                    while (it2.hasNext()) {
                        Log.e(str3, it2.next(), e2);
                    }
                }
            }
        } else {
            String str4 = zze;
            if (Log.isLoggable(str4, 5)) {
                Iterator<String> it3 = StringsKt.chunked("Can not initiate emergency number sync", 4064 - str4.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str4, it3.next());
                }
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbv
    public final boolean zzb() {
        return this.zzb.hasSystemFeature("android.hardware.telephony") && this.zzd.isPermissionGranted(PermissionApi.PermissionType.PHONE);
    }
}
