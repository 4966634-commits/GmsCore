package com.heytap.health.device_data_sync;

import androidx.lifecycle.LiveData;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.health.device_data_sync.data_sync.SleepCalibrationItem;
import com.heytap.health.device_data_sync.data_sync.SleepFixDataItem;
import com.heytap.health.device_data_sync.data_sync.SportRecordFileImportResult;
import com.oplus.aiunit.vision.ci3;
import java.util.List;

/* loaded from: classes10.dex */
public interface IDataSyncService extends IProvider {
    LiveData<String> A0(int i, int i2);

    void B1(int i, int i2, ci3<Integer> ci3Var);

    void J0(int i, int i2, ci3<Integer> ci3Var);

    void K2(List<SleepCalibrationItem> list, ci3<Integer> ci3Var);

    void P1(List<SleepFixDataItem> list, ci3<Integer> ci3Var);

    void b0(int i, int... iArr);

    int d(String str);

    void d1(String str, String str2, ci3<SportRecordFileImportResult> ci3Var);

    LiveData<String> e3(int i);

    void h3(int i);

    int i(String str);
}
