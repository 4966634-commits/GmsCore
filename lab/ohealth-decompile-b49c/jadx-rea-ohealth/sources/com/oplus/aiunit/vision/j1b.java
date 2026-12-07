package com.oplus.aiunit.vision;

import android.os.Build;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.common.ICompleteCallback;
import com.cloud.sdk.cloudstorage.common.UploadRequest;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.cloud.sdk.cloudstorage.http.ResponseInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.oaf.OAF;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u000e\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/j1b;", "", "<init>", "()V", "", "logType", "contactNum", "", "reproduceRate", "", "recentTime", DBHealthReviewPlan.DESC, "", "fileKeys", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "b", "Ljava/lang/String;", "HOST_FEEDBACK", "Lcom/cloud/sdk/cloudstorage/common/ICompleteCallback;", "c", "Lcom/cloud/sdk/cloudstorage/common/ICompleteCallback;", "getSCompleteCallback", "()Lcom/cloud/sdk/cloudstorage/common/ICompleteCallback;", "sCompleteCallback", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLogKitRepo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogKitRepo.kt\ncom/heytap/health/device/log/LogKitRepo\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,226:1\n216#2,2:227\n*S KotlinDebug\n*F\n+ 1 LogKitRepo.kt\ncom/heytap/health/device/log/LogKitRepo\n*L\n107#1:227,2\n*E\n"})
/* loaded from: classes10.dex */
public final class j1b {

