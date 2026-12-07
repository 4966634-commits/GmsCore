package com.heytap.health.menstrual_period.viewmodel;

import com.heytap.databaseengine.model.menstrualcycle.MenstrualCycleSymptom;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.heytap.health.menstrual_period.datahandler.SimpleSymptom;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.SymptomViewModel$insertUnPeriodSymptoms$1", f = "SymptomViewModel.kt", i = {0}, l = {118}, m = "invokeSuspend", n = {"changedSymptom"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class SymptomViewModel$insertUnPeriodSymptoms$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<SimpleSymptom> $changedSymptomList;
    Object L$0;
    int label;
    final /* synthetic */ SymptomViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SymptomViewModel$insertUnPeriodSymptoms$1(SymptomViewModel symptomViewModel, List<SimpleSymptom> list, Continuation<? super SymptomViewModel$insertUnPeriodSymptoms$1> continuation) {
        super(2, continuation);
        this.this$0 = symptomViewModel;
        this.$changedSymptomList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SymptomViewModel$insertUnPeriodSymptoms$1(this.this$0, this.$changedSymptomList, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        long jE;
        List<SymptomType> list;
        SymptomWithTime symptomWithTime;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.F().getValue() == 0) {
                f2b.g("SymptomViewModel", "insertUnPeriodSymptoms time is null");
                return Unit.INSTANCE;
            }
            if (this.$changedSymptomList.isEmpty()) {
                f2b.o("SymptomViewModel", "symptom no change, do nothing");
                return Unit.INSTANCE;
            }
            List<SymptomType> listD = this.this$0.M().d(this.$changedSymptomList);
            SymptomRepository symptomRepositoryK = this.this$0.K();
            xyl xylVarM = this.this$0.M();
            List listD2 = this.this$0.D((LocalDate) this.this$0.F().getValue());
            Long lBoxLong = (listD2 == null || (symptomWithTime = (SymptomWithTime) CollectionsKt.firstOrNull(listD2)) == null) ? null : Boxing.boxLong(symptomWithTime.getCreateTime());
            if (lBoxLong != null) {
                jE = lBoxLong.longValue();
            } else {
                T value = this.this$0.F().getValue();
                Intrinsics.checkNotNull(value);
                jE = y45.E((LocalDate) value, null, 1, null);
            }
            List<MenstrualCycleSymptom> listE = xylVarM.e(listD, jE);
            this.L$0 = listD;
            this.label = 1;
            Object objG = symptomRepositoryK.g(listE, this);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = listD;
            obj = objG;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        f2b.o("SymptomViewModel", "modifySymptom success:" + zBooleanValue);
        if (zBooleanValue) {
            this.this$0.T();
            T value2 = this.this$0.F().getValue();
            Intrinsics.checkNotNull(value2);
            long jE2 = y45.E((LocalDate) value2, null, 1, null);
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            if (jE2 >= y45.v(localDateNow)) {
                this.this$0.L().b(list);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SymptomViewModel$insertUnPeriodSymptoms$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
