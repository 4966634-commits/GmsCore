package com.google.android.gms.internal.wear_companion;

import android.os.Bundle;
import android.util.Log;
import androidx.media3.session.MediaController;
import androidx.media3.session.SessionCommand;
import androidx.media3.session.SessionResult;
import com.oplus.aiunit.vision.dwa;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.guava.ListenableFutureKt;

/* loaded from: classes3.dex */
final class zzefl extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ SessionCommand zzb;
    final /* synthetic */ zzegc zzc;
    final /* synthetic */ Bundle zzd;
    final /* synthetic */ zzvl zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzefl(SessionCommand sessionCommand, zzegc zzegcVar, Bundle bundle, zzvl zzvlVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = sessionCommand;
        this.zzc = zzegcVar;
        this.zzd = bundle;
        this.zze = zzvlVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzefl(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzefl) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        dwa<SessionResult> dwaVarSendCustomCommand;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            return obj;
        }
        SessionCommand sessionCommand = this.zzb;
        if (sessionCommand != null) {
            dwaVarSendCustomCommand = this.zzc.zzc().sendCustomCommand(sessionCommand, this.zzd);
        } else {
            zzvl zzvlVar = this.zze;
            String str = zzegc.zzz;
            if (Log.isLoggable(str, 4)) {
                String strZza = zzvlVar.zze().zza();
                StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 66);
                sb.append("Custom action ");
                sb.append(strZza);
                sb.append(" not supported, still sending it with a new instance");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            MediaController mediaControllerZzc = this.zzc.zzc();
            String strZza2 = zzvlVar.zze().zza();
            Bundle bundle = this.zzd;
            dwaVarSendCustomCommand = mediaControllerZzc.sendCustomCommand(new SessionCommand(strZza2, bundle), bundle);
        }
        Intrinsics.checkNotNull(dwaVarSendCustomCommand);
        this.zza = 1;
        Object objAwait = ListenableFutureKt.await(dwaVarSendCustomCommand, this);
        return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
    }
}
