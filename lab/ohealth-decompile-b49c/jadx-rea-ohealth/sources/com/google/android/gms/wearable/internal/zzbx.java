package com.google.android.gms.wearable.internal;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.Channel;
import com.google.android.gms.wearable.ChannelClient;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.prg;
import com.oplus.aiunit.vision.twa;
import com.oplus.aiunit.vision.uwa;
import com.oplus.aiunit.vision.yug;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public final class zzbx extends ChannelClient {
    public static final /* synthetic */ int zza = 0;
    private final zzbo zzb;

    public zzbx(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, aVar);
        this.zzb = new zzbo();
    }

    private static zzck zzc(@NonNull ChannelClient.Channel channel) {
        ise.m(channel, "channel must not be null");
        return (zzck) channel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzck zzd(@NonNull Channel channel) {
        ise.m(channel, "channel must not be null");
        return (zzck) channel;
    }

    @Override // com.google.android.gms.wearable.ChannelClient
    public final nkm<Void> close(@NonNull ChannelClient.Channel channel) {
        zzck zzckVarZzc = zzc(channel);
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.b(cVarAsGoogleApiClient.a(new zzcb(zzckVarZzc, cVarAsGoogleApiClient)));
    }

    @Override // com.google.android.gms.wearable.ChannelClient
    public final nkm<InputStream> getInputStream(@NonNull ChannelClient.Channel channel) {
        zzck zzckVarZzc = zzc(channel);
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.a(cVarAsGoogleApiClient.a(new zzcd(zzckVarZzc, cVarAsGoogleApiClient)), zzbp.zza);
    }

    @Override // com.google.android.gms.wearable.ChannelClient
    public final nkm<OutputStream> getOutputStream(@NonNull ChannelClient.Channel channel) {
        zzck zzckVarZzc = zzc(channel);
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.a(cVarAsGoogleApiClient.a(new zzce(zzckVarZzc, cVarAsGoogleApiClient)), zzbq.zza);
    }

    @Override // com.google.android.gms.wearable.ChannelClient
    public final nkm<ChannelClient.Channel> openChannel(@NonNull String str, @NonNull String str2) {
        c cVarAsGoogleApiClient = asGoogleApiClient();
        ise.m(cVarAsGoogleApiClient, "client is null");
        ise.m(str, "nodeId is null");
        ise.m(str2, "path is null");
        return kbe.a(cVarAsGoogleApiClient.a(new zzbk(this.zzb, cVarAsGoogleApiClient, str, str2)), zzbw.zza);
    }

    @Override // com.google.android.gms.wearable.ChannelClient
    public final nkm<Void> receiveFile(@NonNull ChannelClient.Channel channel, @NonNull Uri uri, boolean z) {
        zzck zzckVarZzc = zzc(channel);
        c cVarAsGoogleApiClient = asGoogleApiClient();
        ise.m(cVarAsGoogleApiClient, "client is null");
        ise.m(uri, "uri is null");
        return kbe.b(cVarAsGoogleApiClient.a(new zzcf(zzckVarZzc, cVarAsGoogleApiClient, uri, z)));
    }

    @Override // com.google.android.gms.wearable.ChannelClient
    public final nkm<Void> registerChannelCallback(@NonNull ChannelClient.Channel channel, @NonNull ChannelClient.ChannelCallback channelCallback) {
        final String strZza = ((zzck) channel).zza();
        ise.m(channelCallback, "listener is null");
        twa twaVarA = uwa.a(channelCallback, getLooper(), "ChannelListener:".concat(String.valueOf(strZza)));
        final IntentFilter[] intentFilterArr = {zznx.zza("com.google.android.gms.wearable.CHANNEL_EVENT")};
        final zzbr zzbrVar = new zzbr(channelCallback);
        final twa twaVarA2 = uwa.a(zzbrVar, getLooper(), "ChannelListener");
        return doRegisterEventListener(prg.a().g(twaVarA).b(new yug() { // from class: com.google.android.gms.wearable.internal.zzbu
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzA(new zznr((nlm) obj2), zzbrVar, twaVarA2, strZza, intentFilterArr);
            }
        }).f(new yug() { // from class: com.google.android.gms.wearable.internal.zzbv
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzJ(new zznq((nlm) obj2), zzbrVar, strZza);
            }
        }).e(24014).a());
    }

    @Override // com.google.android.gms.wearable.ChannelClient
    public final nkm<Void> sendFile(@NonNull ChannelClient.Channel channel, @NonNull Uri uri) {
        return kbe.b(zzc(channel).sendFile(asGoogleApiClient(), uri, 0L, -1L));
    }

    @Override // com.google.android.gms.wearable.ChannelClient
    public final nkm<Boolean> unregisterChannelCallback(@NonNull ChannelClient.Channel channel, @NonNull ChannelClient.ChannelCallback channelCallback) {
        return doUnregisterEventListener((twa.a) ise.m(uwa.a(channelCallback, getLooper(), "ChannelListener:".concat(String.valueOf(zzc(channel).zza()))).b(), "Key must not be null"), 24004);
    }

    public zzbx(@NonNull Context context, @NonNull b.a aVar) {
        super(context, aVar);
        this.zzb = new zzbo();
    }

    @Override // com.google.android.gms.wearable.ChannelClient
    public final nkm<Void> close(@NonNull ChannelClient.Channel channel, int i) {
        zzck zzckVarZzc = zzc(channel);
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.b(cVarAsGoogleApiClient.a(new zzcc(zzckVarZzc, cVarAsGoogleApiClient, i)));
    }

    @Override // com.google.android.gms.wearable.ChannelClient
    public final nkm<Void> sendFile(@NonNull ChannelClient.Channel channel, @NonNull Uri uri, long j, long j2) {
        return kbe.b(zzc(channel).sendFile(asGoogleApiClient(), uri, j, j2));
    }

    @Override // com.google.android.gms.wearable.ChannelClient
    public final nkm<Boolean> unregisterChannelCallback(@NonNull ChannelClient.ChannelCallback channelCallback) {
        return doUnregisterEventListener((twa.a) ise.m(uwa.a(channelCallback, getLooper(), "ChannelListener").b(), "Key must not be null"), 24004);
    }

    @Override // com.google.android.gms.wearable.ChannelClient
    public final nkm<Void> registerChannelCallback(@NonNull ChannelClient.ChannelCallback channelCallback) {
        ise.m(channelCallback, "listener is null");
        twa twaVarA = uwa.a(channelCallback, getLooper(), "ChannelListener");
        final IntentFilter[] intentFilterArr = {zznx.zza("com.google.android.gms.wearable.CHANNEL_EVENT")};
        final zzbr zzbrVar = new zzbr(channelCallback);
        final twa twaVarA2 = uwa.a(zzbrVar, getLooper(), "ChannelListener");
        return doRegisterEventListener(prg.a().g(twaVarA).b(new yug() { // from class: com.google.android.gms.wearable.internal.zzbs
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzA(new zznr((nlm) obj2), zzbrVar, twaVarA2, null, intentFilterArr);
            }
        }).f(new yug() { // from class: com.google.android.gms.wearable.internal.zzbt
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzJ(new zznq((nlm) obj2), zzbrVar, null);
            }
        }).e(24014).a());
    }
}
