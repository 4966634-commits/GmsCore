package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.optin.cloudsync.CloudSyncApi;
import com.google.common.base.Optional;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzfkv implements CloudSyncApi {
    private final zzfld zza;
    private final zzbmi zzb;

    public zzfkv(zzfld cloudSyncManager, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(cloudSyncManager, "cloudSyncManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = cloudSyncManager;
        this.zzb = mainCoroutineDispatcher;
    }

    @Override // com.google.android.libraries.wear.companion.optin.cloudsync.CloudSyncApi
    public final SingleValueStream<Optional<Boolean>> hasOptedIn() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzfkq(zzbpeVar, this, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.optin.cloudsync.CloudSyncApi
    public final SingleValueStream<Optional<Boolean>> isEnabled() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzfkr(zzbpeVar, this, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.optin.cloudsync.CloudSyncApi
    public final SingleValueStream<Boolean> requestOptIn() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzfks(zzbpeVar, this, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.optin.cloudsync.CloudSyncApi
    public final SingleValueStream<Boolean> requestOptOut() {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzfkt(zzbpeVar, this, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.optin.cloudsync.CloudSyncApi
    public final SingleValueStream<Boolean> setCloudSyncEnabled(boolean z) {
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzfku(zzbpeVar, this, z, null), 3, null);
        return zzbpeVar.zzc();
    }
}
