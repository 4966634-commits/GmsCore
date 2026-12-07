package com.heytap.device.data;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.lifecycle.LiveData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.device.data.DataSyncServiceImpl;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device.sportrecord.bean.SportRecordV2;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.health.device_data_sync.data_sync.SleepCalibrationItem;
import com.heytap.health.device_data_sync.data_sync.SleepFixDataItem;
import com.heytap.health.device_data_sync.data_sync.SportRecordFileImportResult;
import com.heytap.health.protocol.fitness.FitnessProto$IntRequest;
import com.heytap.health.protocol.fitness.FitnessProto$OsaResult;
import com.heytap.health.protocol.fitness.FitnessProto$SleepCalibrateData;
import com.heytap.health.protocol.fitness.FitnessProto$SleepCalibrateDataItem;
import com.heytap.health.protocol.fitness.FitnessProto$SleepFixData;
import com.heytap.health.protocol.fitness.FitnessProto$SleepFixItem;
import com.heytap.health.protocol.fitness.FitnessProto$SleepScore;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gz0;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jjc;
import com.oplus.aiunit.vision.jxp;
import com.oplus.aiunit.vision.lnk;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.os5;
import com.oplus.aiunit.vision.pz4;
import com.oplus.aiunit.vision.y9k;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.File;
import java.util.List;

@Route(path = "/wsport/sporthealth/DataSyncServiceImpl")
/* loaded from: classes8.dex */
public class DataSyncServiceImpl implements IDataSyncService {
    public static String i = "Data-Sync";

    public static class SyncAllProxy extends BroadcastReceiver {
        public static SyncAllProxy c = new SyncAllProxy();
        public final OLiveData<String> a = new OLiveData<>();
        public OLiveData<String> b;

        public SyncAllProxy() {
            orf.a(jf8.a(), this, new IntentFilter("com.heytap.device.ACTION_DATA_SYNC_STATE"), 4);
        }

        public static SyncAllProxy a() {
            return c;
        }

        public LiveData<String> b(int i) {
            os5.g(false, i);
            return this.a;
        }

