package com.heytap.health.settings.watch.sporthealthsettings2;

import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings.bean.SettingMergeResult;
import com.oplus.aiunit.vision.c36;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.khh;
import com.oplus.aiunit.vision.pp0;
import com.oplus.aiunit.vision.y5;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.SHSettingManager$loadSettingFromDevice$1", f = "SHSettingManager.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSHSettingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SHSettingManager.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/SHSettingManager$loadSettingFromDevice$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,494:1\n1869#2,2:495\n*S KotlinDebug\n*F\n+ 1 SHSettingManager.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/SHSettingManager$loadSettingFromDevice$1\n*L\n237#1:495,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SHSettingManager$loadSettingFromDevice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<SportHealthSetting> $needSendSettings;
    final /* synthetic */ List<SportHealthSetting> $notifySettings;
    final /* synthetic */ String $switchType;
    int label;
    final /* synthetic */ SHSettingManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHSettingManager$loadSettingFromDevice$1(String str, SHSettingManager sHSettingManager, List<SportHealthSetting> list, List<SportHealthSetting> list2, Continuation<? super SHSettingManager$loadSettingFromDevice$1> continuation) {
        super(2, continuation);
        this.$switchType = str;
        this.this$0 = sHSettingManager;
        this.$needSendSettings = list;
        this.$notifySettings = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SHSettingManager$loadSettingFromDevice$1(this.$switchType, this.this$0, this.$needSendSettings, this.$notifySettings, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            pp0<c36> pp0VarE = SHSettingBTRepository.INSTANCE.e(this.$switchType, this.this$0.deviceMac, this.this$0.deviceModel);
            this.label = 1;
            obj = pp0VarE.a(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        c36 c36Var = (c36) obj;
        if (c36Var == null) {
            this.this$0.isLoadSettingFromDeviceFinish = true;
            this.this$0.E(true);
            f2b.o("SHS-SHSettingManager", " deviceSettingBean is null");
            return Unit.INSTANCE;
        }
        for (SportHealthSetting sportHealthSetting : this.this$0.s()) {
            y5 y5VarA = khh.INSTANCE.a(sportHealthSetting, this.this$0.deviceSettings);
            if (y5VarA != null) {
                SettingMergeResult settingMergeResultI = y5VarA.i(c36Var, this.this$0.dbRepository);
                this.$needSendSettings.addAll(settingMergeResultI.getDeviceSettings());
                Boxing.boxBoolean(this.$notifySettings.addAll(settingMergeResultI.getPhoneSettings()));
            } else {
                f2b.o("SHS-SHSettingManager", "Read preference name=" + sportHealthSetting.name() + " is null");
            }
        }
        List<SportHealthSetting> list = this.$notifySettings;
        SHSettingManager sHSettingManager = this.this$0;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            sHSettingManager.F((SportHealthSetting) it.next());
        }
        if (this.this$0.isNeedSendAllSettingToDevice) {
            this.this$0.D(this.$needSendSettings);
        }
        this.this$0.isLoadSettingFromDeviceFinish = true;
        this.this$0.E(true);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SHSettingManager$loadSettingFromDevice$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
