package com.heytap.device.data.sporthealth;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.exerciseload.ExerciseLoad;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.workout.WorkoutProto$exercise_load_ratio;
import com.heytap.health.protocol.workout.WorkoutProto$sport_res;
import com.oplus.aiunit.vision.ExerciseLoadRatio;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.r5k;
import com.oplus.aiunit.vision.y9k;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/heytap/device/data/sporthealth/ExerciseLoadRatioSender;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", "j", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "todayStart", "", "e", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ssoid", "now", "", "f", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startTime", "endTime", "", "Lcom/heytap/databaseengine/model/exerciseload/ExerciseLoad;", "g", "(Ljava/lang/String;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", DBPhysicalMentalAchievement.LEVEL, "todayStartTimestamp", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;IJ)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseLoadRatioSender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLoadRatioSender.kt\ncom/heytap/device/data/sporthealth/ExerciseLoadRatioSender\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,219:1\n808#2,11:220\n*S KotlinDebug\n*F\n+ 1 ExerciseLoadRatioSender.kt\ncom/heytap/device/data/sporthealth/ExerciseLoadRatioSender\n*L\n174#1:220,11\n*E\n"})
/* loaded from: classes8.dex */
public final class ExerciseLoadRatioSender {

    @NotNull
    public static final ExerciseLoadRatioSender a = new ExerciseLoadRatioSender();

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/device/data/sporthealth/ExerciseLoadRatioSender$a", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements kp4 {
        public final /* synthetic */ long a;
        public final /* synthetic */ int b;

        public a(long j, int i) {
            this.a = j;
            this.b = i;
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                WorkoutProto$sport_res from = WorkoutProto$sport_res.parseFrom(response.getData());
                f2b.o("ExerciseLoadRatioSender", "sendExerciseLoadRatio success, resCode: " + from.getResCode());
                if (from.getResCode() == 100000) {
                    hnh.l().B("exercise_load_ratio_last_sent_level", nk8.g(new ExerciseLoadRatio(this.a, this.b)));
                }
            } catch (Exception e) {
                f2b.g("ExerciseLoadRatioSender", "sendExerciseLoadRatio parse response error: " + e);
            }
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.g("ExerciseLoadRatioSender", "sendExerciseLoadRatio error: " + throwable);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e2, code lost:
    
