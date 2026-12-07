package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.esim.ActivationError;
import com.google.android.libraries.wear.companion.esim.EsimProfile;
import com.google.android.libraries.wear.companion.esim.EuiccError;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;

/* loaded from: classes3.dex */
final class zzdhr extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdic zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdhr(zzdic zzdicVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdhr zzdhrVar = new zzdhr(this.zzb, continuation);
        zzdhrVar.zzc = obj;
        return zzdhrVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdhr) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0031 -> B:11:0x0034). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object objCreateFailure;
        Object next;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            coroutineScope = (CoroutineScope) this.zzc;
            ResultKt.throwOnFailure(obj);
            zzdkr zzdkrVar = (zzdkr) obj;
            String[] strArr = zzdic.zzM;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                new StringBuilder(String.valueOf(zzdkrVar).length() + 28);
                Objects.toString(zzdkrVar);
                for (String str : StringsKt.chunked("Received activation result: ".concat(String.valueOf(zzdkrVar)), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            zzdic zzdicVar = this.zzb;
            Result resultM4794boximpl = null;
            if (zzdkrVar instanceof zzdka) {
                List<EsimProfile> currentValue = zzdicVar.getInstalledProfiles().getCurrentValue();
                if (currentValue != null) {
                    Iterator<T> it = currentValue.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (Intrinsics.areEqual(((EsimProfile) next).getWatchInfo().getIccid(), ((zzdka) zzdkrVar).zza())) {
                            break;
                        }
                    }
                    objCreateFailure = (EsimProfile) next;
                } else {
                    objCreateFailure = null;
                }
                if (objCreateFailure == null) {
                    objCreateFailure = Result.INSTANCE.createFailure(new ActivationError(ActivationError.Reason.zzc, null, 2, null));
                }
                resultM4794boximpl = Result.m4794boximpl(objCreateFailure);
            } else if (zzdkrVar instanceof zzdke) {
                resultM4794boximpl = Result.m4794boximpl(Result.INSTANCE.createFailure(new ActivationError(ActivationError.Reason.zza, null, 2, null)));
            } else if (zzdkrVar instanceof zzdkl) {
                resultM4794boximpl = Result.m4794boximpl(Result.INSTANCE.createFailure(new ActivationError(ActivationError.Reason.zzb, null, 2, null)));
            } else if (zzdkrVar instanceof zzdkm) {
                resultM4794boximpl = Result.m4794boximpl(Result.INSTANCE.createFailure(new ActivationError(ActivationError.Reason.zze, null, 2, null)));
            } else if (zzdkrVar instanceof zzdkd) {
                resultM4794boximpl = Result.m4794boximpl(Result.INSTANCE.createFailure(new ActivationError(ActivationError.Reason.zzg, null, 2, null)));
            } else if ((zzdkrVar instanceof zzdkq) || (zzdkrVar instanceof zzdkc)) {
                resultM4794boximpl = Result.m4794boximpl(Result.INSTANCE.createFailure(new ActivationError(ActivationError.Reason.zzf, null, 2, null)));
            } else if (zzdkrVar instanceof zzdkh) {
                EuiccError euiccErrorZza = EuiccError.INSTANCE.zza(((zzdkh) zzdkrVar).zza());
                String[] strArr2 = zzdic.zzM;
                if (Log.isLoggable(strArr2[0], 5)) {
                    int length2 = (4063 - strArr2[1].length()) - strArr2[0].length();
                    EuiccError.Reason reason = euiccErrorZza.getReason();
                    String detailedCode = euiccErrorZza.getDetailedCode();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(reason).length() + 46 + String.valueOf(detailedCode).length());
                    sb2.append("Euicc failed with Reason code: ");
                    sb2.append(reason);
                    sb2.append(", Detail code: ");
                    sb2.append(detailedCode);
                    for (String str3 : StringsKt.chunked(sb2.toString(), length2)) {
                        String str4 = strArr2[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb3.append(str4);
                        sb3.append(" ");
                        sb3.append(str3);
                        Log.w(strArr2[0], sb3.toString());
                    }
                }
                resultM4794boximpl = Result.m4794boximpl(Result.INSTANCE.createFailure(new ActivationError(ActivationError.Reason.zzd, euiccErrorZza)));
            } else if (zzdkrVar instanceof zzdki) {
                resultM4794boximpl = Result.m4794boximpl(Result.INSTANCE.createFailure(new ActivationError(ActivationError.Reason.zzh, null, 2, null)));
            } else {
                String[] strArr3 = zzdic.zzM;
                if (Log.isLoggable(strArr3[0], 5)) {
                    int length3 = (4063 - strArr3[1].length()) - strArr3[0].length();
                    StringBuilder sb4 = new StringBuilder(String.valueOf(zzdkrVar).length() + 68);
                    sb4.append("Ignoring unexpected OdsaManager result ");
                    sb4.append(zzdkrVar);
                    sb4.append(" on activation result channel");
                    for (String str5 : StringsKt.chunked(sb4.toString(), length3)) {
                        String str6 = strArr3[1];
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb5.append(str6);
                        sb5.append(" ");
                        sb5.append(str5);
                        Log.w(strArr3[0], sb5.toString());
                    }
                }
            }
            if (resultM4794boximpl != null) {
                zzdicVar.zzy.zzb(Result.m4794boximpl(resultM4794boximpl.getZza()));
            }
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                Channel channelZza = this.zzb.zzN.zza();
                this.zzc = coroutineScope;
                this.zza = 1;
                obj = channelZza.receive(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzdkr zzdkrVar2 = (zzdkr) obj;
                String[] strArr4 = zzdic.zzM;
                if (Log.isLoggable(strArr4[0], 4)) {
                }
                zzdic zzdicVar2 = this.zzb;
                Result resultM4794boximpl2 = null;
                if (zzdkrVar2 instanceof zzdka) {
                }
                if (resultM4794boximpl2 != null) {
                }
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                    return Unit.INSTANCE;
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.zzc;
            if (CoroutineScopeKt.isActive(coroutineScope)) {
            }
        }
    }
}
