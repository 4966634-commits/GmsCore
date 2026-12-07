package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.annotation.OpenForTesting;
import androidx.preference.PreferenceManager;
import com.google.android.libraries.wear.common.result.Result;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;

@OpenForTesting
/* loaded from: classes3.dex */
public final class zzboc implements zzbnv {
    public static final zzbnz zza = new zzbnz(null);
    private static final String zzi;
    private final zzbom zzb;
    private final zzbny zzc;
    private final CoroutineDispatcher zzd;
    private final Context zze;
    private final zzbpj zzf;
    private final AtomicBoolean zzg;
    private final SharedPreferences zzh;

    static {
        String strZzb = zzbne.zzb("AppUpdatePauser");
        zzbni.zzb(strZzb);
        zzi = strZzb;
    }

    public zzboc(zzbom gmsFactoryVersionChecker, zzbny updatePauseManager, CoroutineDispatcher backgroundDispatcher, Context applicationContext, zzbpj eventLogger) {
        Intrinsics.checkNotNullParameter(gmsFactoryVersionChecker, "gmsFactoryVersionChecker");
        Intrinsics.checkNotNullParameter(updatePauseManager, "updatePauseManager");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        this.zzb = gmsFactoryVersionChecker;
        this.zzc = updatePauseManager;
        this.zzd = backgroundDispatcher;
        this.zze = applicationContext;
        this.zzf = eventLogger;
        this.zzg = new AtomicBoolean(false);
        this.zzh = PreferenceManager.getDefaultSharedPreferences(applicationContext);
    }

    @SuppressLint({"CommitPrefEdits"})
    private final void zzf(boolean z) {
        String str = zzi;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Recording shared prefs value: UPDATES_ARE_PAUSED:false", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        SharedPreferences.Editor editorEdit = this.zzh.edit();
        editorEdit.putBoolean("UPDATES_ARE_PAUSED", false);
        editorEdit.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzg(Continuation continuation) {
        String str = zzi;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("maybeResumeAppUpdates()", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (!this.zzh.getBoolean("UPDATES_ARE_PAUSED", false)) {
            return Boxing.boxBoolean(false);
        }
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            Iterator<String> it2 = StringsKt.chunked("App updates were paused, resuming now", 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str, it2.next());
            }
        }
        return zzh(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(Continuation continuation) {
        zzboa zzboaVar;
        Object objZza;
        if (continuation instanceof zzboa) {
            zzboaVar = (zzboa) continuation;
            int i = zzboaVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzboaVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzboaVar = new zzboa(this, continuation);
            }
        }
        Object obj = zzboaVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzboaVar.zzc;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzbny zzbnyVar = this.zzc;
            zzboaVar.zzc = 1;
            objZza = zzbnyVar.zza(zzboaVar);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZza = ((Result) obj).getZza();
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl == null) {
            zzf(false);
            return Boxing.boxBoolean(true);
        }
        if (((Exception) objM4798errorOrNullimpl) instanceof zzbnw) {
            String str = zzi;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Called resumeAppUpdates, but updates were not yet paused. We can consider resume complete", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
            }
            zzf(false);
        } else {
            z = false;
        }
        return Boxing.boxBoolean(z);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbnv
    public final Deferred zza(zzbph counterOnSuccess, Function1 onComplete) {
        Intrinsics.checkNotNullParameter(counterOnSuccess, "counterOnSuccess");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        return BuildersKt__Builders_commonKt.async$default(CoroutineScopeKt.CoroutineScope(this.zzd), null, null, new zzbob(this, counterOnSuccess, onComplete, null), 3, null);
    }
}
