package com.heytap.sports.record.details.cards;

import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.ExerciseIntensityCard$loadData$1", f = "ExerciseIntensityCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ExerciseIntensityCard$loadData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $tag;
    int label;
    final /* synthetic */ ExerciseIntensityCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseIntensityCard$loadData$1(ExerciseIntensityCard exerciseIntensityCard, String str, Continuation<? super ExerciseIntensityCard$loadData$1> continuation) {
        super(2, continuation);
        this.this$0 = exerciseIntensityCard;
        this.$tag = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExerciseIntensityCard$loadData$1(this.this$0, this.$tag, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String strA = d7b.a(this.this$0.deviceUniqueId);
        f2b.o("ExerciseIntensityCard", "LoadData(" + this.$tag + ") intensity " + this.this$0.startTime + "-" + this.this$0.endTime + "-" + strA);
        OneTimeSport oneTimeSport = this.this$0.record;
        if (oneTimeSport == null) {
            return Unit.INSTANCE;
        }
        SportRecordViewModel mSportRecordViewModel = this.this$0.getMSportRecordViewModel();
        Intrinsics.checkNotNull(mSportRecordViewModel);
        mSportRecordViewModel.d0(oneTimeSport, this.this$0.R().getIsThirdPartyTaycanRecord());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ExerciseIntensityCard$loadData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
