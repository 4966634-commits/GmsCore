package com.heytap.health.settings.me.minev2;

import android.text.TextUtils;
import com.heytap.health.settings.me.minev2.WatchFaceRequestHelper;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.lo4;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.me.minev2.WatchFaceRequestHelper$oobeStatueEvent$1", f = "WatchFaceRequestHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class WatchFaceRequestHelper$oobeStatueEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $mac;
    final /* synthetic */ boolean $oobeFinish;
    int label;
    final /* synthetic */ WatchFaceRequestHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchFaceRequestHelper$oobeStatueEvent$1(WatchFaceRequestHelper watchFaceRequestHelper, String str, boolean z, Continuation<? super WatchFaceRequestHelper$oobeStatueEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = watchFaceRequestHelper;
        this.$mac = str;
        this.$oobeFinish = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchFaceRequestHelper$oobeStatueEvent$1(this.this$0, this.$mac, this.$oobeFinish, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        gp4.d(this.this$0.TAG, "oobeStatueEvent mac:" + d7b.a(this.$mac) + " oobeFinish:" + this.$oobeFinish);
        if (this.$oobeFinish && TextUtils.equals(this.$mac, lo4.managerApi.getCurrActiveMac())) {
            this.this$0.wfRequestFlag = WatchFaceRequestHelper.a.b.a;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WatchFaceRequestHelper$oobeStatueEvent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
