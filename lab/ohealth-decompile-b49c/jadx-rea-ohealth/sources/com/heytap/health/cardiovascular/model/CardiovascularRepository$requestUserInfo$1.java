package com.heytap.health.cardiovascular.model;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cardiovascular.model.CardiovascularRepository", f = "CardiovascularRepository.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE}, m = "requestUserInfo", n = {}, s = {})
/* loaded from: classes8.dex */
public final class CardiovascularRepository$requestUserInfo$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CardiovascularRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardiovascularRepository$requestUserInfo$1(CardiovascularRepository cardiovascularRepository, Continuation<? super CardiovascularRepository$requestUserInfo$1> continuation) {
        super(continuation);
        this.this$0 = cardiovascularRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e(this);
    }
}
