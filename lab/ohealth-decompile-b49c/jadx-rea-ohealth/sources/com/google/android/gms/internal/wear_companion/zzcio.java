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
public final class zzcio implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzcio(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzcio zza(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzcio(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        final Context context = (Context) this.zza.zzb();
        CoroutineDispatcher backgroundDispatcher = zzbmq.zzc();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        DataStore dataStoreCreate$default = DataStoreFactory.create$default(DataStoreFactory.INSTANCE, new zzcir(zzchp.zza.zza(zzchn.zzc()).zza(), null, 2, null), null, null, CoroutineScopeKt.CoroutineScope(backgroundDispatcher), new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzcil
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return DataStoreFile.dataStoreFile(context, "photosynccompletestatus.pb");
            }
        }, 6, null);
        zzjsr.zzb(dataStoreCreate$default);
        return dataStoreCreate$default;
    }
}
