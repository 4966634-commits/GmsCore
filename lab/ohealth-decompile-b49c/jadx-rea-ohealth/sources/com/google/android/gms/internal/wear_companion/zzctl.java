package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.ChannelClient;
import com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api.CdmPermissionSyncApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzctl extends ChannelClient.ChannelCallback {
    final /* synthetic */ Ref.BooleanRef zza;
    final /* synthetic */ ChannelClient.Channel zzb;
    final /* synthetic */ CdmPermissionSyncApi zzc;
    final /* synthetic */ int zzd;

    public zzctl(Ref.BooleanRef booleanRef, ChannelClient.Channel channel, CdmPermissionSyncApi cdmPermissionSyncApi, int i) {
        this.zza = booleanRef;
        this.zzb = channel;
        this.zzc = cdmPermissionSyncApi;
        this.zzd = i;
    }

    @Override // com.google.android.gms.wearable.ChannelClient.ChannelCallback
    public final void onChannelClosed(ChannelClient.Channel channel, int i, int i2) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (this.zza.element || this.zzb != channel) {
            return;
        }
        try {
            String[] strArr = zzcts.zzg;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("Channel closed, detaching the data transport", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            this.zzc.detachSystemDataTransport(this.zzd);
        } catch (Exception e) {
            String[] strArr2 = zzcts.zzg;
            if (Log.isLoggable(strArr2[0], 5)) {
                for (String str3 : StringsKt.chunked("Failed to detach data transport", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.w(strArr2[0], sb2.toString(), e);
                }
            }
        }
    }
}