        if (r1 == r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(long j, Continuation<? super Integer> continuation) {
        ExerciseLoadRatioSender$computeCurrentLevel$1 exerciseLoadRatioSender$computeCurrentLevel$1;
        String str;
        long j2;
        long j3;
        if (continuation instanceof ExerciseLoadRatioSender$computeCurrentLevel$1) {
            exerciseLoadRatioSender$computeCurrentLevel$1 = (ExerciseLoadRatioSender$computeCurrentLevel$1) continuation;
            int i = exerciseLoadRatioSender$computeCurrentLevel$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                exerciseLoadRatioSender$computeCurrentLevel$1.label = i - Integer.MIN_VALUE;
            } else {
                exerciseLoadRatioSender$computeCurrentLevel$1 = new ExerciseLoadRatioSender$computeCurrentLevel$1(this, continuation);
            }
        }
        ExerciseLoadRatioSender$computeCurrentLevel$1 exerciseLoadRatioSender$computeCurrentLevel$12 = exerciseLoadRatioSender$computeCurrentLevel$1;
        Object objF = exerciseLoadRatioSender$computeCurrentLevel$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = exerciseLoadRatioSender$computeCurrentLevel$12.label;
        int i3 = 2;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            String ssoid = bm.a().getSsoid();
            if (ssoid == null || ssoid.length() == 0) {
                f2b.o("ExerciseLoadRatioSender", "computeCurrentLevel: ssoid is null");
                return Boxing.boxInt(0);
            }
            long jL = h55.l(j);
            exerciseLoadRatioSender$computeCurrentLevel$12.L$0 = ssoid;
            exerciseLoadRatioSender$computeCurrentLevel$12.J$0 = j;
            exerciseLoadRatioSender$computeCurrentLevel$12.J$1 = jL;
            exerciseLoadRatioSender$computeCurrentLevel$12.label = 1;
            Object objG = g(ssoid, j, jL, exerciseLoadRatioSender$computeCurrentLevel$12);
            if (objG != coroutine_suspended) {
                str = ssoid;
                objF = objG;
                j2 = jL;
                j3 = j;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objF);
            if (!((Boolean) objF).booleanValue()) {
                i3 = 1;
            }
            return Boxing.boxInt(i3);
        }
        j2 = exerciseLoadRatioSender$computeCurrentLevel$12.J$1;
        j3 = exerciseLoadRatioSender$computeCurrentLevel$12.J$0;
        str = (String) exerciseLoadRatioSender$computeCurrentLevel$12.L$0;
        ResultKt.throwOnFailure(objF);
        List list = (List) objF;
        if (list.isEmpty()) {
            f2b.o("ExerciseLoadRatioSender", "computeCurrentLevel: no today load data");
            return Boxing.boxInt(0);
        }
        ExerciseLoad exerciseLoad = (ExerciseLoad) CollectionsKt.last(list);
        if (exerciseLoad.getChronicTrainingLoad() == AudioStats.AUDIO_AMPLITUDE_NONE) {
            f2b.o("ExerciseLoadRatioSender", "computeCurrentLevel: CTL is 0");
            return Boxing.boxInt(0);
        }
        double acuteFatigueLoad = exerciseLoad.getAcuteFatigueLoad() / exerciseLoad.getChronicTrainingLoad();
        if (acuteFatigueLoad >= 0.8d) {
            i3 = acuteFatigueLoad < 1.0d ? 3 : acuteFatigueLoad < 1.3d ? 4 : acuteFatigueLoad < 1.5d ? 5 : 6;
            return Boxing.boxInt(i3);
        }
        exerciseLoadRatioSender$computeCurrentLevel$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
        exerciseLoadRatioSender$computeCurrentLevel$12.L$1 = SpillingKt.nullOutSpilledVariable(list);
        exerciseLoadRatioSender$computeCurrentLevel$12.L$2 = SpillingKt.nullOutSpilledVariable(exerciseLoad);
        exerciseLoadRatioSender$computeCurrentLevel$12.J$0 = j3;
        exerciseLoadRatioSender$computeCurrentLevel$12.J$1 = j2;
        exerciseLoadRatioSender$computeCurrentLevel$12.D$0 = acuteFatigueLoad;
        exerciseLoadRatioSender$computeCurrentLevel$12.label = 2;
        objF = f(str, j3, exerciseLoadRatioSender$computeCurrentLevel$12);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, long j, Continuation<? super Boolean> continuation) {
        ExerciseLoadRatioSender$hasRecentOvertraining$1 exerciseLoadRatioSender$hasRecentOvertraining$1;
        if (continuation instanceof ExerciseLoadRatioSender$hasRecentOvertraining$1) {
            exerciseLoadRatioSender$hasRecentOvertraining$1 = (ExerciseLoadRatioSender$hasRecentOvertraining$1) continuation;
            int i = exerciseLoadRatioSender$hasRecentOvertraining$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                exerciseLoadRatioSender$hasRecentOvertraining$1.label = i - Integer.MIN_VALUE;
            } else {
                exerciseLoadRatioSender$hasRecentOvertraining$1 = new ExerciseLoadRatioSender$hasRecentOvertraining$1(this, continuation);
            }
        }
        ExerciseLoadRatioSender$hasRecentOvertraining$1 exerciseLoadRatioSender$hasRecentOvertraining$12 = exerciseLoadRatioSender$hasRecentOvertraining$1;
        Object objG = exerciseLoadRatioSender$hasRecentOvertraining$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = exerciseLoadRatioSender$hasRecentOvertraining$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            long jR = h55.r(j - 1209600000);
            long jL = h55.l(j);
            exerciseLoadRatioSender$hasRecentOvertraining$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
            exerciseLoadRatioSender$hasRecentOvertraining$12.J$0 = j;
            exerciseLoadRatioSender$hasRecentOvertraining$12.J$1 = jR;
            exerciseLoadRatioSender$hasRecentOvertraining$12.J$2 = jL;
            exerciseLoadRatioSender$hasRecentOvertraining$12.label = 1;
            objG = g(str, jR, jL, exerciseLoadRatioSender$hasRecentOvertraining$12);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        for (ExerciseLoad exerciseLoad : (List) objG) {
            if (exerciseLoad.getChronicTrainingLoad() != AudioStats.AUDIO_AMPLITUDE_NONE && exerciseLoad.getAcuteFatigueLoad() / exerciseLoad.getChronicTrainingLoad() > 1.5d) {
                return Boxing.boxBoolean(true);
            }
        }
        return Boxing.boxBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, long j, long j2, Continuation<? super List<ExerciseLoad>> continuation) {
        ExerciseLoadRatioSender$queryExerciseLoads$1 exerciseLoadRatioSender$queryExerciseLoads$1;
        if (continuation instanceof ExerciseLoadRatioSender$queryExerciseLoads$1) {
            exerciseLoadRatioSender$queryExerciseLoads$1 = (ExerciseLoadRatioSender$queryExerciseLoads$1) continuation;
            int i = exerciseLoadRatioSender$queryExerciseLoads$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                exerciseLoadRatioSender$queryExerciseLoads$1.label = i - Integer.MIN_VALUE;
            } else {
                exerciseLoadRatioSender$queryExerciseLoads$1 = new ExerciseLoadRatioSender$queryExerciseLoads$1(this, continuation);
            }
        }
        Object objC = exerciseLoadRatioSender$queryExerciseLoads$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = exerciseLoadRatioSender$queryExerciseLoads$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
            dataReadOptionV2.setSsoid(str);
            dataReadOptionV2.setDataTable(1078);
            dataReadOptionV2.setStartTime(j);
            dataReadOptionV2.setEndTime(j2);
            dataReadOptionV2.setGroupUnitType(4);
            dataReadOptionV2.setSortOrder(0);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            exerciseLoadRatioSender$queryExerciseLoads$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            exerciseLoadRatioSender$queryExerciseLoads$1.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
            exerciseLoadRatioSender$queryExerciseLoads$1.J$0 = j;
            exerciseLoadRatioSender$queryExerciseLoads$1.J$1 = j2;
            exerciseLoadRatioSender$queryExerciseLoads$1.label = 1;
            objC = qeh.c(sportHealthData, exerciseLoadRatioSender$queryExerciseLoads$1);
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
        if (commonBackBean.getErrorCode() != 0) {
            f2b.g("ExerciseLoadRatioSender", "queryExerciseLoads error: " + commonBackBean.getErrorCode());
            return CollectionsKt.emptyList();
        }
        Object obj = commonBackBean.getObj();
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof ExerciseLoad) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public final void h(String mac, int level, long todayStartTimestamp) {
        nn4.m(lo4.devicePrimary.callApi, mac, new MessageEvent(4, 68, WorkoutProto$exercise_load_ratio.newBuilder().setTimestamp((int) (todayStartTimestamp / 1000)).setExerciseLoadRatio(level).build().toByteArray()), new a(todayStartTimestamp, level), null, 0L, 0, 56, null);
    }

    public final void i(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        if (y9k.a(mac).Y4()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("ELRatioSend")), null, null, new ExerciseLoadRatioSender$sendForRequest$1(mac, null), 3, null);
        } else {
            f2b.o("ExerciseLoadRatioSender", "sendForRequest: device not support");
        }
    }

    public final void j(@Nullable String mac) {
        if (mac == null) {
            f2b.o("ExerciseLoadRatioSender", "sendIfChanged: mac is null");
        } else if (y9k.a(mac).Y4()) {
            BuildersKt__Builders_commonKt.launch$default(r5k.j, null, null, new ExerciseLoadRatioSender$sendIfChanged$1(mac, null), 3, null);
        } else {
            f2b.o("ExerciseLoadRatioSender", "sendIfChanged: device not support");
        }
    }
}
