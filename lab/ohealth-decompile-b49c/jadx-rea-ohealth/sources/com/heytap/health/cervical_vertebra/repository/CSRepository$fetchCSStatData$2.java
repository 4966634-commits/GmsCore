package com.heytap.health.cervical_vertebra.repository;

import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.cervical_vertebra.bean.CSStatData;
import com.oplus.aiunit.vision.ej2;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cervical_vertebra.repository.CSRepository$fetchCSStatData$2", f = "CSRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCSRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CSRepository.kt\ncom/heytap/health/cervical_vertebra/repository/CSRepository$fetchCSStatData$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,232:1\n1056#2:233\n1869#2,2:234\n*S KotlinDebug\n*F\n+ 1 CSRepository.kt\ncom/heytap/health/cervical_vertebra/repository/CSRepository$fetchCSStatData$2\n*L\n39#1:233\n41#1:234,2\n*E\n"})
/* loaded from: classes8.dex */
public final class CSRepository$fetchCSStatData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<CSData> $dataList;
    final /* synthetic */ List<CSStatData> $resultList;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 CSRepository.kt\ncom/heytap/health/cervical_vertebra/repository/CSRepository$fetchCSStatData$2\n*L\n1#1,328:1\n40#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((CSData) t).getDate()), Long.valueOf(((CSData) t2).getDate()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSRepository$fetchCSStatData$2(List<CSData> list, List<CSStatData> list2, Continuation<? super CSRepository$fetchCSStatData$2> continuation) {
        super(2, continuation);
        this.$dataList = list;
        this.$resultList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CSRepository$fetchCSStatData$2(this.$dataList, this.$resultList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List listSortedWith = CollectionsKt.sortedWith(this.$dataList, new a());
        List<CSStatData> list = this.$resultList;
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            CSStatData cSStatData = new CSStatData(((CSData) it.next()).getDate(), 0L, 0, 0L, 0L, 0, 0, 0, 254, null);
            cSStatData.setGoodSeconds(MathKt.roundToInt(r2.getGoodSeconds() / 60.0f) * 60);
            cSStatData.setMildSeconds(MathKt.roundToInt(r2.getMildSeconds() / 60.0f) * 60);
            cSStatData.setHeavySeconds(MathKt.roundToInt(r2.getHeavySeconds() / 60.0f) * 60);
            cSStatData.setLowerHeadSeconds(cSStatData.getMildSeconds() + cSStatData.getHeavySeconds());
            cSStatData.setWearingSeconds(cSStatData.getGoodSeconds() + cSStatData.getMildSeconds() + cSStatData.getHeavySeconds());
            cSStatData.setState(ej2.g(cSStatData));
            list.add(cSStatData);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CSRepository$fetchCSStatData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
