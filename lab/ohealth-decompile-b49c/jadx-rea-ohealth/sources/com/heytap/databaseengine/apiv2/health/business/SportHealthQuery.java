package com.heytap.databaseengine.apiv2.health.business;

import android.content.pm.PackageManager;
import android.util.SparseArray;
import com.heytap.databaseengine.apiv2.health.HeytapHealthParams;
import com.heytap.databaseengine.callback.IDataReadResultListener;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.iz6;
import com.oplus.aiunit.vision.jn8;
import com.oplus.aiunit.vision.km8;
import com.oplus.aiunit.vision.kn8;
import com.oplus.aiunit.vision.o7e;
import com.oplus.aiunit.vision.wx4;
import java.util.List;

/* loaded from: classes8.dex */
public class SportHealthQuery<T> extends kn8 {

    /* renamed from: com.heytap.databaseengine.apiv2.health.business.SportHealthQuery$1, reason: invalid class name */
    public class AnonymousClass1 extends IDataReadResultListener.Stub {
        final /* synthetic */ SparseArray val$allData;
        final /* synthetic */ DataReadOption val$mOption;
        final /* synthetic */ List val$partData;

        public AnonymousClass1(DataReadOption dataReadOption, List list, SparseArray sparseArray) {
            this.val$mOption = dataReadOption;
            this.val$partData = list;
            this.val$allData = sparseArray;
        }

        @Override // com.heytap.databaseengine.callback.IDataReadResultListener
        public void onResult(List list, int i, int i2) {
            if (i != iz6.a(true, 0) && i < 100) {
                km8.a("SportHealthQuery", "get data failed, errorCode: " + i);
                km8.e("SportHealthQuery", "readSportHealthData onFailure: endTime = " + System.currentTimeMillis());
                SportHealthQuery.c(SportHealthQuery.this);
                throw null;
            }
            int dataTable = this.val$mOption.getDataTable();
            if (wx4.m(list, i, i2, this.val$partData, this.val$allData)) {
                if (this.val$allData.size() <= 0) {
                    km8.a("SportHealthQuery", "allData is empty");
                    SportHealthQuery.c(SportHealthQuery.this);
                    iz6.a(true, 101005);
                    throw null;
                }
                km8.a("SportHealthQuery", "readSportHealthData table: " + dataTable + " allData.get size: " + ((List) this.val$allData.get(dataTable)).size());
                SportHealthQuery.c(SportHealthQuery.this);
                throw null;
            }
        }
    }

    public static /* bridge */ /* synthetic */ jn8 c(SportHealthQuery sportHealthQuery) {
        sportHealthQuery.getClass();
        return null;
    }

    @Override // com.oplus.aiunit.vision.kn8
    public void a(Exception exc) {
        km8.b("SportHealthQuery", exc.getMessage());
        if (exc.getClass().equals(PackageManager.NameNotFoundException.class)) {
            iz6.a(true, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_BUSY_VALUE);
            throw null;
        }
        if (exc.getClass().equals(IllegalStateException.class)) {
            iz6.a(true, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_SPORT_RUNNING_VALUE);
            throw null;
        }
        iz6.a(true, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_INVALID_PARAM_VALUE);
        throw null;
    }

    @Override // com.oplus.aiunit.vision.kn8
    public void b() throws Exception {
        new o7e();
        throw null;
    }

    public DataReadOption d(HeytapHealthParams heytapHealthParams) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setStartTime(heytapHealthParams.getStartTime());
        dataReadOption.setEndTime(heytapHealthParams.getEndTime());
        int tableType = HeytapHealthParams.getTableType(heytapHealthParams.getDataType() + heytapHealthParams.getMode());
        dataReadOption.setDataTable(tableType);
        if (tableType == 1005) {
            dataReadOption.setReadSportMode(-2);
            dataReadOption.setGroupUnitType(8);
            return dataReadOption;
        }
        if (tableType == 1009) {
            dataReadOption.setGroupUnitType(4);
            return dataReadOption;
        }
        switch (tableType) {
            case 1001:
                dataReadOption.setAggregateType(107);
                break;
            case 1002:
            case 1003:
                dataReadOption.setReadSportMode(-2);
                break;
        }
        return dataReadOption;
    }
}
