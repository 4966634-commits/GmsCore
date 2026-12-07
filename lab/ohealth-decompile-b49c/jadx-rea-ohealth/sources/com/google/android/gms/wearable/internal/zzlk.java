package com.google.android.gms.wearable.internal;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Preconditions;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageOptions;
import com.google.android.gms.wearable.PutDataRequest;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.prg;
import com.oplus.aiunit.vision.twa;
import com.oplus.aiunit.vision.uwa;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
public final class zzlk extends MessageClient {
    public static final /* synthetic */ int zzb = 0;

    @VisibleForTesting
    final zzkx zza;

    public zzlk(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, aVar);
        this.zza = new zzkx();
    }

    private final nkm zza(final MessageClient.OnMessageReceivedListener onMessageReceivedListener, final IntentFilter[] intentFilterArr) {
        final twa twaVarA = uwa.a(onMessageReceivedListener, getLooper(), "MessageListener");
        return doRegisterEventListener(prg.a().g(twaVarA).b(new yug() { // from class: com.google.android.gms.wearable.internal.zzle
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzv(new zznr((nlm) obj2), onMessageReceivedListener, twaVarA, intentFilterArr);
            }
        }).f(new yug() { // from class: com.google.android.gms.wearable.internal.zzlf
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzE(new zznq((nlm) obj2), onMessageReceivedListener);
            }
        }).e(24016).a());
    }

    private final nkm zzb(final MessageClient.RpcService rpcService, final IntentFilter[] intentFilterArr) {
        final twa twaVarA = uwa.a(rpcService, getLooper(), "RequestListener");
        return doRegisterEventListener(prg.a().g(twaVarA).b(new yug() { // from class: com.google.android.gms.wearable.internal.zzlg
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzw(new zznr((nlm) obj2), rpcService, twaVarA, intentFilterArr);
            }
        }).f(new yug() { // from class: com.google.android.gms.wearable.internal.zzlh
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzF(new zznq((nlm) obj2), rpcService);
            }
        }).e(24017).a());
    }

    @Override // com.google.android.gms.wearable.MessageClient
    public final nkm<Void> addListener(MessageClient.OnMessageReceivedListener onMessageReceivedListener) {
        return zza(onMessageReceivedListener, new IntentFilter[]{zznx.zza("com.google.android.gms.wearable.MESSAGE_RECEIVED")});
    }

    @Override // com.google.android.gms.wearable.MessageClient
    public final nkm<Void> addRpcService(@NonNull MessageClient.RpcService rpcService, @NonNull String str) {
        Preconditions.checkNotNull(str, "pathPrefix must not be null");
        return zzb(rpcService, new IntentFilter[]{zznx.zzb(MessageClient.ACTION_REQUEST_RECEIVED, new Uri.Builder().scheme(PutDataRequest.WEAR_URI_SCHEME).authority("*").path(str).build(), 1)});
    }

    @Override // com.google.android.gms.wearable.MessageClient
    public final nkm<Boolean> removeListener(@NonNull MessageClient.OnMessageReceivedListener onMessageReceivedListener) {
        return doUnregisterEventListener((twa.a) Preconditions.checkNotNull(uwa.a(onMessageReceivedListener, getLooper(), "MessageListener").b(), "Key must not be null"), 24007);
    }

    @Override // com.google.android.gms.wearable.MessageClient
    public final nkm<Boolean> removeRpcService(@NonNull MessageClient.RpcService rpcService) {
        return doUnregisterEventListener((twa.a) Preconditions.checkNotNull(uwa.a(rpcService, getLooper(), "RequestListener").b(), "Key must not be null"), 24008);
    }

    @Override // com.google.android.gms.wearable.MessageClient
    public final nkm<Integer> sendMessage(String str, String str2, byte[] bArr) {
        zzkx zzkxVar = this.zza;
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.a(cVarAsGoogleApiClient.a(new zzkt(zzkxVar, cVarAsGoogleApiClient, str, str2, bArr)), zzlb.zza);
    }

    @Override // com.google.android.gms.wearable.MessageClient
    public final nkm<byte[]> sendRequest(@NonNull final String str, @NonNull final String str2, final byte[] bArr) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzlc
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzv(new zzpq(new zzkz(this.zza, (nlm) obj2)), str, str2, bArr);
            }
        }).e(24006).a());
    }

    public zzlk(@NonNull Context context, @NonNull b.a aVar) {
        super(context, aVar);
        this.zza = new zzkx();
    }

    @Override // com.google.android.gms.wearable.MessageClient
    public final nkm<Void> addListener(MessageClient.OnMessageReceivedListener onMessageReceivedListener, Uri uri, int i) {
        Preconditions.checkNotNull(uri, "uri must not be null");
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                i = 1;
            } else {
                z = false;
            }
        }
        ise.b(z, "invalid filter type");
        return zza(onMessageReceivedListener, new IntentFilter[]{zznx.zzb("com.google.android.gms.wearable.MESSAGE_RECEIVED", uri, i)});
    }

    @Override // com.google.android.gms.wearable.MessageClient
    public final nkm<Integer> sendMessage(final String str, final String str2, final byte[] bArr, final MessageOptions messageOptions) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzli
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzu(new zzpp(new zzky(this.zza, (nlm) obj2)), str, str2, bArr, messageOptions);
            }
        }).e(24020).d(com.google.android.gms.wearable.zzq.zzx).a());
    }

    @Override // com.google.android.gms.wearable.MessageClient
    public final nkm<Void> addRpcService(@NonNull MessageClient.RpcService rpcService, @NonNull String str, @NonNull String str2) {
        Preconditions.checkNotNull(str, "pathPrefix must not be null");
        return zzb(rpcService, new IntentFilter[]{zznx.zzb(MessageClient.ACTION_REQUEST_RECEIVED, new Uri.Builder().scheme(PutDataRequest.WEAR_URI_SCHEME).authority(str2).path(str).build(), 1)});
    }

    @Override // com.google.android.gms.wearable.MessageClient
    public final nkm<byte[]> sendRequest(final String str, final String str2, final byte[] bArr, final MessageOptions messageOptions) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzld
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzw(new zzpq(new zzla(this.zza, (nlm) obj2)), str, str2, bArr, messageOptions);
            }
        }).e(24006).d(com.google.android.gms.wearable.zzq.zzx).a());
    }
}
