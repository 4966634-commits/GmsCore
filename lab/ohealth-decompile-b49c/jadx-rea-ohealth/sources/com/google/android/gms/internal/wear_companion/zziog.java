package com.google.android.gms.internal.wear_companion;

import com.google.common.base.Optional;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;

/* loaded from: classes3.dex */
public final class zziog implements zzjsm {
    private final zzjss zza;

    private zziog(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zziog zzc(zzjss zzjssVar) {
        return new zziog(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzinn zzb() {
        Optional executor = (Optional) this.zza.zzb();
        Intrinsics.checkNotNullParameter(executor, "executor");
        if (!executor.isPresent()) {
            return new zzinn(Dispatchers.getIO());
        }
        Object obj = executor.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return new zzinn(ExecutorsKt.from((Executor) obj));
    }
}
