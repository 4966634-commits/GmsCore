package com.heytap.health.watchpair.parentalcontrol;

import com.heytap.health.watchpair.parentalcontrol.ParentalControlActivity$getParentalControlsStatus$1;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchpair.parentalcontrol.ParentalControlActivity$getParentalControlsStatus$1", f = "ParentalControlActivity.kt", i = {0, 1, 1, 1}, l = {73, 85}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "status", "statusError"}, s = {"L$0", "L$0", "L$1", "L$2"})
/* loaded from: classes2.dex */
public final class ParentalControlActivity$getParentalControlsStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ParentalControlActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchpair.parentalcontrol.ParentalControlActivity$getParentalControlsStatus$1$1", f = "ParentalControlActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchpair.parentalcontrol.ParentalControlActivity$getParentalControlsStatus$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $statusError;
        int label;
        final /* synthetic */ ParentalControlActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.BooleanRef booleanRef, ParentalControlActivity parentalControlActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$statusError = booleanRef;
            this.this$0 = parentalControlActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(ParentalControlActivity parentalControlActivity) {
            parentalControlActivity.ta();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$statusError, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$statusError.element) {
                final ParentalControlActivity parentalControlActivity = this.this$0;
                parentalControlActivity.Da(new Function0() { // from class: com.heytap.health.watchpair.parentalcontrol.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ParentalControlActivity$getParentalControlsStatus$1.AnonymousClass1.invokeSuspend$lambda$0(parentalControlActivity);
                    }
                });
            } else {
                this.this$0.l();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchpair.parentalcontrol.ParentalControlActivity$getParentalControlsStatus$1$2", f = "ParentalControlActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchpair.parentalcontrol.ParentalControlActivity$getParentalControlsStatus$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $statusError;
        int label;
        final /* synthetic */ ParentalControlActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.BooleanRef booleanRef, ParentalControlActivity parentalControlActivity, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$statusError = booleanRef;
            this.this$0 = parentalControlActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(ParentalControlActivity parentalControlActivity) {
            parentalControlActivity.ta();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$statusError, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$statusError.element) {
                final ParentalControlActivity parentalControlActivity = this.this$0;
                parentalControlActivity.Da(new Function0() { // from class: com.heytap.health.watchpair.parentalcontrol.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ParentalControlActivity$getParentalControlsStatus$1.AnonymousClass2.invokeSuspend$lambda$0(parentalControlActivity);
                    }
                });
            } else {
                this.this$0.Ca();
                this.this$0.Ba();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParentalControlActivity$getParentalControlsStatus$1(ParentalControlActivity parentalControlActivity, Continuation<? super ParentalControlActivity$getParentalControlsStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = parentalControlActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ParentalControlActivity$getParentalControlsStatus$1 parentalControlActivity$getParentalControlsStatus$1 = new ParentalControlActivity$getParentalControlsStatus$1(this.this$0, continuation);
        parentalControlActivity$getParentalControlsStatus$1.L$0 = obj;
        return parentalControlActivity$getParentalControlsStatus$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ParentalControlViewModel parentalControlViewModelUa = this.this$0.ua();
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = parentalControlViewModelUa.s(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) this.L$2;
            ResultKt.throwOnFailure(obj);
            booleanRef.element = ((List) obj) == null;
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass2(booleanRef, this.this$0, null), 2, null);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Boolean bool = (Boolean) obj;
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        booleanRef2.element = bool == null;
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(booleanRef2, this.this$0, null), 2, null);
        if (booleanRef2.element) {
            return Unit.INSTANCE;
        }
        ParentalControlViewModel parentalControlViewModelUa2 = this.this$0.ua();
        this.L$0 = coroutineScope;
        this.L$1 = SpillingKt.nullOutSpilledVariable(bool);
        this.L$2 = booleanRef2;
        this.label = 2;
        obj = parentalControlViewModelUa2.r(this);
        if (obj != coroutine_suspended) {
            booleanRef = booleanRef2;
            booleanRef.element = ((List) obj) == null;
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass2(booleanRef, this.this$0, null), 2, null);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ParentalControlActivity$getParentalControlsStatus$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
