package com.oplus.accountsdk.base.account.trace;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.WorkerThread;
import com.oplus.accountsdk.base.account.trace.bean.AcTraceBean;
import com.oplus.accountsdk.base.account.trace.bean.AcTraceConfigResponse;
import com.oplus.accountsdk.base.account.trace.bean.AcTraceUploadBean;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.aiunit.vision.h9;
import com.oplus.aiunit.vision.ib;
import com.oplus.aiunit.vision.qo9;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public abstract class AcBaseTraceHelper {
    public qo9 d;
    public Context e;
    public boolean b = true;
    public List<AcTraceBean> c = new ArrayList();
    public final Map<String, List<AcTraceBean>> f = new LinkedHashMap<String, List<AcTraceBean>>() { // from class: com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper.1
        private static final int MAX_TRACE_SIZE = 300;

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, List<AcTraceBean>> entry) {
            return size() > 300;
        }
    };
    public long g = 0;
    public final Map<String, Long> h = new HashMap();
    public final List<AcTraceBean> i = new ArrayList();
    public int j = 10;
    public ThreadPoolExecutor a = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, new LinkedBlockingDeque(300), new ThreadPoolExecutor.DiscardPolicy());

    public class a implements Runnable {
        public final /* synthetic */ Map i;
        public final /* synthetic */ boolean j;

        public a(Map map, boolean z) {
            this.i = map;
            this.j = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            AcBaseTraceHelper.this.m(this.i, this.j);
        }
    }

    public AcBaseTraceHelper(Context context, qo9 qo9Var) {
        this.e = context.getApplicationContext();
        this.d = qo9Var;
    }

    public static String d(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        return str + "_" + (stackTrace.length >= 4 ? stackTrace[3].getMethodName() : "") + "_" + System.currentTimeMillis() + "_" + h9.a().substring(0, 8);
    }

    public final void b(String str, Map<String, String> map) {
        AcTraceBean acTraceBeanG = g(str, map);
        String str2 = map.get("traceid");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        List<AcTraceBean> arrayList = this.f.get(str2);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(acTraceBeanG);
        this.f.put(str2, arrayList);
    }

    public abstract void c(List<AcTraceBean> list);

    public final void e(AcTraceConfigResponse acTraceConfigResponse, boolean z, Map<String, String> map) {
        if (acTraceConfigResponse == null || !acTraceConfigResponse.validParam()) {
            AcLogUtil.e("AcBaseTraceHelper", "trace config error");
            return;
        }
        String str = map.get("traceid");
        String strRemove = map.remove("log_tag");
        if (TextUtils.isEmpty(strRemove) || acTraceConfigResponse.eventConfig.get(strRemove) == null || !Boolean.FALSE.equals(acTraceConfigResponse.eventConfig.get(strRemove))) {
            b(strRemove, map);
        } else {
            AcLogUtil.e("AcBaseTraceHelper", "lost log_tag : " + ib.d(map) + " or log_tag : " + strRemove + " is not allowed");
        }
        if (z) {
            n(str);
        }
        if (i(acTraceConfigResponse)) {
            if (this.g == 0 || System.currentTimeMillis() - this.g > acTraceConfigResponse.reportInterval) {
                p(acTraceConfigResponse);
            }
        }
    }

    public abstract String f();

    public final AcTraceBean g(String str, Map<String, String> map) {
        AcTraceBean acTraceBean = new AcTraceBean();
        try {
            acTraceBean.setLogTag(str);
            acTraceBean.setEventId(map.remove("event_id"));
            acTraceBean.setLogMap(map);
            acTraceBean.setDayno(new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date()));
            acTraceBean.setClientTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date()));
            return acTraceBean;
        } catch (Throwable th) {
            AcLogUtil.e("AcBaseTraceHelper", "getTraceBean error ", th);
            return acTraceBean;
        }
    }

    public abstract List<AcTraceBean> h();

    public abstract boolean i(AcTraceConfigResponse acTraceConfigResponse);

    public final void j(AcTraceBean acTraceBean) {
        String log_tag = acTraceBean.getLog_tag();
        Long l = this.h.get(log_tag);
        if (l == null) {
            l = 0L;
        }
        long jLongValue = l.longValue() + 1;
        Long lValueOf = Long.valueOf(jLongValue);
        this.h.put(log_tag, lValueOf);
        if (jLongValue <= 5) {
            AcLogUtil.d("AcBaseTraceHelper", "log_tag: " + log_tag + " totalCount: " + lValueOf + " <= 5, write directly");
            this.c.add(acTraceBean);
            return;
        }
        this.i.add(acTraceBean);
        if (this.i.size() >= this.j) {
            this.c.addAll(this.i);
            this.i.clear();
            this.j = Math.min((int) (this.j * 1.5d), 50);
            AcLogUtil.d("AcBaseTraceHelper", "shared aggregation threshold expanded to: " + this.j);
        }
    }

    public abstract void k(String str, String str2, Map<String, String> map);

    public void l(Map<String, String> map, boolean z) {
        this.a.execute(new a(map, z));
    }

    @WorkerThread
    public final void m(Map<String, String> map, boolean z) {
        if (!this.b) {
            AcLogUtil.e("AcBaseTraceHelper", "sTraceEnable = false, not upload");
            return;
        }
        if (map == null || map.isEmpty()) {
            AcLogUtil.e("AcBaseTraceHelper", "Report event with empty params");
            return;
        }
        if (TextUtils.isEmpty(map.get("traceid"))) {
            AcLogUtil.e("AcBaseTraceHelper", "traceId is empty, return");
            return;
        }
        try {
            e(this.d.a(this.e, f()).getData(), z, map);
        } catch (Exception e) {
            AcLogUtil.e("AcBaseTraceHelper", "trace event error", e);
        }
    }

    public final void n(String str) {
        List<AcTraceBean> listRemove = this.f.remove(str);
        if (listRemove == null || listRemove.isEmpty()) {
            return;
        }
        Iterator<AcTraceBean> it = listRemove.iterator();
        while (it.hasNext()) {
            j(it.next());
        }
        if (this.c.isEmpty()) {
            return;
        }
        o(this.c);
        this.c.clear();
    }

    public abstract void o(List<AcTraceBean> list);

    public final void p(AcTraceConfigResponse acTraceConfigResponse) {
        List<AcTraceBean> listH = h();
        if (listH.isEmpty()) {
            AcLogUtil.d("AcBaseTraceHelper", "no events to upload");
            return;
        }
        try {
            if (!this.d.b(acTraceConfigResponse, new AcTraceUploadBean(listH)).isSuccess()) {
                this.g = System.currentTimeMillis();
                return;
            }
            c(listH);
            AcLogUtil.i("AcBaseTraceHelper", "upload success, size: " + listH.size());
        } catch (Throwable th) {
            AcLogUtil.e("AcBaseTraceHelper", "trace upload fail: ", th);
        }
    }

    @Keep
    public void setTraceEnable(boolean z) {
        this.b = z;
        AcLogUtil.i("AcBaseTraceHelper", "trace enable switch: " + z);
    }
}
