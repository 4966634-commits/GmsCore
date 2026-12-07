package com.heytap.nearx.net;

import androidx.browser.trusted.sharing.ShareTarget;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import com.oplus.aiunit.vision.bfd;
import com.oplus.aiunit.vision.qv9;
import com.oplus.aiunit.vision.sv9;
import com.oplus.aiunit.vision.y22;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00052\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/heytap/nearx/net/ICloudHttpClient;", "", "Lcom/oplus/aiunit/vision/qv9;", "request", "Lcom/oplus/aiunit/vision/sv9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/qv9;)Lcom/oplus/aiunit/vision/sv9;", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public interface ICloudHttpClient {

    /* renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/heytap/nearx/net/ICloudHttpClient$Companion;", "", "<init>", "()V", "Lcom/heytap/nearx/net/ICloudHttpClient;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/nearx/net/ICloudHttpClient;", "()Lcom/heytap/nearx/net/ICloudHttpClient;", "DEFAULT", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        public static final /* synthetic */ Companion b = new Companion();

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public static final ICloudHttpClient DEFAULT = new ICloudHttpClient() { // from class: com.heytap.nearx.net.ICloudHttpClient$Companion$DEFAULT$1
            @Override // com.heytap.nearx.net.ICloudHttpClient
            @NotNull
            public sv9 a(@NotNull qv9 request) throws IOException {
                List<String> value;
                Intrinsics.checkParameterIsNotNull(request, "request");
                try {
                    String url = request.getUrl();
                    String str = StringsKt.contains$default((CharSequence) url, (CharSequence) "?", false, 2, (Object) null) ? SmartXAxisRenderer.STR : "?";
                    for (Map.Entry<String, String> entry : request.d().entrySet()) {
                        url = url + str + entry.getKey() + '=' + entry.getValue();
                        str = SmartXAxisRenderer.STR;
                    }
                    URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
                    if (uRLConnectionOpenConnection == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.net.HttpURLConnection");
                    }
                    final HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
                    int iIntValue = ((Number) request.a("OKHTTP_CONNECT_TIME_OUT")).intValue();
                    if (iIntValue > 0) {
                        httpURLConnection.setConnectTimeout(iIntValue);
                    }
                    int iIntValue2 = ((Number) request.a("OKHTTP_READ_TIME_OUT")).intValue();
                    if (iIntValue2 > 0) {
                        httpURLConnection.setReadTimeout(iIntValue2);
                    }
                    for (Map.Entry<String, String> entry2 : request.c().entrySet()) {
                        httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
                    }
                    httpURLConnection.connect();
                    InputStream inputStream = httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    Intrinsics.checkExpressionValueIsNotNull(inputStream, "if (connection.responseC…eam\n                    }");
                    y22 y22VarD = bfd.d(bfd.j(inputStream));
                    final byte[] bArrS = y22VarD.s();
                    y22VarD.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    String responseMessage = httpURLConnection.getResponseMessage();
                    Intrinsics.checkExpressionValueIsNotNull(responseMessage, "connection.responseMessage");
                    Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                    Intrinsics.checkExpressionValueIsNotNull(headerFields, "connection.headerFields");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, List<String>> entry3 : headerFields.entrySet()) {
                        if (entry3.getKey() != null && (value = entry3.getValue()) != null && !value.isEmpty()) {
                            linkedHashMap.put(entry3.getKey(), entry3.getValue());
                        }
                    }
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                        Object key = entry4.getKey();
                        if (key == null) {
                            Intrinsics.throwNpe();
                        }
                        Object value2 = entry4.getValue();
                        Intrinsics.checkExpressionValueIsNotNull(value2, "it.value");
                        arrayList.add(TuplesKt.to(key, CollectionsKt.joinToString$default((Iterable) value2, null, null, null, 0, null, null, 63, null)));
                    }
                    return new sv9(responseCode, responseMessage, MapsKt.toMutableMap(MapsKt.toMap(arrayList)), new Function0<byte[]>() { // from class: com.heytap.nearx.net.ICloudHttpClient$Companion$DEFAULT$1$sendRequest$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final byte[] invoke() {
                            return bArrS;
                        }
                    }, new Function0<Long>() { // from class: com.heytap.nearx.net.ICloudHttpClient$Companion$DEFAULT$1$sendRequest$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Long invoke() {
                            return Long.valueOf(invoke2());
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final long invoke2() {
                            return httpURLConnection.getContentLength();
                        }
                    }, request.b());
                } catch (Exception e) {
                    return new sv9(400, String.valueOf(e), new ConcurrentHashMap(), new Function0<byte[]>() { // from class: com.heytap.nearx.net.ICloudHttpClient$Companion$DEFAULT$1$sendRequest$6
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final byte[] invoke() {
                            return new byte[0];
                        }
                    }, new Function0<Long>() { // from class: com.heytap.nearx.net.ICloudHttpClient$Companion$DEFAULT$1$sendRequest$7
                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final long invoke2() {
                            return 0L;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Long invoke() {
                            return Long.valueOf(invoke2());
                        }
                    }, request.b());
                }
            }
        };

        @NotNull
        public final ICloudHttpClient a() {
            return DEFAULT;
        }
    }

    @NotNull
    sv9 a(@NotNull qv9 request);
}
