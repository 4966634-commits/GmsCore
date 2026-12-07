package com.heytap.health.menstrual_period.notify;

import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.u1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.notify.MenstrualNotification$notifyFirstDayTimeWithCheck$1", f = "MenstrualNotification.kt", i = {0, 0, 0, 0, 1, 1}, l = {Opcodes.IF_ICMPNE, 180}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "menstrualService", "$i$a$-runCatching-MenstrualNotification$notifyFirstDayTimeWithCheck$1$shouldShow$1", "$this$launch", "shouldShow"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "Z$0"})
/* loaded from: classes10.dex */
public final class MenstrualNotification$notifyFirstDayTimeWithCheck$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    final /* synthetic */ MenstrualNotification this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.menstrual_period.notify.MenstrualNotification$notifyFirstDayTimeWithCheck$1$1", f = "MenstrualNotification.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.menstrual_period.notify.MenstrualNotification$notifyFirstDayTimeWithCheck$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MenstrualNotification this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MenstrualNotification menstrualNotification, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = menstrualNotification;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.h();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenstrualNotification$notifyFirstDayTimeWithCheck$1(MenstrualNotification menstrualNotification, Continuation<? super MenstrualNotification$notifyFirstDayTimeWithCheck$1> continuation) {
        super(2, continuation);
        this.this$0 = menstrualNotification;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MenstrualNotification$notifyFirstDayTimeWithCheck$1 menstrualNotification$notifyFirstDayTimeWithCheck$1 = new MenstrualNotification$notifyFirstDayTimeWithCheck$1(this.this$0, continuation);
        menstrualNotification$notifyFirstDayTimeWithCheck$1.L$0 = obj;
        return menstrualNotification$notifyFirstDayTimeWithCheck$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0112, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r2, r4, r8) == r1) goto L41;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
        } catch (Throwable th) {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Result.Companion companion2 = Result.INSTANCE;
            Object objNavigation = u1.c().a("/menstrual/MenstrualService").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.menstrual.inter.MenstrualService");
            MenstrualService menstrualService = (MenstrualService) objNavigation;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$2 = SpillingKt.nullOutSpilledVariable(menstrualService);
            this.I$0 = 0;
            this.label = 1;
            obj = menstrualService.z2(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        Cycle cycle = (Cycle) ((Pair) obj).getFirst();
        if (cycle == null || cycle.e().isEmpty()) {
            f2b.v("MenstrualNotification", "notifyFirstDayTimeWithCheck: cycleData empty, skip");
            z = false;
        } else {
            PeriodCloseStatus closeStatus = ((Period) CollectionsKt.first((List) cycle.e())).getCloseStatus();
            if (closeStatus != PeriodCloseStatus.PREDICT) {
                z = false;
            }
            if (!z) {
                f2b.o("MenstrualNotification", "notifyFirstDayTimeWithCheck: period already started, status=" + closeStatus + ", skip");
            }
        }
        objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxBoolean(z));
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g("MenstrualNotification", "notifyFirstDayTimeWithCheck error: " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = Boxing.boxBoolean(false);
        }
        boolean zBooleanValue = ((Boolean) objM4889constructorimpl).booleanValue();
        if (zBooleanValue) {
            CoroutineContext coroutineContextF = fw8.a.f();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = null;
            this.L$2 = null;
            this.Z$0 = zBooleanValue;
            this.label = 2;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MenstrualNotification$notifyFirstDayTimeWithCheck$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
