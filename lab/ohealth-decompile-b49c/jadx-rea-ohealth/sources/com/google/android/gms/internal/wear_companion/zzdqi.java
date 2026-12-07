package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import com.google.android.libraries.wear.companion.esim.PhoneSubscription;
import com.google.android.libraries.wear.companion.watch.Watch;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzdqi implements FlowCollector {
    final /* synthetic */ zzdqj zza;
    final /* synthetic */ Watch zzb;

    public zzdqi(zzdqj zzdqjVar, Watch watch) {
        this.zza = zzdqjVar;
        this.zzb = watch;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Object emit(List list, Continuation continuation) {
        if (list.isEmpty()) {
            Watch watch = this.zzb;
            String[] strArr = zzdqj.zzh;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                String peerId = watch.getPeerId();
                StringBuilder sb = new StringBuilder(String.valueOf(peerId).length() + 61);
                sb.append("[");
                sb.append(peerId);
                sb.append("] Update config: no active subscription! Using slot index 0.");
                for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                    String str3 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb2.append(str3);
                    sb2.append(" ");
                    sb2.append(str2);
                    Log.d(strArr[0], sb2.toString());
                }
            }
            zzdqj zzdqjVar = this.zza;
            com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar = zzdqjVar.zzb;
            EsimDeviceInfo currentValue = watch.getEsimModel().getEsimDeviceInfo().getCurrentValue();
            zzfVar.zzF(com.google.android.libraries.wear.companion.esim.carrier.zzh.zzb(currentValue != null ? currentValue.getInternalModelCode() : null, zzdqjVar.zze.getZza(), zzdqjVar.zze.getZzb()), null);
        } else if (list.size() == 1) {
            PhoneSubscription phoneSubscription = (PhoneSubscription) list.get(0);
            Watch watch2 = this.zzb;
            String[] strArr2 = zzdqj.zzh;
            String str4 = strArr2[0];
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                String peerId2 = watch2.getPeerId();
                int carrierId = phoneSubscription.getCarrierId();
                String serviceProviderName = phoneSubscription.getServiceProviderName();
                StringBuilder sb3 = new StringBuilder(String.valueOf(carrierId).length() + 3 + String.valueOf(serviceProviderName).length());
                sb3.append(carrierId);
                sb3.append(" / ");
                sb3.append(serviceProviderName);
                String string = sb3.toString();
                StringBuilder sb4 = new StringBuilder(String.valueOf(peerId2).length() + 43 + string.length());
                sb4.append("[");
                sb4.append(peerId2);
                sb4.append("] Update config: one active subscription: ");
                sb4.append(string);
                for (String str5 : StringsKt.chunked(sb4.toString(), length2)) {
                    String str6 = strArr2[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb5.append(str6);
                    sb5.append(" ");
                    sb5.append(str5);
                    Log.d(strArr2[0], sb5.toString());
                }
            }
            zzdqj zzdqjVar2 = this.zza;
            com.google.android.libraries.wear.companion.esim.carrier.zzf zzfVar2 = zzdqjVar2.zzb;
            EsimDeviceInfo currentValue2 = watch2.getEsimModel().getEsimDeviceInfo().getCurrentValue();
            zzfVar2.zzF(com.google.android.libraries.wear.companion.esim.carrier.zzh.zzb(currentValue2 != null ? currentValue2.getInternalModelCode() : null, zzdqjVar2.zze.getZza(), zzdqjVar2.zze.getZzb()), phoneSubscription);
        } else {
            Watch watch3 = this.zzb;
            String[] strArr3 = zzdqj.zzh;
            String str7 = strArr3[0];
            if (zzbne.zza() ? Log.isLoggable(str7, 3) : Log.isLoggable(str7, 4)) {
                int length3 = (4063 - strArr3[1].length()) - strArr3[0].length();
                String peerId3 = watch3.getPeerId();
                int size = list.size();
                StringBuilder sb6 = new StringBuilder(String.valueOf(peerId3).length() + 74 + String.valueOf(size).length() + 1);
                sb6.append("[");
                sb6.append(peerId3);
                sb6.append("] Update config: multiple active subscriptions! Clearing configuration. (");
                sb6.append(size);
                sb6.append(")");
                for (String str8 : StringsKt.chunked(sb6.toString(), length3)) {
                    String str9 = strArr3[1];
                    StringBuilder sb7 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                    sb7.append(str9);
                    sb7.append(" ");
                    sb7.append(str8);
                    Log.d(strArr3[0], sb7.toString());
                }
            }
            this.zza.zzb.zzI();
        }
        Watch watch4 = this.zzb;
        watch4.getEsimModel().updateSupportedFlowsValueStream();
        zzdqj zzdqjVar3 = this.zza;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzdqjVar3.zzf.zza()), null, null, new zzdqh(zzdqjVar3, watch4, null), 3, null);
        return Unit.INSTANCE;
    }
}
