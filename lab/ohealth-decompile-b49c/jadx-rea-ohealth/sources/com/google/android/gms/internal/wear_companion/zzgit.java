package com.google.android.gms.internal.wear_companion;

import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzgit implements FlowCollector {
    public static final zzgit zza = new zzgit();

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        final zzbuv zzbuvVar = (zzbuv) obj;
        zzgja.zzj.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgis
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                zzgit zzgitVar = zzgit.zza;
                zzbuv zzbuvVar2 = zzbuvVar;
                new StringBuilder(String.valueOf(zzbuvVar2).length() + 47);
                Objects.toString(zzbuvVar2);
                return "Waiting for restore to finish. Current status: ".concat(String.valueOf(zzbuvVar2));
            }
        });
        return Unit.INSTANCE;
    }
}
