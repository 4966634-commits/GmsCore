package com.heytap.health.watchpair.setting.wearos.conenct;

import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.yx1;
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
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchpair.setting.wearos.conenct.WearosConnectActivity$checkDeviceIsError$1", f = "WearosConnectActivity.kt", i = {0, 0}, l = {349}, m = "invokeSuspend", n = {"$i$a$-runCatching-WearosConnectActivity$checkDeviceIsError$1$1", "index"}, s = {"I$0", "I$1"})
/* loaded from: classes2.dex */
public final class WearosConnectActivity$checkDeviceIsError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ WearosConnectActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WearosConnectActivity$checkDeviceIsError$1(WearosConnectActivity wearosConnectActivity, Continuation<? super WearosConnectActivity$checkDeviceIsError$1> continuation) {
        super(2, continuation);
        this.this$0 = wearosConnectActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$1$lambda$0(uv5 uv5Var) {
        return uv5Var.o8() && !uv5Var.b8();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WearosConnectActivity$checkDeviceIsError$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0013, B:21:0x0055, B:23:0x005d, B:25:0x0060, B:18:0x0046, B:26:0x0062, B:28:0x006c, B:30:0x0074, B:32:0x007c, B:33:0x0093, B:13:0x0027), top: B:41:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0013, B:21:0x0055, B:23:0x005d, B:25:0x0060, B:18:0x0046, B:26:0x0062, B:28:0x006c, B:30:0x0074, B:32:0x007c, B:33:0x0093, B:13:0x0027), top: B:41:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0013, B:21:0x0055, B:23:0x005d, B:25:0x0060, B:18:0x0046, B:26:0x0062, B:28:0x006c, B:30:0x0074, B:32:0x007c, B:33:0x0093, B:13:0x0027), top: B:41:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0013, B:21:0x0055, B:23:0x005d, B:25:0x0060, B:18:0x0046, B:26:0x0062, B:28:0x006c, B:30:0x0074, B:32:0x007c, B:33:0x0093, B:13:0x0027), top: B:41:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ac  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0052 -> B:21:0x0055). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        int i;
        WearosConnectActivity wearosConnectActivity;
        int i2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        try {
        } catch (Throwable th) {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            WearosConnectActivity wearosConnectActivity2 = this.this$0;
            Result.Companion companion2 = Result.INSTANCE;
            if (((Boolean) ur5.d(wearosConnectActivity2.k).a(new Function1() { // from class: com.heytap.health.watchpair.setting.wearos.conenct.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(WearosConnectActivity$checkDeviceIsError$1.invokeSuspend$lambda$1$lambda$0((uv5) obj2));
                }
            })).booleanValue()) {
                i = 0;
                wearosConnectActivity = wearosConnectActivity2;
                i2 = 0;
                if (i <= 2) {
                }
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            WearosConnectActivity wearosConnectActivity3 = this.this$0;
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
            }
            return Unit.INSTANCE;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i = this.I$1;
        i2 = this.I$0;
        wearosConnectActivity = (WearosConnectActivity) this.L$0;
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue()) {
            return Unit.INSTANCE;
        }
        i++;
        if (i <= 2) {
            if (lo4.managerApi.isConnected(wearosConnectActivity.k) && yx1.a.o() && wearosConnectActivity.fc() == 25) {
                gp4.b(wearosConnectActivity.TAG, "oobeagent is timeout and progress is 25");
                wearosConnectActivity.Bc();
                wearosConnectActivity.handler.post(wearosConnectActivity.gc());
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
            WearosConnectActivity wearosConnectActivity32 = this.this$0;
            thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                gp4.b(wearosConnectActivity32.TAG, "checkDeviceIsError " + thM4892exceptionOrNullimpl.getMessage());
            }
            return Unit.INSTANCE;
        }
        this.L$0 = wearosConnectActivity;
        this.I$0 = i2;
        this.I$1 = i;
        this.label = 1;
        obj = wearosConnectActivity.cc(this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WearosConnectActivity$checkDeviceIsError$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