    @NotNull
    public static final j1b a = new j1b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String HOST_FEEDBACK;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final ICompleteCallback sCompleteCallback;
    public static final int d;

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/j1b$a", "Lcom/cloud/sdk/cloudstorage/common/ICompleteCallback;", "Lcom/cloud/sdk/cloudstorage/common/UploadRequest;", "request", "", "resultCode", "", NotificationCompat.CATEGORY_MESSAGE, "Lcom/cloud/sdk/cloudstorage/http/ResponseInfo;", "response", "", "onComplete", "(Lcom/cloud/sdk/cloudstorage/common/UploadRequest;ILjava/lang/String;Lcom/cloud/sdk/cloudstorage/http/ResponseInfo;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements ICompleteCallback {
        @Override // com.cloud.sdk.cloudstorage.common.ICompleteCallback
        public void onComplete(UploadRequest request, int resultCode, String msg, ResponseInfo response) {
            JSONObject jSONObjectOptJSONObject;
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(response, "response");
            f2b.c("DLF.LogKitHelper", "uploadFile onComplete resultCode:" + resultCode + "(1:success), msg:" + msg + " rsp(" + response.getStatusCode() + ":" + response.getError() + ")");
            if (1 == resultCode) {
                JSONObject bodyJsonObject = response.getBodyJsonObject();
                if (bodyJsonObject != null && (jSONObjectOptJSONObject = bodyJsonObject.optJSONObject("data")) != null) {
                    jSONObjectOptJSONObject.optString("key");
                }
                f2b.c("DLF.LogKitHelper", "ICompleteCallback del -> " + new File(request.getFilePath()).delete());
            }
        }
    }

    static {
        String strE = oi.b.e();
        Intrinsics.checkNotNullExpressionValue(strE, "getLogKitPath(...)");
        HOST_FEEDBACK = strE;
        sCompleteCallback = new a();
        d = 8;
    }

    @NotNull
    public final String a(@Nullable String logType, @Nullable String contactNum, int reproduceRate, long recentTime, @Nullable String desc, @Nullable Map<String, String> fileKeys) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("userType", 0);
        jSONObject.put("createTime", System.currentTimeMillis());
        jSONObject.put("feedbackType", 2);
        jSONObject.put("errorType", "watch");
        if (fileKeys == null || fileKeys.isEmpty()) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("fileName", "no_log");
            jSONObject2.put("fileKey", "no_log");
            jSONObject2.put("fileType", 4);
            jSONObject2.put("extendContent", "");
            jSONObject2.put("localUri", "no_log");
            jSONObject2.put("fileMd5", "");
            jSONObject.put("logFile", jSONObject2);
        } else {
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<String, String> entry : fileKeys.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                JSONObject jSONObject3 = new JSONObject();
                if (jSONObject.has("logFile")) {
                    jSONObject3.put("fileName", new File(value).getName());
                    jSONObject3.put("fileKey", key);
                    jSONObject3.put("fileType", 0);
                    jSONObject3.put("extendContent", "");
                    jSONObject3.put("localUri", value);
                    jSONObject3.put("fileMd5", "");
                    jSONArray.put(jSONObject3);
                } else {
                    jSONObject3.put("fileName", new File(value).getName());
                    jSONObject3.put("fileKey", key);
                    jSONObject3.put("fileType", 4);
                    jSONObject3.put("extendContent", "");
                    jSONObject3.put("localUri", value);
                    jSONObject3.put("fileMd5", "");
                    jSONObject.put("logFile", jSONObject3);
                }
            }
            jSONObject.put("attachment", jSONArray);
        }
        jSONObject.put("description", desc);
        jSONObject.put("problemicAppVersion", xim.s(jf8.a()));
        String RELEASE = Build.VERSION.RELEASE;
        jSONObject.put("softwareVersionNo", mim.b("ro.build.version.oplusrom.confidential", mim.b("ro.build.version.oplusrom", RELEASE)));
        jSONObject.put("recentTime", recentTime);
        jSONObject.put("problemicAppSource", OAF.getSystemOAFVersion(jf8.a()));
        jSONObject.put("reproduceRate", reproduceRate);
        jSONObject.put("contactType", 1);
        jSONObject.put("contactNum", ru0.e(contactNum == null ? bm.a().getSsoid() : contactNum));
        jSONObject.put("ifTestData", 0);
        jSONObject.put("sourceType", "watch");
        f2b.c("DLF.LogKitHelper", "body: " + jSONObject);
        RequestBody.Companion companion = RequestBody.INSTANCE;
        MediaType mediaType = MediaType.INSTANCE.parse("application/json; charset=utf-8");
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        RequestBody requestBodyCreate = companion.create(mediaType, string);
        Request.Builder builder = new Request.Builder();
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        Intrinsics.checkNotNull(userDeviceInfoH);
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String model = userDeviceInfoH.getModel();
        if (model == null) {
            model = Build.MODEL;
        }
        String guid = userDeviceInfoH.getGuid();
        if (guid == null) {
            guid = xim.g();
        }
        String strE = ru0.e(guid);
        HashMap map = new HashMap();
        map.put("appId", "logKit");
        map.put("ts", strValueOf);
        map.put("openId", strE);
        map.put("brand", BRAND);
        map.put("model", model);
        builder.addHeader(FileSyncModel.ContentTypeHeader, "application/json; charset=utf-8");
        Intrinsics.checkNotNull(model);
        builder.addHeader("model", model);
        String otaVersion = userDeviceInfoH.getOtaVersion();
        Intrinsics.checkNotNullExpressionValue(otaVersion, "getOtaVersion(...)");
        builder.addHeader("otaVersion", otaVersion);
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        builder.addHeader("androidVersion", RELEASE);
        String deviceOsVersion = userDeviceInfoH.getDeviceOsVersion();
        Intrinsics.checkNotNullExpressionValue(deviceOsVersion, "getDeviceOsVersion(...)");
        builder.addHeader("osVersion", deviceOsVersion);
        builder.addHeader("appId", "logKit");
        Intrinsics.checkNotNull(strE);
        builder.addHeader("openId", strE);
        builder.addHeader("brand", BRAND);
        String strC = ru0.c(map);
        Intrinsics.checkNotNullExpressionValue(strC, "encryptPhone(...)");
        builder.addHeader("sign", strC);
        builder.addHeader("ts", strValueOf);
        builder.addHeader("appVersion", "20230801");
        Request requestBuild = builder.url(HOST_FEEDBACK).post(requestBodyCreate).build();
        OkHttpClient.Builder builder2 = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient okHttpClientBuild = builder2.callTimeout(20L, timeUnit).connectTimeout(20L, timeUnit).writeTimeout(20L, timeUnit).readTimeout(20L, timeUnit).build();
        int i = 3;
        while (true) {
            Response responseExecute = null;
            try {
                responseExecute = okHttpClientBuild.newCall(requestBuild).execute();
                f2b.c("DLF.LogKitHelper", "responseCode: " + responseExecute.code() + ", msg: " + responseExecute.message());
                ResponseBody responseBodyBody = responseExecute.body();
                if (responseExecute.code() != 200 || responseBodyBody == null) {
                    throw new RuntimeException("code:" + responseExecute.code() + ", msg:" + responseExecute.message());
                }
                String strString = responseBodyBody.string();
                f2b.c("DLF.LogKitHelper", " server response body :" + strString);
                String string2 = new JSONObject(strString).getString("data");
                if (string2 != null && string2.length() != 0 && !Intrinsics.areEqual(string2, AbstractJsonLexerKt.NULL)) {
                    responseExecute.close();
                    return string2;
                }
                try {
                    throw new RuntimeException(strString);
                } catch (Exception e) {
                    e = e;
                    i = 0;
                    try {
                        f2b.g("DLF.LogKitHelper", "post server get error: " + e);
                        i += -1;
                        if (i <= 0) {
                            throw e;
                        }
                        Thread.sleep(5000L);
                        if (responseExecute != null) {
                            responseExecute.close();
                        }
                    } catch (Throwable th) {
                        if (responseExecute != null) {
                            responseExecute.close();
                        }
                        throw th;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
    }
}
