package com.heytap.httpdns.domainUnit;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.httpdns.HttpDnsDao;
import com.heytap.httpdns.env.DeviceResource;
import com.oplus.aiunit.vision.cm9;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.nn9;
import com.oplus.aiunit.vision.xc9;
import java.util.ArrayList;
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

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 *2\u00020\u0001:\u0001\u0012B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R!\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/heytap/httpdns/domainUnit/DomainUnitLogic;", "", "Lcom/oplus/aiunit/vision/cm9;", "dnsConfig", "Lcom/heytap/httpdns/env/DeviceResource;", "deviceResource", "Lcom/heytap/httpdns/HttpDnsDao;", "databaseHelper", "Lcom/oplus/aiunit/vision/nn9;", "statHelper", "<init>", "(Lcom/oplus/aiunit/vision/cm9;Lcom/heytap/httpdns/env/DeviceResource;Lcom/heytap/httpdns/HttpDnsDao;Lcom/oplus/aiunit/vision/nn9;)V", "", "host", "d", "(Ljava/lang/String;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/n2b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "getLogger", "()Lcom/oplus/aiunit/vision/n2b;", "logger", "Lcom/oplus/aiunit/vision/xc9;", "Lcom/heytap/httpdns/domainUnit/DomainUnitEntity;", "b", "e", "()Lcom/oplus/aiunit/vision/xc9;", "cache", "c", "Lcom/oplus/aiunit/vision/cm9;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/cm9;", "Lcom/heytap/httpdns/env/DeviceResource;", "g", "()Lcom/heytap/httpdns/env/DeviceResource;", "Lcom/heytap/httpdns/HttpDnsDao;", "f", "()Lcom/heytap/httpdns/HttpDnsDao;", "Lcom/oplus/aiunit/vision/nn9;", "getStatHelper", "()Lcom/oplus/aiunit/vision/nn9;", "k", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class DomainUnitLogic {
    public static volatile xc9<DomainUnitEntity> j;

    /* renamed from: a, reason: from kotlin metadata */
    public final Lazy logger;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy cache;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final cm9 dnsConfig;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final DeviceResource deviceResource;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final HttpDnsDao databaseHelper;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final nn9 statHelper;

    /* renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String g = "DnUnitLogic";
    public static final String h = "-1";

    @NotNull
    public static final String i = "special-null-set";

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/heytap/httpdns/domainUnit/DomainUnitLogic$a;", "", "<init>", "()V", "Ljava/util/concurrent/ExecutorService;", "executor", "Lcom/oplus/aiunit/vision/xc9;", "Lcom/heytap/httpdns/domainUnit/DomainUnitEntity;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/concurrent/ExecutorService;)Lcom/oplus/aiunit/vision/xc9;", "", "DISABLE_DN_UNITSET_VALUE", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "ANONYMOUS_AUG", "SINGLE_CACHE", "Lcom/oplus/aiunit/vision/xc9;", "TAG", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.httpdns.domainUnit.DomainUnitLogic$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final xc9<DomainUnitEntity> a(@NotNull ExecutorService executor) {
            Intrinsics.checkNotNullParameter(executor, "executor");
            if (DomainUnitLogic.j == null) {
                synchronized (DomainUnitLogic.class) {
                    try {
                        if (DomainUnitLogic.j == null) {
                            DomainUnitLogic.j = xc9.INSTANCE.b(executor);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            xc9<DomainUnitEntity> xc9Var = DomainUnitLogic.j;
            Intrinsics.checkNotNull(xc9Var);
            return xc9Var;
        }

        @NotNull
        public final String b() {
            return DomainUnitLogic.i;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DomainUnitLogic(@NotNull cm9 dnsConfig, @NotNull DeviceResource deviceResource, @NotNull HttpDnsDao databaseHelper, @Nullable nn9 nn9Var) {
        Intrinsics.checkNotNullParameter(dnsConfig, "dnsConfig");
        Intrinsics.checkNotNullParameter(deviceResource, "deviceResource");
        Intrinsics.checkNotNullParameter(databaseHelper, "databaseHelper");
        this.dnsConfig = dnsConfig;
        this.deviceResource = deviceResource;
        this.databaseHelper = databaseHelper;
        this.statHelper = nn9Var;
        this.logger = LazyKt.lazy(new Function0<n2b>() { // from class: com.heytap.httpdns.domainUnit.DomainUnitLogic$logger$2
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
        this.cache = LazyKt.lazy(new Function0<xc9<DomainUnitEntity>>() { // from class: com.heytap.httpdns.domainUnit.DomainUnitLogic$cache$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final xc9<DomainUnitEntity> invoke() {
                return DomainUnitLogic.INSTANCE.a(this.this$0.getDeviceResource().getIoExecutor());
            }
        });
    }

    @NotNull
    public final String d(@NotNull String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        String strA = this.dnsConfig.a();
        if (StringsKt.isBlank(strA)) {
            strA = h;
        }
        return host + '#' + strA;
    }

    @NotNull
    public final xc9<DomainUnitEntity> e() {
        return (xc9) this.cache.getValue();
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final HttpDnsDao getDatabaseHelper() {
        return this.databaseHelper;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final DeviceResource getDeviceResource() {
        return this.deviceResource;
    }

    @Nullable
    public final String h(@NotNull final String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        DomainUnitEntity domainUnitEntity = (DomainUnitEntity) CollectionsKt.firstOrNull((List) e().d(new Function0<List<? extends DomainUnitEntity>>() { // from class: com.heytap.httpdns.domainUnit.DomainUnitLogic$getDnUnitLocal$cacheData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<? extends DomainUnitEntity> invoke() {
                String strA = this.this$0.getDnsConfig().a();
                List<DomainUnitEntity> listJ = this.this$0.getDatabaseHelper().j(host);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listJ) {
                    if (Intrinsics.areEqual(((DomainUnitEntity) obj).getAug(), strA)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (Intrinsics.areEqual(((DomainUnitEntity) obj2).getAdg(), this.this$0.getDeviceResource().getDeviceInfo().a())) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            }
        }).a(d(host)).get());
        if (domainUnitEntity != null) {
            return domainUnitEntity.getDnUnitSet();
        }
        return null;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final cm9 getDnsConfig() {
        return this.dnsConfig;
    }
}
