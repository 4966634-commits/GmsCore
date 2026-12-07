package com.heytap.health.menstrual_period.net;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.heytap.health.menstrual.data.CycleSetting;
import com.heytap.health.menstrual_period.net.CycleNetRepository;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.net.CycleNetRepository$queryCycleSetting$2$1", f = "CycleNetRepository.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class CycleNetRepository$queryCycleSetting$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Continuation<CycleSetting> $continuation;
    int label;
    final /* synthetic */ CycleNetRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CycleNetRepository$queryCycleSetting$2$1(CycleNetRepository cycleNetRepository, Continuation<? super CycleSetting> continuation, Continuation<? super CycleNetRepository$queryCycleSetting$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = cycleNetRepository;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CycleNetRepository$queryCycleSetting$2$1(this.this$0, this.$continuation, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CycleNetRepository cycleNetRepository = this.this$0;
                CycleNetRepository.SyncDataType syncDataType = CycleNetRepository.SyncDataType.SETTING;
                this.label = 1;
                obj = cycleNetRepository.n(syncDataType, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            if (CycleNetRepository.INSTANCE.a(str)) {
                f2b.o("CycleNetRepository", "queryCycleSetting error, result is empty");
                fl4.INSTANCE.A();
                this.$continuation.resumeWith(Result.m4889constructorimpl(null));
            } else {
                try {
                    CycleSetting cycleSetting = (CycleSetting) new Gson().fromJson(str, CycleSetting.class);
                    if (cycleSetting == null) {
                        f2b.o("CycleNetRepository", "queryCycleSetting parse result is null");
                        fl4.INSTANCE.A();
                        this.$continuation.resumeWith(Result.m4889constructorimpl(null));
                        return Unit.INSTANCE;
                    }
                    fl4.Companion companion = fl4.INSTANCE;
                    if (companion.x(cycleSetting)) {
                        f2b.g("CycleNetRepository", "setting from net is invalid, return null");
                        companion.A();
                        this.$continuation.resumeWith(Result.m4889constructorimpl(null));
                        return Unit.INSTANCE;
                    }
                    if (!companion.a(cycleSetting.getModifiedTime())) {
                        f2b.o("CycleNetRepository", "queryCycleSetting skip stale cloud setting, modifiedTime=" + cycleSetting.getModifiedTime());
                        companion.A();
                        this.$continuation.resumeWith(Result.m4889constructorimpl(null));
                        return Unit.INSTANCE;
                    }
                    if (cycleSetting.getModifiedTime() >= companion.q().getModifiedTime()) {
                        f2b.o("CycleNetRepository", "net cycle setting is fresh, update local");
                        companion.E(cycleSetting);
                        this.$continuation.resumeWith(Result.m4889constructorimpl(cycleSetting));
                    } else if (cycleSetting.getModifiedTime() < companion.q().getModifiedTime()) {
                        f2b.o("CycleNetRepository", "net cycle setting is old, update net");
                        if (companion.v(cycleSetting, companion.q())) {
                            this.$continuation.resumeWith(Result.m4889constructorimpl(cycleSetting));
                        } else if (companion.x(companion.q())) {
                            companion.E(cycleSetting);
                            this.$continuation.resumeWith(Result.m4889constructorimpl(cycleSetting));
                        } else {
                            this.this$0.p(companion.q());
                            Continuation<CycleSetting> continuation = this.$continuation;
                            Result.Companion companion2 = Result.INSTANCE;
                            continuation.resumeWith(Result.m4889constructorimpl(companion.q()));
                        }
                    } else {
                        this.$continuation.resumeWith(Result.m4889constructorimpl(cycleSetting));
                    }
                } catch (JsonSyntaxException e) {
                    f2b.o("CycleNetRepository", "queryCycleSetting parse error:" + e.getMessage());
                    this.$continuation.resumeWith(Result.m4889constructorimpl(null));
                }
            }
        } catch (Exception e2) {
            f2b.g("CycleNetRepository", "queryCycleSetting error:" + e2.getMessage());
            this.$continuation.resumeWith(Result.m4889constructorimpl(null));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CycleNetRepository$queryCycleSetting$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
