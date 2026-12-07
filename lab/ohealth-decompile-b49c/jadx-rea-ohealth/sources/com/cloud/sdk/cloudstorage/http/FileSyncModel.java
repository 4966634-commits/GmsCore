package com.cloud.sdk.cloudstorage.http;

import com.cloud.sdk.cloudstorage.api.EapHttpClient;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.cloud.sdk.cloudstorage.internal.ICancelHandler;
import com.cloud.sdk.cloudstorage.internal.ICompletionHandler;
import com.cloud.sdk.cloudstorage.utils.OcsLog;
import com.heytap.health.dataShare.StravaActivity;
import com.platform.account.webview.constant.Constants;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001(B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\"\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J6\u0010\u001b\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J<\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00042\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040%2\u0006\u0010&\u001a\u00020'2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/cloud/sdk/cloudstorage/http/FileSyncModel;", "", "()V", "ContentTypeHeader", "", "FormMime", "JsonMime", "RESPONSE_CODE_LIMIT", "", "TAG", "TextMime", "streamMime", "getContentLength", "", "response", "Lokhttp3/Response;", "getHeaders", "", "getResponseMime", "onFailed", "", "request", "Lokhttp3/Request;", "e", "Ljava/io/IOException;", "completeHandler", "Lcom/cloud/sdk/cloudstorage/internal/ICompletionHandler;", "onResult", IpInfo.COLUMN_IP, "duration", "isAuthExpired", "", "postFile", "responseTag", "Lcom/cloud/sdk/cloudstorage/http/FileSyncModel$ResponseTag;", Constants.KEY_WEB_URL, "headers", "", "requestBody", "Lokhttp3/RequestBody;", "ResponseTag", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes9.dex */
public final class FileSyncModel {

    @NotNull
    public static final String ContentTypeHeader = "Content-Type";

    @NotNull
    public static final String FormMime = "application/x-www-form-urlencoded";

    @NotNull
    public static final FileSyncModel INSTANCE = new FileSyncModel();

    @NotNull
    public static final String JsonMime = "application/json";
    private static final int RESPONSE_CODE_LIMIT = 300;
    private static final String TAG = "FileSyncModel";

    @NotNull
    public static final String TextMime = "text/plain";

    @NotNull
    public static final String streamMime = "application/octet-stream";

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\u0004R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/cloud/sdk/cloudstorage/http/FileSyncModel$ResponseTag;", "", "filePath", "", "(Ljava/lang/String;)V", "getFilePath", "()Ljava/lang/String;", "mDuration", "", "getMDuration", "()J", "setMDuration", "(J)V", "mIp", "getMIp", "setMIp", "mIsAuthExpired", "", "getMIsAuthExpired", "()Z", "setMIsAuthExpired", "(Z)V", "cloud_storage_sdk_release"}, k = 1, mv = {1, 4, 2})
    public static final class ResponseTag {

        @NotNull
        private final String filePath;
        private long mDuration;

        @Nullable
        private String mIp;
        private boolean mIsAuthExpired;

        public ResponseTag(@NotNull String filePath) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            this.filePath = filePath;
            this.mIp = "";
        }

        @NotNull
        public final String getFilePath() {
            return this.filePath;
        }

        public final long getMDuration() {
            return this.mDuration;
        }

        @Nullable
        public final String getMIp() {
            return this.mIp;
        }

        public final boolean getMIsAuthExpired() {
            return this.mIsAuthExpired;
        }

        public final void setMDuration(long j) {
            this.mDuration = j;
        }

        public final void setMIp(@Nullable String str) {
            this.mIp = str;
        }

        public final void setMIsAuthExpired(boolean z) {
            this.mIsAuthExpired = z;
        }
    }

    private FileSyncModel() {
    }

    private final long getContentLength(Response response) {
        try {
            RequestBody requestBodyBody = response.request().body();
            if (requestBodyBody != null) {
                return requestBodyBody.contentLength();
            }
            return 0L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    private final Map<String, String> getHeaders(Response response) {
        Headers headers = response.headers();
        HashMap map = new HashMap();
        map.put(HttpHeaders.DOWNLOAD_CTX, headers.get(HttpHeaders.DOWNLOAD_CTX));
        map.put(HttpHeaders.CLOUD_KEY_HEADER_CRC32, headers.get(HttpHeaders.CLOUD_KEY_HEADER_CRC32));
        map.put(HttpHeaders.BLOCK_MISS, headers.get(HttpHeaders.BLOCK_MISS));
        if (headers.get(HttpHeaders.SERVER_TIME) != null && headers.get(HttpHeaders.LEVEL) != null) {
            map.put(HttpHeaders.SERVER_TIME, headers.get(HttpHeaders.SERVER_TIME));
            map.put(HttpHeaders.LEVEL, headers.get(HttpHeaders.LEVEL));
        }
        return map;
    }

    private final String getResponseMime(Response response) {
        MediaType mediaType;
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null || (mediaType = responseBodyBody.get$contentType()) == null) {
            return "";
        }
        return mediaType.type() + "/" + mediaType.subtype();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFailed(Request request, IOException e, ICompletionHandler completeHandler) {
        String message = e.getMessage();
        int i = e instanceof ICancelHandler.CancellationException ? -7 : e instanceof UnknownHostException ? -1003 : (message == null || message.length() == 0 || !(StringsKt.indexOf$default((CharSequence) message, "Broken pipe", 0, false, 6, (Object) null) == 0 || StringsKt.indexOf$default((CharSequence) message, "Connection reset", 0, false, 6, (Object) null) == 0)) ? e instanceof SocketTimeoutException ? -1001 : e instanceof ConnectException ? ResponseInfo.CannotConnectToHost : e instanceof ConfigException ? ResponseInfo.ConfigException : -1 : ResponseInfo.NetworkConnectionLost;
        HttpUrl httpUrlUrl = request.url();
        final ResponseInfo responseInfo = new ResponseInfo(i, new HashMap(), null, httpUrlUrl.host(), httpUrlUrl.encodedPath(), "", httpUrlUrl.port(), 0L, 0L, e.getMessage());
        if (completeHandler != null) {
            OcsLog.INSTANCE.e(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onFailed.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "onFailed info = " + responseInfo;
                }
            });
            completeHandler.complete(new ErrorInfo(ErrorInfo.UPLOAD_ERROR_HTTP_REQUEST, responseInfo), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0261 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0150  */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, com.cloud.sdk.cloudstorage.http.ResponseInfo] */
    /* JADX WARN: Type inference failed for: r11v3, types: [T, com.cloud.sdk.cloudstorage.http.ResponseInfo] */
    /* JADX WARN: Type inference failed for: r11v4, types: [T, com.cloud.sdk.cloudstorage.http.ResponseInfo] */
    /* JADX WARN: Type inference failed for: r16v3, types: [T, com.cloud.sdk.cloudstorage.http.ResponseInfo] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onResult(final Response response, String ip, long duration, boolean isAuthExpired, ICompletionHandler completeHandler) {
        String str;
        byte[] bArrBytes;
        String str2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String message;
        Charset charset;
        String strOptString;
        str = "null body";
        if (response == null) {
            final String str3 = "response == null.";
            OcsLog.INSTANCE.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "onResult(): " + str3;
                }
            });
            if (completeHandler != null) {
                completeHandler.complete(new ErrorInfo(ErrorInfo.UPLOAD_ERROR_HTTP_REQUEST, "response == null."), null);
                Unit unit = Unit.INSTANCE;
                return;
            }
            return;
        }
        OcsLog.INSTANCE.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "onResult() response = " + response;
            }
        });
        int iCode = response.code();
        HttpUrl httpUrlUrl = response.request().url();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        try {
            try {
                try {
                    ResponseBody responseBodyBody = response.body();
                    bArrBytes = responseBodyBody != null ? responseBodyBody.bytes() : null;
                    if (iCode == 403 && isAuthExpired) {
                        iCode = -9;
                    }
                    if (!Intrinsics.areEqual(getResponseMime(response), JsonMime) || bArrBytes == null) {
                        if (response.code() == 200 || response.code() == 206) {
                            str = null;
                        } else if (bArrBytes != null) {
                            Charset charset2 = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(charset2, "StandardCharsets.UTF_8");
                            str = new String(bArrBytes, charset2);
                        }
                        str2 = !Intrinsics.areEqual(getResponseMime(response), JsonMime) ? "getResponseMime(response).equals(JsonMime) is false." : str;
                        jSONObject = null;
                    } else {
                        try {
                            charset = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(charset, "StandardCharsets.UTF_8");
                            String str4 = new String(bArrBytes, charset);
                            jSONObject2 = str4.length() == 0 ? new JSONObject() : new JSONObject(str4);
                        } catch (Exception e) {
                            e = e;
                            jSONObject2 = null;
                        }
                        try {
                        } catch (Exception e2) {
                            e = e2;
                            message = response.code() < 300 ? e.getMessage() : null;
                            str2 = message;
                            jSONObject = jSONObject2;
                            objectRef.element = new ResponseInfo(iCode, getHeaders(response), jSONObject, httpUrlUrl.host(), httpUrlUrl.encodedPath(), ip, httpUrlUrl.port(), duration, getContentLength(response), str2);
                            OcsLog ocsLog = OcsLog.INSTANCE;
                            ocsLog.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.5
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                @NotNull
                                public final String invoke() {
                                    return "ResponseInfo Request url:" + response.request().url();
                                }
                            });
                            ocsLog.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.6
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                @NotNull
                                public final String invoke() {
                                    return "ResponseInfo Request headers:" + response.request().headers();
                                }
                            });
                            ocsLog.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.7
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                @NotNull
                                public final String invoke() {
                                    return "ResponseInfo Request body:" + response.request().body();
                                }
                            });
                            ocsLog.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.8
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                @NotNull
                                public final String invoke() {
                                    return "ResponseInfo created in onResult, status code:" + ((ResponseInfo) objectRef.element);
                                }
                            });
                            if (completeHandler == null) {
                            }
                        }
                        if (response.code() == 200 || response.code() == 206) {
                            int iOptInt = jSONObject2.optInt("code");
                            if (iOptInt != 200) {
                                strOptString = jSONObject2.optString("errmsg");
                                iCode = iOptInt;
                            } else {
                                strOptString = null;
                            }
                            jSONObject = jSONObject2;
                            str2 = strOptString;
                        } else {
                            Intrinsics.checkNotNullExpressionValue(charset, "StandardCharsets.UTF_8");
                            message = jSONObject2.optString(StravaActivity.ERROR, new String(bArrBytes, charset));
                            str2 = message;
                            jSONObject = jSONObject2;
                        }
                    }
                    objectRef.element = new ResponseInfo(iCode, getHeaders(response), jSONObject, httpUrlUrl.host(), httpUrlUrl.encodedPath(), ip, httpUrlUrl.port(), duration, getContentLength(response), str2);
                    OcsLog ocsLog2 = OcsLog.INSTANCE;
                    ocsLog2.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.5
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "ResponseInfo Request url:" + response.request().url();
                        }
                    });
                    ocsLog2.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.6
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "ResponseInfo Request headers:" + response.request().headers();
                        }
                    });
                    ocsLog2.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.7
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "ResponseInfo Request body:" + response.request().body();
                        }
                    });
                    ocsLog2.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.8
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "ResponseInfo created in onResult, status code:" + ((ResponseInfo) objectRef.element);
                        }
                    });
                } catch (IOException e3) {
                    OcsLog ocsLog3 = OcsLog.INSTANCE;
                    ocsLog3.e(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "onResult response exception:" + e3;
                        }
                    });
                    String message2 = e3.getMessage();
                    int i = (iCode == 403 && isAuthExpired) ? -9 : iCode;
                    Intrinsics.areEqual(getResponseMime(response), JsonMime);
                    objectRef.element = new ResponseInfo(i, getHeaders(response), null, httpUrlUrl.host(), httpUrlUrl.encodedPath(), ip, httpUrlUrl.port(), duration, getContentLength(response), !Intrinsics.areEqual(getResponseMime(response), JsonMime) ? "getResponseMime(response).equals(JsonMime) is false." : (response.code() == 200 || response.code() == 206) ? message2 : "null body");
                    ocsLog3.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.5
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "ResponseInfo Request url:" + response.request().url();
                        }
                    });
                    ocsLog3.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.6
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "ResponseInfo Request headers:" + response.request().headers();
                        }
                    });
                    ocsLog3.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.7
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "ResponseInfo Request body:" + response.request().body();
                        }
                    });
                    ocsLog3.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.8
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "ResponseInfo created in onResult, status code:" + ((ResponseInfo) objectRef.element);
                        }
                    });
                    if (completeHandler == null) {
                        return;
                    }
                    completeHandler.complete((ResponseInfo) objectRef.element, null);
                    Unit unit2 = Unit.INSTANCE;
                }
            } catch (IllegalStateException e4) {
                OcsLog ocsLog4 = OcsLog.INSTANCE;
                ocsLog4.e(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "onResult response exception:" + e4;
                    }
                });
                String message3 = e4.getMessage();
                int i2 = (iCode == 403 && isAuthExpired) ? -9 : iCode;
                Intrinsics.areEqual(getResponseMime(response), JsonMime);
                objectRef.element = new ResponseInfo(i2, getHeaders(response), null, httpUrlUrl.host(), httpUrlUrl.encodedPath(), ip, httpUrlUrl.port(), duration, getContentLength(response), !Intrinsics.areEqual(getResponseMime(response), JsonMime) ? "getResponseMime(response).equals(JsonMime) is false." : (response.code() == 200 || response.code() == 206) ? message3 : "null body");
                ocsLog4.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.5
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "ResponseInfo Request url:" + response.request().url();
                    }
                });
                ocsLog4.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.6
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "ResponseInfo Request headers:" + response.request().headers();
                    }
                });
                ocsLog4.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.7
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "ResponseInfo Request body:" + response.request().body();
                    }
                });
                ocsLog4.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.8
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "ResponseInfo created in onResult, status code:" + ((ResponseInfo) objectRef.element);
                    }
                });
                if (completeHandler == null) {
                    return;
                }
                completeHandler.complete((ResponseInfo) objectRef.element, null);
                Unit unit22 = Unit.INSTANCE;
            }
            if (completeHandler == null) {
                completeHandler.complete((ResponseInfo) objectRef.element, bArrBytes);
                Unit unit222 = Unit.INSTANCE;
            }
        } catch (Throwable th) {
            int i3 = (iCode == 403 && isAuthExpired) ? -9 : iCode;
            Intrinsics.areEqual(getResponseMime(response), JsonMime);
            objectRef.element = new ResponseInfo(i3, getHeaders(response), null, httpUrlUrl.host(), httpUrlUrl.encodedPath(), ip, httpUrlUrl.port(), duration, getContentLength(response), !Intrinsics.areEqual(getResponseMime(response), JsonMime) ? "getResponseMime(response).equals(JsonMime) is false." : (response.code() == 200 || response.code() == 206) ? null : "null body");
            OcsLog ocsLog5 = OcsLog.INSTANCE;
            ocsLog5.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.5
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "ResponseInfo Request url:" + response.request().url();
                }
            });
            ocsLog5.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.6
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "ResponseInfo Request headers:" + response.request().headers();
                }
            });
            ocsLog5.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.7
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "ResponseInfo Request body:" + response.request().body();
                }
            });
            ocsLog5.d(TAG, new Function0<String>() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel.onResult.8
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "ResponseInfo created in onResult, status code:" + ((ResponseInfo) objectRef.element);
                }
            });
            if (completeHandler != null) {
                completeHandler.complete((ResponseInfo) objectRef.element, null);
                Unit unit3 = Unit.INSTANCE;
            }
            throw th;
        }
    }

    public final void postFile(@NotNull ResponseTag responseTag, @NotNull String url, @NotNull Map<String, String> headers, @NotNull RequestBody requestBody, @Nullable final ICompletionHandler completeHandler) {
        Intrinsics.checkNotNullParameter(responseTag, "responseTag");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        final Request requestBuild = new Request.Builder().tag(responseTag).url(url).headers(Headers.INSTANCE.of(headers)).post(requestBody).build();
        EapHttpClient.INSTANCE.getOkHttpClient().newCall(requestBuild).enqueue(new Callback() { // from class: com.cloud.sdk.cloudstorage.http.FileSyncModel$postFile$callback$1
            @Override // okhttp3.Callback
            public void onFailure(@NotNull Call call, @NotNull IOException e) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                FileSyncModel.INSTANCE.onFailed(requestBuild, e, completeHandler);
            }

            @Override // okhttp3.Callback
            public void onResponse(@NotNull Call call, @NotNull Response response) throws IOException {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                FileSyncModel.ResponseTag responseTag2 = (FileSyncModel.ResponseTag) response.request().tag();
                FileSyncModel.INSTANCE.onResult(response, responseTag2 != null ? responseTag2.getMIp() : null, responseTag2 != null ? responseTag2.getMDuration() : 0L, responseTag2 != null ? responseTag2.getMIsAuthExpired() : false, completeHandler);
            }
        });
    }
}
