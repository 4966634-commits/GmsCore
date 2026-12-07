package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzihi extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zziic zzb;
    final /* synthetic */ zzhyr zzc;
    final /* synthetic */ int zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzihi(zziic zziicVar, zzhyr zzhyrVar, int i, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziicVar;
        this.zzc = zzhyrVar;
        this.zzd = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzihi(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzihi) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objZzav;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            objZzav = obj;
        } else {
            zziic zziicVar = this.zzb;
            zzhyr zzhyrVar = this.zzc;
            this.zza = 1;
            objZzav = zziicVar.zzav(zzhyrVar, this);
            if (objZzav == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zziff zziffVar = (zziff) objZzav;
        boolean z = false;
        if (zziffVar != null) {
            zziic zziicVar2 = this.zzb;
            zzhyr zzhyrVar2 = this.zzc;
            zziff zziffVar2 = (zziff) zziicVar2.zzc().get(Boxing.boxInt(zzhyrVar2.zza()));
            if ((zziffVar2 != null ? zziffVar2.zze() : null) != null) {
                String[] strArr = zziicVar2.zzs;
                int i2 = this.zzd;
                if (Log.isLoggable(strArr[0], 4)) {
                    for (String str : StringsKt.chunked(zzifi.zza((byte) 66, i2, "f:", " onFavoritesInfoAddedOrUpdated: live editor provider is not null"), (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        boolean z2 = z;
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.i(strArr[z2 ? 1 : 0], sb.toString());
                        z = z2 ? 1 : 0;
                    }
                }
                boolean z3 = z;
                if (zziicVar2.zzu.zzc()) {
                    String[] strArr2 = zziicVar2.zzs;
                    if (Log.isLoggable(strArr2[z3 ? 1 : 0], 4)) {
                        int length = (4063 - strArr2[1].length()) - strArr2[z3 ? 1 : 0].length();
                        zziby zzibyVar = zziicVar2.zzu;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 33 + String.valueOf(zzibyVar).length() + 43);
                        sb2.append("f:");
                        sb2.append(i2);
                        sb2.append(" onFavoritesInfoAddedOrUpdated:");
                        sb2.append(zzibyVar);
                        sb2.append(" Using same live editor on favorites update");
                        for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                            String str4 = strArr2[1];
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                            sb3.append(str4);
                            sb3.append(" ");
                            sb3.append(str3);
                            Log.i(strArr2[z3 ? 1 : 0], sb3.toString());
                        }
                    }
                    zziffVar.zzc(zziffVar2.getLiveEditor());
                }
            } else {
                String[] strArr3 = zziicVar2.zzs;
                int i3 = this.zzd;
                if (Log.isLoggable(strArr3[0], 4)) {
                    for (String str5 : StringsKt.chunked(zzifi.zza((byte) 81, i3, "f:", " onFavoritesInfoAddedOrUpdated: Current watch face live editor provider is null"), (4063 - strArr3[1].length()) - strArr3[0].length())) {
                        String str6 = strArr3[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb4.append(str6);
                        sb4.append(" ");
                        sb4.append(str5);
                        Log.i(strArr3[0], sb4.toString());
                    }
                }
            }
            zziicVar2.zzc().put(Boxing.boxInt(zzhyrVar2.zza()), zziffVar);
        } else {
            zziic zziicVar3 = this.zzb;
            int i4 = this.zzd;
            String[] strArr4 = zziicVar3.zzs;
            if (Log.isLoggable(strArr4[0], 6)) {
                for (String str7 : StringsKt.chunked(zzifi.zza((byte) 105, i4, "f:", " onFavoritesInfoAddedOrUpdated: Favorite watch face updated to invalid. Removing from list, if present."), (4063 - strArr4[1].length()) - strArr4[0].length())) {
                    String str8 = strArr4[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb5.append(str8);
                    sb5.append(" ");
                    sb5.append(str7);
                    Log.e(strArr4[0], sb5.toString());
                }
            }
            zziicVar3.zzc().remove(Boxing.boxInt(this.zzc.zza()));
        }
        zziic zziicVar4 = this.zzb;
        zziicVar4.zzar();
        zziicVar4.zzam();
        return Unit.INSTANCE;
    }
}
