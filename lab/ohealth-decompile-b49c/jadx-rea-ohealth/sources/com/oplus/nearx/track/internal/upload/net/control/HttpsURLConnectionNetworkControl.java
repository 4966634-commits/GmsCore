package com.oplus.nearx.track.internal.upload.net.control;

import android.net.SSLSessionCache;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.TrackRequest;
import com.oplus.aiunit.vision.TrackResponse;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.tb1;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.internal.utils.Logger;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import je0.d;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\rR\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/oplus/nearx/track/internal/upload/net/control/HttpsURLConnectionNetworkControl;", "Lcom/oplus/aiunit/vision/tb1;", "", "appId", "Lcom/oplus/aiunit/vision/drn;", "trackRequest", "<init>", "(JLcom/oplus/aiunit/vision/drn;)V", "Lcom/oplus/aiunit/vision/ern;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/ern;", "", "d", "()V", "Landroid/net/SSLSessionCache;", "e", "()Landroid/net/SSLSessionCache;", "f", "Ljavax/net/ssl/HttpsURLConnection;", "c", "Ljavax/net/ssl/HttpsURLConnection;", "connection", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class HttpsURLConnectionNetworkControl extends tb1 {

    /* renamed from: c, reason: from kotlin metadata */
    public HttpsURLConnection connection;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpsURLConnectionNetworkControl(long j, @NotNull TrackRequest trackRequest) {
        super(j, trackRequest);
        Intrinsics.checkParameterIsNotNull(trackRequest, "trackRequest");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01de A[Catch: Exception -> 0x0039, TryCatch #2 {Exception -> 0x0039, blocks: (B:3:0x0003, B:5:0x001e, B:8:0x0031, B:10:0x0035, B:13:0x003c, B:15:0x0044, B:16:0x0047, B:17:0x004a, B:19:0x0073, B:21:0x007d, B:23:0x0081, B:24:0x0084, B:25:0x0091, B:27:0x0095, B:28:0x0098, B:30:0x009d, B:32:0x00a7, B:34:0x00ad, B:35:0x00b0, B:36:0x00c0, B:38:0x00c4, B:39:0x00c7, B:41:0x00cf, B:43:0x00d3, B:44:0x00d6, B:69:0x0119, B:71:0x0120, B:72:0x0123, B:73:0x0139, B:75:0x013f, B:77:0x014b, B:79:0x0153, B:82:0x015a, B:83:0x0166, B:84:0x0177, B:86:0x017d, B:88:0x0189, B:89:0x018c, B:90:0x01ae, B:92:0x01bc, B:93:0x01bf, B:95:0x01c7, B:96:0x01ca, B:100:0x01da, B:102:0x01de, B:103:0x01e1, B:99:0x01d7, B:68:0x010e, B:46:0x00dc, B:48:0x00e0, B:49:0x00e3, B:104:0x01f2, B:105:0x01f9), top: B:116:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0120 A[Catch: Exception -> 0x0039, TryCatch #2 {Exception -> 0x0039, blocks: (B:3:0x0003, B:5:0x001e, B:8:0x0031, B:10:0x0035, B:13:0x003c, B:15:0x0044, B:16:0x0047, B:17:0x004a, B:19:0x0073, B:21:0x007d, B:23:0x0081, B:24:0x0084, B:25:0x0091, B:27:0x0095, B:28:0x0098, B:30:0x009d, B:32:0x00a7, B:34:0x00ad, B:35:0x00b0, B:36:0x00c0, B:38:0x00c4, B:39:0x00c7, B:41:0x00cf, B:43:0x00d3, B:44:0x00d6, B:69:0x0119, B:71:0x0120, B:72:0x0123, B:73:0x0139, B:75:0x013f, B:77:0x014b, B:79:0x0153, B:82:0x015a, B:83:0x0166, B:84:0x0177, B:86:0x017d, B:88:0x0189, B:89:0x018c, B:90:0x01ae, B:92:0x01bc, B:93:0x01bf, B:95:0x01c7, B:96:0x01ca, B:100:0x01da, B:102:0x01de, B:103:0x01e1, B:99:0x01d7, B:68:0x010e, B:46:0x00dc, B:48:0x00e0, B:49:0x00e3, B:104:0x01f2, B:105:0x01f9), top: B:116:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013f A[Catch: Exception -> 0x0039, TryCatch #2 {Exception -> 0x0039, blocks: (B:3:0x0003, B:5:0x001e, B:8:0x0031, B:10:0x0035, B:13:0x003c, B:15:0x0044, B:16:0x0047, B:17:0x004a, B:19:0x0073, B:21:0x007d, B:23:0x0081, B:24:0x0084, B:25:0x0091, B:27:0x0095, B:28:0x0098, B:30:0x009d, B:32:0x00a7, B:34:0x00ad, B:35:0x00b0, B:36:0x00c0, B:38:0x00c4, B:39:0x00c7, B:41:0x00cf, B:43:0x00d3, B:44:0x00d6, B:69:0x0119, B:71:0x0120, B:72:0x0123, B:73:0x0139, B:75:0x013f, B:77:0x014b, B:79:0x0153, B:82:0x015a, B:83:0x0166, B:84:0x0177, B:86:0x017d, B:88:0x0189, B:89:0x018c, B:90:0x01ae, B:92:0x01bc, B:93:0x01bf, B:95:0x01c7, B:96:0x01ca, B:100:0x01da, B:102:0x01de, B:103:0x01e1, B:99:0x01d7, B:68:0x010e, B:46:0x00dc, B:48:0x00e0, B:49:0x00e3, B:104:0x01f2, B:105:0x01f9), top: B:116:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017d A[Catch: Exception -> 0x0039, TryCatch #2 {Exception -> 0x0039, blocks: (B:3:0x0003, B:5:0x001e, B:8:0x0031, B:10:0x0035, B:13:0x003c, B:15:0x0044, B:16:0x0047, B:17:0x004a, B:19:0x0073, B:21:0x007d, B:23:0x0081, B:24:0x0084, B:25:0x0091, B:27:0x0095, B:28:0x0098, B:30:0x009d, B:32:0x00a7, B:34:0x00ad, B:35:0x00b0, B:36:0x00c0, B:38:0x00c4, B:39:0x00c7, B:41:0x00cf, B:43:0x00d3, B:44:0x00d6, B:69:0x0119, B:71:0x0120, B:72:0x0123, B:73:0x0139, B:75:0x013f, B:77:0x014b, B:79:0x0153, B:82:0x015a, B:83:0x0166, B:84:0x0177, B:86:0x017d, B:88:0x0189, B:89:0x018c, B:90:0x01ae, B:92:0x01bc, B:93:0x01bf, B:95:0x01c7, B:96:0x01ca, B:100:0x01da, B:102:0x01de, B:103:0x01e1, B:99:0x01d7, B:68:0x010e, B:46:0x00dc, B:48:0x00e0, B:49:0x00e3, B:104:0x01f2, B:105:0x01f9), top: B:116:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01bc A[Catch: Exception -> 0x0039, TryCatch #2 {Exception -> 0x0039, blocks: (B:3:0x0003, B:5:0x001e, B:8:0x0031, B:10:0x0035, B:13:0x003c, B:15:0x0044, B:16:0x0047, B:17:0x004a, B:19:0x0073, B:21:0x007d, B:23:0x0081, B:24:0x0084, B:25:0x0091, B:27:0x0095, B:28:0x0098, B:30:0x009d, B:32:0x00a7, B:34:0x00ad, B:35:0x00b0, B:36:0x00c0, B:38:0x00c4, B:39:0x00c7, B:41:0x00cf, B:43:0x00d3, B:44:0x00d6, B:69:0x0119, B:71:0x0120, B:72:0x0123, B:73:0x0139, B:75:0x013f, B:77:0x014b, B:79:0x0153, B:82:0x015a, B:83:0x0166, B:84:0x0177, B:86:0x017d, B:88:0x0189, B:89:0x018c, B:90:0x01ae, B:92:0x01bc, B:93:0x01bf, B:95:0x01c7, B:96:0x01ca, B:100:0x01da, B:102:0x01de, B:103:0x01e1, B:99:0x01d7, B:68:0x010e, B:46:0x00dc, B:48:0x00e0, B:49:0x00e3, B:104:0x01f2, B:105:0x01f9), top: B:116:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c7 A[Catch: Exception -> 0x0039, TryCatch #2 {Exception -> 0x0039, blocks: (B:3:0x0003, B:5:0x001e, B:8:0x0031, B:10:0x0035, B:13:0x003c, B:15:0x0044, B:16:0x0047, B:17:0x004a, B:19:0x0073, B:21:0x007d, B:23:0x0081, B:24:0x0084, B:25:0x0091, B:27:0x0095, B:28:0x0098, B:30:0x009d, B:32:0x00a7, B:34:0x00ad, B:35:0x00b0, B:36:0x00c0, B:38:0x00c4, B:39:0x00c7, B:41:0x00cf, B:43:0x00d3, B:44:0x00d6, B:69:0x0119, B:71:0x0120, B:72:0x0123, B:73:0x0139, B:75:0x013f, B:77:0x014b, B:79:0x0153, B:82:0x015a, B:83:0x0166, B:84:0x0177, B:86:0x017d, B:88:0x0189, B:89:0x018c, B:90:0x01ae, B:92:0x01bc, B:93:0x01bf, B:95:0x01c7, B:96:0x01ca, B:100:0x01da, B:102:0x01de, B:103:0x01e1, B:99:0x01d7, B:68:0x010e, B:46:0x00dc, B:48:0x00e0, B:49:0x00e3, B:104:0x01f2, B:105:0x01f9), top: B:116:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d7 A[Catch: Exception -> 0x0039, TryCatch #2 {Exception -> 0x0039, blocks: (B:3:0x0003, B:5:0x001e, B:8:0x0031, B:10:0x0035, B:13:0x003c, B:15:0x0044, B:16:0x0047, B:17:0x004a, B:19:0x0073, B:21:0x007d, B:23:0x0081, B:24:0x0084, B:25:0x0091, B:27:0x0095, B:28:0x0098, B:30:0x009d, B:32:0x00a7, B:34:0x00ad, B:35:0x00b0, B:36:0x00c0, B:38:0x00c4, B:39:0x00c7, B:41:0x00cf, B:43:0x00d3, B:44:0x00d6, B:69:0x0119, B:71:0x0120, B:72:0x0123, B:73:0x0139, B:75:0x013f, B:77:0x014b, B:79:0x0153, B:82:0x015a, B:83:0x0166, B:84:0x0177, B:86:0x017d, B:88:0x0189, B:89:0x018c, B:90:0x01ae, B:92:0x01bc, B:93:0x01bf, B:95:0x01c7, B:96:0x01ca, B:100:0x01da, B:102:0x01de, B:103:0x01e1, B:99:0x01d7, B:68:0x010e, B:46:0x00dc, B:48:0x00e0, B:49:0x00e3, B:104:0x01f2, B:105:0x01f9), top: B:116:0x0003 }] */
    @Override // com.oplus.aiunit.vision.sx9
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TrackResponse a() throws IOException {
        InputStream errorStream;
        Object objM4889constructorimpl;
        Object obj;
        HttpsURLConnection httpsURLConnection;
        HttpsURLConnection httpsURLConnection2;
        HttpsURLConnection httpsURLConnection3;
        List<String> value;
        byte[] body;
        try {
            f();
            URL urlB = b();
            boolean zAreEqual = Intrinsics.areEqual(getTrackRequest().getRequestMethod(), ShareTarget.METHOD_POST);
            URLConnection uRLConnectionOpenConnection = urlB.openConnection();
            if (uRLConnectionOpenConnection == null) {
                throw new TypeCastException("null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
            }
            HttpsURLConnection httpsURLConnection4 = (HttpsURLConnection) uRLConnectionOpenConnection;
            this.connection = httpsURLConnection4;
            httpsURLConnection4.setRequestMethod(getTrackRequest().getRequestMethod());
            if (zAreEqual) {
                HttpsURLConnection httpsURLConnection5 = this.connection;
                if (httpsURLConnection5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("connection");
                }
                httpsURLConnection5.setDoOutput(true);
                HttpsURLConnection httpsURLConnection6 = this.connection;
                if (httpsURLConnection6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("connection");
                }
                httpsURLConnection6.setDoInput(true);
            }
            d();
            String str = "RequestNet_HttpConnection";
            Logger.b(upn.b(), "RequestNet_HttpConnection", "requestUrl=[" + urlB + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
            Object bytes = str;
            if (zAreEqual) {
                bytes = str;
                if (getTrackRequest().getBody() != null) {
                    HttpsURLConnection httpsURLConnection7 = this.connection;
                    if (httpsURLConnection7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("connection");
                    }
                    String sign = getTrackRequest().getSign();
                    httpsURLConnection7.setRequestProperty("sign", sign);
                    bytes = sign;
                }
            }
            HttpsURLConnection httpsURLConnection8 = this.connection;
            if (httpsURLConnection8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connection");
            }
            httpsURLConnection8.connect();
            if (zAreEqual && (body = getTrackRequest().getBody()) != null) {
                HttpsURLConnection httpsURLConnection9 = this.connection;
                if (httpsURLConnection9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("connection");
                }
                DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection9.getOutputStream());
                dataOutputStream.write(body);
                dataOutputStream.flush();
                dataOutputStream.close();
            }
            HttpsURLConnection httpsURLConnection10 = this.connection;
            if (httpsURLConnection10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connection");
            }
            if (httpsURLConnection10.getResponseCode() == 200) {
                HttpsURLConnection httpsURLConnection11 = this.connection;
                if (httpsURLConnection11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("connection");
                }
                errorStream = httpsURLConnection11.getInputStream();
            } else {
                HttpsURLConnection httpsURLConnection12 = this.connection;
                if (httpsURLConnection12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("connection");
                }
                errorStream = httpsURLConnection12.getErrorStream();
            }
            InputStream it = errorStream;
            Object obj2 = null;
            try {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    try {
                        Intrinsics.checkExpressionValueIsNotNull(it, "it");
                        bytes = ByteStreamsKt.readBytes(it);
                        try {
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(it, null);
                            objM4889constructorimpl = Result.m4889constructorimpl(unit);
                            obj = bytes;
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(it, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        bytes = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    obj = obj2;
                    Result.m4895isFailureimpl(objM4889constructorimpl);
                    httpsURLConnection = this.connection;
                    if (httpsURLConnection == null) {
                    }
                    Map<String, List<String>> headerFields = httpsURLConnection.getHeaderFields();
                    Intrinsics.checkExpressionValueIsNotNull(headerFields, "connection.headerFields");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    while (r0.hasNext()) {
                    }
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    while (r3.hasNext()) {
                    }
                    Map mutableMap = MapsKt.toMutableMap(MapsKt.toMap(arrayList));
                    httpsURLConnection2 = this.connection;
                    if (httpsURLConnection2 == null) {
                    }
                    int responseCode = httpsURLConnection2.getResponseCode();
                    httpsURLConnection3 = this.connection;
                    if (httpsURLConnection3 == null) {
                    }
                    String responseMessage = httpsURLConnection3.getResponseMessage();
                    Intrinsics.checkExpressionValueIsNotNull(responseMessage, "connection.responseMessage");
                    Object obj3 = obj;
                    if (obj == null) {
                    }
                    byte[] bArr = obj3;
                    if (this.connection == null) {
                    }
                    return new TrackResponse(responseCode, responseMessage, mutableMap, bArr, r0.getContentLength(), getTrackRequest().b());
                }
            } catch (Throwable th6) {
                th = th6;
                obj2 = bytes;
                Result.Companion companion22 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                obj = obj2;
                Result.m4895isFailureimpl(objM4889constructorimpl);
                httpsURLConnection = this.connection;
                if (httpsURLConnection == null) {
                }
                Map<String, List<String>> headerFields2 = httpsURLConnection.getHeaderFields();
                Intrinsics.checkExpressionValueIsNotNull(headerFields2, "connection.headerFields");
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (r0.hasNext()) {
                }
                ArrayList arrayList2 = new ArrayList(linkedHashMap2.size());
                while (r3.hasNext()) {
                }
                Map mutableMap2 = MapsKt.toMutableMap(MapsKt.toMap(arrayList2));
                httpsURLConnection2 = this.connection;
                if (httpsURLConnection2 == null) {
                }
                int responseCode2 = httpsURLConnection2.getResponseCode();
                httpsURLConnection3 = this.connection;
                if (httpsURLConnection3 == null) {
                }
                String responseMessage2 = httpsURLConnection3.getResponseMessage();
                Intrinsics.checkExpressionValueIsNotNull(responseMessage2, "connection.responseMessage");
                Object obj32 = obj;
                if (obj == null) {
                }
                byte[] bArr2 = obj32;
                if (this.connection == null) {
                }
                return new TrackResponse(responseCode2, responseMessage2, mutableMap2, bArr2, r0.getContentLength(), getTrackRequest().b());
            }
            Result.m4895isFailureimpl(objM4889constructorimpl);
            httpsURLConnection = this.connection;
            if (httpsURLConnection == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connection");
            }
            Map<String, List<String>> headerFields22 = httpsURLConnection.getHeaderFields();
            Intrinsics.checkExpressionValueIsNotNull(headerFields22, "connection.headerFields");
            LinkedHashMap linkedHashMap22 = new LinkedHashMap();
            for (Map.Entry<String, List<String>> entry : headerFields22.entrySet()) {
                if (entry.getKey() != null && (value = entry.getValue()) != null && !value.isEmpty()) {
                    linkedHashMap22.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList22 = new ArrayList(linkedHashMap22.size());
            for (Map.Entry entry2 : linkedHashMap22.entrySet()) {
                Object key = entry2.getKey();
                if (key == null) {
                    Intrinsics.throwNpe();
                }
                Object value2 = entry2.getValue();
                Intrinsics.checkExpressionValueIsNotNull(value2, "it.value");
                arrayList22.add(TuplesKt.to(key, CollectionsKt.joinToString$default((Iterable) value2, null, null, null, 0, null, null, 63, null)));
            }
            Map mutableMap22 = MapsKt.toMutableMap(MapsKt.toMap(arrayList22));
            httpsURLConnection2 = this.connection;
            if (httpsURLConnection2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connection");
            }
            int responseCode22 = httpsURLConnection2.getResponseCode();
            httpsURLConnection3 = this.connection;
            if (httpsURLConnection3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connection");
            }
            String responseMessage22 = httpsURLConnection3.getResponseMessage();
            Intrinsics.checkExpressionValueIsNotNull(responseMessage22, "connection.responseMessage");
            Object obj322 = obj;
            if (obj == null) {
                obj322 = new byte[0];
            }
            byte[] bArr22 = obj322;
            if (this.connection == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connection");
            }
            return new TrackResponse(responseCode22, responseMessage22, mutableMap22, bArr22, r0.getContentLength(), getTrackRequest().b());
        } catch (Exception e) {
            Logger.d(upn.b(), "TAPHTTP_DEFAULT_NetworkAdapter", "Request error " + e + ", url = " + getTrackRequest().getUrl(), null, null, 12, null);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            return new TrackResponse(400, message, new LinkedHashMap(), new byte[0], 0L, getTrackRequest().b());
        }
    }

    public void d() {
        for (Map.Entry<String, String> entry : getTrackRequest().c().entrySet()) {
            HttpsURLConnection httpsURLConnection = this.connection;
            if (httpsURLConnection == null) {
                Intrinsics.throwUninitializedPropertyAccessException("connection");
            }
            httpsURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    public final SSLSessionCache e() {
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

    public final void f() throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException {
        SSLSocketFactory sSLSocketFactoryA;
        final SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, null, null);
        d dVar = d.a;
        X509TrustManager x509TrustManagerB = dVar.b();
        if (x509TrustManagerB == null || (sSLSocketFactoryA = dVar.a(x509TrustManagerB, e())) == null) {
            new Function0<Unit>() { // from class: com.oplus.nearx.track.internal.upload.net.control.HttpsURLConnectionNetworkControl$setDefaultSSLSocketFactory$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    SSLContext sslContext = sSLContext;
                    Intrinsics.checkExpressionValueIsNotNull(sslContext, "sslContext");
                    HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());
                }
            }.invoke();
        } else {
            HttpsURLConnection.setDefaultSSLSocketFactory(sSLSocketFactoryA);
        }
    }
}
