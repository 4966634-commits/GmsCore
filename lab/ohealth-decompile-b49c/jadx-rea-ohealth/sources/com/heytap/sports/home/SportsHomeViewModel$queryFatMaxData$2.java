package com.heytap.sports.home;

import androidx.compose.runtime.MutableState;
import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.sports.home.compose.SportsHomeFatMaxUI;
import com.oplus.aiunit.vision.dyj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.lo4;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.home.SportsHomeViewModel$queryFatMaxData$2", f = "SportsHomeViewModel.kt", i = {0, 0, 1, 1, 2, 2, 2, 2, 2}, l = {666, 670, 674}, m = "invokeSuspend", n = {"boundDeviceList", "hasSupportedDevice", "boundDeviceList", "hasSupportedDevice", "boundDeviceList", "hasSupportedDevice", "data", "previous", "current"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "I$0"})
/* loaded from: classes7.dex */
public final class SportsHomeViewModel$queryFatMaxData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SportsHomeViewModel this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.home.SportsHomeViewModel$queryFatMaxData$2$1", f = "SportsHomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.home.SportsHomeViewModel$queryFatMaxData$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $hasSupportedDevice;
        int label;
        final /* synthetic */ SportsHomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SportsHomeViewModel sportsHomeViewModel, Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = sportsHomeViewModel;
            this.$hasSupportedDevice = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$hasSupportedDevice, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.G().setValue(SportsHomeFatMaxUI.c(this.this$0.G().getValue(), this.$hasSupportedDevice.element, 0, null, 6, null));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.home.SportsHomeViewModel$queryFatMaxData$2$2", f = "SportsHomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.home.SportsHomeViewModel$queryFatMaxData$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $current;
        final /* synthetic */ Integer $previous;
        int label;
        final /* synthetic */ SportsHomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SportsHomeViewModel sportsHomeViewModel, int i, Integer num, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = sportsHomeViewModel;
            this.$current = i;
            this.$previous = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$current, this.$previous, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MutableState<SportsHomeFatMaxUI> mutableStateG = this.this$0.G();
            SportsHomeFatMaxUI value = this.this$0.G().getValue();
            int i = this.$current;
            Integer num = this.$previous;
            mutableStateG.setValue(SportsHomeFatMaxUI.c(value, false, i, (num == null || (num != null && num.intValue() == i)) ? SportsHomeFatMaxUI.Level.Flat : this.$current > this.$previous.intValue() ? SportsHomeFatMaxUI.Level.Up : SportsHomeFatMaxUI.Level.Down, 1, null));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsHomeViewModel$queryFatMaxData$2(SportsHomeViewModel sportsHomeViewModel, Continuation<? super SportsHomeViewModel$queryFatMaxData$2> continuation) {
        super(2, continuation);
        this.this$0 = sportsHomeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportsHomeViewModel$queryFatMaxData$2(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x013c, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r2, r8, r11) == r0) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List<UserDeviceInfo> boundDeviceInfos;
        Ref.BooleanRef booleanRef;
        List<UserDeviceInfo> list;
        List list2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boundDeviceInfos = lo4.managerApi.getBoundDeviceInfos();
            booleanRef = new Ref.BooleanRef();
            int size = boundDeviceInfos.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    if (!boundDeviceInfos.get(i2).isSecondary() && dyj.a(boundDeviceInfos.get(i2).getMac()).E1()) {
                        booleanRef.element = true;
                        break;
                    }
                    i2++;
                } else {
                    break;
                }
            }
            f2b.o("SportsHomeViewModel", "queryFatMaxData() hasSupportedDevice=" + booleanRef.element);
            CoroutineContext coroutineContextC = fw8.a.c("SportsHomeVM");
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, booleanRef, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(boundDeviceInfos);
            this.L$1 = booleanRef;
            this.label = 1;
            if (BuildersKt.withContext(coroutineContextC, anonymousClass1, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            booleanRef = (Ref.BooleanRef) this.L$1;
            List<UserDeviceInfo> list3 = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            boundDeviceInfos = list3;
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            booleanRef = (Ref.BooleanRef) this.L$1;
            list = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            list2 = (List) obj;
            if (!list2.isEmpty()) {
                return Unit.INSTANCE;
            }
            int value = (int) ((MetadataUnit) CollectionsKt.first(list2)).getValue();
            MetadataUnit metadataUnit = (MetadataUnit) CollectionsKt.getOrNull(list2, 1);
            Integer numBoxInt = metadataUnit != null ? Boxing.boxInt((int) metadataUnit.getValue()) : null;
            CoroutineContext coroutineContextC2 = fw8.a.c("SportsHomeVM");
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, value, numBoxInt, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(list);
            this.L$1 = SpillingKt.nullOutSpilledVariable(booleanRef);
            this.L$2 = SpillingKt.nullOutSpilledVariable(list2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(numBoxInt);
            this.I$0 = value;
            this.label = 3;
        }
        if (!booleanRef.element) {
            return Unit.INSTANCE;
        }
        SportsHomeRepository sportsHomeRepository = this.this$0.repository;
        this.L$0 = SpillingKt.nullOutSpilledVariable(boundDeviceInfos);
        this.L$1 = SpillingKt.nullOutSpilledVariable(booleanRef);
        this.label = 2;
        Object objM = sportsHomeRepository.m(this);
        if (objM != coroutine_suspended) {
            list = boundDeviceInfos;
            obj = objM;
            list2 = (List) obj;
            if (!list2.isEmpty()) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportsHomeViewModel$queryFatMaxData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
