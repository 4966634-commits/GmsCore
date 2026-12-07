package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.phoneswitching.PhoneSwitchingAvailability;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzfrc extends SuspendLambda implements Function3 {
    int zza;
    /* synthetic */ boolean zzb;
    /* synthetic */ int zzc;
    final /* synthetic */ zzfrd zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfrc(zzfrd zzfrdVar, Continuation continuation) {
        super(3, continuation);
        this.zzd = zzfrdVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        zzfrc zzfrcVar = new zzfrc(this.zzd, (Continuation) obj3);
        zzfrcVar.zzb = zBooleanValue;
        zzfrcVar.zzc = iIntValue;
        return zzfrcVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        int i;
        PhoneSwitchingAvailability phoneSwitchingAvailability;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            i = this.zzc;
            z = this.zzb;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            z = this.zzb;
            int i2 = this.zzc;
            zzcpx zzcpxVarZzd = this.zzd.zzd();
            this.zzb = z;
            this.zzc = i2;
            this.zza = 1;
            Object objZzg = zzcpxVarZzd.zzg(this);
            if (objZzg == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = i2;
            obj = objZzg;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zzfrd zzfrdVar = this.zzd;
        zzboq zzboqVar = zzfrdVar.zzt;
        if (!z) {
            String[] strArr = zzfrdVar.zzq;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("Phone switching capability unavailable", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[0], sb.toString());
                }
            }
            phoneSwitchingAvailability = PhoneSwitchingAvailability.UNAVAILABLE;
        } else if (!zBooleanValue) {
            String[] strArr2 = zzfrdVar.zzq;
            String str4 = strArr2[0];
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                for (String str5 : StringsKt.chunked("Phone switching unsupported by the phone", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str6 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb2.append(str6);
                    sb2.append(" ");
                    sb2.append(str5);
                    Log.d(strArr2[0], sb2.toString());
                }
            }
            phoneSwitchingAvailability = PhoneSwitchingAvailability.UNSUPPORTED_PHONE;
        } else if (i == 0) {
            String[] strArr3 = zzfrdVar.zzq;
            if (Log.isLoggable(strArr3[0], 5)) {
                for (String str7 : StringsKt.chunked("Phone switching available but google account not configured on the watch", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str8 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb3.append(str8);
                    sb3.append(" ");
                    sb3.append(str7);
                    Log.w(strArr3[0], sb3.toString());
                }
            }
            phoneSwitchingAvailability = PhoneSwitchingAvailability.NO_GOOGLE_ACCOUNT;
        } else {
            phoneSwitchingAvailability = PhoneSwitchingAvailability.AVAILABLE;
        }
        zzboqVar.zzb(phoneSwitchingAvailability);
        return Unit.INSTANCE;
    }
}
