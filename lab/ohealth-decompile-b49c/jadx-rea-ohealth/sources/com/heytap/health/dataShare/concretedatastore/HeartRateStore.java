package com.heytap.health.dataShare.concretedatastore;

import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.fitness.data.DataPoint;
import com.google.android.gms.fitness.data.DataSet;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.data.Field;
import com.google.android.gms.fitness.request.DataUpdateRequest;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.HeartRate;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.dataShare.DataStore;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.mqh;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public class HeartRateStore extends DataStore {
    public HeartRateStore() {
        super(DataType.TYPE_HEART_RATE_BPM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ DataSet lambda$insertData$0(DataSource dataSource, CommonBackBean commonBackBean) throws Throwable {
        f2b.c(this.TAG, "fetch heart rate day data end, errorCode is ：" + commonBackBean.getErrorCode());
        DataSet.a aVarBuilder = DataSet.builder(dataSource);
        if (commonBackBean.getObj() == null) {
            return aVarBuilder.b();
        }
        for (HeartRate heartRate : (List) commonBackBean.getObj()) {
            aVarBuilder.a(DataPoint.builder(dataSource).b(Field.FIELD_BPM, heartRate.getHeartRateValue()).d(heartRate.getStartTimestamp(), heartRate.getEndTimestamp(), TimeUnit.MILLISECONDS).a());
        }
        return aVarBuilder.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$insertData$2(long j, long j2, DataSet dataSet) throws Throwable {
        this.mLiveDataRequest.postValue(new DataUpdateRequest.a().b(dataSet).c(j, j2, TimeUnit.MILLISECONDS).a());
    }

    @Override // com.heytap.health.dataShare.IDataStore
    public void insertData(final DataSource dataSource, MutableLiveData<Object> mutableLiveData, final long j, final long j2) {
        f2b.o(this.TAG, "fetch heart rate data begin");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(j);
        dataReadOption.setEndTime(j2);
        dataReadOption.setDataTable(1008);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.k99
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.lambda$insertData$0(dataSource, (CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.l99
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return DataSet.builder(dataSource).b();
            }
        }).D0(mqh.d()).E(new a04() { // from class: com.oplus.aiunit.vision.m99
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.lambda$insertData$2(j, j2, (DataSet) obj);
            }
        }).c();
    }
}
