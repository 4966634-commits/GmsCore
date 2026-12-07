package com.oplus.accountsdk.open.core.storage;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.storage.db.AcOpenCipherDataBase;
import com.oplus.accountsdk.open.core.storage.table.AcOldAccountInfo;
import com.oplus.accountsdk.open.core.storage.table.AcOldSecondaryTokenInfo;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountInfo;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken;
import com.oplus.accountsdk.open.core.storage.table.AcOpenDeviceInfo;
import com.oplus.aiunit.vision.bc;
import com.oplus.aiunit.vision.ec;
import com.oplus.aiunit.vision.h9;
import com.oplus.aiunit.vision.he;
import com.oplus.aiunit.vision.ie;
import com.oplus.aiunit.vision.jc;
import com.oplus.aiunit.vision.zb;
import java.util.List;

@Keep
/* loaded from: classes11.dex */
public class AcOpenStorageHelper {
    private static final String TAG = "AcOpenStorageHelper";
    private static volatile AcOpenStorageHelper mInstance;
    private final zb acOldAccountDao;
    private final bc acOldSecondaryTokenDao;
    private final ec mAcOpenAccountInfoDao;
    private final jc mAcOpenAccountTokenDao;
    private final ie mAcOpenDeviceInfoDao;
    private Context mContext;
    private AcOldAccountInfo mOldAccountInfo;
    private String openId = "";

    private AcOpenStorageHelper(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        if (applicationContext == null) {
            this.mContext = context;
        }
        AcOpenCipherDataBase acOpenCipherDataBaseN = AcOpenCipherDataBase.n(this.mContext, AcOpenNoCipherStorageChecker.getDBKeyAndUpdateEncryptVersion(context));
        zb zbVarP = acOpenCipherDataBaseN.p();
        this.acOldAccountDao = zbVarP;
        this.acOldSecondaryTokenDao = acOpenCipherDataBaseN.q();
        this.mAcOpenAccountTokenDao = acOpenCipherDataBaseN.g();
        this.mAcOpenAccountInfoDao = acOpenCipherDataBaseN.f();
        this.mAcOpenDeviceInfoDao = acOpenCipherDataBaseN.h();
        try {
            this.mOldAccountInfo = zbVarP.a("1");
        } catch (Exception e) {
            he.a(this.mContext, e);
        }
        String str = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("initDataBase accountInfo result = ");
        sb.append(this.mOldAccountInfo != null);
        AcLogUtil.i(str, sb.toString());
    }

    private AcOldAccountInfo getAcOldAccountInfo() {
        return this.mOldAccountInfo;
    }

    public static AcOpenStorageHelper getInstance(Context context) {
        if (mInstance == null) {
            synchronized (AcOpenStorageHelper.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new AcOpenStorageHelper(context);
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public void cleanAllDB() {
        ec ecVar = this.mAcOpenAccountInfoDao;
        if (ecVar != null) {
            ecVar.delete();
        }
        jc jcVar = this.mAcOpenAccountTokenDao;
        if (jcVar != null) {
            jcVar.delete();
        }
    }

    public void deleteOldAccountTokenAndInfo(String str) {
        zb zbVar;
        if (TextUtils.isEmpty(str) || (zbVar = this.acOldAccountDao) == null) {
            return;
        }
        zbVar.b(str);
        this.mOldAccountInfo = null;
    }

    public AcOpenAccountInfo getAcOpenAccountInfo() {
        ec ecVar = this.mAcOpenAccountInfoDao;
        if (ecVar == null) {
            return null;
        }
        List<AcOpenAccountInfo> listC = ecVar.c();
        if (listC.isEmpty()) {
            return null;
        }
        return listC.get(0);
    }

    public AcOpenAccountToken getAcOpenAccountToken() {
        jc jcVar = this.mAcOpenAccountTokenDao;
        if (jcVar == null) {
            return null;
        }
        List<AcOpenAccountToken> listA = jcVar.a();
        if (listA.isEmpty()) {
            return null;
        }
        return listA.get(0);
    }

    public String getDeviceId() {
        return getAcOpenAccountToken() != null ? getAcOpenAccountToken().getDeviceId() : getAcOldAccountInfo() != null ? getAcOldAccountInfo().getDeviceId() : "";
    }

    public String getOpenId(String str) {
        ie ieVar;
        AcOpenDeviceInfo acOpenDeviceInfoB;
        if (!TextUtils.isEmpty(this.openId)) {
            return this.openId;
        }
        if (!TextUtils.isEmpty(str) && (ieVar = this.mAcOpenDeviceInfoDao) != null && (acOpenDeviceInfoB = ieVar.b(str)) != null) {
            this.openId = acOpenDeviceInfoB.getOpenId();
        }
        if (TextUtils.isEmpty(this.openId)) {
            this.openId = str + h9.a();
            AcOpenDeviceInfo acOpenDeviceInfo = new AcOpenDeviceInfo();
            acOpenDeviceInfo.setPackageName(str);
            acOpenDeviceInfo.setOpenId(this.openId);
            ie ieVar2 = this.mAcOpenDeviceInfoDao;
            if (ieVar2 != null) {
                ieVar2.a(acOpenDeviceInfo);
            }
        }
        return this.openId;
    }

    public String getPrimaryToken() {
        return getAcOpenAccountToken() != null ? getAcOpenAccountToken().getPrimaryToken() : getAcOldAccountInfo() != null ? getAcOldAccountInfo().getPrimaryToken() : "";
    }

    public String getRefreshTicket() {
        String refreshTicket;
        AcOpenAccountToken acOpenAccountToken = getAcOpenAccountToken();
        if (acOpenAccountToken != null) {
            String refreshTicket2 = acOpenAccountToken.getRefreshTicket();
            return refreshTicket2 != null ? refreshTicket2 : "";
        }
        AcOldAccountInfo acOldAccountInfo = getAcOldAccountInfo();
        return (acOldAccountInfo == null || (refreshTicket = acOldAccountInfo.getRefreshTicket()) == null) ? "" : refreshTicket;
    }

    public AcOldSecondaryTokenInfo getSecondaryTokenBeforeH5() {
        bc bcVar = this.acOldSecondaryTokenDao;
        if (bcVar == null) {
            return null;
        }
        List<AcOldSecondaryTokenInfo> listA = bcVar.a();
        if (listA.isEmpty()) {
            return null;
        }
        return listA.get(0);
    }

    public String getSsoid() {
        return getAcOpenAccountToken() != null ? getAcOpenAccountToken().getSsoid() : getAcOldAccountInfo() != null ? getAcOldAccountInfo().getSsoid() : "";
    }

    public boolean hasLoginState() {
        return (getAcOpenAccountToken() == null && getAcOldAccountInfo() == null) ? false : true;
    }

    public boolean needConvert() {
        return this.mOldAccountInfo != null && getAcOpenAccountToken() == null;
    }

    public void saveAcOpenAccountInfo(AcOpenAccountInfo acOpenAccountInfo) {
        ec ecVar = this.mAcOpenAccountInfoDao;
        if (ecVar == null || acOpenAccountInfo == null) {
            return;
        }
        ecVar.a(acOpenAccountInfo);
    }

    public void saveAccountToken(AcOpenAccountToken acOpenAccountToken) {
        jc jcVar = this.mAcOpenAccountTokenDao;
        if (jcVar == null || acOpenAccountToken == null) {
            return;
        }
        jcVar.b(acOpenAccountToken);
    }
}
