package com.heytap.health.menstrual_period.notify;

import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.r0c;
import com.oplus.aiunit.vision.v2b;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.notify.MenstrualAlarmImpl$createAlarm$1", f = "MenstrualAlarmImpl.kt", i = {0}, l = {56}, m = "invokeSuspend", n = {"$i$a$-runCatching-MenstrualAlarmImpl$createAlarm$1$1"}, s = {"I$0"})
/* loaded from: classes10.dex */
public final class MenstrualAlarmImpl$createAlarm$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ MenstrualAlarmImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenstrualAlarmImpl$createAlarm$1(MenstrualAlarmImpl menstrualAlarmImpl, Continuation<? super MenstrualAlarmImpl$createAlarm$1> continuation) {
        super(2, continuation);
        this.this$0 = menstrualAlarmImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MenstrualAlarmImpl$createAlarm$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0228  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        MenstrualAlarmImpl menstrualAlarmImpl;
        Object objZ2;
        Cycle cycle;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                menstrualAlarmImpl = this.this$0;
                Result.Companion companion = Result.INSTANCE;
                MenstrualService menstrualServiceL4 = menstrualAlarmImpl.l4();
                this.L$0 = menstrualAlarmImpl;
                this.I$0 = 0;
                this.label = 1;
                objZ2 = menstrualServiceL4.z2(this);
                if (objZ2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                MenstrualAlarmImpl menstrualAlarmImpl2 = (MenstrualAlarmImpl) this.L$0;
                ResultKt.throwOnFailure(obj);
                menstrualAlarmImpl = menstrualAlarmImpl2;
                objZ2 = obj;
            }
            cycle = (Cycle) ((Pair) objZ2).getFirst();
            try {
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            str = "MenstrualAlarm";
        }
        if (cycle == null || cycle.e().isEmpty()) {
            f2b.v("MenstrualAlarm", "createAlarm cycleData is empty, clearAllAlarm. cycleData=" + cycle);
            menstrualAlarmImpl.x3();
            return Unit.INSTANCE;
        }
        menstrualAlarmImpl.x3();
        if (!r0c.F()) {
            f2b.v("MenstrualAlarm", "createAlarm switch is closed");
            return Unit.INSTANCE;
        }
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        String str2 = "current time=" + z45.u(timeInMillis) + ", cycleData=" + cycle;
        f2b.c("MenstrualAlarm", "createAlarm. dataLog=" + str2);
        v2b.e("MenstrualAlarm", "createAlarm. " + str2);
        long j = (long) 36000000;
        long startDate = cycle.getStartDate() + j;
        LocalDate localDateMinusDays = z45.t(((Period) CollectionsKt.last((List) cycle.e())).getEndDate()).minusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        long jX = z45.x(localDateMinusDays) + j;
        long endDate = ((Period) CollectionsKt.last((List) cycle.e())).getEndDate() + 72000000;
        try {
            str = "MenstrualAlarm";
            f2b.o(str, "time = " + timeInMillis + " ;startNotifyTime = " + startDate + " ; delayNotifyTime = " + jX + " ; endNotifyTime = " + endDate);
            if (timeInMillis < startDate) {
                if (cycle.e().get(0).getCloseStatus() == PeriodCloseStatus.PREDICT) {
                    menstrualAlarmImpl.r4(menstrualAlarmImpl.n4(startDate), str2);
                    menstrualAlarmImpl.p4(menstrualAlarmImpl.n4(jX), str2);
                } else {
                    menstrualAlarmImpl.q4(menstrualAlarmImpl.n4(endDate), str2);
                }
            } else if (timeInMillis < jX) {
                if (cycle.e().get(0).getCloseStatus() == PeriodCloseStatus.PREDICT) {
                    menstrualAlarmImpl.p4(menstrualAlarmImpl.n4(jX), str2);
                } else {
                    menstrualAlarmImpl.q4(menstrualAlarmImpl.n4(endDate), str2);
                }
            } else if (timeInMillis >= endDate) {
                LocalDate localDateMinusDays2 = z45.t(cycle.getEndDate()).minusDays(2L);
                Intrinsics.checkNotNullExpressionValue(localDateMinusDays2, "minusDays(...)");
                long jX2 = z45.x(localDateMinusDays2) + j;
                if (timeInMillis < jX2) {
                    menstrualAlarmImpl.s4(menstrualAlarmImpl.n4(jX2), str2);
                }
                PeriodCloseStatus closeStatus = ((Period) CollectionsKt.last((List) cycle.e())).getCloseStatus();
                if (closeStatus == PeriodCloseStatus.AUTO_CLOSE || closeStatus == PeriodCloseStatus.MANUAL_CLOSE) {
                    LocalDate localDatePlusDays = z45.t(cycle.getEndDate()).plusDays(1L);
                    Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                    menstrualAlarmImpl.r4(menstrualAlarmImpl.n4(z45.x(localDatePlusDays) + j), str2);
                }
            } else if (((Period) CollectionsKt.last((List) cycle.e())).getCloseStatus() == PeriodCloseStatus.OPENING) {
                menstrualAlarmImpl.q4(menstrualAlarmImpl.n4(endDate), str2);
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            th = th3;
            str = "MenstrualAlarm";
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
            }
            return Unit.INSTANCE;
        }
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g(str, "createAlarm e:" + thM4892exceptionOrNullimpl.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MenstrualAlarmImpl$createAlarm$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
