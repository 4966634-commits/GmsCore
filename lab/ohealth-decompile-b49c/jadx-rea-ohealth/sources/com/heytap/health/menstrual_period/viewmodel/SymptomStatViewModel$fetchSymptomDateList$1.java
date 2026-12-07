package com.heytap.health.menstrual_period.viewmodel;

import com.heytap.health.menstrual_period.data.SymptomType;
import com.oplus.aiunit.vision.SymptomWithTime;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.SymptomStatViewModel$fetchSymptomDateList$1", f = "SymptomStatViewModel.kt", i = {0}, l = {130}, m = "invokeSuspend", n = {"allSymptom"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nSymptomStatViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomStatViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomStatViewModel$fetchSymptomDateList$1\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n536#2:183\n521#2,2:184\n523#2,4:190\n295#3:186\n295#3,2:187\n296#3:189\n*S KotlinDebug\n*F\n+ 1 SymptomStatViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomStatViewModel$fetchSymptomDateList$1\n*L\n133#1:183\n133#1:184,2\n133#1:190,4\n134#1:186\n136#1:187,2\n134#1:189\n*E\n"})
/* loaded from: classes10.dex */
public final class SymptomStatViewModel$fetchSymptomDateList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SymptomType.SymptomValueBase $valueBase;
    Object L$0;
    int label;
    final /* synthetic */ SymptomStatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SymptomStatViewModel$fetchSymptomDateList$1(SymptomStatViewModel symptomStatViewModel, SymptomType.SymptomValueBase symptomValueBase, Continuation<? super SymptomStatViewModel$fetchSymptomDateList$1> continuation) {
        super(2, continuation);
        this.this$0 = symptomStatViewModel;
        this.$valueBase = symptomValueBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SymptomStatViewModel$fetchSymptomDateList$1(this.this$0, this.$valueBase, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Map map;
        Object obj2;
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
            SymptomType.SymptomValueBase symptomValueBase = this.$valueBase;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (true) {
                    obj2 = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    Iterator it2 = SymptomType.transBitToSymptomValue$default(((SymptomWithTime) next).getSymptomType(), 0, 1, null).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (Intrinsics.areEqual((SymptomType.SymptomValueBase) next2, symptomValueBase)) {
                            obj2 = next2;
                            break;
                        }
                    }
                    if (obj2 != null) {
                        obj2 = next;
                        break;
                    }
                }
                if (obj2 != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            this.this$0._symptomDate.postValue(CollectionsKt.sorted(linkedHashMap.keySet()));
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        map = (Map) obj;
        SymptomType.SymptomValueBase symptomValueBase2 = this.$valueBase;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        while (r11.hasNext()) {
        }
        this.this$0._symptomDate.postValue(CollectionsKt.sorted(linkedHashMap2.keySet()));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SymptomStatViewModel$fetchSymptomDateList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
