package com.heytap.health.stress.viewmodel;

import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.health.storemodel.viewmodel.StoreViewModel;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.fra;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.rnl;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R*\u0010\u001d\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/heytap/health/stress/viewmodel/StressStoreViewModel;", "Lcom/heytap/health/health/storemodel/viewmodel/StoreViewModel;", "<init>", "()V", "Lcom/oplus/aiunit/vision/fra;", "lastDataListener", "", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/fra;)V", "Lcom/heytap/databaseengine/model/CommonBackBean;", "Lcom/heytap/databaseengine/model/stress/StressDataStat;", "x", "(Lcom/heytap/databaseengine/model/CommonBackBean;)Lcom/heytap/databaseengine/model/stress/StressDataStat;", "w", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "", "order", "Lcom/heytap/databaseengine/option/DataReadOption;", "u", "(I)Lcom/heytap/databaseengine/option/DataReadOption;", "", "kotlin.jvm.PlatformType", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/String;", "getSsoid", "()Ljava/lang/String;", "y", "(Ljava/lang/String;)V", "ssoid", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StressStoreViewModel extends StoreViewModel {

    /* renamed from: l, reason: from kotlin metadata */
    public String ssoid = bm.a().getSsoid();

    @Override // com.heytap.health.health.storemodel.viewmodel.StoreViewModel
    public void p(@Nullable fra lastDataListener) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new StressStoreViewModel$fetchLastDataTime$1(this, lastDataListener, null), 3, null);
    }

    public final DataReadOption u(int order) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(SlicePageUtil.CHART_DETAILS_START_TIME);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setCount(1);
        dataReadOption.setDataTable(1018);
        dataReadOption.setGroupUnitType(4);
        dataReadOption.setSortOrder(order);
        return dataReadOption;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(Continuation<? super StressDataStat> continuation) {
        StressStoreViewModel$fetchFirstDataTime$1 stressStoreViewModel$fetchFirstDataTime$1;
        if (continuation instanceof StressStoreViewModel$fetchFirstDataTime$1) {
            stressStoreViewModel$fetchFirstDataTime$1 = (StressStoreViewModel$fetchFirstDataTime$1) continuation;
            int i = stressStoreViewModel$fetchFirstDataTime$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                stressStoreViewModel$fetchFirstDataTime$1.label = i - Integer.MIN_VALUE;
            } else {
                stressStoreViewModel$fetchFirstDataTime$1 = new StressStoreViewModel$fetchFirstDataTime$1(this, continuation);
            }
        }
        Object objC = stressStoreViewModel$fetchFirstDataTime$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = stressStoreViewModel$fetchFirstDataTime$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            rnl.a("StressStoreViewModel", "fetchFirstDataTime");
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(u(0));
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            stressStoreViewModel$fetchFirstDataTime$1.L$0 = this;
            stressStoreViewModel$fetchFirstDataTime$1.label = 1;
            objC = qeh.c(sportHealthData, stressStoreViewModel$fetchFirstDataTime$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (StressStoreViewModel) stressStoreViewModel$fetchFirstDataTime$1.L$0;
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        return this.x((CommonBackBean) objC);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(Continuation<? super StressDataStat> continuation) {
        StressStoreViewModel$fetchLastDataTime$2 stressStoreViewModel$fetchLastDataTime$2;
        if (continuation instanceof StressStoreViewModel$fetchLastDataTime$2) {
            stressStoreViewModel$fetchLastDataTime$2 = (StressStoreViewModel$fetchLastDataTime$2) continuation;
            int i = stressStoreViewModel$fetchLastDataTime$2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                stressStoreViewModel$fetchLastDataTime$2.label = i - Integer.MIN_VALUE;
            } else {
                stressStoreViewModel$fetchLastDataTime$2 = new StressStoreViewModel$fetchLastDataTime$2(this, continuation);
            }
        }
        Object objC = stressStoreViewModel$fetchLastDataTime$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = stressStoreViewModel$fetchLastDataTime$2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            rnl.a("StressStoreViewModel", "fetchLastDataTime");
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(u(1));
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            stressStoreViewModel$fetchLastDataTime$2.L$0 = this;
            stressStoreViewModel$fetchLastDataTime$2.label = 1;
            objC = qeh.c(sportHealthData, stressStoreViewModel$fetchLastDataTime$2);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (StressStoreViewModel) stressStoreViewModel$fetchLastDataTime$2.L$0;
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        return this.x((CommonBackBean) objC);
    }

    public final StressDataStat x(CommonBackBean commonBackBean) {
        if (commonBackBean.getObj() == null) {
            return null;
        }
        rnl.a("StressStoreViewModel", "fetchLastDataTime result: " + commonBackBean.getObj());
        Object obj = commonBackBean.getObj();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.stress.StressDataStat>");
        List list = (List) obj;
        if (list.isEmpty()) {
            return null;
        }
        rnl.c("StressStoreViewModel", "fetchLastDataTime result:" + h55.a(((StressDataStat) list.get(0)).getDate()));
        return (StressDataStat) CollectionsKt.first(list);
    }

    public final void y(String str) {
        this.ssoid = str;
    }
}
