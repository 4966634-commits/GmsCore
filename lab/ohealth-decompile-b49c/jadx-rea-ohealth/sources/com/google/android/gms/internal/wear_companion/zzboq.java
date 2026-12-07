package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.ValueStream;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzboq {
    private final Function0 zza;
    private final Function0 zzb;
    private zzjtd zzc;
    private Object zzd;
    private final zzjtc zze;

    public zzboq(Function0 onSubscribe, Function0 onUnsubscribe, Object obj) {
        Intrinsics.checkNotNullParameter(onSubscribe, "onSubscribe");
        Intrinsics.checkNotNullParameter(onUnsubscribe, "onUnsubscribe");
        this.zza = onSubscribe;
        this.zzb = onUnsubscribe;
        this.zzd = obj;
        zzjte zzjteVar = new zzjte() { // from class: com.google.android.gms.internal.wear_companion.zzbop
            @Override // com.google.android.gms.internal.wear_companion.zzjte
            public final /* synthetic */ void zza(zzjtd zzjtdVar) {
                this.zza.zzd(zzjtdVar);
            }
        };
        zzjta zzjtaVar = zzjta.LATEST;
        int i = zzjtc.zzb;
        zzjuv.zza(zzjtaVar, "mode is null");
        zzjvj zzjvjVar = new zzjvj(zzjteVar, zzjtaVar);
        zzjwz.zzd(zzjvjVar);
        zzjvs zzjvsVar = new zzjvs(zzjwd.zzd(zzjvjVar, 1));
        zzjwz.zzd(zzjvsVar);
        Intrinsics.checkNotNullExpressionValue(zzjvsVar, "refCount(...)");
        this.zze = zzjvsVar;
    }

    public final Object zza() {
        return this.zzd;
    }

    public final void zzb(Object nextValue) {
        Intrinsics.checkNotNullParameter(nextValue, "nextValue");
        this.zzd = nextValue;
        zzjtd zzjtdVar = this.zzc;
        if (zzjtdVar != null) {
            zzjtdVar.zza(nextValue);
        }
    }

    public final ValueStream zzc() {
        return new zzbpc(this.zze, new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbon
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return this.zza.zzd;
            }
        });
    }

    public final /* synthetic */ void zzd(zzjtd zzjtdVar) {
        this.zzc = zzjtdVar;
        zzjtdVar.zzb(new zzjty() { // from class: com.google.android.gms.internal.wear_companion.zzboo
            @Override // com.google.android.gms.internal.wear_companion.zzjty
            public final /* synthetic */ void zza() {
                this.zza.zzf();
            }
        });
        Object obj = this.zzd;
        if (obj != null) {
            zzjtdVar.zza(obj);
        }
        this.zza.invoke();
    }

    public final /* synthetic */ void zzf() {
        this.zzb.invoke();
    }
}
