package com.oplus.accountsdk.open.core.security;

import android.util.SparseArray;
import androidx.annotation.Keep;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.aiunit.vision.d05;
import com.oplus.aiunit.vision.e05;
import com.oplus.aiunit.vision.nd;

@Keep
/* loaded from: classes11.dex */
public class DataSafeUtil {
    private static final String TAG = "DataSafeUtil";
    private final DataSafe mDataSafe;
    private final SparseArray<DataSafe> mDataSafeSparseArray;

    public static class b {
        public static final DataSafeUtil a = new DataSafeUtil();
    }

    public static DataSafeUtil getInstance() {
        return b.a;
    }

    public String changeEncryptStr(int i, int i2, String str) {
        try {
            return this.mDataSafe.encrypt(this.mDataSafeSparseArray.get(i).decrypt(str, i2));
        } catch (Exception e) {
            AcLogUtil.e(TAG, "changeEncryptStr error " + e.getMessage());
            return "";
        }
    }

    public String decryptStr(String str) {
        return this.mDataSafe.decrypt(str);
    }

    public String encryptStr(String str) {
        return this.mDataSafe.encrypt(str);
    }

    public int getCurrentVersionType() {
        return this.mDataSafe.getSubVersion();
    }

    public DataSafe getDataSafe(int i) {
        return this.mDataSafeSparseArray.get(i, new d05());
    }

    private DataSafeUtil() {
        SparseArray<DataSafe> sparseArray = new SparseArray<>();
        this.mDataSafeSparseArray = sparseArray;
        d05 d05Var = new d05();
        e05 e05Var = new e05();
        sparseArray.put(DataSafeEnum.DATA_SAFE_V0.version, d05Var);
        sparseArray.put(DataSafeEnum.DATA_SAFE_V1.version, e05Var);
        this.mDataSafe = getDataSafe(nd.b);
    }
}
