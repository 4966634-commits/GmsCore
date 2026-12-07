package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.phoneapps.PhoneAppsApi;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes3.dex */
public final class zzewe implements zzdsr {
    public static final zzevv zza = new zzevv(null);
    private static final String zzg = zzbni.zza.zza(zzewe.class);
    private final zzgcv zzb;
    private final a zzc;
    private final PhoneAppsApi zzd;
    private final CoroutineScope zze;
    private Job zzf;

    public zzewe(zzgcv consistentBlockingModel, a settingsManager, PhoneAppsApi phoneAppsApi, CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(consistentBlockingModel, "consistentBlockingModel");
        Intrinsics.checkNotNullParameter(settingsManager, "settingsManager");
        Intrinsics.checkNotNullParameter(phoneAppsApi, "phoneAppsApi");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.zzb = consistentBlockingModel;
        this.zzc = settingsManager;
        this.zzd = phoneAppsApi;
        this.zze = CoroutineScopeKt.CoroutineScope(coroutineDispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(Continuation continuation) {
        zzevz zzevzVar;
        if (continuation instanceof zzevz) {
            zzevzVar = (zzevz) continuation;
            int i = zzevzVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzevzVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzevzVar = new zzevz(this, continuation);
            }
        }
        Object obj = zzevzVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzevzVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzewc zzewcVar = new zzewc(this, null);
            zzevzVar.zzc = 1;
            if (SupervisorKt.supervisorScope(zzewcVar, zzevzVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005c -> B:18:0x0036). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0072 -> B:18:0x0036). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(Continuation continuation) throws Exception {
        zzevw zzevwVar;
        zzfsb zzfsbVarZza;
        zzevx zzevxVar;
        if (continuation instanceof zzevw) {
            zzevwVar = (zzevw) continuation;
            int i = zzevwVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzevwVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzevwVar = new zzevw(this, continuation);
            }
        }
        Object obj = zzevwVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzevwVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e) {
                if (e instanceof CancellationException) {
                    throw e;
                }
                String str = zzg;
                if (Log.isLoggable(str, 5)) {
                    Iterator<String> it = StringsKt.chunked("Syncing apps restarted.", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.w(str, it.next(), e);
                    }
                }
            }
        }
        do {
            a aVar = this.zzc;
            SharedSetting SETTING_MUTED_APPS = com.google.android.clockwork.api.common.settings.zzat.zzc;
            Intrinsics.checkNotNullExpressionValue(SETTING_MUTED_APPS, "SETTING_MUTED_APPS");
            zzfsbVarZza = zzfsc.zza(aVar, SETTING_MUTED_APPS);
            zzevxVar = new zzevx(this);
            zzevwVar.zzc = 1;
        } while (zzfsbVarZza.collect(zzevxVar, zzevwVar) != coroutine_suspended);
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(com.google.android.clockwork.api.common.settings.zzaq zzaqVar, Continuation continuation) {
        zzewd zzewdVar;
        Set setZzc;
        Set set;
        if (continuation instanceof zzewd) {
            zzewdVar = (zzewd) continuation;
            int i = zzewdVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzewdVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzewdVar = new zzewd(this, continuation);
            }
        }
        Object objAwait = zzewdVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzewdVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            String str = zzg;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Syncing muted apps", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            if (zzaqVar == null || (setZzc = zzgaf.zzc(zzaqVar)) == null) {
                return Unit.INSTANCE;
            }
            Set setZzb = zzgaf.zzb(zzaqVar);
            ArrayList arrayList = new ArrayList();
            for (Object obj : setZzc) {
                if (((zzgab) obj).zzb() == AppType.WATCH) {
                    arrayList.add(obj);
                }
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                zzgab zzgabVar = new zzgab(((zzgab) it2.next()).zza(), AppType.PHONE_PERSONAL);
                if (!setZzc.contains(zzgabVar) && this.zzd.isAppInstalled(zzgabVar.zza())) {
                    if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                        new StringBuilder(zzgabVar.toString().length() + 18);
                        zzgabVar.toString();
                        Iterator<String> it3 = StringsKt.chunked("Muting phone app: ".concat(zzgabVar.toString()), 4064 - str.length()).iterator();
                        while (it3.hasNext()) {
                            Log.d(str, it3.next());
                        }
                    }
                    linkedHashSet.add(zzgabVar);
                    setZzb.remove(zzgabVar);
                }
            }
            if (!linkedHashSet.isEmpty()) {
                Set setPlus = SetsKt.plus(setZzc, (Iterable) linkedHashSet);
                a aVar = this.zzc;
                SharedSetting SETTING_MUTED_APPS = com.google.android.clockwork.api.common.settings.zzat.zzc;
                Intrinsics.checkNotNullExpressionValue(SETTING_MUTED_APPS, "SETTING_MUTED_APPS");
                SingleValueStream singleValueStreamZza = aVar.zza(SETTING_MUTED_APPS, zzgaf.zza(setPlus, setZzb));
                zzewdVar.zza = linkedHashSet;
                zzewdVar.zzd = 1;
                objAwait = singleValueStreamZza.await(zzewdVar);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                set = linkedHashSet;
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        set = (Set) zzewdVar.zza;
        ResultKt.throwOnFailure(objAwait);
        if (((SuccessOrFailure) objAwait) == SuccessOrFailure.FAILURE) {
            String str2 = zzg;
            if (Log.isLoggable(str2, 5)) {
                new StringBuilder(String.valueOf(set).length() + 27);
                Objects.toString(set);
                Iterator<String> it4 = StringsKt.chunked("Failed to mute local apps: ".concat(String.valueOf(set)), 4064 - str2.length()).iterator();
                while (it4.hasNext()) {
                    Log.w(str2, it4.next());
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        String str = zzg;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Starts consistent blocking syncer", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.zze, null, null, new zzevy(this, null), 3, null);
    }

    public final Job zzb() {
        return this.zzf;
    }

    public final void zzc(Job job) {
        this.zzf = job;
    }
}
