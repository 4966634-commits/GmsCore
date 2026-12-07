package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArrayMap;
import com.google.android.gms.wearable.CapabilityClient;
import com.google.android.gms.wearable.CapabilityInfo;
import com.google.android.gms.wearable.DataClient;
import com.google.android.gms.wearable.DataEvent;
import com.google.android.gms.wearable.DataEventBuffer;
import com.google.android.gms.wearable.DataItem;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@SuppressLint({"RestrictedApi"})
/* loaded from: classes3.dex */
public final class zzbin implements CapabilityClient.OnCapabilityChangedListener, DataClient.OnDataChangedListener, MessageClient.OnMessageReceivedListener, MessageClient.RpcService {
    public static final zzbil zza = new zzbil(null);
    private static final String zzh;
    private final Object zzb = new Object();
    private final Set zzc = new CopyOnWriteArraySet();
    private final Map zzd = new ArrayMap();
    private final Map zze = new ArrayMap();
    private final Map zzf = new ArrayMap();
    private final Map zzg = new ArrayMap();

    static {
        String strZzb = zzbne.zzb("ListenerDispatcher");
        zzbni.zzb(strZzb);
        zzh = strZzb;
    }

    private final void zzl(String str, Object obj, Map map) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) map.get(str);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            map.put(str, copyOnWriteArrayList);
        }
        copyOnWriteArrayList.add(obj);
    }

    private final Set zzm(String str) {
        LinkedHashSet linkedHashSet;
        synchronized (this.zzb) {
            linkedHashSet = new LinkedHashSet();
            for (Map.Entry entry : this.zzf.entrySet()) {
                String str2 = (String) entry.getKey();
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) entry.getValue();
                if (StringsKt.startsWith$default(str, str2, false, 2, (Object) null)) {
                    linkedHashSet.addAll(copyOnWriteArrayList);
                }
            }
        }
        return linkedHashSet;
    }

    private final zzbld zzn(String str, String str2) {
        synchronized (this.zzb) {
            zzbld zzbldVar = null;
            for (Map.Entry entry : this.zzg.entrySet()) {
                zzbim zzbimVar = (zzbim) entry.getKey();
                zzbld zzbldVar2 = (zzbld) entry.getValue();
                if (StringsKt.startsWith$default(str, zzbimVar.zzb(), false, 2, (Object) null)) {
                    if (Intrinsics.areEqual(zzbimVar.zza(), str2)) {
                        return zzbldVar2;
                    }
                    if (zzbimVar.zza() == null) {
                        zzbldVar = zzbldVar2;
                    }
                }
            }
            return zzbldVar;
        }
    }

    @Override // com.google.android.gms.wearable.CapabilityClient.OnCapabilityChangedListener, com.google.android.gms.wearable.CapabilityApi.CapabilityListener
    public final void onCapabilityChanged(CapabilityInfo capabilityInfo) {
        Intrinsics.checkNotNullParameter(capabilityInfo, "capabilityInfo");
        String name = capabilityInfo.getName();
        if (name == null) {
            String str = zzh;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("onCapabilityChanged: null capability", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
                return;
            }
            return;
        }
        List list = CollectionsKt.toList(this.zzc);
        String str2 = zzh;
        if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
            int size = list.size();
            StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 34 + name.length());
            sb.append("onCapabilityChanged: ");
            sb.append(size);
            sb.append(" listeners - ");
            sb.append(name);
            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            ((CapabilityClient.OnCapabilityChangedListener) it3.next()).onCapabilityChanged(capabilityInfo);
        }
    }

    @Override // com.google.android.gms.wearable.DataClient.OnDataChangedListener, com.google.android.gms.wearable.DataApi.DataListener
    public final void onDataChanged(DataEventBuffer dataEvents) {
        Intrinsics.checkNotNullParameter(dataEvents, "dataEvents");
        Iterator<DataEvent> it = dataEvents.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            DataEvent next = it.next();
            Uri uri = next.getDataItem().getUri();
            String strConcat = null;
            String strConcat2 = (uri == null || uri.getAuthority() == null || uri.getPath() == null) ? null : String.valueOf(uri.getAuthority()).concat(String.valueOf(uri.getPath()));
            Uri uri2 = next.getDataItem().getUri();
            if (uri2 != null && uri2.getPath() != null) {
                strConcat = "*".concat(String.valueOf(uri2.getPath()));
            }
            if (strConcat2 != null && strConcat != null) {
                Set<zzbir> setPlus = SetsKt.plus(zzk(strConcat2), (Iterable) zzk(strConcat));
                String str = zzh;
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    int size = setPlus.size();
                    DataItem dataItem = next.getDataItem();
                    StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 28 + String.valueOf(dataItem).length() + 13 + strConcat2.length() + 3 + strConcat.length());
                    sb.append("onDataChanged: ");
                    sb.append(size);
                    sb.append(" listeners - ");
                    sb.append(dataItem);
                    sb.append(" with paths: ");
                    sb.append(strConcat2);
                    sb.append(" & ");
                    sb.append(strConcat);
                    Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                    while (it2.hasNext()) {
                        Log.d(str, it2.next());
                    }
                }
                for (zzbir zzbirVar : setPlus) {
                    Intrinsics.checkNotNull(next);
                    zzbirVar.zzb(next);
                }
            }
        }
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        zzbiz zzbizVar = zzbiz.zza;
        String sourceNodeId = messageEvent.getSourceNodeId();
        Intrinsics.checkNotNullExpressionValue(sourceNodeId, "getSourceNodeId(...)");
        String path = messageEvent.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        String strZzb = zzbizVar.zzb(sourceNodeId, path);
        String path2 = messageEvent.getPath();
        Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
        String strZzc = zzbizVar.zzc(path2);
        Set setPlus = SetsKt.plus(zzm(strZzb), (Iterable) zzm(strZzc));
        String str = zzh;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            int size = setPlus.size();
            String path3 = messageEvent.getPath();
            StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 32 + String.valueOf(path3).length() + 13 + strZzb.length() + 5 + strZzc.length());
            sb.append("onMessageReceived: ");
            sb.append(size);
            sb.append(" listeners - ");
            sb.append(path3);
            sb.append(" with paths: ");
            sb.append(strZzb);
            sb.append(" and ");
            sb.append(strZzc);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Iterator it2 = setPlus.iterator();
        while (it2.hasNext()) {
            ((MessageClient.OnMessageReceivedListener) it2.next()).onMessageReceived(messageEvent);
        }
    }

    @Override // com.google.android.gms.wearable.MessageClient.RpcService
    public final nkm onRequest(String nodeId, String path, byte[] request) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(request, "request");
        zzbld zzbldVarZzn = zzn(path, nodeId);
        if (zzbldVarZzn == null) {
            return null;
        }
        return zzbldVarZzn.zza().onRequest(nodeId, path, request);
    }

    public final void zza(String node, String pathPrefix, zzbir listener) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.zzb) {
            zzl(zzbiz.zza.zzb(node, pathPrefix), listener, this.zzd);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void zzb(String node, String path, zzbir listener) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.zzb) {
            zzl(zzbiz.zza.zzb(node, path), listener, this.zze);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean zzc(String node, String path, zzbir listener) {
        boolean zZzj;
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.zzb) {
            zZzj = zzj(zzbiz.zza.zzb(node, path), listener, this.zze);
        }
        return zZzj;
    }

    public final boolean zzd(String node, String pathPrefix, zzbir listener) {
        boolean zZzj;
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.zzb) {
            zZzj = zzj(zzbiz.zza.zzb(node, pathPrefix), listener, this.zzd);
        }
        return zZzj;
    }

    public final void zze(String pathPrefix, zzbld service, String str) {
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(service, "service");
        synchronized (this.zzb) {
        }
    }

    public final void zzf(String pathPrefix, zzbld service, String str) {
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(service, "service");
        synchronized (this.zzb) {
            try {
                zzbim zzbimVar = new zzbim(null, pathPrefix);
                Map map = this.zzg;
                if (Intrinsics.areEqual(map.get(zzbimVar), service)) {
                    map.remove(zzbimVar);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzg(String pathPrefix, MessageClient.OnMessageReceivedListener listener) {
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String strZzc = zzbiz.zza.zzc(pathPrefix);
        synchronized (this.zzb) {
            zzl(strZzc, listener, this.zzf);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean zzh(String pathPrefix, MessageClient.OnMessageReceivedListener listener) {
        boolean zZzj;
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.zzb) {
            zZzj = zzj(zzbiz.zza.zzc(pathPrefix), listener, this.zzf);
        }
        return zZzj;
    }

    public final void zzi(CapabilityClient.OnCapabilityChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.zzc.add(listener);
    }

    @VisibleForTesting
    public final boolean zzj(String pathTag, Object obj, Map listenerMap) {
        Intrinsics.checkNotNullParameter(pathTag, "pathTag");
        Intrinsics.checkNotNullParameter(listenerMap, "listenerMap");
        List list = (List) listenerMap.get(pathTag);
        if (list == null) {
            return false;
        }
        boolean zRemove = list.remove(obj);
        if (list.isEmpty()) {
            listenerMap.remove(pathTag);
        }
        return zRemove;
    }

    @VisibleForTesting
    public final Set zzk(String path) {
        LinkedHashSet linkedHashSet;
        Intrinsics.checkNotNullParameter(path, "path");
        synchronized (this.zzb) {
            try {
                linkedHashSet = new LinkedHashSet();
                for (Map.Entry entry : this.zzd.entrySet()) {
                    String str = (String) entry.getKey();
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) entry.getValue();
                    if (StringsKt.startsWith$default(path, str, false, 2, (Object) null) && !Intrinsics.areEqual(path, str)) {
                        linkedHashSet.addAll(copyOnWriteArrayList);
                    }
                }
                for (Map.Entry entry2 : this.zze.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) entry2.getValue();
                    if (Intrinsics.areEqual(path, str2)) {
                        linkedHashSet.addAll(copyOnWriteArrayList2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return linkedHashSet;
    }
}
