package com.heytap.health.menstrual_period.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.oplus.aiunit.vision.SymptomWithTime;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.SymptomStatViewModel$fetchSymptomValueBaseNum$1", f = "SymptomStatViewModel.kt", i = {0}, l = {106}, m = "invokeSuspend", n = {"allSymptom"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nSymptomStatViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomStatViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomStatViewModel$fetchSymptomValueBaseNum$1\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n536#2:183\n521#2,6:184\n216#3:190\n217#3:195\n1869#4:191\n1869#4,2:192\n1870#4:194\n*S KotlinDebug\n*F\n+ 1 SymptomStatViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomStatViewModel$fetchSymptomValueBaseNum$1\n*L\n110#1:183\n110#1:184,6\n111#1:190\n111#1:195\n112#1:191\n114#1:192,2\n112#1:194\n*E\n"})
/* loaded from: classes10.dex */
public final class SymptomStatViewModel$fetchSymptomValueBaseNum$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    final /* synthetic */ SymptomType.SymptomValueBase $valueBase;
    Object L$0;
    int label;
    final /* synthetic */ SymptomStatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SymptomStatViewModel$fetchSymptomValueBaseNum$1(SymptomStatViewModel symptomStatViewModel, SymptomType.SymptomValueBase symptomValueBase, long j, long j2, Continuation<? super SymptomStatViewModel$fetchSymptomValueBaseNum$1> continuation) {
        super(2, continuation);
        this.this$0 = symptomStatViewModel;
        this.$valueBase = symptomValueBase;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SymptomStatViewModel$fetchSymptomValueBaseNum$1(this.this$0, this.$valueBase, this.$startTime, this.$endTime, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ea A[EDGE_INSN: B:42:0x00ea->B:32:0x00ea BREAK  A[LOOP:1: B:23:0x0090->B:43:?], SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Map map;
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            map = (Map) this.this$0.allSymptomLiveData.getValue();
            if (map == null || map.isEmpty()) {
                SymptomStatViewModel symptomStatViewModel = this.this$0;
                this.L$0 = SpillingKt.nullOutSpilledVariable(map);
                this.label = 1;
                obj = symptomStatViewModel.D(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long j = this.$startTime;
            long j2 = this.$endTime;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (y45.n((LocalDate) entry.getKey(), y45.A(j, null, 1, null), y45.A(j2, null, 1, null))) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            it = linkedHashMap2.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    break;
                }
                Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                while (it2.hasNext()) {
                    SymptomType symptomType = ((SymptomWithTime) it2.next()).getSymptomType();
                    for (SymptomType.SymptomValueBase symptomValueBase : symptomType.transBitToSymptomValue(symptomType.getValue())) {
                        linkedHashMap.put(symptomValueBase, Boxing.boxInt(((Number) linkedHashMap.getOrDefault(symptomValueBase, Boxing.boxInt(0))).intValue() + 1));
                    }
                }
            }
            MutableLiveData mutableLiveData = this.this$0._symptomNum;
            Integer num = (Integer) linkedHashMap.get(this.$valueBase);
            mutableLiveData.postValue(Boxing.boxInt(num != null ? num.intValue() : 0));
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        map = (Map) obj;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        long j3 = this.$startTime;
        long j22 = this.$endTime;
        LinkedHashMap linkedHashMap22 = new LinkedHashMap();
        while (r12.hasNext()) {
        }
        it = linkedHashMap22.entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        MutableLiveData mutableLiveData2 = this.this$0._symptomNum;
        Integer num2 = (Integer) linkedHashMap3.get(this.$valueBase);
        mutableLiveData2.postValue(Boxing.boxInt(num2 != null ? num2.intValue() : 0));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SymptomStatViewModel$fetchSymptomValueBaseNum$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
