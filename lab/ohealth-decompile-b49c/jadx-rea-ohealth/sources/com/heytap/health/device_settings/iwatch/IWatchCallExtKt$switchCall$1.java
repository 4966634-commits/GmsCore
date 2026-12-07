package com.heytap.health.device_settings.iwatch;

import android.content.res.Resources;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.health.base.R$string;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f46;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.iy9;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.device_settings.iwatch.IWatchCallExtKt$switchCall$1", f = "IWatchCallExt.kt", i = {0, 0, 0}, l = {33}, m = "invokeSuspend", n = {"currStatus", "deviceStateToast", "$i$a$-runCatching-IWatchCallExtKt$switchCall$1$1"}, s = {"L$0", "I$0", "I$1"})
/* loaded from: classes10.dex */
final class IWatchCallExtKt$switchCall$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ COUISwitch $couiSwitch;
    final /* synthetic */ String $mac;
    final /* synthetic */ Function1<byte[], Object> $parse;
    int I$0;
    int I$1;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IWatchCallExtKt$switchCall$1(COUISwitch cOUISwitch, String str, Function1<? super byte[], Object> function1, Continuation<? super IWatchCallExtKt$switchCall$1> continuation) {
        super(2, continuation);
        this.$couiSwitch = cOUISwitch;
        this.$mac = str;
        this.$parse = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IWatchCallExtKt$switchCall$1(this.$couiSwitch, this.$mac, this.$parse, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fc  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        Ref.BooleanRef booleanRef;
        IWatchCallExtKt$switchCall$1 iWatchCallExtKt$switchCall$1;
        Throwable th;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            booleanRef = new Ref.BooleanRef();
            booleanRef.element = this.$couiSwitch.isChecked();
            f2b.c(iy9.a, "switchCall to " + booleanRef.element);
            int iC = f46.a(this.$mac).C(true);
            if (iC != -1) {
                iin.e(jf8.a().getString(iC));
                this.$couiSwitch.H();
                boolean zIsChecked = this.$couiSwitch.isChecked();
                boolean z = booleanRef.element;
                if (zIsChecked != z) {
                    this.$couiSwitch.setChecked(z);
                }
                return Unit.INSTANCE;
            }
            String str = this.$mac;
            Function1<byte[], Object> function1 = this.$parse;
            try {
                Result.Companion companion = Result.INSTANCE;
                MessageEvent messageEventQ0 = d5c.q0(!booleanRef.element);
                Intrinsics.checkNotNullExpressionValue(messageEventQ0, "setIWatchCallSwitchStatus(...)");
                this.L$0 = booleanRef;
                this.I$0 = iC;
                this.I$1 = 0;
                this.label = 1;
                iWatchCallExtKt$switchCall$1 = this;
                try {
                    obj = DeviceUtilsKt.e(str, messageEventQ0, function1, null, 0L, 0, iWatchCallExtKt$switchCall$1, 56, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    COUISwitch cOUISwitch = iWatchCallExtKt$switchCall$1.$couiSwitch;
                    thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                    if (thM4892exceptionOrNullimpl != null) {
                    }
                    String str2 = iWatchCallExtKt$switchCall$1.$mac;
                    COUISwitch cOUISwitch2 = iWatchCallExtKt$switchCall$1.$couiSwitch;
                    if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
                    }
                    return Unit.INSTANCE;
                }
            } catch (Throwable th3) {
                th = th3;
                iWatchCallExtKt$switchCall$1 = this;
                th = th;
                Result.Companion companion22 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                COUISwitch cOUISwitch3 = iWatchCallExtKt$switchCall$1.$couiSwitch;
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                String str22 = iWatchCallExtKt$switchCall$1.$mac;
                COUISwitch cOUISwitch22 = iWatchCallExtKt$switchCall$1.$couiSwitch;
                if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
                }
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                iWatchCallExtKt$switchCall$1 = this;
            } catch (Throwable th4) {
                th = th4;
                iWatchCallExtKt$switchCall$1 = this;
                Result.Companion companion222 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                COUISwitch cOUISwitch32 = iWatchCallExtKt$switchCall$1.$couiSwitch;
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                String str222 = iWatchCallExtKt$switchCall$1.$mac;
                COUISwitch cOUISwitch222 = iWatchCallExtKt$switchCall$1.$couiSwitch;
                if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
                }
                return Unit.INSTANCE;
            }
        }
        objM4889constructorimpl = Result.m4889constructorimpl(obj);
        COUISwitch cOUISwitch322 = iWatchCallExtKt$switchCall$1.$couiSwitch;
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            gp4.b(iy9.a, "set fail " + thM4892exceptionOrNullimpl.getMessage());
            iin.e(jf8.b().getString(R$string.lib_base_retry_later));
            cOUISwitch322.toggle();
            cOUISwitch322.H();
        }
        String str2222 = iWatchCallExtKt$switchCall$1.$mac;
        COUISwitch cOUISwitch2222 = iWatchCallExtKt$switchCall$1.$couiSwitch;
        if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
            boolean z2 = !booleanRef.element;
            booleanRef.element = z2;
            lo4.businessApi.e(str2222, z2);
            cOUISwitch2222.H();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((IWatchCallExtKt$switchCall$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
