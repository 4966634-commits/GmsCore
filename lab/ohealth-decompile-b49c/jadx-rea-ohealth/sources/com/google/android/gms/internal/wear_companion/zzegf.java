package com.google.android.gms.internal.wear_companion;

import androidx.media3.session.MediaController;
import androidx.media3.session.SessionToken;
import com.oplus.aiunit.vision.dwa;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.guava.ListenableFutureKt;

/* loaded from: classes3.dex */
final class zzegf extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ Ref.ObjectRef zzc;
    final /* synthetic */ zzegh zzd;
    final /* synthetic */ SessionToken zze;
    final /* synthetic */ Function1 zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzegf(Ref.ObjectRef objectRef, zzegh zzeghVar, SessionToken sessionToken, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.zzc = objectRef;
        this.zzd = zzeghVar;
        this.zze = sessionToken;
        this.zzf = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzegf(this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzegf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        T t;
        Ref.ObjectRef objectRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            objectRef = (Ref.ObjectRef) this.zza;
            ResultKt.throwOnFailure(obj);
            t = obj;
        } else {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = this.zzc;
            zzegh zzeghVar = this.zzd;
            MediaController.Builder builder = new MediaController.Builder(zzeghVar.zzb, this.zze);
            this.zzf.invoke(builder);
            dwa<MediaController> dwaVarBuildAsync = builder.buildAsync();
            Intrinsics.checkNotNullExpressionValue(dwaVarBuildAsync, "buildAsync(...)");
            this.zza = objectRef2;
            this.zzb = 1;
            Object objAwait = ListenableFutureKt.await(dwaVarBuildAsync, this);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            t = objAwait;
            objectRef = objectRef2;
        }
        objectRef.element = t;
        return Unit.INSTANCE;
    }
}
