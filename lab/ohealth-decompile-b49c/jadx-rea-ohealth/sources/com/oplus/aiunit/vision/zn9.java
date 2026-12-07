package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.SSLSessionCache;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.browser.trusted.sharing.ShareTarget;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes2.dex */
public class zn9 {
    public static TrustManager a;
    public static Pattern b = Pattern.compile("^https?://[\\w\\-]+(\\.[\\w\\-]+)+([\\w\\-.,@?^=%&:/~+#]*[\\w\\-@?^=%&/~+#])?$");
    public static volatile SSLSessionCache c = null;

    public static String a(Map<String, String> map) {
        if (map == null || map.size() < 1) {
            return null;
        }
        String str = "";
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(str)) {
                str = str + SmartXAxisRenderer.STR;
            }
            str = str + entry.getKey() + zzfjs.zzaO + entry.getValue();
        }
        Log.d("HttpsUtils", "linkParams : " + str);
        return str;
    }

    public static synchronized l3d b(k3d k3dVar) {
        String str;
        String str2;
        l3d l3dVar = new l3d(Integer.MIN_VALUE);
        j3d j3dVarF = k3dVar.f();
        j3dVarF.b();
        String strA = a(k3dVar.g());
        FileOutputStream fileOutputStream = null;
        try {
            try {
                String strH = k3dVar.h();
                if (!TextUtils.isEmpty(strA)) {
                    strH = strH + "?" + strA;
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(strH).openConnection();
                if (k3dVar.c() != null && k3dVar.c().size() > 0) {
                    for (Map.Entry<String, String> entry : k3dVar.c().entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                l3dVar.e(responseCode);
                if (responseCode == 200) {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (inputStream == null) {
                        return l3dVar;
                    }
                    String strA2 = j3dVarF.a();
                    FileOutputStream fileOutputStream2 = new FileOutputStream(strA2);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            fileOutputStream2.write(bArr, 0, i);
                        }
                        inputStream.close();
                        fileOutputStream2.close();
                        l3dVar.f(new File(strA2));
                        String headerField = httpURLConnection.getHeaderField("hlogcfg");
                        if (!TextUtils.isEmpty(headerField)) {
                            ArrayMap arrayMap = new ArrayMap();
                            arrayMap.put("hlogcfg", headerField);
                            l3dVar.g(arrayMap);
                        }
                        fileOutputStream = fileOutputStream2;
                    } catch (MalformedURLException e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        Log.e("httpsConn", "http response error : " + e.toString());
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e2) {
                                str = "httpsConn";
                                str2 = "http response error : " + e2.toString();
                                Log.e(str, str2);
                                return l3dVar;
                            }
                        }
                        return l3dVar;
                    } catch (ProtocolException e3) {
                        e = e3;
                        fileOutputStream = fileOutputStream2;
                        Log.e("httpsConn", "http response error : " + e.toString());
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e4) {
                                str = "httpsConn";
                                str2 = "http response error : " + e4.toString();
                                Log.e(str, str2);
                                return l3dVar;
                            }
                        }
                        return l3dVar;
                    } catch (IOException unused) {
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e5) {
                                str = "httpsConn";
                                str2 = "http response error : " + e5.toString();
                                Log.e(str, str2);
                                return l3dVar;
                            }
                        }
                        return l3dVar;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e6) {
                                Log.e("httpsConn", "http response error : " + e6.toString());
                            }
                        }
                        throw th;
                    }
                } else {
                    Log.e("httpsConn", "http response error code : " + responseCode);
                }
                httpURLConnection.disconnect();
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e7) {
                        str = "httpsConn";
                        str2 = "http response error : " + e7.toString();
                        Log.e(str, str2);
                        return l3dVar;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (MalformedURLException e8) {
            e = e8;
        } catch (ProtocolException e9) {
            e = e9;
        } catch (IOException unused2) {
        }
        return l3dVar;
    }

    public static synchronized l3d c(k3d k3dVar) {
        new l3d(Integer.MIN_VALUE);
        return b(k3dVar);
    }

    public static SSLSocketFactory d(TrustManager trustManager, SecureRandom secureRandom) throws NoSuchAlgorithmException, KeyManagementException {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{trustManager}, secureRandom);
            f(sSLContext);
            return sSLContext.getSocketFactory();
        } catch (Exception e) {
            Log.w("HttpsUtils", "getSocketFactory failed : " + e.getMessage());
            return null;
        }
    }

    public static void e() {
        Context contextB;
        if (c == null && (contextB = ll0.b()) != null) {
            c = new SSLSessionCache(contextB);
        }
    }

    public static void f(SSLContext sSLContext) throws IllegalArgumentException {
        sSLContext.getClientSessionContext().setSessionCacheSize(0);
        sSLContext.getClientSessionContext().setSessionTimeout(604800);
        if (c != null) {
            try {
                SSLSessionCache.class.getMethod("install", SSLSessionCache.class, SSLContext.class).invoke(null, c, sSLContext);
            } catch (Throwable th) {
                Log.d("HttpsUtils", "installSSLSessionCache error: " + th.getMessage());
            }
        }
    }

    public static synchronized l3d g(k3d k3dVar) {
        l3d l3dVar;
        try {
            l3dVar = new l3d(Integer.MIN_VALUE);
            String strA = a(k3dVar.g());
            String string = null;
            try {
                String strH = k3dVar.h();
                Log.d("httpsConn", "request urls : " + strH);
                if (!TextUtils.isEmpty(strA)) {
                    strH = strH + "?" + strA;
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(strH).openConnection();
                if (k3dVar.c() != null && k3dVar.c().size() > 0) {
                    for (Map.Entry<String, String> entry : k3dVar.c().entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpURLConnection.setRequestMethod(k3dVar.e());
                if (k3dVar.e().equalsIgnoreCase(ShareTarget.METHOD_POST)) {
                    httpURLConnection.setDoOutput(true);
                }
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.connect();
                if (k3dVar.b() != null) {
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    FileInputStream fileInputStream = new FileInputStream(k3dVar.b());
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        dataOutputStream.write(bArr, 0, i);
                    }
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    fileInputStream.close();
                }
                if (!TextUtils.isEmpty(k3dVar.d())) {
                    DataOutputStream dataOutputStream2 = new DataOutputStream(httpURLConnection.getOutputStream());
                    dataOutputStream2.writeBytes(k3dVar.d());
                    dataOutputStream2.flush();
                    dataOutputStream2.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                l3dVar.e(responseCode);
                Log.d("httpsConn", "response code : " + responseCode);
                if (responseCode < 200 || responseCode >= 300) {
                    try {
                        InputStream errorStream = httpURLConnection.getErrorStream();
                        try {
                            if (errorStream != null) {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream));
                                StringBuilder sb = new StringBuilder();
                                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                    sb.append(line);
                                }
                                string = sb.toString();
                            } else {
                                string = "HTTP error: " + responseCode;
                            }
                            if (errorStream != null) {
                                errorStream.close();
                            }
                        } finally {
                            if (errorStream != null) {
                                try {
                                    errorStream.close();
                                } catch (Throwable th) {
                                    th.addSuppressed(th);
                                }
                            }
                        }
                    } catch (IOException unused) {
                        string = "HTTP error: " + responseCode + " (failed to read error response)";
                    }
                } else {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    try {
                        for (String line2 = bufferedReader2.readLine(); line2 != null; line2 = bufferedReader2.readLine()) {
                            string = string != null ? string + line2 : line2;
                        }
                        bufferedReader2.close();
                    } finally {
                        try {
                            bufferedReader2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                }
                l3dVar.h(string);
                httpURLConnection.disconnect();
            } catch (MalformedURLException | ProtocolException | IOException unused2) {
            }
            l3dVar.h(string);
        } catch (Throwable th3) {
            l3dVar.h(null);
            throw th3;
        } finally {
        }
        return l3dVar;
    }

    public static synchronized l3d h(k3d k3dVar) {
        l3d l3dVar;
        l3dVar = new l3d(Integer.MIN_VALUE);
        String strA = a(k3dVar.g());
        String string = null;
        try {
            try {
                String strH = k3dVar.h();
                if (!TextUtils.isEmpty(strA)) {
                    strH = strH + "?" + strA;
                }
                URL url = new URL(strH);
                if (a == null) {
                    Log.d("HttpsUtils", "createUrlConnection systemDefaultTrustManager");
                    a = new tf4(j());
                    e();
                }
                HttpsURLConnection.setDefaultSSLSocketFactory(d(a, null));
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                Map<String, String> mapC = k3dVar.c();
                if (mapC != null && mapC.size() > 0) {
                    for (Map.Entry<String, String> entry : mapC.entrySet()) {
                        httpsURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpsURLConnection.setRequestMethod(k3dVar.e());
                if (k3dVar.e().equalsIgnoreCase(ShareTarget.METHOD_POST)) {
                    httpsURLConnection.setDoOutput(true);
                }
                httpsURLConnection.connect();
                if (k3dVar.b() != null) {
                    DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
                    FileInputStream fileInputStream = new FileInputStream(k3dVar.b());
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        dataOutputStream.write(bArr, 0, i);
                    }
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    fileInputStream.close();
                }
                if (!TextUtils.isEmpty(k3dVar.d())) {
                    DataOutputStream dataOutputStream2 = new DataOutputStream(httpsURLConnection.getOutputStream());
                    dataOutputStream2.writeBytes(k3dVar.d());
                    dataOutputStream2.flush();
                    dataOutputStream2.close();
                }
                int responseCode = httpsURLConnection.getResponseCode();
                ArrayMap arrayMap = new ArrayMap();
                arrayMap.putAll(httpsURLConnection.getHeaderFields());
                l3dVar.g(arrayMap);
                l3dVar.e(responseCode);
                if (responseCode < 200 || responseCode >= 300) {
                    try {
                        InputStream errorStream = httpsURLConnection.getErrorStream();
                        try {
                            if (errorStream != null) {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream));
                                StringBuilder sb = new StringBuilder();
                                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                    sb.append(line);
                                }
                                string = sb.toString();
                            } else {
                                string = "HTTP error: " + responseCode;
                            }
                            if (errorStream != null) {
                                errorStream.close();
                            }
                        } finally {
                            if (errorStream != null) {
                                try {
                                    errorStream.close();
                                } catch (Throwable th) {
                                    th.addSuppressed(th);
                                }
                            }
                        }
                    } catch (IOException unused) {
                        string = "HTTP error: " + responseCode + " (failed to read error response)";
                    }
                } else {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
                    try {
                        for (String line2 = bufferedReader2.readLine(); line2 != null; line2 = bufferedReader2.readLine()) {
                            string = string != null ? string + line2 : line2;
                        }
                        bufferedReader2.close();
                    } finally {
                        try {
                            bufferedReader2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                }
                httpsURLConnection.disconnect();
            } catch (Throwable th3) {
                l3dVar.h(null);
                throw th3;
            }
        } catch (Exception e) {
            Log.e("HttpsUtils", "HttpsURLConnection exception : " + e.getMessage());
        }
        l3dVar.h(string);
        return l3dVar;
    }

    public static synchronized l3d i(k3d k3dVar) {
        l3d l3dVar = new l3d(Integer.MIN_VALUE);
        if (k3dVar == null) {
            return l3dVar;
        }
        String strH = k3dVar.h();
        if (TextUtils.isEmpty(strH)) {
            return l3dVar;
        }
        if (!b.matcher(strH).matches()) {
            Log.e("", "url format error, show : " + strH);
            return l3dVar;
        }
        if (k3dVar.c() == null) {
            ArrayMap arrayMap = new ArrayMap();
            if (k3dVar.b() != null) {
                arrayMap.put("Connection", "Keep-Alive");
                arrayMap.put("Charset", "UTF-8");
                arrayMap.put(FileSyncModel.ContentTypeHeader, FileSyncModel.streamMime);
                arrayMap.put("Accept", FileSyncModel.JsonMime);
            } else if (!TextUtils.isEmpty(k3dVar.d())) {
                arrayMap.put(FileSyncModel.ContentTypeHeader, FileSyncModel.JsonMime);
                arrayMap.put("Accept", FileSyncModel.JsonMime);
            } else if (k3dVar.f() == null) {
                arrayMap.put("Accept", FileSyncModel.JsonMime);
            }
            k3dVar.a(arrayMap);
        }
        if (strH.contains("https")) {
            l3dVar = h(k3dVar);
        } else if (strH.contains("http")) {
            l3dVar = g(k3dVar);
        }
        return l3dVar;
    }

    public static X509TrustManager j() throws NoSuchAlgorithmException, KeyStoreException {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (GeneralSecurityException unused) {
            throw new AssertionError();
        }
    }
}
