package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;

/* loaded from: classes11.dex */
public class me {
    public static AcOpenCoreSourceInfo a(ls9 ls9Var) {
        FragmentActivity activity = ls9Var.getActivity();
        if (activity == null) {
            lm.c("AcOpenExecutorHelper", "getSourceInfo error: activity is null");
            return new AcOpenCoreSourceInfo("", "", "");
        }
        AcOpenCoreSourceInfo acOpenCoreSourceInfo = (AcOpenCoreSourceInfo) ib.c(activity.getIntent().getStringExtra("extra_source_info"), AcOpenCoreSourceInfo.class);
        if (acOpenCoreSourceInfo != null) {
            return acOpenCoreSourceInfo;
        }
        lm.c("AcOpenExecutorHelper", "getSourceInfo error: sourceInfo parse error");
        return new AcOpenCoreSourceInfo("", "", "");
    }
}
