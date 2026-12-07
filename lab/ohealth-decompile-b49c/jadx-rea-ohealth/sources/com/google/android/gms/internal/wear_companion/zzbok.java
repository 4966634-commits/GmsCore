package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.heytap.health.dataShare.StravaActivity;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
public final class zzbok implements zzbny {
    public static final zzbod zza = new zzbod(null);
    private static final String zzm;
    private static final Intent zzn;
    private static final long zzo;
    private static final long zzp;
    private static final Map zzq;
    private final Context zzb;
    private final CoroutineDispatcher zzc;
    private final Object zzd;
    private zzf zze;
    private boolean zzf;
    private final CoroutineScope zzg;
    private final Bundle zzh;
    private final Bundle zzi;
    private final Object zzj;
    private CompletableDeferred zzk;
    private final ServiceConnection zzl;

    static {
        String strZzb = zzbne.zzb("UpdatePauseManager");
        zzbni.zzb(strZzb);
        zzm = strZzb;
        Intent action = new Intent().setPackage("com.android.vending").setAction("com.android.vending.setup.IPlaySetupServiceV2.BIND");
        Intrinsics.checkNotNullExpressionValue(action, "setAction(...)");
        zzn = action;
        Duration.Companion companion = Duration.INSTANCE;
        zzo = DurationKt.toDuration(3000, DurationUnit.MILLISECONDS);
        DurationUnit durationUnit = DurationUnit.SECONDS;
        DurationKt.toDuration(120, durationUnit);
        zzp = DurationKt.toDuration(120, durationUnit);
        zzq = MapsKt.mapOf(TuplesKt.to(0, "PAUSED"), TuplesKt.to(2, "CANCELLED"), TuplesKt.to(1, "COMPLETED"));
    }

    public zzbok(Context context, CoroutineDispatcher backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.zzb = context;
        this.zzc = backgroundDispatcher;
        this.zzd = new Object();
        this.zzg = CoroutineScopeKt.CoroutineScope(backgroundDispatcher);
        Bundle bundle = new Bundle();
        bundle.putString("caller_id", context.getPackageName());
        this.zzh = bundle;
        Bundle bundle2 = new Bundle();
        bundle2.putString("caller_id", context.getPackageName());
        this.zzi = bundle2;
        this.zzj = new Object();
        this.zzl = new zzbog(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object zze(zzbok zzbokVar, Continuation continuation) {
        zzboh zzbohVar;
        if (continuation instanceof zzboh) {
            zzbohVar = (zzboh) continuation;
            int i = zzbohVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbohVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzbohVar = new zzboh(zzbokVar, continuation);
            }
        }
        Object objM6363withTimeoutOrNullKLykuaI = zzbohVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbohVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            String str = zzm;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("resumeAppUpdatesWithTimeout()", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(zzbokVar.zzg, null, null, new zzboj(zzbokVar, null), 3, null);
            long j = zzp;
            zzboi zzboiVar = new zzboi(deferredAsync$default, null);
            zzbohVar.zzc = 1;
            objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzboiVar, zzbohVar);
            if (objM6363withTimeoutOrNullKLykuaI == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
        }
        Result result = (Result) objM6363withTimeoutOrNullKLykuaI;
        return result != null ? result.getZza() : Result.INSTANCE.createFailure(new TimeoutException("awaiting resume app updates result timed out"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzn(Continuation continuation) {
        zzboe zzboeVar;
        Bundle bundle;
        if (continuation instanceof zzboe) {
            zzboeVar = (zzboe) continuation;
            int i = zzboeVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzboeVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzboeVar = new zzboe(this, continuation);
            }
        }
        Object objZzo = zzboeVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzboeVar.zzc;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objZzo);
                String str = zzm;
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    Iterator<String> it = StringsKt.chunked("Calling resumeAppUpdates API", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(str, it.next());
                    }
                }
                zzboeVar.zzc = 1;
                objZzo = this.zzf ? this.zze : zzo(zzboeVar);
                if (objZzo == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objZzo);
            }
            zzf zzfVar = (zzf) objZzo;
            if (zzfVar == null || (bundle = zzfVar.zza(this.zzi)) == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle.getBundle(StravaActivity.ERROR);
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            String string = bundle2.getString(StravaActivity.ERROR, "");
            if (string == null || string.length() == 0) {
                String str2 = zzm;
                if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                    Iterator<String> it2 = StringsKt.chunked("Received no output from resumeAppUpdates, interpreting this as success", 4064 - str2.length()).iterator();
                    while (it2.hasNext()) {
                        Log.d(str2, it2.next());
                    }
                }
                return Unit.INSTANCE;
            }
            if (Intrinsics.areEqual("pause_not_yet_called", string)) {
                return Result.INSTANCE.createFailure(new zzbnw("Pause was not yet called when resuming"));
            }
            String strValueOf = String.valueOf(string);
            String str3 = zzm;
            boolean zIsLoggable = Log.isLoggable(str3, 5);
            String strConcat = "Received unrecognized error when resuming app updates: ".concat(strValueOf);
            if (zIsLoggable) {
                Iterator<String> it3 = StringsKt.chunked(strConcat, 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str3, it3.next());
                }
            }
            return Result.INSTANCE.createFailure(new zzbnx(strConcat));
        } catch (RemoteException e) {
            String str4 = zzm;
            if (Log.isLoggable(str4, 5)) {
                Iterator<String> it4 = StringsKt.chunked("Encountered remoteException when trying to resume app updates", 4064 - str4.length()).iterator();
                while (it4.hasNext()) {
                    Log.w(str4, it4.next(), e);
                }
            }
            return Result.INSTANCE.createFailure(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzo(Continuation continuation) {
        this.zzk = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        if (!this.zzb.bindService(zzn, this.zzl, 1)) {
            String str = zzm;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("[PlayServiceSetupProxy] Couldn't bind to the service", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
            zzp();
            return null;
        }
        String str2 = zzm;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Service bound successfully", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        CompletableDeferred completableDeferred = this.zzk;
        if (completableDeferred != null) {
            return completableDeferred.await(continuation);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzp() {
        String str = zzm;
        if (Log.isLoggable(str, 3)) {
            Iterator<String> it = StringsKt.chunked("Unbinding from service", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        try {
            this.zzb.unbindService(this.zzl);
        } catch (IllegalArgumentException e) {
            String str2 = zzm;
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it2 = StringsKt.chunked("IllegalArgumentException unbinding service", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str2, it2.next(), e);
                }
            }
        } catch (IllegalStateException e2) {
            String str3 = zzm;
            if (Log.isLoggable(str3, 5)) {
                Iterator<String> it3 = StringsKt.chunked("IllegalStateException unbinding service", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str3, it3.next(), e2);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbny
    public final Object zza(Continuation continuation) {
        return zze(this, continuation);
    }

    public final zzf zzb() {
        return this.zze;
    }

    public final void zzc(zzf zzfVar) {
        this.zze = zzfVar;
    }

    public final void zzd(boolean z) {
        this.zzf = z;
    }
}
