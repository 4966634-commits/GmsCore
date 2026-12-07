package com.heytap.health.menstrual_period.viewmodel;

import com.heytap.health.menstrual_period.data.SymptomType;
import com.oplus.aiunit.vision.SymptomWithTime;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.SymptomStatViewModel$fetchRelatedSymptom$1", f = "SymptomStatViewModel.kt", i = {0}, l = {151}, m = "invokeSuspend", n = {"allSymptom"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nSymptomStatViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomStatViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomStatViewModel$fetchRelatedSymptom$1\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,182:1\n536#2:183\n521#2,2:184\n523#2,4:190\n295#3:186\n295#3,2:187\n296#3:189\n1869#3:195\n1869#3,2:196\n1870#3:198\n1068#3:200\n216#4:194\n217#4:199\n*S KotlinDebug\n*F\n+ 1 SymptomStatViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomStatViewModel$fetchRelatedSymptom$1\n*L\n154#1:183\n154#1:184,2\n154#1:190,4\n156#1:186\n158#1:187,2\n156#1:189\n164#1:195\n166#1:196,2\n164#1:198\n178#1:200\n163#1:194\n163#1:199\n*E\n"})
/* loaded from: classes10.dex */
public final class SymptomStatViewModel$fetchRelatedSymptom$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    final /* synthetic */ SymptomType.SymptomValueBase $valueBase;
    Object L$0;
    int label;
    final /* synthetic */ SymptomStatViewModel this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 SymptomStatViewModel.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomStatViewModel$fetchRelatedSymptom$1\n*L\n1#1,328:1\n178#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Integer) ((Pair) ((Pair) t2).getSecond()).getFirst(), (Integer) ((Pair) ((Pair) t).getSecond()).getFirst());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SymptomStatViewModel$fetchRelatedSymptom$1(SymptomStatViewModel symptomStatViewModel, long j, long j2, SymptomType.SymptomValueBase symptomValueBase, Continuation<? super SymptomStatViewModel$fetchRelatedSymptom$1> continuation) {
        super(2, continuation);
        this.this$0 = symptomStatViewModel;
        this.$startTime = j;
        this.$endTime = j2;
        this.$valueBase = symptomValueBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SymptomStatViewModel$fetchRelatedSymptom$1(this.this$0, this.$startTime, this.$endTime, this.$valueBase, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d1 A[EDGE_INSN: B:58:0x00d1->B:38:0x00d1 BREAK  A[LOOP:0: B:17:0x005c->B:37:0x00cf], SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Map map;
        Object objD;
        Iterator it;
        Iterator it2;
        Object next;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            map = (Map) this.this$0.allSymptomLiveData.getValue();
            if (map == null || map.isEmpty()) {
                SymptomStatViewModel symptomStatViewModel = this.this$0;
                this.L$0 = SpillingKt.nullOutSpilledVariable(map);
                this.label = 1;
                objD = symptomStatViewModel.D(this);
                if (objD == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            long j = this.$startTime;
            long j2 = this.$endTime;
            SymptomType.SymptomValueBase symptomValueBase = this.$valueBase;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            it = map.entrySet().iterator();
            while (true) {
                Object obj2 = null;
                if (it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                LocalDate localDate = (LocalDate) entry.getKey();
                List list = (List) entry.getValue();
                if (y45.n(localDate, y45.A(j, null, i2, null), y45.A(j2, null, i2, null))) {
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next2 = it3.next();
                        Iterator it4 = SymptomType.transBitToSymptomValue$default(((SymptomWithTime) next2).getSymptomType(), 0, i2, null).iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it4.next();
                            if (Intrinsics.areEqual((SymptomType.SymptomValueBase) next, symptomValueBase)) {
                                break;
                            }
                        }
                        if (next != null) {
                            obj2 = next2;
                            break;
                        }
                        i2 = 1;
                    }
                    if (obj2 != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                i2 = 1;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            SymptomType.SymptomValueBase symptomValueBase2 = this.$valueBase;
            it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Iterator it5 = ((List) ((Map.Entry) it2.next()).getValue()).iterator();
                while (it5.hasNext()) {
                    SymptomType symptomType = ((SymptomWithTime) it5.next()).getSymptomType();
                    for (SymptomType.SymptomValueBase symptomValueBase3 : SymptomType.transBitToSymptomValue$default(symptomType, 0, 1, null)) {
                        if (!Intrinsics.areEqual(symptomValueBase3, symptomValueBase2)) {
                            Pair pair = (Pair) linkedHashMap2.get(symptomValueBase3);
                            if (pair != null) {
                                linkedHashMap2.put(symptomValueBase3, new Pair(Boxing.boxInt(((Number) pair.getFirst()).intValue() + 1), pair.getSecond()));
                            } else {
                                linkedHashMap2.put(symptomValueBase3, new Pair(Boxing.boxInt(1), symptomType));
                            }
                        }
                    }
                }
            }
            this.this$0._relatedSymptomValueBases.postValue(MapsKt.toMap(CollectionsKt.sortedWith(MapsKt.toList(linkedHashMap2), new a())));
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        objD = obj;
        map = (Map) objD;
        long j3 = this.$startTime;
        long j22 = this.$endTime;
        SymptomType.SymptomValueBase symptomValueBase4 = this.$valueBase;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        it = map.entrySet().iterator();
        while (true) {
            Object obj22 = null;
            if (it.hasNext()) {
            }
            i2 = 1;
        }
        LinkedHashMap linkedHashMap22 = new LinkedHashMap();
        SymptomType.SymptomValueBase symptomValueBase22 = this.$valueBase;
        it2 = linkedHashMap3.entrySet().iterator();
        while (it2.hasNext()) {
        }
        this.this$0._relatedSymptomValueBases.postValue(MapsKt.toMap(CollectionsKt.sortedWith(MapsKt.toList(linkedHashMap22), new a())));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SymptomStatViewModel$fetchRelatedSymptom$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
