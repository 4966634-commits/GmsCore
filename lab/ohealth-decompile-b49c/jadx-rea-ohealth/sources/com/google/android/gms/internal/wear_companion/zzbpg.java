package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.ValueStream;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbpg {
    private Object zza;
    private final zzjxb zzb;

    public zzbpg() {
        this(null);
    }

    public final Object zza() {
        return this.zza;
    }

    public final void zzb(Object nextValue) {
        Intrinsics.checkNotNullParameter(nextValue, "nextValue");
        this.zza = nextValue;
        this.zzb.onNext(nextValue);
    }

    public final ValueStream zzc() {
        zzjvp zzjvpVar = new zzjvp(this.zzb);
        zzjwz.zzd(zzjvpVar);
        Intrinsics.checkNotNullExpressionValue(zzjvpVar, "onBackpressureLatest(...)");
        return new zzbpc(zzjvpVar, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbpf
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return this.zza.zza;
            }
        });
    }

    public zzbpg(Object obj) {
        zzjxb zzjxbVarZze;
        this.zza = obj;
        if (obj == null) {
            zzjxbVarZze = zzjxb.zzd();
            Intrinsics.checkNotNull(zzjxbVarZze);
        } else {
            zzjxbVarZze = zzjxb.zze(obj);
            Intrinsics.checkNotNull(zzjxbVarZze);
        }
        this.zzb = zzjxbVarZze;
    }
}
