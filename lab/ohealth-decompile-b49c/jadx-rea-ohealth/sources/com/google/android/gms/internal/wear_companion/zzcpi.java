package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.wearable.ChannelClient;
import com.google.android.gms.wearable.Node;
import com.google.android.gms.wearable.NodeClient;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.nkm;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzcpi implements zzcow {
    public static final zzcpf zza = new zzcpf(null);
    private static final String zzr;
    private final String zzb;
    private final zzcox zzc;
    private final NodeClient zzd;
    private final ChannelClient zze;
    private final CoroutineDispatcher zzf;
    private final CoroutineDispatcher zzg;
    private zzcoy zzh;
    private zzcoz zzi;
    private ChannelClient.Channel zzj;
    private boolean zzk;
    private String zzl;
    private zzbpg zzm;
    private final zzcph zzn;
    private final zzcpg zzo;
    private final lfd zzp;
    private final NodeClient.OnConnectedNodesListener zzq;

    static {
        String strZzb = zzbne.zzb("ChannelIOProvider");
        zzbni.zzb(strZzb);
        zzr = strZzb;
    }

    public zzcpi(String channelPath, zzcox parser, NodeClient nodeClient, ChannelClient channelClient, CoroutineDispatcher mainDispatcher, CoroutineDispatcher blockingDispatcher) {
        Intrinsics.checkNotNullParameter(channelPath, "channelPath");
        Intrinsics.checkNotNullParameter(parser, "parser");
        Intrinsics.checkNotNullParameter(nodeClient, "nodeClient");
        Intrinsics.checkNotNullParameter(channelClient, "channelClient");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        this.zzb = channelPath;
        this.zzc = parser;
        this.zzd = nodeClient;
        this.zze = channelClient;
        this.zzf = mainDispatcher;
        this.zzg = blockingDispatcher;
        this.zzn = new zzcph(this);
        this.zzo = new zzcpg(this);
        this.zzp = new lfd() { // from class: com.google.android.gms.internal.wear_companion.zzcpe
            @Override // com.oplus.aiunit.vision.lfd
            public final /* synthetic */ void onComplete(nkm nkmVar) {
                zzcpi.zzf(this.zza, nkmVar);
            }
        };
        this.zzq = new NodeClient.OnConnectedNodesListener() { // from class: com.google.android.gms.internal.wear_companion.zzcpa
            @Override // com.google.android.gms.wearable.NodeClient.OnConnectedNodesListener, com.google.android.gms.wearable.zzs
            public final /* synthetic */ void onConnectedNodes(List list) {
                zzcpi.zzg(this.zza, list);
            }
        };
    }

    public static /* synthetic */ void zzf(zzcpi zzcpiVar, nkm task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.p()) {
            zzcpiVar.zzo("getConnectedNodes task failed");
            return;
        }
        Object objL = task.l();
        Intrinsics.checkNotNullExpressionValue(objL, "getResult(...)");
        zzcpiVar.zzk((List) objL);
    }

    public static /* synthetic */ void zzg(zzcpi zzcpiVar, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        zzcpiVar.zzk(it);
    }

    private final void zzk(List list) {
        String str = zzr;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("onConnectedNodes", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Node node = (Node) it2.next();
            String id = node.getId();
            String str2 = this.zzl;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("remoteNodeId");
                str2 = null;
            }
            if (TextUtils.equals(id, str2)) {
                if (node.isNearby()) {
                    if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                        Iterator<String> it3 = StringsKt.chunked("node present and nearby", 4064 - str.length()).iterator();
                        while (it3.hasNext()) {
                            Log.d(str, it3.next());
                        }
                    }
                } else {
                    if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                        Iterator<String> it4 = StringsKt.chunked("node present, but not nearby", 4064 - str.length()).iterator();
                        while (it4.hasNext()) {
                            Log.d(str, it4.next());
                        }
                    }
                }
                if (this.zzk) {
                    return;
                }
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    Iterator<String> it5 = StringsKt.chunked("present and not active. connecting", 4064 - str.length()).iterator();
                    while (it5.hasNext()) {
                        Log.d(str, it5.next());
                    }
                }
                zzl();
                return;
            }
        }
        if (this.zzk) {
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it6 = StringsKt.chunked("not present and active. handling connection lost", 4064 - str.length()).iterator();
                while (it6.hasNext()) {
                    Log.d(str, it6.next());
                }
            }
            zzq("node not present anymore");
        }
    }

    private final void zzl() {
        String str = zzr;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("connect", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        if (this.zzk) {
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it2 = StringsKt.chunked("tried to connect while already connecting or connected", 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str, it2.next());
                }
                return;
            }
            return;
        }
        this.zzk = true;
        ChannelClient channelClient = this.zze;
        String str2 = this.zzl;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteNodeId");
            str2 = null;
        }
        channelClient.openChannel(str2, this.zzb).b(new lfd() { // from class: com.google.android.gms.internal.wear_companion.zzcpb
            @Override // com.oplus.aiunit.vision.lfd
            public final /* synthetic */ void onComplete(nkm nkmVar) {
                zzcpi.zzr(this.zza, nkmVar);
            }
        });
    }

    private final void zzm(final ChannelClient.Channel channel) {
        if (!this.zzk) {
            String str = zzr;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("handleChannel but not active", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = zzr;
        if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("handleChannel", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
        this.zzj = channel;
        ChannelClient channelClient = this.zze;
        channelClient.registerChannelCallback(this.zzo);
        if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
            Iterator<String> it3 = StringsKt.chunked("getting input stream", 4064 - str2.length()).iterator();
            while (it3.hasNext()) {
                Log.d(str2, it3.next());
            }
        }
        channelClient.getInputStream(channel).b(new lfd() { // from class: com.google.android.gms.internal.wear_companion.zzcpc
            @Override // com.oplus.aiunit.vision.lfd
            public final /* synthetic */ void onComplete(nkm nkmVar) {
                zzcpi.zzt(this.zza, channel, nkmVar);
            }
        });
    }

    private final void zzn(InputStream inputStream, OutputStream outputStream) {
        if (!this.zzk) {
            String str = zzr;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("handleStreamsReady but not active", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = zzr;
        if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("handleStreamsReady", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
        zzcox zzcoxVar = this.zzc;
        zzcph zzcphVar = this.zzn;
        CoroutineDispatcher coroutineDispatcher = this.zzf;
        CoroutineDispatcher coroutineDispatcher2 = this.zzg;
        zzcov zzcovVar = new zzcov(new zzcpp(zzcoxVar, inputStream, zzcphVar, coroutineDispatcher, coroutineDispatcher2), new zzcpu(outputStream, zzcphVar, coroutineDispatcher, coroutineDispatcher2));
        this.zzh = zzcovVar.zza();
        this.zzi = zzcovVar.zzb();
        zzbpg zzbpgVar = this.zzm;
        if (zzbpgVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ioResultStream");
            zzbpgVar = null;
        }
        zzbpgVar.zzb(Result.m4794boximpl(zzcovVar));
    }

    private final void zzo(String str) {
        if (!this.zzk) {
            String str2 = zzr;
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                Iterator<String> it = StringsKt.chunked("error received while not active: ".concat(str), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str2, it.next());
                }
                return;
            }
            return;
        }
        String str3 = zzr;
        if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
            Iterator<String> it2 = StringsKt.chunked("handleInitError: ".concat(str), 4064 - str3.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str3, it2.next());
            }
        }
        zzbpg zzbpgVar = this.zzm;
        if (zzbpgVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ioResultStream");
            zzbpgVar = null;
        }
        zzbpgVar.zzb(Result.m4794boximpl(Result.INSTANCE.createFailure(zzcou.zza)));
        zzb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzp(ChannelClient.Channel channel, String str, int i, int i2) {
        String str2 = zzr;
        if (Log.isLoggable(str2, 5)) {
            StringBuilder sb = new StringBuilder(str.length() + 25 + String.valueOf(i).length() + 3 + String.valueOf(i2).length() + 1);
            sb.append("handleDisconnectError: ");
            sb.append(str);
            sb.append(" (");
            sb.append(i);
            sb.append(" - ");
            sb.append(i2);
            sb.append(")");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.w(str2, it.next());
            }
        }
        if (Intrinsics.areEqual(channel, this.zzj)) {
            zzq("");
            return;
        }
        if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("error related to a different channel", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzq(String str) {
        if (!this.zzk) {
            String str2 = zzr;
            if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
                Iterator<String> it = StringsKt.chunked("error received while not active: ".concat(str), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str2, it.next());
                }
                return;
            }
            return;
        }
        String str3 = zzr;
        if (Log.isLoggable(str3, 5)) {
            Iterator<String> it2 = StringsKt.chunked("handleConnectionError: ".concat(str), 4064 - str3.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str3, it2.next());
            }
        }
        zzbpg zzbpgVar = this.zzm;
        if (zzbpgVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ioResultStream");
            zzbpgVar = null;
        }
        zzbpgVar.zzb(Result.m4794boximpl(Result.INSTANCE.createFailure(zzcou.zzb)));
        zzb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzr(zzcpi zzcpiVar, nkm task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.p()) {
            zzcpiVar.zzo("failed to open channel to remote node");
            return;
        }
        String str = zzr;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("successfully connected to remote server", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Object objL = task.l();
        Intrinsics.checkNotNullExpressionValue(objL, "getResult(...)");
        zzcpiVar.zzm((ChannelClient.Channel) objL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzs(zzcpi zzcpiVar, InputStream inputStream, nkm outputStreamTask) {
        Intrinsics.checkNotNullParameter(outputStreamTask, "outputStreamTask");
        if (!outputStreamTask.p()) {
            zzcpiVar.zzo("failed to get output stream");
            return;
        }
        String str = zzr;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("got output stream", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Intrinsics.checkNotNull(inputStream);
        Object objL = outputStreamTask.l();
        Intrinsics.checkNotNullExpressionValue(objL, "getResult(...)");
        zzcpiVar.zzn(inputStream, (OutputStream) objL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzt(final zzcpi zzcpiVar, ChannelClient.Channel channel, nkm inputStreamTask) {
        Intrinsics.checkNotNullParameter(inputStreamTask, "inputStreamTask");
        if (!inputStreamTask.p()) {
            zzcpiVar.zzo("failed to get input stream");
            return;
        }
        String str = zzr;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("got inputStream, getting output stream", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        final InputStream inputStream = (InputStream) inputStreamTask.l();
        zzcpiVar.zze.getOutputStream(channel).b(new lfd() { // from class: com.google.android.gms.internal.wear_companion.zzcpd
            @Override // com.oplus.aiunit.vision.lfd
            public final /* synthetic */ void onComplete(nkm nkmVar) {
                zzcpi.zzs(this.zza, inputStream, nkmVar);
            }
        });
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcow
    @SuppressLint({"RestrictedApi"})
    public final ValueStream zza(String remoteNodeId) {
        Intrinsics.checkNotNullParameter(remoteNodeId, "remoteNodeId");
        String str = zzr;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("acquire, reset state", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzb();
        this.zzl = remoteNodeId;
        zzbpg zzbpgVar = null;
        this.zzm = new zzbpg(null);
        NodeClient nodeClient = this.zzd;
        nodeClient.getConnectedNodes().b(this.zzp);
        nodeClient.addConnectedNodesListener(this.zzq);
        zzbpg zzbpgVar2 = this.zzm;
        if (zzbpgVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ioResultStream");
        } else {
            zzbpgVar = zzbpgVar2;
        }
        return zzbpgVar.zzc();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcow
    @SuppressLint({"RestrictedApi"})
    public final void zzb() {
        String str = zzr;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("close", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        this.zzd.removeConnectedNodesListener(this.zzq);
        if (!this.zzk) {
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it2 = StringsKt.chunked("already closed", 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str, it2.next());
                }
                return;
            }
            return;
        }
        try {
            zzcoy zzcoyVar = this.zzh;
            if (zzcoyVar != null) {
                zzcoyVar.close();
            }
        } catch (IOException e) {
            String str2 = zzr;
            if (Log.isLoggable(str2, 5)) {
                Iterator<String> it3 = StringsKt.chunked("Exception closing stream reader", 4064 - str2.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str2, it3.next(), e);
                }
            }
        }
        try {
            zzcoz zzcozVar = this.zzi;
            if (zzcozVar != null) {
                zzcozVar.close();
            }
        } catch (IOException e2) {
            String str3 = zzr;
            if (Log.isLoggable(str3, 5)) {
                Iterator<String> it4 = StringsKt.chunked("Exception closing stream writer", 4064 - str3.length()).iterator();
                while (it4.hasNext()) {
                    Log.w(str3, it4.next(), e2);
                }
            }
        }
        if (this.zzj != null) {
            ChannelClient channelClient = this.zze;
            channelClient.unregisterChannelCallback(this.zzo);
            String str4 = zzr;
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                Iterator<String> it5 = StringsKt.chunked("closing channel", 4064 - str4.length()).iterator();
                while (it5.hasNext()) {
                    Log.d(str4, it5.next());
                }
            }
            ChannelClient.Channel channel = this.zzj;
            Intrinsics.checkNotNull(channel);
            channelClient.close(channel);
            this.zzj = null;
        }
        this.zzk = false;
    }

    public final boolean zzc() {
        return this.zzk;
    }
}
