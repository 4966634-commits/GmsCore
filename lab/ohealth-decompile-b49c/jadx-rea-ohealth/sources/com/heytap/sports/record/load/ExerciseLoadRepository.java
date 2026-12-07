package com.heytap.sports.record.load;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.exerciseload.ExerciseIntensity;
import com.heytap.databaseengine.model.exerciseload.ExerciseLoad;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.z45;
import java.util.ArrayList;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\t\u0010\nJ0\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/sports/record/load/ExerciseLoadRepository;", "", "<init>", "()V", "", "startTime", "endTime", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "d", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DataCollection.COUNT, "Lcom/heytap/databaseengine/model/exerciseload/ExerciseLoad;", "b", "(JJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deviceUniqueId", "Lcom/heytap/databaseengine/model/exerciseload/ExerciseIntensity;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseLoadRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLoadRepository.kt\ncom/heytap/sports/record/load/ExerciseLoadRepository\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,99:1\n200#2:100\n808#3,11:101\n808#3,11:112\n808#3,11:123\n*S KotlinDebug\n*F\n+ 1 ExerciseLoadRepository.kt\ncom/heytap/sports/record/load/ExerciseLoadRepository\n*L\n40#1:100\n40#1:101,11\n67#1:112,11\n92#1:123,11\n*E\n"})
/* loaded from: classes7.dex */
public final class ExerciseLoadRepository {
    public static /* synthetic */ Object c(ExerciseLoadRepository exerciseLoadRepository, long j, long j2, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return exerciseLoadRepository.b(j, j2, i, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, long j2, @Nullable String str, @NotNull Continuation<? super List<ExerciseIntensity>> continuation) {
        ExerciseLoadRepository$queryExerciseIntensity$1 exerciseLoadRepository$queryExerciseIntensity$1;
        if (continuation instanceof ExerciseLoadRepository$queryExerciseIntensity$1) {
            exerciseLoadRepository$queryExerciseIntensity$1 = (ExerciseLoadRepository$queryExerciseIntensity$1) continuation;
            int i = exerciseLoadRepository$queryExerciseIntensity$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                exerciseLoadRepository$queryExerciseIntensity$1.label = i - Integer.MIN_VALUE;
            } else {
                exerciseLoadRepository$queryExerciseIntensity$1 = new ExerciseLoadRepository$queryExerciseIntensity$1(this, continuation);
            }
        }
        Object objC = exerciseLoadRepository$queryExerciseIntensity$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = exerciseLoadRepository$queryExerciseIntensity$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.o("ExerciseLoadRepository", "sportRecord:" + j + "-" + j2 + "-" + d7b.a(str));
            if (str == null) {
                return null;
            }
            DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
            dataReadOptionV2.setSsoid(bm.a().getSsoid());
            dataReadOptionV2.setDataTable(1079);
            dataReadOptionV2.setStartTime(j);
            dataReadOptionV2.setEndTime(j2);
            dataReadOptionV2.setDeviceUniqueId(str);
            dataReadOptionV2.setSortOrder(1);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            exerciseLoadRepository$queryExerciseIntensity$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            exerciseLoadRepository$queryExerciseIntensity$1.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
            exerciseLoadRepository$queryExerciseIntensity$1.J$0 = j;
            exerciseLoadRepository$queryExerciseIntensity$1.J$1 = j2;
            exerciseLoadRepository$queryExerciseIntensity$1.label = 1;
            objC = qeh.c(sportHealthData, exerciseLoadRepository$queryExerciseIntensity$1);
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
        Object obj = commonBackBean.getObj();
        List list = obj instanceof List ? (List) obj : null;
        f2b.o("ExerciseLoadRepository", "queryExerciseIntensity errCode:" + commonBackBean.getErrorCode() + " " + (list != null ? Boxing.boxInt(list.size()) : null));
        if (commonBackBean.getErrorCode() != 0 || list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof ExerciseIntensity) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, long j2, int i, @NotNull Continuation<? super List<ExerciseLoad>> continuation) {
        ExerciseLoadRepository$queryExerciseLoads$1 exerciseLoadRepository$queryExerciseLoads$1;
        if (continuation instanceof ExerciseLoadRepository$queryExerciseLoads$1) {
            exerciseLoadRepository$queryExerciseLoads$1 = (ExerciseLoadRepository$queryExerciseLoads$1) continuation;
            int i2 = exerciseLoadRepository$queryExerciseLoads$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                exerciseLoadRepository$queryExerciseLoads$1.label = i2 - Integer.MIN_VALUE;
            } else {
                exerciseLoadRepository$queryExerciseLoads$1 = new ExerciseLoadRepository$queryExerciseLoads$1(this, continuation);
            }
        }
        Object objC = exerciseLoadRepository$queryExerciseLoads$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = exerciseLoadRepository$queryExerciseLoads$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objC);
            DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
            dataReadOptionV2.setSsoid(bm.a().getSsoid());
            dataReadOptionV2.setDataTable(1078);
            dataReadOptionV2.setStartTime(j);
            dataReadOptionV2.setEndTime(j2);
            dataReadOptionV2.setGroupUnitType(4);
            dataReadOptionV2.setSortOrder(0);
            dataReadOptionV2.setCount(i);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            exerciseLoadRepository$queryExerciseLoads$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
            exerciseLoadRepository$queryExerciseLoads$1.J$0 = j;
            exerciseLoadRepository$queryExerciseLoads$1.J$1 = j2;
            exerciseLoadRepository$queryExerciseLoads$1.I$0 = i;
            exerciseLoadRepository$queryExerciseLoads$1.label = 1;
            objC = qeh.c(sportHealthData, exerciseLoadRepository$queryExerciseLoads$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = exerciseLoadRepository$queryExerciseLoads$1.J$1;
            j = exerciseLoadRepository$queryExerciseLoads$1.J$0;
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        Object obj = commonBackBean.getObj();
        List list = obj instanceof List ? (List) obj : null;
        String str = z45.u(j) + " - " + z45.u(j2);
        f2b.o("ExerciseLoadRepository", "queryExerciseLoads errCode(" + commonBackBean.getErrorCode() + ") " + str + " size(" + (list != null ? Boxing.boxInt(list.size()) : null) + ")");
        if (commonBackBean.getErrorCode() == 0 && list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof ExerciseLoad) {
                    arrayList.add(obj2);
                }
            }
            return arrayList;
        }
        return CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.ArrayList, java.util.Collection] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(long j, long j2, @NotNull Continuation<? super List<? extends TrackMetadataStat>> continuation) {
        ExerciseLoadRepository$querySportRecords$1 exerciseLoadRepository$querySportRecords$1;
        ?? arrayList;
        if (continuation instanceof ExerciseLoadRepository$querySportRecords$1) {
            exerciseLoadRepository$querySportRecords$1 = (ExerciseLoadRepository$querySportRecords$1) continuation;
            int i = exerciseLoadRepository$querySportRecords$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                exerciseLoadRepository$querySportRecords$1.label = i - Integer.MIN_VALUE;
            } else {
                exerciseLoadRepository$querySportRecords$1 = new ExerciseLoadRepository$querySportRecords$1(this, continuation);
            }
        }
        Object objC = exerciseLoadRepository$querySportRecords$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = exerciseLoadRepository$querySportRecords$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.o("ExerciseLoadRepository", "querySportRecords " + z45.u(j) + " " + z45.u(j2));
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setDataTable(1041);
            dataReadOption.setReadSportMode(-2);
            dataReadOption.setStartTime(j);
            dataReadOption.setEndTime(j2);
            dataReadOption.setSortOrder(1);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            exerciseLoadRepository$querySportRecords$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            exerciseLoadRepository$querySportRecords$1.J$0 = j;
            exerciseLoadRepository$querySportRecords$1.J$1 = j2;
            exerciseLoadRepository$querySportRecords$1.label = 1;
            objC = qeh.c(sportHealthData, exerciseLoadRepository$querySportRecords$1);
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
        f2b.o("ExerciseLoadRepository", "querySportRecords code(" + commonBackBean.getErrorCode() + ")");
        if (commonBackBean.getErrorCode() == 0) {
            Object obj = commonBackBean.getObj();
            if (!(obj instanceof List)) {
                obj = null;
            }
            List list = (List) obj;
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof TrackMetadataStat) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = 0;
            }
            f2b.o("ExerciseLoadRepository", "querySportRecords size(" + (arrayList != 0 ? Boxing.boxInt(arrayList.size()) : null) + ")");
            num = arrayList;
        }
        return num == null ? CollectionsKt.emptyList() : num;
    }
}
