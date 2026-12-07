package com.heytap.httpdns;

import android.content.SharedPreferences;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.httpdns.allnetHttpDns.AllnetDnsConfig;
import com.heytap.httpdns.allnetHttpDns.AllnetHttpDnsLogic;
import com.heytap.httpdns.dns.DnsCombineLogic;
import com.heytap.httpdns.dnsList.DnsIPServiceLogic;
import com.heytap.httpdns.domainUnit.DomainUnitLogic;
import com.heytap.httpdns.env.DeviceResource;
import com.heytap.httpdns.serverHost.DnsServerClient;
import com.heytap.httpdns.serverHost.DnsServerHostGet;
import com.heytap.httpdns.serverHost.ServerHostManager;
import com.heytap.httpdns.whilteList.DomainWhiteLogic;
import com.heytap.nearx.taphttp.core.HeyCenter;
import com.oplus.aiunit.vision.aw9;
import com.oplus.aiunit.vision.bm9;
import com.oplus.aiunit.vision.cm9;
import com.oplus.aiunit.vision.er9;
import com.oplus.aiunit.vision.fh6;
import com.oplus.aiunit.vision.ig6;
import com.oplus.aiunit.vision.jk8;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.nn9;
import com.oplus.aiunit.vision.pv9;
import com.oplus.aiunit.vision.xc9;
import com.oplus.aiunit.vision.xo9;
import com.oplus.aiunit.vision.yy6;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u0000 Y2\u00020\u0001:\u0001.BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010,\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u00104\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0017\u0010:\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R$\u0010A\u001a\u0004\u0018\u00010;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010G\u001a\u0004\bH\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010JR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006Z"}, d2 = {"Lcom/heytap/httpdns/HttpDnsCore;", "Lcom/oplus/aiunit/vision/bm9;", "Lcom/heytap/nearx/taphttp/core/HeyCenter;", "heyCenter", "Lcom/oplus/aiunit/vision/yy6;", "envVar", "Lcom/oplus/aiunit/vision/cm9;", "httpDnsConfig", "Lcom/heytap/httpdns/allnetHttpDns/a;", "allnetDnsConfig", "Lcom/heytap/httpdns/HttpDnsDao;", "dnsDao", "Landroid/content/SharedPreferences;", "spConfig", "Lcom/oplus/aiunit/vision/xo9;", "appTrace", "Ljava/util/concurrent/ExecutorService;", "executorService", "<init>", "(Lcom/heytap/nearx/taphttp/core/HeyCenter;Lcom/oplus/aiunit/vision/yy6;Lcom/oplus/aiunit/vision/cm9;Lcom/heytap/httpdns/allnetHttpDns/a;Lcom/heytap/httpdns/HttpDnsDao;Landroid/content/SharedPreferences;Lcom/oplus/aiunit/vision/xo9;Ljava/util/concurrent/ExecutorService;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "Lcom/heytap/httpdns/whilteList/DomainWhiteLogic;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/httpdns/whilteList/DomainWhiteLogic;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/httpdns/whilteList/DomainWhiteLogic;", "whiteDnsLogic", "Lcom/heytap/httpdns/domainUnit/DomainUnitLogic;", "b", "Lcom/heytap/httpdns/domainUnit/DomainUnitLogic;", "getDnUnitLogic", "()Lcom/heytap/httpdns/domainUnit/DomainUnitLogic;", "setDnUnitLogic", "(Lcom/heytap/httpdns/domainUnit/DomainUnitLogic;)V", "dnUnitLogic", "Lcom/heytap/httpdns/dns/DnsCombineLogic;", "c", "Lcom/heytap/httpdns/dns/DnsCombineLogic;", "getDnsCombineLogic", "()Lcom/heytap/httpdns/dns/DnsCombineLogic;", "setDnsCombineLogic", "(Lcom/heytap/httpdns/dns/DnsCombineLogic;)V", "dnsCombineLogic", "Lcom/heytap/httpdns/dnsList/DnsIPServiceLogic;", "d", "Lcom/heytap/httpdns/dnsList/DnsIPServiceLogic;", "getDnsIPServiceLogic", "()Lcom/heytap/httpdns/dnsList/DnsIPServiceLogic;", "setDnsIPServiceLogic", "(Lcom/heytap/httpdns/dnsList/DnsIPServiceLogic;)V", "dnsIPServiceLogic", "Lcom/heytap/httpdns/env/DeviceResource;", "e", "Lcom/heytap/httpdns/env/DeviceResource;", "f", "()Lcom/heytap/httpdns/env/DeviceResource;", "deviceResource", "Lcom/heytap/httpdns/serverHost/ServerHostManager;", "Lcom/heytap/httpdns/serverHost/ServerHostManager;", "g", "()Lcom/heytap/httpdns/serverHost/ServerHostManager;", "setHostManager", "(Lcom/heytap/httpdns/serverHost/ServerHostManager;)V", "hostManager", "Lcom/oplus/aiunit/vision/jk8;", "Lkotlin/Lazy;", "getGlsbHandler", "()Lcom/oplus/aiunit/vision/jk8;", "glsbHandler", "Lcom/heytap/nearx/taphttp/core/HeyCenter;", "getHeyCenter", "()Lcom/heytap/nearx/taphttp/core/HeyCenter;", "Lcom/oplus/aiunit/vision/yy6;", "j", "Lcom/oplus/aiunit/vision/cm9;", "k", "Lcom/heytap/httpdns/allnetHttpDns/a;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/httpdns/HttpDnsDao;", "getDnsDao", "()Lcom/heytap/httpdns/HttpDnsDao;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/content/SharedPreferences;", "getSpConfig", "()Landroid/content/SharedPreferences;", "n", "Ljava/util/concurrent/ExecutorService;", TtmlNode.TAG_P, "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class HttpDnsCore implements bm9 {
    public static volatile xc9<String> o;

    /* renamed from: p, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final DomainWhiteLogic whiteDnsLogic;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public DomainUnitLogic dnUnitLogic;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public DnsCombineLogic dnsCombineLogic;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public DnsIPServiceLogic dnsIPServiceLogic;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final DeviceResource deviceResource;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public ServerHostManager hostManager;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy glsbHandler;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final HeyCenter heyCenter;

    /* renamed from: i, reason: from kotlin metadata */
    public final yy6 envVar;

    /* renamed from: j, reason: from kotlin metadata */
    public final cm9 httpDnsConfig;

    /* renamed from: k, reason: from kotlin metadata */
    public final AllnetDnsConfig allnetDnsConfig;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final HttpDnsDao dnsDao;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final SharedPreferences spConfig;

    /* renamed from: n, reason: from kotlin metadata */
    public final ExecutorService executorService;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/heytap/httpdns/HttpDnsCore$1$1"}, k = 3, mv = {1, 4, 0})
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            HttpDnsCore.this.getWhiteDnsLogic().A(HttpDnsCore.this.httpDnsConfig.c());
        }
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"com/heytap/httpdns/HttpDnsCore$1$3", "Lcom/oplus/aiunit/vision/pv9;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements pv9 {
        public b() {
        }
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"com/heytap/httpdns/HttpDnsCore$1$4", "Lcom/oplus/aiunit/vision/aw9;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class c implements aw9 {
        public c() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/httpdns/HttpDnsCore$d;", "", "<init>", "()V", "Ljava/util/concurrent/ExecutorService;", "executor", "Lcom/oplus/aiunit/vision/xc9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/concurrent/ExecutorService;)Lcom/oplus/aiunit/vision/xc9;", "HEADE_CACHE", "Lcom/oplus/aiunit/vision/xc9;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.httpdns.HttpDnsCore$d, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @Nullable
        public final xc9<String> a(@NotNull ExecutorService executor) {
            Intrinsics.checkNotNullParameter(executor, "executor");
            if (HttpDnsCore.o == null) {
                synchronized (HttpDnsCore.class) {
                    try {
                        if (HttpDnsCore.o == null) {
                            HttpDnsCore.o = xc9.INSTANCE.b(executor);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return HttpDnsCore.o;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public HttpDnsCore(@NotNull HeyCenter heyCenter, @NotNull yy6 envVar, @NotNull cm9 httpDnsConfig, @NotNull AllnetDnsConfig allnetDnsConfig, @NotNull HttpDnsDao dnsDao, @NotNull SharedPreferences spConfig, @Nullable xo9 xo9Var, @Nullable ExecutorService executorService) {
        Intrinsics.checkNotNullParameter(heyCenter, "heyCenter");
        Intrinsics.checkNotNullParameter(envVar, "envVar");
        Intrinsics.checkNotNullParameter(httpDnsConfig, "httpDnsConfig");
        Intrinsics.checkNotNullParameter(allnetDnsConfig, "allnetDnsConfig");
        Intrinsics.checkNotNullParameter(dnsDao, "dnsDao");
        Intrinsics.checkNotNullParameter(spConfig, "spConfig");
        this.heyCenter = heyCenter;
        this.envVar = envVar;
        this.httpDnsConfig = httpDnsConfig;
        this.allnetDnsConfig = allnetDnsConfig;
        this.dnsDao = dnsDao;
        this.spConfig = spConfig;
        this.executorService = executorService;
        Object objF = heyCenter.f(er9.class);
        Intrinsics.checkNotNull(objF);
        er9 er9Var = (er9) objF;
        nn9 nn9Var = (nn9) heyCenter.f(nn9.class);
        DeviceResource deviceResource = new DeviceResource(heyCenter.getContext(), heyCenter.getLogger(), spConfig, er9Var, executorService != null ? executorService : HeyCenter.INSTANCE.b());
        this.deviceResource = deviceResource;
        this.hostManager = new ServerHostManager(envVar, httpDnsConfig, deviceResource, dnsDao, nn9Var);
        Lazy lazy = LazyKt.lazy(new Function0<DnsServerClient>() { // from class: com.heytap.httpdns.HttpDnsCore$$special$$inlined$apply$lambda$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DnsServerClient invoke() {
                yy6 yy6Var = this.this$0.envVar;
                n2b logger = this.this$0.getDeviceResource().getLogger();
                HttpDnsCore.a(this.this$0);
                return new DnsServerClient(yy6Var, logger, null, DnsServerHostGet.d.a(this.this$0.envVar, this.this$0.getHostManager()), this.this$0.getDeviceResource());
            }
        });
        DomainWhiteLogic domainWhiteLogic = new DomainWhiteLogic(envVar, httpDnsConfig, deviceResource, dnsDao, (DnsServerClient) lazy.getValue(), nn9Var);
        this.whiteDnsLogic = domainWhiteLogic;
        deviceResource.getIoExecutor().execute(new a());
        heyCenter.c(new fh6(domainWhiteLogic, heyCenter.getLogger()));
        if (httpDnsConfig.getEnable() || allnetDnsConfig.getEnable()) {
            DnsCombineLogic dnsCombineLogic = new DnsCombineLogic(envVar, httpDnsConfig, deviceResource, dnsDao, (DnsServerClient) lazy.getValue(), nn9Var);
            AllnetHttpDnsLogic.INSTANCE.d(envVar.getRegion());
            heyCenter.c(new ig6(dnsCombineLogic, heyCenter.getLogger(), httpDnsConfig.getEnable(), allnetDnsConfig.getEnable(), allnetDnsConfig.getExtDnsCallback()));
            Unit unit = Unit.INSTANCE;
            this.dnsCombineLogic = dnsCombineLogic;
            this.dnUnitLogic = new DomainUnitLogic(httpDnsConfig, deviceResource, dnsDao, nn9Var);
            this.dnsIPServiceLogic = new DnsIPServiceLogic(httpDnsConfig, deviceResource, dnsDao);
        }
        if (allnetDnsConfig.getEnable()) {
            AllnetHttpDnsLogic.INSTANCE.c(deviceResource.getContext(), allnetDnsConfig.getRegion(), allnetDnsConfig.getAppId(), allnetDnsConfig.getAppSecret(), executorService != null ? executorService : HeyCenter.INSTANCE.b(), deviceResource);
        }
        heyCenter.d(new b());
        heyCenter.e(new c());
        this.glsbHandler = LazyKt.lazy(new Function0<jk8>() { // from class: com.heytap.httpdns.HttpDnsCore$glsbHandler$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final jk8 invoke() {
                return new jk8(this.this$0);
            }
        });
    }

    public static final /* synthetic */ xo9 a(HttpDnsCore httpDnsCore) {
        httpDnsCore.getClass();
        return null;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final DeviceResource getDeviceResource() {
        return this.deviceResource;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final ServerHostManager getHostManager() {
        return this.hostManager;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final DomainWhiteLogic getWhiteDnsLogic() {
        return this.whiteDnsLogic;
    }

    public final void i() {
        this.whiteDnsLogic.u();
    }
}
