package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import com.google.android.libraries.wear.companion.esim.PhoneSubscription;
import com.google.android.libraries.wear.companion.esim.provisioning.ProvisioningMethod;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzdhu extends SuspendLambda implements Function4 {
    /* synthetic */ Object zza;
    /* synthetic */ Object zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzdic zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdhu(zzdic zzdicVar, Continuation continuation) {
        super(4, continuation);
        this.zzd = zzdicVar;
    }

    @Override // kotlin.jvm.functions.Function4
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        zzdhu zzdhuVar = new zzdhu(this.zzd, (Continuation) obj4);
        zzdhuVar.zza = (EsimDeviceInfo) obj;
        zzdhuVar.zzb = (List) obj2;
        zzdhuVar.zzc = (List) obj3;
        return zzdhuVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        EsimDeviceInfo esimDeviceInfo = (EsimDeviceInfo) this.zza;
        List list = (List) this.zzb;
        List list2 = (List) this.zzc;
        boolean zZzS = false;
        if (!EsimDeviceInfo.INSTANCE.zza(esimDeviceInfo)) {
            String[] strArr = zzdic.zzM;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("no eSIM device information, either the watch is not an eSIM supported watch or data items have not been synced yet.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
            }
        }
        zzdic zzdicVar = this.zzd;
        String[] strArr2 = zzdic.zzM;
        String str3 = strArr2[0];
        if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
            int length = (4063 - strArr2[1].length()) - strArr2[0].length();
            String model = esimDeviceInfo.getModel();
            String str4 = zzdicVar.zzD;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nodeId");
                str4 = null;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(model).length() + 44 + String.valueOf(str4).length());
            sb2.append("Checking availability, esim model=");
            sb2.append(model);
            sb2.append(" & nodeId=");
            sb2.append(str4);
            for (String str5 : StringsKt.chunked(sb2.toString(), length)) {
                String str6 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb3.append(str6);
                sb3.append(" ");
                sb3.append(str5);
                Log.d(strArr2[0], sb3.toString());
            }
        }
        List listZzT = zzdicVar.zzT(list2, list);
        if (listZzT.isEmpty()) {
            String[] strArr3 = zzdic.zzM;
            String str7 = strArr3[0];
            if (zzbne.zza() ? Log.isLoggable(str7, 3) : Log.isLoggable(str7, 4)) {
                for (String str8 : StringsKt.chunked("Checking esim availability. No available active subs found!", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str9 = strArr3[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                    sb4.append(str9);
                    sb4.append(" ");
                    sb4.append(str8);
                    Log.d(strArr3[0], sb4.toString());
                }
            }
            if (!zzdicVar.zzj.zzo()) {
                String[] strArr4 = zzdic.zzM;
                String str10 = strArr4[0];
                if (zzbne.zza() ? Log.isLoggable(str10, 3) : Log.isLoggable(str10, 4)) {
                    for (String str11 : StringsKt.chunked("Not able to fetch subscription info, use subscription in slot0 instead.", (4063 - strArr4[1].length()) - strArr4[0].length())) {
                        String str12 = strArr4[1];
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                        sb5.append(str12);
                        sb5.append(" ");
                        sb5.append(str11);
                        Log.d(strArr4[0], sb5.toString());
                    }
                }
                zzdicVar.setSubscriptionForProvisioning(null);
                zZzS = zzdicVar.zzS();
            }
        } else if (listZzT.size() == 1) {
            String[] strArr5 = zzdic.zzM;
            String str13 = strArr5[0];
            if (zzbne.zza() ? Log.isLoggable(str13, 3) : Log.isLoggable(str13, 4)) {
                int length2 = (4063 - strArr5[1].length()) - strArr5[0].length();
                List<ProvisioningMethod> currentValue = zzdicVar.getSupportedSetupFlows().getCurrentValue();
                StringBuilder sb6 = new StringBuilder(listZzT.toString().length() + 81 + String.valueOf(currentValue).length());
                sb6.append("Checking esim availability. Available active subs found: ");
                sb6.append(listZzT);
                sb6.append(". Provisioning methods: ");
                sb6.append(currentValue);
                for (String str14 : StringsKt.chunked(sb6.toString(), length2)) {
                    String str15 = strArr5[1];
                    StringBuilder sb7 = new StringBuilder(String.valueOf(str15).length() + 1 + String.valueOf(str14).length());
                    sb7.append(str15);
                    sb7.append(" ");
                    sb7.append(str14);
                    Log.d(strArr5[0], sb7.toString());
                }
            }
            zzdicVar.setSubscriptionForProvisioning((PhoneSubscription) listZzT.get(0));
            zZzS = zzdicVar.zzS();
        } else {
            zzdicVar.zzx.zzb(CollectionsKt.emptyList());
            String[] strArr6 = zzdic.zzM;
            String str16 = strArr6[0];
            if (zzbne.zza() ? Log.isLoggable(str16, 3) : Log.isLoggable(str16, 4)) {
                int length3 = (4063 - strArr6[1].length()) - strArr6[0].length();
                List<ProvisioningMethod> currentValue2 = zzdicVar.getSupportedSetupFlows().getCurrentValue();
                StringBuilder sb8 = new StringBuilder(listZzT.toString().length() + 81 + String.valueOf(currentValue2).length());
                sb8.append("Checking esim availability. Available active subs found: ");
                sb8.append(listZzT);
                sb8.append(". Provisioning methods: ");
                sb8.append(currentValue2);
                for (String str17 : StringsKt.chunked(sb8.toString(), length3)) {
                    String str18 = strArr6[1];
                    StringBuilder sb9 = new StringBuilder(String.valueOf(str18).length() + 1 + String.valueOf(str17).length());
                    sb9.append(str18);
                    sb9.append(" ");
                    sb9.append(str17);
                    Log.d(strArr6[0], sb9.toString());
                }
            }
            zZzS = true;
        }
        return Boxing.boxBoolean(zZzS);
    }
}
