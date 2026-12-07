package com.heytap.health.menstrual_period.net;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.net.CycleNetRepository", f = "CycleNetRepository.kt", i = {0, 0, 0}, l = {61}, m = "syncSetting", n = {"syncDataType", "settingValue", "map"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes10.dex */
public final class CycleNetRepository$syncSetting$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CycleNetRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleNetRepository$syncSetting$1(CycleNetRepository cycleNetRepository, Continuation<? super CycleNetRepository$syncSetting$1> continuation) {
        super(continuation);
        this.this$0 = cycleNetRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.s(null, null, this);
    }
}
