package com.heytap.health.watch.watchface.business.mine.sharecode.card;

import com.heytap.health.watch.watchface.network.bean.share.ShareStatusResp;
import com.oplus.aiunit.vision.hnp;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.mine.sharecode.card.TemplateShareTaskManager$refreshActiveTasks$1", f = "TemplateShareTaskManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateShareTaskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateShareTaskManager.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/card/TemplateShareTaskManager$refreshActiveTasks$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1092:1\n774#2:1093\n865#2,2:1094\n1068#2:1096\n1563#2:1097\n1634#2,3:1098\n1869#2:1101\n1870#2:1103\n1#3:1102\n*S KotlinDebug\n*F\n+ 1 TemplateShareTaskManager.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/card/TemplateShareTaskManager$refreshActiveTasks$1\n*L\n985#1:1093\n985#1:1094,2\n986#1:1096\n988#1:1097\n988#1:1098,3\n989#1:1101\n989#1:1103\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateShareTaskManager$refreshActiveTasks$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $reason;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 TemplateShareTaskManager.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/card/TemplateShareTaskManager$refreshActiveTasks$1\n*L\n1#1,328:1\n986#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((LocalShareTask) t2).getUpdateTimemillis()), Long.valueOf(((LocalShareTask) t).getUpdateTimemillis()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateShareTaskManager$refreshActiveTasks$1(String str, Continuation<? super TemplateShareTaskManager$refreshActiveTasks$1> continuation) {
        super(2, continuation);
        this.$reason = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TemplateShareTaskManager$refreshActiveTasks$1 templateShareTaskManager$refreshActiveTasks$1 = new TemplateShareTaskManager$refreshActiveTasks$1(this.$reason, continuation);
        templateShareTaskManager$refreshActiveTasks$1.L$0 = obj;
        return templateShareTaskManager$refreshActiveTasks$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        LocalShareTaskStore localShareTaskStore = TemplateShareTaskManager.localStore;
        if (localShareTaskStore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localStore");
            localShareTaskStore = null;
        }
        List<LocalShareTask> listA = localShareTaskStore.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listA) {
            if (TemplateShareTaskManager.a.R((LocalShareTask) obj2)) {
                arrayList.add(obj2);
            }
        }
        List listTake = CollectionsKt.take(CollectionsKt.sortedWith(arrayList, new a()), 20);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        Iterator it = listTake.iterator();
        while (it.hasNext()) {
            arrayList2.add(Boxing.boxLong(((LocalShareTask) it.next()).getShareId()));
        }
        String str = this.$reason;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            long jLongValue = ((Number) it2.next()).longValue();
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(TemplateShareTaskManager.a.i0(jLongValue));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
                TemplateShareTaskManager.a.A(jLongValue, (ShareStatusResp) objM4889constructorimpl);
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.g("TemplateShareTaskManager", "refreshActiveTasks(" + str + ") failed shareId=" + jLongValue + " " + thM4892exceptionOrNullimpl.getMessage());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TemplateShareTaskManager$refreshActiveTasks$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
