package com.google.android.libraries.wear.companion.contacts.impl;

import android.content.Context;
import android.provider.ContactsContract;
import android.util.Log;
import androidx.core.content.ContextCompat;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import com.google.android.gms.internal.wear_companion.zzbib;
import com.google.android.gms.internal.wear_companion.zzbjj;
import com.google.android.gms.internal.wear_companion.zzbmh;
import com.google.android.gms.internal.wear_companion.zzcxc;
import com.google.android.gms.internal.wear_companion.zzcxx;
import com.google.android.gms.internal.wear_companion.zzdsr;
import com.google.android.gms.internal.wear_companion.zzkw;
import com.google.android.libraries.wear.companion.init.configuration.ContactSyncConfiguration;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes4.dex */
public final class zzbj implements zzdsr {
    public static final zzay zza = new zzay(null);
    private final Context zzb;
    private final zzbmh zzc;
    private final zzv zzd;
    private final zzcxc zze;
    private final ContactSyncConfiguration zzf;
    private final WorkManager zzg;
    private final zzbib zzh;
    private final zzcxx zzi;
    private final zzcx zzj;
    private final zzbjj zzk;
    private final zzr zzl;
    private final com.google.android.libraries.wear.companion.setup.status.impl.zzg zzm;

    public zzbj(com.google.android.libraries.wear.companion.setup.status.impl.zzg setupStatusModel, Context context, zzbmh ioCoroutineDispatcher, zzv contactsObserver, zzcxc contactsSyncer, ContactSyncConfiguration contactSyncConfiguration, WorkManager workManager, zzbib capabilityManager, zzcxx contactsRepository, zzcx syncRequestMessageListener, zzbjj dataClient, zzr contactsDataItemListener) {
        Intrinsics.checkNotNullParameter(setupStatusModel, "setupStatusModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(contactsObserver, "contactsObserver");
        Intrinsics.checkNotNullParameter(contactsSyncer, "contactsSyncer");
        Intrinsics.checkNotNullParameter(contactSyncConfiguration, "contactSyncConfiguration");
        Intrinsics.checkNotNullParameter(workManager, "workManager");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(contactsRepository, "contactsRepository");
        Intrinsics.checkNotNullParameter(syncRequestMessageListener, "syncRequestMessageListener");
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        Intrinsics.checkNotNullParameter(contactsDataItemListener, "contactsDataItemListener");
        this.zzm = setupStatusModel;
        this.zzb = context;
        this.zzc = ioCoroutineDispatcher;
        this.zzd = contactsObserver;
        this.zze = contactsSyncer;
        this.zzf = contactSyncConfiguration;
        this.zzg = workManager;
        this.zzh = capabilityManager;
        this.zzi = contactsRepository;
        this.zzj = syncRequestMessageListener;
        this.zzk = dataClient;
        this.zzl = contactsDataItemListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzi() {
        Context context = this.zzb;
        if (ContextCompat.checkSelfPermission(context, "android.permission.READ_CONTACTS") != 0) {
            String str = zzbk.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Need contacts permissions to register ContactsObserver.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = zzbk.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Registering contacts observer.", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        zzv zzvVar = this.zzd;
        context.getContentResolver().unregisterContentObserver(zzvVar);
        context.getContentResolver().registerContentObserver(ContactsContract.RawContacts.CONTENT_URI, true, zzvVar);
    }

    private final void zzj() {
        ContactSyncConfiguration contactSyncConfiguration = this.zzf;
        if (!contactSyncConfiguration.getEnablePeriodicFullSync()) {
            String str = zzbk.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Periodic sync disabled in ContactSyncConfiguration", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc.zza()), null, null, new zzbc(this, null), 3, null);
            return;
        }
        String str2 = zzbk.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Registering periodic contacts sync.", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc.zza()), null, null, new zzbe(this, null), 3, null);
        long periodicFullSyncIntervalDays = contactSyncConfiguration.getPeriodicFullSyncIntervalDays();
        TimeUnit timeUnit = TimeUnit.DAYS;
        PeriodicWorkRequest.Builder builder = new PeriodicWorkRequest.Builder((Class<? extends ListenableWorker>) ContactsSyncPeriodicWorker.class, periodicFullSyncIntervalDays, timeUnit);
        if (contactSyncConfiguration.getRequirePeriodicFullSyncPhoneOnCharging()) {
            builder.setConstraints(new Constraints.Builder().setRequiresCharging(true).build());
        }
        builder.setInitialDelay(contactSyncConfiguration.getPeriodicFullSyncIntervalDays(), timeUnit).setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 30L, TimeUnit.MINUTES);
        this.zzg.enqueueUniquePeriodicWork("ContactSyncPeriodicWorker", ExistingPeriodicWorkPolicy.UPDATE, builder.build());
    }

    private final void zzk() {
        zzcx zzcxVar = this.zzj;
        zzcxVar.zzb();
        zzcxVar.zza();
        String str = zzbk.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Registered sync request message listener.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc.zza()), null, null, new zzbg(this, null), 3, null);
    }

    private final void zzl() {
        if (this.zzf.getEnableTetheredTwoWaySync()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc.zza()), null, null, new zzba(this, null), 3, null);
            return;
        }
        String str = zzbk.zza;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Tethered two-way sync disabled in ContactSyncConfiguration", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc.zza()), null, null, new zzaz(this, null), 3, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        if (!this.zzf.getContactSyncEnabled()) {
            String str = zzbk.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Contact sync disabled in ContactSyncConfiguration", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        zzi();
        zzj();
        zzbi zzbiVar = new zzbi(this);
        zzbib zzbibVar = this.zzh;
        String strZza = zzkw.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
        zzbibVar.zze(strZza, zzbiVar);
        zzbmh zzbmhVar = this.zzc;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzbmhVar.zza()), null, null, new zzbh(zzbiVar, this, null), 3, null);
        zzk();
        zzl();
        FlowKt.launchIn(FlowKt.onEach(this.zzm.zzb(), new zzbb(this, null)), CoroutineScopeKt.CoroutineScope(zzbmhVar.zza()));
    }
}
