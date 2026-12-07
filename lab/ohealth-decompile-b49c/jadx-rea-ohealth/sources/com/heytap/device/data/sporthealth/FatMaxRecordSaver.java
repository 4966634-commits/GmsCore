package com.heytap.device.data.sporthealth;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.metric.MetricData;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.sportwatch.proto.RecommendProto;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.vg7;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/device/data/sporthealth/FatMaxRecordSaver;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Lcom/heytap/sportwatch/proto/RecommendProto$FatMaxList;", "list", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/heytap/sportwatch/proto/RecommendProto$FatMaxList;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class FatMaxRecordSaver {

    @NotNull
    public static final FatMaxRecordSaver a = new FatMaxRecordSaver();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull String str, @NotNull RecommendProto.FatMaxList fatMaxList, @NotNull Continuation<? super Boolean> continuation) {
        FatMaxRecordSaver$save$1 fatMaxRecordSaver$save$1;
        List<MetricData> list;
        if (continuation instanceof FatMaxRecordSaver$save$1) {
            fatMaxRecordSaver$save$1 = (FatMaxRecordSaver$save$1) continuation;
            int i = fatMaxRecordSaver$save$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                fatMaxRecordSaver$save$1.label = i - Integer.MIN_VALUE;
            } else {
                fatMaxRecordSaver$save$1 = new FatMaxRecordSaver$save$1(this, continuation);
            }
        }
        Object objC = fatMaxRecordSaver$save$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = fatMaxRecordSaver$save$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            String ssoid = bm.a().getSsoid();
            if (ssoid == null || ssoid.length() == 0) {
                f2b.v("FatMaxRecordSaver", "save skip: ssoid empty");
                return Boxing.boxBoolean(false);
            }
            List<MetricData> listF = vg7.a.f(fatMaxList, ssoid, str);
            f2b.o("FatMaxRecordSaver", "save FatMax: syncTime=" + fatMaxList.getSyncTime() + ", raw=" + fatMaxList.getItemsCount() + ", valid=" + listF.size());
            if (listF.isEmpty()) {
                return Boxing.boxBoolean(true);
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1087);
            dataInsertOption.setDatas(new ArrayList(listF));
            ocd<CommonBackBean> ocdVarInsertSportHealthData = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption);
            Intrinsics.checkNotNullExpressionValue(ocdVarInsertSportHealthData, "insertSportHealthData(...)");
            fatMaxRecordSaver$save$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            fatMaxRecordSaver$save$1.L$1 = SpillingKt.nullOutSpilledVariable(fatMaxList);
            fatMaxRecordSaver$save$1.L$2 = SpillingKt.nullOutSpilledVariable(ssoid);
            fatMaxRecordSaver$save$1.L$3 = listF;
            fatMaxRecordSaver$save$1.L$4 = SpillingKt.nullOutSpilledVariable(dataInsertOption);
            fatMaxRecordSaver$save$1.label = 1;
            objC = qeh.c(ocdVarInsertSportHealthData, fatMaxRecordSaver$save$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = listF;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) fatMaxRecordSaver$save$1.L$3;
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        boolean z = commonBackBean.getErrorCode() == 0;
        if (z) {
            f2b.o("FatMaxRecordSaver", "insert MetricData success, size=" + list.size());
        } else {
            f2b.g("FatMaxRecordSaver", "insert MetricData failed, errorCode=" + commonBackBean.getErrorCode());
        }
        return Boxing.boxBoolean(z);
    }
}
