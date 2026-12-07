package com.heytap.httpdns.dns;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.common.bean.DnsType;
import com.heytap.common.util.RandomUtilKt;
import com.heytap.common.util.TimeUtilKt;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.httpdns.HttpDnsDao;
import com.heytap.httpdns.dnsList.AddressInfo;
import com.heytap.httpdns.dnsList.DnsIPServiceLogic;
import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import com.heytap.httpdns.domainUnit.DomainUnitLogic;
import com.heytap.httpdns.env.DeviceResource;
import com.heytap.httpdns.serverHost.DnsServerClient;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.DnsIndex;
import com.oplus.aiunit.vision.cm9;
import com.oplus.aiunit.vision.m2i;
import com.oplus.aiunit.vision.mtb;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.nn9;
import com.oplus.aiunit.vision.oib;
import com.oplus.aiunit.vision.q2i;
import com.oplus.aiunit.vision.qf8;
import com.oplus.aiunit.vision.sv5;
import com.oplus.aiunit.vision.tg6;
import com.oplus.aiunit.vision.y85;
import com.oplus.aiunit.vision.ypl;
import com.oplus.aiunit.vision.yy6;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000 E2\u00020\u0001:\u0001WB;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0017\u001a\u00020\u0016*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001a\u001a\u00020\u0016*\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u0016*\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b \u0010!J#\u0010%\u001a\u0004\u0018\u00010\u00132\u0006\u0010\"\u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J3\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00100(2\u0006\u0010'\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u001f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100(H\u0002¢\u0006\u0004\b*\u0010+J)\u0010/\u001a\u00020.2\u0006\u0010,\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00132\b\u0010-\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b/\u00100J)\u00101\u001a\u00020.2\u0006\u0010,\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00132\b\u0010-\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b1\u00100J=\u00105\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100(\u0018\u0001042\u0006\u0010\"\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u0016H\u0002¢\u0006\u0004\b5\u00106J!\u00108\u001a\u0004\u0018\u00010#2\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u0013H\u0002¢\u0006\u0004\b8\u00109J3\u0010<\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u00132\b\u0010;\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b<\u0010=J=\u0010B\u001a \u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100(\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0A0@2\u0006\u0010?\u001a\u00020>2\u0006\u0010;\u001a\u00020\u0013H\u0002¢\u0006\u0004\bB\u0010CJ#\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00100(2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00100(H\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010H\u001a\u00020.2\u000e\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010(H\u0002¢\u0006\u0004\bH\u0010IJ=\u0010L\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u00102\u001a\u00020\u00162\u0006\u0010J\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00162\u000e\b\u0002\u0010K\u001a\b\u0012\u0004\u0012\u00020.0A¢\u0006\u0004\bL\u0010MJ=\u0010N\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u00162\u0006\u0010J\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00162\u000e\b\u0002\u0010K\u001a\b\u0012\u0004\u0012\u00020.0A¢\u0006\u0004\bN\u0010OJ;\u0010P\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100(\u0018\u0001042\u0006\u0010\"\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u0016¢\u0006\u0004\bP\u00106J)\u0010Q\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100(042\u0006\u0010?\u001a\u00020>¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\bU\u0010!R\u0017\u0010[\u001a\u00020V8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010a\u001a\u00020\\8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u001b\u0010g\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00130h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010p\u001a\u0004\bq\u0010rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b5\u0010s\u001a\u0004\bt\u0010uR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bH\u0010v\u001a\u0004\bw\u0010xR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010y\u001a\u0004\bz\u0010{R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bB\u0010|\u001a\u0004\b}\u0010~¨\u0006\u007f"}, d2 = {"Lcom/heytap/httpdns/dns/DnsCombineLogic;", "", "Lcom/oplus/aiunit/vision/yy6;", "dnsEnv", "Lcom/oplus/aiunit/vision/cm9;", "dnsConfig", "Lcom/heytap/httpdns/env/DeviceResource;", "deviceResource", "Lcom/heytap/httpdns/HttpDnsDao;", "databaseHelper", "Lcom/heytap/httpdns/serverHost/DnsServerClient;", "dnsServiceClient", "Lcom/oplus/aiunit/vision/nn9;", "statHelper", "<init>", "(Lcom/oplus/aiunit/vision/yy6;Lcom/oplus/aiunit/vision/cm9;Lcom/heytap/httpdns/env/DeviceResource;Lcom/heytap/httpdns/HttpDnsDao;Lcom/heytap/httpdns/serverHost/DnsServerClient;Lcom/oplus/aiunit/vision/nn9;)V", "Lokhttp3/httpdns/IpInfo;", "", "port", "", "unitSet", "carrier", "", "u", "(Lokhttp3/httpdns/IpInfo;ILjava/lang/String;Ljava/lang/String;)Z", IpInfo.COLUMN_IP, "v", "(Lokhttp3/httpdns/IpInfo;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lokhttp3/httpdns/IpInfo;)Z", "host", "Lcom/heytap/httpdns/dnsList/AddressInfo;", "t", "(Ljava/lang/String;)Lcom/heytap/httpdns/dnsList/AddressInfo;", "addressInfo", "Lcom/heytap/httpdns/domainUnit/DomainUnitEntity;", "domainUnitEntity", "r", "(Lcom/heytap/httpdns/dnsList/AddressInfo;Lcom/heytap/httpdns/domainUnit/DomainUnitEntity;)Ljava/lang/String;", "key", "", "ipList", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;Lcom/heytap/httpdns/dnsList/AddressInfo;Ljava/util/List;)Ljava/util/List;", "path", NotificationCompat.CATEGORY_MESSAGE, "", "C", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "D", Element.ELEMENT_NAME_SLEEP, "refreshSet", "Lkotlin/Pair;", "g", "(Lcom/heytap/httpdns/dnsList/AddressInfo;ZZ)Lkotlin/Pair;", "dnUnitLine", "w", "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/httpdns/domainUnit/DomainUnitEntity;", "dnsLine", "dnUnitSet", "x", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lokhttp3/httpdns/IpInfo;", "Lcom/oplus/aiunit/vision/kg6;", "dnsIndex", "Lkotlin/Triple;", "Lkotlin/Function0;", "j", "(Lcom/oplus/aiunit/vision/kg6;Ljava/lang/String;)Lkotlin/Triple;", "resultAddress", "k", "(Ljava/util/List;)Ljava/util/List;", "ipInfoList", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;)V", "sync", "actionBefore", "z", "(Ljava/lang/String;ZZZLkotlin/jvm/functions/Function0;)Z", "y", "(Lcom/heytap/httpdns/dnsList/AddressInfo;ZZZLkotlin/jvm/functions/Function0;)Z", "B", "f", "(Lcom/oplus/aiunit/vision/kg6;)Lkotlin/Pair;", "n", "(Ljava/lang/String;)Ljava/lang/String;", TtmlNode.TAG_P, "Lcom/heytap/httpdns/domainUnit/DomainUnitLogic;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/httpdns/domainUnit/DomainUnitLogic;", "getDnUnitLogic", "()Lcom/heytap/httpdns/domainUnit/DomainUnitLogic;", "dnUnitLogic", "Lcom/heytap/httpdns/dnsList/DnsIPServiceLogic;", "b", "Lcom/heytap/httpdns/dnsList/DnsIPServiceLogic;", "getDnsIPServiceLogic", "()Lcom/heytap/httpdns/dnsList/DnsIPServiceLogic;", "dnsIPServiceLogic", "Lcom/oplus/aiunit/vision/n2b;", "c", "Lkotlin/Lazy;", "q", "()Lcom/oplus/aiunit/vision/n2b;", "logger", "Ljava/util/concurrent/ConcurrentSkipListSet;", "d", "Ljava/util/concurrent/ConcurrentSkipListSet;", "flyingRequest", "e", "Lcom/oplus/aiunit/vision/yy6;", "getDnsEnv", "()Lcom/oplus/aiunit/vision/yy6;", "Lcom/oplus/aiunit/vision/cm9;", "o", "()Lcom/oplus/aiunit/vision/cm9;", "Lcom/heytap/httpdns/env/DeviceResource;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/httpdns/env/DeviceResource;", "Lcom/heytap/httpdns/HttpDnsDao;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/httpdns/HttpDnsDao;", "Lcom/heytap/httpdns/serverHost/DnsServerClient;", "getDnsServiceClient", "()Lcom/heytap/httpdns/serverHost/DnsServerClient;", "Lcom/oplus/aiunit/vision/nn9;", "getStatHelper", "()Lcom/oplus/aiunit/vision/nn9;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class DnsCombineLogic {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final DomainUnitLogic dnUnitLogic;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final DnsIPServiceLogic dnsIPServiceLogic;

    /* renamed from: c, reason: from kotlin metadata */
    public final Lazy logger;

    /* renamed from: d, reason: from kotlin metadata */
    public final ConcurrentSkipListSet<String> flyingRequest;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final yy6 dnsEnv;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final cm9 dnsConfig;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final DeviceResource deviceResource;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final HttpDnsDao databaseHelper;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public final DnsServerClient dnsServiceClient;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final nn9 statHelper;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
    public static final class b implements Runnable {
        public final /* synthetic */ Function0 i;
        public final /* synthetic */ Function0 j;

        public b(Function0 function0, Function0 function02) {
            this.i = function0;
            this.j = function02;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.i.invoke();
            this.j.invoke();
        }
    }

    public DnsCombineLogic(@NotNull yy6 dnsEnv, @NotNull cm9 dnsConfig, @NotNull DeviceResource deviceResource, @NotNull HttpDnsDao databaseHelper, @Nullable DnsServerClient dnsServerClient, @Nullable nn9 nn9Var) {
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
        this.dnUnitLogic = new DomainUnitLogic(dnsConfig, deviceResource, databaseHelper, nn9Var);
        this.dnsIPServiceLogic = new DnsIPServiceLogic(dnsConfig, deviceResource, databaseHelper);
        this.logger = LazyKt.lazy(new Function0<n2b>() { // from class: com.heytap.httpdns.dns.DnsCombineLogic$logger$2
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
        this.flyingRequest = new ConcurrentSkipListSet<>();
    }

    public static /* synthetic */ boolean A(DnsCombineLogic dnsCombineLogic, String str, boolean z, boolean z2, boolean z3, Function0 function0, int i, Object obj) {
        if ((i & 16) != 0) {
            function0 = new Function0<Unit>() { // from class: com.heytap.httpdns.dns.DnsCombineLogic$refreshDnUnitAndDnsList$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }
        return dnsCombineLogic.z(str, z, z2, z3, function0);
    }

    @Nullable
    public final Pair<String, List<IpInfo>> B(@NotNull AddressInfo addressInfo, boolean sleep, boolean refreshSet) throws InterruptedException {
        Intrinsics.checkNotNullParameter(addressInfo, "addressInfo");
        String strC = this.dnsIPServiceLogic.c(addressInfo.getHost(), addressInfo.getCarrier());
        if (!this.flyingRequest.contains(strC)) {
            this.flyingRequest.add(strC);
            Pair<DomainUnitEntity, List<IpInfo>> pairG = g(addressInfo, sleep, refreshSet);
            pair = pairG != null ? new Pair<>(r(addressInfo, pairG.getFirst()), s(strC, addressInfo, pairG.getSecond())) : null;
            this.flyingRequest.remove(strC);
        }
        return pair;
    }

    public final void C(String path, String host, String msg) {
        nn9 nn9Var = this.statHelper;
        if (nn9Var != null) {
            nn9Var.d(false, path, host, this.dnsEnv.getRegion(), this.deviceResource.getDeviceInfo().a(), this.dnsConfig.a(), msg);
        }
    }

    public final void D(String path, String host, String msg) {
        nn9 nn9Var = this.statHelper;
        if (nn9Var != null) {
            nn9Var.d(true, path, host, this.dnsEnv.getRegion(), this.deviceResource.getDeviceInfo().a(), this.dnsConfig.a(), msg);
        }
    }

    @NotNull
    public final Pair<String, List<IpInfo>> f(@NotNull DnsIndex dnsIndex) {
        Intrinsics.checkNotNullParameter(dnsIndex, "dnsIndex");
        String strN = n(dnsIndex.getHost());
        if (strN == null) {
            A(this, dnsIndex.getHost(), false, true, true, null, 16, null);
            n2b.h(q(), "DnsUnionLogic", "pull dns unit and ip list sync", null, null, 12, null);
            String strN2 = n(dnsIndex.getHost());
            if (strN2 == null) {
                strN2 = "";
            }
            return new Pair<>(strN2, j(dnsIndex, strN2).component2());
        }
        n2b.h(q(), "DnsUnionLogic", "dns unit cache hit " + this + " for " + dnsIndex.getHost() + ", start lookup from cache", null, null, 12, null);
        Triple<Integer, List<IpInfo>, Function0<Unit>> tripleJ = j(dnsIndex, strN);
        int iIntValue = tripleJ.component1().intValue();
        List<IpInfo> listComponent2 = tripleJ.component2();
        Function0<Unit> function0Component3 = tripleJ.component3();
        if (iIntValue == 1) {
            n2b.b(q(), "DnsUnionLogic", "ip list refresh now", null, null, 12, null);
            A(this, dnsIndex.getHost(), false, true, true, null, 16, null);
            listComponent2 = j(dnsIndex, strN).getSecond();
        } else if (iIntValue == 2) {
            n2b.b(q(), "DnsUnionLogic", "ip list async refresh", null, null, 12, null);
            z(dnsIndex.getHost(), true, false, false, function0Component3);
        }
        return new Pair<>(strN, listComponent2);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    public final Pair<DomainUnitEntity, List<IpInfo>> g(final AddressInfo addressInfo, boolean sleep, boolean refreshSet) throws InterruptedException {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.deviceResource.getDeviceInfo().getCarrierName();
        if (sleep) {
            Thread.sleep(1000L);
        }
        final String host = addressInfo.getHost();
        final String strC = m2i.b.f.c();
        tg6 tg6Var = new tg6(strC, true, null, null, false, 28, null);
        tg6Var.a(new Function1<Pair<? extends DomainUnitEntity, ? extends List<? extends IpInfo>>, Boolean>() { // from class: com.heytap.httpdns.dns.DnsCombineLogic$combineRequest$request$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends DomainUnitEntity, ? extends List<? extends IpInfo>> pair) {
                return Boolean.valueOf(invoke2((Pair<DomainUnitEntity, ? extends List<IpInfo>>) pair));
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2(@Nullable Pair<DomainUnitEntity, ? extends List<IpInfo>> pair) {
                List<IpInfo> second;
                return ((pair != null ? pair.getFirst() : null) == null || (second = pair.getSecond()) == null || second.isEmpty()) ? false : true;
            }
        });
        tg6 tg6VarJ = tg6Var.j(new Function1<q2i, Pair<? extends DomainUnitEntity, ? extends List<? extends IpInfo>>>() { // from class: com.heytap.httpdns.dns.DnsCombineLogic$combineRequest$$inlined$run$lambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0 */
            /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.CharSequence, java.lang.String] */
            /* JADX WARN: Type inference failed for: r1v16 */
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Pair<DomainUnitEntity, List<IpInfo>> invoke(@Nullable q2i q2iVar) {
                String bodyText;
                Pair<DomainUnitEntity, List<IpInfo>> pair;
                Map<String, String> mapB;
                ?? r1 = (q2iVar == null || (mapB = q2iVar.b()) == null) ? 0 : mapB.get("TAP-GSLB-KEY");
                if (Intrinsics.areEqual((String) objectRef.element, sv5.INSTANCE.a()) && r1 != 0 && r1.length() != 0) {
                    objectRef.element = r1;
                    addressInfo.setCarrier(r1);
                }
                if (q2iVar == null || !q2iVar.getSuccess()) {
                    this.this$0.C(strC, addressInfo.getHost(), q2iVar != null ? q2iVar.getAndroidx.core.app.NotificationCompat.CATEGORY_MESSAGE java.lang.String() : null);
                } else {
                    this.this$0.D(strC, addressInfo.getHost(), q2iVar.getAndroidx.core.app.NotificationCompat.CATEGORY_MESSAGE java.lang.String());
                }
                if (q2iVar != null && (bodyText = q2iVar.getBodyText()) != null) {
                    List<String> listLines = StringsKt.lines(bodyText);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLines) {
                        if (!StringsKt.isBlank((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        n2b.b(this.this$0.q(), "DnsUnionLogic", "body is empty", null, null, 12, null);
                        pair = null;
                    } else {
                        int i = 0;
                        DomainUnitEntity domainUnitEntityW = this.this$0.w(addressInfo.getHost(), listLines.get(0));
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : listLines) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            if (i > 0) {
                                arrayList2.add(obj2);
                            }
                            i = i2;
                        }
                        ArrayList<IpInfo> arrayList3 = new ArrayList();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            IpInfo ipInfoX = this.this$0.x(host, y85.c((String) objectRef.element), (String) it.next(), domainUnitEntityW != null ? domainUnitEntityW.getDnUnitSet() : null);
                            if (ipInfoX != null) {
                                arrayList3.add(ipInfoX);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                        for (IpInfo ipInfo : arrayList3) {
                            if (!this.this$0.getDnsConfig().getIsEnableDnUnitSet()) {
                                ipInfo.setDnUnitSet(DomainUnitLogic.INSTANCE.b());
                            }
                            arrayList4.add(ipInfo);
                        }
                        pair = new Pair<>(domainUnitEntityW, arrayList4);
                    }
                    if (pair != null) {
                        return pair;
                    }
                }
                n2b.n(this.this$0.q(), "DnsUnionLogic", "response is empty", null, null, 12, null);
                Unit unit = Unit.INSTANCE;
                return null;
            }
        });
        tg6VarJ.i("dn", y85.c(host));
        tg6VarJ.i("region", this.dnsEnv.getRegion());
        tg6VarJ.i(DomainUnitEntity.COLUMN_ADG, this.deviceResource.getDeviceInfo().a());
        String strH = this.dnUnitLogic.h(y85.c(host));
        if (strH == null || strH.length() == 0) {
            tg6VarJ.i("set", DomainUnitLogic.INSTANCE.b());
        } else {
            tg6VarJ.i("set", String.valueOf(this.dnUnitLogic.h(y85.c(host))));
        }
        tg6VarJ.i("refreshSet", String.valueOf(refreshSet));
        String strA = this.dnsConfig.a();
        if (strA.length() > 0) {
            tg6VarJ.i(DomainUnitEntity.COLUMN_AUG, strA);
        }
        DnsServerClient dnsServerClient = this.dnsServiceClient;
        if (dnsServerClient != null) {
            return (Pair) dnsServerClient.a(tg6VarJ);
        }
        return null;
    }

    public final void h(List<IpInfo> ipInfoList) {
        if (ipInfoList != null) {
            Iterator<T> it = ipInfoList.iterator();
            while (it.hasNext() && !i((IpInfo) it.next())) {
            }
        }
    }

    public final boolean i(IpInfo ipInfo) throws UnknownHostException {
        List list;
        try {
            if (ypl.a(ipInfo.getIp())) {
                InetAddress byAddress = InetAddress.getByAddress(ipInfo.getHost(), ypl.d(ipInfo.getIp()));
                if (ipInfo.getInetAddress() == null) {
                    ipInfo.setInetAddress(byAddress);
                }
                if (ipInfo.getInetAddressList() != null) {
                    return false;
                }
                ipInfo.setInetAddressList(new CopyOnWriteArrayList<>(CollectionsKt.listOf(byAddress)));
                return false;
            }
            if (ypl.c(ipInfo.getIp())) {
                InetAddress byName = InetAddress.getByName(ipInfo.getIp());
                if (ipInfo.getInetAddress() == null) {
                    ipInfo.setInetAddress(byName);
                }
                if (ipInfo.getInetAddressList() != null) {
                    return false;
                }
                ipInfo.setInetAddressList(new CopyOnWriteArrayList<>(CollectionsKt.emptyList()));
                return false;
            }
            InetAddress[] allByName = InetAddress.getAllByName(ipInfo.getIp());
            if (allByName != null && (list = ArraysKt.toList(allByName)) != null && !list.isEmpty()) {
                ipInfo.setInetAddress((InetAddress) CollectionsKt.first(list));
                ipInfo.setInetAddressList(new CopyOnWriteArrayList<>(list));
                return true;
            }
            return false;
        } catch (UnknownHostException unused) {
            n2b.d(q(), "DnsUnionLogic", "create inetAddress fail " + ipInfo.getIp(), null, null, 12, null);
            return false;
        }
    }

    public final Triple<Integer, List<IpInfo>, Function0<Unit>> j(DnsIndex dnsIndex, String dnUnitSet) {
        IpInfo ipInfo;
        Object obj = new Function0<Unit>() { // from class: com.heytap.httpdns.dns.DnsCombineLogic$dnsIpServiceProceed$clearExpireIp$1
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        };
        ArrayList arrayList = new ArrayList();
        String carrierName = this.deviceResource.getDeviceInfo().getCarrierName();
        AddressInfo addressInfoP = p(dnsIndex.getHost());
        final AddressInfo addressInfo = addressInfoP != null ? addressInfoP : new AddressInfo(dnsIndex.getHost(), DnsType.TYPE_HTTP.getValue(), y85.c(carrierName), 0L, null, null, 0L, 120, null);
        IpInfo latelyIp = addressInfo.getLatelyIp();
        int i = 0;
        if (latelyIp != null) {
            Integer port = dnsIndex.getPort();
            if (u(latelyIp, port != null ? port.intValue() : 80, dnUnitSet, carrierName)) {
                arrayList.add(latelyIp);
                if (!latelyIp.isExpire() && arrayList.size() > 0) {
                    n2b.b(q(), "DnsUnionLogic", "late Ip cache hit :" + arrayList, null, null, 12, null);
                    return new Triple<>(0, arrayList, obj);
                }
            }
        }
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (IpInfo it : addressInfo.getIpList()) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            if (u(it, 0, dnUnitSet, carrierName)) {
                String host = it.getHost();
                int dnsType = it.getDnsType();
                long ttl = it.getTtl();
                String carrier = it.getCarrier();
                String ip = it.getIp();
                Integer port2 = dnsIndex.getPort();
                IpInfo ipInfo2 = new IpInfo(host, dnsType, ttl, carrier, ip, port2 != null ? port2.intValue() : 80, it.getWeight(), it.getDnUnitSet(), it.getFailCount(), it.getFailTime(), it.getFailMsg(), it.getExpire(), it.getInetAddress(), it.getInetAddressList(), 0L, 16384, null);
                arrayList2.add(ipInfo2);
                for (IpInfo ipinfo : addressInfo.getIpList()) {
                    Intrinsics.checkNotNullExpressionValue(ipinfo, "ipinfo");
                    String ip2 = it.getIp();
                    Integer port3 = dnsIndex.getPort();
                    if (v(ipinfo, ip2, port3 != null ? port3.intValue() : 80, dnUnitSet, carrierName)) {
                        arrayList2.remove(ipInfo2);
                    }
                }
            }
        }
        if (arrayList2.size() != 0) {
            addressInfo.getIpList().addAll(arrayList2);
            this.databaseHelper.r(addressInfo);
            this.dnsIPServiceLogic.d().a().a(this.dnsIPServiceLogic.c(addressInfo.getHost(), addressInfo.getCarrier()), CollectionsKt.listOf(addressInfo));
        }
        CopyOnWriteArrayList<IpInfo> ipList = addressInfo.getIpList();
        ArrayList<IpInfo> arrayList3 = new ArrayList();
        for (Object obj2 : ipList) {
            IpInfo it2 = (IpInfo) obj2;
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            Integer port4 = dnsIndex.getPort();
            if (u(it2, port4 != null ? port4.intValue() : 80, dnUnitSet, carrierName)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList3) {
            if (!((IpInfo) obj3).isExpire()) {
                arrayList4.add(obj3);
            }
        }
        if (!arrayList4.isEmpty()) {
            ipInfo = (IpInfo) oib.d.b(arrayList4);
            if (ipInfo == null) {
                ipInfo = (IpInfo) CollectionsKt.first((List) arrayList4);
            }
        } else if (arrayList3.isEmpty()) {
            ipInfo = null;
        } else {
            ipInfo = (IpInfo) oib.d.b(arrayList3);
            if (ipInfo == null) {
                ipInfo = (IpInfo) CollectionsKt.first((List) arrayList4);
            }
        }
        if (ipInfo != null) {
            arrayList.add(ipInfo);
            for (IpInfo ipInfo3 : arrayList3) {
                if (!ipInfo.equals(ipInfo3)) {
                    arrayList.add(ipInfo3);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        if (!arrayList.isEmpty() && arrayList4.isEmpty()) {
            n2b.b(q(), "DnsUnionLogic", "all match ip expire:" + arrayList3, null, null, 12, null);
            CopyOnWriteArrayList<IpInfo> ipList2 = addressInfo.getIpList();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : ipList2) {
                if (((IpInfo) obj4).getExpire() < TimeUtilKt.b()) {
                    arrayList5.add(obj4);
                }
            }
            addressInfo.getIpList().removeAll(arrayList5);
            this.dnsIPServiceLogic.d().a().a(this.dnsIPServiceLogic.c(addressInfo.getHost(), addressInfo.getCarrier()), CollectionsKt.listOf(addressInfo));
            obj = new Function0<Unit>() { // from class: com.heytap.httpdns.dns.DnsCombineLogic$dnsIpServiceProceed$4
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
                    this.this$0.getDatabaseHelper().r(addressInfo);
                }
            };
            i = 2;
        }
        if (arrayList.isEmpty()) {
            n2b.b(q(), "DnsUnionLogic", "ip list cache not hit", null, null, 12, null);
            return new Triple<>(1, CollectionsKt.emptyList(), obj);
        }
        n2b.b(q(), "DnsUnionLogic", "ip list cache hit :ip info " + arrayList, null, null, 12, null);
        List<IpInfo> listK = k(arrayList);
        List<IpInfo> list = listK;
        if (list == null || list.isEmpty()) {
            n2b.b(q(), "DnsUnionLogic", "cname list can not be explained", null, null, 12, null);
        }
        return new Triple<>(Integer.valueOf(i), listK, obj);
    }

    public final List<IpInfo> k(List<IpInfo> resultAddress) {
        if (resultAddress.isEmpty()) {
            return resultAddress;
        }
        List<IpInfo> list = resultAddress;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (ypl.b(((IpInfo) obj).getIp())) {
                arrayList.add(obj);
            }
        }
        List<IpInfo> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (!ypl.b(((IpInfo) obj2).getIp())) {
                arrayList2.add(obj2);
            }
        }
        mutableList.addAll(RandomUtilKt.d(CollectionsKt.toMutableList((Collection) arrayList2), null, 2, null));
        h(mutableList);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : mutableList) {
            CopyOnWriteArrayList<InetAddress> inetAddressList = ((IpInfo) obj3).getInetAddressList();
            if (!(inetAddressList == null || inetAddressList.isEmpty())) {
                arrayList3.add(obj3);
            }
        }
        return arrayList3;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final HttpDnsDao getDatabaseHelper() {
        return this.databaseHelper;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final DeviceResource getDeviceResource() {
        return this.deviceResource;
    }

    @Nullable
    public final String n(@NotNull String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return this.dnUnitLogic.h(host);
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final cm9 getDnsConfig() {
        return this.dnsConfig;
    }

    @Nullable
    public final AddressInfo p(@NotNull String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return this.dnsIPServiceLogic.h(host);
    }

    public final n2b q() {
        return (n2b) this.logger.getValue();
    }

    public final String r(AddressInfo addressInfo, DomainUnitEntity domainUnitEntity) {
        String dnUnitSet;
        if (domainUnitEntity != null) {
            String strD = this.dnUnitLogic.d(addressInfo.getHost());
            mtb<DomainUnitEntity> mtbVarA = this.dnUnitLogic.e().a();
            mtbVarA.remove(strD);
            if (!StringsKt.isBlank(domainUnitEntity.getDnUnitSet())) {
                mtbVarA.a(strD, CollectionsKt.listOf(domainUnitEntity));
            }
            if (StringsKt.isBlank(domainUnitEntity.getDnUnitSet())) {
                this.databaseHelper.f(addressInfo.getHost(), this.dnsConfig.a());
            } else {
                this.databaseHelper.s(domainUnitEntity);
            }
        }
        if (domainUnitEntity == null || (dnUnitSet = domainUnitEntity.getDnUnitSet()) == null || !(!StringsKt.isBlank(dnUnitSet))) {
            return null;
        }
        return domainUnitEntity.getDnUnitSet();
    }

    public final List<IpInfo> s(String key, AddressInfo addressInfo, List<IpInfo> ipList) {
        CopyOnWriteArrayList<IpInfo> ipList2;
        List<IpInfo> list = ipList;
        if (list == null || list.isEmpty()) {
            return ipList;
        }
        ArrayList arrayList = new ArrayList();
        mtb<AddressInfo> mtbVarA = this.dnsIPServiceLogic.d().a();
        AddressInfo addressInfo2 = (AddressInfo) CollectionsKt.firstOrNull((List) mtbVarA.get(key));
        if (addressInfo2 != null && (ipList2 = addressInfo2.getIpList()) != null) {
            for (IpInfo ipInfo : ipList2) {
                if (IpInfo.isFailedRecently$default(ipInfo, 0L, 1, null)) {
                    for (IpInfo ipInfo2 : ipList) {
                        if (Intrinsics.areEqual(ipInfo2.getIp(), ipInfo.getIp())) {
                            ipInfo.setExpire(ipInfo2.getExpire());
                            ipInfo.setWeight(ipInfo2.getWeight());
                            arrayList.add(ipInfo);
                        }
                    }
                }
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        mutableList.addAll(arrayList);
        addressInfo.getIpList().clear();
        addressInfo.getIpList().addAll(mutableList);
        addressInfo.setLatelyIp(null);
        mtbVarA.a(key, CollectionsKt.listOf(addressInfo));
        this.databaseHelper.r(addressInfo);
        n2b.b(q(), "DnsUnionLogic", "notify " + addressInfo.getHost() + " ip list change to client for evict the connection ", null, null, 12, null);
        qf8 qf8Var = qf8.b;
        String host = addressInfo.getHost();
        List<IpInfo> list2 = ipList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(((IpInfo) it.next()).getIp());
        }
        qf8Var.b(host, arrayList2);
        return addressInfo.getIpList();
    }

    public final AddressInfo t(String host) {
        String carrierName = this.deviceResource.getDeviceInfo().getCarrierName();
        AddressInfo addressInfoP = p(host);
        return addressInfoP != null ? addressInfoP : new AddressInfo(host, DnsType.TYPE_HTTP.getValue(), y85.c(carrierName), 0L, null, null, 0L, 120, null);
    }

    public final boolean u(IpInfo ipInfo, int i, String str, String str2) {
        String dnUnitSet;
        if (ipInfo.isFailedRecently(1800000L) || i != ipInfo.getPort() || !StringsKt.equals(ipInfo.getCarrier(), y85.c(str2), true)) {
            return false;
        }
        if (str == null || str.length() == 0 || (dnUnitSet = ipInfo.getDnUnitSet()) == null || StringsKt.isBlank(dnUnitSet)) {
            return true;
        }
        return StringsKt.equals(y85.c(ipInfo.getDnUnitSet()), str, true);
    }

    public final boolean v(IpInfo ipInfo, String str, int i, String str2, String str3) {
        String dnUnitSet;
        if (!Intrinsics.areEqual(str, ipInfo.getIp()) || i != ipInfo.getPort() || !StringsKt.equals(ipInfo.getCarrier(), y85.c(str3), true)) {
            return false;
        }
        if (str2 == null || str2.length() == 0 || (dnUnitSet = ipInfo.getDnUnitSet()) == null || StringsKt.isBlank(dnUnitSet)) {
            return true;
        }
        return StringsKt.equals(y85.c(ipInfo.getDnUnitSet()), str2, true);
    }

    public final DomainUnitEntity w(String host, String dnUnitLine) {
        n2b.h(q(), "DnsUnionLogic", "requestDnUnitSetThread success. host:" + host + ", dnUnitSet:" + dnUnitLine, null, null, 12, null);
        return new DomainUnitEntity(dnUnitLine, 0L, host, this.dnsConfig.a(), this.deviceResource.getDeviceInfo().a(), 0L, 32, null);
    }

    public final IpInfo x(String host, String carrier, String dnsLine, String dnUnitSet) {
        List listEmptyList;
        if (dnsLine.length() == 0) {
            n2b.b(q(), "DnsUnionLogic", "parseIpInfo empty line.", null, null, 12, null);
            return null;
        }
        int length = dnsLine.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare((int) dnsLine.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        List<String> listSplit = new Regex(Consistents.CONTACT_DOS).split(dnsLine.subSequence(i, length + 1).toString(), 0);
        if (listSplit.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        Object[] array = listEmptyList.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        if (strArr.length == 0) {
            return null;
        }
        if (strArr.length < 5) {
            String str = strArr[0];
            if (str.length() == 0) {
                return null;
            }
            return new IpInfo(host, DnsType.TYPE_HTTP.getValue(), 3600L, carrier, str, 0, 0, null, 0, 0L, null, 0L, null, null, 0L, 32736, null);
        }
        try {
            IpInfo ipInfo = new IpInfo(host, DnsType.TYPE_HTTP.getValue(), Long.parseLong(strArr[1]), carrier, strArr[0], 0, Integer.parseInt(strArr[2]), dnUnitSet, 0, 0L, null, 0L, null, null, 0L, 32544, null);
            n2b.b(q(), "DnsUnionLogic", "parseIpInfo--line:" + dnsLine + ", info:" + ipInfo, null, null, 12, null);
            return ipInfo;
        } catch (Throwable th) {
            n2b.d(q(), "DnsUnionLogic", "parseIpInfo--Exception:", th, null, 8, null);
            return null;
        }
    }

    public final boolean y(@NotNull final AddressInfo addressInfo, final boolean sleep, boolean sync, final boolean refreshSet, @NotNull Function0<Unit> actionBefore) {
        Intrinsics.checkNotNullParameter(addressInfo, "addressInfo");
        Intrinsics.checkNotNullParameter(actionBefore, "actionBefore");
        Function0<Boolean> function0 = new Function0<Boolean>() { // from class: com.heytap.httpdns.dns.DnsCombineLogic$refreshDnUnitAndDnsList$runnable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(invoke2());
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2() throws InterruptedException {
                List<IpInfo> second;
                Pair<String, List<IpInfo>> pairB = this.this$0.B(addressInfo, sleep, refreshSet);
                return (pairB == null || pairB.getFirst() == null || (second = pairB.getSecond()) == null || second.isEmpty()) ? false : true;
            }
        };
        if (sync) {
            actionBefore.invoke();
            return function0.invoke().booleanValue();
        }
        this.deviceResource.getIoExecutor().execute(new b(actionBefore, function0));
        return false;
    }

    public final boolean z(@NotNull String host, boolean sleep, boolean sync, boolean refreshSet, @NotNull Function0<Unit> actionBefore) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(actionBefore, "actionBefore");
        return y(t(host), sleep, sync, refreshSet, actionBefore);
    }
}
