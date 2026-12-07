package sl;

import android.os.Build;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.base.oplus.RegionUtils;
import com.oplus.aiunit.vision.bgi;
import com.oplus.aiunit.vision.brc;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.td1;
import com.oplus.aiunit.vision.tye;
import com.oplus.aiunit.vision.v9k;
import com.oplus.aiunit.vision.xim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes10.dex */
public class e extends td1 {
    public static String c = "-1";

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RegionUtils.AccountRegion.values().length];
            a = iArr;
            try {
                iArr[RegionUtils.AccountRegion.EU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RegionUtils.AccountRegion.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RegionUtils.AccountRegion.US.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static /* synthetic */ Response m(Interceptor.Chain chain) {
        String packageName = jf8.a().getPackageName();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = bgi.a(jCurrentTimeMillis, "heytap-health-international", "10ef8268", "/weather/fusion/data/v1", packageName);
        Map<String, String> mapN = n(String.valueOf(jCurrentTimeMillis), packageName);
        Request request = chain.request();
        Headers headers = request.headers();
        return chain.proceed(request.newBuilder().url(request.url().newBuilder().addQueryParameter("appId", "heytap-health-international").addQueryParameter("authCode", strA).build()).headers(headers.newBuilder().addAll(Headers.of(mapN)).build()).build());
    }

    public static Map<String, String> n(String str, String str2) {
        String strS;
        String str3;
        HashMap map = new HashMap();
        map.put("timeStamp", str);
        map.put("pkgName", str2);
        map.put("authType", "3");
        if (xim.E()) {
            strS = xim.j();
            str3 = xim.o() + "";
        } else {
            strS = xim.s(jf8.a());
            str3 = UserGoalInfo.DEVICE_CONSUMPTION_GOAL_DEFAULT;
        }
        map.put("versionName", strS);
        map.put("versionCode", str3);
        String str4 = c;
        map.put("mcc", str4);
        map.put("mnc", str4);
        map.put("lac", String.valueOf(0));
        map.put(CmcdConfiguration.KEY_CONTENT_ID, String.valueOf(0));
        map.put(CmcdConfiguration.KEY_SESSION_ID, String.valueOf(0));
        map.put("nid", String.valueOf(0));
        map.put("bid", String.valueOf(0));
        map.put("pcba", "");
        map.put("oaid", "");
        map.put("vaid", "");
        map.put(DBTableConstants.UserBoundDeviceTable.IMEI, c);
        map.put("model", Build.MODEL);
        o(map);
        return map;
    }

    public static void o(Map<String, String> map) {
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            String key = next.getKey();
            String value = next.getValue();
            if (key == null) {
                it.remove();
            } else if (value == null) {
                map.put(key, "");
            }
            f2b.o("WeatherProducer", "key:" + key + "    value:" + value);
        }
    }

    @Override // com.oplus.aiunit.vision.td1
    public String b() {
        int i = a.a[nl0.b(v9k.a()).ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? "https://weather-api-sg.allawnos.com" : "https://weather-api-us.allawnos.com" : "https://weather-api-in.allawnos.com" : "https://weather-api-eu.allawnos.com";
    }

    @Override // com.oplus.aiunit.vision.td1
    public List<Interceptor> d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new tye());
        arrayList.add(new brc());
        arrayList.add(new Interceptor() { // from class: com.oplus.aiunit.vision.mep
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                return sl.e.m(chain);
            }
        });
        return arrayList;
    }
}
