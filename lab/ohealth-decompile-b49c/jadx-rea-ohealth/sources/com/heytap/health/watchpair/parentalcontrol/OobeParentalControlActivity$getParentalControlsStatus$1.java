package com.heytap.health.watchpair.parentalcontrol;

import com.heytap.health.watchpair.parentalcontrol.OobeParentalControlActivity$getParentalControlsStatus$1;
import com.oplus.aiunit.vision.ParentalControlsItemBean;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchpair.parentalcontrol.OobeParentalControlActivity$getParentalControlsStatus$1", f = "OobeParentalControlActivity.kt", i = {0, 1, 1}, l = {110, 117}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "status"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class OobeParentalControlActivity$getParentalControlsStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OobeParentalControlActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchpair.parentalcontrol.OobeParentalControlActivity$getParentalControlsStatus$1$1", f = "OobeParentalControlActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchpair.parentalcontrol.OobeParentalControlActivity$getParentalControlsStatus$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ OobeParentalControlActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OobeParentalControlActivity oobeParentalControlActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = oobeParentalControlActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(OobeParentalControlActivity oobeParentalControlActivity) {
            oobeParentalControlActivity.vb();
            return Unit.INSTANCE;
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
            final OobeParentalControlActivity oobeParentalControlActivity = this.this$0;
            oobeParentalControlActivity.Db(new Function0() { // from class: com.heytap.health.watchpair.parentalcontrol.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OobeParentalControlActivity$getParentalControlsStatus$1.AnonymousClass1.invokeSuspend$lambda$0(oobeParentalControlActivity);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchpair.parentalcontrol.OobeParentalControlActivity$getParentalControlsStatus$1$2", f = "OobeParentalControlActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchpair.parentalcontrol.OobeParentalControlActivity$getParentalControlsStatus$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<ParentalControlsItemBean> $appList;
        int label;
        final /* synthetic */ OobeParentalControlActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List<ParentalControlsItemBean> list, OobeParentalControlActivity oobeParentalControlActivity, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$appList = list;
            this.this$0 = oobeParentalControlActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(OobeParentalControlActivity oobeParentalControlActivity) {
            oobeParentalControlActivity.vb();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$appList, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$appList == null) {
                final OobeParentalControlActivity oobeParentalControlActivity = this.this$0;
                oobeParentalControlActivity.Db(new Function0() { // from class: com.heytap.health.watchpair.parentalcontrol.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OobeParentalControlActivity$getParentalControlsStatus$1.AnonymousClass2.invokeSuspend$lambda$0(oobeParentalControlActivity);
                    }
                });
            } else {
                this.this$0.Cb();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OobeParentalControlActivity$getParentalControlsStatus$1(OobeParentalControlActivity oobeParentalControlActivity, Continuation<? super OobeParentalControlActivity$getParentalControlsStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = oobeParentalControlActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OobeParentalControlActivity$getParentalControlsStatus$1 oobeParentalControlActivity$getParentalControlsStatus$1 = new OobeParentalControlActivity$getParentalControlsStatus$1(this.this$0, continuation);
        oobeParentalControlActivity$getParentalControlsStatus$1.L$0 = obj;
        return oobeParentalControlActivity$getParentalControlsStatus$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        if (r8 == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ParentalControlViewModel parentalControlViewModelWb = this.this$0.wb();
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = parentalControlViewModelWb.s(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass2((List) obj, this.this$0, null), 2, null);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(this.this$0, null), 2, null);
            return Unit.INSTANCE;
        }
        ParentalControlViewModel parentalControlViewModelWb2 = this.this$0.wb();
        this.L$0 = coroutineScope;
        this.L$1 = SpillingKt.nullOutSpilledVariable(bool);
        this.label = 2;
        obj = parentalControlViewModelWb2.r(this);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OobeParentalControlActivity$getParentalControlsStatus$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
