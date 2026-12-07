package com.heytap.httpdns.allnetHttpDns;

import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.common.bean.DnsType;
import com.heytap.common.util.TimeUtilKt;
import com.heytap.httpdns.HttpDnsDao;
import com.heytap.httpdns.allnetHttpDns.AllnetDnsSub;
import com.heytap.httpdns.env.DeviceResource;
import com.heytap.httpdns.serverHost.DnsServerClient;
import com.heytap.httpdns.serverHost.DnsServerHostGet;
import com.heytap.nearx.taphttp.core.HeyCenter;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.UrlInfo;
import com.oplus.aiunit.vision.er9;
import com.oplus.aiunit.vision.m2i;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.q2i;
import com.oplus.aiunit.vision.tc4;
import com.oplus.aiunit.vision.tg6;
import com.oplus.aiunit.vision.ux9;
import com.oplus.aiunit.vision.y85;
import com.oplus.aiunit.vision.yy6;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 N2\u00020\u0001:\u0002 $B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J;\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00192\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R&\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001b\u0010;\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u00104\u001a\u0004\b9\u0010:R\u001b\u0010>\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u00104\u001a\u0004\b3\u0010=R\u001d\u0010B\u001a\u0004\u0018\u00010?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u00104\u001a\u0004\b@\u0010AR\u001b\u0010F\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010HR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010IR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0011\u0010M\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\bJ\u0010L¨\u0006O"}, d2 = {"Lcom/heytap/httpdns/allnetHttpDns/AllnetDnsSub;", "", "", "host", "Lcom/oplus/aiunit/vision/yy6;", "env", "Lcom/heytap/httpdns/env/DeviceResource;", "deviceResource", "Lcom/heytap/httpdns/HttpDnsDao;", "database", "<init>", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/yy6;Lcom/heytap/httpdns/env/DeviceResource;Lcom/heytap/httpdns/HttpDnsDao;)V", "", TtmlNode.TAG_P, "()V", Constants.KEY_WEB_URL, "", "onlyCache", "appId", "appSecret", "", "Lokhttp3/httpdns/IpInfo;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Ljava/util/List;", "g", "Lcom/oplus/aiunit/vision/tg6;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/aiunit/vision/tg6;", "bodyText", "Lcom/heytap/httpdns/allnetHttpDns/AllnetDnsSub$b;", "o", "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/httpdns/allnetHttpDns/AllnetDnsSub$b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Object;", "COUNT_LOCK", "", "b", "I", "mWorkCount", "c", "Z", "mInited", "", "d", "Ljava/util/Map;", "mMap", "", "e", "J", "mLastReqTime", "Lcom/oplus/aiunit/vision/n2b;", "f", "Lkotlin/Lazy;", "k", "()Lcom/oplus/aiunit/vision/n2b;", "logger", "Ljava/util/concurrent/ExecutorService;", "j", "()Ljava/util/concurrent/ExecutorService;", "ioExecutor", "Lcom/oplus/aiunit/vision/er9;", "()Lcom/oplus/aiunit/vision/er9;", "deviceInfo", "Lcom/oplus/aiunit/vision/ux9;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/ux9;", "httpUrl", "Lcom/heytap/httpdns/serverHost/DnsServerClient;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/httpdns/serverHost/DnsServerClient;", "requestClient", "Ljava/lang/String;", "Lcom/oplus/aiunit/vision/yy6;", "Lcom/heytap/httpdns/env/DeviceResource;", "n", "Lcom/heytap/httpdns/HttpDnsDao;", "()Z", "isWorking", "y", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class AllnetDnsSub {

    /* renamed from: a, reason: from kotlin metadata */
    public final Object COUNT_LOCK;

    /* renamed from: b, reason: from kotlin metadata */
    public int mWorkCount;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean mInited;

    /* renamed from: d, reason: from kotlin metadata */
    public final Map<String, List<IpInfo>> mMap;

    /* renamed from: e, reason: from kotlin metadata */
    public long mLastReqTime;

    /* renamed from: f, reason: from kotlin metadata */
    public final Lazy logger;

    /* renamed from: g, reason: from kotlin metadata */
    public final Lazy ioExecutor;

    /* renamed from: h, reason: from kotlin metadata */
    public final Lazy deviceInfo;

    /* renamed from: i, reason: from kotlin metadata */
    public final Lazy httpUrl;

    /* renamed from: j, reason: from kotlin metadata */
    public final Lazy requestClient;

    /* renamed from: k, reason: from kotlin metadata */
    public final String host;

    /* renamed from: l, reason: from kotlin metadata */
    public final yy6 env;

    /* renamed from: m, reason: from kotlin metadata */
    public final DeviceResource deviceResource;

    /* renamed from: n, reason: from kotlin metadata */
    public final HttpDnsDao database;

    @NotNull
    public static final String o = "AllnetDnsSub";
    public static final String p = "ret";
    public static final String q = "errmsg";
    public static final String r = "version";
    public static final String s = "result";
    public static final String t = IpInfo.COLUMN_IP;
    public static final String u = IpInfo.COLUMN_TTL;
    public static final String v = "white";
    public static final String w = "black";
    public static final String x = "ecFilter";

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0082\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0015\"\u0004\b\u001c\u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\"R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u001dR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b\u0019\u0010'R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010(\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010+R\"\u0010\f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010(\u001a\u0004\b,\u0010\u0011\"\u0004\b\u001e\u0010+R\"\u0010\r\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010(\u001a\u0004\b-\u0010\u0011\"\u0004\b#\u0010+¨\u0006."}, d2 = {"Lcom/heytap/httpdns/allnetHttpDns/AllnetDnsSub$b;", "", "", "ret", "", NotificationCompat.CATEGORY_MESSAGE, "version", "", "Lokhttp3/httpdns/IpInfo;", "list", "", "white", "black", "ecFilter", "<init>", "(ILjava/lang/String;ILjava/util/List;ZZZ)V", CmcdData.STREAMING_FORMAT_HLS, "()Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getRet", "e", "(I)V", "b", "Ljava/lang/String;", "getMsg", "d", "(Ljava/lang/String;)V", "c", "getVersion", "f", "Ljava/util/List;", "()Ljava/util/List;", "Z", "getWhite", "g", "(Z)V", "getBlack", "getEcFilter", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.httpdns.allnetHttpDns.AllnetDnsSub$b, reason: from toString */
    public static final /* data */ class ExtDnsResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public int ret;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public String msg;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public int version;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<IpInfo> list;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public boolean white;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public boolean black;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public boolean ecFilter;

        public ExtDnsResult() {
            this(0, null, 0, null, false, false, false, 127, null);
        }

        @NotNull
        public final List<IpInfo> a() {
            return this.list;
        }

        public final void b(boolean z) {
            this.black = z;
        }

        public final void c(boolean z) {
            this.ecFilter = z;
        }

        public final void d(@Nullable String str) {
            this.msg = str;
        }

        public final void e(int i) {
            this.ret = i;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExtDnsResult)) {
                return false;
            }
            ExtDnsResult extDnsResult = (ExtDnsResult) other;
            return this.ret == extDnsResult.ret && Intrinsics.areEqual(this.msg, extDnsResult.msg) && this.version == extDnsResult.version && Intrinsics.areEqual(this.list, extDnsResult.list) && this.white == extDnsResult.white && this.black == extDnsResult.black && this.ecFilter == extDnsResult.ecFilter;
        }

        public final void f(int i) {
            this.version = i;
        }

        public final void g(boolean z) {
            this.white = z;
        }

        public final boolean h() {
            return this.ret == 200;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int i = this.ret * 31;
            String str = this.msg;
            int iHashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.version) * 31;
            List<IpInfo> list = this.list;
            int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
            boolean z = this.white;
            int i2 = z;
            if (z != 0) {
                i2 = 1;
            }
            int i3 = (iHashCode2 + i2) * 31;
            boolean z2 = this.black;
            int i4 = z2;
            if (z2 != 0) {
                i4 = 1;
            }
            int i5 = (i3 + i4) * 31;
            boolean z3 = this.ecFilter;
            return i5 + (z3 ? 1 : z3 ? 1 : 0);
        }

        @NotNull
        public String toString() {
            return "ExtDnsResult(ret=" + this.ret + ", msg=" + this.msg + ", version=" + this.version + ", list=" + this.list + ", white=" + this.white + ", black=" + this.black + ", ecFilter=" + this.ecFilter + ")";
        }

        public ExtDnsResult(int i, @Nullable String str, int i2, @NotNull List<IpInfo> list, boolean z, boolean z2, boolean z3) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.ret = i;
            this.msg = str;
            this.version = i2;
            this.list = list;
            this.white = z;
            this.black = z2;
            this.ecFilter = z3;
        }

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException
            */
        public /* synthetic */ ExtDnsResult(int r2, java.lang.String r3, int r4, java.util.List r5, boolean r6, boolean r7, boolean r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
            /*
                r1 = this;
                r10 = r9 & 1
                if (r10 == 0) goto L5
                r2 = -1
            L5:
                r10 = r9 & 2
                if (r10 == 0) goto La
                r3 = 0
            La:
                r10 = r9 & 4
                r0 = 0
                if (r10 == 0) goto L10
                r4 = r0
            L10:
                r10 = r9 & 8
                if (r10 == 0) goto L19
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
            L19:
                r10 = r9 & 16
                if (r10 == 0) goto L1e
                r6 = r0
            L1e:
                r10 = r9 & 32
                if (r10 == 0) goto L23
                r7 = r0
            L23:
                r9 = r9 & 64
                if (r9 == 0) goto L30
                r10 = r0
                r8 = r6
                r9 = r7
                r6 = r4
                r7 = r5
                r4 = r2
                r5 = r3
                r3 = r1
                goto L38
            L30:
                r10 = r8
                r9 = r7
                r7 = r5
                r8 = r6
                r5 = r3
                r6 = r4
                r3 = r1
                r4 = r2
            L38:
                r3.<init>(r4, r5, r6, r7, r8, r9, r10)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.heytap.httpdns.allnetHttpDns.AllnetDnsSub.ExtDnsResult.<init>(int, java.lang.String, int, java.util.List, boolean, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
    public static final class c implements Runnable {
        public final /* synthetic */ List j;

        public c(List list) {
            this.j = list;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AllnetDnsSub.this.database.l(this.j);
        }
    }

    public AllnetDnsSub(@NotNull String host, @NotNull yy6 env, @NotNull DeviceResource deviceResource, @NotNull HttpDnsDao database) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(deviceResource, "deviceResource");
        Intrinsics.checkNotNullParameter(database, "database");
        this.host = host;
        this.env = env;
        this.deviceResource = deviceResource;
        this.database = database;
        this.COUNT_LOCK = new Object();
        this.mMap = new LinkedHashMap();
        this.logger = LazyKt.lazy(new Function0<n2b>() { // from class: com.heytap.httpdns.allnetHttpDns.AllnetDnsSub$logger$2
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
        this.ioExecutor = LazyKt.lazy(new Function0<ExecutorService>() { // from class: com.heytap.httpdns.allnetHttpDns.AllnetDnsSub$ioExecutor$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ExecutorService invoke() {
                return this.this$0.deviceResource.getIoExecutor();
            }
        });
        this.deviceInfo = LazyKt.lazy(new Function0<er9>() { // from class: com.heytap.httpdns.allnetHttpDns.AllnetDnsSub$deviceInfo$2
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
        this.httpUrl = LazyKt.lazy(new Function0<ux9>() { // from class: com.heytap.httpdns.allnetHttpDns.AllnetDnsSub$httpUrl$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final ux9 invoke() {
                return (ux9) HeyCenter.INSTANCE.c(ux9.class);
            }
        });
        this.requestClient = LazyKt.lazy(new Function0<DnsServerClient>() { // from class: com.heytap.httpdns.allnetHttpDns.AllnetDnsSub$requestClient$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DnsServerClient invoke() {
                return new DnsServerClient(this.this$0.env, this.this$0.k(), null, DnsServerHostGet.INSTANCE.b(this.this$0.env), this.this$0.deviceResource);
            }
        });
    }

    public final er9 f() {
        return (er9) this.deviceInfo.getValue();
    }

    public final List<IpInfo> g(String url, boolean onlyCache, String appId, String appSecret) {
        String carrierName = f().getCarrierName();
        if (!this.mInited) {
            this.mInited = true;
            Map<String, List<IpInfo>> mapN = this.database.n(DnsType.TYPE_HTTP_ALLNET);
            this.mMap.putAll(mapN);
            n2b.b(k(), o, "getDnsListImpl. read from db to cache. host:" + this.host + AbstractJsonLexerKt.COMMA + mapN + ",carrier:" + carrierName, null, null, 12, null);
        }
        List<IpInfo> list = this.mMap.get(this.host + carrierName);
        List<IpInfo> mutableList = list != null ? CollectionsKt.toMutableList((Collection) list) : null;
        if (mutableList != null && !mutableList.isEmpty()) {
            n2b.b(k(), o, "getDnsListImpl. got ram cache for host:" + this.host + ", carrier:" + carrierName, null, null, 12, null);
            return mutableList;
        }
        if (onlyCache) {
            n2b.b(k(), o, "getDnsListImpl. return for only cache. host:" + this.host + ", carrier:carrier", null, null, 12, null);
            return null;
        }
        if (TimeUtilKt.b() - this.mLastReqTime < 60000) {
            n2b.b(k(), o, "getDnsListImpl. return for req gap less than 60_000 ms. host:" + this.host + ", carrier:" + carrierName, null, null, 12, null);
            return null;
        }
        n2b n2bVarK = k();
        String str = o;
        n2b.b(n2bVarK, str, "getDnsListImpl. request from server. host:" + this.host + ", carrier:" + carrierName, null, null, 12, null);
        List list2 = (List) m().a(l(url, this.host, appId, appSecret));
        this.mLastReqTime = TimeUtilKt.b();
        List list3 = list2;
        if (list3 != null && !list3.isEmpty()) {
            n2b.b(k(), str, "getDnsListImpl. store to ram. host:" + this.host + ", carrier:" + carrierName, null, null, 12, null);
            if (mutableList == null) {
                mutableList = new ArrayList<>();
                this.mMap.put(this.host + carrierName, mutableList);
            }
            mutableList.clear();
            mutableList.addAll(list3);
            n2b.b(k(), str, "getDnsListImpl. store to db. host:" + this.host + ", carrier:carrier", null, null, 12, null);
            j().execute(new c(list2));
        }
        if (list2 != null) {
            return Collections.unmodifiableList(list2);
        }
        return null;
    }

    @Nullable
    public final List<IpInfo> h(@NotNull String url, boolean onlyCache, @NotNull String appId, @NotNull String appSecret) {
        List<IpInfo> listG;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appSecret, "appSecret");
        synchronized (this.COUNT_LOCK) {
            this.mWorkCount++;
        }
        try {
            synchronized (this) {
                n2b n2bVarK = k();
                String str = o;
                n2b.b(n2bVarK, str, "getDnsListImpl. start lookup url:" + url + ", onlyCache:" + onlyCache, null, null, 12, null);
                listG = g(url, onlyCache, appId, appSecret);
                n2b.b(k(), str, "getDnsListImpl. lookup over. url:" + url + ", onlyCache:" + onlyCache, null, null, 12, null);
            }
            synchronized (this.COUNT_LOCK) {
                this.mWorkCount--;
            }
            return listG;
        } catch (Throwable th) {
            synchronized (this.COUNT_LOCK) {
                this.mWorkCount--;
                throw th;
            }
        }
    }

    public final ux9 i() {
        return (ux9) this.httpUrl.getValue();
    }

    public final ExecutorService j() {
        return (ExecutorService) this.ioExecutor.getValue();
    }

    public final n2b k() {
        return (n2b) this.logger.getValue();
    }

    public final tg6<List<IpInfo>> l(String url, final String host, String appId, String appSecret) {
        String str;
        UrlInfo urlInfoA;
        ux9 ux9VarI = i();
        if (ux9VarI == null || (urlInfoA = ux9VarI.a(url)) == null) {
            str = null;
        } else {
            String string = "";
            if ((!Intrinsics.areEqual(urlInfoA.getScheme(), "http") || urlInfoA.getPort() != 80) && (!Intrinsics.areEqual(urlInfoA.getScheme(), "https") || urlInfoA.getPort() != 443)) {
                StringBuilder sb = new StringBuilder();
                sb.append(AbstractJsonLexerKt.COLON);
                sb.append(urlInfoA.getPort());
                string = sb.toString();
            }
            str = urlInfoA.getScheme() + "://" + host + string;
        }
        String strC = y85.c(str);
        tg6 tg6Var = new tg6(m2i.a.b.a(), false, null, null, true, 12, null);
        tg6Var.a(new Function1<List<? extends IpInfo>, Boolean>() { // from class: com.heytap.httpdns.allnetHttpDns.AllnetDnsSub$getRequest$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(List<? extends IpInfo> list) {
                return Boolean.valueOf(invoke2((List<IpInfo>) list));
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final boolean invoke2(@Nullable List<IpInfo> list) {
                List<IpInfo> list2 = list;
                return true ^ (list2 == null || list2.isEmpty());
            }
        });
        tg6<List<IpInfo>> tg6VarJ = tg6Var.j(new Function1<q2i, List<? extends IpInfo>>() { // from class: com.heytap.httpdns.allnetHttpDns.AllnetDnsSub$getRequest$$inlined$run$lambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final List<IpInfo> invoke(@Nullable q2i q2iVar) {
                if (q2iVar == null || !q2iVar.getSuccess()) {
                    return CollectionsKt.emptyList();
                }
                AllnetDnsSub.ExtDnsResult extDnsResultO = this.this$0.o(host, q2iVar.getBodyText());
                return extDnsResultO.h() ? extDnsResultO.a() : CollectionsKt.emptyList();
            }
        });
        String strValueOf = String.valueOf(TimeUtilKt.b());
        String strA = tc4.a("appId=" + appId + "&appSecret=" + appSecret + "&dn=" + host + "&ts=" + strValueOf);
        tg6VarJ.i("dn", host);
        tg6VarJ.i("ts", strValueOf);
        tg6VarJ.i("appId", appId);
        tg6VarJ.i("sign", strA);
        tg6VarJ.i("uri", strC);
        tg6VarJ.i("f", "json");
        return tg6VarJ;
    }

    public final DnsServerClient m() {
        return (DnsServerClient) this.requestClient.getValue();
    }

    public final boolean n() {
        boolean z;
        synchronized (this.COUNT_LOCK) {
            z = this.mWorkCount > 0;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:7:0x001b, B:9:0x003a, B:12:0x0045, B:14:0x004d, B:16:0x0059, B:18:0x0061, B:21:0x0069, B:23:0x006f, B:25:0x0081, B:26:0x0089, B:28:0x008f, B:31:0x009c, B:33:0x00ad, B:35:0x00b7, B:37:0x00bf, B:39:0x00c2, B:41:0x00f5, B:43:0x00fb, B:44:0x0102, B:45:0x0105, B:46:0x010c, B:32:0x00a9, B:47:0x010d, B:49:0x0115, B:50:0x011c, B:52:0x0124, B:53:0x012b, B:55:0x0133, B:57:0x013b, B:58:0x0142), top: B:63:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0105 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:7:0x001b, B:9:0x003a, B:12:0x0045, B:14:0x004d, B:16:0x0059, B:18:0x0061, B:21:0x0069, B:23:0x006f, B:25:0x0081, B:26:0x0089, B:28:0x008f, B:31:0x009c, B:33:0x00ad, B:35:0x00b7, B:37:0x00bf, B:39:0x00c2, B:41:0x00f5, B:43:0x00fb, B:44:0x0102, B:45:0x0105, B:46:0x010c, B:32:0x00a9, B:47:0x010d, B:49:0x0115, B:50:0x011c, B:52:0x0124, B:53:0x012b, B:55:0x0133, B:57:0x013b, B:58:0x0142), top: B:63:0x001b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ExtDnsResult o(String host, String bodyText) {
        List listEmptyList;
        Object[] array;
        ExtDnsResult extDnsResult = new ExtDnsResult(0, null, 0, null, false, false, false, 127, null);
        if (bodyText == null || bodyText.length() == 0) {
            extDnsResult.d("empty body");
            return extDnsResult;
        }
        try {
            JSONObject jSONObject = new JSONObject(bodyText);
            extDnsResult.e(jSONObject.getInt(p));
            extDnsResult.f(jSONObject.getInt(r));
            String str = q;
            if (jSONObject.has(str)) {
                extDnsResult.d(jSONObject.getString(str));
            }
            String str2 = s;
            if (jSONObject.has(str2)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
                int i = jSONObject2.getInt(u);
                if (i <= 0) {
                    throw new IllegalArgumentException("Error: ttl <= 0");
                }
                String str3 = t;
                String string = jSONObject2.has(str3) ? jSONObject2.getString(str3) : null;
                if (string != null && string.length() > 0) {
                    List<String> listSplit = new Regex(Consistents.CONTACT_DOS).split(string, 0);
                    if (listSplit.isEmpty()) {
                        listEmptyList = CollectionsKt.emptyList();
                        array = listEmptyList.toArray(new String[0]);
                        if (array != null) {
                        }
                    } else {
                        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                        while (listIterator.hasPrevious()) {
                            if (listIterator.previous().length() != 0) {
                                listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                        listEmptyList = CollectionsKt.emptyList();
                        array = listEmptyList.toArray(new String[0]);
                        if (array != null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        String[] strArr = (String[]) array;
                        if (host.length() > 0) {
                            for (String str4 : strArr) {
                                IpInfo ipInfo = new IpInfo(host, DnsType.TYPE_HTTP_ALLNET.getValue(), i, f().getCarrierName(), str4, 0, 0, null, 0, 0L, null, 0L, null, null, 0L, 32736, null);
                                if (str4.length() > 0 && !ipInfo.isExpire()) {
                                    extDnsResult.a().add(ipInfo);
                                }
                            }
                        }
                    }
                }
                String str5 = v;
                if (jSONObject2.has(str5)) {
                    extDnsResult.g(jSONObject2.getBoolean(str5));
                }
                String str6 = w;
                if (jSONObject2.has(str6)) {
                    extDnsResult.b(jSONObject2.getBoolean(str6));
                }
                String str7 = x;
                if (jSONObject2.has(str7)) {
                    extDnsResult.c(jSONObject2.getBoolean(str7));
                    return extDnsResult;
                }
            }
        } catch (Throwable th) {
            extDnsResult.e(-1);
            extDnsResult.d(th.getMessage());
            n2b.d(k(), o, "parse ext dns data " + extDnsResult, null, null, 12, null);
        }
        return extDnsResult;
    }

    public final void p() {
        this.mMap.clear();
    }
}
