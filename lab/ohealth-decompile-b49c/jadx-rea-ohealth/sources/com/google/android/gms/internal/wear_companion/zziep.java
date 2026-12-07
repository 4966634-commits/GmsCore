package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.List;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zziep extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzieq zzb;
    final /* synthetic */ List zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziep(zzieq zzieqVar, List list, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzieqVar;
        this.zzc = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zziep(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zziep) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzieq zzieqVar = this.zzb;
            zzibs zzibsVar = zzieqVar.zzf;
            String strFlattenToString = zzieqVar.zzb.zzd().flattenToString();
            Intrinsics.checkNotNullExpressionValue(strFlattenToString, "flattenToString(...)");
            List list = this.zzc;
            this.zza = 1;
            obj = zzibsVar.zzg(strFlattenToString, list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzibr zzibrVar = (zzibr) obj;
        if (zzibrVar instanceof zzibp) {
            zzieq zzieqVar2 = this.zzb;
            zzbgf zzbgfVar = zzieqVar2.zzk;
            zzifh zzifhVar = zzifh.zzl;
            String strZzi = zzieqVar2.zzf.zzi();
            String str = zzieqVar2.zze;
            int favoriteId = zzieqVar2.zzb.getFavoriteId();
            zzibp zzibpVar = (zzibp) zzibrVar;
            zzibo zziboVarZza = zzibpVar.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 19 + String.valueOf(favoriteId).length() + 7 + String.valueOf(zziboVarZza).length());
            sb.append("nodeId=");
            sb.append(str);
            sb.append(",favoriteId=");
            sb.append(favoriteId);
            sb.append(",error=");
            sb.append(zziboVarZza);
            zzbgfVar.zza(zzifhVar, strZzi, sb.toString());
            String[] strArr = zzieqVar2.zzl;
            if (Log.isLoggable(strArr[0], 6)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                zzibo zziboVarZza2 = zzibpVar.zza();
                new StringBuilder(String.valueOf(zziboVarZza2).length() + 40);
                Objects.toString(zziboVarZza2);
                for (String str2 : StringsKt.chunked("Update photo request failed with error: ".concat(String.valueOf(zziboVarZza2)), length)) {
                    String str3 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb2.append(str3);
                    sb2.append(" ");
                    sb2.append(str2);
                    Log.e(strArr[0], sb2.toString());
                }
            }
        } else if (zzibrVar instanceof zzibq) {
            zzieq zzieqVar3 = this.zzb;
            String[] strArr2 = zzieqVar3.zzl;
            if (Log.isLoggable(strArr2[0], zzbne.zza() ? 3 : 4)) {
                int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                int size = ((zzibq) zzibrVar).zza().size();
                StringBuilder sb3 = new StringBuilder(String.valueOf(size).length() + 54);
                sb3.append("Update photos response received with ");
                sb3.append(size);
                sb3.append(" missing photoIds");
                for (String str4 : StringsKt.chunked(sb3.toString(), length2)) {
                    String str5 = strArr2[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb4.append(str5);
                    sb4.append(" ");
                    sb4.append(str4);
                    Log.d(strArr2[0], sb4.toString());
                }
            }
            zzbgf zzbgfVar2 = zzieqVar3.zzk;
            zzifh zzifhVar2 = zzifh.zzm;
            String strZzi2 = zzieqVar3.zzf.zzi();
            String str6 = zzieqVar3.zze;
            int favoriteId2 = zzieqVar3.zzb.getFavoriteId();
            zzibq zzibqVar = (zzibq) zzibrVar;
            int size2 = zzibqVar.zza().size();
            int size3 = this.zzc.size();
            StringBuilder sb5 = new StringBuilder(String.valueOf(str6).length() + 19 + String.valueOf(favoriteId2).length() + 20 + String.valueOf(size2).length() + 18 + String.valueOf(size3).length());
            sb5.append("nodeId=");
            sb5.append(str6);
            sb5.append(",favoriteId=");
            sb5.append(favoriteId2);
            sb5.append(",missingPhotosCount=");
            sb5.append(size2);
            sb5.append(",totalPhotosCount=");
            sb5.append(size3);
            zzbgfVar2.zza(zzifhVar2, strZzi2, sb5.toString());
            zzieqVar3.zzv = zzibqVar.zza();
        } else if (zzibrVar != null) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
