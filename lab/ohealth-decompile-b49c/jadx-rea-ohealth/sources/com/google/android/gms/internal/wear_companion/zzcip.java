package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import androidx.datastore.DataStoreFile;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.DataStoreFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzcip implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzcip(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzcip zza(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzcip(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        final Context context = (Context) this.zza.zzb();
        CoroutineDispatcher backgroundDispatcher = zzbmq.zzc();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        DataStore dataStoreCreate$default = DataStoreFactory.create$default(DataStoreFactory.INSTANCE, new zzcir(zzchz.zza.zza(zzchx.zzb()).zza(), null, 2, null), null, null, CoroutineScopeKt.CoroutineScope(backgroundDispatcher), new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzcin
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return DataStoreFile.dataStoreFile(context, "setupstate.pb");
            }
        }, 6, null);
        zzjsr.zzb(dataStoreCreate$default);
        return dataStoreCreate$default;
    }
}
