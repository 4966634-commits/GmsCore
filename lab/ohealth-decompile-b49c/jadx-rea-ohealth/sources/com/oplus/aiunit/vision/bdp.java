package com.oplus.aiunit.vision;

import androidx.media3.session.MediaSessionService;
import com.google.gson.Gson;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.weather.cache.LRUCache;
import com.heytap.weather.constant.BusinessConstants$RequestMethodEnum;
import com.heytap.weather.constant.BusinessConstants$SdkReturnCode;
import com.heytap.weather.exception.CustomWeatherSdkException;
import com.heytap.weather.utils.BusinessHttpRequest;
import com.heytap.weather.vo.DataExpiredVO;
import com.heytap.weather.vo.LocalCallStatisticsVO;
import com.heytap.weather.vo.MethodUrlParamsVO;
import com.heytap.weather.vo.MethodVO;
import com.heytap.weather.vo.ParamVO;
import com.heytap.weather.vo.WeatherVO;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import okhttp3.ResponseBody;

/* loaded from: classes7.dex */
public class bdp {
    public static Map<String, LRUCache> n = new HashMap(3);
    public static List<LocalCallStatisticsVO> o = new ArrayList(20);
    public final String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public Boolean g;
    public Map<String, String> h;
    public z7c i;
    public q4i j;
    public BusinessHttpRequest k;
    public Exception l = null;
    public Exception m = null;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            while (true) {
                try {
                    Thread.sleep(3600000L);
                } catch (InterruptedException e) {
                    bdp.this.l = new CustomWeatherSdkException("Thread sleep error", e);
                }
                if (System.currentTimeMillis() - bdp.this.i.b() > bdp.this.i.a()) {
                    try {
                        bdp.this.i.h(bdp.this.m());
                        bdp.this.i.g(System.currentTimeMillis());
                    } catch (Exception e2) {
                        bdp.this.l = e2;
                    }
                }
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ String i;

        public b(String str) {
            this.i = str;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            while (!"v1".equals(bdp.this.j.d())) {
                try {
                    Thread.sleep(MediaSessionService.DEFAULT_FOREGROUND_SERVICE_TIMEOUT_MS);
                } catch (InterruptedException e) {
                    bdp.this.m = new CustomWeatherSdkException("Thread sleep error", e);
                }
                if (System.currentTimeMillis() - bdp.this.j.b() > bdp.this.j.a()) {
                    try {
                        bdp.this.j.h(bdp.this.p(this.i));
                        bdp.this.j.g(System.currentTimeMillis());
                    } catch (Exception e2) {
                        bdp.this.m = e2;
                    }
                }
            }
        }
    }

    public bdp(String str, String str2, String str3, String str4, String str5, Boolean bool, Map<String, String> map) throws Exception {
        this.b = str;
        this.c = str2;
        this.e = str4;
        str3 = str3 != null ? sv.a(str3) : str3;
        this.d = str3;
        this.h = map;
        this.f = str5;
        this.g = bool;
        this.a = dao.h(bool, str5);
        this.i = z7c.c();
        this.j = q4i.c();
        this.k = BusinessHttpRequest.getInstance();
        s(str3, str4);
    }

    public final Boolean g(String str, Map<String, Object> map, MethodUrlParamsVO methodUrlParamsVO) throws Exception {
        Boolean bool = Boolean.FALSE;
        if (str != null && str.length() != 0) {
            List<MethodUrlParamsVO> methodUrlParamsVOS = n().getMethodUrlParamsVOS();
            if (!methodUrlParamsVOS.isEmpty()) {
                for (MethodUrlParamsVO methodUrlParamsVO2 : methodUrlParamsVOS) {
                    if (str.equals(methodUrlParamsVO2.getMethod())) {
                        Boolean bool2 = Boolean.TRUE;
                        List<ParamVO> paramVOS = methodUrlParamsVO2.getParamVOS();
                        if (!paramVOS.isEmpty()) {
                            for (ParamVO paramVO : paramVOS) {
                                String name = paramVO.getName();
                                if (paramVO.getRequired().booleanValue() && (map == null || map.isEmpty() || !map.containsKey(name))) {
                                    bool2 = Boolean.FALSE;
                                }
                            }
                        }
                        methodUrlParamsVO.setMethod(methodUrlParamsVO2.getMethod());
                        methodUrlParamsVO.setPath(methodUrlParamsVO2.getPath());
                        methodUrlParamsVO.setParamVOS(methodUrlParamsVO2.getParamVOS());
                        return bool2;
                    }
                }
            }
        }
        return bool;
    }

