package com.heytap.health.step.service;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.sport.services.StepDetailService;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailSuspendRepo;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.c;
import com.oplus.aiunit.vision.DateRangeStat;
import com.oplus.aiunit.vision.RelativeDateRange;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.d8l;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/step/StepDetailService")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/step/service/StepDetailServiceImpl;", "Lcom/heytap/health/sport/services/StepDetailService;", "<init>", "()V", "Landroid/content/Context;", "context", "", "init", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/srg;", "dateRange", "Lcom/oplus/aiunit/vision/a55;", "R", "(Lcom/oplus/aiunit/vision/srg;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepDetailServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepDetailServiceImpl.kt\ncom/heytap/health/step/service/StepDetailServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,147:1\n1869#2,2:148\n*S KotlinDebug\n*F\n+ 1 StepDetailServiceImpl.kt\ncom/heytap/health/step/service/StepDetailServiceImpl\n*L\n64#1:148,2\n*E\n"})
/* loaded from: classes11.dex */
public final class StepDetailServiceImpl implements StepDetailService {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x015a -> B:21:0x0168). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object R(@NotNull RelativeDateRange relativeDateRange, @NotNull Continuation<? super DateRangeStat> continuation) {
        StepDetailServiceImpl$fetchDateRangeStepStat$1 stepDetailServiceImpl$fetchDateRangeStepStat$1;
        int i;
        LocalDate endDate;
        Ref.ObjectRef objectRef;
        Iterator it;
        Ref.ObjectRef objectRef2;
        LocalDate localDate;
        LocalDate localDate2;
        List list;
        StepDetailSuspendRepo stepDetailSuspendRepo;
        LocalDate localDate3;
        Job job;
        Job job2;
        Object obj;
        int i2;
        RelativeDateRange relativeDateRange2;
        if (continuation instanceof StepDetailServiceImpl$fetchDateRangeStepStat$1) {
            stepDetailServiceImpl$fetchDateRangeStepStat$1 = (StepDetailServiceImpl$fetchDateRangeStepStat$1) continuation;
            int i3 = stepDetailServiceImpl$fetchDateRangeStepStat$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                stepDetailServiceImpl$fetchDateRangeStepStat$1.label = i3 - Integer.MIN_VALUE;
            } else {
                stepDetailServiceImpl$fetchDateRangeStepStat$1 = new StepDetailServiceImpl$fetchDateRangeStepStat$1(this, continuation);
            }
        }
        Object obj2 = stepDetailServiceImpl$fetchDateRangeStepStat$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = stepDetailServiceImpl$fetchDateRangeStepStat$1.label;
        if (i4 == 0) {
            i = 0;
            ResultKt.throwOnFailure(obj2);
            LocalDate beforeStartDate = relativeDateRange.getBeforeStartDate();
            LocalDate beforeEndDate = relativeDateRange.getBeforeEndDate();
            LocalDate startDate = relativeDateRange.getStartDate();
            endDate = relativeDateRange.getEndDate();
            StepDetailSuspendRepo stepDetailSuspendRepo2 = new StepDetailSuspendRepo(null, 1, false ? 1 : 0);
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            objectRef = new Ref.ObjectRef();
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new StepDetailServiceImpl$fetchDateRangeStepStat$beforeJob$1(objectRef3, stepDetailSuspendRepo2, beforeStartDate, beforeEndDate, null), 3, null);
            Job jobLaunch$default2 = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new StepDetailServiceImpl$fetchDateRangeStepStat$afterJob$1(objectRef, stepDetailSuspendRepo2, startDate, endDate, null), 3, null);
            List listListOf = CollectionsKt.listOf((Object[]) new Job[]{jobLaunch$default, jobLaunch$default2});
            List list2 = listListOf;
            it = list2.iterator();
            objectRef2 = objectRef3;
            localDate = beforeStartDate;
            localDate2 = startDate;
            list = listListOf;
            stepDetailSuspendRepo = stepDetailSuspendRepo2;
            localDate3 = beforeEndDate;
            job = jobLaunch$default;
            job2 = jobLaunch$default2;
            obj = list2;
            i2 = 0;
            relativeDateRange2 = relativeDateRange;
            if (it.hasNext()) {
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = stepDetailServiceImpl$fetchDateRangeStepStat$1.I$0;
            Iterator it2 = (Iterator) stepDetailServiceImpl$fetchDateRangeStepStat$1.L$12;
            Object obj3 = (Iterable) stepDetailServiceImpl$fetchDateRangeStepStat$1.L$11;
            List list3 = (List) stepDetailServiceImpl$fetchDateRangeStepStat$1.L$10;
            Job job3 = (Job) stepDetailServiceImpl$fetchDateRangeStepStat$1.L$9;
            Job job4 = (Job) stepDetailServiceImpl$fetchDateRangeStepStat$1.L$8;
            Ref.ObjectRef objectRef4 = (Ref.ObjectRef) stepDetailServiceImpl$fetchDateRangeStepStat$1.L$7;
            Ref.ObjectRef objectRef5 = (Ref.ObjectRef) stepDetailServiceImpl$fetchDateRangeStepStat$1.L$6;
            StepDetailSuspendRepo stepDetailSuspendRepo3 = (StepDetailSuspendRepo) stepDetailServiceImpl$fetchDateRangeStepStat$1.L$5;
            LocalDate localDate4 = (LocalDate) stepDetailServiceImpl$fetchDateRangeStepStat$1.L$4;
            LocalDate localDate5 = (LocalDate) stepDetailServiceImpl$fetchDateRangeStepStat$1.L$3;
            LocalDate localDate6 = (LocalDate) stepDetailServiceImpl$fetchDateRangeStepStat$1.L$2;
            LocalDate localDate7 = (LocalDate) stepDetailServiceImpl$fetchDateRangeStepStat$1.L$1;
            relativeDateRange2 = (RelativeDateRange) stepDetailServiceImpl$fetchDateRangeStepStat$1.L$0;
            ResultKt.throwOnFailure(obj2);
            LocalDate localDate8 = localDate6;
            job = job4;
            Job job5 = job3;
            List list4 = list3;
            LocalDate localDate9 = localDate5;
            LocalDate localDate10 = localDate4;
            StepDetailSuspendRepo stepDetailSuspendRepo4 = stepDetailSuspendRepo3;
            Ref.ObjectRef objectRef6 = objectRef5;
            Ref.ObjectRef objectRef7 = objectRef4;
            Iterator it3 = it2;
            localDate = localDate7;
            Object obj4 = obj3;
            obj = obj4;
            localDate3 = localDate8;
            list = list4;
            job2 = job5;
            it = it3;
            objectRef = objectRef7;
            objectRef2 = objectRef6;
            stepDetailSuspendRepo = stepDetailSuspendRepo4;
            endDate = localDate10;
            localDate2 = localDate9;
            i = 0;
            if (it.hasNext()) {
                Object next = it.next();
                RelativeDateRange relativeDateRange3 = relativeDateRange2;
                Job job6 = (Job) next;
                Object obj5 = obj;
                stepDetailServiceImpl$fetchDateRangeStepStat$1.L$0 = SpillingKt.nullOutSpilledVariable(relativeDateRange3);
                stepDetailServiceImpl$fetchDateRangeStepStat$1.L$1 = localDate;
                stepDetailServiceImpl$fetchDateRangeStepStat$1.L$2 = localDate3;
                stepDetailServiceImpl$fetchDateRangeStepStat$1.L$3 = localDate2;
                stepDetailServiceImpl$fetchDateRangeStepStat$1.L$4 = endDate;
                stepDetailServiceImpl$fetchDateRangeStepStat$1.L$5 = stepDetailSuspendRepo;
                stepDetailServiceImpl$fetchDateRangeStepStat$1.L$6 = objectRef2;
                stepDetailServiceImpl$fetchDateRangeStepStat$1.L$7 = objectRef;
                stepDetailServiceImpl$fetchDateRangeStepStat$1.L$8 = SpillingKt.nullOutSpilledVariable(job);
                stepDetailServiceImpl$fetchDateRangeStepStat$1.L$9 = SpillingKt.nullOutSpilledVariable(job2);
                stepDetailServiceImpl$fetchDateRangeStepStat$1.L$10 = SpillingKt.nullOutSpilledVariable(list);
                stepDetailServiceImpl$fetchDateRangeStepStat$1.L$11 = SpillingKt.nullOutSpilledVariable(obj5);
                stepDetailServiceImpl$fetchDateRangeStepStat$1.L$12 = it;
                stepDetailServiceImpl$fetchDateRangeStepStat$1.L$13 = SpillingKt.nullOutSpilledVariable(next);
                stepDetailServiceImpl$fetchDateRangeStepStat$1.L$14 = SpillingKt.nullOutSpilledVariable(job6);
                stepDetailServiceImpl$fetchDateRangeStepStat$1.I$0 = i2;
                stepDetailServiceImpl$fetchDateRangeStepStat$1.I$1 = i;
                stepDetailServiceImpl$fetchDateRangeStepStat$1.label = 1;
                if (job6.join(stepDetailServiceImpl$fetchDateRangeStepStat$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                relativeDateRange2 = relativeDateRange3;
                localDate9 = localDate2;
                localDate10 = endDate;
                stepDetailSuspendRepo4 = stepDetailSuspendRepo;
                objectRef6 = objectRef2;
                objectRef7 = objectRef;
                it3 = it;
                job5 = job2;
                list4 = list;
                localDate8 = localDate3;
                obj4 = obj5;
                obj = obj4;
                localDate3 = localDate8;
                list = list4;
                job2 = job5;
                it = it3;
                objectRef = objectRef7;
                objectRef2 = objectRef6;
                stepDetailSuspendRepo = stepDetailSuspendRepo4;
                endDate = localDate10;
                localDate2 = localDate9;
                i = 0;
                if (it.hasNext()) {
                    T t = objectRef2.element;
                    Intrinsics.checkNotNull(t);
                    StepDetailSuspendRepo stepDetailSuspendRepo5 = stepDetailSuspendRepo;
                    List<StepStat> listF = stepDetailSuspendRepo5.f(localDate, localDate3, (List) t, CollectionsKt.emptyList(), CollectionsKt.emptyList());
                    T t2 = objectRef.element;
                    Intrinsics.checkNotNull(t2);
                    LocalDate localDate11 = endDate;
                    LocalDate localDate12 = localDate2;
                    List<StepStat> listF2 = stepDetailSuspendRepo5.f(localDate12, localDate11, (List) t2, CollectionsKt.emptyList(), CollectionsKt.emptyList());
                    c cVar = new c();
                    d8l d8lVar = new d8l();
                    return new DateRangeStat(c.f(cVar, d8lVar.a(listF), localDate, localDate3, null, null, 24, null), c.f(cVar, d8lVar.a(listF2), localDate12, localDate11, null, null, 24, null), listF, listF2);
                }
            }
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }
}
