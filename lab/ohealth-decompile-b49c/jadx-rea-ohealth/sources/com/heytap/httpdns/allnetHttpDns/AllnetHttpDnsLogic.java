package com.heytap.httpdns.allnetHttpDns;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.httpdns.HttpDnsDao;
import com.heytap.httpdns.env.ApiEnv;
import com.heytap.httpdns.env.DeviceResource;
import com.oplus.aiunit.vision.i90;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.y85;
import com.oplus.aiunit.vision.ypl;
import com.oplus.aiunit.vision.yy6;
import com.platform.account.webview.constant.Constants;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 =2\u00020\u0001:\u0001\u001aB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010'R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u00108\u001a\u0004\b4\u00109R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010:\u001a\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/heytap/httpdns/allnetHttpDns/AllnetHttpDnsLogic;", "", "Lcom/oplus/aiunit/vision/yy6;", "envVariant", "Lcom/heytap/httpdns/HttpDnsDao;", "httpDnsDao", "Lcom/heytap/httpdns/env/DeviceResource;", "deviceResource", "Lcom/heytap/httpdns/allnetHttpDns/a;", "allnetDnsConfig", "<init>", "(Lcom/oplus/aiunit/vision/yy6;Lcom/heytap/httpdns/HttpDnsDao;Lcom/heytap/httpdns/env/DeviceResource;Lcom/heytap/httpdns/allnetHttpDns/a;)V", "", "host", Constants.KEY_WEB_URL, "", "onlyCache", "", "Lokhttp3/httpdns/IpInfo;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "f", "(Lokhttp3/httpdns/IpInfo;)V", "Landroid/content/Context;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "getMAppContext", "()Landroid/content/Context;", "mAppContext", "Lcom/oplus/aiunit/vision/n2b;", "b", "j", "()Lcom/oplus/aiunit/vision/n2b;", "logger", "Ljava/util/concurrent/ExecutorService;", "c", "getThreadExecutor", "()Ljava/util/concurrent/ExecutorService;", "threadExecutor", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/heytap/httpdns/allnetHttpDns/AllnetDnsSub;", "d", "Ljava/util/concurrent/ConcurrentHashMap;", "subMap", "e", "Z", "isExtDnsSupport", "Lcom/oplus/aiunit/vision/yy6;", "getEnvVariant", "()Lcom/oplus/aiunit/vision/yy6;", "g", "Lcom/heytap/httpdns/HttpDnsDao;", "getHttpDnsDao", "()Lcom/heytap/httpdns/HttpDnsDao;", "Lcom/heytap/httpdns/env/DeviceResource;", "()Lcom/heytap/httpdns/env/DeviceResource;", "Lcom/heytap/httpdns/allnetHttpDns/a;", "getAllnetDnsConfig", "()Lcom/heytap/httpdns/allnetHttpDns/a;", "o", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class AllnetHttpDnsLogic {
    public static i90 m;
    public static AllnetHttpDnsLogic n;

    /* renamed from: a, reason: from kotlin metadata */
    public final Lazy mAppContext;

    /* renamed from: b, reason: from kotlin metadata */
    public final Lazy logger;

    /* renamed from: c, reason: from kotlin metadata */
    public final Lazy threadExecutor;

    /* renamed from: d, reason: from kotlin metadata */
    public final ConcurrentHashMap<String, AllnetDnsSub> subMap;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean isExtDnsSupport;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final yy6 envVariant;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final HttpDnsDao httpDnsDao;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final DeviceResource deviceResource;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final AllnetDnsConfig allnetDnsConfig;

    /* renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String j = "AllnetHttpDnsLogic";
    public static String k = "";
    public static boolean l = true;

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJA\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001e\u001a\u00020\u00162\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010!R\u0018\u0010(\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/heytap/httpdns/allnetHttpDns/AllnetHttpDnsLogic$a;", "", "<init>", "()V", "", "region", "", "d", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "appId", "appSecret", "Ljava/util/concurrent/ExecutorService;", "executor", "Lcom/heytap/httpdns/env/DeviceResource;", "deviceResource", "Lcom/heytap/httpdns/allnetHttpDns/AllnetHttpDnsLogic;", "c", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;Lcom/heytap/httpdns/env/DeviceResource;)Lcom/heytap/httpdns/allnetHttpDns/AllnetHttpDnsLogic;", "host", Constants.KEY_WEB_URL, "", "onlyCache", "", "Lokhttp3/httpdns/IpInfo;", "b", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/util/List;", "", "port", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Z", "TAG", "Ljava/lang/String;", "Lcom/oplus/aiunit/vision/i90;", "globalCallback", "Lcom/oplus/aiunit/vision/i90;", "globalEnabled", "Z", "regionForExtDns", "sSimpleInstance", "Lcom/heytap/httpdns/allnetHttpDns/AllnetHttpDnsLogic;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.httpdns.allnetHttpDns.AllnetHttpDnsLogic$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        public final boolean a(@Nullable Context context, @Nullable String host, @Nullable Integer port, @Nullable String url) {
            i90 i90Var = AllnetHttpDnsLogic.m;
            if (i90Var != null) {
                return i90Var.a(context, host, port, url);
            }
            return false;
        }

        @Nullable
        public final List<IpInfo> b(@NotNull String host, @NotNull String url, boolean onlyCache) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(url, "url");
            AllnetHttpDnsLogic allnetHttpDnsLogic = AllnetHttpDnsLogic.n;
            if (allnetHttpDnsLogic != null) {
                return allnetHttpDnsLogic.h(host, url, onlyCache);
            }
            return null;
        }

        @Nullable
        public final AllnetHttpDnsLogic c(@Nullable Context context, @NotNull String region, @NotNull String appId, @NotNull String appSecret, @NotNull ExecutorService executor, @NotNull DeviceResource deviceResource) {
            AllnetHttpDnsLogic allnetHttpDnsLogic;
            Intrinsics.checkNotNullParameter(region, "region");
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(appSecret, "appSecret");
            Intrinsics.checkNotNullParameter(executor, "executor");
            Intrinsics.checkNotNullParameter(deviceResource, "deviceResource");
            if (context == null) {
                return null;
            }
            if (AllnetHttpDnsLogic.n != null) {
                return AllnetHttpDnsLogic.n;
            }
            synchronized (AllnetHttpDnsLogic.class) {
                try {
                    if (AllnetHttpDnsLogic.n == null) {
                        AllnetHttpDnsLogic.k = region;
                        ApiEnv apiEnv = ApiEnv.RELEASE;
                        String upperCase = region.toUpperCase();
                        Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase()");
                        yy6 yy6Var = new yy6(apiEnv, upperCase);
                        HttpDnsDao httpDnsDaoB = HttpDnsDao.Companion.b(HttpDnsDao.INSTANCE, context, null, null, null, 14, null);
                        context.getSharedPreferences("allnetHttpDnsInstance", 0);
                        allnetHttpDnsLogic = new AllnetHttpDnsLogic(yy6Var, httpDnsDaoB, deviceResource, new AllnetDnsConfig(true, region, appId, appSecret, null, 16, null));
                        AllnetHttpDnsLogic.n = allnetHttpDnsLogic;
                    } else {
                        allnetHttpDnsLogic = AllnetHttpDnsLogic.n;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return allnetHttpDnsLogic;
        }

        public final void d(@NotNull String region) {
            Intrinsics.checkNotNullParameter(region, "region");
            AllnetHttpDnsLogic.k = region;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AllnetHttpDnsLogic(@NotNull yy6 envVariant, @NotNull HttpDnsDao httpDnsDao, @NotNull DeviceResource deviceResource, @NotNull AllnetDnsConfig allnetDnsConfig) {
        Intrinsics.checkNotNullParameter(envVariant, "envVariant");
        Intrinsics.checkNotNullParameter(httpDnsDao, "httpDnsDao");
        Intrinsics.checkNotNullParameter(deviceResource, "deviceResource");
        Intrinsics.checkNotNullParameter(allnetDnsConfig, "allnetDnsConfig");
        this.envVariant = envVariant;
        this.httpDnsDao = httpDnsDao;
        this.deviceResource = deviceResource;
        this.allnetDnsConfig = allnetDnsConfig;
        this.mAppContext = LazyKt.lazy(new Function0<Context>() { // from class: com.heytap.httpdns.allnetHttpDns.AllnetHttpDnsLogic$mAppContext$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Context invoke() {
                return this.this$0.getDeviceResource().getContext().getApplicationContext();
            }
        });
        this.logger = LazyKt.lazy(new Function0<n2b>() { // from class: com.heytap.httpdns.allnetHttpDns.AllnetHttpDnsLogic$logger$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final n2b invoke() {
                return this.this$0.getDeviceResource().getLogger();
            }
        });
        this.threadExecutor = LazyKt.lazy(new Function0<ExecutorService>() { // from class: com.heytap.httpdns.allnetHttpDns.AllnetHttpDnsLogic$threadExecutor$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ExecutorService invoke() {
                return this.this$0.getDeviceResource().getIoExecutor();
            }
        });
        this.subMap = new ConcurrentHashMap<>();
        if (allnetDnsConfig.getAppId().length() == 0) {
            throw new IllegalArgumentException("appId cannot be null");
        }
        if (allnetDnsConfig.getAppSecret().length() == 0) {
            throw new IllegalArgumentException("appSecret cannot be null");
        }
        n2b.b(j(), j, "init. appId:" + allnetDnsConfig + ".appId, appSecret:" + allnetDnsConfig + ".appSecret", null, null, 12, null);
        this.isExtDnsSupport = envVariant.getIsRegionCN();
    }

    public final void f(IpInfo ipInfo) throws UnknownHostException {
        try {
            if (ypl.a(ipInfo.getIp())) {
                InetAddress byAddress = InetAddress.getByAddress(ipInfo.getHost(), ypl.d(ipInfo.getIp()));
                ipInfo.setInetAddress(byAddress);
                ipInfo.setInetAddressList(new CopyOnWriteArrayList<>(CollectionsKt.listOf(byAddress)));
            } else if (ypl.c(ipInfo.getIp())) {
                InetAddress byName = InetAddress.getByName(ipInfo.getIp());
                ipInfo.setInetAddress(byName);
                ipInfo.setInetAddressList(new CopyOnWriteArrayList<>(CollectionsKt.listOf(byName)));
            }
        } catch (UnknownHostException unused) {
            n2b.d(j(), j, "create inetAddress fail " + ipInfo.getIp(), null, null, 12, null);
        }
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final DeviceResource getDeviceResource() {
        return this.deviceResource;
    }

    public final List<IpInfo> h(String host, String url, boolean onlyCache) throws UnknownHostException {
        if (!this.isExtDnsSupport) {
            return null;
        }
        if (host.length() == 0) {
            n2b.l(j(), j, "ignore empty host. url:" + url, null, null, 12, null);
            return null;
        }
        if (!l) {
            n2b.b(j(), j, "allnet global disabled. ignore host:" + host, null, null, 12, null);
            return null;
        }
        if (ypl.b(host)) {
            n2b.l(j(), j, "ignore ip. host(" + host + ')', null, null, 12, null);
            return null;
        }
        List<IpInfo> listI = i(host, url, onlyCache);
        if (listI == null) {
            return null;
        }
        Iterator<T> it = listI.iterator();
        while (it.hasNext()) {
            f((IpInfo) it.next());
        }
        if (y85.a(Integer.valueOf(listI.size())) > 0) {
            n2b.h(j(), j, "lookup ext dns " + listI, null, null, 12, null);
        }
        return listI;
    }

    public final List<IpInfo> i(String host, String url, boolean onlyCache) {
        AllnetDnsSub allnetDnsSub;
        if (!l) {
            return null;
        }
        if (this.subMap.containsKey(host)) {
            AllnetDnsSub allnetDnsSub2 = this.subMap.get(host);
            Intrinsics.checkNotNull(allnetDnsSub2);
            allnetDnsSub = allnetDnsSub2;
            n2b.b(j(), j, "get exist sub(" + host + ')', null, null, 12, null);
        } else {
            allnetDnsSub = new AllnetDnsSub(host, this.envVariant, this.deviceResource, this.httpDnsDao);
            this.subMap.put(host, allnetDnsSub);
            n2b.b(j(), j, "create sub(" + host + ')', null, null, 12, null);
        }
        List<IpInfo> listH = allnetDnsSub.h(url, onlyCache, this.allnetDnsConfig.getAppId(), this.allnetDnsConfig.getAppSecret());
        if (allnetDnsSub.n()) {
            n2b.b(j(), j, "sub(" + host + ") still in the cache", null, null, 12, null);
            return listH;
        }
        allnetDnsSub.p();
        this.subMap.remove(host);
        n2b.b(j(), j, "sub (" + host + ") cache release", null, null, 12, null);
        return listH;
    }

    public final n2b j() {
        return (n2b) this.logger.getValue();
    }
}
