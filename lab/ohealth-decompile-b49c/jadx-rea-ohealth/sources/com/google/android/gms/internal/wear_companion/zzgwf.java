package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Build;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.discoveryfilter.DiscoveryFilter;
import com.google.android.libraries.wear.companion.setup.WatchDiscoverySetupStep;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgwf implements zzgvw {
    public zzbpg zza;
    private final Context zzb;
    private final List zzc;
    private zzbha zzd;
    private boolean zze;
    private final zzbhc zzf;

    public zzgwf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzb = context;
        this.zzc = new ArrayList();
        this.zzf = new zzgwe(this);
    }

    private final void zze() {
        zzbha zzbhaVarZzc;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null || !defaultAdapter.isEnabled()) {
            zzbhaVarZzc = null;
        } else if (this.zzd != null) {
            return;
        } else {
            zzbhaVarZzc = zzbha.zzc(defaultAdapter.getBluetoothLeScanner());
        }
        this.zzd = zzbhaVarZzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgvw
    public final ValueStream zza(DiscoveryFilter discoveryFilter) {
        if (this.zze) {
            throw new IllegalStateException("Scan already started.");
        }
        zzbpg zzbpgVar = new zzbpg(null);
        Intrinsics.checkNotNullParameter(zzbpgVar, "<set-?>");
        this.zza = zzbpgVar;
        if (Build.VERSION.SDK_INT < 31) {
            Context context = this.zzb;
            if (context.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == -1 && context.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == -1) {
                zzgwg.zza.zzc(zzgwa.zza);
                zzc().zzb(new zzgvt(WatchDiscoverySetupStep.Error.MISSING_LOCATION_PERMISSION));
                return zzc().zzc();
            }
        }
        zze();
        if (this.zzd == null) {
            zzgwg.zza.zzc(zzgvy.zza);
            zzc().zzb(new zzgvt(WatchDiscoverySetupStep.Error.BLUETOOTH_ADAPTER_OFF));
            return zzc().zzc();
        }
        ScanSettings scanSettingsBuild = new ScanSettings.Builder().setScanMode(2).build();
        Intrinsics.checkNotNullExpressionValue(scanSettingsBuild, "build(...)");
        zzcry zzcryVar = zzcry.zza;
        List listFlatten = CollectionsKt.flatten(CollectionsKt.listOf((Object[]) new List[]{zzcryVar.zza(discoveryFilter, false), zzcryVar.zza(discoveryFilter, true)}));
        zzgwg.zza.zzi(zzgvx.zza);
        zzbha zzbhaVar = this.zzd;
        Intrinsics.checkNotNull(zzbhaVar);
        zzbhaVar.zza(listFlatten, scanSettingsBuild, this.zzf);
        this.zze = true;
        return zzc().zzc();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgvw
    public final void zzb() {
        if (this.zze) {
            this.zze = false;
            zze();
            if (this.zzd != null) {
                zzgwg.zza.zzi(zzgvz.zza);
                zzbha zzbhaVar = this.zzd;
                Intrinsics.checkNotNull(zzbhaVar);
                zzbhaVar.zzb(this.zzf);
            }
            this.zzc.clear();
        }
    }

    public final zzbpg zzc() {
        zzbpg zzbpgVar = this.zza;
        if (zzbpgVar != null) {
            return zzbpgVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scanResultValueStream");
        return null;
    }
}
