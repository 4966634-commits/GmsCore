package com.heytap.sports.cast.manager;

import android.content.ContentResolver;
import android.view.Display;
import com.oplus.aiunit.vision.SportCastScreenPowerSnapshot;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u2k;
import com.oplus.aiunit.vision.xzj;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/x2k;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/x2k;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.sports.cast.manager.SportCastScreenPowerObserver$currentStateSnapshot$2", f = "SportCastScreenPowerObserver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportCastScreenPowerObserver$currentStateSnapshot$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SportCastScreenPowerSnapshot>, Object> {
    int label;
    final /* synthetic */ SportCastScreenPowerObserver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportCastScreenPowerObserver$currentStateSnapshot$2(SportCastScreenPowerObserver sportCastScreenPowerObserver, Continuation<? super SportCastScreenPowerObserver$currentStateSnapshot$2> continuation) {
        super(2, continuation);
        this.this$0 = sportCastScreenPowerObserver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportCastScreenPowerObserver$currentStateSnapshot$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Display display = this.this$0.displayManager.getDisplay(0);
        Integer numBoxInt = display != null ? Boxing.boxInt(display.getState()) : null;
        xzj xzjVar = xzj.a;
        ContentResolver contentResolver = this.this$0.applicationContext.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        boolean zB = xzjVar.b(contentResolver);
        SportCastScreenPowerState sportCastScreenPowerStateA = u2k.a.a(numBoxInt, zB);
        f2b.o("SportCastScreenPowerObserver", "[ScreenPower] state query: raw=" + numBoxInt + ", aodFluidCloudShown=" + zB + ", mapped=" + sportCastScreenPowerStateA);
        return new SportCastScreenPowerSnapshot(numBoxInt, sportCastScreenPowerStateA);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SportCastScreenPowerSnapshot> continuation) {
        return ((SportCastScreenPowerObserver$currentStateSnapshot$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
