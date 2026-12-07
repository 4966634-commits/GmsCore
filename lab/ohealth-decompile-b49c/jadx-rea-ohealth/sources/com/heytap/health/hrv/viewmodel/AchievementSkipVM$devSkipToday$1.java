package com.heytap.health.hrv.viewmodel;

import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.hrv.model.AchievementRepository;
import com.heytap.health.hrv.service.SkipDay;
import com.heytap.health.hrv.ui.achievement.AchievementDayViewKt;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wv8;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.AchievementSkipVM$devSkipToday$1", f = "AchievementSkipVM.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {FitnessProto$FitnessCmdId.CMD_MCU_BUTTON_TO_PAUSE_OR_RESUME_VALUE, 199}, m = "invokeSuspend", n = {"ssoId", "curTime", "monthStartTime", "monthStartDate", "monthEndDate", "ssoId", "netResult", "curTime", "monthStartTime", "monthStartDate", "monthEndDate", "$i$a$-let-AchievementSkipVM$devSkipToday$1$1"}, s = {"L$0", "J$0", "J$1", "I$0", "I$1", "L$0", "L$2", "J$0", "J$1", "I$0", "I$1", "I$2"})
@SourceDebugExtension({"SMAP\nAchievementSkipVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchievementSkipVM.kt\ncom/heytap/health/hrv/viewmodel/AchievementSkipVM$devSkipToday$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,236:1\n1869#2,2:237\n*S KotlinDebug\n*F\n+ 1 AchievementSkipVM.kt\ncom/heytap/health/hrv/viewmodel/AchievementSkipVM$devSkipToday$1\n*L\n207#1:237,2\n*E\n"})
/* loaded from: classes10.dex */
public final class AchievementSkipVM$devSkipToday$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AchievementSkipVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementSkipVM$devSkipToday$1(AchievementSkipVM achievementSkipVM, Continuation<? super AchievementSkipVM$devSkipToday$1> continuation) {
        super(2, continuation);
        this.this$0 = achievementSkipVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchievementSkipVM$devSkipToday$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00fe  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String ssoid;
        long jCurrentTimeMillis;
        long jL;
        int iD;
        int iD2;
        Object objR;
        int i;
        Object objI;
        int i2;
        AchievementSkipVM achievementSkipVM;
        Pair pair;
        Iterator<T> it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        boolean z = false;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            ssoid = bm.a().getSsoid();
            jCurrentTimeMillis = System.currentTimeMillis();
            wv8 wv8Var = wv8.a;
            jL = wv8Var.l(jCurrentTimeMillis);
            iD = wv8Var.d(jL);
            iD2 = wv8Var.d(jCurrentTimeMillis);
            AchievementRepository achievementRepositoryX = this.this$0.x();
            this.L$0 = ssoid;
            this.J$0 = jCurrentTimeMillis;
            this.J$1 = jL;
            this.I$0 = iD;
            this.I$1 = iD2;
            this.label = 1;
            objR = achievementRepositoryX.r(iD, iD2, this);
            if (objR != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = this.I$1;
            i2 = this.I$0;
            pair = (Pair) this.L$2;
            achievementSkipVM = (AchievementSkipVM) this.L$1;
            ResultKt.throwOnFailure(obj);
            i = i4;
            objI = obj;
            List<SkipDay> listA = achievementSkipVM.A().a(i2, i, (List) pair.getSecond(), (List) objI);
            int size = listA.size();
            it = listA.iterator();
            while (it.hasNext()) {
                if (((SkipDay) it.next()).getDate() == i) {
                    z = true;
                }
            }
            int i5 = 100000;
            if (!z) {
                if (listA.size() >= AchievementDayViewKt.l1()) {
                    i5 = ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE;
                } else {
                    size++;
                }
            }
            Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
            ((IDeviceSettingService) objNavigation).j3(i5, size);
            return Unit.INSTANCE;
        }
        iD2 = this.I$1;
        iD = this.I$0;
        jL = this.J$1;
        jCurrentTimeMillis = this.J$0;
        ssoid = (String) this.L$0;
        ResultKt.throwOnFailure(obj);
        objR = obj;
        i = iD2;
        int i6 = iD;
        long j = jL;
        long j2 = jCurrentTimeMillis;
        AchievementSkipVM achievementSkipVM2 = this.this$0;
        Pair pair2 = (Pair) objR;
        if (((Number) pair2.getFirst()).intValue() != 0) {
            Object objNavigation2 = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
            Intrinsics.checkNotNull(objNavigation2, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
            ((IDeviceSettingService) objNavigation2).j3(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, -1);
            return Unit.INSTANCE;
        }
        AchievementRepository achievementRepositoryX2 = achievementSkipVM2.x();
        Intrinsics.checkNotNull(ssoid);
        this.L$0 = SpillingKt.nullOutSpilledVariable(ssoid);
        this.L$1 = achievementSkipVM2;
        this.L$2 = pair2;
        this.J$0 = j2;
        this.J$1 = j;
        this.I$0 = i6;
        this.I$1 = i;
        this.I$2 = 0;
        this.label = 2;
        objI = AchievementRepository.i(achievementRepositoryX2, ssoid, j, j2, null, this, 8, null);
        if (objI != coroutine_suspended) {
            i2 = i6;
            achievementSkipVM = achievementSkipVM2;
            pair = pair2;
            List<SkipDay> listA2 = achievementSkipVM.A().a(i2, i, (List) pair.getSecond(), (List) objI);
            int size2 = listA2.size();
            it = listA2.iterator();
            while (it.hasNext()) {
            }
            int i52 = 100000;
            if (!z) {
            }
            Object objNavigation3 = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
            Intrinsics.checkNotNull(objNavigation3, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
            ((IDeviceSettingService) objNavigation3).j3(i52, size2);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AchievementSkipVM$devSkipToday$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
