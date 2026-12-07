package com.heytap.health.insight.singledimen;

import com.heytap.health.health.insight.ModuleType;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.r51;
import com.oplus.aiunit.vision.sb1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.insight.singledimen.DimenDataFetcher$doRealCompute$2", f = "DimenDataFetcher.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {163, 120}, m = "invokeSuspend", n = {"$this$supervisorScope", "$this$withLock_u24default$iv", "$i$f$withLock", "$this$supervisorScope", "$this$withLock_u24default$iv", "jobs", "$i$f$withLock", "$i$a$-withLock$default-DimenDataFetcher$doRealCompute$2$1", "computeStartTime"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$4", "I$0", "I$1", "J$0"})
@SourceDebugExtension({"SMAP\nDimenDataFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DimenDataFetcher.kt\ncom/heytap/health/insight/singledimen/DimenDataFetcher$doRealCompute$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n116#2,8:158\n125#2,2:174\n1563#3:166\n1634#3,3:167\n1869#3:170\n295#3,2:171\n1870#3:173\n*S KotlinDebug\n*F\n+ 1 DimenDataFetcher.kt\ncom/heytap/health/insight/singledimen/DimenDataFetcher$doRealCompute$2\n*L\n114#1:158,8\n114#1:174,2\n117#1:166\n117#1:167,3\n127#1:170\n129#1:171,2\n127#1:173\n*E\n"})
/* loaded from: classes10.dex */
public final class DimenDataFetcher$doRealCompute$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<sb1> $needComputeModule;
    final /* synthetic */ boolean $update;
    int I$0;
    int I$1;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    final /* synthetic */ DimenDataFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DimenDataFetcher$doRealCompute$2(List<? extends sb1> list, boolean z, DimenDataFetcher dimenDataFetcher, Continuation<? super DimenDataFetcher$doRealCompute$2> continuation) {
        super(2, continuation);
        this.$needComputeModule = list;
        this.$update = z;
        this.this$0 = dimenDataFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DimenDataFetcher$doRealCompute$2 dimenDataFetcher$doRealCompute$2 = new DimenDataFetcher$doRealCompute$2(this.$needComputeModule, this.$update, this.this$0, continuation);
        dimenDataFetcher$doRealCompute$2.L$0 = obj;
        return dimenDataFetcher$doRealCompute$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0140 A[Catch: all -> 0x0172, TryCatch #0 {all -> 0x0172, blocks: (B:33:0x013c, B:35:0x0140, B:36:0x0147, B:38:0x014d, B:63:0x020c, B:41:0x0174, B:42:0x017a, B:44:0x0180, B:45:0x018d, B:47:0x0193, B:51:0x01a6, B:53:0x01ac, B:55:0x01b4, B:57:0x01f2, B:59:0x01fa, B:62:0x0207, B:61:0x0202), top: B:68:0x013c }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0174 A[Catch: all -> 0x0172, TryCatch #0 {all -> 0x0172, blocks: (B:33:0x013c, B:35:0x0140, B:36:0x0147, B:38:0x014d, B:63:0x020c, B:41:0x0174, B:42:0x017a, B:44:0x0180, B:45:0x018d, B:47:0x0193, B:51:0x01a6, B:53:0x01ac, B:55:0x01b4, B:57:0x01f2, B:59:0x01fa, B:62:0x0207, B:61:0x0202), top: B:68:0x013c }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        DimenDataFetcher dimenDataFetcher;
        List<sb1> list;
        boolean z;
        int i;
        Mutex mutex;
        Mutex mutex2;
        Object objAwaitAll;
        long j;
        boolean z2;
        List<sb1> list2;
        DimenDataFetcher dimenDataFetcher2;
        Object obj2;
        Object next;
        List arrayList;
        List list3;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                f2b.o("InsightDimenDataFetcher", "doRealCompute needUpdateModule:" + this.$needComputeModule + Consistents.SPLIT_DOS + this.$update + " start");
                Mutex mutex3 = this.this$0.mutex;
                DimenDataFetcher dimenDataFetcher3 = this.this$0;
                List<sb1> list4 = this.$needComputeModule;
                boolean z3 = this.$update;
                this.L$0 = coroutineScope;
                this.L$1 = mutex3;
                this.L$2 = dimenDataFetcher3;
                this.L$3 = list4;
                this.Z$0 = z3;
                this.I$0 = 0;
                this.label = 1;
                if (mutex3.lock(null, this) != coroutine_suspended) {
                    dimenDataFetcher = dimenDataFetcher3;
                    list = list4;
                    z = z3;
                    i = 0;
                    mutex = mutex3;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.J$0;
                z2 = this.Z$0;
                list2 = (List) this.L$3;
                dimenDataFetcher2 = (DimenDataFetcher) this.L$2;
                mutex = (Mutex) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    objAwaitAll = obj;
                    try {
                        List<Pair> list5 = (List) objAwaitAll;
                        if (z2) {
                            dimenDataFetcher2.t();
                            for (Pair pair : list5) {
                                ModuleType moduleType = (ModuleType) pair.component1();
                                List list6 = (List) pair.component2();
                                Object obj3 = dimenDataFetcher2.p().get(moduleType);
                                Intrinsics.checkNotNull(obj3);
                                ((List) obj3).addAll(list6);
                            }
                        } else {
                            for (sb1 sb1Var : list2) {
                                Iterator it = list5.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                    if (((Pair) next).getFirst() == sb1Var.a()) {
                                        break;
                                    }
                                }
                                Pair pair2 = (Pair) next;
                                f2b.o("InsightDimenDataFetcher", "doRealCompute update: " + sb1Var + ", logics:" + DimenDataFetcher.INSTANCE.a(pair2 != null ? (List) pair2.getSecond() : null) + ", oriResult:" + dimenDataFetcher2.p().get(sb1Var.a()));
                                LinkedHashMap linkedHashMapP = dimenDataFetcher2.p();
                                ModuleType moduleTypeA = sb1Var.a();
                                if (pair2 == null || (list3 = (List) pair2.getSecond()) == null || (arrayList = CollectionsKt.toMutableList((Collection) list3)) == null) {
                                    arrayList = new ArrayList();
                                }
                                linkedHashMapP.put(moduleTypeA, arrayList);
                            }
                        }
                        List listR = dimenDataFetcher2.r();
                        List<? extends r51> listS = dimenDataFetcher2.s(dimenDataFetcher2.p());
                        f2b.o("InsightDimenDataFetcher", "final visible cards:" + DimenDataFetcher.INSTANCE.a(listS));
                        listR.addAll(listS);
                        f2b.o("InsightDimenDataFetcher", "doRealCompute end, cost:" + (System.currentTimeMillis() - j));
                        dimenDataFetcher2.onDataFinished.invoke(dimenDataFetcher2);
                        Unit unit = Unit.INSTANCE;
                        mutex.unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        obj2 = null;
                        mutex.unlock(obj2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj2 = null;
                    mutex.unlock(obj2);
                    throw th;
                }
            }
            int i3 = this.I$0;
            boolean z4 = this.Z$0;
            List<sb1> list7 = (List) this.L$3;
            DimenDataFetcher dimenDataFetcher4 = (DimenDataFetcher) this.L$2;
            Mutex mutex4 = (Mutex) this.L$1;
            ResultKt.throwOnFailure(obj);
            i = i3;
            z = z4;
            list = list7;
            dimenDataFetcher = dimenDataFetcher4;
            mutex = mutex4;
            long jCurrentTimeMillis = System.currentTimeMillis();
            f2b.o("InsightDimenDataFetcher", "doRealCompute, stillNeedCard:" + dimenDataFetcher.customStrategy.e());
            List<sb1> list8 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
            Iterator<T> it2 = list8.iterator();
            while (it2.hasNext()) {
                DimenDataFetcher$doRealCompute$2$1$jobs$1$1 dimenDataFetcher$doRealCompute$2$1$jobs$1$1 = new DimenDataFetcher$doRealCompute$2$1$jobs$1$1((sb1) it2.next(), continuation);
                long j2 = jCurrentTimeMillis;
                mutex2 = mutex;
                try {
                    arrayList2.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, dimenDataFetcher$doRealCompute$2$1$jobs$1$1, 3, null));
                    mutex = mutex2;
                    jCurrentTimeMillis = j2;
                    continuation = null;
                } catch (Throwable th3) {
                    th = th3;
                    mutex = mutex2;
                    obj2 = null;
                    mutex.unlock(obj2);
                    throw th;
                }
            }
            long j3 = jCurrentTimeMillis;
            mutex2 = mutex;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = mutex2;
            this.L$2 = dimenDataFetcher;
            this.L$3 = list;
            this.L$4 = SpillingKt.nullOutSpilledVariable(arrayList2);
            this.Z$0 = z;
            this.I$0 = i;
            this.I$1 = 0;
            this.J$0 = j3;
            this.label = 2;
            objAwaitAll = AwaitKt.awaitAll(arrayList2, this);
            if (objAwaitAll != coroutine_suspended) {
                j = j3;
                mutex = mutex2;
                z2 = z;
                list2 = list;
                dimenDataFetcher2 = dimenDataFetcher;
                List<Pair> list52 = (List) objAwaitAll;
                if (z2) {
                }
                List listR2 = dimenDataFetcher2.r();
                List<? extends r51> listS2 = dimenDataFetcher2.s(dimenDataFetcher2.p());
                f2b.o("InsightDimenDataFetcher", "final visible cards:" + DimenDataFetcher.INSTANCE.a(listS2));
                listR2.addAll(listS2);
                f2b.o("InsightDimenDataFetcher", "doRealCompute end, cost:" + (System.currentTimeMillis() - j));
                dimenDataFetcher2.onDataFinished.invoke(dimenDataFetcher2);
                Unit unit2 = Unit.INSTANCE;
                mutex.unlock(null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DimenDataFetcher$doRealCompute$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
