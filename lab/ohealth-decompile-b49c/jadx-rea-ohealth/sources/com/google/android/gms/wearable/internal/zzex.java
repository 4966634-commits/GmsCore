package com.google.android.gms.wearable.internal;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.CloudSyncOptInStatus;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.ConnectionDelayConfig;
import com.google.android.gms.wearable.PutDataRequest;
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
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class zzex extends ConnectionClient {
    public static final /* synthetic */ int zzb = 0;

    @VisibleForTesting
    final zzdv zza;

    public zzex(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, aVar);
        this.zza = new zzdv();
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    @com.google.android.gms.wearable.zzv
    public nkm<Void> addConnectionStateChangeListener(@NonNull final ConnectionClient.OnConnectionStateChangeListener onConnectionStateChangeListener, String str) {
        final IntentFilter[] intentFilterArr = new IntentFilter[1];
        if (str != null) {
            intentFilterArr[0] = zznx.zzb("com.google.android.gms.wearable.CONNECTION_STATE_CHANGED", new Uri.Builder().scheme(PutDataRequest.WEAR_URI_SCHEME).authority(str).path("connection-state").build(), 0);
        } else {
            intentFilterArr[0] = zznx.zza("com.google.android.gms.wearable.CONNECTION_STATE_CHANGED");
        }
        final twa twaVarA = uwa.a(onConnectionStateChangeListener, getLooper(), "OnConnectionSetupStateChangedListener");
        return doRegisterEventListener(prg.a().g(twaVarA).b(new yug() { // from class: com.google.android.gms.wearable.internal.zzet
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzB(new zznr((nlm) obj2), onConnectionStateChangeListener, twaVarA, intentFilterArr);
            }
        }).f(new yug() { // from class: com.google.android.gms.wearable.internal.zzeu
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzL(new zznq((nlm) obj2), onConnectionStateChangeListener);
            }
        }).e(24036).a());
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Void> associateDeviceAndAccountWithFastPair(final String str, final Account account, final String str2, final String str3) {
        boolean z = true;
        if (str3 != null && !Pattern.matches("^([0-9A-F]){6}$", str3)) {
            z = false;
        }
        ise.b(z, "Invalid Fast Pair model ID");
        xn0.d(str2, "Empty device address");
        xn0.d(account, "Empty account");
        xn0.d(str, "Empty node ID");
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzes
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzj(new zzpr(new zzeg(this.zza, (nlm) obj2)), str, account, str2, str3);
            }
        }).e(24024).d(com.google.android.gms.wearable.zzq.zzk).a());
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Void> awaitDataSyncCompletion(final String str) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzev
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzat(new zzdw(this.zza, (nlm) obj2), str);
            }
        }).d(com.google.android.gms.wearable.zzq.zzd).e(24041).a());
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Void> cancelMigration(@NonNull final ConnectionConfiguration connectionConfiguration) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzen
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzf(new zzpr(new zzeb(this.zza, (nlm) obj2)), connectionConfiguration);
            }
        }).d(com.google.android.gms.wearable.zzq.zzy).e(24035).a());
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Void> disableConnection(@NonNull String str) {
        xn0.d(str, "configName must not be null");
        zzdv zzdvVar = this.zza;
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.b(cVarAsGoogleApiClient.a(new zzdj(zzdvVar, cVarAsGoogleApiClient, str)));
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Void> enableConnection(@NonNull String str) {
        xn0.d(str, "configName must not be null");
        zzdv zzdvVar = this.zza;
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.b(cVarAsGoogleApiClient.a(new zzdr(zzdvVar, cVarAsGoogleApiClient, str)));
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Void> flushBatchedData(@NonNull final String str) {
        xn0.d(str, "nodeId must not be null");
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzem
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzav(new zzdy(this.zza, (nlm) obj2), str);
            }
        }).d(com.google.android.gms.wearable.zzq.zzn).e(24044).a());
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<CloudSyncOptInStatus> getCloudSyncOptInStatus() {
        zzdv zzdvVar = this.zza;
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.a(cVarAsGoogleApiClient.a(new zzdn(zzdvVar, cVarAsGoogleApiClient)), zzeh.zza);
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Boolean> getCloudSyncSetting() {
        zzdv zzdvVar = this.zza;
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.a(cVarAsGoogleApiClient.a(new zzdl(zzdvVar, cVarAsGoogleApiClient)), zzei.zza);
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<ConnectionConfiguration[]> getConfigs() {
        zzdv zzdvVar = this.zza;
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.a(cVarAsGoogleApiClient.a(new zzdq(zzdvVar, cVarAsGoogleApiClient)), zzej.zza);
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Boolean> getPhoneSwitchingEnabled() {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzew
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzas(new zzdz(this.zza, (nlm) obj2));
            }
        }).d(com.google.android.gms.wearable.zzq.zzj).e(24037).a());
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<ConnectionConfiguration[]> getRelatedConfigs() {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzep
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzi(new zzpc(new zzed(this.zza, (nlm) obj2)));
            }
        }).d(com.google.android.gms.wearable.zzq.zzo).e(24029).a());
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Void> optInCloudSync(boolean z) {
        zzdv zzdvVar = this.zza;
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.b(cVarAsGoogleApiClient.a(new zzdm(zzdvVar, cVarAsGoogleApiClient, z)));
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Void> putConfig(@NonNull ConnectionConfiguration connectionConfiguration) {
        xn0.d(connectionConfiguration, "config must not be null");
        zzdv zzdvVar = this.zza;
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.b(cVarAsGoogleApiClient.a(new zzdo(zzdvVar, cVarAsGoogleApiClient, connectionConfiguration)));
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Void> removeConfig(@NonNull String str) {
        xn0.d(str, "configName must not be null");
        zzdv zzdvVar = this.zza;
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.b(cVarAsGoogleApiClient.a(new zzdp(zzdvVar, cVarAsGoogleApiClient, str)));
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    @com.google.android.gms.wearable.zzv
    public nkm<Boolean> removeConnectionStateChangeListener(@NonNull ConnectionClient.OnConnectionStateChangeListener onConnectionStateChangeListener) {
        return doUnregisterEventListener((twa.a) ise.l(uwa.a(onConnectionStateChangeListener, getLooper(), "OnConnectionSetupStateChangedListener").b()), 0);
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Void> retryConnection(@NonNull final String str, final boolean z) {
        xn0.d(str, "configName must not be null");
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzeq
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzm(new zzpr(new zzee(this.zza, (nlm) obj2)), str, z);
            }
        }).d(com.google.android.gms.wearable.zzq.zzr).e(24027).a());
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Void> setCloudSyncSetting(final String str, final boolean z) {
        xn0.d(str, "watchNodeId must not be null");
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzek
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzY(new zzpr(new zzea(this.zza, (nlm) obj2)), str, z);
            }
        }).d(com.google.android.gms.wearable.zzq.zzs).e(24031).a());
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Void> updateConfig(@NonNull final ConnectionConfiguration connectionConfiguration) {
        xn0.d(connectionConfiguration, "config must not be null");
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzeo
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzg(new zzpr(new zzec(this.zza, (nlm) obj2)), connectionConfiguration);
            }
        }).d(com.google.android.gms.wearable.zzq.zzu).e(24030).a());
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Void> updateConnectionRetryStrategy(@NonNull final String str, final int i) {
        xn0.d(str, "configName must not be null");
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzer
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzn(new zzpr(new zzef(this.zza, (nlm) obj2)), str, i);
            }
        }).d(com.google.android.gms.wearable.zzq.zzv).e(24028).a());
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Void> updateDelayConfig(final ConnectionDelayConfig connectionDelayConfig) {
        return doRead(okm.a().b(new yug() { // from class: com.google.android.gms.wearable.internal.zzel
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzki) ((zzpx) obj).getService()).zzau(new zzdx(this.zza, (nlm) obj2), connectionDelayConfig);
            }
        }).d(com.google.android.gms.wearable.zzq.zzw).e(24043).a());
    }

    public zzex(@NonNull Context context, @NonNull b.a aVar) {
        super(context, aVar);
        this.zza = new zzdv();
    }

    @Override // com.google.android.gms.wearable.ConnectionClient
    public final nkm<Void> setCloudSyncSetting(boolean z) {
        zzdv zzdvVar = this.zza;
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.b(cVarAsGoogleApiClient.a(new zzdk(zzdvVar, cVarAsGoogleApiClient, z)));
    }
}
