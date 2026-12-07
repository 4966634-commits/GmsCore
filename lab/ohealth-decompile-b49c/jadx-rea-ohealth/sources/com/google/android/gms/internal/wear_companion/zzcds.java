package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.google.android.clockwork.api.common.settings.SyncApi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.calendar.receiver.CalendarSyncBroadcastReceiver;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.google.android.libraries.wear.protogen.manager.a;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzcds implements zzdsr {
    public static final zzcdq zza = new zzcdq(null);
    private final Context zzb;
    private final zzbmi zzc;
    private final com.google.android.libraries.wear.companion.calendar.scheduler.zza zzd;
    private final a zze;
    private final WatchApi zzf;
    private final CalendarSyncBroadcastReceiver zzg;
    private Boolean zzh;
    private Boolean zzi;
    private boolean zzj;
    private final com.google.android.libraries.wear.companion.setup.status.impl.zzg zzk;

    public zzcds(Context context, zzbmi mainCoroutineDispatcher, com.google.android.libraries.wear.companion.calendar.scheduler.zza calendarSyncScheduler, a settingManager, WatchApi watchApi, com.google.android.libraries.wear.companion.setup.status.impl.zzg setupStatusModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(calendarSyncScheduler, "calendarSyncScheduler");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(setupStatusModel, "setupStatusModel");
        this.zzb = context;
        this.zzc = mainCoroutineDispatcher;
        this.zzd = calendarSyncScheduler;
        this.zze = settingManager;
        this.zzf = watchApi;
        this.zzk = setupStatusModel;
        this.zzg = new CalendarSyncBroadcastReceiver();
    }

    private final boolean zzf() {
        Boolean bool = this.zzi;
        Boolean bool2 = Boolean.TRUE;
        return Intrinsics.areEqual(bool, bool2) && Intrinsics.areEqual(this.zzh, bool2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzg(boolean z) {
        if (zzf()) {
            zzh(z);
            return;
        }
        Boolean bool = this.zzi;
        Boolean bool2 = Boolean.FALSE;
        if (Intrinsics.areEqual(bool, bool2) || Intrinsics.areEqual(this.zzh, bool2)) {
            zzi();
            return;
        }
        String str = zzcdt.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Calendar sync status still waiting to be updated.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
    }

    @SuppressLint({"UnprotectedReceiver"})
    private final void zzh(boolean z) {
        String str = zzcdt.zza;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 45);
            sb.append("Scheduling calendar syncing: shouldSyncNow = ");
            sb.append(z);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        com.google.android.libraries.wear.companion.calendar.scheduler.zza zzaVar = this.zzd;
        zzaVar.zzb();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PROVIDER_CHANGED");
        intentFilter.addDataScheme(DataCollection.CONTENT);
        intentFilter.addDataAuthority("com.android.calendar", null);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.intent.action.DATE_CHANGED");
        if (!this.zzj) {
            Context context = this.zzb;
            CalendarSyncBroadcastReceiver calendarSyncBroadcastReceiver = this.zzg;
            ContextCompat.registerReceiver(context, calendarSyncBroadcastReceiver, intentFilter, 2);
            ContextCompat.registerReceiver(context, calendarSyncBroadcastReceiver, intentFilter2, 2);
            this.zzj = true;
        }
        if (z) {
            zzaVar.zza();
        }
    }

    private final void zzi() {
        String str = zzcdt.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Unscheduling Calendar sync", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzd.zzc();
        if (this.zzj) {
            this.zzb.unregisterReceiver(this.zzg);
            this.zzj = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzj(zzcds zzcdsVar, SettingResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Boolean bool = (Boolean) it.getValue();
        if (bool == null) {
            bool = Boolean.TRUE;
        }
        zzcdsVar.zzi = bool;
        String str = zzcdt.zza;
        if (Log.isLoggable(str, 4)) {
            Boolean bool2 = zzcdsVar.zzi;
            new StringBuilder(String.valueOf(bool2).length() + 41);
            Iterator<String> it2 = StringsKt.chunked("Setting updated: calendar sync enabled = ".concat(String.valueOf(bool2)), 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str, it2.next());
            }
        }
        zzcdsVar.zzg(Intrinsics.areEqual(it.getValue(), Boolean.TRUE));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzk(zzcds zzcdsVar, Result result) {
        Object zza2 = result.getZza();
        if (true == (zza2 instanceof com.google.android.libraries.wear.common.result.zza)) {
            zza2 = null;
        }
        Collection collection = (Collection) zza2;
        zzcdsVar.zzh = Boolean.valueOf((collection == null || collection.isEmpty()) ? false : true);
        String str = zzcdt.zza;
        if (Log.isLoggable(str, 4)) {
            Boolean bool = zzcdsVar.zzh;
            new StringBuilder(String.valueOf(bool).length() + 22);
            Iterator<String> it = StringsKt.chunked("Found paired watches: ".concat(String.valueOf(bool)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzcdsVar.zzg(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzl(zzcds zzcdsVar, SettingResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getIsError()) {
            String str = zzcdt.zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Error result received for disabled calendars subscription", 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str, it2.next());
                }
            }
            return Unit.INSTANCE;
        }
        String str2 = zzcdt.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it3 = StringsKt.chunked("Disabled calendars list modified.", 4064 - str2.length()).iterator();
            while (it3.hasNext()) {
                Log.i(str2, it3.next());
            }
        }
        if (zzcdsVar.zzf()) {
            zzcdsVar.zzd.zza();
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        String str = zzcdt.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Observe settings and paired watches list for calendar sync.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        a aVar = this.zze;
        SharedSetting<Boolean> SETTING_CALENDAR_SYNC = SyncApi.SETTING_CALENDAR_SYNC;
        Intrinsics.checkNotNullExpressionValue(SETTING_CALENDAR_SYNC, "SETTING_CALENDAR_SYNC");
        aVar.zzc(SETTING_CALENDAR_SYNC).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzcdp
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzcds.zzj(this.zza, (SettingResult) obj);
            }
        });
        this.zzf.getPairedWatches().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzcdn
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzcds.zzk(this.zza, (Result) obj);
            }
        });
        SharedSetting SETTING_DISABLED_CALENDARS = com.google.android.clockwork.api.common.settings.zzc.zza;
        Intrinsics.checkNotNullExpressionValue(SETTING_DISABLED_CALENDARS, "SETTING_DISABLED_CALENDARS");
        aVar.zzc(SETTING_DISABLED_CALENDARS).subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzcdo
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzcds.zzl(this.zza, (SettingResult) obj);
            }
        });
        FlowKt.launchIn(FlowKt.onEach(this.zzk.zzb(), new zzcdr(this, null)), CoroutineScopeKt.CoroutineScope(this.zzc.zza()));
    }
}
