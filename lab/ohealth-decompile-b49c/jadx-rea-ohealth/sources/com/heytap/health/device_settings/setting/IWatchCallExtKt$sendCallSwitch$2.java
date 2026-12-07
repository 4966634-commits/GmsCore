package com.heytap.health.device_settings.setting;

import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f46;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device_settings.setting.IWatchCallExtKt$sendCallSwitch$2", f = "IWatchCallExt.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {36, 42, 46}, m = "invokeSuspend", n = {"$this$coroutineScope", "deviceStateToast", "$this$coroutineScope", "$this$invokeSuspend_u24lambda_u240", "deviceStateToast", "$i$a$-runCatching-IWatchCallExtKt$sendCallSwitch$2$2", "$this$coroutineScope", "it", "deviceStateToast", "$i$a$-getOrElse-IWatchCallExtKt$sendCallSwitch$2$3"}, s = {"L$0", "I$0", "L$0", "L$2", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class IWatchCallExtKt$sendCallSwitch$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ boolean $enable;
    final /* synthetic */ String $mac;
    final /* synthetic */ Function1<byte[], T> $parse;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.device_settings.setting.IWatchCallExtKt$sendCallSwitch$2$1", f = "IWatchCallExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.device_settings.setting.IWatchCallExtKt$sendCallSwitch$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $deviceStateToast;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$deviceStateToast = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$deviceStateToast, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            iin.e(jf8.a().getString(this.$deviceStateToast));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IWatchCallExtKt$sendCallSwitch$2(boolean z, String str, Function1<? super byte[], ? extends T> function1, Continuation<? super IWatchCallExtKt$sendCallSwitch$2> continuation) {
        super(2, continuation);
        this.$enable = z;
        this.$mac = str;
        this.$parse = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IWatchCallExtKt$sendCallSwitch$2 iWatchCallExtKt$sendCallSwitch$2 = new IWatchCallExtKt$sendCallSwitch$2(this.$enable, this.$mac, this.$parse, continuation);
        iWatchCallExtKt$sendCallSwitch$2.L$0 = obj;
        return iWatchCallExtKt$sendCallSwitch$2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0086, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r0, r1, r18) == r11) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        String str;
        boolean z;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        Throwable th;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.c(IWatchCallExtKt.a, "switchCall to " + this.$enable);
            int iC = f46.a(this.$mac).C(true);
            if (iC != -1) {
                CoroutineContext coroutineContextF = fw8.a.f();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(iC, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = iC;
                this.label = 1;
            } else {
                String str2 = this.$mac;
                boolean z2 = this.$enable;
                Function1<byte[], T> function1 = this.$parse;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    MessageEvent messageEventQ0 = d5c.q0(z2);
                    Intrinsics.checkNotNullExpressionValue(messageEventQ0, "setIWatchCallSwitchStatus(...)");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = str2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.I$0 = iC;
                    this.Z$0 = z2;
                    this.I$1 = 0;
                    this.label = 2;
                    i = iC;
                    try {
                        if (DeviceUtilsKt.e(str2, messageEventQ0, function1, null, 0L, 0, this, 56, null) != coroutine_suspended) {
                            str = str2;
                            z = z2;
                            i2 = i;
                            lo4.businessApi.e(str, z);
                            objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxBoolean(true));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i2 = i;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                        if (thM4892exceptionOrNullimpl == null) {
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    i = iC;
                }
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(false);
        }
        if (i3 != 2) {
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            th = (Throwable) this.L$1;
            ResultKt.throwOnFailure(obj);
            gp4.b(IWatchCallExtKt.a, "sendCallSwitch fail " + th.getMessage());
            return Boxing.boxBoolean(false);
        }
        z = this.Z$0;
        i2 = this.I$0;
        str = (String) this.L$1;
        try {
            ResultKt.throwOnFailure(obj);
            lo4.businessApi.e(str, z);
            objM4889constructorimpl = Result.m4889constructorimpl(Boxing.boxBoolean(true));
        } catch (Throwable th4) {
            th = th4;
            Result.Companion companion22 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl == null) {
            }
        }
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return objM4889constructorimpl;
        }
        CoroutineContext coroutineContextF2 = fw8.a.f();
        IWatchCallExtKt$sendCallSwitch$2$3$1 iWatchCallExtKt$sendCallSwitch$2$3$1 = new IWatchCallExtKt$sendCallSwitch$2$3$1(null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = thM4892exceptionOrNullimpl;
        this.L$2 = null;
        this.I$0 = i2;
        this.I$1 = 0;
        this.label = 3;
        if (BuildersKt.withContext(coroutineContextF2, iWatchCallExtKt$sendCallSwitch$2$3$1, this) != coroutine_suspended) {
            th = thM4892exceptionOrNullimpl;
            gp4.b(IWatchCallExtKt.a, "sendCallSwitch fail " + th.getMessage());
            return Boxing.boxBoolean(false);
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((IWatchCallExtKt$sendCallSwitch$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
