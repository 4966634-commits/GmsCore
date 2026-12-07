package com.oplus.aiunit.vision;

import android.net.SSLSessionCache;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.utils.Logger;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/ted;", "Lcom/oplus/aiunit/vision/tb1;", "", "appId", "Lcom/oplus/aiunit/vision/drn;", "trackRequest", "<init>", "(JLcom/oplus/aiunit/vision/drn;)V", "Lcom/oplus/aiunit/vision/ern;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/ern;", "", "d", "()V", "Lokhttp3/Request$Builder;", "c", "Lokhttp3/Request$Builder;", "requestBuilder", "g", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class ted extends tb1 {
    public static boolean e;
    public static final OkHttpClient f;

    /* renamed from: c, reason: from kotlin metadata */
    public final Request.Builder requestBuilder;

    /* renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0 == true ? 1 : 0);
    public static boolean d = true;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\tR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/ted$a;", "", "<init>", "()V", "Landroid/net/SSLSessionCache;", "b", "()Landroid/net/SSLSessionCache;", "", "isHttpDnsEnvImpl", "Z", "isSupportOkHttpDns", "Lokhttp3/OkHttpClient;", "kotlin.jvm.PlatformType", "okhttpClient", "Lokhttp3/OkHttpClient;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.ted$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        public final SSLSessionCache b() {
            Object objM4889constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(new SSLSessionCache(pf8.m.c().getDir("track_sslcache", 0)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = null;
            }
            return (SSLSessionCache) objM4889constructorimpl;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        SSLSocketFactory socketFactory = null;
        boolean z = true;
        try {
            shj.b.a();
        } catch (Throwable unused) {
            z = false;
        }
        e = z;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        je0.d dVar = je0.d.a;
        X509TrustManager x509TrustManagerB = dVar.b();
        SSLSocketFactory sSLSocketFactoryA = x509TrustManagerB != null ? dVar.a(x509TrustManagerB, INSTANCE.b()) : null;
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        if (sSLContext != null) {
            sSLContext.init(null, null, null);
        } else {
            sSLContext = null;
        }
        if (x509TrustManagerB != null) {
            if (sSLSocketFactoryA != null) {
                socketFactory = sSLSocketFactoryA;
            } else if (sSLContext != null) {
                socketFactory = sSLContext.getSocketFactory();
            }
            if (socketFactory != null) {
                builder.sslSocketFactory(socketFactory, x509TrustManagerB);
            }
        }
        if (d && e) {
            builder.dns(new ued());
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        f = builder.writeTimeout(10000L, timeUnit).readTimeout(10000L, timeUnit).connectTimeout(10000L, timeUnit).addInterceptor(new bb3()).build();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ted(long j, @NotNull TrackRequest trackRequest) {
        super(j, trackRequest);
        Intrinsics.checkParameterIsNotNull(trackRequest, "trackRequest");
        this.requestBuilder = new Request.Builder();
    }

    @Override // com.oplus.aiunit.vision.sx9
    @NotNull
    public TrackResponse a() {
        Request requestBuild;
        try {
            URL urlB = b();
            Logger.b(upn.b(), "RequestNet_OKHttp", "requestUrl=[" + urlB + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            d();
            if (Intrinsics.areEqual(getTrackRequest().getRequestMethod(), ShareTarget.METHOD_POST)) {
                Request.Builder builderUrl = this.requestBuilder.url(urlB);
                byte[] body = getTrackRequest().getBody();
                if (body != null) {
                    builderUrl.post(RequestBody.create((MediaType) null, body));
                }
                requestBuild = builderUrl.build();
                Intrinsics.checkExpressionValueIsNotNull(requestBuild, "requestBuilder.url(url).…                }.build()");
            } else {
                requestBuild = this.requestBuilder.url(urlB).get().build();
                Intrinsics.checkExpressionValueIsNotNull(requestBuild, "requestBuilder.url(url).get().build()");
            }
            Response responseExecute = f.newCall(requestBuild).execute();
            ResponseBody responseBodyBody = responseExecute.body();
            byte[] bArrBytes = responseBodyBody != null ? responseBodyBody.bytes() : null;
            ResponseBody responseBodyBody2 = responseExecute.body();
            Long lValueOf = responseBodyBody2 != null ? Long.valueOf(responseBodyBody2.getContentLength()) : null;
            Map<String, List<String>> multimap = responseExecute.headers().toMultimap();
            Intrinsics.checkExpressionValueIsNotNull(multimap, "response.headers().toMultimap()");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, List<String>> entry : multimap.entrySet()) {
                List<String> value = entry.getValue();
                if (!(value == null || value.isEmpty())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                Object key = entry2.getKey();
                Object value2 = entry2.getValue();
                Intrinsics.checkExpressionValueIsNotNull(value2, "it.value");
                arrayList.add(TuplesKt.to(key, CollectionsKt.joinToString$default((Iterable) value2, null, null, null, 0, null, null, 63, null)));
            }
            Map mutableMap = MapsKt.toMutableMap(MapsKt.toMap(arrayList));
            int iCode = responseExecute.code();
            String strMessage = responseExecute.message();
            Intrinsics.checkExpressionValueIsNotNull(strMessage, "response.message()");
            if (bArrBytes == null) {
                bArrBytes = new byte[0];
            }
            return new TrackResponse(iCode, strMessage, mutableMap, bArrBytes, lValueOf != null ? lValueOf.longValue() : 0L, getTrackRequest().b());
        } catch (Exception e2) {
            Logger.d(upn.b(), "OkHttpClientNetwork", "Request error " + e2 + ", url = " + getTrackRequest().getUrl(), null, null, 12, null);
            String message = e2.getMessage();
            if (message == null) {
                message = "";
            }
            return new TrackResponse(400, message, new LinkedHashMap(), new byte[0], 0L, getTrackRequest().b());
        }
    }

    public void d() {
        for (Map.Entry<String, String> entry : getTrackRequest().c().entrySet()) {
            this.requestBuilder.addHeader(entry.getKey(), entry.getValue());
        }
        Request.Builder builder = this.requestBuilder;
        String sign = getTrackRequest().getSign();
        if (sign == null) {
            sign = "";
        }
        builder.addHeader("sign", sign);
    }
}
