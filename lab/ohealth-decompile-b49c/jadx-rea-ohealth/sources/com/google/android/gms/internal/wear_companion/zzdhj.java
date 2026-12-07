package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.esim.EsimProfile;
import java.util.Iterator;
import java.util.List;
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
final class zzdhj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdic zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzbpe zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdhj(zzdic zzdicVar, String str, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdicVar;
        this.zzc = str;
        this.zzd = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdhj(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdhj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SuccessOrFailure successOrFailure;
        EsimProfile esimProfile;
        Object next;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            successOrFailure = !Intrinsics.areEqual(obj, zzdew.zza) ? SuccessOrFailure.SUCCESS : SuccessOrFailure.FAILURE;
        } else {
            zzdic zzdicVar = this.zzb;
            List<EsimProfile> currentValue = zzdicVar.getInstalledProfiles().getCurrentValue();
            String str = null;
            if (currentValue != null) {
                String str2 = this.zzc;
                Iterator<T> it = currentValue.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(((EsimProfile) next).getWatchInfo().getIccid(), str2)) {
                        break;
                    }
                }
                esimProfile = (EsimProfile) next;
            } else {
                esimProfile = null;
            }
            if (esimProfile == null) {
                String str3 = this.zzc;
                String[] strArr = zzdic.zzM;
                if (Log.isLoggable(strArr[0], 6)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 30);
                    sb.append("Profile with ICCID ");
                    sb.append(str3);
                    sb.append(" not found.");
                    for (String str4 : StringsKt.chunked(sb.toString(), length)) {
                        String str5 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                        sb2.append(str5);
                        sb2.append(" ");
                        sb2.append(str4);
                        Log.e(strArr[0], sb2.toString());
                    }
                }
                successOrFailure = SuccessOrFailure.FAILURE;
            } else if (esimProfile.getWatchInfo().getEnabled()) {
                String[] strArr2 = zzdic.zzM;
                if (Log.isLoggable(strArr2[0], 6)) {
                    for (String str6 : StringsKt.chunked("Profile can not be deleted if enabled.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                        String str7 = strArr2[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                        sb3.append(str7);
                        sb3.append(" ");
                        sb3.append(str6);
                        Log.e(strArr2[0], sb3.toString());
                    }
                }
                successOrFailure = SuccessOrFailure.FAILURE;
            } else {
                zzdey zzdeyVar = zzdicVar.zzb;
                String str8 = zzdicVar.zzD;
                if (str8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nodeId");
                } else {
                    str = str8;
                }
                String str9 = this.zzc;
                this.zza = 1;
                obj = zzdeyVar.zzn(str, str9, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!Intrinsics.areEqual(obj, zzdew.zza)) {
                }
            }
        }
        this.zzd.zzb(successOrFailure);
        return Unit.INSTANCE;
    }
}
