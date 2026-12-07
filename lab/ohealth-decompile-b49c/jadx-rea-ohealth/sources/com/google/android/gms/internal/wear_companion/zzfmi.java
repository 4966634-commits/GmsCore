package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.optin.notification.NotificationAccessApi;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzfmi implements NotificationAccessApi {
    private final zzfkk zza;
    private final zzbmi zzb;
    private final AtomicBoolean zzc;

    public zzfmi(zzfkk notificationAccessManager, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(notificationAccessManager, "notificationAccessManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = notificationAccessManager;
        this.zzb = mainCoroutineDispatcher;
        this.zzc = new AtomicBoolean(false);
    }

    @Override // com.google.android.libraries.wear.companion.optin.notification.NotificationAccessApi
    public final boolean hasOptedIn() {
        return this.zza.zza();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.google.android.gms.internal.wear_companion.zzbpe] */
    @Override // com.google.android.libraries.wear.companion.optin.notification.NotificationAccessApi
    public final SingleValueStream<Boolean> requestOptIn() {
        if (this.zzc.getAndSet(true)) {
            throw new IllegalStateException("Opt in already in progress");
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb.zza()), null, null, new zzfmh(this, objectRef, null), 3, null);
        return ((zzbpe) objectRef.element).zzc();
    }

    public final zzfkk zza() {
        return this.zza;
    }
}
