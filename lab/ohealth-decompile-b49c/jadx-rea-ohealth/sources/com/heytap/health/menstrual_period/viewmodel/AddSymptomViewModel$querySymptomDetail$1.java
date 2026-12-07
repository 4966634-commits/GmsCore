package com.heytap.health.menstrual_period.viewmodel;

import androidx.compose.runtime.MutableState;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.oplus.aiunit.vision.SymptomWithTime;
import com.oplus.aiunit.vision.y45;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.AddSymptomViewModel$querySymptomDetail$1", f = "AddSymptomViewModel.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAddSymptomViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddSymptomViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/AddSymptomViewModel$querySymptomDetail$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,159:1\n1563#2:160\n1634#2,3:161\n*S KotlinDebug\n*F\n+ 1 AddSymptomViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/AddSymptomViewModel$querySymptomDetail$1\n*L\n56#1:160\n56#1:161,3\n*E\n"})
/* loaded from: classes10.dex */
public final class AddSymptomViewModel$querySymptomDetail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AddSymptomViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddSymptomViewModel$querySymptomDetail$1(AddSymptomViewModel addSymptomViewModel, Continuation<? super AddSymptomViewModel$querySymptomDetail$1> continuation) {
        super(2, continuation);
        this.this$0 = addSymptomViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddSymptomViewModel$querySymptomDetail$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AddSymptomViewModel$querySymptomDetail$1 addSymptomViewModel$querySymptomDetail$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SymptomRepository symptomRepositoryZ = this.this$0.z();
            long jV = y45.v(this.this$0.getCurDate());
            long jI = y45.i(this.this$0.getCurDate());
            this.label = 1;
            addSymptomViewModel$querySymptomDetail$1 = this;
            obj = symptomRepositoryZ.h(jV, jI, addSymptomViewModel$querySymptomDetail$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            addSymptomViewModel$querySymptomDetail$1 = this;
        }
        MutableState<List<SymptomType>> mutableStateV = addSymptomViewModel$querySymptomDetail$1.this$0.v();
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((SymptomWithTime) it.next()).getSymptomType());
        }
        mutableStateV.setValue(arrayList);
        addSymptomViewModel$querySymptomDetail$1.this$0.F();
        addSymptomViewModel$querySymptomDetail$1.this$0.H();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddSymptomViewModel$querySymptomDetail$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
