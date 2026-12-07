package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzevu implements zzdsr {
    public static final zzevq zza = new zzevq(null);
    private static final String zzf;
    private final zzgcv zzb;
    private final zzbib zzc;
    private final CoroutineScope zzd;
    private Job zze;
    private final zzdrl zzg;

    static {
        String strZzb = zzbne.zzb("ConsistentBlocking");
        zzbni.zzb(strZzb);
        zzf = strZzb;
    }

    public zzevu(zzgcv model, zzbib capabilityManager, zzdrl featureFlags, CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.zzb = model;
        this.zzc = capabilityManager;
        this.zzg = featureFlags;
        this.zzd = CoroutineScopeKt.CoroutineScope(dispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzd(Continuation continuation) {
        Object objCollect = FlowKt.m6397debounceHG0u8IE(this.zzb.zza(), this.zzg.zza()).collect(new zzevs(this), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (r6 == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cf, code lost:
    
        if (r6 == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d1, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(boolean z, Continuation continuation) {
        zzevt zzevtVar;
        Object objZzb;
        if (continuation instanceof zzevt) {
            zzevtVar = (zzevt) continuation;
            int i = zzevtVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzevtVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzevtVar = new zzevt(this, continuation);
            }
        }
        Object obj = zzevtVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzevtVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (z) {
                String str = zzf;
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    Iterator<String> it = StringsKt.chunked("Adding consistent blocking capability", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(str, it.next());
                    }
                }
                zzbib zzbibVar = this.zzc;
                String strA = com.google.android.clockwork.api.common.settings.zzat.zzb.a();
                Intrinsics.checkNotNullExpressionValue(strA, "getCapability(...)");
                zzevtVar.zzc = 1;
                objZzb = zzbibVar.zza(strA, zzevtVar);
            } else {
                String str2 = zzf;
                if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("Removing consistent blocking capability", 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.d(str2, it2.next());
                    }
                }
                zzbib zzbibVar2 = this.zzc;
                String strA2 = com.google.android.clockwork.api.common.settings.zzat.zzb.a();
                Intrinsics.checkNotNullExpressionValue(strA2, "getCapability(...)");
                zzevtVar.zzc = 2;
                objZzb = zzbibVar2.zzb(strA2, zzevtVar);
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzb = ((Result) obj).getZza();
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str3 = zzf;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it3 = StringsKt.chunked("Faled to update consistent blocking capability", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str3, it3.next(), exc);
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        Job job = this.zze;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.zze = BuildersKt__Builders_commonKt.launch$default(this.zzd, null, null, new zzevr(this, null), 3, null);
    }
}
