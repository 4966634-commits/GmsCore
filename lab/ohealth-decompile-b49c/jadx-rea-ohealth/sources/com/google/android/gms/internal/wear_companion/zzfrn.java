package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzfrn extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzfro zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfrn(zzfro zzfroVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzfroVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzfrn(this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfrn) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
    
        if (r7.zzb(r6) != r0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
    
        if (r7 == r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00eb, code lost:
    
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0086 -> B:24:0x0089). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        zzfro zzfroVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzfro zzfroVar2 = this.zzd;
            if (!zzfroVar2.zzb().getAutoTriggerOnPhoneRestore()) {
                String str = zzfro.zze;
                if (Log.isLoggable(str, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("Aborting watch transfer, PhoneSwitchingConfiguration.autoTriggerOnPhoneRestore=false", 4064 - str.length()).iterator();
                    while (it2.hasNext()) {
                        Log.i(str, it2.next());
                    }
                }
                return Unit.INSTANCE;
            }
            zzhxi zzhxiVarZza = zzfroVar2.zza();
            this.zzc = 1;
        } else {
            if (i != 1) {
                it = (Iterator) this.zzb;
                zzfroVar = (zzfro) this.zza;
                ResultKt.throwOnFailure(obj);
                Object objZzk = ((Result) obj).getZza();
                if (Result.m4803isSuccessimpl(objZzk)) {
                    String str2 = zzfro.zze;
                    if (Log.isLoggable(str2, 4)) {
                        Iterator<String> it3 = StringsKt.chunked("Phone switching enabled success", 4064 - str2.length()).iterator();
                        while (it3.hasNext()) {
                            Log.i(str2, it3.next());
                        }
                    }
                } else {
                    String str3 = zzfro.zze;
                    if (Log.isLoggable(str3, 4)) {
                        Iterator<String> it4 = StringsKt.chunked("Phone switching enabled failed, enableResult=".concat(Result.m4810toStringimpl(objZzk)), 4064 - str3.length()).iterator();
                        while (it4.hasNext()) {
                            Log.i(str3, it4.next());
                        }
                    }
                }
                if (it.hasNext()) {
                    zzfre zzfreVarZzh = ((zzhxk) it.next()).zzh();
                    boolean autoTriggerOnPhoneRestore = zzfroVar.zzb().getAutoTriggerOnPhoneRestore();
                    this.zza = zzfroVar;
                    this.zzb = it;
                    this.zzc = 2;
                    objZzk = zzfreVarZzh.zzk(autoTriggerOnPhoneRestore, this);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        zzfro zzfroVar3 = this.zzd;
        Result<List<zzhxk>, WatchApi.PairedWatchesError> currentValue = zzfroVar3.zza().getPairedWatches().getCurrentValue();
        if (currentValue != null) {
            Object zza = currentValue.getZza();
            if (true == (zza instanceof com.google.android.libraries.wear.common.result.zza)) {
                zza = null;
            }
            List list = (List) zza;
            if (list != null) {
                it = list.iterator();
                zzfroVar = zzfroVar3;
                if (it.hasNext()) {
                }
            }
        }
        return Unit.INSTANCE;
    }
}
