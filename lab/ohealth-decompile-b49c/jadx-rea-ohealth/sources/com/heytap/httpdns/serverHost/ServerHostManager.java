package com.heytap.httpdns.serverHost;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.common.util.TimeUtilKt;
import com.heytap.httpdns.HttpDnsDao;
import com.heytap.httpdns.env.DeviceResource;
import com.heytap.httpdns.env.WhiteHttpPolicy;
import com.heytap.nearx.taphttp.core.HeyCenter;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.cm9;
import com.oplus.aiunit.vision.cwa;
import com.oplus.aiunit.vision.er9;
import com.oplus.aiunit.vision.m2i;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.nn9;
import com.oplus.aiunit.vision.q2i;
import com.oplus.aiunit.vision.qv9;
import com.oplus.aiunit.vision.rv9;
import com.oplus.aiunit.vision.sv5;
import com.oplus.aiunit.vision.sv9;
import com.oplus.aiunit.vision.wo9;
import com.oplus.aiunit.vision.xc9;
import com.oplus.aiunit.vision.y85;
import com.oplus.aiunit.vision.yy6;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 +2\u00020\u0001:\u00010B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0016\u001a\u00020\u0015*\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ9\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u001e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b!\u0010\"J)\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b$\u0010%J)\u0010)\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b)\u0010*J)\u0010+\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b+\u0010*J)\u0010-\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00108\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u0010<R\u001b\u0010A\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u00105\u001a\u0004\b?\u0010@R!\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00110B8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bC\u00105\u001a\u0004\bC\u0010DR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010FR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010G\u001a\u0004\bH\u0010IR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010JR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010KR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b-\u0010L\u001a\u0004\bM\u0010N¨\u0006O"}, d2 = {"Lcom/heytap/httpdns/serverHost/ServerHostManager;", "", "Lcom/oplus/aiunit/vision/yy6;", "envariant", "Lcom/oplus/aiunit/vision/cm9;", "dnsConfig", "Lcom/heytap/httpdns/env/DeviceResource;", "deviceResource", "Lcom/heytap/httpdns/HttpDnsDao;", "databaseHelper", "Lcom/oplus/aiunit/vision/nn9;", "statHelper", "<init>", "(Lcom/oplus/aiunit/vision/yy6;Lcom/oplus/aiunit/vision/cm9;Lcom/heytap/httpdns/env/DeviceResource;Lcom/heytap/httpdns/HttpDnsDao;Lcom/oplus/aiunit/vision/nn9;)V", "", ServerHostInfo.COLUMN_PRESET_HOST, "", "Lcom/heytap/httpdns/serverHost/ServerHostInfo;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/qv9;", "Lcom/oplus/aiunit/vision/sv9;", "n", "(Lcom/oplus/aiunit/vision/qv9;)Lcom/oplus/aiunit/vision/sv9;", "", "d", "(Ljava/lang/String;)V", "carrier", "", "ips", "Lcom/oplus/aiunit/vision/cwa;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/oplus/aiunit/vision/cwa;", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;)V", "outCarrier", "o", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "path", "host", NotificationCompat.CATEGORY_MESSAGE, "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", CmcdData.STREAM_TYPE_LIVE, "line", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/httpdns/serverHost/ServerHostInfo;", "Ljava/util/concurrent/CopyOnWriteArraySet;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/concurrent/CopyOnWriteArraySet;", "updatingHost", "Landroid/content/SharedPreferences;", "b", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Landroid/content/SharedPreferences;", "spConfig", "Lcom/oplus/aiunit/vision/n2b;", "c", "g", "()Lcom/oplus/aiunit/vision/n2b;", "logger", "Lcom/oplus/aiunit/vision/er9;", "f", "()Lcom/oplus/aiunit/vision/er9;", "deviceInfo", "Lcom/oplus/aiunit/vision/xc9;", "e", "()Lcom/oplus/aiunit/vision/xc9;", "cacheLoader", "Lcom/oplus/aiunit/vision/yy6;", "Lcom/oplus/aiunit/vision/cm9;", "getDnsConfig", "()Lcom/oplus/aiunit/vision/cm9;", "Lcom/heytap/httpdns/env/DeviceResource;", "Lcom/heytap/httpdns/HttpDnsDao;", "Lcom/oplus/aiunit/vision/nn9;", "getStatHelper", "()Lcom/oplus/aiunit/vision/nn9;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class ServerHostManager {

    /* renamed from: a, reason: from kotlin metadata */
    public final CopyOnWriteArraySet<String> updatingHost;

    /* renamed from: b, reason: from kotlin metadata */
    public final Lazy spConfig;

    /* renamed from: c, reason: from kotlin metadata */
    public final Lazy logger;

    /* renamed from: d, reason: from kotlin metadata */
    public final Lazy deviceInfo;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy cacheLoader;

    /* renamed from: f, reason: from kotlin metadata */
    public final yy6 envariant;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final cm9 dnsConfig;

    /* renamed from: h, reason: from kotlin metadata */
    public final DeviceResource deviceResource;

    /* renamed from: i, reason: from kotlin metadata */
    public final HttpDnsDao databaseHelper;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final nn9 statHelper;
    public static final int k = 3000;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
    public static final class b implements Runnable {
        public final /* synthetic */ String j;
        public final /* synthetic */ String k;

        public b(String str, String str2) {
            this.j = str;
            this.k = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ServerHostManager.this.p(this.j, this.k);
        }
    }

    public ServerHostManager(@NotNull yy6 envariant, @NotNull cm9 dnsConfig, @NotNull DeviceResource deviceResource, @NotNull HttpDnsDao databaseHelper, @Nullable nn9 nn9Var) {
        Intrinsics.checkNotNullParameter(envariant, "envariant");
        Intrinsics.checkNotNullParameter(dnsConfig, "dnsConfig");
        Intrinsics.checkNotNullParameter(deviceResource, "deviceResource");
        Intrinsics.checkNotNullParameter(databaseHelper, "databaseHelper");
        this.envariant = envariant;
        this.dnsConfig = dnsConfig;
        this.deviceResource = deviceResource;
        this.databaseHelper = databaseHelper;
        this.statHelper = nn9Var;
        this.updatingHost = new CopyOnWriteArraySet<>();
        this.spConfig = LazyKt.lazy(new Function0<SharedPreferences>() { // from class: com.heytap.httpdns.serverHost.ServerHostManager$spConfig$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SharedPreferences invoke() {
                return this.this$0.deviceResource.getSpConfig();
            }
        });
        this.logger = LazyKt.lazy(new Function0<n2b>() { // from class: com.heytap.httpdns.serverHost.ServerHostManager$logger$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final n2b invoke() {
                return this.this$0.deviceResource.getLogger();
            }
        });
        this.deviceInfo = LazyKt.lazy(new Function0<er9>() { // from class: com.heytap.httpdns.serverHost.ServerHostManager$deviceInfo$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final er9 invoke() {
                return this.this$0.deviceResource.getDeviceInfo();
            }
        });
        this.cacheLoader = LazyKt.lazy(new Function0<xc9<ServerHostInfo>>() { // from class: com.heytap.httpdns.serverHost.ServerHostManager$cacheLoader$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final xc9<ServerHostInfo> invoke() {
                return xc9.INSTANCE.a();
            }
        });
    }

    public final void d(String presetHost) {
        if (i().getLong("server_host.expired_at" + presetHost, 0L) < TimeUtilKt.b()) {
            this.deviceResource.getIoExecutor().execute(new b(presetHost, f().getCarrierName()));
        }
    }

    @NotNull
    public final xc9<ServerHostInfo> e() {
        return (xc9) this.cacheLoader.getValue();
    }

    public final er9 f() {
        return (er9) this.deviceInfo.getValue();
    }

    public final n2b g() {
        return (n2b) this.logger.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<ServerHostInfo> h(@Nullable final String presetHost) {
        List<ServerHostInfo> listB;
        List<ServerHostInfo> listB2;
        List<ServerHostInfo> listB3;
        ArrayList arrayList;
        if (presetHost != null && presetHost.length() != 0) {
            cwa<ServerHostInfo> cwaVarM = m(presetHost, y85.c(f().getCarrierName()), CollectionsKt.toMutableList((Collection) e().d(new Function0<List<? extends ServerHostInfo>>() { // from class: com.heytap.httpdns.serverHost.ServerHostManager$getServerHostList$hostList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final List<? extends ServerHostInfo> invoke() {
                    List<ServerHostInfo> listQ = this.this$0.databaseHelper.q(presetHost);
                    return listQ != null ? listQ : CollectionsKt.emptyList();
                }
            }).a(presetHost).get()));
            List<ServerHostInfo> listB4 = cwaVarM.b();
            if (listB4 != null && !listB4.isEmpty()) {
                List<ServerHostInfo> listB5 = cwaVarM.b();
                if (listB5 != null) {
                    List<ServerHostInfo> list = listB5;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((ServerHostInfo) it.next()).getHost());
                    }
                    List listFilterNotNull = CollectionsKt.filterNotNull(arrayList2);
                    List list2 = listFilterNotNull != null ? CollectionsKt.toList(listFilterNotNull) : null;
                    if (list2 != null) {
                        WhiteHttpPolicy.INSTANCE.addAll(list2);
                    }
                    List<ServerHostInfo> listB6 = cwaVarM.b();
                    if (listB6 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listB6) {
                            if (!Intrinsics.areEqual("https", ((ServerHostInfo) obj).getScheme())) {
                                arrayList3.add(obj);
                            }
                        }
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(StringsKt.replace$default(((ServerHostInfo) it2.next()).getPresetHost(), "http://", "", false, 4, (Object) null));
                        }
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        WhiteHttpPolicy.INSTANCE.addAll(arrayList);
                    }
                }
            }
            n2b.b(g(), "DnsServerHost.Manager", "get ip list " + presetHost + " from cache:" + cwaVarM.b() + AbstractJsonLexerKt.COMMA + cwaVarM, null, null, 12, null);
            if (cwaVarM.getExpired() || (listB3 = cwaVarM.b()) == null || listB3.isEmpty()) {
                d(presetHost);
                if (cwaVarM.b() != null && (listB = cwaVarM.b()) != null && !listB.isEmpty()) {
                    if (cwaVarM.getExpired() && (listB2 = cwaVarM.b()) != null) {
                        Iterator<T> it3 = listB2.iterator();
                        while (it3.hasNext()) {
                            if (StringsKt.equals$default(((ServerHostInfo) it3.next()).getHost(), "-", false, 2, null)) {
                                return null;
                            }
                        }
                    }
                }
            } else {
                List<ServerHostInfo> listB7 = cwaVarM.b();
                if (listB7 != null) {
                    Iterator<T> it4 = listB7.iterator();
                    while (it4.hasNext()) {
                        if (StringsKt.equals$default(((ServerHostInfo) it4.next()).getHost(), "-", false, 2, null)) {
                            return null;
                        }
                    }
                }
            }
            return cwaVarM.b();
        }
        return null;
    }

    public final SharedPreferences i() {
        return (SharedPreferences) this.spConfig.getValue();
    }

    public final ServerHostInfo j(String presetHost, String carrier, String line) {
        List listEmptyList;
        if (line.length() == 0) {
            return null;
        }
        List<String> listSplit = new Regex(Consistents.CONTACT_DOS).split(line, 0);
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
        if (strArr.length < 3) {
            return null;
        }
        ServerHostInfo serverHostInfo = new ServerHostInfo(presetHost, carrier, null, null, 0, 0L, 0, 0L, 252, null);
        serverHostInfo.setHost(strArr[0]);
        try {
            if (Integer.parseInt(strArr[1]) > 0) {
                serverHostInfo.setExpiredAt((r2 * 1000) + TimeUtilKt.b());
                serverHostInfo.setScheme(Integer.parseInt(strArr[2]) == 1 ? "https" : "http");
                serverHostInfo.setPort(Intrinsics.areEqual("https", serverHostInfo.getScheme()) ? 443 : 80);
                serverHostInfo.setWeight(1);
                return serverHostInfo;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public final void k(String path, String host, String msg) {
        nn9 nn9Var = this.statHelper;
        if (nn9Var != null) {
            nn9Var.d(false, path, host, this.envariant.getRegion(), this.deviceResource.getDeviceInfo().a(), this.dnsConfig.a(), msg);
        }
    }

    public final void l(String path, String host, String msg) {
        nn9 nn9Var = this.statHelper;
        if (nn9Var != null) {
            nn9Var.d(true, path, host, this.envariant.getRegion(), this.deviceResource.getDeviceInfo().a(), this.dnsConfig.a(), msg);
        }
    }

    public final cwa<ServerHostInfo> m(String presetHost, String carrier, List<ServerHostInfo> ips) {
        cwa<ServerHostInfo> cwaVar = new cwa<>();
        if (ips != null && !ips.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (ServerHostInfo serverHostInfo : ips) {
                if (serverHostInfo.isMatched$httpdns_release(presetHost, carrier)) {
                    if (!serverHostInfo.isValid()) {
                        arrayList3.add(serverHostInfo);
                    } else if (serverHostInfo.isExpired()) {
                        arrayList2.add(serverHostInfo);
                    } else {
                        arrayList.add(serverHostInfo);
                    }
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                ips.remove((ServerHostInfo) it.next());
            }
            if (!arrayList.isEmpty()) {
                cwaVar.d(arrayList);
                cwaVar.c(false);
                return cwaVar;
            }
            cwaVar.d(arrayList2);
            cwaVar.c(true);
        }
        return cwaVar;
    }

    @NotNull
    public final sv9 n(@NotNull qv9 sendRequest) {
        Intrinsics.checkNotNullParameter(sendRequest, "$this$sendRequest");
        Object objC = HeyCenter.INSTANCE.c(rv9.class);
        if (objC != null) {
            return ((rv9) objC).a(sendRequest);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.heytap.common.iinterface.IRequestHandler");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0287  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<ServerHostInfo> o(String presetHost, String outCarrier) {
        String str;
        Exception exc;
        String str2;
        Integer numValueOf;
        q2i q2iVar;
        String str3;
        Integer intOrNull;
        String str4 = m2i.b.d(this.envariant) + m2i.b.f.b() + "?region=" + this.envariant.getRegion();
        Intrinsics.checkNotNullExpressionValue(str4, "urlBuilder.toString()");
        qv9.a aVarE = new qv9.a().e(str4);
        int i = k;
        aVarE.d(i, i, i);
        aVarE.a("Connection", "Close");
        m2i.c cVar = m2i.c.c;
        aVarE.a(cVar.a(), cVar.b());
        Object objC = HeyCenter.INSTANCE.c(wo9.class);
        Intrinsics.checkNotNull(objC);
        aVarE.a("Package-Name", ((wo9) objC).a());
        aVarE.a("TAP-GSLB-KEY", this.deviceResource.k());
        if (StringsKt.startsWith(presetHost, "https:", true)) {
            aVarE.a("forceHttps", "1");
        }
        n2b.b(g(), "DnsServerHost.Manager", "request host server. url:" + str4 + " ,header:" + aVarE.c(), null, null, 12, null);
        try {
            sv9 sv9VarN = n(aVarE.b());
            if (sv9VarN != null) {
                try {
                    Map<String, String> mapD = sv9VarN.d();
                    str3 = mapD != null ? mapD.get("TAP-GSLB-KEY") : null;
                    str = outCarrier;
                } catch (Exception e) {
                    e = e;
                    str2 = outCarrier;
                    exc = e;
                    numValueOf = null;
                    n2b.d(g(), "DnsServerHost.Client", "request server ip failed", exc, null, 8, null);
                    q2iVar = new q2i(null, false, null, exc.toString());
                    if (q2iVar.getSuccess()) {
                    }
                    return null;
                }
                try {
                    if (Intrinsics.areEqual(str, sv5.INSTANCE.a())) {
                        str2 = !TextUtils.isEmpty(str3) ? str3 : str;
                        try {
                            this.deviceResource.i(str3);
                            String str5 = sv9VarN.d().get("httpdns_debug_port");
                            numValueOf = (str5 == null || (intOrNull = StringsKt.toIntOrNull(str5)) == null) ? null : Integer.valueOf(intOrNull.intValue());
                            try {
                                q2iVar = q2i.INSTANCE.a("DnsServerHost.Manager", str4, sv9VarN, true, this.envariant, g());
                            } catch (Exception e2) {
                                exc = e2;
                                n2b.d(g(), "DnsServerHost.Client", "request server ip failed", exc, null, 8, null);
                                q2iVar = new q2i(null, false, null, exc.toString());
                                if (q2iVar.getSuccess()) {
                                }
                                return null;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            exc = e;
                            numValueOf = null;
                            n2b.d(g(), "DnsServerHost.Client", "request server ip failed", exc, null, 8, null);
                            q2iVar = new q2i(null, false, null, exc.toString());
                            if (q2iVar.getSuccess()) {
                            }
                            return null;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    exc = e;
                    str2 = str;
                    numValueOf = null;
                    n2b.d(g(), "DnsServerHost.Client", "request server ip failed", exc, null, 8, null);
                    q2iVar = new q2i(null, false, null, exc.toString());
                    if (q2iVar.getSuccess()) {
                    }
                    return null;
                }
            }
        } catch (Exception e5) {
            e = e5;
            str = outCarrier;
        }
        if (q2iVar.getSuccess()) {
            l(m2i.b.f.b(), "", y85.c(q2iVar.getAndroidx.core.app.NotificationCompat.CATEGORY_MESSAGE java.lang.String()));
            String bodyText = q2iVar.getBodyText();
            if (bodyText == null || bodyText.length() == 0) {
                n2b.h(g(), "DnsServerHost.Manager", "updateServerHostThread success but body empty. msg:" + y85.c(q2iVar.getAndroidx.core.app.NotificationCompat.CATEGORY_MESSAGE java.lang.String()), null, null, 12, null);
            } else {
                long jB = TimeUtilKt.b();
                i().edit().putLong("server_host.expired_at" + presetHost, jB + 300000).apply();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = new Regex("\\r?\\n").split(q2iVar.getBodyText(), 0).iterator();
                long expiredAt = Long.MAX_VALUE;
                while (it.hasNext()) {
                    ServerHostInfo serverHostInfoJ = j(presetHost, y85.c(str2), (String) it.next());
                    if (serverHostInfoJ != null && serverHostInfoJ.isValid()) {
                        if (!this.envariant.getIsReleaseEnv() && numValueOf != null) {
                            serverHostInfoJ.setPort(y85.a(numValueOf));
                        }
                        arrayList.add(serverHostInfoJ);
                        if (expiredAt > serverHostInfoJ.getExpiredAt()) {
                            expiredAt = y85.b(Long.valueOf(serverHostInfoJ.getExpiredAt()));
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    e().a().a(presetHost, arrayList);
                    this.databaseHelper.t(presetHost, str2, arrayList);
                    List<ServerHostInfo> listP = this.databaseHelper.p();
                    if (listP != null) {
                        for (ServerHostInfo serverHostInfo : listP) {
                            if (serverHostInfo.getExpiredAt() < expiredAt) {
                                expiredAt = serverHostInfo.getExpiredAt();
                            }
                        }
                    }
                    if (expiredAt != Long.MAX_VALUE) {
                        i().edit().putLong("server_host.expired_at" + presetHost, expiredAt).apply();
                    }
                    return arrayList;
                }
            }
        } else {
            k(m2i.b.f.b(), "", y85.c(q2iVar.getAndroidx.core.app.NotificationCompat.CATEGORY_MESSAGE java.lang.String()));
            n2b.n(g(), "DnsServerHost.Manager", "updateServerHostThread failed. msg:" + y85.c(q2iVar.getAndroidx.core.app.NotificationCompat.CATEGORY_MESSAGE java.lang.String()), null, null, 12, null);
        }
        return null;
    }

    public final void p(String presetHost, String carrier) {
        if (this.updatingHost.contains(presetHost)) {
            return;
        }
        this.updatingHost.add(presetHost);
        o(presetHost, carrier);
        this.updatingHost.remove(presetHost);
    }
}
