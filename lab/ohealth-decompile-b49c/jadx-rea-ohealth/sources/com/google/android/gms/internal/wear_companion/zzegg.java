package com.google.android.gms.internal.wear_companion;

import androidx.media3.session.MediaController;
import androidx.media3.session.SessionToken;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzegg extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzegh zzc;
    final /* synthetic */ SessionToken zzd;
    final /* synthetic */ Function1 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzegg(zzegh zzeghVar, SessionToken sessionToken, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzeghVar;
        this.zzd = sessionToken;
        this.zze = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzegg(this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzegg) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TimeoutCancellationException timeoutCancellationException;
        Ref.ObjectRef objectRef;
        MediaController mediaController;
        T t;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            objectRef = (Ref.ObjectRef) this.zza;
            try {
                ResultKt.throwOnFailure(obj);
                t = objectRef.element;
                if (t == 0) {
                    return t;
                }
                throw new IllegalStateException("Controller is guaranteed non-null here.");
            } catch (TimeoutCancellationException e) {
                timeoutCancellationException = e;
                mediaController = (MediaController) objectRef.element;
                if (mediaController != null) {
                    throw timeoutCancellationException;
                }
                mediaController.release();
                throw timeoutCancellationException;
            }
        }
        ResultKt.throwOnFailure(obj);
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        try {
            long j = zzegh.zzd;
            zzegf zzegfVar = new zzegf(objectRef2, this.zzc, this.zzd, this.zze, null);
            this.zza = objectRef2;
            this.zzb = 1;
            if (TimeoutKt.m6362withTimeoutKLykuaI(j, zzegfVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
            t = objectRef.element;
            if (t == 0) {
            }
        } catch (TimeoutCancellationException e2) {
            timeoutCancellationException = e2;
            objectRef = objectRef2;
            mediaController = (MediaController) objectRef.element;
            if (mediaController != null) {
            }
        }
    }
}
