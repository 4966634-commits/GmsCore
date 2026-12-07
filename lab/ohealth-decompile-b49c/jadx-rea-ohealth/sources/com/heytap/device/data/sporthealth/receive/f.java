package com.heytap.device.data.sporthealth.receive;

import android.annotation.SuppressLint;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.fitness.FitnessProto$SportStatData;
import com.heytap.health.protocol.fitness.FitnessProto$SportStatList;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ds;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.v2b;
import com.oplus.aiunit.vision.yfn;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00040\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/f;", "Lcom/heytap/device/data/sporthealth/receive/o;", "<init>", "()V", "", "Lcom/heytap/device/data/sporthealth/receive/o$a;", "U9", "()Ljava/util/List;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "e", "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengine/model/SportDataStat;", "c", "()Lcom/oplus/aiunit/vision/ocd;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class f implements o {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "DailyActivityStatistics";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SportDataStat> apply(CommonBackBean result) {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.o(f.this.TAG, "DB read resultCode = " + result.getErrorCode());
            if (result.getErrorCode() != 0) {
                return new ArrayList();
            }
            Object obj = result.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.SportDataStat>");
            return (List) obj;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SportDataStat> apply(Throwable th) {
            f2b.o(f.this.TAG, " read Sport stat data in DB failed " + th);
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDailyActivityStatisticsProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DailyActivityStatisticsProcessor.kt\ncom/heytap/device/data/sporthealth/receive/DailyActivityStatisticsProcessor$sendFusionDataToDevice$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,162:1\n1869#2,2:163\n*S KotlinDebug\n*F\n+ 1 DailyActivityStatisticsProcessor.kt\ncom/heytap/device/data/sporthealth/receive/DailyActivityStatisticsProcessor$sendFusionDataToDevice$1\n*L\n84#1:163,2\n*E\n"})
    public static final class c<T> implements a04 {
        public final /* synthetic */ FitnessProto$SportStatList.Builder i;
        public final /* synthetic */ f j;
        public final /* synthetic */ String k;

        @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/device/data/sporthealth/receive/f$c$a", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements kp4 {
            @Override // com.oplus.aiunit.vision.kp4
            public void a(String mac, MessageEvent response) {
                Intrinsics.checkNotNullParameter(mac, "mac");
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // com.oplus.aiunit.vision.kp4
            public void b(DMCallException throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }
        }

        public c(FitnessProto$SportStatList.Builder builder, f fVar, String str) {
            this.i = builder;
            this.j = fVar;
            this.k = str;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<? extends SportDataStat> listData) {
            Intrinsics.checkNotNullParameter(listData, "listData");
            FitnessProto$SportStatList.Builder builder = this.i;
            for (SportDataStat sportDataStat : listData) {
                FitnessProto$SportStatData.Builder builderNewBuilder = FitnessProto$SportStatData.newBuilder();
                long j = 1000;
                builderNewBuilder.setTimestamp((int) (h55.a(sportDataStat.getDate()) / j));
                builderNewBuilder.setTotalCalorie((int) (sportDataStat.getTotalCalories() / j));
                builderNewBuilder.setTotalStep(sportDataStat.getTotalSteps());
                builderNewBuilder.setTotalDistance(sportDataStat.getTotalDistance());
                builderNewBuilder.setTotalFloor(sportDataStat.getTotalAltitudeOffset() / 30);
                builderNewBuilder.setTotalExercise(sportDataStat.getTotalWorkoutMinutes());
                builderNewBuilder.setActivityCount(sportDataStat.getTotalMoveAboutTimes());
                builderNewBuilder.setStaticCalorie((int) (sportDataStat.getTotalStaticCal() / j));
                builderNewBuilder.setSedentaryCount((int) sportDataStat.getSedentaryCounts());
                builderNewBuilder.setSedentaryTime((int) sportDataStat.getSedentaryTotalDuration());
                builder.addData(builderNewBuilder.build());
            }
            if (this.i.getDataList().size() == 0) {
                f2b.o(this.j.TAG, "sport stat data size is 0 unnecessary to send device");
                return;
            }
            MessageEvent messageEvent = new MessageEvent(5, 139, this.i.build().toByteArray());
            f2b.o(this.j.TAG, "send sport stat data to device size is " + this.i.getDataList().size());
            nn4.m(lo4.devicePrimary.callApi, this.k, messageEvent, new a(), null, 0L, 0, 56, null);
        }
    }

    public static final void d(FitnessProto$SportStatList fitnessProto$SportStatList, String str, f fVar) {
        if (fitnessProto$SportStatList.getDataList().size() > 0) {
            ds.Companion companion = ds.INSTANCE;
            List<FitnessProto$SportStatData> dataList = fitnessProto$SportStatList.getDataList();
            Intrinsics.checkNotNullExpressionValue(dataList, "getDataList(...)");
            companion.g(dataList, str);
        }
        fVar.e(str);
    }

    @Override // com.heytap.device.data.sporthealth.receive.o
    @NotNull
    public List<o.a> U9() {
        return CollectionsKt.listOf(o.a.a(5, 139));
    }

    public final ocd<List<SportDataStat>> c() {
        LocalDateTime localDateTimeAtStartOfDay = LocalDate.now().atStartOfDay();
        long epochMilli = localDateTimeAtStartOfDay.minusDays(7L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long epochMilli2 = localDateTimeAtStartOfDay.minusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(epochMilli);
        dataReadOption.setEndTime(epochMilli2);
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setAggregateType(108);
        dataReadOption.setDataTable(1002);
        dataReadOption.setGroupUnitType(4);
        f2b.o(this.TAG, "start =" + yfn.a(epochMilli) + " end = " + yfn.a(epochMilli2));
        ocd<List<SportDataStat>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new a()).n0(new b());
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @SuppressLint({"CheckResult"})
    public final void e(String mac) {
        c().D0(pz8.a()).d(new c(FitnessProto$SportStatList.newBuilder(), this, mac));
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull final String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        f2b.o(this.TAG, "OnMessageReceived sport stat data");
        try {
            final FitnessProto$SportStatList from = FitnessProto$SportStatList.parseFrom(event.getData());
            Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
            v2b.e(this.TAG, "Sport stat data=" + o1e.c(from));
            f2b.c(this.TAG, "Sport stat data=" + o1e.c(from));
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.nt4
                @Override // java.lang.Runnable
                public final void run() {
                    com.heytap.device.data.sporthealth.receive.f.d(from, mac, this);
                }
            });
        } catch (InvalidProtocolBufferException e) {
            f2b.g(this.TAG, "Parse Sport stat data prepare state msg fail=" + e);
        }
    }
}
