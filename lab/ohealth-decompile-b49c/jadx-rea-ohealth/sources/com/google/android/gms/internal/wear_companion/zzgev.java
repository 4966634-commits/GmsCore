package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
public final class zzgev implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ zzgfa zzb;

    public zzgev(FlowCollector flowCollector, zzgfa zzgfaVar) {
        this.zza = flowCollector;
        this.zzb = zzgfaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzgeu zzgeuVar;
        if (continuation instanceof zzgeu) {
            zzgeuVar = (zzgeu) continuation;
            int i = zzgeuVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgeuVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzgeuVar = new zzgeu(this, continuation);
            }
        }
        Object obj2 = zzgeuVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgeuVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            long epochMilli = Instant.now().toEpochMilli();
            ArrayList<zzfcm> arrayList = new ArrayList();
            for (Object obj3 : (List) obj) {
                long j = ((zzfcm) obj3).zzc;
                long epochMilli2 = Instant.now().toEpochMilli();
                Duration.Companion companion = Duration.INSTANCE;
                if (j > epochMilli2 - Duration.m6224getInWholeMillisecondsimpl(DurationKt.toDuration(7, DurationUnit.DAYS))) {
                    arrayList.add(obj3);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (zzfcm zzfcmVar : arrayList) {
                arrayList2.add(new zzgag(new zzgab(zzfcmVar.zza, zzfcmVar.zzb ? AppType.PHONE_WORK_PROFILE : AppType.PHONE_PERSONAL), zzfcmVar.zzc, ArraysKt.sumOfInt(zzfcl.zza.zza(zzfcmVar, epochMilli))));
            }
            zzgeuVar.zzb = 1;
            if (flowCollector.emit(arrayList2, zzgeuVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return Unit.INSTANCE;
    }
}
