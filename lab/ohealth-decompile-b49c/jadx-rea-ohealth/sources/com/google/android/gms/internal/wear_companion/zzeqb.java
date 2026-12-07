package com.google.android.gms.internal.wear_companion;

import android.content.Intent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
final class zzeqb extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzeqi zzb;
    final /* synthetic */ Intent zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeqb(zzeqi zzeqiVar, Intent intent, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzeqiVar;
        this.zzc = intent;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzeqb(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeqb) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        if (r5.zzr(r1, r4) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        if (r5.zzq(r1, r4) == r0) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i != 0) {
            ResultKt.throwOnFailure(obj);
            if (i == 1) {
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Job job = this.zzb.zzh;
        if (job != null) {
            this.zza = 1;
            if (job.join(this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        Intent intent = this.zzc;
        if (intent.getBooleanExtra("android.intent.extra.REPLACING", false)) {
            return Unit.INSTANCE;
        }
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != 525384130) {
                if (iHashCode == 1544582882 && action.equals("android.intent.action.PACKAGE_ADDED")) {
                    zzeqi zzeqiVar = this.zzb;
                    String str = this.zzd;
                    this.zza = 2;
                }
            } else if (action.equals("android.intent.action.PACKAGE_REMOVED")) {
                zzeqi zzeqiVar2 = this.zzb;
                String str2 = this.zzd;
                this.zza = 3;
            }
        }
        return Unit.INSTANCE;
    }
}
