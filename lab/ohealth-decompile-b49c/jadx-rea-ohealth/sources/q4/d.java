package q4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.autofill.HintConstants;
import androidx.browser.trusted.sharing.ShareTarget;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.firebase.encoders.EncodingException;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.band.cities.CityBean;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.oplus.aiunit.vision.a1b;
import com.oplus.aiunit.vision.aa3;
import com.oplus.aiunit.vision.dun;
import com.oplus.aiunit.vision.f3h;
import com.oplus.aiunit.vision.gj1;
import com.oplus.aiunit.vision.hx6;
import com.oplus.aiunit.vision.i07;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.l1b;
import com.oplus.aiunit.vision.m1b;
import com.oplus.aiunit.vision.m98;
import com.oplus.aiunit.vision.oa0;
import com.oplus.aiunit.vision.qz0;
import com.oplus.aiunit.vision.t3h;
import com.oplus.aiunit.vision.v52;
import com.oplus.aiunit.vision.x2b;
import com.oplus.aiunit.vision.yx4;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import q4.d;

/* loaded from: classes9.dex */
public final class d implements dun {
    public final yx4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final aa3 e;
    public final aa3 f;
    public final int g;

    public static final class a {
        public final URL a;
        public final gj1 b;

        @Nullable
        public final String c;

        public a(URL url, gj1 gj1Var, @Nullable String str) {
            this.a = url;
            this.b = gj1Var;
            this.c = str;
        }

        public a a(URL url) {
            return new a(url, this.b, this.c);
        }
    }

    public static final class b {
        public final int a;

        @Nullable
        public final URL b;
        public final long c;

        public b(int i, @Nullable URL url, long j) {
            this.a = i;
            this.b = url;
            this.c = j;
        }
    }

    public d(Context context, aa3 aa3Var, aa3 aa3Var2, int i) {
        this.a = gj1.b();
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = m(v52.c);
        this.e = aa3Var2;
        this.f = aa3Var;
        this.g = i;
    }

