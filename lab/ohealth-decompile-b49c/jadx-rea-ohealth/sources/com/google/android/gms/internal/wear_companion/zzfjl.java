package com.google.android.gms.internal.wear_companion;

import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import com.oplus.aiunit.vision.bl8;
import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.y22;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* loaded from: classes3.dex */
public final class zzfjl implements Interceptor {
    private static final Charset zza = Charset.forName("UTF-8");
    private static final int zzb = 100;
    private volatile zza zzc = zza.USER;

    public enum zza {
        USER,
        ENG
    }

    public static boolean zzc(l22 l22Var) {
        try {
            l22 l22Var2 = new l22();
            l22Var.l0(l22Var2, 0L, l22Var.getSize() < 64 ? l22Var.getSize() : 64L);
            for (int i = 0; i < 16; i++) {
                if (l22Var2.c0()) {
                    return true;
                }
                int iW0 = l22Var2.w0();
                if (Character.isISOControl(iW0) && !Character.isWhitespace(iW0)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    private boolean zzd(Headers headers) {
        String str = headers.get("Content-Encoding");
        return (str == null || str.equalsIgnoreCase(ServiceNodeBundleKeys.IDENTITY) || str.equalsIgnoreCase("gzip")) ? false : true;
    }

    private String zze(HttpUrl httpUrl) {
        ArrayList arrayList = new ArrayList(Arrays.asList("IMSI_EAP", "EAP_PAYLD", zzfjs.zzaT, zzfjs.zzad, "terminal_id", "terminal_iccid", "companion_terminal_id", "NotEnabledUserData", "notif_token", "eid", "SubscriptionServiceUserData", "ICCID"));
        Iterator<String> it = httpUrl.queryParameterNames().iterator();
        String strSubstring = "?";
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            String str = httpUrl.queryParameterValues(next).get(0);
            if (str == null || arrayList.contains(next)) {
                StringBuilder sb = new StringBuilder(str);
                for (int i = 0; i < sb.length(); i++) {
                    sb.setCharAt(i, '*');
                }
                strSubstring = strSubstring + next + zzfjs.zzaO + ((Object) sb) + SmartXAxisRenderer.STR;
            } else {
                strSubstring = strSubstring + next + zzfjs.zzaO + str + SmartXAxisRenderer.STR;
            }
        }
        if (strSubstring.charAt(strSubstring.length() - 1) == '&') {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        } else if (strSubstring.length() == 1) {
            strSubstring = "";
        }
        if (httpUrl.port() == HttpUrl.defaultPort(httpUrl.scheme())) {
            return httpUrl.scheme() + "://" + httpUrl.host() + httpUrl.encodedPath() + strSubstring;
        }
        return httpUrl.scheme() + "://" + httpUrl.host() + ":" + httpUrl.port() + httpUrl.encodedPath() + strSubstring;
    }

    private String zzf(String str) {
        try {
            if (str.startsWith("<")) {
                return zzh(str);
            }
            if (!str.contains("}") || !str.contains("{")) {
                OdsaLog.e("Response body is not in xml or json format");
                return "";
            }
            try {
                try {
                    zzjgw zzjgwVar = new zzjgw(new StringReader(str));
                    zzjar zzjarVarZza = zzjaw.zza(zzjgwVar);
                    if (!(zzjarVarZza instanceof zzjat) && zzjgwVar.zzu() != zzjgx.zzj) {
                        throw new zzjba("Did not consume the entire document.");
                    }
                    zzg(zzjarVarZza);
                    return zzjarVarZza.toString();
                } catch (zzjgz | NumberFormatException e) {
                    throw new zzjba(e);
                }
            } catch (IOException e2) {
                throw new zzjas(e2);
            }
        } catch (Exception unused) {
            OdsaLog.e("json/xml parsing error");
            return "";
        }
    }

    private void zzg(zzjar zzjarVar) {
        ArrayList arrayList = new ArrayList(Arrays.asList("aka-challenge", "aka-token", "app-token", "websheet-session-token", "mgmt-token", "eid", "iccid", zzfjm.zzV, "device-id", "imsi-eap"));
        if (zzjarVar instanceof zzjao) {
            Iterator it = zzjarVar.zzd().iterator();
            while (it.hasNext()) {
                zzg((zzjar) it.next());
            }
        } else if (zzjarVar instanceof zzjau) {
            zzjau zzjauVarZzc = zzjarVar.zzc();
            for (String str : zzjauVarZzc.zzg()) {
                zzjar zzjarVarZzh = zzjauVarZzc.zzh(str);
                if (!(zzjarVarZzh instanceof zzjax)) {
                    zzg(zzjarVarZzh);
                }
                if (arrayList.contains(str)) {
                    zzjauVarZzc.zze(str, zzj(zzjarVarZzh.zzb()));
                }
            }
        }
    }

    private String zzh(String str) throws SAXException, DOMException, IOException {
        Document document;
        ArrayList arrayList = new ArrayList(Arrays.asList(zzfjs.zzag, zzfjs.zzad, "ICCID", "SubscriptionServiceUserData"));
        try {
            document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(str)));
            try {
                NodeList elementsByTagName = document.getElementsByTagName("parm");
                for (int i = 0; i < elementsByTagName.getLength(); i++) {
                    Node nodeItem = elementsByTagName.item(i);
                    if (arrayList.contains(nodeItem.getAttributes().getNamedItem("name").getNodeValue())) {
                        Node namedItem = nodeItem.getAttributes().getNamedItem("value");
                        namedItem.setNodeValue(zzj(namedItem.getNodeValue()));
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            document = null;
        }
        return zzi(document);
    }

    private String zzi(Document document) throws TransformerException {
        try {
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            StringWriter stringWriter = new StringWriter();
            transformerNewTransformer.transform(new DOMSource(document), new StreamResult(stringWriter));
            return stringWriter.getBuffer().toString();
        } catch (TransformerException unused) {
            return null;
        }
    }

    private String zzj(String str) {
        StringBuilder sb = new StringBuilder(str);
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= str.length() - (length <= 5 ? 2 : 4)) {
                return sb.toString();
            }
            sb.setCharAt(i, '*');
            i++;
        }
    }

    private static boolean zzk(Response response) {
        if (response.request().method().equals("HEAD")) {
            return false;
        }
        int iCode = response.code();
        return (((iCode >= 100 && iCode < 200) || iCode == 204 || iCode == 304) && zzl(response) == -1 && !"chunked".equalsIgnoreCase(response.header("Transfer-Encoding"))) ? false : true;
    }

    private static long zzl(Response response) {
        return zzm(response.headers());
    }

    private static long zzm(Headers headers) {
        return zzn(headers.get("Content-Length"));
    }

    private static long zzn(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Long] */
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws Exception {
        String strConcat;
        bl8 bl8Var;
        zza zzaVar = this.zzc;
        Request request = chain.request();
        zza zzaVar2 = zza.ENG;
        RequestBody requestBodyBody = request.body();
        Connection connection = chain.connection();
        StringBuilder sb = new StringBuilder();
        sb.append("--> ");
        sb.append(request.method());
        sb.append(' ');
        sb.append(zzaVar == zzaVar2 ? request.url() : zze(request.url()));
        if (connection != null) {
            Protocol protocol = connection.protocol();
            Objects.toString(protocol);
            strConcat = " ".concat(String.valueOf(protocol));
        } else {
            strConcat = "";
        }
        boolean z = requestBodyBody != null;
        sb.append(strConcat);
        OdsaLog.d(sb.toString());
        long j = -1;
        if (z) {
            if (requestBodyBody.getContentType() != null) {
                MediaType contentType = requestBodyBody.getContentType();
                Objects.toString(contentType);
                OdsaLog.d("Content-Type: ".concat(String.valueOf(contentType)));
            }
            if (requestBodyBody.getUploadSize() != -1) {
                OdsaLog.d("Content-Length: " + requestBodyBody.getUploadSize());
            }
        }
        Headers headers = request.headers();
        int size = headers.size();
        int i = 0;
        while (i < size) {
            long j2 = j;
            String strName = headers.name(i);
            if (!FileSyncModel.ContentTypeHeader.equalsIgnoreCase(strName) && !"Content-Length".equalsIgnoreCase(strName)) {
                OdsaLog.d(strName + ": " + headers.value(i));
            }
            i++;
            j = j2;
        }
        long j3 = j;
        boolean z2 = zzaVar == zzaVar2;
        if (!z) {
            OdsaLog.d("--> END ".concat(String.valueOf(request.method())));
        } else if (zzd(request.headers())) {
            OdsaLog.d("--> END " + request.method() + " (encoded body omitted)");
        } else {
            l22 l22Var = new l22();
            requestBodyBody.writeTo(l22Var);
            Charset charset = zza;
            MediaType contentType2 = requestBodyBody.getContentType();
            if (contentType2 != null) {
                charset = contentType2.charset(charset);
            }
            OdsaLog.d("");
            if (zzc(l22Var)) {
                if (z2) {
                    OdsaLog.d(l22Var.x(charset));
                } else {
                    OdsaLog.d(zzf(l22Var.x(charset)));
                }
                OdsaLog.d("--> END " + request.method() + " (" + requestBodyBody.getUploadSize() + "-byte body)");
            } else {
                OdsaLog.d("--> END " + request.method() + " (binary " + requestBodyBody.getUploadSize() + "-byte body omitted)");
            }
        }
        long jNanoTime = System.nanoTime();
        try {
            Response responseProceed = chain.proceed(request);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            ResponseBody responseBodyBody = responseProceed.body();
            long contentLength = responseBodyBody.getContentLength();
            if (contentLength != j3) {
                j3 = contentLength;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("<-- ");
            sb2.append(responseProceed.code());
            sb2.append(responseProceed.message().isEmpty() ? "" : ' ' + responseProceed.message());
            sb2.append(' ');
            sb2.append(zzaVar == zza.ENG ? responseProceed.request().url() : zze(responseProceed.request().url()));
            sb2.append(" (");
            sb2.append(millis);
            sb2.append("ms)");
            OdsaLog.d(sb2.toString());
            Headers headers2 = responseProceed.headers();
            int size2 = headers2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                OdsaLog.d(headers2.name(i2) + ": " + headers2.value(i2));
            }
            if (!zzk(responseProceed)) {
                OdsaLog.d("<-- END HTTP");
                return responseProceed;
            }
            if (zzd(responseProceed.headers())) {
                OdsaLog.d("<-- END HTTP (encoded body omitted)");
                return responseProceed;
            }
            y22 bodySource = responseBodyBody.getBodySource();
            bodySource.request(Long.MAX_VALUE);
            l22 bufferField = bodySource.getBufferField();
            bl8 bl8Var2 = null;
            if ("gzip".equalsIgnoreCase(headers2.get("Content-Encoding"))) {
                ?? ValueOf = Long.valueOf(bufferField.getSize());
                try {
                    bl8Var = new bl8(bufferField.clone());
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    bufferField = new l22();
                    bufferField.R(bl8Var);
                    bl8Var.close();
                    bl8Var2 = ValueOf;
                } catch (Throwable th2) {
                    th = th2;
                    bl8Var2 = bl8Var;
                    if (bl8Var2 != null) {
                        bl8Var2.close();
                    }
                    throw th;
                }
            }
            Charset charset2 = zza;
            MediaType mediaType = responseBodyBody.get$contentType();
            if (mediaType != null) {
                charset2 = mediaType.charset(charset2);
            }
            if (!zzc(bufferField)) {
                OdsaLog.d("");
                OdsaLog.d("<-- END HTTP (binary " + bufferField.getSize() + "-byte body omitted)");
                return responseProceed;
            }
            if (j3 != 0) {
                OdsaLog.d("");
                if (z2) {
                    OdsaLog.d(bufferField.clone().x(charset2));
                } else {
                    OdsaLog.d(zzf(bufferField.clone().x(charset2)));
                }
            }
            if (bl8Var2 == null) {
                OdsaLog.d("<-- END HTTP (" + bufferField.getSize() + "-byte body)");
                return responseProceed;
            }
            OdsaLog.d("<-- END HTTP (" + bufferField.getSize() + "-byte, " + bl8Var2 + "-gzipped-byte body)");
            return responseProceed;
        } catch (Exception e) {
            e.toString();
            OdsaLog.d("<-- HTTP FAILED: ".concat(e.toString()));
            throw e;
        }
    }

    public zzfjl zza(zza zzaVar) {
        if (zzaVar == null) {
            throw new NullPointerException("level == null. Use SecureHttpLoggingInterceptor.Level.USER instead.");
        }
        this.zzc = zzaVar;
        return this;
    }

    public zza zzb() {
        return this.zzc;
    }
}
