package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$AssessmentRecordData;
import com.heytap.health.protocol.cardiovascular.CardiovascularProto$UserBodyInfoV1;
import com.oplus.aiunit.vision.ko0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ko0;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ko0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/ko0$a;", "", "<init>", "()V", "", "Lcom/heytap/health/protocol/cardiovascular/CardiovascularProto$AssessmentRecordData;", "data", "", "deviceUniqueId", "", "d", "(Ljava/util/List;Ljava/lang/String;)Z", "Lcom/heytap/databaseengine/model/UserInfo;", "userInfo", "Lcom/oplus/aiunit/vision/udd;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "e", "(Ljava/util/List;Ljava/lang/String;Lcom/heytap/databaseengine/model/UserInfo;)Lcom/oplus/aiunit/vision/udd;", "pbData", "c", "(Ljava/lang/Object;)Ljava/lang/String;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ko0$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.ko0$a$a, reason: collision with other inner class name */
        public static final class C0539a<T, R> implements g98 {
            public final /* synthetic */ List<CardiovascularProto$AssessmentRecordData> i;
            public final /* synthetic */ String j;

            public C0539a(List<CardiovascularProto$AssessmentRecordData> list, String str) {
                this.i = list;
                this.j = str;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
            @Override // com.oplus.aiunit.vision.g98
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final udd<? extends CommonBackBean> apply(CommonBackBean commonBackBean) {
                UserInfo userInfo;
                Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
                if (commonBackBean.getObj() != null) {
                    Object obj = commonBackBean.getObj();
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.UserInfo>");
                    List list = (List) obj;
                    userInfo = !list.isEmpty() ? (UserInfo) list.get(0) : null;
                }
                f2b.c("Data-Sync", "getuserinfo succeed > " + commonBackBean);
                return ko0.INSTANCE.e(this.i, this.j, userInfo);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final String f(uv5 applyInfo) {
            Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
            UserDeviceInfo deviceInfo = applyInfo.getDeviceInfo();
            if (deviceInfo != null) {
                return deviceInfo.getName();
            }
            return null;
        }

        public final String c(Object pbData) {
            String strC = o1e.c(pbData);
            Intrinsics.checkNotNullExpressionValue(strC, "toJson(...)");
            return new Regex("_\":").replace(strC, "\":");
        }

        public final boolean d(@NotNull List<CardiovascularProto$AssessmentRecordData> data, @NotNull String deviceUniqueId) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(deviceUniqueId, "deviceUniqueId");
            u8m u8mVar = new u8m();
            SportHealthDataAPI.getInstance().getUserInfo(mz4.h()).N(new C0539a(data, deviceUniqueId)).subscribe(u8mVar);
            return u8mVar.a();
        }

        public final udd<CommonBackBean> e(List<CardiovascularProto$AssessmentRecordData> data, String deviceUniqueId, UserInfo userInfo) {
            String str = (String) ur5.d(deviceUniqueId).a(new Function1() { // from class: com.oplus.aiunit.vision.jo0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ko0.Companion.f((uv5) obj);
                }
            });
            ArrayList arrayList = new ArrayList();
            if (data.isEmpty()) {
                f2b.g("Data-Sync", "Assessment record data is null");
            } else {
                for (CardiovascularProto$AssessmentRecordData cardiovascularProto$AssessmentRecordData : data) {
                    f2b.b("saveAssessmentRecordDataInner() > pb data : time = " + z45.F(cardiovascularProto$AssessmentRecordData.getEndTime() * 1000) + ", data = " + cardiovascularProto$AssessmentRecordData);
                    AssessmentRecord assessmentRecord = new AssessmentRecord();
                    assessmentRecord.setSsoid(mz4.h());
                    assessmentRecord.setDeviceUniqueId(deviceUniqueId);
                    assessmentRecord.setStartTimestamp(((long) cardiovascularProto$AssessmentRecordData.getStartTime()) * 1000);
                    assessmentRecord.setEndTimestamp(((long) cardiovascularProto$AssessmentRecordData.getEndTime()) * 1000);
                    assessmentRecord.setHeartRate(Integer.valueOf(cardiovascularProto$AssessmentRecordData.getHeartRate()));
                    assessmentRecord.setStress(Integer.valueOf(cardiovascularProto$AssessmentRecordData.getStress()));
                    assessmentRecord.setSpo2(Integer.valueOf(cardiovascularProto$AssessmentRecordData.getSpo2()));
                    String ecgId = cardiovascularProto$AssessmentRecordData.getEcgId();
                    if (ecgId == null || ecgId.length() == 0) {
                        assessmentRecord.setEcgId(String.valueOf(cardiovascularProto$AssessmentRecordData.getStartTime()));
                    } else {
                        assessmentRecord.setEcgId(cardiovascularProto$AssessmentRecordData.getEcgId());
                    }
                    assessmentRecord.setPwv(Float.valueOf(cardiovascularProto$AssessmentRecordData.getPwv()));
                    assessmentRecord.setPwvId(cardiovascularProto$AssessmentRecordData.getPwvId());
                    assessmentRecord.setEcgDiagnosisResults(Integer.valueOf(cardiovascularProto$AssessmentRecordData.getEcgDiagnosisResults()));
                    assessmentRecord.setDegreeVascularElasticity(Integer.valueOf(cardiovascularProto$AssessmentRecordData.getDegreeVascularElasticity()));
                    assessmentRecord.setValidMeasurementItems(cardiovascularProto$AssessmentRecordData.getValidMeasurementItems());
                    assessmentRecord.setTotalMeasurementItems(Integer.valueOf(cardiovascularProto$AssessmentRecordData.getTotalMeasurementItems()));
                    assessmentRecord.setFocusMeasurementItems(cardiovascularProto$AssessmentRecordData.getFocusMeasurementItems());
                    assessmentRecord.setVersion(Integer.valueOf(cardiovascularProto$AssessmentRecordData.getVersion()));
                    assessmentRecord.setExtra(cardiovascularProto$AssessmentRecordData.getExtra());
                    if (cardiovascularProto$AssessmentRecordData.hasWristTemperatureInfo()) {
                        assessmentRecord.setWristTemperatureInfo(c(cardiovascularProto$AssessmentRecordData.getWristTemperatureInfo()));
                    }
                    if (cardiovascularProto$AssessmentRecordData.hasSingleSleepInfo()) {
                        assessmentRecord.setSingleSleepInfo(c(cardiovascularProto$AssessmentRecordData.getSingleSleepInfo()));
                    }
                    if (cardiovascularProto$AssessmentRecordData.hasSingleOsaInfo()) {
                        assessmentRecord.setSingleOsaInfo(c(cardiovascularProto$AssessmentRecordData.getSingleOsaInfo()));
                    }
                    if (cardiovascularProto$AssessmentRecordData.hasSleepCrossAnalysis()) {
                        assessmentRecord.setSleepCrossAnalysis(c(cardiovascularProto$AssessmentRecordData.getSleepCrossAnalysis()));
                    }
                    if (cardiovascularProto$AssessmentRecordData.hasTempCrossAnalysis()) {
                        assessmentRecord.setTempCrossAnalysis(c(cardiovascularProto$AssessmentRecordData.getTempCrossAnalysis()));
                    }
                    if (cardiovascularProto$AssessmentRecordData.hasSnoreAnalysis()) {
                        assessmentRecord.setSnoreAnalysis(c(cardiovascularProto$AssessmentRecordData.getSnoreAnalysis()));
                    }
                    if (cardiovascularProto$AssessmentRecordData.hasScoreAnalysis()) {
                        assessmentRecord.setScoreAnalysis(c(cardiovascularProto$AssessmentRecordData.getScoreAnalysis()));
                    }
                    if (cardiovascularProto$AssessmentRecordData.hasCardioHistoryInfo()) {
                        assessmentRecord.setCardioHistoryInfo(c(cardiovascularProto$AssessmentRecordData.getCardioHistoryInfo()));
                    }
                    if (cardiovascularProto$AssessmentRecordData.hasVascularAge()) {
                        assessmentRecord.setVascularAgeInfo(c(cardiovascularProto$AssessmentRecordData.getVascularAge()));
                    }
                    if (cardiovascularProto$AssessmentRecordData.hasBloodPressureInfo()) {
                        assessmentRecord.setBloodPressureInfo(c(cardiovascularProto$AssessmentRecordData.getBloodPressureInfo()));
                    }
                    if (cardiovascularProto$AssessmentRecordData.hasBodyRecoveryInfo()) {
                        assessmentRecord.setBodyRecoveryInfo(c(cardiovascularProto$AssessmentRecordData.getBodyRecoveryInfo()));
                    }
                    if (cardiovascularProto$AssessmentRecordData.hasHrvInfo()) {
                        assessmentRecord.setHrvInfo(c(cardiovascularProto$AssessmentRecordData.getHrvInfo()));
                    }
                    if (cardiovascularProto$AssessmentRecordData.hasUserBodyInfo() && cardiovascularProto$AssessmentRecordData.getUserBodyInfo().getWeight() != 0.0f && cardiovascularProto$AssessmentRecordData.getUserBodyInfo().getHeight() != 0.0f) {
                        f2b.o("Data-Sync", "Assessment record use device userInfo, deviceName=" + (cardiovascularProto$AssessmentRecordData.getUserBodyInfo().getDeviceName() != null ? cardiovascularProto$AssessmentRecordData.getUserBodyInfo().getDeviceName() : ""));
                        if (str != null) {
                            CardiovascularProto$UserBodyInfoV1.Builder builder = cardiovascularProto$AssessmentRecordData.getUserBodyInfo().toBuilder();
                            builder.setDeviceName(str);
                            assessmentRecord.setUserBodyInfo(c(builder.build()));
                        } else {
                            assessmentRecord.setUserBodyInfo(c(cardiovascularProto$AssessmentRecordData.getUserBodyInfo()));
                        }
                    } else if (userInfo != null) {
                        CardiovascularProto$UserBodyInfoV1.Builder builder2 = cardiovascularProto$AssessmentRecordData.getUserBodyInfo().toBuilder();
                        f2b.c("Data-Sync", "Assessment record getUserInfo() sex=" + userInfo.getSex() + "; height=" + userInfo.getHeight() + "; weight=" + userInfo.getWeight());
                        int i = Intrinsics.areEqual("M", userInfo.getSex()) ? 1 : Intrinsics.areEqual(UserInfo.SEX_FEMALE, userInfo.getSex()) ? 2 : 0;
                        Intrinsics.checkNotNullExpressionValue(userInfo.getHeight(), "getHeight(...)");
                        Intrinsics.checkNotNullExpressionValue(userInfo.getWeight(), "getWeight(...)");
                        builder2.setSex(i);
                        builder2.setHeight(Integer.parseInt(r12) / 10.0f);
                        builder2.setWeight(Integer.parseInt(r13) / 1000.0f);
                        if (str != null) {
                            f2b.c("Data-Sync", "Assessment record deviceName=" + str);
                            builder2.setDeviceName(str);
                        }
                        String strC = c(builder2.buildPartial());
                        f2b.c("Data-Sync", "Assessment record userInfoPbData() = " + strC);
                        assessmentRecord.setUserBodyInfo(strC);
                    } else {
                        f2b.g("Data-Sync", "Assessment record getUserInfo() is null");
                    }
                    f2b.b("saveAssessmentRecordDataInner() > format result: time = " + z45.F(cardiovascularProto$AssessmentRecordData.getEndTime() * 1000) + ", assessmentRecord = " + assessmentRecord);
                    arrayList.add(assessmentRecord);
                }
            }
            DataInsertOption dataInsertOption = new DataInsertOption();
            dataInsertOption.setDataTable(1051);
            dataInsertOption.setDatas(arrayList);
            ocd<CommonBackBean> ocdVarInsertSportHealthData = c05.INSTANCE.b().insertSportHealthData(dataInsertOption);
            Intrinsics.checkNotNullExpressionValue(ocdVarInsertSportHealthData, "insertSportHealthData(...)");
            return ocdVarInsertSportHealthData;
        }

        public Companion() {
        }
    }
}
