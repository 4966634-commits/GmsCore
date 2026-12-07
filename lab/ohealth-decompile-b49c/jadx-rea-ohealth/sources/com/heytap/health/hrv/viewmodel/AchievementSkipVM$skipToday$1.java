package com.heytap.health.hrv.viewmodel;

import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.hrv.viewmodel.AchievementSkipVM$skipToday$1;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.AchievementSkipVM$skipToday$1", f = "AchievementSkipVM.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AchievementSkipVM$skipToday$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $curMonthSkippedCount;
    final /* synthetic */ int $reasonValue;
    final /* synthetic */ int $skipValue;
    int label;
    final /* synthetic */ AchievementSkipVM this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.hrv.viewmodel.AchievementSkipVM$skipToday$1$1", f = "AchievementSkipVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.hrv.viewmodel.AchievementSkipVM$skipToday$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $curMonthSkippedCount;
        final /* synthetic */ int $reasonValue;
        final /* synthetic */ int $skipValue;
        int label;
        final /* synthetic */ AchievementSkipVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, int i2, int i3, AchievementSkipVM achievementSkipVM, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$skipValue = i;
            this.$reasonValue = i2;
            this.$curMonthSkippedCount = i3;
            this.this$0 = achievementSkipVM;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(AchievementSkipVM achievementSkipVM, int i, Pair pair) {
            f2b.o("AchievementSkipVM", "skipToday device callBack:" + pair.getFirst());
            Integer num = (Integer) pair.getFirst();
            if (num == null || num.intValue() != 0) {
                achievementSkipVM.z().postValue(pair.getFirst());
                return;
            }
            String str = (String) pair.getSecond();
            Intrinsics.checkNotNull(str);
            achievementSkipVM.v(str, i);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$skipValue, this.$reasonValue, this.$curMonthSkippedCount, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
            int i = this.$skipValue;
            final int i2 = this.$reasonValue;
            int i3 = this.$curMonthSkippedCount;
            final AchievementSkipVM achievementSkipVM = this.this$0;
            ((IDeviceSettingService) objNavigation).N3(i, i2, i3, new ci3() { // from class: com.heytap.health.hrv.viewmodel.b
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj2) {
                    AchievementSkipVM$skipToday$1.AnonymousClass1.invokeSuspend$lambda$0(achievementSkipVM, i2, (Pair) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementSkipVM$skipToday$1(int i, int i2, int i3, AchievementSkipVM achievementSkipVM, Continuation<? super AchievementSkipVM$skipToday$1> continuation) {
        super(2, continuation);
        this.$skipValue = i;
        this.$reasonValue = i2;
        this.$curMonthSkippedCount = i3;
        this.this$0 = achievementSkipVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchievementSkipVM$skipToday$1(this.$skipValue, this.$reasonValue, this.$curMonthSkippedCount, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$skipValue, this.$reasonValue, this.$curMonthSkippedCount, this.this$0, null);
            this.label = 1;
            if (TimeoutKt.withTimeout(30000L, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AchievementSkipVM$skipToday$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
