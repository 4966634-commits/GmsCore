package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.IntentFilter;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.log.brd.KitBrdcast;
import com.heytap.log.dto.TraceConfigDto;
import com.heytap.log.kit.init.SalvageManager;
import com.heytap.mspsdk.exception.MspSdkException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class rla {
    public static String j = "strategy_kit";
    public static String k = "strategy_prev_time_kit";
    public static long l = 1000;
    public static volatile rla m;
    public n13 a;
    public KitBrdcast c;
    public Context g;
    public boolean b = false;
    public boolean d = false;
    public boolean e = false;
    public AtomicBoolean f = new AtomicBoolean(false);
    public Map<String, com.heytap.log.a> h = new ConcurrentHashMap();
    public final AtomicBoolean i = new AtomicBoolean(false);

    public class a implements Runnable {
        public final /* synthetic */ Context i;
        public final /* synthetic */ String j;

        public a(Context context, String str) {
            this.i = context;
            this.j = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (rla.this.j(this.i, this.j)) {
                rla.l("HLog_KitStrategyHelper", "reQueryKitConfig: found match in Settings and local task not exists, calling syncConfigs");
                if (rla.this.D(this.i)) {
                    rla.this.H(this.i);
                    return;
                } else {
                    rla.this.I(this.i, this.j);
                    return;
                }
            }
            if (rla.this.A(this.i)) {
                rla.l("HLog_KitStrategyHelper", "reQueryKitConfig: IPC allowed, calling syncConfigs");
                if (rla.this.D(this.i)) {
                    rla.this.H(this.i);
                } else {
                    rla.this.I(this.i, this.j);
                }
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Context i;

        public b(Context context) {
            this.i = context;
        }

        @Override // java.lang.Runnable
        public void run() throws MspSdkException {
            Context context = this.i;
            if (context == null) {
                return;
            }
            SalvageManager.queryConfig(context, "");
            if (rla.this.z()) {
                SalvageManager.syncSalvageTask(this.i, "");
            }
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ Context i;
        public final /* synthetic */ String j;

        public c(Context context, String str) {
            this.i = context;
            this.j = str;
        }

        @Override // java.lang.Runnable
        public void run() throws MspSdkException {
            Context context = this.i;
            if (context == null) {
                return;
            }
            SalvageManager.queryConfig(context, this.j);
            if (rla.this.z()) {
                SalvageManager.syncSalvageTask(this.i, this.j);
            }
        }
    }

    public class d implements uv4<Boolean> {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.uv4
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Boolean bool) {
            rla.l("HLog_KitStrategyHelper", "changeSdkModeWithMspCrash : " + bool);
            rla.this.e = bool.booleanValue();
        }
    }

    public static boolean i() {
        return true;
    }

    public static n13 k(String str) {
        n13 n13Var;
        n13 n13Var2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            n13Var = new n13();
            try {
                n13Var.a = jSONObject.optInt("salvageModel");
                n13Var.b = jSONObject.optLong("sdkSyncCfgIntervalSec");
                n13Var.c = jSONObject.optLong("minkitVersion");
                n13Var.d = jSONObject.optLong("minSdkVersion");
            } catch (JSONException e) {
                e = e;
                n13Var2 = n13Var;
                Log.e("HLog_KitStrategyHelper", e.toString());
                n13Var = n13Var2;
                l("HLog_KitStrategyHelper", "convStrategyJsonToEntity : " + str);
                return n13Var;
            }
        } catch (JSONException e2) {
            e = e2;
        }
        l("HLog_KitStrategyHelper", "convStrategyJsonToEntity : " + str);
        return n13Var;
    }

    public static void l(String str, String str2) {
        if (ll0.p()) {
            Log.d(str, str2);
        }
    }

    public static void m(String str) {
        l("HLog_KitStrategyHelper", "doSynKitStrategyConfig : " + str);
        try {
            if (TextUtils.isEmpty(str) || !i() || k(str) == null) {
                return;
            }
            cnh.a().n(j, str);
        } catch (Throwable unused) {
        }
    }

    public static void n(String str) {
        l("HLog_KitStrategyHelper", "doSynKitTaskConfigs : " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            List<TraceConfigDto> listC = wlm.c(str);
            if (listC == null || listC.isEmpty()) {
                return;
            }
            wlm.i(listC);
            cnh.a().j("effort", 2);
            r().p(str);
        } catch (Throwable unused) {
        }
    }

    public static rla r() {
        if (m == null) {
            synchronized (rla.class) {
                try {
                    if (m == null) {
                        m = new rla();
                    }
                } finally {
                }
            }
        }
        return m;
    }

    public boolean A(Context context) {
        try {
            int kitVersionCode = SalvageManager.getKitVersionCode(context);
            if (kitVersionCode > 0 && kitVersionCode < 10140) {
                l("HLog_KitStrategyHelper", "isKitIpcAllowed: old version kit (" + kitVersionCode + "), use SP rate limiting");
                return x("old logic");
            }
            l("HLog_KitStrategyHelper", "isKitIpcAllowed: new version kit (" + kitVersionCode + "), use Settings rate limiting");
            long jG = G(context, "hlog_kit_last_start_ts", -1L);
            long jG2 = G(context, "hlog_kit_start_interval_ms", -1L);
            l("HLog_KitStrategyHelper", "isKitIpcAllowed lastStartTs=" + jG + ", intervalMs=" + jG2);
            if (jG > 0 && jG2 > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - jG;
                l("HLog_KitStrategyHelper", "isKitIpcAllowed duration=" + jCurrentTimeMillis);
                return jCurrentTimeMillis >= jG2;
            }
            l("HLog_KitStrategyHelper", "isKitIpcAllowed: Settings not configured, fallback to SP");
            return x("fallback");
        } catch (Throwable th) {
            l("HLog_KitStrategyHelper", "isKitIpcAllowed error: " + th);
            return true;
        }
    }

    public final String B(Context context) {
        try {
            return Settings.System.getString(context.getContentResolver(), "hlog_salvage_config");
        } catch (Throwable th) {
            l("HLog_KitStrategyHelper", "Failed to read salvage config from Settings: " + th);
            return "";
        }
    }

    public final n13 C() {
        n13 n13VarK;
        String strG = cnh.a().g(j);
        l("HLog_KitStrategyHelper", "loadStrategyEntity : " + strG);
        return (TextUtils.isEmpty(strG) || (n13VarK = k(strG)) == null) ? new n13() : n13VarK;
    }

    public final boolean D(Context context) {
        return SalvageManager.mspCanSupportService(context);
    }

    public void E(String str, String str2) {
        try {
            if (z()) {
                SalvageManager.raiseUploadTask(this.g, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public void F(Context context, String str) {
        try {
            if (!this.i.get()) {
                l("HLog_KitStrategyHelper", "reQueryKitConfig : intance not initial .");
            } else if (y()) {
                zbn.a(new a(context, str));
            } else {
                l("HLog_KitStrategyHelper", "reQueryKitConfig : can not support kit!");
            }
        } catch (Throwable unused) {
        }
    }

    public final long G(Context context, String str, long j2) {
        try {
            String string = Settings.System.getString(context.getContentResolver(), str);
            return TextUtils.isEmpty(string) ? j2 : Long.parseLong(string);
        } catch (Throwable th) {
            l("HLog_KitStrategyHelper", "readSettingsLong error, key=" + str + " e=" + th);
            return j2;
        }
    }

    public final void H(Context context) {
        zbn.a(new b(context));
    }

    public final void I(Context context, String str) {
        zbn.a(new c(context, str));
    }

    public final void J(Context context) {
        SalvageManager.changeSdkModeWithMspCrash(context, new d());
    }

    public void f(String str, com.heytap.log.a aVar) {
        Map<String, com.heytap.log.a> map = this.h;
        if (map != null) {
            try {
                map.remove(str);
                this.h.put(str, aVar);
            } catch (Throwable unused) {
            }
        }
    }

    public final boolean g(Context context) {
        try {
            if (!i()) {
                return false;
            }
            boolean zA = tz1.a();
            boolean zQ = ll0.q();
            boolean zIsSupportHLogKit = SalvageManager.isSupportHLogKit(context);
            boolean z = !zQ && zA && zIsSupportHLogKit;
            l("HLog_KitStrategyHelper", "canAccessKit : " + z + " isOversea : " + zQ + " isHomeBrand : " + zA + " isKitSupport : " + zIsSupportHLogKit);
            if (!z || this.f.get()) {
                return z;
            }
            o(ll0.c());
            return z;
        } catch (Exception e) {
            Log.e("HLog_KitStrategyHelper", "canAccessKit exception : " + e);
            return false;
        }
    }

    public final boolean h(Context context) {
        if (this.b) {
            l("HLog_KitStrategyHelper", "KitStrategyHelper canUseKitMode : 当前是模拟SDK模式");
            return false;
        }
        boolean zU = y() ? u(context) : false;
        l("HLog_KitStrategyHelper", "useKitMode : " + zU);
        if (zU && !this.f.get()) {
            o(ll0.c());
        }
        return zU;
    }

    public final boolean j(Context context, String str) {
        try {
            String strB = B(context);
            l("HLog_KitStrategyHelper", "checkSimplifiedConfigMatch: settings -> " + strB);
            if (TextUtils.isEmpty(strB)) {
                return false;
            }
            String packageName = context != null ? context.getPackageName() : "";
            if (TextUtils.isEmpty(packageName)) {
                return false;
            }
            JSONArray jSONArray = new JSONArray(strB);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("tracePkg", "");
                    String strOptString2 = jSONObjectOptJSONObject.optString(DataCollection.BUSINESS, "");
                    long jOptLong = jSONObjectOptJSONObject.optLong("traceId", -1L);
                    boolean zEquals = !TextUtils.isEmpty(strOptString) ? strOptString.equals(packageName) : false;
                    boolean zEquals2 = (TextUtils.isEmpty(str) || TextUtils.isEmpty(strOptString2)) ? true : str.equals(strOptString2);
                    if (zEquals && zEquals2) {
                        if (jOptLong > 0) {
                            if (TextUtils.isEmpty(strOptString2)) {
                                strOptString2 = str;
                            }
                            if (!v(jOptLong, strOptString2)) {
                                l("HLog_KitStrategyHelper", "checkSimplifiedConfigMatch: found match and local task not exists, pkg=" + packageName + ", business=" + strOptString2 + ", traceId=" + jOptLong);
                                return true;
                            }
                            l("HLog_KitStrategyHelper", "checkSimplifiedConfigMatch: found match but local task exists, traceId=" + jOptLong + ", pkg=" + packageName + ", business=" + strOptString2);
                        } else {
                            l("HLog_KitStrategyHelper", "checkSimplifiedConfigMatch: found match but traceId is invalid, traceId=" + jOptLong + ", pkg=" + packageName + ", business=" + str);
                        }
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            l("HLog_KitStrategyHelper", "checkSimplifiedConfigMatch error: " + th);
            return false;
        }
    }

    public final void o(Context context) {
        if (context == null) {
            Log.e("HLog_KitStrategyHelper", "注册广播失败");
            return;
        }
        if (i() && !this.f.get()) {
            this.f.compareAndSet(false, true);
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.heytap.log.brd.action.HLOG_FLUSH");
                intentFilter.addAction("com.heytap.log.brd.action.HLOG_STRATEGY");
                intentFilter.addAction("com.heytap.log.brd.action.SYNC_HLOG_TASK");
                KitBrdcast kitBrdcast = new KitBrdcast();
                this.c = kitBrdcast;
                context.registerReceiver(kitBrdcast, intentFilter, 4);
            } catch (Exception e) {
                Log.e("HLog_KitStrategyHelper", "注册广播失败 e : " + e.toString());
            }
        }
    }

    public final void p(String str) {
        Map<String, com.heytap.log.a> map;
        try {
            if (TextUtils.isEmpty(str) || (map = this.h) == null || map.isEmpty()) {
                return;
            }
            for (Map.Entry<String, com.heytap.log.a> entry : this.h.entrySet()) {
                String key = entry.getKey();
                l("HLog_KitStrategyHelper", "flushConfigEffot business: " + key);
                com.heytap.log.a value = entry.getValue();
                if (value != null && value.q() != null && !TextUtils.isEmpty(key) && str.contains(key)) {
                    l("HLog_KitStrategyHelper", "flushConfigEffot ready to flush business: " + key);
                    value.q().j();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public n13 q() {
        n13 n13VarC = C();
        this.a = n13VarC;
        return n13VarC;
    }

    public com.heytap.log.a s(String str) {
        Map<String, com.heytap.log.a> map;
        if (TextUtils.isEmpty(str) || (map = this.h) == null || !map.containsKey(str)) {
            return null;
        }
        return this.h.get(str);
    }

    public n13 t() {
        if (this.a == null) {
            this.a = C();
        }
        return this.a;
    }

    public boolean u(Context context) {
        long j2 = t().d;
        long kitVersionCode = SalvageManager.getKitVersionCode(context);
        long j3 = t().c;
        l("HLog_KitStrategyHelper", "localSdkVer: 1140 localKitVer : " + kitVersionCode + " remoteKitVer: " + kitVersionCode + " minSdkVer: " + j2 + " minKitVerCode : " + j3 + " salvageModel : " + t().a);
        if (1140 >= j2 && kitVersionCode >= j3) {
            StringBuilder sb = new StringBuilder();
            sb.append("++++getStrategyMode result : ");
            sb.append(t().a != 0);
            l("HLog_KitStrategyHelper", sb.toString());
            if (t().a != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean v(long j2, String str) {
        if (j2 <= 0) {
            return false;
        }
        try {
            com.heytap.log.a aVarS = s(str);
            if (aVarS == null || aVarS.q() == null || aVarS.q().i(j2) == null) {
                return false;
            }
            l("HLog_KitStrategyHelper", "hasLocalTaskByTraceId: found local task, traceId=" + j2 + ", business=" + str);
            return true;
        } catch (Throwable th) {
            l("HLog_KitStrategyHelper", "hasLocalTaskByTraceId error: " + th);
            return false;
        }
    }

    public void w(Context context) {
        if (context == null) {
            throw new IllegalStateException("kit initial failure : logger is null !");
        }
        if (this.i.get()) {
            return;
        }
        this.i.compareAndSet(false, true);
        this.g = context;
        this.e = g(context);
        if (y()) {
            J(context);
            SalvageManager.init(context);
            this.d = h(context);
            StringBuilder sb = new StringBuilder();
            sb.append("KitStrategyHelper canUseKitMode : ");
            sb.append(this.d ? "当前KIT模式" : "当前SDK模式");
            l("HLog_KitStrategyHelper", sb.toString());
        }
    }

    public final boolean x(String str) {
        long jF = cnh.a().f(k, 0L);
        long j2 = t().b;
        l("HLog_KitStrategyHelper", "isAllowedBySp[" + str + "]: prevTime=" + jF + ", intervalSec=" + j2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j2 <= 0 || jF <= 0) {
            cnh.a().l(k, jCurrentTimeMillis);
            l("HLog_KitStrategyHelper", "isAllowedBySp[" + str + "]: updated prevTime=" + jCurrentTimeMillis);
            return true;
        }
        long j3 = j2 * l;
        long j4 = jCurrentTimeMillis - jF;
        l("HLog_KitStrategyHelper", "isAllowedBySp[" + str + "]: duration=" + j4 + ", intervalMs=" + j3);
        boolean z = j4 >= j3;
        if (z) {
            cnh.a().l(k, jCurrentTimeMillis);
            l("HLog_KitStrategyHelper", "isAllowedBySp[" + str + "]: updated prevTime=" + jCurrentTimeMillis);
        }
        return z;
    }

    public boolean y() {
        return this.e && !h66.h();
    }

    public boolean z() {
        return this.d && !h66.h();
    }
}
