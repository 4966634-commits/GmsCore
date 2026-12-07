package com.heytap.httpdns.serverHost;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.nearx.taphttp.core.HeyCenter;
import com.oplus.aiunit.vision.UrlInfo;
import com.oplus.aiunit.vision.m2i;
import com.oplus.aiunit.vision.ux9;
import com.oplus.aiunit.vision.y85;
import com.oplus.aiunit.vision.ypl;
import com.oplus.aiunit.vision.yy6;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u001a2\u00020\u0001:\u0003\u0010\u001c\u0016B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b¢\u0006\u0004\b\r\u0010\u000bJ%\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0015\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0011\u0010\u001b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001d"}, d2 = {"Lcom/heytap/httpdns/serverHost/DnsServerHostGet;", "", "Lcom/oplus/aiunit/vision/yy6;", "env", "Lcom/heytap/httpdns/serverHost/DnsServerHostGet$b;", "hostsGet", "<init>", "(Lcom/oplus/aiunit/vision/yy6;Lcom/heytap/httpdns/serverHost/DnsServerHostGet$b;)V", "", "Lcom/heytap/httpdns/serverHost/ServerHostInfo;", "c", "()Ljava/util/List;", "", "f", "hostInfo", "Lkotlin/Pair;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/httpdns/serverHost/ServerHostInfo;)Lkotlin/Pair;", "Lkotlin/Lazy;", "e", "()Ljava/lang/String;", ServerHostInfo.COLUMN_PRESET_HOST, "b", "Lcom/oplus/aiunit/vision/yy6;", "()Lcom/oplus/aiunit/vision/yy6;", "Lcom/heytap/httpdns/serverHost/DnsServerHostGet$b;", "d", "lastHostInner", "Companion", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class DnsServerHostGet {

    /* renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final Lazy presetHost;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final yy6 env;

    /* renamed from: c, reason: from kotlin metadata */
    public final b hostsGet;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/httpdns/serverHost/DnsServerHostGet$Companion;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/yy6;", "env", "Lcom/heytap/httpdns/serverHost/ServerHostManager;", "serverHostManager", "Lcom/heytap/httpdns/serverHost/DnsServerHostGet;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/yy6;Lcom/heytap/httpdns/serverHost/ServerHostManager;)Lcom/heytap/httpdns/serverHost/DnsServerHostGet;", "b", "(Lcom/oplus/aiunit/vision/yy6;)Lcom/heytap/httpdns/serverHost/DnsServerHostGet;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final DnsServerHostGet a(@NotNull final yy6 env, @Nullable final ServerHostManager serverHostManager) {
            Intrinsics.checkNotNullParameter(env, "env");
            return new a(env).d(new Function1<String, List<? extends ServerHostInfo>>() { // from class: com.heytap.httpdns.serverHost.DnsServerHostGet$Companion$dnsServerHost$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final List<ServerHostInfo> invoke(@Nullable String str) {
                    List<ServerHostInfo> listH;
                    ServerHostManager serverHostManager2 = serverHostManager;
                    return (serverHostManager2 == null || (listH = serverHostManager2.h(str)) == null) ? CollectionsKt.emptyList() : listH;
                }
            }).c(new Function0<String>() { // from class: com.heytap.httpdns.serverHost.DnsServerHostGet$Companion$dnsServerHost$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return m2i.b.d(env);
                }
            }).b(new Function0<String>() { // from class: com.heytap.httpdns.serverHost.DnsServerHostGet$Companion$dnsServerHost$3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return m2i.b.d(env);
                }
            }).a();
        }

        @NotNull
        public final DnsServerHostGet b(@NotNull final yy6 env) {
            Intrinsics.checkNotNullParameter(env, "env");
            return new a(env).d(new Function1<String, List<? extends ServerHostInfo>>() { // from class: com.heytap.httpdns.serverHost.DnsServerHostGet$Companion$extDnsServerHost$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final List<ServerHostInfo> invoke(@Nullable String str) {
                    return CollectionsKt.emptyList();
                }
            }).c(new Function0<String>() { // from class: com.heytap.httpdns.serverHost.DnsServerHostGet$Companion$extDnsServerHost$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return m2i.b.a(env);
                }
            }).b(new Function0<String>() { // from class: com.heytap.httpdns.serverHost.DnsServerHostGet$Companion$extDnsServerHost$3
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return m2i.b.c();
                }
            }).e(new Function0<List<? extends String>>() { // from class: com.heytap.httpdns.serverHost.DnsServerHostGet$Companion$extDnsServerHost$4
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final List<? extends String> invoke() {
                    return m2i.b.b(env);
                }
            }).a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\u000e\u001a\u00020\u00002)\u0010\r\u001a%\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010¢\u0006\u0004\b\u0014\u0010\u0013J!\u0010\u0016\u001a\u00020\u00002\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\u0010¢\u0006\u0004\b\u0016\u0010\u0013J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/heytap/httpdns/serverHost/DnsServerHostGet$a;", "", "Lcom/oplus/aiunit/vision/yy6;", "env", "<init>", "(Lcom/oplus/aiunit/vision/yy6;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "preHost", "", "Lcom/heytap/httpdns/serverHost/ServerHostInfo;", "hostListCall", "d", "(Lkotlin/jvm/functions/Function1;)Lcom/heytap/httpdns/serverHost/DnsServerHostGet$a;", "Lkotlin/Function0;", "lastHost", "b", "(Lkotlin/jvm/functions/Function0;)Lcom/heytap/httpdns/serverHost/DnsServerHostGet$a;", "c", "retryIpList", "e", "Lcom/heytap/httpdns/serverHost/DnsServerHostGet;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/httpdns/serverHost/DnsServerHostGet;", "Lcom/heytap/httpdns/serverHost/DnsServerHostGet$b;", "Lcom/heytap/httpdns/serverHost/DnsServerHostGet$b;", TtmlNode.RUBY_CONTAINER, "Lcom/oplus/aiunit/vision/yy6;", "getEnv", "()Lcom/oplus/aiunit/vision/yy6;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public final b container;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final yy6 env;

        public a(@NotNull yy6 env) {
            Intrinsics.checkNotNullParameter(env, "env");
            this.env = env;
            this.container = new b();
        }

        @NotNull
        public final DnsServerHostGet a() {
            return new DnsServerHostGet(this.env, this.container, null);
        }

        @NotNull
        public final a b(@NotNull Function0<String> lastHost) {
            Intrinsics.checkNotNullParameter(lastHost, "lastHost");
            this.container.f(lastHost);
            return this;
        }

        @NotNull
        public final a c(@NotNull Function0<String> lastHost) {
            Intrinsics.checkNotNullParameter(lastHost, "lastHost");
            this.container.g(lastHost);
            return this;
        }

        @NotNull
        public final a d(@NotNull Function1<? super String, ? extends List<ServerHostInfo>> hostListCall) {
            Intrinsics.checkNotNullParameter(hostListCall, "hostListCall");
            this.container.e(hostListCall);
            return this;
        }

        @NotNull
        public final a e(@NotNull Function0<? extends List<String>> retryIpList) {
            Intrinsics.checkNotNullParameter(retryIpList, "retryIpList");
            this.container.h(retryIpList);
            return this;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0007\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bRG\u0010\u001a\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u0006\u0010\u0017\"\u0004\b\u0018\u0010\u0019R0\u0010\u001d\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0014\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0007\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/heytap/httpdns/serverHost/DnsServerHostGet$b;", "", "<init>", "()V", "Lkotlin/Function0;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "f", "(Lkotlin/jvm/functions/Function0;)V", "lastHost", "c", "g", "lastHostTest", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "preHost", "", "Lcom/heytap/httpdns/serverHost/ServerHostInfo;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "e", "(Lkotlin/jvm/functions/Function1;)V", "hostListGet", "d", CmcdData.STREAMING_FORMAT_HLS, "retryIpList", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @Nullable
        public Function0<String> lastHost;

        /* renamed from: b, reason: from kotlin metadata */
        @Nullable
        public Function0<String> lastHostTest;

        /* renamed from: c, reason: from kotlin metadata */
        @Nullable
        public Function1<? super String, ? extends List<ServerHostInfo>> hostListGet;

        /* renamed from: d, reason: from kotlin metadata */
        @Nullable
        public Function0<? extends List<String>> retryIpList;

        @Nullable
        public final Function1<String, List<ServerHostInfo>> a() {
            return this.hostListGet;
        }

        @Nullable
        public final Function0<String> b() {
            return this.lastHost;
        }

        @Nullable
        public final Function0<String> c() {
            return this.lastHostTest;
        }

        @Nullable
        public final Function0<List<String>> d() {
            return this.retryIpList;
        }

        public final void e(@Nullable Function1<? super String, ? extends List<ServerHostInfo>> function1) {
            this.hostListGet = function1;
        }

        public final void f(@Nullable Function0<String> function0) {
            this.lastHost = function0;
        }

        public final void g(@Nullable Function0<String> function0) {
            this.lastHostTest = function0;
        }

        public final void h(@Nullable Function0<? extends List<String>> function0) {
            this.retryIpList = function0;
        }
    }

    public DnsServerHostGet(yy6 yy6Var, b bVar) {
        this.env = yy6Var;
        this.hostsGet = bVar;
        this.presetHost = LazyKt.lazy(new Function0<String>() { // from class: com.heytap.httpdns.serverHost.DnsServerHostGet$presetHost$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return m2i.b.d(this.this$0.getEnv());
            }
        });
    }

    @Nullable
    public final Pair<String, String> a(@Nullable ServerHostInfo hostInfo) {
        int port;
        String host;
        if (y85.a((hostInfo == null || (host = hostInfo.getHost()) == null) ? null : Integer.valueOf(host.length())) == 0) {
            return null;
        }
        Intrinsics.checkNotNull(hostInfo);
        if (!ypl.b(hostInfo.getHost())) {
            return new Pair<>(hostInfo.getScheme() + "://" + hostInfo.getHost(), "");
        }
        ux9 ux9Var = (ux9) HeyCenter.INSTANCE.c(ux9.class);
        UrlInfo urlInfoA = ux9Var != null ? ux9Var.a(hostInfo.getPresetHost()) : null;
        if (urlInfoA != null && (port = urlInfoA.getPort()) > 0) {
            hostInfo.setPort(port);
        }
        if (hostInfo.getPort() == 0) {
            hostInfo.setPort(Intrinsics.areEqual("https", hostInfo.getScheme()) ? 443 : 80);
        }
        return new Pair<>(hostInfo.getScheme() + "://" + hostInfo.getHost() + AbstractJsonLexerKt.COLON + hostInfo.getPort(), y85.c(urlInfoA != null ? urlInfoA.getHost() : null));
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final yy6 getEnv() {
        return this.env;
    }

    @NotNull
    public final List<ServerHostInfo> c() {
        List<ServerHostInfo> listInvoke;
        Function1<String, List<ServerHostInfo>> function1A = this.hostsGet.a();
        return (function1A == null || (listInvoke = function1A.invoke(e())) == null) ? new ArrayList() : listInvoke;
    }

    @NotNull
    public final String d() {
        if (this.env.getIsReleaseEnv()) {
            Function0<String> function0B = this.hostsGet.b();
            return y85.c(function0B != null ? function0B.invoke() : null);
        }
        Function0<String> function0C = this.hostsGet.c();
        return y85.c(function0C != null ? function0C.invoke() : null);
    }

    public final String e() {
        return (String) this.presetHost.getValue();
    }

    @NotNull
    public final List<String> f() {
        List<String> listInvoke;
        Function0<List<String>> function0D = this.hostsGet.d();
        return (function0D == null || (listInvoke = function0D.invoke()) == null) ? new ArrayList() : listInvoke;
    }

    public /* synthetic */ DnsServerHostGet(yy6 yy6Var, b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(yy6Var, bVar);
    }
}
