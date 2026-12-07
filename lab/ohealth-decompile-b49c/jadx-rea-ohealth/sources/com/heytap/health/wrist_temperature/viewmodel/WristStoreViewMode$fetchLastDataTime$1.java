package com.heytap.health.wrist_temperature.viewmodel;

import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.oplus.aiunit.vision.fra;
import com.oplus.aiunit.vision.h55;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.wrist_temperature.viewmodel.WristStoreViewMode$fetchLastDataTime$1", f = "WristStoreViewMode.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {40, 41, 46}, m = "invokeSuspend", n = {"$this$launch", "firstDataDef", "lastDataDef", "$this$launch", "firstDataDef", "lastDataDef", "firstData", "$this$launch", "firstDataDef", "lastDataDef", "firstData", "lastData", "firstDataTime"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes2.dex */
public final class WristStoreViewMode$fetchLastDataTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ fra $lastDataListener;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ WristStoreViewMode this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.wrist_temperature.viewmodel.WristStoreViewMode$fetchLastDataTime$1$1", f = "WristStoreViewMode.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.wrist_temperature.viewmodel.WristStoreViewMode$fetchLastDataTime$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.LongRef $firstDataTime;
        final /* synthetic */ WristTemperatureStat $lastData;
        final /* synthetic */ fra $lastDataListener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(fra fraVar, Ref.LongRef longRef, WristTemperatureStat wristTemperatureStat, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$lastDataListener = fraVar;
            this.$firstDataTime = longRef;
            this.$lastData = wristTemperatureStat;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$lastDataListener, this.$firstDataTime, this.$lastData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            fra fraVar = this.$lastDataListener;
            Intrinsics.checkNotNull(fraVar);
            fraVar.callBack(Boxing.boxLong(this.$firstDataTime.element), this.$lastData);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WristStoreViewMode$fetchLastDataTime$1(WristStoreViewMode wristStoreViewMode, fra fraVar, Continuation<? super WristStoreViewMode$fetchLastDataTime$1> continuation) {
        super(2, continuation);
        this.this$0 = wristStoreViewMode;
        this.$lastDataListener = fraVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WristStoreViewMode$fetchLastDataTime$1 wristStoreViewMode$fetchLastDataTime$1 = new WristStoreViewMode$fetchLastDataTime$1(this.this$0, this.$lastDataListener, continuation);
        wristStoreViewMode$fetchLastDataTime$1.L$0 = obj;
        return wristStoreViewMode$fetchLastDataTime$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00fe, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r6, r8, r11) != r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bf  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        Deferred deferred;
        Deferred deferred2;
        WristTemperatureStat wristTemperatureStat;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new WristStoreViewMode$fetchLastDataTime$1$firstDataDef$1(this.this$0, null), 3, null);
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new WristStoreViewMode$fetchLastDataTime$1$lastDataDef$1(this.this$0, null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
            this.L$2 = deferredAsync$default;
            this.label = 1;
            Object objAwait = deferredAsync$default2.await(this);
            if (objAwait != coroutine_suspended) {
                deferred = deferredAsync$default2;
                obj = objAwait;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            deferredAsync$default = (Deferred) this.L$2;
            Deferred deferred3 = (Deferred) this.L$1;
            ResultKt.throwOnFailure(obj);
            deferred = deferred3;
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            wristTemperatureStat = (WristTemperatureStat) this.L$3;
            deferred2 = (Deferred) this.L$2;
            deferred = (Deferred) this.L$1;
            ResultKt.throwOnFailure(obj);
            WristTemperatureStat wristTemperatureStat2 = (WristTemperatureStat) obj;
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = SlicePageUtil.CHART_DETAILS_START_TIME;
            if (wristTemperatureStat != null) {
                longRef.element = h55.a(wristTemperatureStat.getDate());
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$lastDataListener, longRef, wristTemperatureStat2, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(wristTemperatureStat);
            this.L$4 = SpillingKt.nullOutSpilledVariable(wristTemperatureStat2);
            this.L$5 = SpillingKt.nullOutSpilledVariable(longRef);
            this.label = 3;
        }
        deferred2 = deferredAsync$default;
        wristTemperatureStat = (WristTemperatureStat) obj;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
        this.L$3 = wristTemperatureStat;
        this.label = 2;
        obj = deferred2.await(this);
        if (obj != coroutine_suspended) {
            WristTemperatureStat wristTemperatureStat22 = (WristTemperatureStat) obj;
            Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.element = SlicePageUtil.CHART_DETAILS_START_TIME;
            if (wristTemperatureStat != null) {
            }
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(this.$lastDataListener, longRef2, wristTemperatureStat22, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(wristTemperatureStat);
            this.L$4 = SpillingKt.nullOutSpilledVariable(wristTemperatureStat22);
            this.L$5 = SpillingKt.nullOutSpilledVariable(longRef2);
            this.label = 3;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WristStoreViewMode$fetchLastDataTime$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
