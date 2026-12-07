package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.companion.watch.ConnectionState;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzdjy implements com.google.android.libraries.wear.companion.esim.provisioning.odsa.fcm.zzc {
    private final WatchApi zza;
    private final zzdks zzb;
    private final zzbmi zzc;
    private StreamDisposable zzd;
    private final Map zze;
    private final zzdmg zzf;

    public zzdjy(WatchApi watchApi, zzdks odsaManager, zzdmg activationEventChannelProvider, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(odsaManager, "odsaManager");
        Intrinsics.checkNotNullParameter(activationEventChannelProvider, "activationEventChannelProvider");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = watchApi;
        this.zzb = odsaManager;
        this.zzf = activationEventChannelProvider;
        this.zzc = mainCoroutineDispatcher;
        this.zze = new HashMap();
    }

    public static /* synthetic */ Unit zzd(final zzdjy zzdjyVar, Result result) {
        Object zza = result.getZza();
        if (Result.m4803isSuccessimpl(zza)) {
            for (final Watch watch : (List) zza) {
                if (watch.isConnected().getCurrentValue() == ConnectionState.BLUETOOTH) {
                    zzdjyVar.zzh(watch);
                } else {
                    zzdjyVar.zze.put(watch.getPeerId(), watch.isConnected().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdju
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Object invoke(Object obj) {
                            return zzdjy.zzf(this.zza, watch, (ConnectionState) obj);
                        }
                    }));
                }
            }
            StreamDisposable streamDisposable = zzdjyVar.zzd;
            if (streamDisposable != null) {
                streamDisposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zze(zzdjy zzdjyVar, Result result) {
        Object zza = result.getZza();
        if (Result.m4803isSuccessimpl(zza)) {
            Iterator it = ((List) zza).iterator();
            while (it.hasNext()) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzdjyVar.zzc.zza()), null, null, new zzdjx((Watch) it.next(), zzdjyVar, null), 3, null);
            }
            StreamDisposable streamDisposable = zzdjyVar.zzd;
            if (streamDisposable != null) {
                streamDisposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zzf(zzdjy zzdjyVar, Watch watch, ConnectionState connectionState) {
        Intrinsics.checkNotNullParameter(connectionState, "connectionState");
        if (connectionState == ConnectionState.BLUETOOTH) {
            zzdjyVar.zzh(watch);
            StreamDisposable streamDisposable = (StreamDisposable) zzdjyVar.zze.get(watch.getPeerId());
            if (streamDisposable != null) {
                streamDisposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    private final void zzh(Watch watch) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc.zza()), null, null, new zzdjw(watch, this, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.fcm.zzc
    public final void zza(String str) {
        Intrinsics.checkNotNullParameter("", "message");
        String[] strArr = zzdjz.zza;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str2 : StringsKt.chunked("Push notification ", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.i(strArr[0], sb.toString());
            }
        }
        StreamDisposable streamDisposable = this.zzd;
        if (streamDisposable != null) {
            streamDisposable.dispose();
        }
        Iterator it = this.zze.entrySet().iterator();
        while (it.hasNext()) {
            StreamDisposable streamDisposable2 = (StreamDisposable) ((Map.Entry) it.next()).getValue();
            if (streamDisposable2 != null) {
                streamDisposable2.dispose();
            }
        }
        this.zzd = this.zza.getPairedWatches().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdjv
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzdjy.zzd(this.zza, (Result) obj);
            }
        });
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.fcm.zzc
    public final void zzb() {
        String[] strArr = zzdjz.zza;
        if (Log.isLoggable(strArr[0], 3)) {
            for (String str : StringsKt.chunked("refresh push tokens", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        StreamDisposable streamDisposable = this.zzd;
        if (streamDisposable != null) {
            streamDisposable.dispose();
        }
        this.zzd = this.zza.getPairedWatches().subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdjt
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzdjy.zze(this.zza, (Result) obj);
            }
        });
    }
}
