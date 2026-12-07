package com.oppo.bluetooth.btnet.bluetoothproxyserver;

import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.protobuf.ByteString;
import com.heytap.wearable.btnet.proto.HttpResponse;
import com.oplus.aiunit.vision.f2b;
import com.platform.account.webview.constant.Constants;
import java.io.Closeable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\r\u001a\u00020\u000eJ\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/oppo/bluetooth/btnet/bluetoothproxyserver/HttpRequestJob;", "", Constants.KEY_WEB_URL, "", HttpHeaders.METHOD, "", "headers", "", "requestBody", "Lokhttp3/RequestBody;", "<init>", "(Ljava/lang/String;ILjava/util/Map;Lokhttp3/RequestBody;)V", "TAG", "execute", "Lcom/heytap/wearable/btnet/proto/HttpResponse;", "safeClose", "", "closeable", "Ljava/io/Closeable;", "device_btnet_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHttpRequestJob.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpRequestJob.kt\ncom/oppo/bluetooth/btnet/bluetoothproxyserver/HttpRequestJob\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n216#2,2:99\n1869#3,2:101\n*S KotlinDebug\n*F\n+ 1 HttpRequestJob.kt\ncom/oppo/bluetooth/btnet/bluetoothproxyserver/HttpRequestJob\n*L\n46#1:99,2\n71#1:101,2\n*E\n"})
/* loaded from: classes12.dex */
public final class HttpRequestJob {

    @NotNull
    private final String TAG;

    @Nullable
    private final Map<String, String> headers;
    private final int method;

    @Nullable
    private final RequestBody requestBody;

    @NotNull
    private final String url;

    public HttpRequestJob(@NotNull String url, int i, @Nullable Map<String, String> map, @Nullable RequestBody requestBody) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.method = i;
        this.headers = map;
        this.requestBody = requestBody;
        this.TAG = "HttpRequestJob";
    }

    private final void safeClose(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                f2b.g(this.TAG, "Close error=" + th);
            }
        }
    }

    @NotNull
    public final HttpResponse execute() {
        Request.Builder builderPost;
        HttpResponse.Builder builderNewBuilder = HttpResponse.newBuilder();
        int i = this.method;
        if ((i == 2 || i == 4 || i == 9) && this.requestBody == null) {
            f2b.g(this.TAG, "Http post or put must contains request body");
            builderNewBuilder.setRspCode(3);
            HttpResponse httpResponseBuild = builderNewBuilder.build();
            Intrinsics.checkNotNullExpressionValue(httpResponseBuild, "build(...)");
            return httpResponseBuild;
        }
        Response responseExecute = null;
        try {
            Request.Builder builder = new Request.Builder();
            builder.url(this.url);
            Map<String, String> map = this.headers;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    builder.addHeader(entry.getKey(), entry.getValue());
                }
            }
            int i2 = this.method;
            if (i2 == 1) {
                builderPost = builder.get();
            } else if (i2 == 2) {
                RequestBody requestBody = this.requestBody;
                Intrinsics.checkNotNull(requestBody);
                builderPost = builder.post(requestBody);
            } else if (i2 == 3) {
                builderPost = builder.head();
            } else if (i2 == 4) {
                RequestBody requestBody2 = this.requestBody;
                Intrinsics.checkNotNull(requestBody2);
                builderPost = builder.put(requestBody2);
            } else if (i2 == 5) {
                builderPost = builder.delete(this.requestBody);
            } else {
                if (i2 != 9) {
                    f2b.g(this.TAG, "Http request method not support, method=" + i2);
                    builderNewBuilder.setRspCode(3);
                    HttpResponse httpResponseBuild2 = builderNewBuilder.build();
                    Intrinsics.checkNotNullExpressionValue(httpResponseBuild2, "build(...)");
                    return httpResponseBuild2;
                }
                RequestBody requestBody3 = this.requestBody;
                Intrinsics.checkNotNull(requestBody3);
                builderPost = builder.patch(requestBody3);
            }
            OkHttpClient.Builder builderRetryOnConnectionFailure = new OkHttpClient.Builder().retryOnConnectionFailure(true);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            responseExecute = builderRetryOnConnectionFailure.connectTimeout(20L, timeUnit).writeTimeout(20L, timeUnit).readTimeout(20L, timeUnit).build().newCall(builderPost.build()).execute();
            builderNewBuilder.setRspCode(responseExecute.code());
            for (Pair<? extends String, ? extends String> pair : responseExecute.headers()) {
                f2b.o(this.TAG, "Resp header, " + ((Object) pair.getFirst()) + zzfjs.zzaO + ((Object) pair.getSecond()));
                builderNewBuilder.putRspHeaders(pair.getFirst(), pair.getSecond());
            }
            ResponseBody responseBodyBody = responseExecute.body();
            if (responseBodyBody != null) {
                byte[] bArrBytes = responseBodyBody.bytes();
                f2b.o(this.TAG, "Read response body, size=" + bArrBytes.length);
                builderNewBuilder.setRspBody(ByteString.copyFrom(bArrBytes));
            }
        } finally {
            try {
                HttpResponse httpResponseBuild3 = builderNewBuilder.build();
                Intrinsics.checkNotNullExpressionValue(httpResponseBuild3, "build(...)");
                return httpResponseBuild3;
            } finally {
            }
        }
        HttpResponse httpResponseBuild32 = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(httpResponseBuild32, "build(...)");
        return httpResponseBuild32;
    }

    public /* synthetic */ HttpRequestJob(String str, int i, Map map, RequestBody requestBody, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 4) != 0 ? null : map, (i2 & 8) != 0 ? null : requestBody);
    }
}
