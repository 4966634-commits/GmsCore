package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.internal.wear_companion.zzfjl;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import okhttp3.ConnectionSpec;
import okhttp3.OkHttpClient;
import okhttp3.TlsVersion;
import okhttp3.logging.HttpLoggingInterceptor;
import org.simpleframework.xml.convert.AnnotationStrategy;
import org.simpleframework.xml.core.Persister;

/* loaded from: classes3.dex */
public class zzfjf<RestService> {
    private RestService zza;
    private Class<RestService> zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private zzfjj zzg;
    private boolean zzh;

    public zzfjf(Class<RestService> cls, zzfjj zzfjjVar, boolean z) {
        this.zzb = cls;
        this.zzg = zzfjjVar;
        this.zzh = z;
    }

    private void zzn(String str) {
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("http://");
        if (lowerCase.startsWith("https://")) {
            OdsaLog.w("this is not FQDN. : ".concat(str));
        } else if (zStartsWith) {
            OdsaLog.w("this is not FQDN. and not HTTPS : ".concat(str));
        } else {
            str = "https://".concat(str);
        }
        zze(str);
    }

    public void zza(String str) {
        zzn(str);
        zzfjl zzfjlVar = new zzfjl();
        if (OdsaLog.isShipBuild()) {
            zzfjlVar.zza(zzfjl.zza.USER);
        } else {
            zzfjlVar.zza(zzfjl.zza.ENG);
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        if (str.startsWith("https://")) {
            OdsaLog.d("SET TLS ConnectionSpec");
            builder.connectionSpecs(Collections.singletonList(new ConnectionSpec.Builder(ConnectionSpec.COMPATIBLE_TLS).tlsVersions(TlsVersion.TLS_1_2).build()));
        }
        zzfiz zzfizVar = null;
        if (zzfhd.zza().zzad()) {
            builder.addInterceptor(new zzfja(this, zzfizVar));
            builder.addInterceptor(new zzfje(this, zzfizVar));
        } else {
            builder.cookieJar(new zzfiy());
            HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
            if (!OdsaLog.isShipBuild()) {
                httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
                builder.addNetworkInterceptor(httpLoggingInterceptor);
            }
        }
        builder.addInterceptor(zzfjlVar);
        builder.addInterceptor(new zzfjd(this, zzfizVar));
        builder.interceptors().add(new zzfjk(this.zzg));
        builder.followRedirects(false);
        if (this.zzh) {
            OdsaLog.d("increase timeout to 20 secs");
            TimeUnit timeUnit = TimeUnit.SECONDS;
            builder.connectTimeout(20L, timeUnit);
            builder.readTimeout(20L, timeUnit);
        }
        zzjam zzjamVar = new zzjam();
        zzjamVar.zzb("yyyy-MM-dd HH:mm:ss");
        zzjamVar.zza();
        zzjal zzjalVarZzc = zzjamVar.zzc();
        zzkae zzkaeVar = new zzkae();
        zzkaeVar.zzb(this.zzc);
        zzkaeVar.zzd(Executors.newSingleThreadExecutor());
        zzkaeVar.zzc(new zzfjg(zzkan.zzf(zzjalVarZzc), zzkaq.zzf(new Persister(new AnnotationStrategy()))));
        OkHttpClient okHttpClientBuild = builder.build();
        Objects.requireNonNull(okHttpClientBuild, "client == null");
        zzkaeVar.zza(okHttpClientBuild);
        this.zza = (RestService) zzkaeVar.zze().zza(this.zzb);
    }

    public void zzb(String str) {
        String str2 = this.zzc;
        if (str2 != null && str2.startsWith("https://")) {
            this.zzc = this.zzc.replaceFirst("https://", "http://");
        }
        zzd(str);
        zza(this.zzc);
    }

    public void zzc(String str) {
        String str2 = this.zzc;
        if (str2 != null && str2.startsWith("http://")) {
            this.zzc = this.zzc.replaceFirst("http://", "https://");
        }
        zzd(str);
        zza(this.zzc);
    }

    public void zzd(String str) {
        try {
            URL url = new URL(this.zzc);
            if (str != null) {
                this.zze = Integer.toString(url.getPort());
                this.zzc = url.getProtocol() + "://" + url.getHost() + ":" + Integer.parseInt(str) + "/";
                return;
            }
            String str2 = this.zze;
            if (str2 != null) {
                if (Integer.parseInt(str2) == -1) {
                    this.zzc = url.getProtocol() + "://" + url.getHost() + "/";
                } else {
                    this.zzc = url.getProtocol() + "://" + url.getHost() + ":" + Integer.parseInt(this.zze) + "/";
                }
                this.zze = null;
            }
        } catch (MalformedURLException e) {
            e.toString();
            OdsaLog.d("replacePortonUrl - MalformedURLException : ".concat(e.toString()));
        }
    }

    public void zze(String str) {
        try {
            URL url = new URL(str);
            this.zzc = url.getProtocol() + "://" + url.getAuthority() + "/";
            this.zzf = url.getHost();
            String path = url.getPath();
            if (path.startsWith("/") && path.length() > 1) {
                this.zzd = path.substring(1, path.length());
            }
            if (this.zzd == null) {
                this.zzd = "";
            }
        } catch (MalformedURLException e) {
            e.toString();
            OdsaLog.d("MalformedURLException : ".concat(e.toString()));
        }
        OdsaLog.d("mBaseUrl : ".concat(String.valueOf(this.zzc)));
        OdsaLog.d("mPath : ".concat(String.valueOf(this.zzd)));
    }

    public RestService zzf() {
        return this.zza;
    }

    public Class<RestService> zzg() {
        return this.zzb;
    }

    public String zzh() {
        return this.zzc;
    }

    public String zzi() {
        return this.zzd;
    }

    public String zzj() {
        return this.zze;
    }

    public String zzk() {
        return this.zzf;
    }

    public zzfjj zzl() {
        return this.zzg;
    }

    public boolean zzm() {
        return this.zzh;
    }
}
