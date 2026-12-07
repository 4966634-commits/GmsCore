package com.heytap.health.menstrual_period.ui;

import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.viewmodel.PeriodSettingViewModel;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.wyl;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.ui.PeriodSettingActivity$onConfirmClearPeriodData$1", f = "PeriodSettingActivity.kt", i = {0, 1, 2}, l = {312, 323, 323}, m = "invokeSuspend", n = {"isClearSuccess", "isClearSuccess", "isClearSuccess"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes10.dex */
public final class PeriodSettingActivity$onConfirmClearPeriodData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $loadingStartTime;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PeriodSettingActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.menstrual_period.ui.PeriodSettingActivity$onConfirmClearPeriodData$1$1", f = "PeriodSettingActivity.kt", i = {}, l = {325}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.menstrual_period.ui.PeriodSettingActivity$onConfirmClearPeriodData$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $isClearSuccess;
        final /* synthetic */ long $loadingStartTime;
        int label;
        final /* synthetic */ PeriodSettingActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PeriodSettingActivity periodSettingActivity, long j, Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = periodSettingActivity;
            this.$loadingStartTime = j;
            this.$isClearSuccess = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$loadingStartTime, this.$isClearSuccess, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PeriodSettingActivity periodSettingActivity = this.this$0;
                long j = this.$loadingStartTime;
                this.label = 1;
                if (periodSettingActivity.ob(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.closeDialogLoading();
            if (this.$isClearSuccess.element) {
                this.this$0.tb();
            } else {
                iin.e(w0h.j(R$string.health_menstrual_period_clear_period_data_failed));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodSettingActivity$onConfirmClearPeriodData$1(PeriodSettingActivity periodSettingActivity, long j, Continuation<? super PeriodSettingActivity$onConfirmClearPeriodData$1> continuation) {
        super(2, continuation);
        this.this$0 = periodSettingActivity;
        this.$loadingStartTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PeriodSettingActivity$onConfirmClearPeriodData$1(this.this$0, this.$loadingStartTime, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b1, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r12, r5, r11) != r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e A[Catch: all -> 0x008e, TRY_LEAVE, TryCatch #1 {all -> 0x008e, blocks: (B:21:0x0062, B:23:0x006e), top: B:40:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref.BooleanRef booleanRef;
        Ref.BooleanRef booleanRef2;
        Ref.BooleanRef booleanRef3;
        CoroutineContext coroutineContextC;
        AnonymousClass1 anonymousClass1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef4 = new Ref.BooleanRef();
            try {
                PeriodSettingViewModel periodSettingViewModelSb = this.this$0.sb();
                this.L$0 = booleanRef4;
                this.L$1 = booleanRef4;
                this.label = 1;
                Object objV = periodSettingViewModelSb.v(this);
                if (objV != coroutine_suspended) {
                    booleanRef2 = booleanRef4;
                    obj = objV;
                    booleanRef3 = booleanRef2;
                    booleanRef3.element = ((Boolean) obj).booleanValue();
                    if (booleanRef2.element) {
                    }
                    CoroutineContext coroutineContextC2 = fw8.a.c("ClearPeriod");
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1(this.this$0, this.$loadingStartTime, booleanRef2, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(booleanRef2);
                    this.L$1 = null;
                    this.label = 2;
                }
            } catch (Throwable th) {
                th = th;
                booleanRef = booleanRef4;
                coroutineContextC = fw8.a.c("ClearPeriod");
                anonymousClass1 = new AnonymousClass1(this.this$0, this.$loadingStartTime, booleanRef, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(booleanRef);
                this.L$1 = th;
                this.label = 3;
                if (BuildersKt.withContext(coroutineContextC, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw th;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Throwable th2 = (Throwable) this.L$1;
                ResultKt.throwOnFailure(obj);
                throw th2;
            }
            booleanRef3 = (Ref.BooleanRef) this.L$1;
            Ref.BooleanRef booleanRef5 = (Ref.BooleanRef) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                booleanRef2 = booleanRef5;
                try {
                    booleanRef3.element = ((Boolean) obj).booleanValue();
                    if (booleanRef2.element) {
                        fl4.INSTANCE.b();
                        this.this$0.pb().x3();
                        new wyl().c();
                        this.this$0.rb().t0();
                    }
                    CoroutineContext coroutineContextC22 = fw8.a.c("ClearPeriod");
                    AnonymousClass1 anonymousClass122 = new AnonymousClass1(this.this$0, this.$loadingStartTime, booleanRef2, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(booleanRef2);
                    this.L$1 = null;
                    this.label = 2;
                } catch (Throwable th3) {
                    th = th3;
                    booleanRef = booleanRef2;
                    coroutineContextC = fw8.a.c("ClearPeriod");
                    anonymousClass1 = new AnonymousClass1(this.this$0, this.$loadingStartTime, booleanRef, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(booleanRef);
                    this.L$1 = th;
                    this.label = 3;
                    if (BuildersKt.withContext(coroutineContextC, anonymousClass1, this) == coroutine_suspended) {
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                booleanRef = booleanRef5;
                coroutineContextC = fw8.a.c("ClearPeriod");
                anonymousClass1 = new AnonymousClass1(this.this$0, this.$loadingStartTime, booleanRef, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(booleanRef);
                this.L$1 = th;
                this.label = 3;
                if (BuildersKt.withContext(coroutineContextC, anonymousClass1, this) == coroutine_suspended) {
                }
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PeriodSettingActivity$onConfirmClearPeriodData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
