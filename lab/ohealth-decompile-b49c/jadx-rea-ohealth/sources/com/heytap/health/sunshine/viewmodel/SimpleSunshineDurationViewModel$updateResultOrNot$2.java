package com.heytap.health.sunshine.viewmodel;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserPreference;
import com.heytap.health.base.R$string;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.xt7;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.viewmodel.SimpleSunshineDurationViewModel$updateResultOrNot$2", f = "SimpleSunshineDurationViewModel.kt", i = {1, 1, 2, 2, 2, 3, 3, 3, 4}, l = {100, 121, 125, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 140}, m = "invokeSuspend", n = {"ssoid", "userPreference", "ssoid", "userPreference", "result", "ssoid", "userPreference", "result", "e"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0"})
/* loaded from: classes11.dex */
public final class SimpleSunshineDurationViewModel$updateResultOrNot$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ int $minutes;
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $onSuccess;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SimpleSunshineDurationViewModel this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.sunshine.viewmodel.SimpleSunshineDurationViewModel$updateResultOrNot$2$1", f = "SimpleSunshineDurationViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.sunshine.viewmodel.SimpleSunshineDurationViewModel$updateResultOrNot$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            xt7.l(R$string.lib_base_network_error);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.sunshine.viewmodel.SimpleSunshineDurationViewModel$updateResultOrNot$2$2", f = "SimpleSunshineDurationViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.sunshine.viewmodel.SimpleSunshineDurationViewModel$updateResultOrNot$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SimpleSunshineDurationViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SimpleSunshineDurationViewModel simpleSunshineDurationViewModel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = simpleSunshineDurationViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            xt7.l(this.this$0.v());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.sunshine.viewmodel.SimpleSunshineDurationViewModel$updateResultOrNot$2$3", f = "SimpleSunshineDurationViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.sunshine.viewmodel.SimpleSunshineDurationViewModel$updateResultOrNot$2$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SimpleSunshineDurationViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(SimpleSunshineDurationViewModel simpleSunshineDurationViewModel, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = simpleSunshineDurationViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            xt7.l(this.this$0.v());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SimpleSunshineDurationViewModel$updateResultOrNot$2(SimpleSunshineDurationViewModel simpleSunshineDurationViewModel, int i, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super SimpleSunshineDurationViewModel$updateResultOrNot$2> continuation) {
        super(2, continuation);
        this.this$0 = simpleSunshineDurationViewModel;
        this.$minutes = i;
        this.$onSuccess = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SimpleSunshineDurationViewModel$updateResultOrNot$2(this.this$0, this.$minutes, this.$onSuccess, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x01c3, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r1, r3, r13) != r0) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e3 A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:13:0x0036, B:18:0x004a, B:46:0x0108, B:21:0x0057, B:41:0x00d6, B:43:0x00e3, B:47:0x012c, B:22:0x005c, B:30:0x007c, B:25:0x0063, B:27:0x0069, B:32:0x0081, B:34:0x008b, B:37:0x0093, B:50:0x017a), top: B:57:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012c A[Catch: Exception -> 0x003b, TryCatch #0 {Exception -> 0x003b, blocks: (B:13:0x0036, B:18:0x004a, B:46:0x0108, B:21:0x0057, B:41:0x00d6, B:43:0x00e3, B:47:0x012c, B:22:0x005c, B:30:0x007c, B:25:0x0063, B:27:0x0069, B:32:0x0081, B:34:0x008b, B:37:0x0093, B:50:0x017a), top: B:57:0x000d }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        UserPreference userPreference;
        String str;
        CommonBackBean commonBackBean;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = false;
        try {
        } catch (Exception e) {
            f2b.d(this.this$0.TAG, "Failed to save sunshine duration: " + e.getMessage(), e);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(e);
            this.L$1 = null;
            this.L$2 = null;
            this.label = 5;
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!wrc.e()) {
                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
                this.label = 1;
                if (BuildersKt.withContext(main2, anonymousClass1, this) == coroutine_suspended) {
                }
                return Boxing.boxBoolean(false);
            }
            String ssoid = bm.a().getSsoid();
            if (ssoid != null && ssoid.length() != 0) {
                userPreference = new UserPreference();
                SimpleSunshineDurationViewModel simpleSunshineDurationViewModel = this.this$0;
                int i2 = this.$minutes;
                userPreference.setSsoid(ssoid);
                userPreference.setKey(simpleSunshineDurationViewModel.SUNSHINE_DURATION_KEY);
                userPreference.setValue(String.valueOf(i2));
                userPreference.setPushToCloud(true);
                ocd<CommonBackBean> userPreference2 = SportHealthDataAPI.getInstance().setUserPreference(userPreference, true);
                Intrinsics.checkNotNullExpressionValue(userPreference2, "setUserPreference(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(ssoid);
                this.L$1 = SpillingKt.nullOutSpilledVariable(userPreference);
                this.label = 2;
                Object objC = qeh.c(userPreference2, this);
                if (objC != coroutine_suspended) {
                    str = ssoid;
                    obj = objC;
                    Intrinsics.checkNotNullExpressionValue(obj, "awaitOnce(...)");
                    commonBackBean = (CommonBackBean) obj;
                    if (commonBackBean.getErrorCode() != 0) {
                    }
                }
            }
            f2b.c(this.this$0.TAG, "ssoid is empty, cannot save");
            return Boxing.boxBoolean(false);
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(false);
        }
        if (i == 2) {
            userPreference = (UserPreference) this.L$1;
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            Intrinsics.checkNotNullExpressionValue(obj, "awaitOnce(...)");
            commonBackBean = (CommonBackBean) obj;
            if (commonBackBean.getErrorCode() != 0) {
                this.this$0.y(this.$minutes);
                Function1<Continuation<? super Unit>, Object> function1 = this.$onSuccess;
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = SpillingKt.nullOutSpilledVariable(userPreference);
                this.L$2 = SpillingKt.nullOutSpilledVariable(commonBackBean);
                this.label = 3;
                if (function1.invoke(this) == coroutine_suspended) {
                }
                f2b.c(this.this$0.TAG, "Save sunshine duration success: " + this.$minutes + " minutes");
                z = true;
            } else {
                f2b.c(this.this$0.TAG, "Failed to save sunshine duration to database, minutes=" + this.$minutes + ", errorCode=" + commonBackBean.getErrorCode());
                MainCoroutineDispatcher main3 = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = SpillingKt.nullOutSpilledVariable(userPreference);
                this.L$2 = SpillingKt.nullOutSpilledVariable(commonBackBean);
                this.label = 4;
                if (BuildersKt.withContext(main3, anonymousClass2, this) == coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i == 3) {
            ResultKt.throwOnFailure(obj);
            f2b.c(this.this$0.TAG, "Save sunshine duration success: " + this.$minutes + " minutes");
            z = true;
        } else if (i == 4) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(z);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((SimpleSunshineDurationViewModel$updateResultOrNot$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
