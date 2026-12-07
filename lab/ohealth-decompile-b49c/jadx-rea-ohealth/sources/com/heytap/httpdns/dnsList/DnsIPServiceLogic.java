package com.heytap.httpdns.dnsList;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.common.bean.DnsType;
import com.heytap.httpdns.HttpDnsDao;
import com.heytap.httpdns.env.DeviceResource;
import com.oplus.aiunit.vision.cm9;
import com.oplus.aiunit.vision.er9;
import com.oplus.aiunit.vision.xc9;
import com.oplus.aiunit.vision.y85;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 !2\u00020\u0001:\u0001\u0013B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011R!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006&"}, d2 = {"Lcom/heytap/httpdns/dnsList/DnsIPServiceLogic;", "", "Lcom/oplus/aiunit/vision/cm9;", "dnsConfig", "Lcom/heytap/httpdns/env/DeviceResource;", "deviceResource", "Lcom/heytap/httpdns/HttpDnsDao;", "database", "<init>", "(Lcom/oplus/aiunit/vision/cm9;Lcom/heytap/httpdns/env/DeviceResource;Lcom/heytap/httpdns/HttpDnsDao;)V", "", "host", "carrier", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/heytap/httpdns/dnsList/AddressInfo;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Lcom/heytap/httpdns/dnsList/AddressInfo;", "Lcom/oplus/aiunit/vision/xc9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "d", "()Lcom/oplus/aiunit/vision/xc9;", "cache", "Lcom/oplus/aiunit/vision/er9;", "b", "f", "()Lcom/oplus/aiunit/vision/er9;", "deviceInfo", "Lcom/oplus/aiunit/vision/cm9;", "getDnsConfig", "()Lcom/oplus/aiunit/vision/cm9;", "Lcom/heytap/httpdns/env/DeviceResource;", "g", "()Lcom/heytap/httpdns/env/DeviceResource;", "e", "Lcom/heytap/httpdns/HttpDnsDao;", "()Lcom/heytap/httpdns/HttpDnsDao;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class DnsIPServiceLogic {
    public static volatile xc9<AddressInfo> f;

    /* renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy cache;

    /* renamed from: b, reason: from kotlin metadata */
    public final Lazy deviceInfo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final cm9 dnsConfig;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final DeviceResource deviceResource;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final HttpDnsDao database;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/httpdns/dnsList/DnsIPServiceLogic$a;", "", "<init>", "()V", "Ljava/util/concurrent/ExecutorService;", "executor", "Lcom/oplus/aiunit/vision/xc9;", "Lcom/heytap/httpdns/dnsList/AddressInfo;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/concurrent/ExecutorService;)Lcom/oplus/aiunit/vision/xc9;", "SINGLE_CACHE", "Lcom/oplus/aiunit/vision/xc9;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.httpdns.dnsList.DnsIPServiceLogic$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final xc9<AddressInfo> a(@NotNull ExecutorService executor) {
            Intrinsics.checkNotNullParameter(executor, "executor");
            if (DnsIPServiceLogic.f == null) {
                synchronized (DnsIPServiceLogic.class) {
                    try {
                        if (DnsIPServiceLogic.f == null) {
                            DnsIPServiceLogic.f = xc9.INSTANCE.b(executor);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            xc9<AddressInfo> xc9Var = DnsIPServiceLogic.f;
            Intrinsics.checkNotNull(xc9Var);
            return xc9Var;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DnsIPServiceLogic(@NotNull cm9 dnsConfig, @NotNull DeviceResource deviceResource, @NotNull HttpDnsDao database) {
        Intrinsics.checkNotNullParameter(dnsConfig, "dnsConfig");
        Intrinsics.checkNotNullParameter(deviceResource, "deviceResource");
        Intrinsics.checkNotNullParameter(database, "database");
        this.dnsConfig = dnsConfig;
        this.deviceResource = deviceResource;
        this.database = database;
        this.cache = LazyKt.lazy(new Function0<xc9<AddressInfo>>() { // from class: com.heytap.httpdns.dnsList.DnsIPServiceLogic$cache$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final xc9<AddressInfo> invoke() {
                return DnsIPServiceLogic.INSTANCE.a(this.this$0.getDeviceResource().getIoExecutor());
            }
        });
        this.deviceInfo = LazyKt.lazy(new Function0<er9>() { // from class: com.heytap.httpdns.dnsList.DnsIPServiceLogic$deviceInfo$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final er9 invoke() {
                return this.this$0.getDeviceResource().getDeviceInfo();
            }
        });
    }

    @NotNull
    public final String c(@NotNull String host, @Nullable String carrier) {
        Intrinsics.checkNotNullParameter(host, "host");
        String strA = this.dnsConfig.a();
        if (StringsKt.isBlank(strA)) {
            strA = "-1";
        }
        return host + carrier + strA;
    }

    @NotNull
    public final xc9<AddressInfo> d() {
        return (xc9) this.cache.getValue();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final HttpDnsDao getDatabase() {
        return this.database;
    }

    public final er9 f() {
        return (er9) this.deviceInfo.getValue();
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final DeviceResource getDeviceResource() {
        return this.deviceResource;
    }

    @Nullable
    public final AddressInfo h(@NotNull final String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        final String carrierName = f().getCarrierName();
        return (AddressInfo) CollectionsKt.firstOrNull((List) d().d(new Function0<List<? extends AddressInfo>>() { // from class: com.heytap.httpdns.dnsList.DnsIPServiceLogic$getLocalAddressInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<? extends AddressInfo> invoke() {
                AddressInfo addressInfoM = this.this$0.getDatabase().m(host, DnsType.TYPE_HTTP, y85.c(carrierName));
                return addressInfoM == null ? CollectionsKt.emptyList() : CollectionsKt.listOf(addressInfoM);
            }
        }).a(c(host, carrierName)).get());
    }
}