    public static /* synthetic */ a d(a aVar, b bVar) {
        URL url = bVar.b;
        if (url == null) {
            return null;
        }
        x2b.a("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.a(bVar.b);
    }

    public static int f(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE.getValue();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return NetworkConnectionInfo.MobileSubtype.COMBINED.getValue();
        }
        if (NetworkConnectionInfo.MobileSubtype.forNumber(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    public static int g(NetworkInfo networkInfo) {
        return networkInfo == null ? NetworkConnectionInfo.NetworkType.NONE.getValue() : networkInfo.getType();
    }

    public static int h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            x2b.c("CctTransportBackend", "Unable to find version code for package", e);
            return -1;
        }
    }

    public static TelephonyManager j(Context context) {
        return (TelephonyManager) context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
    }

    @VisibleForTesting
    public static long k() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    public static InputStream l(InputStream inputStream, String str) throws IOException {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    public static URL m(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid url: " + str, e);
        }
    }

    @Override // com.oplus.aiunit.vision.dun
    public BackendResponse a(qz0 qz0Var) {
        gj1 gj1VarI = i(qz0Var);
        URL urlM = this.d;
        if (qz0Var.c() != null) {
            try {
                v52 v52VarC = v52.c(qz0Var.c());
                strD = v52VarC.d() != null ? v52VarC.d() : null;
                if (v52VarC.e() != null) {
                    urlM = m(v52VarC.e());
                }
            } catch (IllegalArgumentException unused) {
                return BackendResponse.a();
            }
        }
        try {
            b bVar = (b) f3h.a(5, new a(urlM, gj1VarI, strD), new m98() { // from class: com.oplus.aiunit.vision.l13
                @Override // com.oplus.aiunit.vision.m98
                public final Object apply(Object obj) {
                    return this.a.e((d.a) obj);
                }
            }, new t3h() { // from class: com.oplus.aiunit.vision.m13
                @Override // com.oplus.aiunit.vision.t3h
                public final Object a(Object obj, Object obj2) {
                    return q4.d.d((d.a) obj, (d.b) obj2);
                }
            });
            int i = bVar.a;
            if (i == 200) {
                return BackendResponse.e(bVar.c);
            }
            if (i < 500 && i != 404) {
                return i == 400 ? BackendResponse.d() : BackendResponse.a();
            }
            return BackendResponse.f();
        } catch (IOException e) {
            x2b.c("CctTransportBackend", "Could not make request to the backend", e);
            return BackendResponse.f();
        }
    }

    @Override // com.oplus.aiunit.vision.dun
    public i07 b(i07 i07Var) {
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        return i07Var.l().a("sdk-version", Build.VERSION.SDK_INT).c("model", Build.MODEL).c("hardware", Build.HARDWARE).c("device", Build.DEVICE).c("product", Build.PRODUCT).c("os-uild", Build.ID).c(DBTableConstants.BloodPressure.MANUFACTURER, Build.MANUFACTURER).c("fingerprint", Build.FINGERPRINT).b("tz-offset", k()).a("net-type", g(activeNetworkInfo)).a("mobile-subtype", f(activeNetworkInfo)).c(AcOpenGetTokenExecutor.COUNTRY_KEY, Locale.getDefault().getCountry()).c(CityBean.LOCALE, Locale.getDefault().getLanguage()).c("mcc_mnc", j(this.c).getSimOperator()).c("application_build", Integer.toString(h(this.c))).d();
    }

    public final b e(a aVar) throws IOException {
        x2b.e("CctTransportBackend", "Making request to: %s", aVar.a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod(ShareTarget.METHOD_POST);
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.1.9"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty(FileSyncModel.ContentTypeHeader, FileSyncModel.JsonMime);
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.a.a(aVar.b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    x2b.e("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    x2b.a("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField(FileSyncModel.ContentTypeHeader));
                    x2b.a("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamL = l(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, m1b.b(new BufferedReader(new InputStreamReader(inputStreamL))).c());
                            if (inputStreamL != null) {
                                inputStreamL.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } finally {
                        }
                    } catch (Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } finally {
                }
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (EncodingException | IOException e) {
            x2b.c("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        } catch (ConnectException | UnknownHostException e2) {
            x2b.c("CctTransportBackend", "Couldn't open connection, returning with 500", e2);
            return new b(500, null, 0L);
        }
    }

    public final gj1 i(qz0 qz0Var) {
        a1b.a aVarJ;
        HashMap map = new HashMap();
        for (i07 i07Var : qz0Var.b()) {
            String strJ = i07Var.j();
            if (map.containsKey(strJ)) {
                ((List) map.get(strJ)).add(i07Var);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(i07Var);
                map.put(strJ, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            i07 i07Var2 = (i07) ((List) entry.getValue()).get(0);
            l1b.a aVarB = l1b.a().f(QosTier.DEFAULT).g(this.f.getTime()).h(this.e.getTime()).b(ClientInfo.a().c(ClientInfo.ClientType.ANDROID_FIREBASE).b(oa0.a().m(Integer.valueOf(i07Var2.g("sdk-version"))).j(i07Var2.b("model")).f(i07Var2.b("hardware")).d(i07Var2.b("device")).l(i07Var2.b("product")).k(i07Var2.b("os-uild")).h(i07Var2.b(DBTableConstants.BloodPressure.MANUFACTURER)).e(i07Var2.b("fingerprint")).c(i07Var2.b(AcOpenGetTokenExecutor.COUNTRY_KEY)).g(i07Var2.b(CityBean.LOCALE)).i(i07Var2.b("mcc_mnc")).b(i07Var2.b("application_build")).a()).a());
            try {
                aVarB.i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                aVarB.j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (i07 i07Var3 : (List) entry.getValue()) {
                kw6 kw6VarE = i07Var3.e();
                hx6 hx6VarB = kw6VarE.b();
                if (hx6VarB.equals(hx6.b("proto"))) {
                    aVarJ = a1b.j(kw6VarE.a());
                } else if (hx6VarB.equals(hx6.b("json"))) {
                    aVarJ = a1b.i(new String(kw6VarE.a(), Charset.forName("UTF-8")));
                } else {
                    x2b.f("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", hx6VarB);
                }
                aVarJ.c(i07Var3.f()).d(i07Var3.k()).h(i07Var3.h("tz-offset")).e(NetworkConnectionInfo.a().c(NetworkConnectionInfo.NetworkType.forNumber(i07Var3.g("net-type"))).b(NetworkConnectionInfo.MobileSubtype.forNumber(i07Var3.g("mobile-subtype"))).a());
                if (i07Var3.d() != null) {
                    aVarJ.b(i07Var3.d());
                }
                arrayList3.add(aVarJ.a());
            }
            aVarB.c(arrayList3);
            arrayList2.add(aVarB.a());
        }
        return gj1.a(arrayList2);
    }

    public d(Context context, aa3 aa3Var, aa3 aa3Var2) {
        this(context, aa3Var, aa3Var2, 130000);
    }
}
