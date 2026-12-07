package com.heytap.health.wrist_temperature.viewmodel;

import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.health.storemodel.viewmodel.StoreViewModel;
import com.oplus.aiunit.vision.fra;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0082@¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0082@¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0004*\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/wrist_temperature/viewmodel/WristStoreViewMode;", "Lcom/heytap/health/health/storemodel/viewmodel/StoreViewModel;", "<init>", "()V", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "w", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "", "order", "Lcom/heytap/databaseengine/option/DataReadOption;", "u", "(I)Lcom/heytap/databaseengine/option/DataReadOption;", "Lcom/oplus/aiunit/vision/fra;", "lastDataListener", "", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/fra;)V", "Lcom/heytap/databaseengine/model/CommonBackBean;", "x", "(Lcom/heytap/databaseengine/model/CommonBackBean;)Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WristStoreViewMode extends StoreViewModel {
    private final DataReadOption u(int order) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(SlicePageUtil.CHART_DETAILS_START_TIME);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setCount(1);
        dataReadOption.setDataTable(1064);
        dataReadOption.setGroupUnitType(4);
        dataReadOption.setSortOrder(order);
        return dataReadOption;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(Continuation<? super WristTemperatureStat> continuation) {
        WristStoreViewMode$fetchFirstDataTime$1 wristStoreViewMode$fetchFirstDataTime$1;
        if (continuation instanceof WristStoreViewMode$fetchFirstDataTime$1) {
            wristStoreViewMode$fetchFirstDataTime$1 = (WristStoreViewMode$fetchFirstDataTime$1) continuation;
            int i = wristStoreViewMode$fetchFirstDataTime$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                wristStoreViewMode$fetchFirstDataTime$1.label = i - Integer.MIN_VALUE;
            } else {
                wristStoreViewMode$fetchFirstDataTime$1 = new WristStoreViewMode$fetchFirstDataTime$1(this, continuation);
            }
        }
        Object objC = wristStoreViewMode$fetchFirstDataTime$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = wristStoreViewMode$fetchFirstDataTime$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(u(0));
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            wristStoreViewMode$fetchFirstDataTime$1.L$0 = this;
            wristStoreViewMode$fetchFirstDataTime$1.label = 1;
            objC = qeh.c(sportHealthData, wristStoreViewMode$fetchFirstDataTime$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (WristStoreViewMode) wristStoreViewMode$fetchFirstDataTime$1.L$0;
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        return this.x((CommonBackBean) objC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(Continuation<? super WristTemperatureStat> continuation) {
        WristStoreViewMode$fetchLastDataTime$2 wristStoreViewMode$fetchLastDataTime$2;
        if (continuation instanceof WristStoreViewMode$fetchLastDataTime$2) {
            wristStoreViewMode$fetchLastDataTime$2 = (WristStoreViewMode$fetchLastDataTime$2) continuation;
            int i = wristStoreViewMode$fetchLastDataTime$2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                wristStoreViewMode$fetchLastDataTime$2.label = i - Integer.MIN_VALUE;
            } else {
                wristStoreViewMode$fetchLastDataTime$2 = new WristStoreViewMode$fetchLastDataTime$2(this, continuation);
            }
        }
        Object objC = wristStoreViewMode$fetchLastDataTime$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = wristStoreViewMode$fetchLastDataTime$2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(u(1));
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            wristStoreViewMode$fetchLastDataTime$2.L$0 = this;
            wristStoreViewMode$fetchLastDataTime$2.label = 1;
            objC = qeh.c(sportHealthData, wristStoreViewMode$fetchLastDataTime$2);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (WristStoreViewMode) wristStoreViewMode$fetchLastDataTime$2.L$0;
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        return this.x((CommonBackBean) objC);
    }

    @Override // com.heytap.health.health.storemodel.viewmodel.StoreViewModel
    public void p(@Nullable fra lastDataListener) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new WristStoreViewMode$fetchLastDataTime$1(this, lastDataListener, null), 2, null);
    }

    public final WristTemperatureStat x(CommonBackBean commonBackBean) {
        if (commonBackBean.getObj() == null) {
            return null;
        }
        Object obj = commonBackBean.getObj();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat>");
        List list = (List) obj;
        if (list.isEmpty()) {
            return null;
        }
        h55.a(((WristTemperatureStat) list.get(0)).getDate());
        return (WristTemperatureStat) CollectionsKt.first(list);
    }
}
