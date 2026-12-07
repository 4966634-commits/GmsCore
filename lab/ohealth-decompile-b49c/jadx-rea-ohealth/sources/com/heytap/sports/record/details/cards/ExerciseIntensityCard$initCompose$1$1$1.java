package com.heytap.sports.record.details.cards;

import androidx.compose.runtime.MutableState;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.ExerciseIntensityRecordState;
import com.oplus.aiunit.vision.fw8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.ExerciseIntensityCard$initCompose$1$1$1", f = "ExerciseIntensityCard.kt", i = {0}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.LOWER_LIMB_TRAINING_VALUE}, m = "invokeSuspend", n = {"currentRecordEditState"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class ExerciseIntensityCard$initCompose$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OneTimeSport $currentRecord;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ExerciseIntensityCard this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.record.details.cards.ExerciseIntensityCard$initCompose$1$1$1$1", f = "ExerciseIntensityCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.record.details.cards.ExerciseIntensityCard$initCompose$1$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;
        final /* synthetic */ ExerciseIntensityCard this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ExerciseIntensityCard exerciseIntensityCard, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = exerciseIntensityCard;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(ExerciseIntensityCardKt.Z(this.this$0.deviceUniqueId));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseIntensityCard$initCompose$1$1$1(ExerciseIntensityCard exerciseIntensityCard, OneTimeSport oneTimeSport, Continuation<? super ExerciseIntensityCard$initCompose$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = exerciseIntensityCard;
        this.$currentRecord = oneTimeSport;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExerciseIntensityCard$initCompose$1$1$1(this.this$0, this.$currentRecord, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState mutableState;
        MutableState mutableState2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean zBooleanValue = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.record = this.$currentRecord;
            this.this$0.startTime = Boxing.boxLong(this.$currentRecord.getStartTimestamp());
            this.this$0.endTime = Boxing.boxLong(this.$currentRecord.getTimestamp());
            this.this$0.deviceUniqueId = this.$currentRecord.getDeviceUniqueId();
            SportRecordViewModel mSportRecordViewModel = this.this$0.getMSportRecordViewModel();
            Intrinsics.checkNotNull(mSportRecordViewModel);
            ExerciseIntensityRecordState exerciseIntensityRecordStateH0 = mSportRecordViewModel.h0(this.$currentRecord);
            this.this$0.V();
            mutableState = this.this$0.devConn;
            if (!exerciseIntensityRecordStateH0.getIsThirdPartyTaycanRecord()) {
                CoroutineContext coroutineContextB = fw8.a.b("ExcsItstCrd");
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(exerciseIntensityRecordStateH0);
                this.L$1 = mutableState;
                this.label = 1;
                obj = BuildersKt.withContext(coroutineContextB, anonymousClass1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableState2 = mutableState;
            }
            mutableState.setValue(Boxing.boxBoolean(zBooleanValue));
            this.this$0.T("launched-effect");
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableState2 = (MutableState) this.L$1;
        ResultKt.throwOnFailure(obj);
        zBooleanValue = ((Boolean) obj).booleanValue();
        mutableState = mutableState2;
        mutableState.setValue(Boxing.boxBoolean(zBooleanValue));
        this.this$0.T("launched-effect");
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ExerciseIntensityCard$initCompose$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
