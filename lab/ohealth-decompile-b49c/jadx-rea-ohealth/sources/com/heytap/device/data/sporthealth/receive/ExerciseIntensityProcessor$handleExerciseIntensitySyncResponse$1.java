package com.heytap.device.data.sporthealth.receive;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.exerciseload.ExerciseIntensity;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.protocol.workout.WorkoutProto$sport_record_intensity_multi_cell_res;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.receive.ExerciseIntensityProcessor$handleExerciseIntensitySyncResponse$1", f = "ExerciseIntensityProcessor.kt", i = {0, 0}, l = {97}, m = "invokeSuspend", n = {"insertOption", "resCode"}, s = {"L$0", "I$0"})
/* loaded from: classes8.dex */
public final class ExerciseIntensityProcessor$handleExerciseIntensitySyncResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<ExerciseIntensity> $intensityList;
    final /* synthetic */ String $mac;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseIntensityProcessor$handleExerciseIntensitySyncResponse$1(List<ExerciseIntensity> list, String str, Continuation<? super ExerciseIntensityProcessor$handleExerciseIntensitySyncResponse$1> continuation) {
        super(2, continuation);
        this.$intensityList = list;
        this.$mac = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExerciseIntensityProcessor$handleExerciseIntensitySyncResponse$1(this.$intensityList, this.$mac, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1079);
            dataInsertOption.setDatas(new ArrayList(this.$intensityList));
            ocd<CommonBackBean> ocdVarInsertSportHealthData = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption);
            Intrinsics.checkNotNullExpressionValue(ocdVarInsertSportHealthData, "insertSportHealthData(...)");
            this.L$0 = SpillingKt.nullOutSpilledVariable(dataInsertOption);
            this.I$0 = 100000;
            this.label = 1;
            Object objC = qeh.c(ocdVarInsertSportHealthData, this);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = 100000;
            obj = objC;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            ResultKt.throwOnFailure(obj);
        }
        Intrinsics.checkNotNullExpressionValue(obj, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) obj;
        f2b.o("ExerciseIntensityProcessor", "insertExerciseIntensity errCode:" + commonBackBean.getErrorCode() + " " + (commonBackBean.getObj() != null));
        if (commonBackBean.getErrorCode() == 0) {
            f2b.o("ExerciseIntensityProcessor", "save exercise intensity from device success");
        } else {
            f2b.g("ExerciseIntensityProcessor", "save exercise intensity from device failed");
            i = ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE;
        }
        WorkoutProto$sport_record_intensity_multi_cell_res.Builder builderNewBuilder = WorkoutProto$sport_record_intensity_multi_cell_res.newBuilder();
        builderNewBuilder.setResCode(i);
        lo4.devicePrimary.messageApi.a(this.$mac, new MessageEvent(4, 62, builderNewBuilder.build().toByteArray()));
        f2b.o("ExerciseIntensityProcessor", "Exercise intensity report confirmed by device: " + this.$mac + ", resCode:" + i);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ExerciseIntensityProcessor$handleExerciseIntensitySyncResponse$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
