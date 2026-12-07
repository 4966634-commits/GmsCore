package com.heytap.health.settings.watch.sporthealthsettings2.autorecognizesport;

import androidx.lifecycle.MutableLiveData;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.bwk;
import com.oplus.aiunit.vision.f2b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.autorecognizesport.AutoRecognizeSportViewModel$changeState$2", f = "AutoRecognizeSportUI.kt", i = {0, 0, 1, 1}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.STRENGTH_TRAINING_PRO_VALUE, ScreenMirrorSportProto.OPPO_SPORT_TYPE.STRENGTH_TRAINING_PRO_VALUE}, m = "invokeSuspend", n = {"settingItem", "dataMap", "settingItem", "dataMap"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes11.dex */
public final class AutoRecognizeSportViewModel$changeState$2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ boolean $enable;
    final /* synthetic */ bwk $sportType;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AutoRecognizeSportViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoRecognizeSportViewModel$changeState$2(AutoRecognizeSportViewModel autoRecognizeSportViewModel, bwk bwkVar, boolean z, Continuation<? super AutoRecognizeSportViewModel$changeState$2> continuation) {
        super(1, continuation);
        this.this$0 = autoRecognizeSportViewModel;
        this.$sportType = bwkVar;
        this.$enable = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AutoRecognizeSportViewModel$changeState$2(this.this$0, this.$sportType, this.$enable, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SportHealthSetting type;
        SportHealthSetting sportHealthSetting;
        AutoRecognizeSportViewModel autoRecognizeSportViewModel;
        Map<SportHealthSetting, String> map;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o(this.this$0.getTAG(), "changeState -> " + this.$sportType + " > " + this.$enable);
            bwk bwkVar = this.$sportType;
            if (bwkVar == null || (type = bwkVar.getType()) == null) {
                type = SportHealthSetting.AUTO_RECOGNIZE_SPORT_ENABLE;
            }
            sportHealthSetting = type;
            Map<SportHealthSetting, String> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(sportHealthSetting, bbo.h(this.$enable)));
            bwk bwkVar2 = this.$sportType;
            if (bwkVar2 != null) {
                mapMutableMapOf.put(bwkVar2.getRecordTypeKey(), bbo.s(bwkVar2.getRecordType()));
            }
            autoRecognizeSportViewModel = this.this$0;
            MutableLiveData<Integer> mutableLiveDataR = autoRecognizeSportViewModel.p0().r(sportHealthSetting, mapMutableMapOf);
            this.L$0 = SpillingKt.nullOutSpilledVariable(sportHealthSetting);
            this.L$1 = SpillingKt.nullOutSpilledVariable(mapMutableMapOf);
            this.L$2 = autoRecognizeSportViewModel;
            this.label = 1;
            Object objA = ExpandKt.a(mutableLiveDataR, this);
            if (objA != coroutine_suspended) {
                map = mapMutableMapOf;
                obj = objA;
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        autoRecognizeSportViewModel = (AutoRecognizeSportViewModel) this.L$2;
        map = (Map) this.L$1;
        sportHealthSetting = (SportHealthSetting) this.L$0;
        ResultKt.throwOnFailure(obj);
        this.L$0 = SpillingKt.nullOutSpilledVariable(sportHealthSetting);
        this.L$1 = SpillingKt.nullOutSpilledVariable(map);
        this.L$2 = null;
        this.label = 2;
        Object objA0 = autoRecognizeSportViewModel.A0((Integer) obj, this);
        return objA0 == coroutine_suspended ? coroutine_suspended : objA0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((AutoRecognizeSportViewModel$changeState$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
