package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.companion.CompanionDeviceManager;
import android.companion.DeviceNotAssociatedException;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.annotation.RequiresApi;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcta {
    public static final /* synthetic */ int zza = 0;
    private static final zzcsz zzb = new zzcsz(null);
    private static final String[] zzd = zzbni.zza(zzctd.zza(), "[CDMWrapper]");
    private final Context zzc;

    public zzcta(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzc = context;
    }

    private final CompanionDeviceManager zzj() {
        Object systemService = this.zzc.getSystemService("companiondevice");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.companion.CompanionDeviceManager");
        return (CompanionDeviceManager) systemService;
    }

    public final boolean zza() {
        List<String> associations;
        CompanionDeviceManager companionDeviceManagerZzj = zzj();
        boolean z = (companionDeviceManagerZzj == null || (associations = companionDeviceManagerZzj.getAssociations()) == null) ? false : !associations.isEmpty();
        String[] strArr = zzd;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 21);
            sb.append("Has CDM association: ");
            sb.append(z);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        return z;
    }

    public final zzcsy zzb(ComponentName component) {
        Intrinsics.checkNotNullParameter(component, "component");
        if (!zza()) {
            return zzcsy.zzc;
        }
        CompanionDeviceManager companionDeviceManagerZzj = zzj();
        return (companionDeviceManagerZzj == null || !companionDeviceManagerZzj.hasNotificationAccess(component)) ? zzcsy.zzb : zzcsy.zza;
    }

    public final void zzc(ComponentName component) {
        Intrinsics.checkNotNullParameter(component, "component");
        if (!zza()) {
            throw new IllegalStateException("CompanionDeviceManager is not available for notification access.");
        }
        CompanionDeviceManager companionDeviceManagerZzj = zzj();
        if (companionDeviceManagerZzj != null) {
            companionDeviceManagerZzj.requestNotificationAccess(component);
        }
    }

    public final void zzd(String deviceMacAddress) {
        Intrinsics.checkNotNullParameter(deviceMacAddress, "deviceMacAddress");
        try {
            CompanionDeviceManager companionDeviceManagerZzj = zzj();
            if (companionDeviceManagerZzj != null) {
                companionDeviceManagerZzj.disassociate(deviceMacAddress);
            }
        } catch (IllegalArgumentException e) {
            String[] strArr = zzd;
            if (Log.isLoggable(strArr[0], 5)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(deviceMacAddress).length() + 56);
                sb.append("Could not delete association for ");
                sb.append(deviceMacAddress);
                sb.append(", association not found");
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.w(strArr[0], sb2.toString(), e);
                }
            }
        }
    }

    @RequiresApi(33)
    public final void zze(int i) {
        try {
            CompanionDeviceManager companionDeviceManagerZzj = zzj();
            if (companionDeviceManagerZzj != null) {
                companionDeviceManagerZzj.disassociate(i);
            }
        } catch (IllegalArgumentException e) {
            String[] strArr = zzd;
            if (Log.isLoggable(strArr[0], 5)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 56);
                sb.append("Could not delete association for ");
                sb.append(i);
                sb.append(", association not found");
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.w(strArr[0], sb2.toString(), e);
                }
            }
        }
    }

    public final List zzf() {
        List<String> associations;
        CompanionDeviceManager companionDeviceManagerZzj = zzj();
        return (companionDeviceManagerZzj == null || (associations = companionDeviceManagerZzj.getAssociations()) == null) ? CollectionsKt.emptyList() : associations;
    }

    @RequiresApi(33)
    public final List zzg() {
        List myAssociations;
        CompanionDeviceManager companionDeviceManagerZzj = zzj();
        return (companionDeviceManagerZzj == null || (myAssociations = companionDeviceManagerZzj.getMyAssociations()) == null) ? CollectionsKt.emptyList() : myAssociations;
    }

    @SuppressLint({"MissingPermission"})
    public final void zzh(String deviceMacAddress) throws DeviceNotAssociatedException {
        CompanionDeviceManager companionDeviceManagerZzj;
        Intrinsics.checkNotNullParameter(deviceMacAddress, "deviceMacAddress");
        if (Build.VERSION.SDK_INT < 31 || (companionDeviceManagerZzj = zzj()) == null) {
            return;
        }
        companionDeviceManagerZzj.startObservingDevicePresence(deviceMacAddress);
    }

    @SuppressLint({"MissingPermission"})
    public final void zzi(String deviceMacAddress) throws DeviceNotAssociatedException {
        CompanionDeviceManager companionDeviceManagerZzj;
        Intrinsics.checkNotNullParameter(deviceMacAddress, "deviceMacAddress");
        if (Build.VERSION.SDK_INT < 31 || (companionDeviceManagerZzj = zzj()) == null) {
            return;
        }
        companionDeviceManagerZzj.stopObservingDevicePresence(deviceMacAddress);
    }
}
