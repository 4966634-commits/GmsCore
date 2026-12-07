package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper;
import com.oplus.accountsdk.base.account.trace.bean.AcTraceBean;
import com.oplus.accountsdk.base.account.trace.bean.AcTraceConfigResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.config.AcOpenCoreConfig;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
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
public class ee extends AcBaseTraceHelper {
    public static volatile ee o;
    public final List<String> k;
    public String l;
    public String m;
    public String n;

    public ee(Context context) {
        super(context, new ge(context));
        this.k = ib.a("[\"ac_sdk_getToken\", \"ac_sdk_getInfo\", \"ac_sdk_get_v1_token\"]", String.class);
    }

    public static String u(int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, i);
        return new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(calendar.getTime());
    }

    public static ee v(Context context) {
        if (o == null) {
            synchronized (ee.class) {
                try {
                    if (o == null) {
                        o = new ee(context);
                    }
                } finally {
                }
            }
        }
        return o;
    }

    public void A(String str, String str2, Map<String, String> map) {
        z(str, str2, true, map);
    }

    @Override // com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper
    public void c(List<AcTraceBean> list) {
        ce.k(this.e);
        nb.c(this.e, "core_ac_trace_event", "first_trace_time");
    }

    @Override // com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper
    public String f() {
        return AcOpenStorageHelper.getInstance(this.e).getOpenId(this.e.getPackageName());
    }

    @Override // com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper
    public List<AcTraceBean> h() {
        List<AcTraceBean> listU = ce.u(this.e);
        s(listU);
        return listU;
    }

    @Override // com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper
    public boolean i(AcTraceConfigResponse acTraceConfigResponse) {
        if (ce.t(this.e) >= 2) {
            return true;
        }
        if (r()) {
            AcLogUtil.i("AcOpenCoreTraceManager", "needUploadTrace trace over size");
            return true;
        }
        if (ce.q(this.e) >= acTraceConfigResponse.reportBatchMaxSize) {
            return true;
        }
        String strE = nb.e(this.e, "core_ac_trace_event", "first_trace_time");
        if (TextUtils.isEmpty(strE)) {
            return false;
        }
        try {
            return System.currentTimeMillis() - Long.parseLong(strE) > acTraceConfigResponse.reportInterval;
        } catch (Throwable th) {
            AcLogUtil.e("AcOpenCoreTraceManager", "checkTraceFileSizeAndCount error", th);
            return false;
        }
    }

    @Override // com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper
    public void k(String str, String str2, Map<String, String> map) {
        z(str, str2, false, map);
    }

    @Override // com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper
    public void o(List<AcTraceBean> list) {
        if (list == null || list.isEmpty()) {
            AcLogUtil.i("AcOpenCoreTraceManager", "saveTraceEvents: event is null or empty");
            return;
        }
        if (TextUtils.isEmpty(nb.e(this.e, "core_ac_trace_event", "first_trace_time"))) {
            nb.j(this.e, "core_ac_trace_event", "first_trace_time", System.currentTimeMillis() + "");
        }
        r();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        AcLogUtil.i("AcOpenCoreTraceManager", "file size: " + ce.r(this.e));
        for (AcTraceBean acTraceBean : list) {
            if (y(acTraceBean.getLog_tag())) {
                arrayList.add(acTraceBean);
            } else {
                arrayList2.add(acTraceBean);
            }
        }
        if (!arrayList.isEmpty()) {
            ce.x(this.e, "core_ac_trace_event_high_freq" + u(0), arrayList);
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        ce.x(this.e, "core_ac_trace_event" + u(0), arrayList2);
    }

    public final boolean r() {
        if (ce.r(this.e) <= 512000 && ce.t(this.e) <= 7) {
            return false;
        }
        AcLogUtil.i("AcOpenCoreTraceManager", "trace file size over limit, delete oldest file");
        ce.o(this.e, 512000L, 7, "core_ac_trace_event_high_freq");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0043 A[LOOP:0: B:22:0x003d->B:24:0x0043, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void s(List<AcTraceBean> list) {
        String country;
        String brand;
        String strT;
        String strW;
        String strX = "";
        try {
            AcOpenCoreConfig acOpenCoreConfigA = bd.c().a();
            brand = acOpenCoreConfigA.getBrand();
            try {
                strT = t();
                try {
                    country = acOpenCoreConfigA.getCountry();
                    try {
                        strW = w();
                    } catch (Throwable th) {
                        th = th;
                        strW = "";
                    }
                } catch (Throwable th2) {
                    th = th2;
                    country = "";
                    strW = country;
                }
            } catch (Throwable th3) {
                th = th3;
                country = "";
                strT = country;
                strW = strT;
                AcLogUtil.e("AcOpenCoreTraceManager", "getTraceEvent error", th);
                while (r9.hasNext()) {
                }
            }
        } catch (Throwable th4) {
            th = th4;
            country = "";
            brand = country;
            strT = brand;
        }
        try {
            strX = x();
        } catch (Throwable th5) {
            th = th5;
            AcLogUtil.e("AcOpenCoreTraceManager", "getTraceEvent error", th);
            while (r9.hasNext()) {
            }
        }
        for (AcTraceBean acTraceBean : list) {
            acTraceBean.setResourceId("open_core");
            acTraceBean.setBrand(brand);
            acTraceBean.setDuid(f());
            acTraceBean.setAppPackage(this.e.getPackageName());
            acTraceBean.setAppVersion(strT);
            acTraceBean.setRegion(country);
            acTraceBean.setOsVersion(strW);
            acTraceBean.setRomVersion(strX);
        }
    }

    public final String t() {
        if (TextUtils.isEmpty(this.l)) {
            Context context = this.e;
            this.l = g9.c(context, context.getPackageName());
        }
        return this.l;
    }

    public final String w() {
        if (TextUtils.isEmpty(this.m)) {
            this.m = u9.c();
        }
        return this.m;
    }

    public final String x() {
        try {
            if (TextUtils.isEmpty(this.n)) {
                this.n = URLEncoder.encode(u9.r(), StandardCharsets.UTF_8.name());
            }
            return this.n;
        } catch (Throwable th) {
            AcLogUtil.e("AcOpenCoreTraceManager", "getRomVersion error", th);
            return "";
        }
    }

    public final boolean y(String str) {
        List<String> list = this.k;
        if (list == null || list.isEmpty()) {
            return false;
        }
        return this.k.contains(str);
    }

    public final void z(String str, String str2, boolean z, Map<String, String> map) {
        HashMap map2 = new HashMap(map);
        map2.put("traceid", str2);
        map2.put("biz_id", str);
        map2.put("sdk_version", "3.0.7.1");
        map2.put("time_stamp", System.currentTimeMillis() + "");
        super.l(map2, z);
    }
}
