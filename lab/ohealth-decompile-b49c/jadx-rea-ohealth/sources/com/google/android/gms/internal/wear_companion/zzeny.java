package com.google.android.gms.internal.wear_companion;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.util.Log;
import java.net.InetAddress;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzeny extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ zzeod zza;
    private zzenr zzb;
    private final String[] zzc;

    public zzeny(zzeod zzeodVar, zzenr status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.zza = zzeodVar;
        this.zzb = status;
        this.zzc = zzbni.zza(zzeof.zzb, "[NetworkCallback]");
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(capabilities, "<this>");
        zzenv zzenvVar = !capabilities.hasCapability(12) ? zzenv.zza : capabilities.hasTransport(0) ? zzenv.zzb : capabilities.hasTransport(1) ? zzenv.zzc : capabilities.hasTransport(2) ? zzenv.zzd : capabilities.hasTransport(3) ? zzenv.zze : capabilities.hasTransport(4) ? zzenv.zzf : capabilities.hasTransport(5) ? zzenv.zzg : capabilities.hasTransport(6) ? zzenv.zzh : zzenv.zzi;
        boolean z = !capabilities.hasCapability(11);
        if (this.zzb.zza() == zzenvVar && this.zzb.zzb() == z) {
            return;
        }
        String[] strArr = this.zzc;
        String str = strArr[0];
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(zzenvVar).length() + 44 + String.valueOf(z).length() + 1);
            sb.append("Capabilities changed (networkType=");
            sb.append(zzenvVar);
            sb.append(", metered=");
            sb.append(z);
            sb.append(")");
            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                String str3 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.d(strArr[0], sb2.toString());
            }
        }
        zzenr zzensVar = zzenvVar == zzenv.zza ? zzent.zza : new zzens(zzenvVar, z);
        this.zzb = zzensVar;
        this.zza.zzk(zzensVar);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(linkProperties, "linkProperties");
        List<InetAddress> dnsServers = linkProperties.getDnsServers();
        Intrinsics.checkNotNullExpressionValue(dnsServers, "getDnsServers(...)");
        this.zza.zzl(dnsServers);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        String[] strArr = this.zzc;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Network lost", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        zzent zzentVar = zzent.zza;
        this.zzb = zzentVar;
        this.zza.zzk(zzentVar);
    }
}
