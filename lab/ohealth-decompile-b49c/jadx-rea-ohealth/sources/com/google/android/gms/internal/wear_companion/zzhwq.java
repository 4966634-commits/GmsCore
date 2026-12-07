package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.DataMap;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzhwq extends zzbir implements zzhwk {
    private static final zzhwl zzd = new zzhwl(null);
    public zzbjd zza;
    public zzbjj zzb;
    public zzbmi zzc;
    private final String zze;
    private final String[] zzf;
    private final CompletableDeferred zzg;
    private final CompletableDeferred zzh;
    private final CompletableDeferred zzi;

    public zzhwq(String nodeId) {
        zzdss zzdssVar;
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        this.zze = nodeId;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzf = zzbnfVar.zza("WatchDeviceInfoModel", sb.toString());
        this.zzg = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.zzh = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.zzi = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzhwq.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        zzf().zzc(nodeId, "/setup/oem_setup_info", this);
        zzbmi zzbmiVar = this.zzc;
        if (zzbmiVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainCoroutineDispatcher");
            zzbmiVar = null;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzbmiVar.zza()), null, null, new zzhwp(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj(DataItem dataItem) {
        DataMap dataMapZzh = zze().zzh(dataItem);
        zzail zzailVarZza = zzaim.zza();
        zzailVarZza.zzb(dataMapZzh);
        zzaim zzaimVarZza = zzailVarZza.zza();
        String strZza = zzaimVarZza.zzd().zza();
        String[] strArr = this.zzf;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String strZzb = zzaimVarZza.zzb();
            String strZzc = zzaimVarZza.zzc();
            int length2 = String.valueOf(strZzb).length();
            StringBuilder sb = new StringBuilder(length2 + 55 + String.valueOf(strZzc).length() + 18 + String.valueOf(strZza).length());
            sb.append("Received device info from watch. Name: ");
            sb.append(strZzb);
            sb.append(", Manufacturer: ");
            sb.append(strZzc);
            sb.append(", Hardware color: ");
            sb.append(strZza);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        CompletableDeferred completableDeferred = this.zzg;
        String strZzb2 = zzaimVarZza.zzb();
        Intrinsics.checkNotNullExpressionValue(strZzb2, "getProductName(...)");
        completableDeferred.complete(strZzb2);
        CompletableDeferred completableDeferred2 = this.zzh;
        String strZzc2 = zzaimVarZza.zzc();
        Intrinsics.checkNotNullExpressionValue(strZzc2, "getManufacturerName(...)");
        completableDeferred2.complete(strZzc2);
        CompletableDeferred completableDeferred3 = this.zzi;
        Intrinsics.checkNotNull(strZza);
        completableDeferred3.complete(strZza);
        zzf().zzf(this.zze, "/setup/oem_setup_info", this);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhwk
    public final Object zza(Continuation continuation) {
        return this.zzg.await(continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbir
    public final void zzb(DataEvent dataEvent) {
        Intrinsics.checkNotNullParameter(dataEvent, "dataEvent");
        if (dataEvent.getType() == 1) {
            DataItem dataItem = dataEvent.getDataItem();
            Intrinsics.checkNotNullExpressionValue(dataItem, "getDataItem(...)");
            zzj(dataItem);
            return;
        }
        String[] strArr = this.zzf;
        if (Log.isLoggable(strArr[0], 6)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            Uri uri = dataEvent.getDataItem().getUri();
            StringBuilder sb = new StringBuilder(String.valueOf(uri).length() + 44);
            sb.append("DataItem ");
            sb.append(uri);
            sb.append(" deleted. This should never happen.");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.e(strArr[0], sb2.toString());
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhwk
    public final Object zzc(Continuation continuation) {
        return this.zzh.await(continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhwk
    public final Object zzd(Continuation continuation) {
        return this.zzi.await(continuation);
    }

    public final zzbjd zze() {
        zzbjd zzbjdVar = this.zza;
        if (zzbjdVar != null) {
            return zzbjdVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataClientReader");
        return null;
    }

    public final zzbjj zzf() {
        zzbjj zzbjjVar = this.zzb;
        if (zzbjjVar != null) {
            return zzbjjVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registerableDataClient");
        return null;
    }
}
