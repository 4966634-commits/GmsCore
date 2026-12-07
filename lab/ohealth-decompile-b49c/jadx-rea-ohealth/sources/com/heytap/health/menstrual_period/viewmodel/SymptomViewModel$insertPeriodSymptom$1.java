package com.heytap.health.menstrual_period.viewmodel;

import com.heytap.databaseengine.model.menstrualcycle.MenstrualCycleSymptom;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.oplus.aiunit.vision.SymptomWithTime;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.xyl;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.SymptomViewModel$insertPeriodSymptom$1", f = "SymptomViewModel.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class SymptomViewModel$insertPeriodSymptom$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SymptomType $symptomType;
    int label;
    final /* synthetic */ SymptomViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SymptomViewModel$insertPeriodSymptom$1(SymptomViewModel symptomViewModel, SymptomType symptomType, Continuation<? super SymptomViewModel$insertPeriodSymptom$1> continuation) {
        super(2, continuation);
        this.this$0 = symptomViewModel;
        this.$symptomType = symptomType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SymptomViewModel$insertPeriodSymptom$1(this.this$0, this.$symptomType, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        long jE;
        SymptomWithTime symptomWithTime;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SymptomRepository symptomRepositoryK = this.this$0.K();
            xyl xylVarM = this.this$0.M();
            List<? extends SymptomType> listListOf = CollectionsKt.listOf(this.$symptomType);
            SymptomViewModel symptomViewModel = this.this$0;
            List listD = symptomViewModel.D((LocalDate) symptomViewModel.F().getValue());
            if (listD == null || (symptomWithTime = (SymptomWithTime) CollectionsKt.firstOrNull(listD)) == null) {
                T value = this.this$0.F().getValue();
                Intrinsics.checkNotNull(value);
                jE = y45.E((LocalDate) value, null, 1, null);
            } else {
                jE = symptomWithTime.getCreateTime();
            }
            List<MenstrualCycleSymptom> listE = xylVarM.e(listListOf, jE);
            this.label = 1;
            obj = symptomRepositoryK.g(listE, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            this.this$0.T();
            T value2 = this.this$0.F().getValue();
            Intrinsics.checkNotNull(value2);
            long jE2 = y45.E((LocalDate) value2, null, 1, null);
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            if (jE2 >= y45.v(localDateNow)) {
                this.this$0.L().b(CollectionsKt.listOf(this.$symptomType));
            }
        }
        f2b.c("SymptomViewModel", "insertPeriodSymptom " + zBooleanValue);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SymptomViewModel$insertPeriodSymptom$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
