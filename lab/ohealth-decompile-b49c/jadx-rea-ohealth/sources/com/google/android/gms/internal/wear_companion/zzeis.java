package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.media.session.MediaSession;
import androidx.media3.session.SessionToken;
import com.oplus.aiunit.vision.dwa;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.guava.ListenableFutureKt;

/* loaded from: classes3.dex */
final class zzeis extends SuspendLambda implements Function2 {
    int zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ Context zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeis(Context context, Continuation continuation) {
        super(2, continuation);
        this.zzc = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzeis zzeisVar = new zzeis(this.zzc, continuation);
        zzeisVar.zzb = obj;
        return zzeisVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeis) create((MediaSession.Token) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MediaSession.Token token;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza != 0) {
            token = (MediaSession.Token) this.zzb;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MediaSession.Token token2 = (MediaSession.Token) this.zzb;
            if (token2 == null) {
                return null;
            }
            dwa<SessionToken> dwaVarCreateSessionToken = SessionToken.createSessionToken(this.zzc, token2);
            Intrinsics.checkNotNullExpressionValue(dwaVarCreateSessionToken, "createSessionToken(...)");
            this.zzb = token2;
            this.zza = 1;
            Object objAwait = ListenableFutureKt.await(dwaVarCreateSessionToken, this);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objAwait;
            token = token2;
        }
        return TuplesKt.to(obj, zzeld.zza.zza(token));
    }
}
