package com.heytap.health.menstrual_period.viewmodel;

import com.heytap.accessory.pair.seeker.IDeviceEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.SymptomRepository", f = "SymptomRepository.kt", i = {0, 0, 0, 0}, l = {67}, m = "insertDeviceSymptom", n = {IDeviceEvent.FLAG_MAC, "symptomDbList", "symptomList", "insertOption"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes10.dex */
public final class SymptomRepository$insertDeviceSymptom$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SymptomRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SymptomRepository$insertDeviceSymptom$1(SymptomRepository symptomRepository, Continuation<? super SymptomRepository$insertDeviceSymptom$1> continuation) {
        super(continuation);
        this.this$0 = symptomRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(null, null, this);
    }
}
