package com.heytap.health.sport;

import com.oplus.aiunit.vision.SportChartOriginData;
import com.oplus.aiunit.vision.f2b;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lcom/oplus/aiunit/vision/q5k;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.sport.SportChartDataUtils$getSportChartOriginDataWithPause$2$1$1", f = "SportChartDataUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SportChartDataUtils$getSportChartOriginDataWithPause$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends SportChartOriginData>>, Object> {
    final /* synthetic */ String $data;
    final /* synthetic */ Map.Entry<String, String> $e;
    final /* synthetic */ Map<String, String> $sourceMap;
    final /* synthetic */ List<SportChartOriginData> $stat;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportChartDataUtils$getSportChartOriginDataWithPause$2$1$1(Map.Entry<String, String> entry, String str, Map<String, String> map, List<SportChartOriginData> list, Continuation<? super SportChartDataUtils$getSportChartOriginDataWithPause$2$1$1> continuation) {
        super(2, continuation);
        this.$e = entry;
        this.$data = str;
        this.$sourceMap = map;
        this.$stat = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportChartDataUtils$getSportChartOriginDataWithPause$2$1$1(this.$e, this.$data, this.$sourceMap, this.$stat, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends SportChartOriginData>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<SportChartOriginData>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f2b.o("SportChartDataUtils", "parse(" + ((Object) this.$e.getKey()) + ") origin data!");
        List<SportChartOriginData> listQ = SportChartDataUtils.a.q(this.$data, this.$e.getKey(), this.$sourceMap);
        int size = listQ.size();
        for (int i = 0; i < size; i++) {
            if (i < this.$stat.size() && this.$stat.get(i).getData() == 1.0f) {
                listQ.get(i).g(1);
            }
        }
        return listQ;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<SportChartOriginData>> continuation) {
        return ((SportChartDataUtils$getSportChartOriginDataWithPause$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
