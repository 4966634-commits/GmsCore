package com.google.android.gms.internal.wear_companion;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes3.dex */
final class zzepj extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ Deferred zzb;
    final /* synthetic */ StatusBarNotification[] zzc;
    final /* synthetic */ zzepk zzd;
    final /* synthetic */ NotificationListenerService.RankingMap zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzepj(Deferred deferred, StatusBarNotification[] statusBarNotificationArr, zzepk zzepkVar, NotificationListenerService.RankingMap rankingMap, Continuation continuation) {
        super(2, continuation);
        this.zzb = deferred;
        this.zzc = statusBarNotificationArr;
        this.zzd = zzepkVar;
        this.zze = rankingMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzepj(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzepj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            if (this.zza != 0) {
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Deferred deferred = this.zzb;
                if (deferred != null) {
                    this.zza = 1;
                    if (deferred.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            for (StatusBarNotification statusBarNotification : this.zzc) {
                this.zzd.zzc(statusBarNotification, this.zze, true);
            }
        } catch (CancellationException e) {
            String str = zzepl.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Canceling refresh of active notifications because of canceled initialization", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next(), e);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
