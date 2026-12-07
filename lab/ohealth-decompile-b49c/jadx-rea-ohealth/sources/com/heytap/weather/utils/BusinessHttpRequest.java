package com.heytap.weather.utils;

import com.google.gson.Gson;
import com.heytap.weather.exception.CustomWeatherSdkException;
import com.oplus.aiunit.vision.dao;
import com.oplus.aiunit.vision.m3h;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes7.dex */
public class BusinessHttpRequest {
    private static final long DEFAULT_CONNECT_TIMEOUT_MS = 10000;
    private static final long DEFAULT_READ_TIMEOUT_MS = 10000;
    private static boolean debug = false;
    private static final BusinessHttpRequest instance = new BusinessHttpRequest();
    private final String appId = "sdk-weather";
    private OkHttpClient httpClient;

    private BusinessHttpRequest() {
        init();
    }

    private Request createDataRequest(String str, String str2) {
        Request.Builder builder = new Request.Builder();
        builder.url(HttpUrl.parse(str + str2).newBuilder().build());
        return builder.build();
    }

    private Request createDataRequestByPost(String str, String str2, String str3, String str4, Map<String, Object> map, byte[] bArr, Map<String, String> map2, String str5) {
        Request.Builder builder = new Request.Builder();
        HttpUrl.Builder builderNewBuilder = HttpUrl.parse(str + str2).newBuilder();
        String strGenerateAuthCode = generateAuthCode(str2, str3, map2, str5);
        builderNewBuilder.addQueryParameter("appId", str3);
        builderNewBuilder.addQueryParameter("authCode", strGenerateAuthCode);
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), new Gson().toJson(map));
        builder.url(builderNewBuilder.build());
        if (map2 != null && !map2.isEmpty()) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value != null) {
                    builder.addHeader(key, value);
                }
            }
        }
        builder.post(requestBodyCreate);
        return builder.build();
    }

    private Request createLiteWeatherDataRequestByPost(String str, String str2, Map<String, String> map, Map<String, Object> map2, String str3) {
        HttpUrl.Builder builderNewBuilder = HttpUrl.parse(str + "/weather/lightData").newBuilder();
        String strGenerateAuthCode = generateAuthCode("/weather/lightData", str2, map, str3);
        builderNewBuilder.addQueryParameter("appId", str2);
        builderNewBuilder.addQueryParameter("authCode", strGenerateAuthCode);
        Request.Builder builder = new Request.Builder();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value != null) {
                    builder.addHeader(key, value);
                }
            }
        }
        return builder.url(builderNewBuilder.build()).post(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), new Gson().toJson(map2))).build();
    }

    private Request createMethodRequest(String str, String str2, Map<String, String> map, String str3) {
        Request.Builder builder = new Request.Builder();
        HttpUrl.Builder builderNewBuilder = HttpUrl.parse(generateUrl(str, str2)).newBuilder();
        String strGenerateAuthCode = generateAuthCode(str2, "sdk-weather", map, str3);
        builderNewBuilder.addQueryParameter("appId", "sdk-weather");
        builderNewBuilder.addQueryParameter("authCode", strGenerateAuthCode);
        builder.url(builderNewBuilder.build());
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value != null) {
                    builder.addHeader(key, value);
                }
            }
        }
        return builder.build();
    }

    private Request createRainfallDataRequestByPost(String str, String str2, String str3, Map<String, String> map, Map<String, String> map2, String str4) {
        HttpUrl.Builder builderNewBuilder = HttpUrl.parse(str + str2).newBuilder();
        String strGenerateAuthCode = generateAuthCode(str2, str3, map, str4);
        builderNewBuilder.addQueryParameter("appId", str3);
        builderNewBuilder.addQueryParameter("authCode", strGenerateAuthCode);
        Request.Builder builder = new Request.Builder();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value != null) {
                    builder.addHeader(key, value);
                }
            }
        }
        if (debug) {
            System.out.println("降水预报url:" + builderNewBuilder.build());
            System.out.println("降水预报req:" + map2);
        }
        return builder.url(builderNewBuilder.build()).post(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), new Gson().toJson(map2))).build();
    }

    private String generateAuthCode(String str, String str2, Map<String, String> map, String str3) {
        String str4 = (System.currentTimeMillis() / 1000) + "";
        map.put("timeStamp", str4);
        map.put("pkgName", str3);
        return dao.l(str4 + str2 + str + dao.l(str3));
    }

    private String generateUrl(String str, String str2) {
        return str + str2;
    }

    public static BusinessHttpRequest getInstance() {
        return instance;
    }

    public String getIndexAdData(String str, String str2, String str3, Map map, Map map2) throws Exception {
        Request requestCreateDataRequestByPost = createDataRequestByPost(str, str2, str3, map, map2, (String) map.get("pkgName"));
        try {
            Response responseExecute = this.httpClient.newCall(requestCreateDataRequestByPost).execute();
            int iCode = responseExecute.code();
            String strString = responseExecute.body().string();
            responseExecute.body().close();
            if (200 == iCode) {
                return strString;
            }
            throw new CustomWeatherSdkException(requestCreateDataRequestByPost.toString() + "\nhttpcode:" + iCode + "\nbody:" + strString);
        } catch (IOException e) {
            throw new CustomWeatherSdkException(requestCreateDataRequestByPost.toString(), e);
        }
    }

    public String getRainfallData(String str, String str2, String str3, Map<String, String> map, Map<String, String> map2) throws Exception {
        Request requestCreateRainfallDataRequestByPost = createRainfallDataRequestByPost(str, str2, str3, map, map2, map.get("pkgName"));
        try {
            Response responseExecute = this.httpClient.newCall(requestCreateRainfallDataRequestByPost).execute();
            int iCode = responseExecute.code();
            String strString = responseExecute.body().string();
            responseExecute.body().close();
            if (debug) {
                System.out.println("降水预报resp code:" + iCode + " resp:" + strString);
            }
            if (200 == iCode) {
                return strString;
            }
            throw new CustomWeatherSdkException(requestCreateRainfallDataRequestByPost.toString() + "\nhttpcode:" + iCode + "\nbody:" + strString);
        } catch (IOException e) {
            throw new CustomWeatherSdkException(requestCreateRainfallDataRequestByPost.toString(), e);
        }
    }

    public ResponseBody getSdkData(String str, String str2, String str3, String str4, Map<String, Object> map, byte[] bArr, long j, long j2, Map<String, String> map2, String str5) throws Exception {
        Request requestCreateDataRequestByPost = createDataRequestByPost(str, str2, str3, str4, map, bArr, map2, str5);
        if (j > 0) {
            this.httpClient = this.httpClient.newBuilder().readTimeout(j, TimeUnit.MILLISECONDS).build();
        }
        if (j2 > 0) {
            this.httpClient = this.httpClient.newBuilder().connectTimeout(j2, TimeUnit.MILLISECONDS).build();
        }
        try {
            Response responseExecute = this.httpClient.newCall(requestCreateDataRequestByPost).execute();
            int iCode = responseExecute.code();
            if (200 == iCode) {
                return responseExecute.body();
            }
            throw new CustomWeatherSdkException(requestCreateDataRequestByPost.toString() + "\nhttpcode:" + iCode + "\nhost:" + str + "\npath:" + str2 + "\nstringStringMap:" + map);
        } catch (IOException e) {
            throw new CustomWeatherSdkException(requestCreateDataRequestByPost.toString(), e);
        }
    }

    public String getWeatherLightData(String str, String str2, Map<String, String> map, Map<String, Object> map2) throws Exception {
        Request requestCreateLiteWeatherDataRequestByPost = createLiteWeatherDataRequestByPost(str, str2, map, map2, map.get("pkgName"));
        try {
            Response responseExecute = this.httpClient.newCall(requestCreateLiteWeatherDataRequestByPost).execute();
            int iCode = responseExecute.code();
            String strString = responseExecute.body().string();
            responseExecute.body().close();
            if (200 == iCode) {
                return strString;
            }
            throw new CustomWeatherSdkException(requestCreateLiteWeatherDataRequestByPost.toString() + "\nhttpcode:" + iCode + "\nbody:" + strString);
        } catch (IOException e) {
            throw new CustomWeatherSdkException(requestCreateLiteWeatherDataRequestByPost.toString(), e);
        }
    }

    public void init() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.httpClient = builder.connectTimeout(10000L, timeUnit).readTimeout(10000L, timeUnit).followRedirects(true).addInterceptor(new m3h()).build();
    }

    public ResponseBody getSdkData(String str, String str2, long j, long j2) throws Exception {
        Request requestCreateDataRequest = createDataRequest(str, str2);
        if (j > 0) {
            this.httpClient = this.httpClient.newBuilder().readTimeout(j, TimeUnit.MILLISECONDS).build();
        }
        if (j2 > 0) {
            this.httpClient = this.httpClient.newBuilder().connectTimeout(j2, TimeUnit.MILLISECONDS).build();
        }
        try {
            Response responseExecute = this.httpClient.newCall(requestCreateDataRequest).execute();
            int iCode = responseExecute.code();
            if (200 == iCode) {
                return responseExecute.body();
            }
            throw new CustomWeatherSdkException(requestCreateDataRequest.toString() + "\nhttpcode:" + iCode + "\nhost:" + str + "\npath:" + str2);
        } catch (IOException e) {
            throw new CustomWeatherSdkException(requestCreateDataRequest.toString(), e);
        }
    }

    public Object getSdkData(String str, String str2, Map<String, String> map, String str3) throws Exception {
        Request requestCreateMethodRequest = createMethodRequest(str, str2, map, str3);
        try {
            Response responseExecute = this.httpClient.newCall(requestCreateMethodRequest).execute();
            int iCode = responseExecute.code();
            String strString = responseExecute.body().string();
            responseExecute.body().close();
            if (200 == iCode) {
                return strString;
            }
            throw new CustomWeatherSdkException(requestCreateMethodRequest.toString() + "\nhttpcode:" + iCode + "\nbody:" + strString);
        } catch (IOException e) {
            throw new CustomWeatherSdkException(requestCreateMethodRequest.toString(), e);
        }
    }

    private Request createDataRequestByPost(String str, String str2, String str3, Map<String, String> map, Map<String, String> map2, String str4) {
        HttpUrl.Builder builderNewBuilder = HttpUrl.parse(str + "/weather/ad/indexAdData").newBuilder();
        String strGenerateAuthCode = generateAuthCode("/weather/ad/indexAdData", str2, map, str4);
        builderNewBuilder.addQueryParameter("appId", str2);
        builderNewBuilder.addQueryParameter("authCode", strGenerateAuthCode);
        Request.Builder builder = new Request.Builder();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value != null) {
                    builder.addHeader(key, value);
                }
            }
        }
        return builder.url(builderNewBuilder.build()).post(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), new Gson().toJson(map2))).build();
    }
}
