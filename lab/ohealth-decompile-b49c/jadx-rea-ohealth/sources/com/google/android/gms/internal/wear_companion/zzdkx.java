package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
public final class zzdkx implements com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzk {
    final /* synthetic */ zzdlt zza;
    private final boolean zzb;

    public zzdkx(zzdlt zzdltVar, boolean z) {
        this.zza = zzdltVar;
        this.zzb = z;
    }

    @Override // com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzk
    public final List zza(SendChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (!this.zzb) {
            zzdlt zzdltVar = this.zza;
            if (zzdkw.zza[zzdltVar.zzd.zzu().ordinal()] == 1) {
                return CollectionsKt.listOf((Object[]) new com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzi[]{new zzdny(channel, zzdltVar.zzp), new zzdok(channel, zzdltVar.zzp)});
            }
            String strZzb = zzdgx.zzb();
            if (Log.isLoggable(strZzb, 5)) {
                Iterator<String> it = StringsKt.chunked("No auth WebViewCallback for ".concat(String.valueOf(zzdltVar.zzd.zzu().name())), 4064 - strZzb.length()).iterator();
                while (it.hasNext()) {
                    Log.w(strZzb, it.next());
                }
            }
            return null;
        }
        zzdlt zzdltVar2 = this.zza;
        int i = zzdkw.zza[zzdltVar2.zzd.zzu().ordinal()];
        if (i == 1) {
            return CollectionsKt.listOf((Object[]) new com.google.android.libraries.wear.companion.esim.provisioning.odsa.webview.zzi[]{new zzdog(channel, zzdltVar2.zzp, zzdltVar2.zzd), new zzdot(channel, zzdltVar2.zzp, zzdltVar2.zzd)});
        }
        if (i == 2) {
            return CollectionsKt.listOf(new zzdow(channel, zzdltVar2.zzp));
        }
        if (i == 3) {
            return CollectionsKt.listOf(new zzdnr(channel, zzdltVar2.zzp));
        }
        if (i == 4) {
            return CollectionsKt.listOf(new zzdnu(channel, zzdltVar2.zzp));
        }
        String strZzb2 = zzdgx.zzb();
        if (Log.isLoggable(strZzb2, 5)) {
            Iterator<String> it2 = StringsKt.chunked("No subscription WebViewCallback for ".concat(String.valueOf(zzdltVar2.zzd.zzu().name())), 4064 - strZzb2.length()).iterator();
            while (it2.hasNext()) {
                Log.w(strZzb2, it2.next());
            }
        }
        return null;
    }
}
