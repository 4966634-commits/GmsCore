package com.heytap.databaseengineservice;

import android.os.Binder;
import android.os.RemoteException;
import com.heytap.databaseengine.apiv2.ISportHealthManager;
import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import com.heytap.databaseengine.apiv2.health.business.SportHealthQuery;
import com.heytap.databaseengine.apiv3.DataInsertRequest;
import com.heytap.databaseengine.apiv3.DataReadRequest;
import com.heytap.databaseengine.apiv3.data.DataSet;
import com.heytap.databaseengine.apiv3.data.DataType;
import com.heytap.databaseengine.callback.IDataOperateListener;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.bz8;
import com.oplus.aiunit.vision.f8k;
import com.oplus.aiunit.vision.hz4;
import com.oplus.aiunit.vision.iz6;
import com.oplus.aiunit.vision.km8;
import com.oplus.aiunit.vision.l80;
import com.oplus.aiunit.vision.lun;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.q42;
import com.oplus.aiunit.vision.qm;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.xwa;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class OISportHealthManager extends ISportHealthManager.Stub {
    private static final int MAX_POINT_SIZE = 1000;
    private static final int SLEEP_COUNT_MAX_POINT_SIZE = 31;
    private static final String TAG = "OISportHealthManager";
    private final List<?> blanketDataReturn = new ArrayList();

    private DataReadOption optionConvert(DataReadRequest dataReadRequest) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(qm.a.b());
        dataReadOption.setStartTime(dataReadRequest.getStartTime());
        dataReadOption.setEndTime(dataReadRequest.getEndTime());
        dataReadOption.setDataTable(tableTypeConvert(dataReadRequest.getDataType(), dataReadOption));
        return dataReadOption;
    }

    private void readActual(DataReadOption dataReadOption, IDataReadResultListener iDataReadResultListener) {
        try {
            dataReadOption.setSsoid(qm.a.b());
            bz8 bz8Var = new bz8(iDataReadResultListener);
            bz8Var.c(true);
            if (bz8Var.b(dataReadOption.getDataTable() + q42.operationAuth.d())) {
                return;
            }
            dataReadOption.setIsParse(1);
            f8k.d(dataReadOption.getDataTable()).read(dataReadOption, iDataReadResultListener);
            wm4.c(TAG, "read: read all over, table is " + dataReadOption.getDataTable());
            xwa.c(iDataReadResultListener, this.blanketDataReturn, iz6.a(true, 0), 2);
        } catch (RemoteException e) {
            wm4.b(TAG, "read sport health data e = " + e.getMessage());
            xwa.c(iDataReadResultListener, this.blanketDataReturn, iz6.a(true, 100005), 2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int tableTypeConvert(DataType dataType, DataReadOption dataReadOption) {
        String name = dataType.getName();
        name.getClass();
        switch (name) {
            case "com.heytap.health.sport_metadata":
            case "com.heytap.health.gym_strength_training":
                return 1004;
            case "com.heytap.health.pressure":
                return 1017;
            case "com.heytap.health.daily_activity_count":
                dataReadOption.setReadSportMode(-2);
                dataReadOption.setGroupUnitType(4);
                return 1002;
            case "com.heytap.health.heart_rate_count":
                dataReadOption.setGroupUnitType(4);
                return 1009;
            case "com.heytap.health.hearing_health":
                return 1038;
            case "com.heytap.health.blood_pressure":
                return 1036;
            case "com.heytap.health.blood_oxygen_count":
                return 1015;
            case "com.heytap.health.pressure_count":
                return 1018;
            case "com.heytap.health.blood_oxygen":
                dataReadOption.setReadHealthDataType(-1);
                return 1014;
            case "com.heytap.health.heart_rate":
                return 1008;
            case "com.heytap.health.relax":
                return 1024;
            case "com.heytap.health.sleep":
                return 1010;
            case "com.heytap.health.relax_count":
                dataReadOption.setGroupUnitType(4);
                dataReadOption.setReadHealthDataType(-2);
                return 1025;
            case "com.heytap.health.daily_activity":
                dataReadOption.setAggregateType(107);
                return 1001;
            case "com.heytap.health.sleep_count":
                return 1011;
            case "com.heytap.health.blood_pressure_count":
                dataReadOption.setGroupUnitType(4);
                return 1037;
            case "com.heytap.health.hearing_health_count":
                dataReadOption.setGroupUnitType(4);
                return 1039;
            case "com.heytap.health.body_weight":
                dataReadOption.setWeightUserTagId(dataReadOption.getSsoid());
                return 1021;
            case "com.heytap.health.ecg":
                return 1012;
            default:
                return -1;
        }
    }

    @Override // com.heytap.databaseengine.apiv2.ISportHealthManager
    public void insert(DataInsertRequest dataInsertRequest, IDataOperateListener iDataOperateListener) throws RemoteException {
        if (l80.b(dataInsertRequest.getData())) {
            km8.b(TAG, "insert list is null or empty");
            xwa.b(iDataOperateListener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, this.blanketDataReturn);
            return;
        }
        int iTableTypeConvert = tableTypeConvert(dataInsertRequest.getData().get(0).getDataType(), new DataReadOption());
        if (iTableTypeConvert == -1) {
            wm4.b(TAG, "not support insert");
            q42.trackReport.o("Data_insert", Binder.getCallingUid(), String.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE), "");
            xwa.b(iDataOperateListener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_START_FAILED_VALUE, this.blanketDataReturn);
            return;
        }
        if (new bz8(iDataOperateListener).b(iTableTypeConvert + q42.operationAuth.g())) {
            q42.trackReport.o("Data_insert", Binder.getCallingUid(), String.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE), "");
        } else {
            xwa.b(iDataOperateListener, f8k.g(iTableTypeConvert).a(dataInsertRequest.getData()), this.blanketDataReturn);
            q42.trackReport.o("Data_insert", Binder.getCallingUid(), String.valueOf(0), "");
        }
    }

    @Override // com.heytap.databaseengine.apiv2.ISportHealthManager
    public void query(String str, IDataReadResultListener iDataReadResultListener) {
        HeytapHealthParams heytapHealthParams = (HeytapHealthParams) nk8.a(str, HeytapHealthParams.class);
        if (heytapHealthParams == null) {
            xwa.c(iDataReadResultListener, this.blanketDataReturn, iz6.a(true, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE), 2);
            return;
        }
        DataReadOption dataReadOptionD = new SportHealthQuery().d(heytapHealthParams);
        hz4.a = heytapHealthParams.sdkVersion;
        readActual(dataReadOptionD, iDataReadResultListener);
        q42.trackReport.o("Data_query", Binder.getCallingUid(), String.valueOf(0), String.valueOf(heytapHealthParams.sdkVersion));
    }

    @Override // com.heytap.databaseengine.apiv2.ISportHealthManager
    @Deprecated
    public void read(DataReadOption dataReadOption, IDataReadResultListener iDataReadResultListener) {
        hz4.a = 1000800;
        readActual(dataReadOption, iDataReadResultListener);
        q42.trackReport.o("Data_read", Binder.getCallingUid(), String.valueOf(0), "1000800");
    }

    @Override // com.heytap.databaseengine.apiv2.ISportHealthManager
    public void readv2(DataReadRequest dataReadRequest, IDataReadResultListener iDataReadResultListener) {
        DataReadOption dataReadOptionOptionConvert = optionConvert(dataReadRequest);
        if (dataReadOptionOptionConvert.getDataTable() == -1) {
            xwa.c(iDataReadResultListener, new ArrayList(), ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_START_FAILED_VALUE, 2);
            q42.trackReport.o("Data_readV2", Binder.getCallingUid(), String.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_START_FAILED_VALUE), "");
            return;
        }
        if (new bz8(iDataReadResultListener).b(dataReadOptionOptionConvert.getDataTable() + q42.operationAuth.d())) {
            q42.trackReport.o("Data_readV2", Binder.getCallingUid(), String.valueOf(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_CRC_ERROR_VALUE), "");
            return;
        }
        wm4.c(TAG, "read: read all over, table is " + dataReadOptionOptionConvert.getDataTable());
        List<DataSet> listD = f8k.g(dataReadOptionOptionConvert.getDataTable()).d(dataReadOptionOptionConvert);
        wm4.c(TAG, "read over");
        new lun(iDataReadResultListener, listD).a(DataType.NAME_DATA_TYPE_SLEEP_COUNT.equals(dataReadRequest.getDataType().getName()) ? 31 : 1000);
        q42.trackReport.o("Data_readV2", Binder.getCallingUid(), String.valueOf(0), "");
    }
}
