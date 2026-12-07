package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.env.TestEnv;
import com.heytap.httpdns.env.ApiEnv;
import com.heytap.httpdns.env.WhiteHttpPolicy;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001:\u0004\r\u000f\u0012\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\u0005\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0016\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/m2i;", "", "<init>", "()V", "Lcom/heytap/httpdns/env/ApiEnv;", "env", "", "f", "(Lcom/heytap/httpdns/env/ApiEnv;)Ljava/lang/String;", "e", "Lcom/oplus/aiunit/vision/yy6;", "d", "(Lcom/oplus/aiunit/vision/yy6;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "b", "(Lcom/oplus/aiunit/vision/yy6;)Ljava/util/List;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setDEFAULT_EXT_DNS_HOST$httpdns_release", "(Ljava/lang/String;)V", "DEFAULT_EXT_DNS_HOST", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class m2i {
    public static final m2i b = new m2i();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static String DEFAULT_EXT_DNS_HOST = xb7.c.a();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/m2i$a;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "()Ljava/lang/String;", "HTTPDNS_GET", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        public static final a b = new a();

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public static final String HTTPDNS_GET = "/httpdns/get";

        @NotNull
        public final String a() {
            return HTTPDNS_GET;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\t\u0010\u0007R\u001a\u0010\u0012\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\f\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/m2i$b;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "()Ljava/lang/String;", "DN_LIST", "b", "getGET_SET", "GET_SET", "c", "getDNS", "DNS", "d", "GET_HTTPDNS_SERVER_LIST", "e", "GET_SET_AND_IP", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class b {
        public static final b f = new b();

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public static final String DN_LIST = "/getDNList";

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final String GET_SET = "/getSet";

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final String DNS = "/d";

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final String GET_HTTPDNS_SERVER_LIST = "/getHttpDnsServerList";

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final String GET_SET_AND_IP = "/v2/d";

        @NotNull
        public final String a() {
            return DN_LIST;
        }

        @NotNull
        public final String b() {
            return GET_HTTPDNS_SERVER_LIST;
        }

        @NotNull
        public final String c() {
            return GET_SET_AND_IP;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\n\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/m2i$c;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "()Ljava/lang/String;", "SECURITY_HEADER_KEY", "b", "SECURITY_HEADER_VALUE", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class c {
        public static final c c = new c();

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public static final String SECURITY_HEADER_KEY = "Accept-Security";

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final String SECURITY_HEADER_VALUE = "v2";

        @NotNull
        public final String a() {
            return SECURITY_HEADER_KEY;
        }

        @NotNull
        public final String b() {
            return SECURITY_HEADER_VALUE;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/m2i$d;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "()Ljava/lang/String;", "PUBLIC_KEY_RLS", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class d {
        public static final d b = new d();

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public static final String PUBLIC_KEY_RLS = "3059301306072a8648ce3d020106082a8648ce3d030107034200043d5a5fb0fea339b515ac2b91a351edde77cc26b952d29a13d2f731397dcc6f8c96414d195df40901a42c0bfd2afe50b51b68133bc5262784eda909f599ec4426";

        @NotNull
        public final String a() {
            return PUBLIC_KEY_RLS;
        }
    }

    static {
        List<String> listD = wy6.d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            WhiteHttpPolicy.INSTANCE.add(StringsKt.replace$default((String) it.next(), "http://", "", false, 4, (Object) null));
        }
        xb7 xb7Var = xb7.c;
        if (!StringsKt.isBlank(xb7Var.a())) {
            WhiteHttpPolicy.INSTANCE.add(StringsKt.replace$default(xb7Var.a(), "http://", "", false, 4, (Object) null));
        }
        try {
            WhiteHttpPolicy whiteHttpPolicy = WhiteHttpPolicy.INSTANCE;
            String strTapHttpDnsHostTest = TestEnv.tapHttpDnsHostTest();
            Intrinsics.checkNotNullExpressionValue(strTapHttpDnsHostTest, "com.heytap.env.TestEnv.tapHttpDnsHostTest()");
            whiteHttpPolicy.add(StringsKt.replace$default(strTapHttpDnsHostTest, "http://", "", false, 4, (Object) null));
            String strTapHttpDnsHostDev = TestEnv.tapHttpDnsHostDev();
            Intrinsics.checkNotNullExpressionValue(strTapHttpDnsHostDev, "com.heytap.env.TestEnv.tapHttpDnsHostDev()");
            whiteHttpPolicy.add(StringsKt.replace$default(strTapHttpDnsHostDev, "http://", "", false, 4, (Object) null));
        } catch (Throwable unused) {
        }
    }

    @NotNull
    public final String a(@NotNull yy6 env) {
        Intrinsics.checkNotNullParameter(env, "env");
        if (n2i.$EnumSwitchMapping$3[env.getApiEnv().ordinal()] != 1) {
            return xb7.c.a();
        }
        String strTapHttpExtDnsHost = TestEnv.tapHttpExtDnsHost();
        Intrinsics.checkNotNullExpressionValue(strTapHttpExtDnsHost, "com.heytap.env.TestEnv.tapHttpExtDnsHost()");
        return strTapHttpExtDnsHost;
    }

    @NotNull
    public final List<String> b(@NotNull yy6 env) {
        Intrinsics.checkNotNullParameter(env, "env");
        if (env.getIsReleaseEnv() && env.getIsRegionCN()) {
            try {
                return StringsKt.split$default((CharSequence) xb7.c.b(), new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
            } catch (Throwable unused) {
            }
        }
        return new ArrayList();
    }

    @NotNull
    public final String c() {
        return DEFAULT_EXT_DNS_HOST;
    }

    @NotNull
    public final String d(@NotNull yy6 env) {
        Intrinsics.checkNotNullParameter(env, "env");
        String strC = wy6.c(env.getRegion());
        int i = n2i.$EnumSwitchMapping$2[env.getApiEnv().ordinal()];
        if (i == 1) {
            String host = TestEnv.tapHttpDnsHostTest();
            if (StringsKt.startsWith(strC, "https:", true)) {
                Intrinsics.checkNotNullExpressionValue(host, "host");
                host = StringsKt.replace$default(host, "http://", "https://", false, 4, (Object) null);
            }
            Intrinsics.checkNotNullExpressionValue(host, "if(productHost.startsWit…   host\n                }");
            return host;
        }
        if (i != 2) {
            return strC;
        }
        String host2 = TestEnv.tapHttpDnsHostDev();
        if (StringsKt.startsWith(strC, "https:", true)) {
            Intrinsics.checkNotNullExpressionValue(host2, "host");
            host2 = StringsKt.replace$default(host2, "http://", "https://", false, 4, (Object) null);
        }
        Intrinsics.checkNotNullExpressionValue(host2, "if(productHost.startsWit…   host\n                }");
        return host2;
    }

    @NotNull
    public final String e(@NotNull ApiEnv env) {
        Intrinsics.checkNotNullParameter(env, "env");
        int i = n2i.$EnumSwitchMapping$1[env.ordinal()];
        if (i != 1 && i != 2) {
            return ug6.b();
        }
        return ug6.a();
    }

    @NotNull
    public final String f(@NotNull ApiEnv env) {
        Intrinsics.checkNotNullParameter(env, "env");
        int i = n2i.$EnumSwitchMapping$0[env.ordinal()];
        if (i == 1) {
            String strTaphttpPublicKeyTest = TestEnv.taphttpPublicKeyTest();
            Intrinsics.checkNotNullExpressionValue(strTaphttpPublicKeyTest, "com.heytap.env.TestEnv.taphttpPublicKeyTest()");
            return strTaphttpPublicKeyTest;
        }
        if (i != 2) {
            return d.b.a();
        }
        String strTaphttpPublicKeyDev = TestEnv.taphttpPublicKeyDev();
        Intrinsics.checkNotNullExpressionValue(strTaphttpPublicKeyDev, "com.heytap.env.TestEnv.taphttpPublicKeyDev()");
        return strTaphttpPublicKeyDev;
    }
}
