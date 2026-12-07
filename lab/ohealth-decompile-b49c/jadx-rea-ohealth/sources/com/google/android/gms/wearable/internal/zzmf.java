package com.google.android.gms.wearable.internal;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.Node;
import com.google.android.gms.wearable.NodeApi;
import com.google.android.gms.wearable.NodeClient;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.prg;
import com.oplus.aiunit.vision.twa;
import com.oplus.aiunit.vision.uwa;
import com.oplus.aiunit.vision.xn0;
import com.oplus.aiunit.vision.yug;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzmf extends NodeClient {
    public static final /* synthetic */ int zzb = 0;
    final NodeApi zza;

    public zzmf(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, aVar);
        this.zza = new zzlr();
    }

    @Override // com.google.android.gms.wearable.NodeClient
    public final nkm<Void> addConnectedNodesListener(@NonNull final NodeClient.OnConnectedNodesListener onConnectedNodesListener) {
        xn0.d(onConnectedNodesListener, "listener must not be null");
        final IntentFilter[] intentFilterArr = {zznx.zza("com.google.android.gms.wearable.NODE_CHANGED")};
        final twa twaVarA = uwa.a(onConnectedNodesListener, getLooper(), "ConnectedNodesListener");
        return doRegisterEventListener(prg.a().g(twaVarA).b(new yug() { // from class: com.google.android.gms.wearable.internal.zzma
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzy(new zznr((nlm) obj2), onConnectedNodesListener, twaVarA, intentFilterArr);
            }
        }).f(new yug() { // from class: com.google.android.gms.wearable.internal.zzmb
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzH(new zznq((nlm) obj2), onConnectedNodesListener);
            }
        }).e(24019).a());
    }

    @Override // com.google.android.gms.wearable.NodeClient
    public final nkm<Void> addListener(@NonNull final NodeClient.NodeListener nodeListener) {
        xn0.d(nodeListener, "listener must not be null");
        final IntentFilter[] intentFilterArr = {zznx.zza("com.google.android.gms.wearable.NODE_CHANGED")};
        final twa twaVarA = uwa.a(nodeListener, getLooper(), "NodeListener");
        return doRegisterEventListener(prg.a().g(twaVarA).b(new yug() { // from class: com.google.android.gms.wearable.internal.zzly
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzx(new zznr((nlm) obj2), nodeListener, twaVarA, intentFilterArr);
            }
        }).f(new yug() { // from class: com.google.android.gms.wearable.internal.zzlz
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzG(new zznq((nlm) obj2), nodeListener);
            }
        }).e(24018).a());
    }

    @Override // com.google.android.gms.wearable.NodeClient
    public final nkm<String> getCompanionPackageForNode(final String str) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzme
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzA(new zzpb(new zzls(this.zza, (nlm) obj2)), str);
            }
        }).d(com.google.android.gms.wearable.zzq.zzc).e(24023).a());
    }

    @Override // com.google.android.gms.wearable.NodeClient
    public final nkm<List<Node>> getConnectedNodes() {
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.a(cVarAsGoogleApiClient.a(new zzlo((zzlr) this.zza, cVarAsGoogleApiClient)), zzlw.zza);
    }

    @Override // com.google.android.gms.wearable.NodeClient
    public final nkm<Node> getLocalNode() {
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.a(cVarAsGoogleApiClient.a(new zzln((zzlr) this.zza, cVarAsGoogleApiClient)), zzlx.zza);
    }

    @Override // com.google.android.gms.wearable.NodeClient
    public final nkm<String> getNodeId(@NonNull final String str) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzmc
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzB(new zzlt(this.zza, (nlm) obj2), str);
            }
        }).d(com.google.android.gms.wearable.zzq.zzp).e(24025).a());
    }

    @Override // com.google.android.gms.wearable.NodeClient
    public final nkm<Boolean> isNodeActiveNetworkMetered(@NonNull final String str) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzmd
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzC(new zzlu(this.zza, (nlm) obj2), str);
            }
        }).d(com.google.android.gms.wearable.zzq.zzB).e(24040).a());
    }

    @Override // com.google.android.gms.wearable.NodeClient
    public final nkm<Boolean> removeConnectedNodesListener(@NonNull NodeClient.OnConnectedNodesListener onConnectedNodesListener) {
        xn0.d(onConnectedNodesListener, "listener must not be null");
        return doUnregisterEventListener(uwa.a(onConnectedNodesListener, getLooper(), "ConnectedNodesListener").b(), 24010);
    }

    @Override // com.google.android.gms.wearable.NodeClient
    public final nkm<Boolean> removeListener(@NonNull NodeClient.NodeListener nodeListener) {
        xn0.d(nodeListener, "listener must not be null");
        return doUnregisterEventListener((twa.a) ise.m(uwa.a(nodeListener, getLooper(), "NodeListener").b(), "Key must not be null"), 24009);
    }

    public zzmf(@NonNull Context context, @NonNull b.a aVar) {
        super(context, aVar);
        this.zza = new zzlr();
    }
}
