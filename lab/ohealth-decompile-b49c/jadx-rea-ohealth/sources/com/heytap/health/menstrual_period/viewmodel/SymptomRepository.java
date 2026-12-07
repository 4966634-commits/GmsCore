package com.heytap.health.menstrual_period.viewmodel;

import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.menstrualcycle.MenstrualCycleSymptom;
import com.heytap.databaseengine.model.weight.WeightBodyFat;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.menstrual_period.device.CycleDeviceApi;
import com.heytap.health.menstrual_period.device.a;
import com.heytap.health.menstrual_period.viewmodel.SymptomRepository;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$Symptom;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomData;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomPerDay;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.SymptomWithTime;
import com.oplus.aiunit.vision.bk4;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lr5;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.xyl;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.yv0;
import com.platform.account.webview.constant.Constants;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 52\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@¢\u0006\u0004\b\b\u0010\tJ&\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\f0\u0004H\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ=\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u001e\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00040\u00140\u0013¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJH\u0010\u001e\u001a*\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00040\u001cj\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0004`\u001d2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u001e\u0010\u001bJ \u0010 \u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b \u0010\u001bJ.\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010$\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b&\u0010'J\"\u0010(\u001a\u0004\u0018\u00010%2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b(\u0010\u001bJ+\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\n2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u0004H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020,2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/SymptomRepository;", "", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/menstrualcycle/MenstrualCycleSymptom;", "symptomDbList", "", "g", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", IDeviceEvent.FLAG_MAC, "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$SymptomPerDay;", "", "f", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "startTime", "endTime", "Landroidx/lifecycle/MutableLiveData;", "", "Ljava/time/LocalDate;", "Lcom/oplus/aiunit/vision/tzl;", "allSymptomLiveData", "n", "(JJLandroidx/lifecycle/MutableLiveData;)V", CmcdData.STREAMING_FORMAT_HLS, "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/protocol/menstrualcycle/MenstrualCycle$SymptomData;", "k", "updateTime", CmcdData.STREAM_TYPE_LIVE, "(JJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "curDayMaxTime", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "symptomPerDayList", "o", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "Lcom/heytap/databaseengine/option/DataReadOption;", "c", "(JJ)Lcom/heytap/databaseengine/option/DataReadOption;", "Lcom/heytap/health/menstrual_period/device/CycleDeviceApi;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "e", "()Lcom/heytap/health/menstrual_period/device/CycleDeviceApi;", "cycleDeviceApi", "b", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSymptomRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomRepository.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,282:1\n1563#2:283\n1634#2,2:284\n1563#2:286\n1634#2,3:287\n1636#2:290\n1563#2:302\n1634#2,3:303\n295#2,2:306\n351#3,11:291\n*S KotlinDebug\n*F\n+ 1 SymptomRepository.kt\ncom/heytap/health/menstrual_period/viewmodel/SymptomRepository\n*L\n77#1:283\n77#1:284,2\n78#1:286\n78#1:287,3\n77#1:290\n245#1:302\n245#1:303,3\n248#1:306,2\n201#1:291,11\n*E\n"})
/* loaded from: classes10.dex */
public final class SymptomRepository {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleDeviceApi = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ezl
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SymptomRepository.d();
        }
    });

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/menstrual_period/viewmodel/SymptomRepository$b", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends yv0<CommonBackBean> {
        public final /* synthetic */ long i;
        public final /* synthetic */ CancellableContinuation<List<MenstrualCycle$SymptomPerDay>> j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(long j, CancellableContinuation<? super List<MenstrualCycle$SymptomPerDay>> cancellableContinuation) {
            this.i = j;
            this.j = cancellableContinuation;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            f2b.g("SymptomRepository", "queryDeviceSymptom error:" + e.getMessage());
            super.onError(e);
            CancellableContinuation<List<MenstrualCycle$SymptomPerDay>> cancellableContinuation = this.j;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(ResultKt.createFailure(e)));
        }

        @Override // com.oplus.aiunit.vision.yv0
        @SuppressLint({"SetTextI18n"})
        public void next(CommonBackBean result) {
            List<MenstrualCycleSymptom> listEmptyList;
            Intrinsics.checkNotNullParameter(result, "result");
            bk4.Companion aVar = bk4.INSTANCE;
            aVar.b("SymptomRepository", "queryDeviceSymptom result null:" + (result.getObj() != null));
            xyl xylVar = new xyl();
            if (result.getObj() == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                Object obj = result.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.menstrualcycle.MenstrualCycleSymptom>");
                listEmptyList = (List) obj;
            }
            List<MenstrualCycle$SymptomPerDay> listB = xylVar.b(listEmptyList, this.i);
            aVar.b("SymptomRepository", "queryDeviceSymptom todevice data:" + a.INSTANCE.i(listB));
            this.j.resumeWith(Result.m4889constructorimpl(listB));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/menstrual_period/viewmodel/SymptomRepository$c", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends yv0<CommonBackBean> {
        public final /* synthetic */ MutableLiveData<Map<LocalDate, List<SymptomWithTime>>> i;

        public c(MutableLiveData<Map<LocalDate, List<SymptomWithTime>>> mutableLiveData) {
            this.i = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.yv0
        @SuppressLint({"SetTextI18n"})
        public void next(CommonBackBean result) {
            List<MenstrualCycleSymptom> listEmptyList;
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.o("SymptomRepository", "querySymptom result null:" + (result.getObj() != null));
            xyl xylVar = new xyl();
            if (result.getObj() == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                Object obj = result.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.menstrualcycle.MenstrualCycleSymptom>");
                listEmptyList = (List) obj;
            }
            Map<LocalDate, List<SymptomWithTime>> mapC = xylVar.c(listEmptyList);
            this.i.postValue(mapC);
            f2b.o("SymptomRepository", "final map:" + mapC.keySet().size());
        }
    }

    public static final CycleDeviceApi d() {
        return new CycleDeviceApi();
    }

    public final DataReadOption c(long startTime, long endTime) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setDataTable(1062);
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(startTime);
        dataReadOption.setEndTime(endTime);
        dataReadOption.setSortOrder(0);
        return dataReadOption;
    }

    public final CycleDeviceApi e() {
        return (CycleDeviceApi) this.cycleDeviceApi.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(@NotNull String str, @NotNull List<MenstrualCycle$SymptomPerDay> list, @NotNull Continuation<? super Unit> continuation) {
        SymptomRepository$insertDeviceSymptom$1 symptomRepository$insertDeviceSymptom$1;
        if (continuation instanceof SymptomRepository$insertDeviceSymptom$1) {
            symptomRepository$insertDeviceSymptom$1 = (SymptomRepository$insertDeviceSymptom$1) continuation;
            int i = symptomRepository$insertDeviceSymptom$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                symptomRepository$insertDeviceSymptom$1.label = i - Integer.MIN_VALUE;
            } else {
                symptomRepository$insertDeviceSymptom$1 = new SymptomRepository$insertDeviceSymptom$1(this, continuation);
            }
        }
        Object objC = symptomRepository$insertDeviceSymptom$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = symptomRepository$insertDeviceSymptom$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.o("SymptomRepository", "insertDeviceSymptom");
            List<MenstrualCycleSymptom> listO = o(str, list);
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1062);
            dataInsertOption.setDatas(listO);
            ocd<CommonBackBean> ocdVarInsertSportHealthData = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption);
            Intrinsics.checkNotNullExpressionValue(ocdVarInsertSportHealthData, "insertSportHealthData(...)");
            symptomRepository$insertDeviceSymptom$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            symptomRepository$insertDeviceSymptom$1.L$1 = SpillingKt.nullOutSpilledVariable(list);
            symptomRepository$insertDeviceSymptom$1.L$2 = SpillingKt.nullOutSpilledVariable(listO);
            symptomRepository$insertDeviceSymptom$1.L$3 = SpillingKt.nullOutSpilledVariable(dataInsertOption);
            symptomRepository$insertDeviceSymptom$1.label = 1;
            objC = qeh.c(ocdVarInsertSportHealthData, symptomRepository$insertDeviceSymptom$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        f2b.o("SymptomRepository", "insertDeviceSymptom " + ((CommonBackBean) objC));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(@NotNull List<MenstrualCycleSymptom> list, @NotNull Continuation<? super Boolean> continuation) throws Throwable {
        SymptomRepository$insertSymptom$1 symptomRepository$insertSymptom$1;
        if (continuation instanceof SymptomRepository$insertSymptom$1) {
            symptomRepository$insertSymptom$1 = (SymptomRepository$insertSymptom$1) continuation;
            int i = symptomRepository$insertSymptom$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                symptomRepository$insertSymptom$1.label = i - Integer.MIN_VALUE;
            } else {
                symptomRepository$insertSymptom$1 = new SymptomRepository$insertSymptom$1(this, continuation);
            }
        }
        Object objB = symptomRepository$insertSymptom$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = symptomRepository$insertSymptom$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            bk4.INSTANCE.b("SymptomRepository", "insertSymptom symptomDbList:" + list);
            if (list.isEmpty()) {
                f2b.o("SymptomRepository", "symptomDbList is null, do nothing");
                return Boxing.boxBoolean(false);
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1062);
            dataInsertOption.setDatas(list);
            ocd<CommonBackBean> ocdVarInsertSportHealthData = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption);
            Intrinsics.checkNotNullExpressionValue(ocdVarInsertSportHealthData, "insertSportHealthData(...)");
            symptomRepository$insertSymptom$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
            symptomRepository$insertSymptom$1.L$1 = SpillingKt.nullOutSpilledVariable(dataInsertOption);
            symptomRepository$insertSymptom$1.label = 1;
            objB = qeh.b(ocdVarInsertSportHealthData, symptomRepository$insertSymptom$1);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        boolean zBooleanValue = ((Boolean) objB).booleanValue();
        f2b.o("SymptomRepository", "insertSymptom insertResult:" + zBooleanValue);
        CycleDeviceApi.o0(e(), false, 1, null);
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(long j, long j2, @NotNull Continuation<? super List<SymptomWithTime>> continuation) {
        SymptomRepository$queryCurDaySymptom$1 symptomRepository$queryCurDaySymptom$1;
        List<MenstrualCycleSymptom> listEmptyList;
        if (continuation instanceof SymptomRepository$queryCurDaySymptom$1) {
            symptomRepository$queryCurDaySymptom$1 = (SymptomRepository$queryCurDaySymptom$1) continuation;
            int i = symptomRepository$queryCurDaySymptom$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                symptomRepository$queryCurDaySymptom$1.label = i - Integer.MIN_VALUE;
            } else {
                symptomRepository$queryCurDaySymptom$1 = new SymptomRepository$queryCurDaySymptom$1(this, continuation);
            }
        }
        Object objC = symptomRepository$queryCurDaySymptom$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = symptomRepository$queryCurDaySymptom$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.o("SymptomRepository", "querySymptom startTime:" + y45.C(j, null, 1, null) + ", endTime:" + y45.C(j2, null, 1, null));
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(c(j, j2));
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            symptomRepository$queryCurDaySymptom$1.J$0 = j;
            symptomRepository$queryCurDaySymptom$1.J$1 = j2;
            symptomRepository$queryCurDaySymptom$1.label = 1;
            objC = qeh.c(sportHealthData, symptomRepository$queryCurDaySymptom$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        bk4.Companion aVar = bk4.INSTANCE;
        aVar.b("SymptomRepository", "queryCurDaySymptom result null:" + commonBackBean.getObj());
        xyl xylVar = new xyl();
        if (commonBackBean.getObj() == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.menstrualcycle.MenstrualCycleSymptom>");
            listEmptyList = (List) obj;
        }
        List<SymptomWithTime> listA = xylVar.a(listEmptyList);
        aVar.b("SymptomRepository", "final map:" + listA);
        return listA;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(long j, @NotNull Continuation<? super Float> continuation) {
        SymptomRepository$queryCurDayWeight$1 symptomRepository$queryCurDayWeight$1;
        Object next;
        if (continuation instanceof SymptomRepository$queryCurDayWeight$1) {
            symptomRepository$queryCurDayWeight$1 = (SymptomRepository$queryCurDayWeight$1) continuation;
            int i = symptomRepository$queryCurDayWeight$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                symptomRepository$queryCurDayWeight$1.label = i - Integer.MIN_VALUE;
            } else {
                symptomRepository$queryCurDayWeight$1 = new SymptomRepository$queryCurDayWeight$1(this, continuation);
            }
        }
        Object objC = symptomRepository$queryCurDayWeight$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = symptomRepository$queryCurDayWeight$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            DataReadOption dataReadOption = new DataReadOption();
            String ssoid = bm.a().getSsoid();
            dataReadOption.setSsoid(ssoid);
            dataReadOption.setWeightUserTagId(ssoid);
            dataReadOption.setWeightMeasurementMinTimestamp(j);
            dataReadOption.setCount(1);
            dataReadOption.setDataTable(1021);
            dataReadOption.setSortOrder(1);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            symptomRepository$queryCurDayWeight$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            symptomRepository$queryCurDayWeight$1.L$1 = SpillingKt.nullOutSpilledVariable(ssoid);
            symptomRepository$queryCurDayWeight$1.J$0 = j;
            symptomRepository$queryCurDayWeight$1.label = 1;
            objC = qeh.c(sportHealthData, symptomRepository$queryCurDayWeight$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = symptomRepository$queryCurDayWeight$1.J$0;
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        if (commonBackBean.getObj() == null) {
            f2b.o("SymptomRepository", "queryCurDayWeight error:" + commonBackBean.getErrorCode());
            return null;
        }
        Object obj = commonBackBean.getObj();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.weight.WeightBodyFat?>");
        List<WeightBodyFat> list = (List) obj;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (WeightBodyFat weightBodyFat : list) {
            arrayList.add(weightBodyFat != null ? Boxing.boxLong(weightBodyFat.getMeasurementTime()) : null);
        }
        f2b.o("SymptomRepository", "fetchWeightBodyFatList：result :" + arrayList);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            WeightBodyFat weightBodyFat2 = (WeightBodyFat) next;
            if (Intrinsics.areEqual(weightBodyFat2 != null ? y45.A(weightBodyFat2.getMeasurementTime(), null, 1, null) : null, y45.A(j, null, 1, null))) {
                break;
            }
        }
        WeightBodyFat weightBodyFat3 = (WeightBodyFat) next;
        String weight = weightBodyFat3 != null ? weightBodyFat3.getWeight() : null;
        if (weight != null) {
            return Boxing.boxFloat(Float.parseFloat(weight) / 1000.0f);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(long j, long j2, @NotNull Continuation<? super Float> continuation) {
        SymptomRepository$queryCurDayWrist$1 symptomRepository$queryCurDayWrist$1;
        List list;
        if (continuation instanceof SymptomRepository$queryCurDayWrist$1) {
            symptomRepository$queryCurDayWrist$1 = (SymptomRepository$queryCurDayWrist$1) continuation;
            int i = symptomRepository$queryCurDayWrist$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                symptomRepository$queryCurDayWrist$1.label = i - Integer.MIN_VALUE;
            } else {
                symptomRepository$queryCurDayWrist$1 = new SymptomRepository$queryCurDayWrist$1(this, continuation);
            }
        }
        Object objC = symptomRepository$queryCurDayWrist$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = symptomRepository$queryCurDayWrist$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setStartTime(j);
            dataReadOption.setEndTime(j2);
            dataReadOption.setGroupUnitType(4);
            dataReadOption.setDataTable(1064);
            dataReadOption.setSortOrder(0);
            ArrayList arrayList = new ArrayList();
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            symptomRepository$queryCurDayWrist$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            symptomRepository$queryCurDayWrist$1.L$1 = arrayList;
            symptomRepository$queryCurDayWrist$1.J$0 = j;
            symptomRepository$queryCurDayWrist$1.J$1 = j2;
            symptomRepository$queryCurDayWrist$1.label = 1;
            objC = qeh.c(sportHealthData, symptomRepository$queryCurDayWrist$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) symptomRepository$queryCurDayWrist$1.L$1;
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        if (commonBackBean.getObj() != null) {
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat>");
            list.addAll((List) obj);
            bk4.INSTANCE.b("SymptomRepository", "wrist history stat data list is : " + list);
        }
        f2b.o("SymptomRepository", "queryCurDayWrist " + list.size() + Consistents.SPLIT_DOS + commonBackBean.getErrorCode());
        if (((WristTemperatureStat) CollectionsKt.firstOrNull(list)) != null) {
            return Boxing.boxFloat(RangesKt.coerceAtMost(RangesKt.coerceAtLeast((r5.getWristTemperature() - r5.getDayBaseLineWristTemperature()) / 100.0f, -8.0f), 8.0f));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(long j, long j2, @NotNull Continuation<? super MenstrualCycle$SymptomData> continuation) {
        SymptomRepository$queryDeviceRangeSymptom$1 symptomRepository$queryDeviceRangeSymptom$1;
        List<MenstrualCycleSymptom> listEmptyList;
        if (continuation instanceof SymptomRepository$queryDeviceRangeSymptom$1) {
            symptomRepository$queryDeviceRangeSymptom$1 = (SymptomRepository$queryDeviceRangeSymptom$1) continuation;
            int i = symptomRepository$queryDeviceRangeSymptom$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                symptomRepository$queryDeviceRangeSymptom$1.label = i - Integer.MIN_VALUE;
            } else {
                symptomRepository$queryDeviceRangeSymptom$1 = new SymptomRepository$queryDeviceRangeSymptom$1(this, continuation);
            }
        }
        Object objC = symptomRepository$queryDeviceRangeSymptom$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = symptomRepository$queryDeviceRangeSymptom$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.o("SymptomRepository", "querySymptom startTime:" + y45.C(j, null, 1, null) + ", endTime:" + y45.C(j2, null, 1, null));
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(c(j, j2));
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            symptomRepository$queryDeviceRangeSymptom$1.J$0 = j;
            symptomRepository$queryDeviceRangeSymptom$1.J$1 = j2;
            symptomRepository$queryDeviceRangeSymptom$1.label = 1;
            objC = qeh.c(sportHealthData, symptomRepository$queryDeviceRangeSymptom$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        xyl xylVar = new xyl();
        if (commonBackBean.getObj() == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.menstrualcycle.MenstrualCycleSymptom>");
            listEmptyList = (List) obj;
        }
        List<MenstrualCycle$SymptomPerDay> listB = xylVar.b(listEmptyList, 0L);
        f2b.o("SymptomRepository", "queryDeviceRangeSymptom final map:" + listB.size());
        MenstrualCycle$SymptomData menstrualCycle$SymptomDataBuild = MenstrualCycle$SymptomData.newBuilder().addAllSymptom(listB).build();
        Intrinsics.checkNotNullExpressionValue(menstrualCycle$SymptomDataBuild, "build(...)");
        return menstrualCycle$SymptomDataBuild;
    }

    @Nullable
    public final Object l(long j, long j2, long j3, @NotNull Continuation<? super List<MenstrualCycle$SymptomPerDay>> continuation) {
        f2b.o("SymptomRepository", "queryDeviceSymptom startTime:" + y45.C(j, null, 1, null) + ", endTime:" + y45.C(j2, null, 1, null) + ",updateTime:" + y45.C(j3, null, 1, null));
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        SportHealthDataAPI.getInstance().readSportHealthData(c(j, j2)).h0(pz8.a()).D0(pz8.a()).subscribe(new b(j3, cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(long j, long j2, @NotNull Continuation<? super HashMap<LocalDate, List<SymptomWithTime>>> continuation) {
        SymptomRepository$querySymptom$2 symptomRepository$querySymptom$2;
        List<MenstrualCycleSymptom> listEmptyList;
        if (continuation instanceof SymptomRepository$querySymptom$2) {
            symptomRepository$querySymptom$2 = (SymptomRepository$querySymptom$2) continuation;
            int i = symptomRepository$querySymptom$2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                symptomRepository$querySymptom$2.label = i - Integer.MIN_VALUE;
            } else {
                symptomRepository$querySymptom$2 = new SymptomRepository$querySymptom$2(this, continuation);
            }
        }
        Object objC = symptomRepository$querySymptom$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = symptomRepository$querySymptom$2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.o("SymptomRepository", "querySymptom startTime:" + y45.C(j, null, 1, null) + ", endTime:" + y45.C(j2, null, 1, null));
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(c(j, j2));
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            symptomRepository$querySymptom$2.J$0 = j;
            symptomRepository$querySymptom$2.J$1 = j2;
            symptomRepository$querySymptom$2.label = 1;
            objC = qeh.c(sportHealthData, symptomRepository$querySymptom$2);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        xyl xylVar = new xyl();
        if (commonBackBean.getObj() == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.menstrualcycle.MenstrualCycleSymptom>");
            listEmptyList = (List) obj;
        }
        Map<LocalDate, List<SymptomWithTime>> mapC = xylVar.c(listEmptyList);
        bk4.INSTANCE.b("SymptomRepository", "final map:" + mapC);
        return new HashMap(mapC);
    }

    public final void n(long startTime, long endTime, @NotNull MutableLiveData<Map<LocalDate, List<SymptomWithTime>>> allSymptomLiveData) {
        Intrinsics.checkNotNullParameter(allSymptomLiveData, "allSymptomLiveData");
        f2b.o("SymptomRepository", "querySymptom startTime:" + startTime + ", endTime:" + endTime);
        SportHealthDataAPI.getInstance().readSportHealthData(c(startTime, endTime)).h0(pz8.a()).D0(pz8.a()).subscribe(new c(allSymptomLiveData));
    }

    public final List<MenstrualCycleSymptom> o(String mac, List<MenstrualCycle$SymptomPerDay> symptomPerDayList) {
        f2b.o("SymptomRepository", "transDeviceSymptomToDb");
        String ssoid = bm.a().getSsoid();
        List<MenstrualCycle$SymptomPerDay> list = symptomPerDayList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (MenstrualCycle$SymptomPerDay menstrualCycle$SymptomPerDay : list) {
            List<MenstrualCycle$Symptom> symptomList = menstrualCycle$SymptomPerDay.getSymptomList();
            Intrinsics.checkNotNullExpressionValue(symptomList, "getSymptomList(...)");
            List<MenstrualCycle$Symptom> list2 = symptomList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (MenstrualCycle$Symptom menstrualCycle$Symptom : list2) {
                a.Companion c0362a = a.INSTANCE;
                f2b.o("SymptomRepository", "transDeviceSymptomToDb " + y45.A(c0362a.j(menstrualCycle$SymptomPerDay.getCreateTime()), null, 1, null) + ",  type = " + menstrualCycle$Symptom.getSymptomType() + ", value = " + menstrualCycle$Symptom.getSymptomValue() + Consistents.SPLIT_DOS + menstrualCycle$Symptom.getModifiedTime());
                MenstrualCycleSymptom menstrualCycleSymptom = new MenstrualCycleSymptom();
                Intrinsics.checkNotNull(ssoid);
                menstrualCycleSymptom.setSsoid(ssoid);
                menstrualCycleSymptom.setDataClient(mac);
                menstrualCycleSymptom.setClientModel(lr5.a(mac).o3());
                menstrualCycleSymptom.setDataCreatedTimestamp(c0362a.j(menstrualCycle$SymptomPerDay.getCreateTime()));
                menstrualCycleSymptom.setUpdateTimestamp(c0362a.j(menstrualCycle$Symptom.getModifiedTime()));
                menstrualCycleSymptom.setType(menstrualCycle$Symptom.getSymptomType());
                menstrualCycleSymptom.setValue(Integer.valueOf(menstrualCycle$Symptom.getSymptomValue()));
                arrayList2.add(menstrualCycleSymptom);
            }
            arrayList.add(arrayList2);
        }
        return CollectionsKt.flatten(arrayList);
    }
}
