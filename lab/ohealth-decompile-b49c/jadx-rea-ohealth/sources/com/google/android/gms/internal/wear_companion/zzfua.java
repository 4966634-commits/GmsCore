package com.google.android.gms.internal.wear_companion;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzfua implements zzfsf {
    public static final zzftx zza = new zzftx(null);
    private static final List zzf = CollectionsKt.listOf((Object[]) new String[]{"8.8.8.8", "8.8.4.4"});
    private final CoroutineDispatcher zzb;
    private final zzbpj zzc;
    private final zzenu zzd;
    private final CoroutineScope zze;

    public zzfua(CoroutineDispatcher dispatcher, zzbpj eventLogger, zzenu networkStatusMonitor) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(networkStatusMonitor, "networkStatusMonitor");
        this.zzb = dispatcher;
        this.zzc = eventLogger;
        this.zzd = networkStatusMonitor;
        this.zze = CoroutineScopeKt.CoroutineScope(dispatcher);
    }

    public static final /* synthetic */ boolean zzd(zzfua zzfuaVar) {
        List listZzc = zzfuaVar.zzd.zzc();
        if ((listZzc instanceof Collection) && listZzc.isEmpty()) {
            return false;
        }
        Iterator it = listZzc.iterator();
        while (it.hasNext()) {
            if (((InetAddress) it.next()) instanceof Inet6Address) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzixm zzf(InetAddress inetAddress) {
        List listZzc = this.zzd.zzc();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzc, 10));
        Iterator it = listZzc.iterator();
        while (it.hasNext()) {
            arrayList.add(((InetAddress) it.next()).getHostAddress());
        }
        if (arrayList.contains(inetAddress.getHostAddress())) {
            return zzixm.DNS_SERVER_COMPANION_DEFAULT;
        }
        List list = zzf;
        String hostAddress = inetAddress.getHostAddress();
        if (hostAddress == null) {
            hostAddress = "";
        }
        return list.contains(hostAddress) ? zzixm.DNS_SERVER_WATCH_DEFAULT : zzixm.DEST_ADDRESS_TYPE_OTHER;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfsf
    public final void zza(InetAddress destAddress, Exception exc) {
        Intrinsics.checkNotNullParameter(destAddress, "destAddress");
        BuildersKt__Builders_commonKt.launch$default(this.zze, null, null, new zzftz(this, destAddress, exc, null), 3, null);
    }
}
