package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper;
import com.oplus.accountsdk.base.account.trace.bean.AcTraceBean;
import com.oplus.accountsdk.base.account.trace.bean.AcTraceConfigResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes11.dex */
public class gh extends AcBaseTraceHelper {
    public static volatile gh q;
    public final List<String> k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;

    public gh(Context context) {
        super(context, new jh(context));
        this.k = ib.a("[\"ac_sdk_getToken\", \"ac_sdk_getInfo\", \"ac_sdk_get_v1_token\"]", String.class);
    }

    private boolean A(String str) {
        List<String> list = this.k;
        if (list == null || list.isEmpty()) {
            return false;
        }
        return this.k.contains(str);
    }

    private void B(String str, String str2, boolean z, Map<String, String> map) {
        HashMap map2 = new HashMap(map);
        map2.put("traceid", str2);
        map2.put("biz_id", str);
        map2.put("sdk_version", "3.0.7.1");
        map2.put("time_stamp", System.currentTimeMillis() + "");
        super.l(map2, z);
    }

    private boolean r() {
        if (fh.r(this.e) <= 512000 && fh.t(this.e) <= 7) {
            return false;
        }
        AcLogUtil.i("AcOpenTraceManager", "trace file size over limit, delete oldest file");
        fh.o(this.e, 512000L, 7, "open_ac_trace_event_high_freq");
        return true;
    }

    private String t() {
        if (TextUtils.isEmpty(this.m)) {
            Context context = this.e;
            this.m = g9.c(context, context.getPackageName());
        }
        return this.m;
    }

    private static String v(int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, i);
        return new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(calendar.getTime());
    }

    public static gh w(Context context) {
        if (q == null) {
            synchronized (gh.class) {
                try {
                    if (q == null) {
                        q = new gh(context);
                    }
                } finally {
                }
            }
        }
        return q;
    }

    private String x() {
        if (TextUtils.isEmpty(this.o)) {
            this.o = u9.c();
        }
        return this.o;
    }

    private String z() {
        try {
            if (TextUtils.isEmpty(this.p)) {
                this.p = URLEncoder.encode(u9.r(), StandardCharsets.UTF_8.name());
            }
            return this.p;
        } catch (Throwable th) {
            AcLogUtil.e("AcOpenTraceManager", "getRomVersion error", th);
            return "";
        }
    }

    public void C(String str, String str2, Map<String, String> map) {
        B(str, str2, true, map);
    }

    @Override // com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper
    public void c(List<AcTraceBean> list) {
        fh.k(this.e);
        lb.c(this.e, "open_ac_trace_event", "first_trace_time");
    }

    @Override // com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper
    public String f() {
        return lc.g(this.e);
    }

    @Override // com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper
    public List<AcTraceBean> h() {
        List<AcTraceBean> listU = fh.u(this.e);
        s(listU);
        return listU;
    }

    @Override // com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper
    public boolean i(AcTraceConfigResponse acTraceConfigResponse) {
        if (fh.t(this.e) >= 2) {
            return true;
        }
        if (r()) {
            AcLogUtil.i("AcOpenTraceManager", "needUploadTrace trace over size");
            return true;
        }
        if (fh.q(this.e) >= acTraceConfigResponse.reportBatchMaxSize) {
            return true;
        }
        String strE = lb.e(this.e, "open_ac_trace_event", "first_trace_time");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        try {
            return System.currentTimeMillis() - Long.parseLong(strE) > acTraceConfigResponse.reportInterval;
        } catch (Throwable th) {
            AcLogUtil.e("AcOpenTraceManager", "checkTraceFileSizeAndCount error", th);
            return false;
        }
    }

    @Override // com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper
    public void k(String str, String str2, Map<String, String> map) {
        B(str, str2, false, map);
        while (true) {
            Map<String, String> mapPoll = r9.b.poll();
            if (mapPoll == null) {
                return;
            } else {
                B(str, AcBaseTraceHelper.d("host_replace"), true, mapPoll);
            }
        }
    }

    @Override // com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper
    public void o(List<AcTraceBean> list) {
        if (list == null || list.isEmpty()) {
            AcLogUtil.i("AcOpenTraceManager", "saveTraceEvents: event is null or empty");
            return;
        }
        if (TextUtils.isEmpty(lb.e(this.e, "open_ac_trace_event", "first_trace_time"))) {
            lb.j(this.e, "open_ac_trace_event", "first_trace_time", System.currentTimeMillis() + "");
        }
        r();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        AcLogUtil.i("AcOpenTraceManager", "file size: " + fh.r(this.e));
        for (AcTraceBean acTraceBean : list) {
            if (A(acTraceBean.getLog_tag())) {
                arrayList.add(acTraceBean);
            } else {
                arrayList2.add(acTraceBean);
            }
        }
        if (!arrayList.isEmpty()) {
            fh.x(this.e, "open_ac_trace_event_high_freq" + v(0), arrayList);
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        fh.x(this.e, "open_ac_trace_event" + v(0), arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0039 A[LOOP:0: B:23:0x0033->B:25:0x0039, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void s(List<AcTraceBean> list) {
        String strU;
        String strT;
        String strY;
        String strX;
        String strZ = "";
        try {
            strU = u();
            try {
                strT = t();
            } catch (Throwable th) {
                th = th;
                strT = "";
                strY = strT;
                strX = strY;
                AcLogUtil.e("AcOpenTraceManager", "getTraceEvent error", th);
                while (r9.hasNext()) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            strU = "";
            strT = strU;
        }
        try {
            strY = y();
            try {
                strX = x();
                try {
                    strZ = z();
                } catch (Throwable th3) {
                    th = th3;
                    AcLogUtil.e("AcOpenTraceManager", "getTraceEvent error", th);
                    while (r9.hasNext()) {
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                strX = "";
            }
        } catch (Throwable th5) {
            th = th5;
            strY = "";
            strX = strY;
            AcLogUtil.e("AcOpenTraceManager", "getTraceEvent error", th);
            while (r9.hasNext()) {
            }
        }
        for (AcTraceBean acTraceBean : list) {
            acTraceBean.setResourceId("open_sdk");
            acTraceBean.setBrand(strU);
            acTraceBean.setDuid(f());
            acTraceBean.setAppPackage(this.e.getPackageName());
            acTraceBean.setAppVersion(strT);
            acTraceBean.setRegion(strY);
            acTraceBean.setOsVersion(strX);
            acTraceBean.setRomVersion(strZ);
        }
    }

    public final String u() {
        if (TextUtils.isEmpty(this.l)) {
            this.l = u9.f();
        }
        return this.l;
    }

    public final String y() {
        if (TextUtils.isEmpty(this.n)) {
            this.n = v9.b();
        }
        return this.n;
    }
}