        public LiveData<String> c(int i, int i2) {
            f2b.o(DataSyncServiceImpl.i, "Sync all by endTime=" + i);
            this.b = new OLiveData<>();
            os5.f(-1, i, false, i2);
            return this.b;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                String stringExtra = intent.getStringExtra("data_sync_state");
                this.a.postValue(stringExtra);
                f2b.o(DataSyncServiceImpl.i, "Sync all data state=" + stringExtra);
                if (this.b == null || "WS_SYNC_START".equals(stringExtra)) {
                    return;
                }
                if ("WS_SYNC_SUCCEED".equals(stringExtra) || "WS_SYNC_SUCCEED_NO_UPDATE".equals(stringExtra)) {
                    this.b.postValue("WS_FORCE_SYNC_SUCCEED");
                    f2b.o(DataSyncServiceImpl.i, "Post sync data by endTime result=WS_FORCE_SYNC_SUCCEED");
                } else {
                    this.b.postValue(stringExtra);
                    f2b.o(DataSyncServiceImpl.i, "Post sync data by endTime result=" + stringExtra);
                }
                this.b = null;
            } catch (Exception e) {
                f2b.g(DataSyncServiceImpl.i, "onReceive: get state error: " + e);
            }
        }
    }

    public static /* synthetic */ void R(ci3 ci3Var, jjc.a aVar) {
        int value = -1;
        if (aVar.e()) {
            try {
                value = FitnessProto$IntRequest.parseFrom(aVar.d().getData()).getValue();
                f2b.o(i, "sendOSALevelToDevice result code: " + value);
            } catch (InvalidProtocolBufferException e) {
                f2b.o(i, "Parse osa level response msg fail=" + e);
            }
        }
        if (ci3Var != null) {
            ci3Var.onResult(Integer.valueOf(value));
        }
    }

    public static /* synthetic */ void e4(ci3 ci3Var, jjc.a aVar) {
        int value = -1;
        if (aVar.e()) {
            try {
                value = FitnessProto$IntRequest.parseFrom(aVar.d().getData()).getValue();
                f2b.o(i, "sendSleepCalibrateDataToDevice result code: " + value);
            } catch (InvalidProtocolBufferException e) {
                f2b.o(i, "Parse sleep calibration response msg fail=" + e);
            }
        }
        if (ci3Var != null) {
            ci3Var.onResult(Integer.valueOf(value));
        }
    }

    public static /* synthetic */ void f4(ci3 ci3Var, jjc.a aVar) {
        int value = -1;
        if (aVar.e()) {
            try {
                value = FitnessProto$IntRequest.parseFrom(aVar.d().getData()).getValue();
                f2b.o(i, "sendSleepFixDataToDevice result code: " + value);
            } catch (InvalidProtocolBufferException e) {
                f2b.o(i, "Parse sleep fix response msg fail=" + e);
            }
        }
        if (ci3Var != null) {
            ci3Var.onResult(Integer.valueOf(value));
        }
    }

    public static SportRecordFileImportResult s4(SportRecordV2 sportRecordV2, String str) {
        return SportRecordFileImportResult.success(str, sportRecordV2.getSportType(), sportRecordV2.getTotalDistance(), sportRecordV2.getTotalTime(), sportRecordV2.getTotalCalories(), sportRecordV2.getAvgHeartRate(), sportRecordV2.getAvgSpeed());
    }

    @Override // com.heytap.health.device_data_sync.IDataSyncService
    public LiveData<String> A0(int i2, int i3) {
        return SyncAllProxy.a().c(i2, i3);
    }

    @Override // com.heytap.health.device_data_sync.IDataSyncService
    public void B1(int i2, int i3, final ci3<Integer> ci3Var) {
        if (l4()) {
            f2b.o(i, "sleepScore: " + i2 + ", timestamp:" + i3);
            gz0.s().M(new MessageEvent(5, 95, FitnessProto$SleepScore.newBuilder().setScore(i2).setStartTime(i3).build().toByteArray()), new jjc() { // from class: com.oplus.aiunit.vision.n35
                @Override // com.oplus.aiunit.vision.jjc
                public final void e(jjc.a aVar) {
                    this.i.n4(ci3Var, aVar);
                }
            });
            return;
        }
        f2b.o(i, "Device not support push sleep score, score=" + i2 + ", time:" + i3);
        if (ci3Var != null) {
            ci3Var.onResult(-1);
        }
    }

    @Override // com.heytap.health.device_data_sync.IDataSyncService
    public void J0(int i2, int i3, final ci3<Integer> ci3Var) {
        if (!k4()) {
            f2b.o(i, "Device not support push osa level, level=" + i2 + ", time:" + i3);
            if (ci3Var != null) {
                ci3Var.onResult(-1);
                return;
            }
            return;
        }
        f2b.o(i, "osaLevel: " + i2 + ", timestamp:" + i3);
        if (i2 < -2 || i2 > 3) {
            f2b.v(i, "osaLevel is out of range of the value can send to device!");
        } else {
            gz0.s().M(new MessageEvent(5, 69, FitnessProto$OsaResult.newBuilder().setOsaLevel(i2).setTime(i3).build().toByteArray()), new jjc() { // from class: com.oplus.aiunit.vision.m35
                @Override // com.oplus.aiunit.vision.jjc
                public final void e(jjc.a aVar) {
                    DataSyncServiceImpl.R(ci3Var, aVar);
                }
            });
        }
    }

    @Override // com.heytap.health.device_data_sync.IDataSyncService
    public void K2(List<SleepCalibrationItem> list, final ci3<Integer> ci3Var) {
        if (o4(ci3Var)) {
            return;
        }
        if (!i4()) {
            if (ci3Var != null) {
                ci3Var.onResult(-100000);
            }
            f2b.v(i, "device not support calibration sleep");
            return;
        }
        if (list == null || list.size() == 0) {
            if (ci3Var != null) {
                ci3Var.onResult(-1);
            }
            f2b.v(i, "calibration sleep data is null or empty");
            return;
        }
        FitnessProto$SleepCalibrateData.Builder builderNewBuilder = FitnessProto$SleepCalibrateData.newBuilder();
        for (SleepCalibrationItem sleepCalibrationItem : list) {
            builderNewBuilder.addData(FitnessProto$SleepCalibrateDataItem.newBuilder().setCalibrateType(sleepCalibrationItem.getCalibrateType()).setStartTimestamp(sleepCalibrationItem.getStartTimestamp()).setEndTimestamp(sleepCalibrationItem.getEndTimestamp()).setStatus(sleepCalibrationItem.getStatus()).build());
        }
        f2b.o(i, "send calibrate sleep to device, data:" + list);
        gz0.s().M(new MessageEvent(5, 104, builderNewBuilder.build().toByteArray()), new jjc() { // from class: com.oplus.aiunit.vision.p35
            @Override // com.oplus.aiunit.vision.jjc
            public final void e(jjc.a aVar) {
                DataSyncServiceImpl.e4(ci3Var, aVar);
            }
        });
    }

    @Override // com.heytap.health.device_data_sync.IDataSyncService
    public void P1(List<SleepFixDataItem> list, final ci3<Integer> ci3Var) {
        if (o4(ci3Var)) {
            return;
        }
        if (!j4()) {
            if (ci3Var != null) {
                ci3Var.onResult(-100000);
            }
            f2b.v(i, "device not support fix sleep");
            return;
        }
        if (list == null || list.size() == 0) {
            if (ci3Var != null) {
                ci3Var.onResult(-1);
            }
            f2b.v(i, "fix sleep data is null or empty");
        } else {
            if (!list.get(0).getDeviceUniqueId().equals(gz0.s().v())) {
                f2b.o(i, "check data not belongs to current device");
                if (ci3Var != null) {
                    ci3Var.onResult(-1);
                    return;
                }
                return;
            }
            FitnessProto$SleepFixData.Builder builderNewBuilder = FitnessProto$SleepFixData.newBuilder();
            for (SleepFixDataItem sleepFixDataItem : list) {
                builderNewBuilder.addData(FitnessProto$SleepFixItem.newBuilder().setSleepInTime(sleepFixDataItem.getSleepInTime()).setSleepOutTime(sleepFixDataItem.getSleepOutTime()).setSleepCost(sleepFixDataItem.getSleepCost()).setLastSleepDataTime(sleepFixDataItem.getLastSleepTime()).build());
            }
            f2b.o(i, "check data send... to device");
            gz0.s().M(new MessageEvent(5, 70, builderNewBuilder.build().toByteArray()), new jjc() { // from class: com.oplus.aiunit.vision.q35
                @Override // com.oplus.aiunit.vision.jjc
                public final void e(jjc.a aVar) {
                    DataSyncServiceImpl.f4(ci3Var, aVar);
                }
            });
        }
    }

    @Override // com.heytap.health.device_data_sync.IDataSyncService
    public void b0(int i2, int... iArr) {
        if (iArr == null) {
            return;
        }
        os5.h(i2, iArr);
    }

    @Override // com.heytap.health.device_data_sync.IDataSyncService
    public int d(String str) {
        return jxp.b(str);
    }

    @Override // com.heytap.health.device_data_sync.IDataSyncService
    public void d1(final String str, final String str2, final ci3<SportRecordFileImportResult> ci3Var) {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.o35
            @Override // java.lang.Runnable
            public final void run() {
                this.i.m4(str, str2, ci3Var);
            }
        });
    }

    @Override // com.heytap.health.device_data_sync.IDataSyncService
    public LiveData<String> e3(int i2) {
        return SyncAllProxy.a().b(i2);
    }

    @Override // com.heytap.health.device_data_sync.IDataSyncService
    public void h3(int i2) {
        b0(i2, 1, 7, 34);
    }

    public final SportRecordFileImportResult h4(String str, String str2) {
        if (str == null || str.length() == 0 || !new File(str).isFile()) {
            return SportRecordFileImportResult.failure(1001, "invalid file");
        }
        SportRecordV2 sportRecordV2L = lnk.l(str);
        if (sportRecordV2L == null || sportRecordV2L.getStartTime() <= 0 || sportRecordV2L.getEndTime() <= 0) {
            return SportRecordFileImportResult.failure(1002, "parse empty");
        }
        String strP4 = p4(sportRecordV2L, str2);
        if (strP4.length() > 0) {
            return s4(sportRecordV2L, strP4);
        }
        if (str2 == null) {
            str2 = "";
        }
        if (!pz4.b(sportRecordV2L, str2)) {
            return SportRecordFileImportResult.failure(1003, "save failed");
        }
        String strP42 = p4(sportRecordV2L, str2);
        return strP42.length() == 0 ? SportRecordFileImportResult.failure(1004, "query saved record failed") : s4(sportRecordV2L, strP42);
    }

    @Override // com.heytap.health.device_data_sync.IDataSyncService
    public int i(String str) {
        return jxp.a(str);
    }

    public final boolean i4() {
        return y9k.a(gz0.s().v()).G4();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    public final boolean j4() {
        return y9k.a(gz0.s().v()).p0();
    }

    public final boolean k4() {
        return y9k.a(gz0.s().v()).Y();
    }

    public final boolean l4() {
        return y9k.a(gz0.s().v()).L2();
    }

    public final /* synthetic */ void m4(String str, String str2, ci3 ci3Var) {
        SportRecordFileImportResult sportRecordFileImportResultFailure;
        try {
            sportRecordFileImportResultFailure = h4(str, str2);
        } catch (Exception e) {
            f2b.h(i, "importSportRecordFile failed: " + e.getMessage(), e);
            sportRecordFileImportResultFailure = SportRecordFileImportResult.failure(SportRecordFileImportResult.ERROR_UNKNOWN, e.getMessage());
        }
        if (ci3Var != null) {
            ci3Var.onResult(sportRecordFileImportResultFailure);
        }
    }

    public final /* synthetic */ void n4(ci3 ci3Var, jjc.a aVar) {
        int value = -1;
        if (aVar.e()) {
            try {
                value = FitnessProto$IntRequest.parseFrom(aVar.d().getData()).getValue();
                r4();
                f2b.o(i, "sendSleepScoreToDevice result code: " + value);
            } catch (InvalidProtocolBufferException e) {
                f2b.o(i, "Parse sleep score response msg fail=" + e);
            }
        }
        if (ci3Var != null) {
            ci3Var.onResult(Integer.valueOf(value));
        }
    }

    public final boolean o4(ci3<Integer> ci3Var) {
        if (i4() || j4()) {
            return false;
        }
        if (ci3Var != null) {
            ci3Var.onResult(0);
        }
        f2b.v(i, "device does not support all sleep calibrations");
        return true;
    }

    public final String p4(SportRecordV2 sportRecordV2, String str) {
        long startTime;
        long endTime;
        CommonBackBean commonBackBeanA;
        if (str == null) {
            str = "";
        }
        try {
            startTime = sportRecordV2.getStartTime() * 1000;
            endTime = sportRecordV2.getEndTime() * 1000;
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setDataTable(1004);
            dataReadOption.setDeviceUniqueId(str);
            dataReadOption.setReadSportMode(-2);
            dataReadOption.setStartTime(Math.max(0L, startTime - 1000));
            dataReadOption.setEndTime(1000 + endTime);
            dataReadOption.setSortOrder(1);
            dataReadOption.setCount(20);
            commonBackBeanA = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).a();
        } catch (Exception e) {
            f2b.h(i, "queryExistingSportRecordClientDataId failed: " + e.getMessage(), e);
        }
        if (commonBackBeanA != null && commonBackBeanA.getErrorCode() == 0 && (commonBackBeanA.getObj() instanceof List)) {
            int sportType = sportRecordV2.getSportType() == 20 ? 9 : sportRecordV2.getSportType();
            for (Object obj : (List) commonBackBeanA.getObj()) {
                if (obj instanceof OneTimeSport) {
                    OneTimeSport oneTimeSport = (OneTimeSport) obj;
                    if (oneTimeSport.getStartTimestamp() == startTime && oneTimeSport.getEndTimestamp() == endTime && oneTimeSport.getSportMode() == sportType && q4(oneTimeSport.getDeviceUniqueId(), str)) {
                        return oneTimeSport.getClientDataId();
                    }
                }
            }
            return "";
        }
        return "";
    }

    public final boolean q4(String str, String str2) {
        if (str == null) {
            return str2 == null || str2.length() == 0;
        }
        if (str2 == null) {
            str2 = "";
        }
        return str.equals(str2);
    }

    public final void r4() {
        f2b.o(i, "sendScoreChangeBc");
        Intent intent = new Intent("ACTION_DB_SLEEP_SCORE_CHANGE");
        Context applicationContext = jf8.a().getApplicationContext();
        intent.setPackage(applicationContext.getPackageName());
        applicationContext.sendBroadcast(intent);
    }
}
