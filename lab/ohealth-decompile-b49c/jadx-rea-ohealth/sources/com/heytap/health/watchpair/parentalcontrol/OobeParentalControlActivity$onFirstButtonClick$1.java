package com.heytap.health.watchpair.parentalcontrol;

import com.heytap.health.watchpair.R$string;
import com.oplus.aiunit.vision.ParentalControlsItemBean;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.xkd;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchpair.parentalcontrol.OobeParentalControlActivity$onFirstButtonClick$1", f = "OobeParentalControlActivity.kt", i = {0, 0, 1, 1, 1}, l = {89, 91}, m = "invokeSuspend", n = {"$this$launch", "appList", "$this$launch", "appList", "enableResult"}, s = {"L$0", "L$1", "L$0", "L$1", "Z$0"})
/* loaded from: classes2.dex */
public final class OobeParentalControlActivity$onFirstButtonClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    final /* synthetic */ OobeParentalControlActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchpair.parentalcontrol.OobeParentalControlActivity$onFirstButtonClick$1$1", f = "OobeParentalControlActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchpair.parentalcontrol.OobeParentalControlActivity$onFirstButtonClick$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ OobeParentalControlActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OobeParentalControlActivity oobeParentalControlActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = oobeParentalControlActivity;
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
            xkd.B(this.this$0);
            this.this$0.finish();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watchpair.parentalcontrol.OobeParentalControlActivity$onFirstButtonClick$1$2", f = "OobeParentalControlActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watchpair.parentalcontrol.OobeParentalControlActivity$onFirstButtonClick$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ OobeParentalControlActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OobeParentalControlActivity oobeParentalControlActivity, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = oobeParentalControlActivity;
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
            this.this$0.Cb();
            iin.e(this.this$0.getString(R$string.settings_operation_failed));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OobeParentalControlActivity$onFirstButtonClick$1(OobeParentalControlActivity oobeParentalControlActivity, Continuation<? super OobeParentalControlActivity$onFirstButtonClick$1> continuation) {
        super(2, continuation);
        this.this$0 = oobeParentalControlActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OobeParentalControlActivity$onFirstButtonClick$1 oobeParentalControlActivity$onFirstButtonClick$1 = new OobeParentalControlActivity$onFirstButtonClick$1(this.this$0, continuation);
        oobeParentalControlActivity$onFirstButtonClick$1.L$0 = obj;
        return oobeParentalControlActivity$onFirstButtonClick$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x009c, code lost:
    
        if (r9 == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List<ParentalControlsItemBean> value;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            value = this.this$0.wb().o().getValue();
            gp4.a(this.this$0.TAG, "send " + value);
            if (value == null) {
                gp4.a(this.this$0.TAG, "send appList is null");
                return Unit.INSTANCE;
            }
            ParentalControlViewModel parentalControlViewModelWb = this.this$0.wb();
            this.L$0 = coroutineScope;
            this.L$1 = value;
            this.label = 1;
            obj = parentalControlViewModelWb.u(true, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(this.this$0, null), 2, null);
                return Unit.INSTANCE;
            }
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass2(this.this$0, null), 2, null);
            return Unit.INSTANCE;
        }
        value = (List) this.L$1;
        ResultKt.throwOnFailure(obj);
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            ParentalControlViewModel parentalControlViewModelWb2 = this.this$0.wb();
            this.L$0 = coroutineScope;
            this.L$1 = SpillingKt.nullOutSpilledVariable(value);
            this.Z$0 = zBooleanValue;
            this.label = 2;
            obj = parentalControlViewModelWb2.t(value, this);
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass2(this.this$0, null), 2, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OobeParentalControlActivity$onFirstButtonClick$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