    public final Object h(String str, String str2, Map<String, Object> map) {
        if (!n.containsKey(str)) {
            return null;
        }
        LRUCache lRUCache = n.get(str);
        if (!lRUCache.c(str2).booleanValue()) {
            return null;
        }
        DataExpiredVO dataExpiredVO = (DataExpiredVO) lRUCache.b(str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - dataExpiredVO.getCreateTime() >= l(str) * 1000) {
            return null;
        }
        Object object = dataExpiredVO.getObject();
        LocalCallStatisticsVO localCallStatisticsVO = new LocalCallStatisticsVO(str, map, jCurrentTimeMillis);
        List<LocalCallStatisticsVO> list = o;
        if (list != null && list.size() < 20) {
            o.add(localCallStatisticsVO);
        }
        return object;
    }

    public final void i(Map<String, Object> map) throws Exception {
        if (map == null || map.isEmpty()) {
            return;
        }
        String str = (String) map.get("longitude");
        if (str != null) {
            map.put("longitude", sv.a(str));
        }
        String str2 = (String) map.get("latitude");
        if (str2 != null) {
            map.put("latitude", sv.a(str2));
        }
        String str3 = (String) map.get(DBTableConstants.UserBoundDeviceTable.IMEI);
        if (str3 != null) {
            map.put(DBTableConstants.UserBoundDeviceTable.IMEI, sv.a(str3));
        }
        String str4 = (String) map.get("vaid");
        if (str4 != null) {
            map.put("vaid", sv.a(str4));
        }
        String str5 = (String) map.get("oaid");
        if (str5 != null) {
            map.put("oaid", sv.a(str5));
        }
    }

    public final Object j(String str, Map<String, Object> map, MethodUrlParamsVO methodUrlParamsVO, long j, long j2) throws Exception {
        i(map);
        String str2 = this.a;
        String strO = o();
        String path = methodUrlParamsVO.getPath();
        BusinessConstants$RequestMethodEnum businessConstants$RequestMethodEnum = BusinessConstants$RequestMethodEnum.WEATHERDATA;
        if (businessConstants$RequestMethodEnum.getValue().equals(str)) {
            map.put("protocal", strO);
        }
        List<LocalCallStatisticsVO> list = o;
        byte[] bArrA = (list == null || list.size() <= 0) ? null : ob8.a(new Gson().toJson(o).getBytes());
        Map<String, String> mapK = k();
        mapK.put("encryptFlag", "2");
        mapK.put("authType", "2");
        ResponseBody sdkData = this.k.getSdkData(str2, path, this.b, this.c, map, bArrA, j, j2, mapK, this.e);
        String strB = (BusinessConstants$RequestMethodEnum.LOCATION.getValue().equals(str) || businessConstants$RequestMethodEnum.getValue().equals(str) || BusinessConstants$RequestMethodEnum.HOTCITY.getValue().equals(str)) ? ob8.b(sdkData.bytes(), "UTF-8") : sdkData.string();
        sdkData.close();
        return strB;
    }

    public final Map<String, String> k() {
        Map<String, String> map = this.h;
        String str = this.d;
        if (str != null) {
            map.put("oid", str);
        }
        String str2 = this.e;
        if (str2 != null) {
            map.put("pkg", str2);
        }
        return map;
    }

    public final long l(String str) {
        MethodVO methodVOD;
        List<MethodUrlParamsVO> methodUrlParamsVOS;
        long jLongValue = 0;
        if (str != null && !"".equals(str) && (methodVOD = this.i.d()) != null && (methodUrlParamsVOS = methodVOD.getMethodUrlParamsVOS()) != null && !methodUrlParamsVOS.isEmpty()) {
            for (MethodUrlParamsVO methodUrlParamsVO : methodUrlParamsVOS) {
                if (str.equals(methodUrlParamsVO.getMethod()) && methodUrlParamsVO.getCacheExpired() != null) {
                    jLongValue = methodUrlParamsVO.getCacheExpired().longValue();
                }
            }
        }
        return jLongValue;
    }

    public final MethodVO m() throws Exception {
        String str = this.a;
        HashMap map = new HashMap();
        map.put("authType", "2");
        return (MethodVO) new Gson().fromJson((String) this.k.getSdkData(str, "/weather/methods/v0/sdk", map, this.e), MethodVO.class);
    }

    public final MethodVO n() throws Exception {
        if (this.i.f().booleanValue()) {
            throw new CustomWeatherSdkException("call error,can not find methods，please call init method first");
        }
        return this.i.d();
    }

