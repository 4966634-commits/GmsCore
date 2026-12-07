package com.google.android.gms.internal.wear_companion;

import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfvw {
    private final HashMap zza = new HashMap();
    private final HashMap zzb = new HashMap();
    private final HashMap zzc = new HashMap();

    public final void zza(zzfvs node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.zza.put(node, new HashMap());
        this.zzb.put(node, new HashMap());
        this.zzc.put(node, new HashMap());
    }

    public final void zzb(zzfvs node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.zza.remove(node);
        this.zzb.remove(node);
        this.zzc.remove(node);
    }

    public final zzfvz zzc(zzfvs node, int i) {
        Intrinsics.checkNotNullParameter(node, "node");
        Object obj = this.zza.get(node);
        Intrinsics.checkNotNull(obj);
        return (zzfvz) ((HashMap) obj).get(Integer.valueOf(i));
    }

    public final zzfvz zzd(zzfvs node, InetSocketAddress inetAddr) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(inetAddr, "inetAddr");
        Object obj = this.zzb.get(node);
        Intrinsics.checkNotNull(obj);
        return (zzfvz) ((HashMap) obj).get(inetAddr);
    }

    public final zzfvz zze(zzfvs node, InetSocketAddress srcAddress, InetSocketAddress remoteAddress) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(srcAddress, "srcAddress");
        Intrinsics.checkNotNullParameter(remoteAddress, "remoteAddress");
        Object obj = this.zzc.get(node);
        Intrinsics.checkNotNull(obj);
        return (zzfvz) ((HashMap) obj).get(new zzfvu(srcAddress, remoteAddress));
    }

    public final Set zzf(zzfvs node) {
        Set setEmptySet;
        Set setEmptySet2;
        Set setEmptySet3;
        Intrinsics.checkNotNullParameter(node, "node");
        HashMap map = (HashMap) this.zza.get(node);
        if (map == null || (setEmptySet = map.values()) == null) {
            setEmptySet = SetsKt.emptySet();
        }
        HashMap map2 = (HashMap) this.zzb.get(node);
        if (map2 == null || (setEmptySet2 = map2.values()) == null) {
            setEmptySet2 = SetsKt.emptySet();
        }
        HashMap map3 = (HashMap) this.zzc.get(node);
        if (map3 == null || (setEmptySet3 = map3.values()) == null) {
            setEmptySet3 = SetsKt.emptySet();
        }
        return CollectionsKt.union(CollectionsKt.union(setEmptySet, setEmptySet2), setEmptySet3);
    }

    public final void zzg(zzfvz channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        int i = zzfvv.zza[channel.zzd.ordinal()];
        if (i == 1) {
            Object obj = this.zza.get(channel.zza());
            Intrinsics.checkNotNull(obj);
            ((Map) obj).put(Integer.valueOf(channel.zze), channel);
        } else if (i == 2) {
            Object obj2 = this.zzb.get(channel.zza());
            Intrinsics.checkNotNull(obj2);
            ((Map) obj2).put(channel.zzg, channel);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Object obj3 = this.zzc.get(channel.zza());
            Intrinsics.checkNotNull(obj3);
            InetSocketAddress inetSocketAddress = channel.zzf;
            Intrinsics.checkNotNull(inetSocketAddress);
            ((Map) obj3).put(new zzfvu(inetSocketAddress, channel.zzg), channel);
        }
    }

    public final void zzh(zzfvz channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        int i = zzfvv.zza[channel.zzd.ordinal()];
        if (i == 1) {
            Object obj = this.zza.get(channel.zza());
            Intrinsics.checkNotNull(obj);
        } else if (i == 2) {
            Object obj2 = this.zzb.get(channel.zza());
            Intrinsics.checkNotNull(obj2);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Object obj3 = this.zzc.get(channel.zza());
            Intrinsics.checkNotNull(obj3);
            InetSocketAddress inetSocketAddress = channel.zzf;
            Intrinsics.checkNotNull(inetSocketAddress);
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void zzi(zzbnc ipw) {
        Intrinsics.checkNotNullParameter(ipw, "ipw");
        ipw.println("== NodeChannelMap ==");
        ipw.zzb(ipw.zza() + 1);
        try {
            for (Map.Entry entry : this.zza.entrySet()) {
                zzfvs zzfvsVar = (zzfvs) entry.getKey();
                HashMap map = (HashMap) entry.getValue();
                String strZza = zzfvsVar.zza();
                StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 1);
                sb.append(strZza);
                sb.append(":");
                ipw.println(sb.toString());
                ipw.zzb(ipw.zza() + 1);
                try {
                    int size = map.size();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 14);
                    sb2.append("TCP Channels: ");
                    sb2.append(size);
                    ipw.println(sb2.toString());
                    HashMap map2 = (HashMap) this.zzb.get(zzfvsVar);
                    int size2 = map2 != null ? map2.size() : 0;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(size2).length() + 14);
                    sb3.append("UDP Channels: ");
                    sb3.append(size2);
                    ipw.println(sb3.toString());
                    HashMap map3 = (HashMap) this.zzc.get(zzfvsVar);
                    int size3 = map3 != null ? map3.size() : 0;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(size3).length() + 17);
                    sb4.append("UDP_V2 Channels: ");
                    sb4.append(size3);
                    ipw.println(sb4.toString());
                    ipw.zzb(ipw.zza() - 1);
                } catch (Throwable th) {
                    ipw.zzb(ipw.zza() - 1);
                    throw th;
                }
            }
            ipw.zzb(ipw.zza() - 1);
        } catch (Throwable th2) {
            ipw.zzb(ipw.zza() - 1);
            throw th2;
        }
    }
}
