package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.SingleValueStream;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbpe {
    private final zzjxe zza;
    private Object zzb;

    public zzbpe() {
        this(null);
    }

    public final Object zza() {
        return this.zzb;
    }

    public final void zzb(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.zzb == null) {
            this.zzb = value;
        }
        this.zza.zzb(value);
    }

    public final SingleValueStream zzc() {
        return new zzbox(this.zza, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbpd
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return this.zza.zzb;
            }
        });
    }

    public zzbpe(Object obj) {
        zzjxe zzjxeVarZzf = zzjxe.zzf();
        Intrinsics.checkNotNullExpressionValue(zzjxeVarZzf, "create(...)");
        this.zza = zzjxeVarZzf;
        if (obj != null) {
            zzjxeVarZzf.zzb(obj);
        }
        this.zzb = obj;
    }
}
