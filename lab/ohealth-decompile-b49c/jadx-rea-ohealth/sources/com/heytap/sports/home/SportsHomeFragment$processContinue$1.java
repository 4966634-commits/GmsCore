package com.heytap.sports.home;

import com.heytap.health.base.text.GsonUtil;
import com.oplus.aiunit.vision.f2b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.home.SportsHomeFragment$processContinue$1", f = "SportsHomeFragment.kt", i = {0, 0, 1, 1, 2, 2, 3, 3}, l = {559, 561, 566, 568}, m = "invokeSuspend", n = {"paramsMap", "sportMode", "paramsMap", "sportMode", "paramsMap", "sportMode", "paramsMap", "sportMode"}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "L$0", "I$0"})
/* loaded from: classes7.dex */
public final class SportsHomeFragment$processContinue$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $extra;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ SportsHomeFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsHomeFragment$processContinue$1(String str, SportsHomeFragment sportsHomeFragment, Continuation<? super SportsHomeFragment$processContinue$1> continuation) {
        super(2, continuation);
        this.$extra = str;
        this.this$0 = sportsHomeFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportsHomeFragment$processContinue$1(this.$extra, this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Map mapF;
        int iLongValue;
        Map map;
        Map map2;
        int i;
        int i2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            mapF = GsonUtil.f(this.$extra);
            Object obj2 = mapF.get("sport_mode");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Long");
            iLongValue = (int) ((Long) obj2).longValue();
            f2b.o("SportsHomeFragment", "processContinue sportMode:" + iLongValue);
            if (iLongValue != 1) {
                if (iLongValue == 2 || iLongValue == 10) {
                    if (this.this$0.tabList.isEmpty()) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(mapF);
                        this.I$0 = iLongValue;
                        this.label = 1;
                        if (DelayKt.delay(300L, this) != coroutine_suspended) {
                            map2 = mapF;
                            mapF = map2;
                            this.this$0.S1(Boxing.boxInt(1));
                            this.L$0 = SpillingKt.nullOutSpilledVariable(mapF);
                            this.I$0 = iLongValue;
                            this.label = 2;
                            if (DelayKt.delay(50L, this) != coroutine_suspended) {
                            }
                        }
                    } else {
                        this.this$0.S1(Boxing.boxInt(1));
                        this.L$0 = SpillingKt.nullOutSpilledVariable(mapF);
                        this.I$0 = iLongValue;
                        this.label = 2;
                        if (DelayKt.delay(50L, this) != coroutine_suspended) {
                        }
                    }
                }
            } else if (this.this$0.tabList.isEmpty()) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(mapF);
                this.I$0 = iLongValue;
                this.label = 3;
                if (DelayKt.delay(300L, this) != coroutine_suspended) {
                    map = mapF;
                    mapF = map;
                    this.this$0.S1(Boxing.boxInt(4));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(mapF);
                    this.I$0 = iLongValue;
                    this.label = 4;
                    if (DelayKt.delay(50L, this) != coroutine_suspended) {
                    }
                }
            } else {
                this.this$0.S1(Boxing.boxInt(4));
                this.L$0 = SpillingKt.nullOutSpilledVariable(mapF);
                this.I$0 = iLongValue;
                this.label = 4;
                if (DelayKt.delay(50L, this) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            iLongValue = this.I$0;
            map2 = (Map) this.L$0;
            ResultKt.throwOnFailure(obj);
            mapF = map2;
            this.this$0.S1(Boxing.boxInt(1));
            this.L$0 = SpillingKt.nullOutSpilledVariable(mapF);
            this.I$0 = iLongValue;
            this.label = 2;
            if (DelayKt.delay(50L, this) != coroutine_suspended) {
                i = iLongValue;
                this.this$0.f1().n().postValue(Boxing.boxInt(i));
            }
            return coroutine_suspended;
        }
        if (i3 == 2) {
            i = this.I$0;
            ResultKt.throwOnFailure(obj);
            this.this$0.f1().n().postValue(Boxing.boxInt(i));
        } else {
            if (i3 == 3) {
                iLongValue = this.I$0;
                map = (Map) this.L$0;
                ResultKt.throwOnFailure(obj);
                mapF = map;
                this.this$0.S1(Boxing.boxInt(4));
                this.L$0 = SpillingKt.nullOutSpilledVariable(mapF);
                this.I$0 = iLongValue;
                this.label = 4;
                if (DelayKt.delay(50L, this) != coroutine_suspended) {
                    i2 = iLongValue;
                    this.this$0.f1().o().postValue(Boxing.boxInt(i2));
                }
                return coroutine_suspended;
            }
            if (i3 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = this.I$0;
            ResultKt.throwOnFailure(obj);
            this.this$0.f1().o().postValue(Boxing.boxInt(i2));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportsHomeFragment$processContinue$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
