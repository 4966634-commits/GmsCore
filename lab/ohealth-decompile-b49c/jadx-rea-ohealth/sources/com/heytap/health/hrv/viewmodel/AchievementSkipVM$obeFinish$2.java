package com.heytap.health.hrv.viewmodel;

import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.hrv.model.AchievementRepository;
import com.heytap.health.hrv.service.SkipDay;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u1;
import java.util.List;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.AchievementSkipVM$obeFinish$2", f = "AchievementSkipVM.kt", i = {1, 1}, l = {NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE, 147}, m = "invokeSuspend", n = {"netResult", "$i$a$-let-AchievementSkipVM$obeFinish$2$1"}, s = {"L$1", "I$2"})
@SourceDebugExtension({"SMAP\nAchievementSkipVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchievementSkipVM.kt\ncom/heytap/health/hrv/viewmodel/AchievementSkipVM$obeFinish$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,236:1\n1869#2,2:237\n*S KotlinDebug\n*F\n+ 1 AchievementSkipVM.kt\ncom/heytap/health/hrv/viewmodel/AchievementSkipVM$obeFinish$2\n*L\n153#1:237,2\n*E\n"})
/* loaded from: classes10.dex */
public final class AchievementSkipVM$obeFinish$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $curTime;
    final /* synthetic */ int $monthEndDate;
    final /* synthetic */ int $monthStartDate;
    final /* synthetic */ long $monthStartTime;
    final /* synthetic */ String $ssoId;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AchievementSkipVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementSkipVM$obeFinish$2(AchievementSkipVM achievementSkipVM, int i, int i2, String str, long j, long j2, Continuation<? super AchievementSkipVM$obeFinish$2> continuation) {
        super(2, continuation);
        this.this$0 = achievementSkipVM;
        this.$monthStartDate = i;
        this.$monthEndDate = i2;
        this.$ssoId = str;
        this.$monthStartTime = j;
        this.$curTime = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$3$lambda$2$lambda$1(Pair pair) {
        f2b.o("AchievementSkipVM", "obeFinish sync device result:" + pair.getFirst());
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchievementSkipVM$obeFinish$2(this.this$0, this.$monthStartDate, this.$monthEndDate, this.$ssoId, this.$monthStartTime, this.$curTime, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00aa  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objR;
        int i;
        Object objI;
        AchievementSkipVM achievementSkipVM;
        int i2;
        Pair pair;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        int i4 = 0;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            AchievementRepository achievementRepositoryX = this.this$0.x();
            int i5 = this.$monthStartDate;
            int i6 = this.$monthEndDate;
            this.label = 1;
            objR = achievementRepositoryX.r(i5, i6, this);
            if (objR != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i7 = this.I$1;
            i2 = this.I$0;
            pair = (Pair) this.L$1;
            achievementSkipVM = (AchievementSkipVM) this.L$0;
            ResultKt.throwOnFailure(obj);
            i = i7;
            objI = obj;
            List<SkipDay> listA = achievementSkipVM.A().a(i2, i, (List) pair.getSecond(), (List) objI);
            int todaySkipReason = 1;
            for (SkipDay skipDay : listA) {
                if (skipDay.getDate() == i) {
                    todaySkipReason = skipDay.getTodaySkipReason();
                    i4 = 1;
                }
            }
            Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
            ((IDeviceSettingService) objNavigation).N3(i4, todaySkipReason, listA.size(), new ci3() { // from class: com.heytap.health.hrv.viewmodel.a
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj2) {
                    AchievementSkipVM$obeFinish$2.invokeSuspend$lambda$3$lambda$2$lambda$1((Pair) obj2);
                }
            });
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        objR = obj;
        AchievementSkipVM achievementSkipVM2 = this.this$0;
        String str = this.$ssoId;
        long j = this.$monthStartTime;
        long j2 = this.$curTime;
        int i8 = this.$monthStartDate;
        i = this.$monthEndDate;
        Pair pair2 = (Pair) objR;
        if (((Number) pair2.getFirst()).intValue() != 0) {
            f2b.o("AchievementSkipVM", "obeFinish Network request failed :" + pair2.getFirst());
            return Unit.INSTANCE;
        }
        AchievementRepository achievementRepositoryX2 = achievementSkipVM2.x();
        Intrinsics.checkNotNull(str);
        this.L$0 = achievementSkipVM2;
        this.L$1 = pair2;
        this.I$0 = i8;
        this.I$1 = i;
        this.I$2 = 0;
        this.label = 2;
        objI = AchievementRepository.i(achievementRepositoryX2, str, j, j2, null, this, 8, null);
        if (objI != coroutine_suspended) {
            achievementSkipVM = achievementSkipVM2;
            i2 = i8;
            pair = pair2;
            List<SkipDay> listA2 = achievementSkipVM.A().a(i2, i, (List) pair.getSecond(), (List) objI);
            int todaySkipReason2 = 1;
            while (r1.hasNext()) {
            }
            Object objNavigation2 = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
            Intrinsics.checkNotNull(objNavigation2, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
            ((IDeviceSettingService) objNavigation2).N3(i4, todaySkipReason2, listA2.size(), new ci3() { // from class: com.heytap.health.hrv.viewmodel.a
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj2) {
                    AchievementSkipVM$obeFinish$2.invokeSuspend$lambda$3$lambda$2$lambda$1((Pair) obj2);
                }
            });
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AchievementSkipVM$obeFinish$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
