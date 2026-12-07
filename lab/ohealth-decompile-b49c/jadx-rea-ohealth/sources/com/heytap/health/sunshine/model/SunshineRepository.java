package com.heytap.health.sunshine.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.sunshine.SunshineDetail;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.databaseengine.model.sunshine.Vitamin;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.cx9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.xim;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J0\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J0\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0015\u0010\u0014J&\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J&\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0018\u0010\u0017J \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010#¨\u0006&"}, d2 = {"Lcom/heytap/health/sunshine/model/SunshineRepository;", "Lcom/oplus/aiunit/vision/cx9;", "<init>", "()V", "", "ssoid", "", "j", "(Ljava/lang/String;)V", "", "groupUnitType", "", "startTime", "endTime", "", "Lcom/heytap/databaseengine/model/sunshine/SunshineDetail;", "e", "(IJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", "g", "(JJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "d", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "intakeIU", "timestampMillis", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/ocd;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/ocd;", "Ljava/lang/String;", "Lcom/heytap/health/sunshine/model/SunshineDataProcess;", "Lcom/heytap/health/sunshine/model/SunshineDataProcess;", "dataProcess", "c", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSunshineRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineRepository.kt\ncom/heytap/health/sunshine/model/SunshineRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,229:1\n1#2:230\n*E\n"})
/* loaded from: classes11.dex */
public final class SunshineRepository implements cx9 {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public volatile String ssoid;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final SunshineDataProcess dataProcess;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSunshineRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineRepository.kt\ncom/heytap/health/sunshine/model/SunshineRepository$queryLastDataTime$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,229:1\n295#2,2:230\n295#2,2:232\n*S KotlinDebug\n*F\n+ 1 SunshineRepository.kt\ncom/heytap/health/sunshine/model/SunshineRepository$queryLastDataTime$1\n*L\n209#1:230,2\n210#1:232,2\n*E\n"})
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long apply(CommonBackBean commonBackBean) {
            T next;
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            Object obj = commonBackBean.getObj();
            SunshineStat sunshineStat = null;
            List listEmptyList = obj instanceof List ? (List) obj : null;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list = listEmptyList;
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = (T) null;
                    break;
                }
                next = it.next();
                if (StringsKt.contains$default((CharSequence) ((SunshineStat) next).getDataClient(), (CharSequence) ":", false, 2, (Object) null)) {
                    break;
                }
            }
            SunshineStat sunshineStat2 = next;
            if (sunshineStat2 == null) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    T next2 = it2.next();
                    if (((SunshineStat) next2).getTotalDuration() > 0) {
                        sunshineStat = next2;
                        break;
                    }
                }
                sunshineStat2 = sunshineStat;
            }
            if (sunshineStat2 == null) {
                return Long.MIN_VALUE;
            }
            f2b.o("SunshineRepository", "queryLastDataTime size=" + listEmptyList.size() + ", validDate=" + sunshineStat2.getDate() + ", duration=" + sunshineStat2.getTotalDuration());
            return Long.valueOf(h55.a(sunshineStat2.getDate()));
        }
    }

    public SunshineRepository() {
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        this.ssoid = ssoid;
        this.dataProcess = new SunshineDataProcess();
    }

    public static /* synthetic */ Object c(SunshineRepository sunshineRepository, long j, long j2, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return sunshineRepository.b(j, j2, i, continuation);
    }

    public static /* synthetic */ Object h(SunshineRepository sunshineRepository, long j, long j2, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 4;
        }
        return sunshineRepository.g(j, j2, i, continuation);
    }

    @Override // com.oplus.aiunit.vision.cx9
    @NotNull
    public ocd<Long> a() {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(this.ssoid);
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setCount(60);
        dataReadOption.setDataTable(1081);
        dataReadOption.setGroupUnitType(4);
        dataReadOption.setReadHealthDataType(1);
        dataReadOption.setSortOrder(1);
        ocd ocdVarE0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(b.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarE0, "map(...)");
        return ocdVarE0;
    }

    @Nullable
    public final Object b(long j, long j2, int i, @NotNull Continuation<? super List<SunshineDetail>> continuation) {
        return e(i, j, j2, continuation);
    }

    @Nullable
    public final Object d(long j, long j2, @NotNull Continuation<? super List<SunshineStat>> continuation) {
        return g(j, j2, 4, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(int i, long j, long j2, @NotNull Continuation<? super List<SunshineDetail>> continuation) {
        SunshineRepository$fetchDayDetailData$1 sunshineRepository$fetchDayDetailData$1;
        List list;
        if (continuation instanceof SunshineRepository$fetchDayDetailData$1) {
            sunshineRepository$fetchDayDetailData$1 = (SunshineRepository$fetchDayDetailData$1) continuation;
            int i2 = sunshineRepository$fetchDayDetailData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sunshineRepository$fetchDayDetailData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sunshineRepository$fetchDayDetailData$1 = new SunshineRepository$fetchDayDetailData$1(this, continuation);
            }
        }
        Object obj = sunshineRepository$fetchDayDetailData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sunshineRepository$fetchDayDetailData$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(this.ssoid);
            dataReadOption.setStartTime(j);
            dataReadOption.setEndTime(j2);
            dataReadOption.setGroupUnitType(i);
            dataReadOption.setDataTable(zzfjm.zzF);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            sunshineRepository$fetchDayDetailData$1.L$0 = arrayList;
            sunshineRepository$fetchDayDetailData$1.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            sunshineRepository$fetchDayDetailData$1.I$0 = i;
            sunshineRepository$fetchDayDetailData$1.J$0 = j;
            sunshineRepository$fetchDayDetailData$1.J$1 = j2;
            sunshineRepository$fetchDayDetailData$1.label = 1;
            Object objC = qeh.c(sportHealthData, sunshineRepository$fetchDayDetailData$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objC;
            list = arrayList;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = sunshineRepository$fetchDayDetailData$1.J$1;
            j = sunshineRepository$fetchDayDetailData$1.J$0;
            list = (List) sunshineRepository$fetchDayDetailData$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        CommonBackBean commonBackBean = (CommonBackBean) obj;
        if (commonBackBean.getErrorCode() != 0) {
            f2b.g("SunshineRepository", "fetchDayDetailData failed errorCode: " + commonBackBean.getErrorCode());
            return list;
        }
        Object obj2 = commonBackBean.getObj();
        List list2 = obj2 instanceof List ? (List) obj2 : null;
        if (list2 != null) {
            Boxing.boxBoolean(list.addAll(list2));
        }
        f2b.o("SunshineRepository", "fetchDayDetailData size=" + list.size() + ", startTime=" + op9.d(j, "yyyMMMdd HH:mm") + ", endTime=" + op9.d(j2, "yyyMMMdd HH:mm"));
        return list;
    }

    @Nullable
    public final Object f(long j, long j2, @NotNull Continuation<? super List<SunshineStat>> continuation) {
        return g(j, j2, 6, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.List] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(long j, long j2, int i, @NotNull Continuation<? super List<SunshineStat>> continuation) {
        SunshineRepository$fetchStatData$1 sunshineRepository$fetchStatData$1;
        DataReadOption dataReadOption;
        long j3;
        int i2;
        ArrayList arrayList;
        long j4 = j;
        if (continuation instanceof SunshineRepository$fetchStatData$1) {
            sunshineRepository$fetchStatData$1 = (SunshineRepository$fetchStatData$1) continuation;
            int i3 = sunshineRepository$fetchStatData$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sunshineRepository$fetchStatData$1.label = i3 - Integer.MIN_VALUE;
            } else {
                sunshineRepository$fetchStatData$1 = new SunshineRepository$fetchStatData$1(this, continuation);
            }
        }
        SunshineRepository$fetchStatData$1 sunshineRepository$fetchStatData$12 = sunshineRepository$fetchStatData$1;
        Object obj = sunshineRepository$fetchStatData$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = sunshineRepository$fetchStatData$12.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList2 = new ArrayList();
            dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(this.ssoid);
            dataReadOption.setStartTime(j4);
            dataReadOption.setEndTime(j2);
            if (i == 6) {
                dataReadOption.setGroupUnitType(i);
            }
            dataReadOption.setDataTable(1081);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            sunshineRepository$fetchStatData$12.L$0 = arrayList2;
            sunshineRepository$fetchStatData$12.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            sunshineRepository$fetchStatData$12.J$0 = j4;
            sunshineRepository$fetchStatData$12.J$1 = j2;
            sunshineRepository$fetchStatData$12.I$0 = i;
            sunshineRepository$fetchStatData$12.label = 1;
            Object objC = qeh.c(sportHealthData, sunshineRepository$fetchStatData$12);
            if (objC != coroutine_suspended) {
                j3 = j2;
                i2 = i;
                arrayList = arrayList2;
                obj = objC;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        int i5 = sunshineRepository$fetchStatData$12.I$0;
        long j5 = sunshineRepository$fetchStatData$12.J$1;
        long j6 = sunshineRepository$fetchStatData$12.J$0;
        dataReadOption = (DataReadOption) sunshineRepository$fetchStatData$12.L$1;
        ?? r10 = (List) sunshineRepository$fetchStatData$12.L$0;
        ResultKt.throwOnFailure(obj);
        i2 = i5;
        j3 = j5;
        j4 = j6;
        arrayList = r10;
        CommonBackBean commonBackBean = (CommonBackBean) obj;
        if (commonBackBean.getErrorCode() == 0) {
            Object obj2 = commonBackBean.getObj();
            List list = obj2 instanceof List ? (List) obj2 : null;
            if (list != null) {
                Boxing.boxBoolean(arrayList.addAll(list));
            }
            f2b.o("SunshineRepository", "fetchStatData size=" + arrayList.size() + ", startTime=" + op9.d(j4, "yyyMMMdd HH:mm") + ", endTime=" + op9.d(j3, "yyyMMMdd HH:mm"));
        } else {
            f2b.g("SunshineRepository", "fetchStatData failed errorCode: " + commonBackBean.getErrorCode());
        }
        SunshineDataProcess sunshineDataProcess = this.dataProcess;
        sunshineRepository$fetchStatData$12.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
        sunshineRepository$fetchStatData$12.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOption);
        sunshineRepository$fetchStatData$12.J$0 = j4;
        sunshineRepository$fetchStatData$12.J$1 = j3;
        sunshineRepository$fetchStatData$12.I$0 = i2;
        sunshineRepository$fetchStatData$12.label = 2;
        Object objD = sunshineDataProcess.d(j4, j3, arrayList, i2, sunshineRepository$fetchStatData$12);
        return objD == coroutine_suspended ? coroutine_suspended : objD;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(int i, long j, @NotNull Continuation<? super Boolean> continuation) {
        SunshineRepository$saveVitaminDIntakeRecord$1 sunshineRepository$saveVitaminDIntakeRecord$1;
        int i2 = i;
        if (continuation instanceof SunshineRepository$saveVitaminDIntakeRecord$1) {
            sunshineRepository$saveVitaminDIntakeRecord$1 = (SunshineRepository$saveVitaminDIntakeRecord$1) continuation;
            int i3 = sunshineRepository$saveVitaminDIntakeRecord$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sunshineRepository$saveVitaminDIntakeRecord$1.label = i3 - Integer.MIN_VALUE;
            } else {
                sunshineRepository$saveVitaminDIntakeRecord$1 = new SunshineRepository$saveVitaminDIntakeRecord$1(this, continuation);
            }
        }
        Object objC = sunshineRepository$saveVitaminDIntakeRecord$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = sunshineRepository$saveVitaminDIntakeRecord$1.label;
        boolean z = true;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(objC);
                Vitamin vitamin = new Vitamin(null, null, null, 0, 0, 0, 0L, 0, 255, null);
                String ssoid = bm.a().getSsoid();
                Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
                vitamin.setSsoid(ssoid);
                String strK = xim.k();
                Intrinsics.checkNotNullExpressionValue(strK, "getDataClient(...)");
                vitamin.setDataClient(strK);
                vitamin.setClientModel("Phone");
                vitamin.setDataCreatedTimestamp(j);
                vitamin.setDosage(i2);
                DataInsertOption dataInsertOption = new DataInsertOption();
                dataInsertOption.setDatas(CollectionsKt.listOf(vitamin));
                dataInsertOption.setDataTable(1083);
                ocd<CommonBackBean> ocdVarInsertSportHealthData = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption);
                Intrinsics.checkNotNullExpressionValue(ocdVarInsertSportHealthData, "insertSportHealthData(...)");
                sunshineRepository$saveVitaminDIntakeRecord$1.L$0 = SpillingKt.nullOutSpilledVariable(vitamin);
                sunshineRepository$saveVitaminDIntakeRecord$1.L$1 = SpillingKt.nullOutSpilledVariable(dataInsertOption);
                sunshineRepository$saveVitaminDIntakeRecord$1.I$0 = i2;
                sunshineRepository$saveVitaminDIntakeRecord$1.J$0 = j;
                sunshineRepository$saveVitaminDIntakeRecord$1.label = 1;
                objC = qeh.c(ocdVarInsertSportHealthData, sunshineRepository$saveVitaminDIntakeRecord$1);
                if (objC == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = sunshineRepository$saveVitaminDIntakeRecord$1.I$0;
                ResultKt.throwOnFailure(objC);
            }
            Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
            CommonBackBean commonBackBean = (CommonBackBean) objC;
            if (commonBackBean.getErrorCode() != 0) {
                z = false;
            }
            if (z) {
                f2b.o("SunshineRepository", "saveVitaminDIntakeRecord success, intakeIU=" + i2);
            } else {
                f2b.g("SunshineRepository", "saveVitaminDIntakeRecord failed, errorCode=" + commonBackBean.getErrorCode());
            }
            return Boxing.boxBoolean(z);
        } catch (Exception e) {
            f2b.g("SunshineRepository", "saveVitaminDIntakeRecord error: " + e.getMessage());
            return Boxing.boxBoolean(false);
        }
    }

    public final void j(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        this.ssoid = ssoid;
    }
}
