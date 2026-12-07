package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.CommonBackBean;

/* loaded from: classes10.dex */
public class qya {
    public static boolean a(CommonBackBean commonBackBean) {
        if (commonBackBean.getErrorCode() == 0 || commonBackBean.getErrorCode() == 101005) {
            return commonBackBean.getObj() != null;
        }
        f2b.o("EcgLocalRepository", "read db error , errorCode ：" + commonBackBean.getErrorCode());
        return false;
    }
}
