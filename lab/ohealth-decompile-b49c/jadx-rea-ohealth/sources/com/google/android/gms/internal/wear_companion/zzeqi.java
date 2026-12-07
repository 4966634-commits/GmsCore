package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.clockwork.api.common.settings.NotificationSettingsApi;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import com.google.common.collect.Sets;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes3.dex */
public final class zzeqi implements zzepu {
    private static final zzepx zza = new zzepx(null);
    private static final String zzi;
    private final Context zzb;
    private final a zzc;
    private final Set zzd;
    private final Set zze;
    private final CoroutineScope zzf;
    private Job zzg;
    private Job zzh;

    static {
        String strZzb = zzbne.zzb("MutedAppsModel");
        zzbni.zzb(strZzb);
        zzi = strZzb;
    }

    public zzeqi(Context context, a settingManager, CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.zzb = context;
        this.zzc = settingManager;
        Set setF = Sets.f();
        Intrinsics.checkNotNullExpressionValue(setF, "newConcurrentHashSet(...)");
        this.zzd = setF;
        Set setF2 = Sets.f();
        Intrinsics.checkNotNullExpressionValue(setF2, "newConcurrentHashSet(...)");
        this.zze = setF2;
        this.zzf = CoroutineScopeKt.CoroutineScope(dispatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzo(Continuation continuation) {
        SharedSetting SETTING_MUTED_APPS = com.google.android.clockwork.api.common.settings.zzat.zzc;
        Intrinsics.checkNotNullExpressionValue(SETTING_MUTED_APPS, "SETTING_MUTED_APPS");
        Object objCollect = zzfsc.zza(this.zzc, SETTING_MUTED_APPS).collect(new zzepz(this), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @SuppressLint({"UnprotectedReceiver"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzp(Continuation continuation) {
        zzeqa zzeqaVar;
        if (continuation instanceof zzeqa) {
            zzeqaVar = (zzeqa) continuation;
            int i = zzeqaVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzeqaVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzeqaVar = new zzeqa(this, continuation);
            }
        }
        Object obj = zzeqaVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzeqaVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzeqd zzeqdVar = new zzeqd(this, null);
            zzeqaVar.zzc = 1;
            if (CoroutineScopeKt.coroutineScope(zzeqdVar, zzeqaVar) == coroutine_suspended) {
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
    public final Object zzq(String str, Continuation continuation) {
        zzgab zzgabVar = new zzgab(str, AppType.PHONE_PERSONAL);
        if (!this.zzd.remove(zzgabVar) && !this.zze.remove(zzgabVar)) {
            return Unit.INSTANCE;
        }
        String str2 = zzi;
        if (Log.isLoggable(str2, 3)) {
            Iterator<String> it = StringsKt.chunked("Removing package from mute list: ".concat(str), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.d(str2, it.next());
            }
        }
        Object objZzt = zzt(continuation);
        return objZzt == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzt : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b1, code lost:
    
        if (zzt(r0) == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzr(String str, Continuation continuation) {
        zzeqe zzeqeVar;
        Boolean bool;
        if (continuation instanceof zzeqe) {
            zzeqeVar = (zzeqe) continuation;
            int i = zzeqeVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzeqeVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzeqeVar = new zzeqe(this, continuation);
            }
        }
        Object objAwait = zzeqeVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzeqeVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            a aVar = this.zzc;
            SharedSetting<Boolean> SETTING_ALLOW_NOTIFICATIONS_FROM_NEW_APPS = NotificationSettingsApi.SETTING_ALLOW_NOTIFICATIONS_FROM_NEW_APPS;
            Intrinsics.checkNotNullExpressionValue(SETTING_ALLOW_NOTIFICATIONS_FROM_NEW_APPS, "SETTING_ALLOW_NOTIFICATIONS_FROM_NEW_APPS");
            SingleValueStream singleValueStreamZzb = aVar.zzb(SETTING_ALLOW_NOTIFICATIONS_FROM_NEW_APPS);
            zzeqeVar.zzd = str;
            zzeqeVar.zzc = 1;
            objAwait = singleValueStreamZzb.await(zzeqeVar);
            if (objAwait != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
            return Unit.INSTANCE;
        }
        str = zzeqeVar.zzd;
        ResultKt.throwOnFailure(objAwait);
        SettingResult settingResult = (SettingResult) objAwait;
        if (!settingResult.getIsError() && (bool = (Boolean) settingResult.getValue()) != null && !bool.booleanValue()) {
            String str2 = zzi;
            if (Log.isLoggable(str2, 3)) {
                Iterator<String> it = StringsKt.chunked("Muting newly installed app: ".concat(String.valueOf(str)), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str2, it.next());
                }
            }
            this.zzd.add(new zzgab(str, AppType.PHONE_PERSONAL));
            zzeqeVar.zzd = null;
            zzeqeVar.zzc = 2;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzs(com.google.android.clockwork.api.common.settings.zzaq zzaqVar, Continuation continuation) {
        Set set = this.zzd;
        set.clear();
        Set set2 = this.zze;
        set2.clear();
        if (zzaqVar != null) {
            set.addAll(zzgaf.zzc(zzaqVar));
            String str = zzi;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                new StringBuilder(String.valueOf(set).length() + 31);
                set.toString();
                Iterator<String> it = StringsKt.chunked("List of muted apps updated to: ".concat(String.valueOf(set)), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            set2.addAll(zzgaf.zzb(zzaqVar));
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                new StringBuilder(String.valueOf(set2).length() + 33);
                set2.toString();
                Iterator<String> it2 = StringsKt.chunked("List of unmuted apps updated to: ".concat(String.valueOf(set2)), 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str, it2.next());
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final Object zzt(Continuation continuation) {
        com.google.android.clockwork.api.common.settings.zzaq zzaqVarZza = zzgaf.zza(this.zzd, this.zze);
        SharedSetting SETTING_MUTED_APPS = com.google.android.clockwork.api.common.settings.zzat.zzc;
        Intrinsics.checkNotNullExpressionValue(SETTING_MUTED_APPS, "SETTING_MUTED_APPS");
        Object objAwait = this.zzc.zza(SETTING_MUTED_APPS, zzaqVarZza).await(continuation);
        return objAwait == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(zzbnc writer) throws Throwable {
        zzbnc zzbncVar;
        Throwable th;
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.print("Muted apps: ");
        Job job = this.zzg;
        if (job == null || !job.isActive()) {
            writer.println("Not started");
            return;
        }
        Job job2 = this.zzh;
        if (job2 == null || !job2.isCompleted()) {
            writer.println("Initial fetch not completed");
            return;
        }
        Set<zzgab> set = this.zzd;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (zzgab zzgabVar : set) {
            String strZza = zzgabVar.zza();
            Object arrayList = linkedHashMap.get(strZza);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strZza, arrayList);
            }
            ((List) arrayList).add(zzgabVar.zzb().name());
        }
        writer.print("[");
        writer.zzb(writer.zza() + 1);
        try {
            if (!linkedHashMap.isEmpty()) {
                try {
                    writer.write(10);
                } catch (Throwable th2) {
                    th = th2;
                    zzbncVar = writer;
                    zzbncVar.zzb(zzbncVar.zza() - 1);
                    throw th;
                }
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                writer.print(str);
                zzbncVar = writer;
                try {
                    CollectionsKt___CollectionsKt.joinTo(list, zzbncVar, (124 & 2) != 0 ? Consistents.SPLIT_DOS : null, (124 & 4) != 0 ? "" : " [", (124 & 8) == 0 ? "]\n" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
                    writer = zzbncVar;
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    zzbncVar.zzb(zzbncVar.zza() - 1);
                    throw th;
                }
            }
            zzbnc zzbncVar2 = writer;
            zzbncVar2.zzb(zzbncVar2.zza() - 1);
            zzbncVar2.println("]");
        } catch (Throwable th4) {
            th = th4;
            zzbncVar = writer;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzepu
    public final void zzb() {
        Job job = this.zzg;
        if (job == null || !job.isActive()) {
            CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
            this.zzh = completableJobJob$default;
            this.zzg = BuildersKt__Builders_commonKt.launch$default(this.zzf, null, null, new zzeqh(this, completableJobJob$default, null), 3, null);
        } else {
            String str = zzi;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Start called when already active.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzepu
    public final void zzc() {
        Job job = this.zzg;
        if (job != null && job.isActive()) {
            Job job2 = this.zzg;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                return;
            }
            return;
        }
        String str = zzi;
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked("Stop called when not active.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzepu
    @WorkerThread
    public final boolean zzd(StatusBarNotification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        return ((Boolean) BuildersKt__BuildersKt.runBlocking$default(null, new zzepy(this, notification, null), 1, null)).booleanValue();
    }
}