    public final String o() throws Exception {
        if (this.j.f().booleanValue()) {
            throw new CustomWeatherSdkException("call error,can not find data version，please call init method first");
        }
        return this.j.d();
    }

    public final String p(String str) throws Exception {
        return "v1";
    }

    public WeatherVO q(String str, Map<String, Object> map) throws Exception {
        return r(str, map, 0L, 0L);
    }

    public WeatherVO r(String str, Map<String, Object> map, long j, long j2) throws Exception {
        String str2;
        bdp bdpVar;
        MethodUrlParamsVO methodUrlParamsVO = new MethodUrlParamsVO();
        if (!g(str, map, methodUrlParamsVO).booleanValue()) {
            throw new IllegalArgumentException("call fail ,method or paramsMap error! method=" + str + ",paramsMap=" + map.toString());
        }
        x(str, map);
        if (map != null) {
            str2 = str + map.toString();
        } else {
            str2 = str;
        }
        Object objH = h(str, str2, map);
        if (objH != null) {
            bdpVar = this;
        } else {
            if (k().get("osVersion") == null) {
                throw new CustomWeatherSdkException("header osVersion can not be null");
            }
            Object objJ = j(str, map, methodUrlParamsVO, j, j2);
            bdpVar = this;
            bdpVar.y(str, str2, objJ);
            objH = objJ;
        }
        return bdpVar.w(objH);
    }

    public final void s(String str, String str2) throws Exception {
        if (str == null || str.equals("")) {
            throw new IllegalArgumentException("init fail ,imei can not be empty!");
        }
        if (str2 == null || str2.equals("")) {
            throw new IllegalArgumentException("init fail ,pkgName can not be empty!");
        }
        u();
        t();
        v(str);
    }

    public final void t() {
        List<MethodUrlParamsVO> methodUrlParamsVOS;
        Long cacheExpired;
        MethodVO methodVOD = this.i.d();
        if (methodVOD == null || (methodUrlParamsVOS = methodVOD.getMethodUrlParamsVOS()) == null || methodUrlParamsVOS.isEmpty()) {
            return;
        }
        for (MethodUrlParamsVO methodUrlParamsVO : methodUrlParamsVOS) {
            String method = methodUrlParamsVO.getMethod();
            if (!n.containsKey(method) && (cacheExpired = methodUrlParamsVO.getCacheExpired()) != null && cacheExpired.longValue() > 0) {
                n.put(method, new LRUCache(10));
            }
        }
    }

    public final void u() throws Exception {
        if (this.i.f().booleanValue()) {
            this.i.h(m());
            new Thread(new a()).start();
        }
    }

    public final void v(String str) throws Exception {
        if (this.j.f().booleanValue()) {
            this.j.h(p(str));
            new Thread(new b(str)).start();
        }
    }

    public final WeatherVO w(Object obj) {
        Exception exc;
        Exception exc2;
        WeatherVO weatherVO = new WeatherVO();
        weatherVO.setSdkReturnCode(BusinessConstants$SdkReturnCode.SUCCESS);
        weatherVO.setObject(obj);
        if (this.i.e().booleanValue() && (exc2 = this.l) != null) {
            weatherVO.setException(exc2);
            this.l = null;
            weatherVO.setSdkReturnCode(BusinessConstants$SdkReturnCode.UPDATEMETHODERROR);
        }
        if (this.j.e().booleanValue() && (exc = this.m) != null) {
            weatherVO.setException(exc);
            this.m = null;
            weatherVO.setSdkReturnCode(BusinessConstants$SdkReturnCode.UPDATEVERSIONERROR);
        }
        return weatherVO;
    }

    public final void x(String str, Map<String, Object> map) throws Exception {
        if (BusinessConstants$RequestMethodEnum.LOCATION.getValue().equals(str)) {
            String str2 = (String) map.get("longitude");
            String str3 = (String) map.get("latitude");
            double d = Double.parseDouble(str2);
            double d2 = Double.parseDouble(str3);
            DecimalFormat decimalFormat = new DecimalFormat("#.000", new DecimalFormatSymbols(Locale.US));
            String str4 = decimalFormat.format(d);
            String str5 = decimalFormat.format(d2);
            map.put("longitude", str4);
            map.put("latitude", str5);
        }
    }

    public final void y(String str, String str2, Object obj) {
        if (n.containsKey(str)) {
            n.get(str).d(str2, new DataExpiredVO(obj, System.currentTimeMillis()));
        }
    }
}
