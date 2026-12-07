package com.google.android.libraries.wear.companion.communication.wearable.wls;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbin;
import com.google.android.gms.internal.wear_companion.zzcri;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzjxg;
import com.google.android.gms.wearable.CapabilityInfo;
import com.google.android.gms.wearable.DataEventBuffer;
import com.google.android.gms.wearable.DataItemBuffer;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.gms.wearable.Node;
import com.google.android.gms.wearable.WearableListenerService;
import com.oplus.aiunit.vision.nkm;
import com.oplus.weatherservicesdk.model.SecureSettingsData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R(\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/google/android/libraries/wear/companion/communication/wearable/wls/AppProcessWearableListenerService;", "Lcom/google/android/gms/wearable/WearableListenerService;", "<init>", "()V", "", "onCreate", "Lcom/google/android/gms/wearable/CapabilityInfo;", "capabilityInfo", "onCapabilityChanged", "(Lcom/google/android/gms/wearable/CapabilityInfo;)V", "Lcom/google/android/gms/wearable/MessageEvent;", "messageEvent", "onMessageReceived", "(Lcom/google/android/gms/wearable/MessageEvent;)V", "Lcom/google/android/gms/wearable/DataEventBuffer;", "dataEvents", "onDataChanged", "(Lcom/google/android/gms/wearable/DataEventBuffer;)V", "", "nodeId", "Lcom/google/android/gms/wearable/DataItemBuffer;", "archive", "onNodeMigrated", "(Ljava/lang/String;Lcom/google/android/gms/wearable/DataItemBuffer;)V", "path", "", "request", "Lcom/oplus/aiunit/vision/nkm;", "onRequest", "(Ljava/lang/String;Ljava/lang/String;[B)Lcom/oplus/aiunit/vision/nkm;", "Lcom/google/android/libraries/wear/common/communication/wearable/common/ListenerDispatcher;", "dispatcher", "Lcom/google/android/libraries/wear/common/communication/wearable/common/ListenerDispatcher;", "getDispatcher", "()Lcom/google/android/libraries/wear/common/communication/wearable/common/ListenerDispatcher;", "setDispatcher", "(Lcom/google/android/libraries/wear/common/communication/wearable/common/ListenerDispatcher;)V", "Lcom/oplus/aiunit/vision/v2f;", "Lcom/google/android/libraries/wear/companion/communication/wearable/node/migration/NodeMigrationManager;", "migrationManagerProvider", "Lcom/oplus/aiunit/vision/v2f;", "getMigrationManagerProvider", "()Lcom/oplus/aiunit/vision/v2f;", "setMigrationManagerProvider", "(Lcom/oplus/aiunit/vision/v2f;)V", "ServiceSubcomponent", "java.com.google.android.libraries.wear.companion.communication.wearable.wls_wls"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AppProcessWearableListenerService extends WearableListenerService {
    public zzbin zza;
    public zzjxg zzb;

    @Override // com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.CapabilityApi.CapabilityListener
    public final void onCapabilityChanged(CapabilityInfo capabilityInfo) {
        Intrinsics.checkNotNullParameter(capabilityInfo, "capabilityInfo");
        String[] strArr = zzc.zza;
        if (Log.isLoggable(strArr[0], 2)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String name = capabilityInfo.getName();
            Set<Node> nodes = capabilityInfo.getNodes();
            Intrinsics.checkNotNullExpressionValue(nodes, "getNodes(...)");
            Set<Node> set = nodes;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((Node) it.next()).getId());
            }
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 22 + arrayList.toString().length());
            sb.append("onCapabilityChanged: ");
            sb.append(name);
            sb.append(" ");
            sb.append(arrayList);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.v(strArr[0], sb2.toString());
            }
        }
        zzi().onCapabilityChanged(capabilityInfo);
    }

    @Override // com.google.android.gms.wearable.WearableListenerService, android.app.Service
    public final void onCreate() {
        zzdss zzdssVar;
        String[] strArr = zzc.zza;
        if (Log.isLoggable(strArr[0], 2)) {
            for (String str : StringsKt.chunked("onCreate()", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.v(strArr[0], sb.toString());
            }
        }
        super.onCreate();
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(AppProcessWearableListenerService.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
    }

    @Override // com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.DataApi.DataListener
    public final void onDataChanged(DataEventBuffer dataEvents) {
        Intrinsics.checkNotNullParameter(dataEvents, "dataEvents");
        String[] strArr = zzc.zza;
        if (Log.isLoggable(strArr[0], 2)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int count = dataEvents.getCount();
            StringBuilder sb = new StringBuilder(String.valueOf(count).length() + 22);
            sb.append("onDataChanged: ");
            sb.append(count);
            sb.append(" events");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.v(strArr[0], sb2.toString());
            }
        }
        zzi().onDataChanged(dataEvents);
    }

    @Override // com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        String[] strArr = zzc.zza;
        if (Log.isLoggable(strArr[0], 2)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String sourceNodeId = messageEvent.getSourceNodeId();
            int requestId = messageEvent.getRequestId();
            String path = messageEvent.getPath();
            int length2 = String.valueOf(sourceNodeId).length();
            StringBuilder sb = new StringBuilder(length2 + 21 + String.valueOf(requestId).length() + 1 + String.valueOf(path).length());
            sb.append("onMessageReceived: ");
            sb.append(sourceNodeId);
            sb.append(SecureSettingsData.SEPARATOR);
            sb.append(requestId);
            sb.append(" ");
            sb.append(path);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.v(strArr[0], sb2.toString());
            }
        }
        zzi().onMessageReceived(messageEvent);
    }

    @Override // com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.NodeClient.OnNodeMigratedListener
    public final void onNodeMigrated(String nodeId, DataItemBuffer archive) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(archive, "archive");
        String[] strArr = zzc.zza;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int count = archive.getCount();
            StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 19 + String.valueOf(count).length() + 11);
            sb.append("onNodeMigrated: ");
            sb.append(nodeId);
            sb.append(" - ");
            sb.append(count);
            sb.append(" data items");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        zzjxg zzjxgVar = this.zzb;
        if (zzjxgVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("migrationManagerProvider");
            zzjxgVar = null;
        }
        ((zzcri) zzjxgVar).zzb().zza(nodeId, archive);
    }

    @Override // com.google.android.gms.wearable.WearableListenerService, com.google.android.gms.wearable.MessageClient.RpcService
    public final nkm onRequest(String nodeId, String path, byte[] request) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(request, "request");
        String[] strArr = zzc.zza;
        if (Log.isLoggable(strArr[0], 2)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 13 + String.valueOf(path).length());
            sb.append("onRequest: ");
            sb.append(nodeId);
            sb.append(SecureSettingsData.SEPARATOR);
            sb.append(path);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.v(strArr[0], sb2.toString());
            }
        }
        return zzi().onRequest(nodeId, path, request);
    }

    public final zzbin zzi() {
        zzbin zzbinVar = this.zza;
        if (zzbinVar != null) {
            return zzbinVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
        return null;
    }
}
