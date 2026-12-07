package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.companiondevicemanager.CompanionDeviceManagerApi;
import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.google.android.libraries.wear.companion.watch.Watch;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcse implements CompanionDeviceManagerApi {
    public static final /* synthetic */ int zza = 0;
    private static final zzcsa zzb = new zzcsa(null);
    private static final String[] zzd = zzbni.zza(zzctd.zza(), "[API]:".concat(String.valueOf(zzdtv.zza.zza())));
    private final CdmAssociationManager zzc;

    public zzcse(CdmAssociationManager cdmAssociationManager) {
        Intrinsics.checkNotNullParameter(cdmAssociationManager, "cdmAssociationManager");
        this.zzc = cdmAssociationManager;
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.CompanionDeviceManagerApi
    public final SingleValueStream<CompanionDeviceManagerApi.AssociationStatus> associate(Watch watch, boolean z) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        if (!watch.isEmulator()) {
            CdmAssociationManager cdmAssociationManager = this.zzc;
            String str = watch.getMacAddress().get();
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            return cdmAssociationManager.zza(str, z, ConnectionType.TETHERED).map((Function1) zzcsc.zza);
        }
        String[] strArr = zzd;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str2 : StringsKt.chunked("CDM association not supported for watch emulator", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.w(strArr[0], sb.toString());
            }
        }
        return new zzbpe(CompanionDeviceManagerApi.AssociationStatus.CDM_NOT_AVAILABLE).zzc();
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.CompanionDeviceManagerApi
    public final SingleValueStream<CompanionDeviceManagerApi.AssociationStatus> dissociate(Watch watch) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        if (!watch.isEmulator()) {
            CdmAssociationManager cdmAssociationManager = this.zzc;
            String str = watch.getMacAddress().get();
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            return cdmAssociationManager.zzc(str).map((Function1) zzcsb.zza);
        }
        String[] strArr = zzd;
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str2 : StringsKt.chunked("CDM dissociation not supported for watch emulator", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.w(strArr[0], sb.toString());
            }
        }
        return new zzbpe(CompanionDeviceManagerApi.AssociationStatus.CDM_NOT_AVAILABLE).zzc();
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.CompanionDeviceManagerApi
    public final int getAssociationCount() {
        return this.zzc.zzf().size();
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.CompanionDeviceManagerApi
    public final boolean hasAssociation() {
        return this.zzc.zze();
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.CompanionDeviceManagerApi
    public final boolean isAssociated(Watch watch) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        if (watch.isEmulator()) {
            return false;
        }
        CdmAssociationManager cdmAssociationManager = this.zzc;
        String str = watch.getMacAddress().get();
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        return cdmAssociationManager.zzd(str);
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.CompanionDeviceManagerApi
    @Deprecated(message = "Always returns true as minimum SDK is now O.", replaceWith = @ReplaceWith(expression = "true", imports = {}))
    public final boolean isAvailable() {
        return true;
    }
}
