package com.google.android.libraries.wear.companion.contacts.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbib;
import com.google.android.gms.internal.wear_companion.zzbjj;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzcxc;
import com.google.android.gms.internal.wear_companion.zziy;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes4.dex */
public final class zzr {
    private static final zzm zza = new zzm(null);
    private static final String zzg;
    private final zzbjj zzb;
    private final zzbib zzc;
    private final zzcxc zzd;
    private final CoroutineDispatcher zze;
    private Set zzf;

    static {
        String strZzb = zzbne.zzb("ContactsDataItemLstnr");
        zzbni.zzb(strZzb);
        zzg = strZzb;
    }

    public zzr(zzbjj dataClient, zzbib capabilityManager, zzcxc contactsSyncer, CoroutineDispatcher backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(contactsSyncer, "contactsSyncer");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.zzb = dataClient;
        this.zzc = capabilityManager;
        this.zzd = contactsSyncer;
        this.zze = backgroundDispatcher;
        this.zzf = SetsKt.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzi() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze), null, null, new zzn(this, null), 3, null);
    }

    public final Set zza() {
        return this.zzf;
    }

    public final void zzb(Set set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.zzf = set;
    }

    public final void zzc() {
        zzp zzpVar = new zzp(this);
        String str = zzg;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Registering contacts data item listener.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzb.zza("*", "/contacts3/contact/", zzpVar);
        zzq zzqVar = new zzq(this);
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Registering WCS tethered 2-way sync capability listener.", 4064 - str.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str, it2.next());
            }
        }
        zzbib zzbibVar = this.zzc;
        String strZza = zziy.zzd.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
        zzbibVar.zze(strZza, zzqVar);
        zzi();
    }
}
