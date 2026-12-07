package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import java.util.Map;

/* loaded from: classes11.dex */
public class de implements no9 {
    public long a;

    @Override // com.oplus.aiunit.vision.no9
    public void a(String str, String str2, Context context, long j, Object obj, Map<String, String> map) {
        try {
            AcLogUtil.i("AcOpenCoreTraceHandlerImpl", "Method exit: duration=" + j + "ms, result=" + obj);
            ee.v(context).k(str, str2, map);
        } catch (Exception e) {
            AcLogUtil.e("AcOpenCoreTraceHandlerImpl", "Trace exit failed for method: " + map.get("methodName"), e);
        }
    }

    @Override // com.oplus.aiunit.vision.no9
    public void b(String str, String str2, Context context, Map<String, String> map) {
        try {
            this.a = System.currentTimeMillis();
            AcLogUtil.i("AcOpenCoreTraceHandlerImpl", "Method entry: appId=" + str + ", traceId=" + str2);
            ee.v(context).k(str, str2, map);
        } catch (Exception e) {
            AcLogUtil.e("AcOpenCoreTraceHandlerImpl", "Trace entry failed for method: " + map.get("methodName"), e);
        }
    }

    @Override // com.oplus.aiunit.vision.no9
    public long c(long j) {
        return System.currentTimeMillis() - j;
    }

    @Override // com.oplus.aiunit.vision.no9
    public long getStartTime() {
        return this.a;
    }
}
