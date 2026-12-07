package com.heytap.log.nx.obus;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.lrn;
import com.oplus.aiunit.vision.qpn;
import com.oplus.aiunit.vision.qr9;
import com.oplus.aiunit.vision.u85;
import com.oplus.aiunit.vision.z4l;
import com.oplus.nearx.track.TrackApi;
import com.oplus.nearx.track.TrackApiHelper;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class a {
    public static final int[] f = {35, 32, 34, 35};
    public static final int[] g = {73, 90, 84, 39, 67, 68, 39, 91, 89, 103, 99, 89, 68, 80, 123, 73, 88, 41, 87, 93, 32, 87, 101, 102, 39, 93, 34, 123, 38, 93, 117, 35};
    public z4l a;
    public Context b;
    public com.heytap.log.a c;
    public boolean d = false;
    public boolean e = false;

    public static final class b implements qr9 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.qr9
        @Nullable
        public lrn a() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.qr9
        @NotNull
        public String b() {
            return "1.1.4.0";
        }

        @Override // com.oplus.aiunit.vision.qr9
        public boolean c(Thread thread, Throwable th) {
            String strC = a.c(th);
            if (TextUtils.isEmpty(strC)) {
                return false;
            }
            return strC.contains("com.oplus.log");
        }
    }

    public a(com.heytap.log.a aVar, z4l z4lVar) {
        this.c = aVar;
        this.a = z4lVar;
    }

    public static String c(Throwable th) {
        return Log.getStackTraceString(th);
    }

    public final boolean a() {
        try {
            TrackApiHelper trackApiHelper = TrackApiHelper.INSTANCE;
            return true;
        } catch (ClassNotFoundException unused) {
            Log.e("StatisticsManager", "当前业务没有集成埋点SDK,请集成com.oplus.nearx:track:3.4.29.1或更新版本!");
            return false;
        }
    }

    public final Map<String, Object> b(TaskStatisicsBean taskStatisicsBean) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("track_id", taskStatisicsBean.track_id);
        arrayMap.put("h_business", taskStatisicsBean.h_business);
        arrayMap.put("taskType", Integer.valueOf(taskStatisicsBean.taskType));
        arrayMap.put("task_channel", Integer.valueOf(taskStatisicsBean.task_channel));
        arrayMap.put("track_pkg", taskStatisicsBean.track_pkg);
        arrayMap.put("track_pkg_ver", Integer.valueOf(taskStatisicsBean.track_pkg_ver));
        arrayMap.put("kit_ver", Integer.valueOf(taskStatisicsBean.kit_ver));
        arrayMap.put("msp_ver", Integer.valueOf(taskStatisicsBean.msp_ver));
        arrayMap.put("hlog_sdk_ver", Long.valueOf(taskStatisicsBean.hlog_sdk_ver));
        arrayMap.put("h_file_size", Long.valueOf(taskStatisicsBean.h_file_size));
        arrayMap.put("free_space", Long.valueOf(taskStatisicsBean.free_space));
        arrayMap.put("h_status", Integer.valueOf(taskStatisicsBean.h_status));
        arrayMap.put("h_error_code", Integer.valueOf(taskStatisicsBean.h_error_code));
        arrayMap.put("h_error_msg", taskStatisicsBean.h_error_msg);
        return arrayMap;
    }

    public final void d(z4l z4lVar) {
        this.a = z4lVar;
        Context contextA = z4lVar.a();
        this.b = contextA;
        contextA.getPackageName();
        this.e = true;
        try {
            if (a()) {
                try {
                    try {
                        TrackApi.I((Application) z4lVar.a(), new TrackApi.b.C0598b(TrackApiHelper.INSTANCE.getRegion()).c(this.c.C()).b(true).a());
                        TrackApi.q(126900L).A(new TrackApi.b.a(u85.a(f), u85.a(g)).a());
                        qpn.a(z4lVar.a(), 126900L).c(new b());
                        this.d = true;
                        Log.e("StatisticsManager", "a.尝试使用统计上报库v3[com.oplus.nearx:track]失败:数据未成功上报，库未接入");
                    } catch (NoClassDefFoundError unused) {
                        this.d = false;
                        Log.e("StatisticsManager", "a.尝试使用统计上报库v3[com.oplus.nearx:track]失败:数据未成功上报，库未接入");
                    }
                } catch (Throwable th) {
                    Log.w("StatisticsManager", "[nearx:track]数据初始化失败", th);
                    Log.e("StatisticsManager", "a.尝试使用统计上报库v3[com.oplus.nearx:track]失败:数据未成功上报，库未接入");
                }
            }
        } catch (Throwable th2) {
            Log.e("StatisticsManager", "a.尝试使用统计上报库v3[com.oplus.nearx:track]失败:数据未成功上报，库未接入");
            throw th2;
        }
    }

    public void e(Context context, String str, TaskStatisicsBean taskStatisicsBean) {
        if (taskStatisicsBean == null) {
            return;
        }
        if (!this.e) {
            d(this.a);
        }
        if (this.d) {
            try {
                TaskStatisicsBean.fillExtraData(context, taskStatisicsBean);
                TrackApi.q(126900L).J("event_log", str, b(taskStatisicsBean));
                Log.d("StatisticsManager", "reportStatistic, " + taskStatisicsBean);
            } catch (NoClassDefFoundError e) {
                Log.e("StatisticsManager", e.toString());
            } catch (Throwable th) {
                Log.e("StatisticsManager", th.toString());
            }
        }
    }
}
