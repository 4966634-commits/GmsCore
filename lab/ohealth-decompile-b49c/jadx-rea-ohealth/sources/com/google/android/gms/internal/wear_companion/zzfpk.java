package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api.CdmPermissionSyncApi;
import com.google.android.libraries.wear.companion.init.configuration.CdmConfiguration;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfpk implements MessageClient.OnMessageReceivedListener {
    private final WatchApi zza;
    private final CdmConfiguration zzb;
    private final zzcte zzc;

    public zzfpk(WatchApi watchApi, CdmConfiguration cdmConfiguration, zzcte cdmPermissionSyncer) {
        Intrinsics.checkNotNullParameter(watchApi, "watchApi");
        Intrinsics.checkNotNullParameter(cdmConfiguration, "cdmConfiguration");
        Intrinsics.checkNotNullParameter(cdmPermissionSyncer, "cdmPermissionSyncer");
        this.zza = watchApi;
        this.zzb = cdmConfiguration;
        this.zzc = cdmPermissionSyncer;
    }

    @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
    public final void onMessageReceived(MessageEvent messageEvent) {
        Object obj;
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        CdmPermissionSyncApi zza = this.zzb.getZza();
        if (zza == null) {
            String str = zzfpl.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("CDM is not available, unable to do permission sync.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
                return;
            }
            return;
        }
        String sourceNodeId = messageEvent.getSourceNodeId();
        WatchApi watchApi = this.zza;
        Intrinsics.checkNotNull(sourceNodeId);
        Watch watchByPeerId = watchApi.getWatchByPeerId(sourceNodeId);
        if (watchByPeerId == null) {
            String str2 = zzfpl.zza;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Could not find watch with peer ID, unable to do permission sync", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next());
                }
                return;
            }
            return;
        }
        String strOrNull = watchByPeerId.getMacAddress().orNull();
        if (strOrNull == null) {
            String str3 = zzfpl.zza;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it3 = StringsKt.chunked("Missing watch mac address, unable to do permission sync.", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str3, it3.next());
                }
                return;
            }
            return;
        }
        List<CdmPermissionSyncApi.CdmAssociationInfo> associatedDeviceInfo = zza.getAssociatedDeviceInfo();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : associatedDeviceInfo) {
            if (StringsKt.equals(String.valueOf(((CdmPermissionSyncApi.CdmAssociationInfo) obj2).getAddress()), strOrNull, true)) {
                arrayList.add(obj2);
            }
        }
        Iterator it4 = arrayList.iterator();
        if (it4.hasNext()) {
            Object next = it4.next();
            if (it4.hasNext()) {
                int id = ((CdmPermissionSyncApi.CdmAssociationInfo) next).getId();
                while (true) {
                    Object next2 = it4.next();
                    int id2 = ((CdmPermissionSyncApi.CdmAssociationInfo) next2).getId();
                    int i = id < id2 ? id2 : id;
                    if (id < id2) {
                        next = next2;
                    }
                    if (!it4.hasNext()) {
                        break;
                    } else {
                        id = i;
                    }
                }
            }
            obj = next;
        } else {
            obj = null;
        }
        CdmPermissionSyncApi.CdmAssociationInfo cdmAssociationInfo = (CdmPermissionSyncApi.CdmAssociationInfo) obj;
        if (cdmAssociationInfo == null) {
            String str4 = zzfpl.zza;
            if (Log.isLoggable(str4, 6)) {
                Iterator<String> it5 = StringsKt.chunked("Association info was not found, unable to do permission sync.", 4064 - str4.length()).iterator();
                while (it5.hasNext()) {
                    Log.e(str4, it5.next());
                }
                return;
            }
            return;
        }
        String str5 = zzfpl.zza;
        if (Log.isLoggable(str5, 4)) {
            String displayName = cdmAssociationInfo.getDisplayName();
            StringBuilder sb = new StringBuilder(String.valueOf(displayName).length() + 30 + String.valueOf(sourceNodeId).length() + 1);
            sb.append("Started permission sync for ");
            sb.append(displayName);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(sourceNodeId);
            sb.append(".");
            Iterator<String> it6 = StringsKt.chunked(sb.toString(), 4064 - str5.length()).iterator();
            while (it6.hasNext()) {
                Log.i(str5, it6.next());
            }
        }
        this.zzc.zzb(sourceNodeId, cdmAssociationInfo.getId());
    }
}
