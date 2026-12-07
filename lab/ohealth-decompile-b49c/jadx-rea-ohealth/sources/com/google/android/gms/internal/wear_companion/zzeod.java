package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.protogen.manager.a;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

@SuppressLint({"MissingPermission"})
/* loaded from: classes3.dex */
public final class zzeod implements zzenu {
    private final Context zza;
    private final ConnectivityManager zzb;
    private final a zzc;
    private final zzbmi zzd;
    private final zzboq zze;
    private final zzenx zzf;
    private zzeny zzg;
    private List zzh;

    public zzeod(Context context, ConnectivityManager connectivityManager, a settingManager, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        Intrinsics.checkNotNullParameter(settingManager, "settingManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = context;
        this.zzb = connectivityManager;
        this.zzc = settingManager;
        this.zzd = mainCoroutineDispatcher;
        this.zze = new zzboq(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzeoa
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                this.zza.zzd();
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzenz
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                this.zza.zze();
                return Unit.INSTANCE;
            }
        }, null);
        this.zzf = new zzenx(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzk(zzenr zzenrVar) {
        zzboq zzboqVar = this.zze;
        if (Intrinsics.areEqual(zzenrVar, zzboqVar.zza())) {
            return;
        }
        String str = zzeof.zzb;
        if (Log.isLoggable(str, 4)) {
            new StringBuilder(String.valueOf(zzenrVar).length() + 24);
            Objects.toString(zzenrVar);
            Iterator<String> it = StringsKt.chunked("Network status updated: ".concat(String.valueOf(zzenrVar)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzboqVar.zzb(zzenrVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzl(List list) {
        List list2 = this.zzh;
        if (list2 == null || !Intrinsics.areEqual(list, list2)) {
            String str = zzeof.zzb;
            if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("DNS Servers updated: ".concat(String.valueOf(zzeof.zzc(list))), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            this.zzh = list;
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzd.zza()), null, null, new zzeoc(this, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzenw zzm() {
        zzenv zzenvVar;
        List<InetAddress> listEmptyList;
        ConnectivityManager connectivityManager = this.zzb;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(activeNetwork);
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        LinkProperties linkProperties = connectivityManager.getLinkProperties(activeNetwork);
        if (networkInfo == null || networkCapabilities == null || !networkCapabilities.hasCapability(12)) {
            return new zzenw(zzent.zza, CollectionsKt.emptyList());
        }
        Intrinsics.checkNotNullParameter(networkInfo, "<this>");
        if (networkInfo.isConnected()) {
            int type = networkInfo.getType();
            zzenvVar = type != 0 ? type != 1 ? type != 7 ? type != 9 ? type != 17 ? zzenv.zzi : zzenv.zzf : zzenv.zze : zzenv.zzd : zzenv.zzc : zzenv.zzb;
        } else {
            zzenvVar = zzenv.zza;
        }
        zzens zzensVar = new zzens(zzenvVar, !networkCapabilities.hasCapability(11));
        if (linkProperties == null || (listEmptyList = linkProperties.getDnsServers()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new zzenw(zzensVar, listEmptyList);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenu
    public final ValueStream zza() {
        return this.zze.zzc();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenu
    public final zzenr zzb() {
        return zzm().zza();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenu
    public final List zzc() {
        return zzm().zzb();
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public final void zzd() {
        zzenw zzenwVarZzm = zzm();
        String str = zzeof.zzb;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked(TtmlNode.START, 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzeny zzenyVar = new zzeny(this, zzenwVarZzm.zza());
        this.zzg = zzenyVar;
        this.zzb.registerDefaultNetworkCallback(zzenyVar);
        zzl(zzenwVarZzm.zzb());
        zzk(zzenwVarZzm.zza());
    }

    public final void zze() {
        String str = zzeof.zzb;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("stop", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        ConnectivityManager connectivityManager = this.zzb;
        zzeny zzenyVar = this.zzg;
        if (zzenyVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectivityNetworkCallback");
            zzenyVar = null;
        }
        connectivityManager.unregisterNetworkCallback(zzenyVar);
    }
}
