package com.heytap.health.sport;

import com.oplus.aiunit.vision.SportChartOriginData;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sport.SportChartDataUtils$getSportChartOriginDataWithPause$2", f = "SportChartDataUtils.kt", i = {0, 0, 0, 0, 0, 0}, l = {336}, m = "invokeSuspend", n = {"$this$withContext", "$this$forEach$iv", "element$iv", "e", "$i$f$forEach", "$i$a$-forEach-SportChartDataUtils$getSportChartOriginDataWithPause$2$1"}, s = {"L$0", "L$1", "L$8", "L$9", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nSportChartDataUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportChartDataUtils.kt\ncom/heytap/health/sport/SportChartDataUtils$getSportChartOriginDataWithPause$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,484:1\n1869#2,2:485\n*S KotlinDebug\n*F\n+ 1 SportChartDataUtils.kt\ncom/heytap/health/sport/SportChartDataUtils$getSportChartOriginDataWithPause$2\n*L\n325#1:485,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SportChartDataUtils$getSportChartOriginDataWithPause$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $data;
    final /* synthetic */ Map<String, List<SportChartOriginData>> $map;
    final /* synthetic */ Map<String, String> $sourceMap;
    final /* synthetic */ List<SportChartOriginData> $stat;
    final /* synthetic */ List<String> $typeList;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportChartDataUtils$getSportChartOriginDataWithPause$2(Map<String, String> map, List<String> list, String str, List<SportChartOriginData> list2, Map<String, List<SportChartOriginData>> map2, Continuation<? super SportChartDataUtils$getSportChartOriginDataWithPause$2> continuation) {
        super(2, continuation);
        this.$sourceMap = map;
        this.$typeList = list;
        this.$data = str;
        this.$stat = list2;
        this.$map = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SportChartDataUtils$getSportChartOriginDataWithPause$2 sportChartDataUtils$getSportChartOriginDataWithPause$2 = new SportChartDataUtils$getSportChartOriginDataWithPause$2(this.$sourceMap, this.$typeList, this.$data, this.$stat, this.$map, continuation);
        sportChartDataUtils$getSportChartOriginDataWithPause$2.L$0 = obj;
        return sportChartDataUtils$getSportChartOriginDataWithPause$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0102  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00eb -> B:22:0x00ee). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00fb -> B:24:0x00ff). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object obj2;
        List<String> list;
        String str;
        Map<String, String> map;
        List<SportChartOriginData> list2;
        Map map2;
        int i;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Set<Map.Entry<String, String>> setEntrySet = this.$sourceMap.entrySet();
            List<String> list3 = this.$typeList;
            String str2 = this.$data;
            Map<String, String> map3 = this.$sourceMap;
            List<SportChartOriginData> list4 = this.$stat;
            Map<String, List<SportChartOriginData>> map4 = this.$map;
            it = setEntrySet.iterator();
            obj2 = setEntrySet;
            list = list3;
            str = str2;
            map = map3;
            list2 = list4;
            map2 = map4;
            i = 0;
            if (!it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = this.I$0;
            Map.Entry entry = (Map.Entry) this.L$9;
            Iterator it2 = (Iterator) this.L$7;
            map2 = (Map) this.L$6;
            List<SportChartOriginData> list5 = (List) this.L$5;
            Map<String, String> map5 = (Map) this.L$4;
            String str3 = (String) this.L$3;
            List<String> list6 = (List) this.L$2;
            Object obj3 = (Iterable) this.L$1;
            ResultKt.throwOnFailure(obj);
            map = map5;
            str = str3;
            obj2 = obj3;
            i = i3;
            Map.Entry entry2 = entry;
            it = it2;
            boolean z2 = true;
            Object objAwait = obj;
            map2.put(entry2.getKey(), (List) objAwait);
            list2 = list5;
            list = list6;
            z = z2;
            if (!it.hasNext()) {
                Object next = it.next();
                entry2 = (Map.Entry) next;
                if (Intrinsics.areEqual(entry2.getKey(), "state") || Intrinsics.areEqual(entry2.getKey(), "gps") || !list.contains(entry2.getKey())) {
                    z2 = z;
                    map2 = map2;
                    list = list;
                    list2 = list2;
                    z = z2;
                    if (!it.hasNext()) {
                        return Unit.INSTANCE;
                    }
                } else {
                    SportChartDataUtils$getSportChartOriginDataWithPause$2$1$1 sportChartDataUtils$getSportChartOriginDataWithPause$2$1$1 = new SportChartDataUtils$getSportChartOriginDataWithPause$2$1$1(entry2, str, map, list2, null);
                    Map map6 = map2;
                    List<SportChartOriginData> list7 = list2;
                    List<String> list8 = list;
                    Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, sportChartDataUtils$getSportChartOriginDataWithPause$2$1$1, 3, null);
                    this.L$0 = coroutineScope;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
                    this.L$2 = list8;
                    this.L$3 = str;
                    this.L$4 = map;
                    this.L$5 = list7;
                    this.L$6 = map6;
                    this.L$7 = it;
                    this.L$8 = SpillingKt.nullOutSpilledVariable(next);
                    this.L$9 = entry2;
                    this.I$0 = i;
                    this.I$1 = 0;
                    z2 = true;
                    this.label = 1;
                    objAwait = deferredAsync$default.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    map2 = map6;
                    list5 = list7;
                    list6 = list8;
                    map2.put(entry2.getKey(), (List) objAwait);
                    list2 = list5;
                    list = list6;
                    z = z2;
                    if (!it.hasNext()) {
                    }
                }
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportChartDataUtils$getSportChartOriginDataWithPause$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
