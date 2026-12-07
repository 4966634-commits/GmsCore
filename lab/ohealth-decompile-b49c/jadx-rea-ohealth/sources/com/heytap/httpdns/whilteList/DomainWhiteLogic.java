package com.heytap.httpdns.whilteList;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.common.util.TimeUtilKt;
import com.heytap.httpdns.HttpDnsDao;
import com.heytap.httpdns.dnsList.AddressInfo;
import com.heytap.httpdns.dnsList.DnsIPServiceLogic;
import com.heytap.httpdns.env.DeviceResource;
import com.heytap.httpdns.serverHost.DnsServerClient;
import com.heytap.nearx.taphttp.core.HeyCenter;
import com.oplus.aiunit.vision.cm9;
import com.oplus.aiunit.vision.d45;
import com.oplus.aiunit.vision.lyg;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.nn9;
import com.oplus.aiunit.vision.qf8;
import com.oplus.aiunit.vision.tg6;
import com.oplus.aiunit.vision.wo9;
import com.oplus.aiunit.vision.xc9;
import com.oplus.aiunit.vision.y85;
import com.oplus.aiunit.vision.yy6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 [2\u00020\u0001:\u0001*B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u0019J\u001d\u0010 \u001a\u00020\u00142\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010\u001cJ\r\u0010#\u001a\u00020\u001a¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u001a¢\u0006\u0004\b%\u0010$J\u001f\u0010'\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R!\u00104\u001a\b\u0012\u0004\u0012\u0002000/8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010+\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001b\u0010<\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010+\u001a\u0004\b:\u0010;R'\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u001e0=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010+\u001a\u0004\b?\u0010@R!\u0010F\u001a\b\u0012\u0004\u0012\u0002000B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010+\u001a\u0004\bD\u0010ER!\u0010K\u001a\b\u0012\u0004\u0012\u0002000G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010+\u001a\u0004\bI\u0010JR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b2\u0010W\u001a\u0004\bX\u0010YR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bX\u0010Z\u001a\u0004\b[\u0010\\R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bD\u0010]\u001a\u0004\b^\u0010_¨\u0006`"}, d2 = {"Lcom/heytap/httpdns/whilteList/DomainWhiteLogic;", "", "Lcom/oplus/aiunit/vision/yy6;", "dnsEnv", "Lcom/oplus/aiunit/vision/cm9;", "dnsConfig", "Lcom/heytap/httpdns/env/DeviceResource;", "deviceResource", "Lcom/heytap/httpdns/HttpDnsDao;", "databaseHelper", "Lcom/heytap/httpdns/serverHost/DnsServerClient;", "dnsServiceClient", "Lcom/oplus/aiunit/vision/nn9;", "statHelper", "<init>", "(Lcom/oplus/aiunit/vision/yy6;Lcom/oplus/aiunit/vision/cm9;Lcom/heytap/httpdns/env/DeviceResource;Lcom/heytap/httpdns/HttpDnsDao;Lcom/heytap/httpdns/serverHost/DnsServerClient;Lcom/oplus/aiunit/vision/nn9;)V", "", "path", "host", NotificationCompat.CATEGORY_MESSAGE, "", "y", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "z", "B", "()V", "", "v", "(Ljava/lang/String;)Z", "u", "", "dnList", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/util/List;)V", "t", "w", "()Z", "x", "carrier", "j", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/n2b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", TtmlNode.TAG_P, "()Lcom/oplus/aiunit/vision/n2b;", "logger", "Lcom/oplus/aiunit/vision/xc9;", "Lcom/heytap/httpdns/whilteList/DomainWhiteEntity;", "b", "k", "()Lcom/oplus/aiunit/vision/xc9;", "cache", "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isRequestFlying", "d", "q", "()Ljava/lang/String;", "packageName", "Lcom/oplus/aiunit/vision/tg6;", "e", CmcdData.STREAMING_FORMAT_SS, "()Lcom/oplus/aiunit/vision/tg6;", "whiteRequest", "Lcom/oplus/aiunit/vision/d45;", "f", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/d45;", "databaseLoader", "Lcom/oplus/aiunit/vision/lyg;", "g", "r", "()Lcom/oplus/aiunit/vision/lyg;", "requestNetList", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/yy6;", "getDnsEnv", "()Lcom/oplus/aiunit/vision/yy6;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/cm9;", "getDnsConfig", "()Lcom/oplus/aiunit/vision/cm9;", "Lcom/heytap/httpdns/env/DeviceResource;", "n", "()Lcom/heytap/httpdns/env/DeviceResource;", "Lcom/heytap/httpdns/HttpDnsDao;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/httpdns/HttpDnsDao;", "Lcom/heytap/httpdns/serverHost/DnsServerClient;", "o", "()Lcom/heytap/httpdns/serverHost/DnsServerClient;", "Lcom/oplus/aiunit/vision/nn9;", "getStatHelper", "()Lcom/oplus/aiunit/vision/nn9;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class DomainWhiteLogic {
    public static volatile xc9<DomainWhiteEntity> n;

    /* renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final Lazy logger;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy cache;

    /* renamed from: c, reason: from kotlin metadata */
    public final AtomicBoolean isRequestFlying;

    /* renamed from: d, reason: from kotlin metadata */
    public final Lazy packageName;

    /* renamed from: e, reason: from kotlin metadata */
    public final Lazy whiteRequest;

    /* renamed from: f, reason: from kotlin metadata */
    public final Lazy databaseLoader;

    /* renamed from: g, reason: from kotlin metadata */
    public final Lazy requestNetList;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final yy6 dnsEnv;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final cm9 dnsConfig;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final DeviceResource deviceResource;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final HttpDnsDao databaseHelper;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public final DnsServerClient dnsServiceClient;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public final nn9 statHelper;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/heytap/httpdns/whilteList/DomainWhiteLogic$a;", "", "<init>", "()V", "Ljava/util/concurrent/ExecutorService;", "executor", "Lcom/oplus/aiunit/vision/xc9;", "Lcom/heytap/httpdns/whilteList/DomainWhiteEntity;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/concurrent/ExecutorService;)Lcom/oplus/aiunit/vision/xc9;", "", "KEY_DN_LIST_PULL_TIME", "Ljava/lang/String;", "SINGLE_CACHE", "Lcom/oplus/aiunit/vision/xc9;", "TAG", "WHITE_DOMAIN_IN_CACHE_KEY", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.httpdns.whilteList.DomainWhiteLogic$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final xc9<DomainWhiteEntity> a(@NotNull ExecutorService executor) {
            Intrinsics.checkNotNullParameter(executor, "executor");
            if (DomainWhiteLogic.n == null) {
                synchronized (DomainWhiteLogic.class) {
                    try {
                        if (DomainWhiteLogic.n == null) {
                            DomainWhiteLogic.n = xc9.INSTANCE.b(executor);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            xc9<DomainWhiteEntity> xc9Var = DomainWhiteLogic.n;
            Intrinsics.checkNotNull(xc9Var);
            return xc9Var;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DomainWhiteLogic(@NotNull yy6 dnsEnv, @NotNull cm9 dnsConfig, @NotNull DeviceResource deviceResource, @NotNull HttpDnsDao databaseHelper, @Nullable DnsServerClient dnsServerClient, @Nullable nn9 nn9Var) {
        Intrinsics.checkNotNullParameter(dnsEnv, "dnsEnv");
        Intrinsics.checkNotNullParameter(dnsConfig, "dnsConfig");
        Intrinsics.checkNotNullParameter(deviceResource, "deviceResource");
        Intrinsics.checkNotNullParameter(databaseHelper, "databaseHelper");
        this.dnsEnv = dnsEnv;
        this.dnsConfig = dnsConfig;
        this.deviceResource = deviceResource;
        this.databaseHelper = databaseHelper;
        this.dnsServiceClient = dnsServerClient;
        this.statHelper = nn9Var;
        this.logger = LazyKt.lazy(new Function0<n2b>() { // from class: com.heytap.httpdns.whilteList.DomainWhiteLogic$logger$2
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
        this.cache = LazyKt.lazy(new Function0<xc9<DomainWhiteEntity>>() { // from class: com.heytap.httpdns.whilteList.DomainWhiteLogic$cache$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final xc9<DomainWhiteEntity> invoke() {
                return DomainWhiteLogic.INSTANCE.a(this.this$0.getDeviceResource().getIoExecutor());
            }
        });
        this.isRequestFlying = new AtomicBoolean(false);
        this.packageName = LazyKt.lazy(new Function0<String>() { // from class: com.heytap.httpdns.whilteList.DomainWhiteLogic$packageName$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                wo9 wo9Var = (wo9) HeyCenter.INSTANCE.c(wo9.class);
                return y85.c(wo9Var != null ? wo9Var.a() : null);
            }
        });
        this.whiteRequest = LazyKt.lazy(new DomainWhiteLogic$whiteRequest$2(this));
        this.databaseLoader = LazyKt.lazy(new Function0<d45<DomainWhiteEntity>>() { // from class: com.heytap.httpdns.whilteList.DomainWhiteLogic$databaseLoader$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final d45<DomainWhiteEntity> invoke() {
                return this.this$0.k().d(new Function0<List<? extends DomainWhiteEntity>>() { // from class: com.heytap.httpdns.whilteList.DomainWhiteLogic$databaseLoader$2.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final List<? extends DomainWhiteEntity> invoke() {
                        return DomainWhiteLogic$databaseLoader$2.this.this$0.getDatabaseHelper().k();
                    }
                }).a("white_domain_cache_key");
            }
        });
        this.requestNetList = LazyKt.lazy(new Function0<lyg<DomainWhiteEntity>>() { // from class: com.heytap.httpdns.whilteList.DomainWhiteLogic$requestNetList$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final lyg<DomainWhiteEntity> invoke() {
                return this.this$0.k().c(new Function0<List<? extends DomainWhiteEntity>>() { // from class: com.heytap.httpdns.whilteList.DomainWhiteLogic$requestNetList$2.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final List<? extends DomainWhiteEntity> invoke() {
                        List<DomainWhiteEntity> listEmptyList;
                        if (!DomainWhiteLogic$requestNetList$2.this.this$0.isRequestFlying.compareAndSet(false, true)) {
                            n2b.l(DomainWhiteLogic$requestNetList$2.this.this$0.p(), "WhiteDnsLogic", "has already request white ..", null, null, 12, null);
                            return CollectionsKt.emptyList();
                        }
                        n2b.l(DomainWhiteLogic$requestNetList$2.this.this$0.p(), "WhiteDnsLogic", "send white list request.", null, null, 12, null);
                        DnsServerClient dnsServiceClient = DomainWhiteLogic$requestNetList$2.this.this$0.getDnsServiceClient();
                        if (dnsServiceClient == null || (listEmptyList = (List) dnsServiceClient.a(DomainWhiteLogic$requestNetList$2.this.this$0.s())) == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        } else if (!listEmptyList.isEmpty()) {
                            DomainWhiteLogic$requestNetList$2.this.this$0.getDatabaseHelper().u(listEmptyList);
                            DomainWhiteLogic$requestNetList$2.this.this$0.B();
                            n2b.b(DomainWhiteLogic$requestNetList$2.this.this$0.p(), "WhiteDnsLogic", "get white list from net ,size is " + listEmptyList.size() + ",update time " + TimeUtilKt.a(), null, null, 12, null);
                        }
                        DomainWhiteLogic$requestNetList$2.this.this$0.isRequestFlying.set(false);
                        return listEmptyList;
                    }
                }).b(new Function0<Boolean>() { // from class: com.heytap.httpdns.whilteList.DomainWhiteLogic$requestNetList$2.2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Boolean invoke() {
                        return Boolean.valueOf(invoke2());
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final boolean invoke2() {
                        return DomainWhiteLogic$requestNetList$2.this.this$0.w();
                    }
                }).a("white_domain_cache_key");
            }
        });
    }

    public final void A(@Nullable List<String> dnList) {
        if (dnList != null) {
            List<DomainWhiteEntity> listK = this.databaseHelper.k();
            long j = this.deviceResource.getSpConfig().getLong("dn_list_pull_time", 0L);
            if (listK.isEmpty() && Long.valueOf(j).equals(0L)) {
                n2b.b(p(), "WhiteDnsLogic", "setInnerWhiteList:" + dnList, null, null, 12, null);
                HttpDnsDao httpDnsDao = this.databaseHelper;
                List<String> list = dnList;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new DomainWhiteEntity((String) it.next(), 0L, 2, null));
                }
                httpDnsDao.u(arrayList);
            }
        }
    }

    public final synchronized void B() {
        this.deviceResource.getSpConfig().edit().putLong("dn_list_pull_time", TimeUtilKt.b()).apply();
    }

    @NotNull
    public final String j(@NotNull String host, @Nullable String carrier) {
        Intrinsics.checkNotNullParameter(host, "host");
        String strA = this.dnsConfig.a();
        if (StringsKt.isBlank(strA)) {
            strA = "-1";
        }
        return host + carrier + strA;
    }

    @NotNull
    public final xc9<DomainWhiteEntity> k() {
        return (xc9) this.cache.getValue();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final HttpDnsDao getDatabaseHelper() {
        return this.databaseHelper;
    }

    public final d45<DomainWhiteEntity> m() {
        return (d45) this.databaseLoader.getValue();
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final DeviceResource getDeviceResource() {
        return this.deviceResource;
    }

    @Nullable
    /* renamed from: o, reason: from getter */
    public final DnsServerClient getDnsServiceClient() {
        return this.dnsServiceClient;
    }

    public final n2b p() {
        return (n2b) this.logger.getValue();
    }

    public final String q() {
        return (String) this.packageName.getValue();
    }

    public final lyg<DomainWhiteEntity> r() {
        return (lyg) this.requestNetList.getValue();
    }

    public final tg6<List<DomainWhiteEntity>> s() {
        return (tg6) this.whiteRequest.getValue();
    }

    public final boolean t(@NotNull String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        long j = this.deviceResource.getSpConfig().getLong("dn_list_pull_time", 0L);
        List<DomainWhiteEntity> list = m().get();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((DomainWhiteEntity) it.next()).getHost());
        }
        if (arrayList.contains(host)) {
            n2b.b(p(), "WhiteDnsLogic", "host:" + host + " hit cache ,last update time is " + j, null, null, 12, null);
            if (j != 0) {
                return true;
            }
            r().c();
            return true;
        }
        if (j != 0 && !arrayList.isEmpty()) {
            n2b.b(p(), "WhiteDnsLogic", "host:" + host + " cache not hit ,last update time is " + j, null, null, 12, null);
            return false;
        }
        n2b.b(p(), "WhiteDnsLogic", "host:" + host + " not hit cache，local size is " + arrayList.size() + AbstractJsonLexerKt.COMMA + "last update time is " + j + " and will send request ", null, null, 12, null);
        r().c();
        return false;
    }

    public final void u() {
        if (m().get().isEmpty() || w()) {
            r().get();
        }
    }

    public final boolean v(@NotNull String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return this.deviceResource.getSpConfig().getBoolean("gslb_force_local_dns_" + host, false);
    }

    public final synchronized boolean w() {
        return TimeUtilKt.b() - this.deviceResource.getSpConfig().getLong("dn_list_pull_time", 0L) >= 604800000;
    }

    public final boolean x() {
        List<DomainWhiteEntity> list;
        boolean z = true;
        if (!this.isRequestFlying.compareAndSet(false, true)) {
            return false;
        }
        n2b.b(p(), "WhiteDnsLogic", "resend white list request.", null, null, 12, null);
        DnsServerClient dnsServerClient = this.dnsServiceClient;
        Boolean boolValueOf = null;
        if (dnsServerClient != null && (list = (List) dnsServerClient.a(s())) != null) {
            n2b.b(p(), "WhiteDnsLogic", "refresh white list from net ,size is " + list.size() + ",update time " + TimeUtilKt.a(), null, null, 12, null);
            if (list.isEmpty()) {
                z = false;
            } else {
                this.databaseHelper.u(list);
                B();
                k().a().a("white_domain_cache_key", list);
                qf8 qf8Var = qf8.b;
                List<DomainWhiteEntity> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((DomainWhiteEntity) it.next()).getHost());
                }
                qf8Var.a(arrayList);
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    Iterator<T> it3 = DnsIPServiceLogic.INSTANCE.a(this.deviceResource.getIoExecutor()).a().get(j(((DomainWhiteEntity) it2.next()).getHost(), this.deviceResource.getDeviceInfo().getCarrierName())).iterator();
                    while (it3.hasNext()) {
                        ((AddressInfo) it3.next()).setLatelyIp(null);
                    }
                }
            }
            boolValueOf = Boolean.valueOf(z);
        }
        this.isRequestFlying.set(false);
        return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
    }

    public final void y(String path, String host, String msg) {
        nn9 nn9Var = this.statHelper;
        if (nn9Var != null) {
            nn9Var.d(false, path, host, this.dnsEnv.getRegion(), this.deviceResource.getDeviceInfo().a(), this.dnsConfig.a(), msg);
        }
    }

    public final void z(String path, String host, String msg) {
        nn9 nn9Var = this.statHelper;
        if (nn9Var != null) {
            nn9Var.d(true, path, host, this.dnsEnv.getRegion(), this.deviceResource.getDeviceInfo().a(), this.dnsConfig.a(), msg);
        }
    }
}
