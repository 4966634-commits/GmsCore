package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.media3.session.SessionToken;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* loaded from: classes3.dex */
public final class zzehb {
    public static final zzegj zza = new zzegj(null);
    private static final String zzf;
    private final CoroutineDispatcher zzb;
    private final zzeeq zzc;
    private final CoroutineScope zzd;
    private final SharedFlow zze;

    static {
        String strZzb = zzbne.zzb("MediaControllerWrRepo");
        zzbni.zzb(strZzb);
        zzf = strZzb;
    }

    public zzehb(zzeiw sessionTokensRepository, CoroutineDispatcher mainDispatcher, zzeeq controllerWrapperFactory) {
        Intrinsics.checkNotNullParameter(sessionTokensRepository, "sessionTokensRepository");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(controllerWrapperFactory, "controllerWrapperFactory");
        this.zzb = mainDispatcher;
        this.zzc = controllerWrapperFactory;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(mainDispatcher);
        this.zzd = CoroutineScope;
        this.zze = FlowKt.shareIn(FlowKt.onEach(FlowKt.conflate(FlowKt.distinctUntilChanged(FlowKt.flow(new zzegz(FlowKt.transformLatest(zzekc.zza.zza(FlowKt.distinctUntilChanged(sessionTokensRepository.zza()), new zzegk(null), new zzegl(this, null)), new zzeha(null)), null)))), new zzego(null)), CoroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 0L, 0L, 1, null), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(SessionToken sessionToken, zzeld zzeldVar, Continuation continuation) {
        zzegs zzegsVar;
        if (continuation instanceof zzegs) {
            zzegsVar = (zzegs) continuation;
            int i = zzegsVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzegsVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzegsVar = new zzegs(this, continuation);
            }
        }
        Object objZza = zzegsVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzegsVar.zzc;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objZza);
                zzeeq zzeeqVar = this.zzc;
                zzegsVar.zzd = sessionToken;
                zzegsVar.zzc = 1;
                objZza = zzeeqVar.zza(sessionToken, zzeldVar, zzegsVar);
                if (objZza == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sessionToken = zzegsVar.zzd;
                ResultKt.throwOnFailure(objZza);
            }
            return (zzegc) objZza;
        } catch (SecurityException e) {
            String str = zzf;
            if (!Log.isLoggable(str, 5)) {
                return null;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(sessionToken).length() + 36);
            sb.append("Failed to connect to media session ");
            sb.append(sessionToken);
            sb.append(".");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next(), e);
            }
            return null;
        } catch (TimeoutCancellationException e2) {
            String str2 = zzf;
            if (!Log.isLoggable(str2, 5)) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(sessionToken).length() + 39);
            sb2.append("Timed out connecting to media session ");
            sb2.append(sessionToken);
            sb2.append(".");
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str2, it2.next(), e2);
            }
            return null;
        }
    }

    public final SharedFlow zza() {
        return this.zze;
    }

    public final List zzb() {
        return (List) CollectionsKt.lastOrNull(this.zze.getReplayCache());
    }
}
