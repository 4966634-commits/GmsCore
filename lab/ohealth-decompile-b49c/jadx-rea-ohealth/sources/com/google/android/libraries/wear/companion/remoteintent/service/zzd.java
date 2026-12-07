package com.google.android.libraries.wear.companion.remoteintent.service;

import android.content.Intent;
import android.os.ResultReceiver;
import com.google.android.gms.internal.wear_companion.zzafy;
import com.google.android.gms.internal.wear_companion.zzbib;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes4.dex */
final class zzd extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ OpenRemoteIntentService zzc;
    final /* synthetic */ Intent zzd;
    final /* synthetic */ ResultReceiver zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(String str, OpenRemoteIntentService openRemoteIntentService, Intent intent, ResultReceiver resultReceiver, Continuation continuation) {
        super(2, continuation);
        this.zzb = str;
        this.zzc = openRemoteIntentService;
        this.zzd = intent;
        this.zze = resultReceiver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzd(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
    
        if (r10 != r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        if (r9.zzf(r10, r1, r2, r6) != r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzd zzdVar;
        Set setOf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
                zzdVar = this;
            }
            return Unit.INSTANCE;
        }
        String str = this.zzb;
        if (str != null) {
            setOf = ImmutableSet.of(str);
            Intrinsics.checkNotNull(setOf);
            zzdVar = this;
            OpenRemoteIntentService openRemoteIntentService = zzdVar.zzc;
            Intent intent = zzdVar.zzd;
            ResultReceiver resultReceiver = zzdVar.zze;
            zzdVar.zza = 2;
        } else {
            zzbib zzbibVar = this.zzc.zze;
            if (zzbibVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("capabilityManager");
                zzbibVar = null;
            }
            String strZza = zzafy.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            this.zza = 1;
            zzdVar = this;
            obj = zzbibVar.zzc(strZza, false, zzdVar);
        }
        setOf = (Set) obj;
        OpenRemoteIntentService openRemoteIntentService2 = zzdVar.zzc;
        Intent intent2 = zzdVar.zzd;
        ResultReceiver resultReceiver2 = zzdVar.zze;
        zzdVar.zza = 2;
    }
}
