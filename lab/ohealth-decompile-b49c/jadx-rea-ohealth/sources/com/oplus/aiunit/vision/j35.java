package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device_data_sync.DeviceDataSyncResult;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.health.device_data_sync.data_sync.SleepCalibrationItem;
import com.heytap.health.device_data_sync.data_sync.SleepFixDataItem;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SportStatDataV2;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SportStatListToDevice;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SportStatToDeviceItem;
import com.oplus.aiunit.vision.j35;
import com.oplus.aiunit.vision.s4e;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0003J-\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u001f\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b$\u0010\u001eJ+\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00040%2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010(R$\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u00050)j\b\u0012\u0004\u0012\u00020\u0005`*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/oplus/aiunit/vision/j35;", "", "<init>", "()V", "", "Lcom/heytap/health/device_data_sync/DeviceDataSyncResult;", "results", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;)V", "Lcom/oplus/aiunit/vision/ok7;", "fetchResult", "k", "(Lcom/oplus/aiunit/vision/ok7;)V", "u", "t", "v", "", "startTime", "endTime", "Lcom/heytap/health/protocol/fitness/FitnessProtoV2$SportStatDataV2;", "deviceData", "r", "(IILjava/util/List;)V", TtmlNode.TAG_P, "Lcom/heytap/databaseengine/model/SleepDataStat;", "sleepDataStat", "Lorg/json/JSONObject;", "jsonObject", "n", "(Lcom/heytap/databaseengine/model/SleepDataStat;Lorg/json/JSONObject;)V", "", "oldMetadata", "newMetadata", "w", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/databaseengine/model/SportDataStat;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(II)Lcom/oplus/aiunit/vision/ocd;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mPendingResults", "Landroid/os/Handler;", "c", "Landroid/os/Handler;", "mBroadCastHandler", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataSyncRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSyncRepository.kt\ncom/heytap/device/data/DataSyncRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,502:1\n1563#2:503\n1634#2,3:504\n1563#2:507\n1634#2,3:508\n*S KotlinDebug\n*F\n+ 1 DataSyncRepository.kt\ncom/heytap/device/data/DataSyncRepository\n*L\n126#1:503\n126#1:504,3\n143#1:507\n143#1:508,3\n*E\n"})
/* loaded from: classes8.dex */
public final class j35 {

    @NotNull
    public static final j35 a = new j35();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ArrayList<DeviceDataSyncResult> mPendingResults = new ArrayList<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Handler mBroadCastHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.oplus.aiunit.vision.f35
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return j35.j(message);
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SportDataStat> apply(CommonBackBean result) {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.o("Data-Sync", "DB read resultCode = " + result.getErrorCode());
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
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<SportDataStat> apply(Throwable th) {
            f2b.o("Data-Sync", " read Sport stat data in DB failed " + th);
            return new ArrayList();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/j35$c", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends yv0<CommonBackBean> {
        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            f2b.o("Data-Sync", "resendCalibrationToDevice : errorCode = " + (result != null ? Integer.valueOf(result.getErrorCode()) : null));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/j35$d", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends yv0<CommonBackBean> {
        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            f2b.c("Data-Sync", "sportTrackStat : errorCode = " + (result != null ? Integer.valueOf(result.getErrorCode()) : null));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDataSyncRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSyncRepository.kt\ncom/heytap/device/data/DataSyncRepository$sendDailyActivityStateDataToDevice$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,502:1\n1869#2:503\n1869#2,2:504\n1870#2:506\n*S KotlinDebug\n*F\n+ 1 DataSyncRepository.kt\ncom/heytap/device/data/DataSyncRepository$sendDailyActivityStateDataToDevice$1$1\n*L\n426#1:503\n428#1:504,2\n426#1:506\n*E\n"})
    public static final class e<T> implements a04 {
        public final /* synthetic */ FitnessProtoV2$SportStatListToDevice.Builder i;
        public final /* synthetic */ List<FitnessProtoV2$SportStatDataV2> j;

        @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/j35$e$a", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

        public e(FitnessProtoV2$SportStatListToDevice.Builder builder, List<FitnessProtoV2$SportStatDataV2> list) {
            this.i = builder;
            this.j = list;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<? extends SportDataStat> phoneListData) {
            Iterator<T> it;
            List<FitnessProtoV2$SportStatDataV2> list;
            SportDataStat sportDataStat;
            long j;
            Intrinsics.checkNotNullParameter(phoneListData, "phoneListData");
            List<FitnessProtoV2$SportStatDataV2> list2 = this.j;
            FitnessProtoV2$SportStatListToDevice.Builder builder = this.i;
            Iterator<T> it2 = phoneListData.iterator();
            while (it2.hasNext()) {
                SportDataStat sportDataStat2 = (SportDataStat) it2.next();
                long jA = h55.a(sportDataStat2.getDate());
                for (FitnessProtoV2$SportStatDataV2 fitnessProtoV2$SportStatDataV2 : list2) {
                    long timestamp = fitnessProtoV2$SportStatDataV2.getTimestamp() * 1000;
                    if (op9.b(jA, timestamp)) {
                        boolean z = sportDataStat2.getTotalSteps() != fitnessProtoV2$SportStatDataV2.getTotalStep();
                        boolean z2 = sportDataStat2.getTotalCalories() != ((long) fitnessProtoV2$SportStatDataV2.getTotalCalorie()) * 1000;
                        String strA = yfn.a(jA);
                        int totalSteps = sportDataStat2.getTotalSteps();
                        int totalStep = fitnessProtoV2$SportStatDataV2.getTotalStep();
                        it = it2;
                        list = list2;
                        long totalCalories = sportDataStat2.getTotalCalories();
                        j = jA;
                        long totalCalorie = fitnessProtoV2$SportStatDataV2.getTotalCalorie() * 1000;
                        StringBuilder sb = new StringBuilder();
                        sportDataStat = sportDataStat2;
                        sb.append("phoneDataTime = ");
                        sb.append(strA);
                        sb.append(" phone step = ");
                        sb.append(totalSteps);
                        sb.append(" device step = ");
                        sb.append(totalStep);
                        sb.append(" phone calorie = ");
                        sb.append(totalCalories);
                        sb.append(" device calorie = ");
                        sb.append(totalCalorie);
                        f2b.c("Data-Sync", sb.toString());
                        if (z || z2) {
                            f2b.o("Data-Sync", "add activity state data to send device phoneDataTime = " + yfn.a(j) + " deviceDataTime = " + yfn.a(timestamp));
                            FitnessProtoV2$SportStatToDeviceItem.Builder builderNewBuilder = FitnessProtoV2$SportStatToDeviceItem.newBuilder();
                            long j2 = (long) 1000;
                            builderNewBuilder.setTimestamp((int) (h55.a(sportDataStat.getDate()) / j2));
                            builderNewBuilder.setTotalCalorie((int) (sportDataStat.getTotalCalories() / j2));
                            builderNewBuilder.setTotalStep(sportDataStat.getTotalSteps());
                            builder.addData(builderNewBuilder.build());
                        }
                    } else {
                        it = it2;
                        list = list2;
                        sportDataStat = sportDataStat2;
                        j = jA;
                    }
                    it2 = it;
                    list2 = list;
                    jA = j;
                    sportDataStat2 = sportDataStat;
                }
            }
            if (this.i.getDataList().size() == 0) {
                f2b.o("Data-Sync", "sport stat data size is 0 unnecessary to send device");
                return;
            }
            MessageEvent messageEvent = new MessageEvent(5, 219, this.i.build().toByteArray());
            f2b.o("Data-Sync", "start send sport stat data to device size is " + this.i.getDataList().size());
            String currentConnectId = lo4.managerApi.getCurrentConnectId();
            if (currentConnectId != null) {
                nn4.m(lo4.devicePrimary.callApi, currentConnectId, messageEvent, new a(), null, 0L, 0, 56, null);
            } else {
                f2b.o("Data-Sync", "send sport stat data fail device disconnect");
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T> implements a04 {
        public static final f<T> i = new f<>();

        public static final void c(int i2) {
            if (i2 != 100000) {
                f2b.o("Data-Sync", "sendOsaLevelToDevice send osa level result from device: false");
                return;
            }
            f2b.o("Data-Sync", "sendOsaLevelToDevice send osa level to device result: " + i2);
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean commonBackBean) {
            if (commonBackBean == null || commonBackBean.getObj() == null) {
                f2b.o("Data-Sync", "fetchLastDataTime result data is null");
                return;
            }
            f2b.c("Data-Sync", "fetchLastDataTime result:" + commonBackBean.getObj());
            v2b.e("Data-Sync", "fetchLastDataTime result:" + commonBackBean.getObj());
            Object obj = commonBackBean.getObj();
            List list = obj instanceof List ? (List) obj : null;
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            OsaResultBean osaResultBean = (OsaResultBean) list.get(0);
            ((IDataSyncService) u1.c().g(IDataSyncService.class)).J0(osaResultBean.getOsaLevel(), (int) (h55.a(osaResultBean.getDate()) / 1000), new ci3() { // from class: com.oplus.aiunit.vision.k35
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj2) {
                    j35.f.c(((Integer) obj2).intValue());
                }
            });
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T> implements a04 {
        public static final g<T> i = new g<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.g("Data-Sync", "fetchLastDataTime error:" + throwable.getMessage());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h<T> implements a04 {
        public static final h<T> i = new h<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean commonBackBean) {
            if (commonBackBean == null || commonBackBean.getObj() == null) {
                f2b.o("Data-Sync", "fetchLastDataTime result data is null");
                return;
            }
            f2b.c("Data-Sync", "fetchLastDataTime result:" + commonBackBean.getObj());
            v2b.e("Data-Sync", "fetchLastDataTime result:" + commonBackBean.getObj());
            Object obj = commonBackBean.getObj();
            List list = obj instanceof List ? (List) obj : null;
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            SleepDataStat sleepDataStat = (SleepDataStat) list.get(0);
            if (TextUtils.isEmpty(sleepDataStat.getMetadata())) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(sleepDataStat.getMetadata());
                if (y9k.a(jz0.n().q()).p0()) {
                    j35.a.n(sleepDataStat, jSONObject);
                } else if (y9k.a(jz0.n().q()).G4()) {
                    j35.a.l(sleepDataStat, jSONObject);
                }
            } catch (JSONException e) {
                f2b.h("Data-Sync", "exception: ", e);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T> implements a04 {
        public static final i<T> i = new i<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.g("Data-Sync", "fetchLastDataTime error:" + throwable.getMessage());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j<T> implements a04 {
        public static final j<T> i = new j<>();

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(int i2) {
            if (i2 != 100000) {
                f2b.o("Data-Sync", "sendSleepScoreToDevice send sleep score result from device: false");
                return;
            }
            f2b.o("Data-Sync", "sendSleepScoreToDevice send sleep score to device result: " + i2);
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean commonBackBean) {
            if (commonBackBean == null || commonBackBean.getObj() == null) {
                f2b.o("Data-Sync", "fetchLastDataTime result data is null");
                return;
            }
            Object obj = commonBackBean.getObj();
            List list = obj instanceof List ? (List) obj : null;
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                f2b.o("Data-Sync", "fetchLastDataTime data is null 0r empty!");
                return;
            }
            SleepDataStat sleepDataStat = (SleepDataStat) list.get(0);
            f2b.c("Data-Sync", "score:" + sleepDataStat.getSleepScore() + ", check score:" + sleepDataStat.getCheckedSleepScore());
            v2b.e("Data-Sync", "score:" + sleepDataStat.getSleepScore() + ", check score:" + sleepDataStat.getCheckedSleepScore());
            Integer checkedSleepScore = sleepDataStat.getCheckedSleepScore();
            if (checkedSleepScore == null) {
                checkedSleepScore = sleepDataStat.getSleepScore();
            }
            if (checkedSleepScore == null) {
                f2b.o("Data-Sync", "score is null!");
            } else {
                ((IDataSyncService) u1.c().g(IDataSyncService.class)).B1(checkedSleepScore.intValue(), (int) (h55.a(sleepDataStat.getDate()) / 1000), new ci3() { // from class: com.oplus.aiunit.vision.l35
                    @Override // com.oplus.aiunit.vision.ci3
                    public final void onResult(Object obj2) {
                        j35.j.c(((Integer) obj2).intValue());
                    }
                });
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class k<T> implements a04 {
        public static final k<T> i = new k<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            f2b.g("Data-Sync", "fetchLastDataTime error:" + throwable.getMessage());
        }
    }

    @JvmStatic
    public static final void h(@NotNull List<? extends DeviceDataSyncResult> results) {
        Intrinsics.checkNotNullParameter(results, "results");
        if (results.isEmpty()) {
            return;
        }
        ArrayList<DeviceDataSyncResult> arrayList = mPendingResults;
        synchronized (arrayList) {
            arrayList.addAll(results);
        }
        Handler handler = mBroadCastHandler;
        handler.removeMessages(1001);
        handler.sendEmptyMessageDelayed(1001, 1000L);
        List<? extends DeviceDataSyncResult> list = results;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((DeviceDataSyncResult) it.next()).getDataType()));
        }
        f2b.c("Data-Sync", "Added sync results to pending, dataTypes=" + arrayList2);
    }

    public static final boolean j(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what != 1001) {
            return false;
        }
        a.p();
        return true;
    }

    @JvmStatic
    public static final void k(@NotNull ok7 fetchResult) {
        Intrinsics.checkNotNullParameter(fetchResult, "fetchResult");
        int i2 = fetchResult.b;
        if (i2 == 1) {
            DeviceDataSyncResult deviceDataSyncResult = new DeviceDataSyncResult();
            deviceDataSyncResult.setDataType(fetchResult.a.a);
            deviceDataSyncResult.setResultCode(1);
            deviceDataSyncResult.setNewDataStartTime(fetchResult.b());
            deviceDataSyncResult.setNewDataEndTime(fetchResult.a());
            h(CollectionsKt.listOf(deviceDataSyncResult));
            return;
        }
        f2b.o("Data-Sync", "onFetchResult, dataTye:" + fetchResult.a.a + ", code:" + i2 + ", start:" + fetchResult.b() + ", end:" + fetchResult.a());
    }

    public static final void m(JSONObject jSONObject, List list, String str, SleepDataStat sleepDataStat, int i2) throws JSONException {
        if (i2 != 100000 && i2 != 0) {
            f2b.o("Data-Sync", "send sleep calibration result from device: false");
            return;
        }
        try {
            f2b.o("Data-Sync", "resendCalibrationToDevice send sleep calibration data to device result: " + i2);
            if (i2 == 100000) {
                jSONObject.put(SleepDataStat.SLEEP_CALIBRATION_RESULT_SENT, "1_" + nk8.g(list));
                Intrinsics.checkNotNull(str);
                String strSubstring = str.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                SleepDataStat sleepDataStat2 = (SleepDataStat) nk8.a(strSubstring, SleepDataStat.class);
                sleepDataStat.setFallAsleep(sleepDataStat2.getFallAsleep());
                sleepDataStat.setSleepOut(sleepDataStat2.getSleepOut());
                sleepDataStat.setTotalSleepTime(sleepDataStat2.getTotalSleepTime());
                sleepDataStat.setTotalDeepSleepTime(sleepDataStat2.getTotalDeepSleepTime());
                sleepDataStat.setTotalLightlySleepTime(sleepDataStat2.getTotalLightlySleepTime());
                sleepDataStat.setTotalRemTime(sleepDataStat2.getTotalRemTime());
                sleepDataStat.setTotalWakeUpTime(sleepDataStat2.getTotalWakeUpTime());
            } else {
                jSONObject.put(SleepDataStat.SLEEP_CALIBRATION_RESULT_SENT, "0_" + nk8.g(list));
            }
            sleepDataStat.setSyncStatus(0);
            jSONObject.put(SleepDataStat.RESULT_NEED_SEND_TO_DEVICE, "0_");
            j35 j35Var = a;
            String metadata = sleepDataStat.getMetadata();
            Intrinsics.checkNotNullExpressionValue(metadata, "getMetadata(...)");
            sleepDataStat.setMetadata(j35Var.w(metadata, jSONObject.toString()));
            f2b.c("Data-Sync", "calibration sleep data result update: " + sleepDataStat.getMetadata());
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1011);
            dataInsertOption.setDatas(CollectionsKt.listOf(sleepDataStat));
            SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new c());
        } catch (JSONException e2) {
            f2b.g("Data-Sync", "sleepCalibrationResult device used check data JSONException e: " + e2.getMessage());
        }
    }

    public static final void o(String str, List list, SleepDataStat sleepDataStat, JSONObject jSONObject, int i2) throws JSONException {
        if (i2 == -1) {
            f2b.o("Data-Sync", "send sleep result from device: false");
            return;
        }
        Intrinsics.checkNotNull(str);
        String strSubstring = str.substring(2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        SleepDataStat sleepDataStat2 = (SleepDataStat) nk8.a(strSubstring, SleepDataStat.class);
        if (((int) (Math.pow(2.0d, list.size()) - 1)) == i2 && sleepDataStat2 != null) {
            sleepDataStat.setFallAsleep(sleepDataStat2.getFallAsleep());
            sleepDataStat.setSleepOut(sleepDataStat2.getSleepOut());
            sleepDataStat.setTotalSleepTime(sleepDataStat2.getTotalSleepTime());
            sleepDataStat.setTotalDeepSleepTime(sleepDataStat2.getTotalDeepSleepTime());
            sleepDataStat.setTotalLightlySleepTime(sleepDataStat2.getTotalLightlySleepTime());
            sleepDataStat.setTotalRemTime(sleepDataStat2.getTotalRemTime());
            sleepDataStat.setTotalWakeUpTime(sleepDataStat2.getTotalWakeUpTime());
        }
        try {
            f2b.o("Data-Sync", "send sleep fix data to device result: " + i2);
            jSONObject.put(SleepDataStat.SLEEP_CHECK_RESULT_DEVICE_USED, i2);
            jSONObject.put(SleepDataStat.SLEEP_CHECK_RESULT_SENT, "1_" + nk8.g(list));
            jSONObject.put(SleepDataStat.RESULT_NEED_SEND_TO_DEVICE, "0_");
            j35 j35Var = a;
            String metadata = sleepDataStat.getMetadata();
            Intrinsics.checkNotNullExpressionValue(metadata, "getMetadata(...)");
            sleepDataStat.setMetadata(j35Var.w(metadata, jSONObject.toString()));
            f2b.c("Data-Sync", "check sleep data result update: " + sleepDataStat.getMetadata());
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1011);
            dataInsertOption.setDatas(CollectionsKt.listOf(sleepDataStat));
            SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new d());
        } catch (JSONException e2) {
            f2b.g("Data-Sync", "sleepCheckResult device used check data JSONException e: " + e2.getMessage());
        }
    }

    public static final String q(ArrayList arrayList, int i2) {
        return ((DeviceDataSyncResult) arrayList.get(i2)).toString();
    }

    public static final void s(int i2, int i3, List list) {
        a.i(i2, i3).D0(pz8.a()).d(new e(FitnessProtoV2$SportStatListToDevice.newBuilder(), list));
    }

    public final ocd<List<SportDataStat>> i(int startTime, int endTime) {
        long j2 = startTime * 1000;
        long j3 = endTime * 1000;
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(j2);
        dataReadOption.setEndTime(j3);
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setAggregateType(108);
        dataReadOption.setDataTable(1002);
        dataReadOption.setGroupUnitType(4);
        f2b.o("Data-Sync", "start =" + yfn.a(j2) + " end = " + yfn.a(j3));
        ocd<List<SportDataStat>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(a.i).n0(b.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    public final void l(final SleepDataStat sleepDataStat, final JSONObject jsonObject) throws JSONException {
        if (!jsonObject.has(SleepDataStat.SLEEP_CALIBRATION_RESULT_SENT) || !jsonObject.has(SleepDataStat.RESULT_NEED_SEND_TO_DEVICE)) {
            f2b.v("Data-Sync", "have not sleep calibration result");
            return;
        }
        final String string = jsonObject.getString(SleepDataStat.RESULT_NEED_SEND_TO_DEVICE);
        String string2 = jsonObject.getString(SleepDataStat.SLEEP_CALIBRATION_RESULT_SENT);
        if (TextUtils.isEmpty(string2) || string2.length() <= 2 || TextUtils.isEmpty(string) || string.length() <= 2 || !Intrinsics.areEqual("1", String.valueOf(string.charAt(0)))) {
            f2b.v("Data-Sync", "sleep calibration result has send, or is empty");
            return;
        }
        Intrinsics.checkNotNull(string2);
        String strSubstring = string2.substring(2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        final List<SleepCalibrationItem> listD = nk8.d(strSubstring, SleepCalibrationItem.class);
        if (l80.b(listD)) {
            f2b.v("Data-Sync", "sleep calibration items is null");
        } else {
            ((IDataSyncService) u1.c().g(IDataSyncService.class)).K2(listD, new ci3() { // from class: com.oplus.aiunit.vision.i35
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) throws JSONException {
                    j35.m(jsonObject, listD, string, sleepDataStat, ((Integer) obj).intValue());
                }
            });
        }
    }

    public final void n(final SleepDataStat sleepDataStat, final JSONObject jsonObject) throws JSONException {
        if (jsonObject.has(SleepDataStat.SLEEP_CHECK_RESULT_SENT) && jsonObject.has(SleepDataStat.RESULT_NEED_SEND_TO_DEVICE)) {
            final String string = jsonObject.getString(SleepDataStat.RESULT_NEED_SEND_TO_DEVICE);
            String string2 = jsonObject.getString(SleepDataStat.SLEEP_CHECK_RESULT_SENT);
            if (TextUtils.isEmpty(string2) || string2.length() <= 2 || TextUtils.isEmpty(string) || string.length() <= 2 || !Intrinsics.areEqual("1", String.valueOf(string.charAt(0)))) {
                return;
            }
            Intrinsics.checkNotNull(string2);
            String strSubstring = string2.substring(2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            final List<SleepFixDataItem> listD = nk8.d(strSubstring, SleepFixDataItem.class);
            if (l80.b(listD)) {
                return;
            }
            ((IDataSyncService) u1.c().g(IDataSyncService.class)).P1(listD, new ci3() { // from class: com.oplus.aiunit.vision.h35
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) throws JSONException {
                    j35.o(string, listD, sleepDataStat, jsonObject, ((Integer) obj).intValue());
                }
            });
        }
    }

    public final void p() {
        final ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        ArrayList<DeviceDataSyncResult> arrayList2 = mPendingResults;
        synchronized (arrayList2) {
            try {
                if (arrayList2.isEmpty()) {
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<DeviceDataSyncResult> it = arrayList2.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    DeviceDataSyncResult next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    DeviceDataSyncResult deviceDataSyncResult = next;
                    DeviceDataSyncResult deviceDataSyncResult2 = (DeviceDataSyncResult) linkedHashMap.get(Integer.valueOf(deviceDataSyncResult.getDataType()));
                    if (deviceDataSyncResult2 == null) {
                        linkedHashMap.put(Integer.valueOf(deviceDataSyncResult.getDataType()), deviceDataSyncResult);
                    } else {
                        if (deviceDataSyncResult.getResultCode() == 1) {
                            deviceDataSyncResult2.setResultCode(1);
                        }
                        if (deviceDataSyncResult.getNewDataStartTime() > 0 && (deviceDataSyncResult2.getNewDataStartTime() == 0 || deviceDataSyncResult.getNewDataStartTime() < deviceDataSyncResult2.getNewDataStartTime())) {
                            deviceDataSyncResult2.setNewDataStartTime(deviceDataSyncResult.getNewDataStartTime());
                        }
                        if (deviceDataSyncResult.getNewDataEndTime() > deviceDataSyncResult2.getNewDataEndTime()) {
                            deviceDataSyncResult2.setNewDataEndTime(deviceDataSyncResult.getNewDataEndTime());
                        }
                    }
                }
                arrayList.addAll(linkedHashMap.values());
                mPendingResults.clear();
                Unit unit = Unit.INSTANCE;
                if (arrayList.isEmpty()) {
                    return;
                }
                Context contextA = jf8.a();
                Intent intent = new Intent(DeviceDataSyncResult.ACTION_DEVICE_DATA_SYNC_RESULT);
                intent.putParcelableArrayListExtra(DeviceDataSyncResult.KEY_DEVICE_DATA_SYNC_RESULT, arrayList);
                intent.setPackage(contextA.getPackageName());
                contextA.sendBroadcast(intent);
                s4e.a("Data-Sync", "Sync result combined broadcast", arrayList.size(), 1, new s4e.a() { // from class: com.oplus.aiunit.vision.g35
                    @Override // com.oplus.aiunit.vision.s4e.a
                    public final String a(int i2) {
                        return j35.q(arrayList, i2);
                    }
                });
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<T> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(Integer.valueOf(((DeviceDataSyncResult) it2.next()).getDataType()));
                }
                f2b.c("Data-Sync", "Combined sync result broadcast sent, dataTypes=" + arrayList3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public final void r(final int startTime, final int endTime, @NotNull final List<FitnessProtoV2$SportStatDataV2> deviceData) {
        Intrinsics.checkNotNullParameter(deviceData, "deviceData");
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.e35
            @Override // java.lang.Runnable
            public final void run() {
                j35.s(startTime, endTime, deviceData);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public final void t() {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(h55.r(System.currentTimeMillis()));
        dataReadOption.setEndTime(h55.l(System.currentTimeMillis()));
        dataReadOption.setDataTable(AnalyticsListener.EVENT_VIDEO_CODEC_ERROR);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).b(f.i, g.i);
    }

    @SuppressLint({"CheckResult"})
    public final void u() {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(h55.r(System.currentTimeMillis()));
        dataReadOption.setEndTime(h55.l(System.currentTimeMillis()));
        dataReadOption.setDataTable(1011);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).b(h.i, i.i);
    }

    @SuppressLint({"CheckResult"})
    public final void v() {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime(h55.r(System.currentTimeMillis()));
        dataReadOption.setEndTime(h55.l(System.currentTimeMillis()));
        dataReadOption.setDataTable(1011);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).b(j.i, k.i);
    }

    public final String w(String oldMetadata, String newMetadata) throws JSONException {
        if (newMetadata != null && newMetadata.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(newMetadata);
                JSONObject jSONObject2 = !TextUtils.isEmpty(oldMetadata) ? new JSONObject(oldMetadata) : new JSONObject();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.getString(next));
                }
                String string = jSONObject2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            } catch (JSONException e2) {
                f2b.g("Data-Sync", "update metadata JSONException e = " + e2.getMessage());
            } catch (Exception e3) {
                f2b.g("Data-Sync", "update metadata e = " + e3.getMessage());
            }
        }
        return oldMetadata;
    }
}
