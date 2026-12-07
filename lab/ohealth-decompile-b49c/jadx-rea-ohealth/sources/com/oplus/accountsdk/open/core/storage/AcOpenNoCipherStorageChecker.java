package com.oplus.accountsdk.open.core.storage;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.security.DataSafeUtil;
import com.oplus.aiunit.vision.nd;
import com.oplus.aiunit.vision.of;
import java.util.UUID;

@Keep
/* loaded from: classes11.dex */
public class AcOpenNoCipherStorageChecker {
    private static final String TAG = "DataSafe_Checker";

    public static String getDBKeyAndUpdateEncryptVersion(Context context) {
        String strDecryptStr;
        String strD = of.b(context).d("database_cipher_key", "");
        if (TextUtils.isEmpty(strD)) {
            strDecryptStr = "";
        } else {
            int iC = of.b(context).c("encryptVersion", 0);
            AcLogUtil.i(TAG, "oldEncryptVersion = " + iC);
            int iC2 = of.b(context).c("encryptVersionType", 0);
            AcLogUtil.i(TAG, "oldEncryptVersionType = " + iC2);
            int i = nd.b;
            if (iC != i || iC2 != DataSafeUtil.getInstance().getCurrentVersionType()) {
                AcLogUtil.i(TAG, "changeTypeStrategy =" + DataSafeUtil.getInstance().getCurrentVersionType());
                strD = DataSafeUtil.getInstance().changeEncryptStr(iC, iC2, strD);
                if (TextUtils.isEmpty(strD)) {
                    of.b(context).a("database_cipher_key");
                    of.b(context).a("encryptVersion");
                    of.b(context).a("encryptVersionType");
                } else {
                    of.b(context).f("database_cipher_key", strD);
                    of.b(context).f("encryptVersion", i + "");
                    of.b(context).f("encryptVersionType", DataSafeUtil.getInstance().getCurrentVersionType() + "");
                    AcLogUtil.i(TAG, "insert end");
                }
            }
            strDecryptStr = DataSafeUtil.getInstance().decryptStr(strD);
        }
        if (!TextUtils.isEmpty(strDecryptStr)) {
            return strDecryptStr;
        }
        AcLogUtil.i(TAG, "cipherKey create");
        String str = UUID.randomUUID().toString().replace("-", "") + "open_database";
        of.b(context).f("database_cipher_key", DataSafeUtil.getInstance().encryptStr(str));
        of.b(context).f("encryptVersion", nd.b + "");
        of.b(context).f("encryptVersionType", DataSafeUtil.getInstance().getCurrentVersionType() + "");
        AcLogUtil.i(TAG, "insert create");
        return str;
    }
}
