package com.heytap.sports.record.details.vm;

import androidx.compose.runtime.MutableState;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.exerciseload.ExerciseIntensity;
import com.heytap.sports.record.details.model.SportRecordRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.vm.SportRecordViewModel$queryExerciseIntensity$1", f = "SportRecordViewModel.kt", i = {}, l = {553}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportRecordViewModel$queryExerciseIntensity$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isThirdPartyTaycanRecord;
    final /* synthetic */ OneTimeSport $record;
    int label;
    final /* synthetic */ SportRecordViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordViewModel$queryExerciseIntensity$1(SportRecordViewModel sportRecordViewModel, OneTimeSport oneTimeSport, boolean z, Continuation<? super SportRecordViewModel$queryExerciseIntensity$1> continuation) {
        super(2, continuation);
        this.this$0 = sportRecordViewModel;
        this.$record = oneTimeSport;
        this.$isThirdPartyTaycanRecord = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordViewModel$queryExerciseIntensity$1(this.this$0, this.$record, this.$isThirdPartyTaycanRecord, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SportRecordViewModel$queryExerciseIntensity$1 sportRecordViewModel$queryExerciseIntensity$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SportRecordRepository sportRecordRepository = this.this$0.sportRecordRepository;
            long startTimestamp = this.$record.getStartTimestamp();
            long startTimestamp2 = this.$record.getStartTimestamp();
            String deviceUniqueId = this.$isThirdPartyTaycanRecord ? "third:party:record:intensity" : this.$record.getDeviceUniqueId();
            this.label = 1;
            sportRecordViewModel$queryExerciseIntensity$1 = this;
            obj = sportRecordRepository.c(startTimestamp, startTimestamp2, deviceUniqueId, sportRecordViewModel$queryExerciseIntensity$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            sportRecordViewModel$queryExerciseIntensity$1 = this;
        }
        ExerciseIntensity exerciseIntensityA = (ExerciseIntensity) obj;
        MutableState<ExerciseIntensity> mutableStateN = sportRecordViewModel$queryExerciseIntensity$1.this$0.N();
        if (exerciseIntensityA == null) {
            exerciseIntensityA = sportRecordViewModel$queryExerciseIntensity$1.$isThirdPartyTaycanRecord ? sportRecordViewModel$queryExerciseIntensity$1.this$0.A(sportRecordViewModel$queryExerciseIntensity$1.$record) : null;
        }
        mutableStateN.setValue(exerciseIntensityA);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordViewModel$queryExerciseIntensity$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
