package com.oplus.aiunit.vision;

import com.heytap.theme.watch.domain.dto.request.AppImpInfo;

/* loaded from: classes2.dex */
public class vlp {
    public static AppImpInfo a(String str, String str2) {
        AppImpInfo appImpInfo = new AppImpInfo();
        appImpInfo.setPkgNameMd5(str);
        appImpInfo.setVersionCode(b(str2));
        return appImpInfo;
    }

    public static int b(String str) {
        return c(str);
    }

    public static int c(String str) {
        try {
            return Integer.valueOf(str).intValue();
        } catch (Exception e) {
            hnp.g("WfInfoUtil", "getVersion " + e);
            return 0;
        }
    }
}
