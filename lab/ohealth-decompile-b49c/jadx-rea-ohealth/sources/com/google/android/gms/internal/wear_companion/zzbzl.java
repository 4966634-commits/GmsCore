package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.common.stream.ValueStream;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbzl implements zzbzb {
    public static final zzbzj zza = new zzbzj(null);
    private static final String zze;
    private final Context zzb;
    private final zzboq zzc;
    private final zzbzk zzd;

    static {
        String strZzb = zzbne.zzb("BluetoothStatusMonitor");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzbzl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzb = context;
        this.zzc = new zzboq(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbzi
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                this.zza.zzc();
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbzh
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                this.zza.zzd();
                return Unit.INSTANCE;
            }
        }, null);
        this.zzd = new zzbzk(this);
    }

    private final zzbza zzg() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        Intrinsics.checkNotNull(defaultAdapter);
        return defaultAdapter.isEnabled() ? zzbza.zzb : zzbza.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbzb
    public final ValueStream zza() {
        return this.zzc.zzc();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbzb
    public final zzbza zzb() {
        return zzg();
    }

    @SuppressLint({"MissingPermission"})
    public final void zzc() {
        String str = zze;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked(TtmlNode.START, 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzb.registerReceiver(this.zzd, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
        this.zzc.zzb(zzg());
    }

    public final void zzd() {
        String str = zze;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("stop", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        this.zzb.unregisterReceiver(this.zzd);
    }
}
