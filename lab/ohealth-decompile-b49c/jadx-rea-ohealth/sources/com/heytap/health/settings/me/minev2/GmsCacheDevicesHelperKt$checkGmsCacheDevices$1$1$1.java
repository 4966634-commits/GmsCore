package com.heytap.health.settings.me.minev2;

import androidx.media3.exoplayer.ExoPlayer;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.oplus.aiunit.vision.a4p;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/a4p;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/a4p;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.settings.me.minev2.GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1", f = "GmsCacheDevicesHelper.kt", i = {0}, l = {25}, m = "invokeSuspend", n = {"$i$a$-runCatching-GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1$1"}, s = {"I$0"})
/* loaded from: classes11.dex */
public final class GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super a4p>, Object> {
    final /* synthetic */ Watch $watch;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1(Watch watch, Continuation<? super GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1> continuation) {
        super(2, continuation);
        this.$watch = watch;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1(this.$watch, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Watch watch = this.$watch;
                Result.Companion companion = Result.INSTANCE;
                GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1$1$1 gmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1$1$1 = new GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1$1$1(watch, null);
                this.I$0 = 0;
                this.label = 1;
                obj = TimeoutKt.withTimeout(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, gmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1$1$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM4889constructorimpl = Result.m4889constructorimpl((a4p) obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Watch watch2 = this.$watch;
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return objM4889constructorimpl;
        }
        gp4.b("GMSCacheDevices", "getProductName fail " + thM4892exceptionOrNullimpl.getMessage() + " by " + d7b.a(watch2.getMacAddress().orNull()));
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super a4p> continuation) {
        return ((GmsCacheDevicesHelperKt$checkGmsCacheDevices$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
