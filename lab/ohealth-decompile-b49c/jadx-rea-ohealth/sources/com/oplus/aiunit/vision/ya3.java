package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.env.TestEnv;
import com.heytap.nearx.cloudconfig.AreaHostEntity;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.api.AreaCode;
import com.heytap.nearx.cloudconfig.impl.CountryCodeHandler;
import com.heytap.sporthealth.blib.Consistents;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.UnknownHostException;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.apache.commons.codec.language.Soundex;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\t*\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0016\u0010 \u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010!\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0016\u0010#\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\"¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/ya3;", "Lcom/oplus/aiunit/vision/ym0;", "<init>", "()V", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfig", "", "b", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "f", "(Ljava/lang/String;)Ljava/lang/String;", "countryCode", "d", "(Ljava/lang/String;Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;)Ljava/lang/String;", "host", "", "g", "(Ljava/lang/String;)Z", "isTest", "Lcom/oplus/aiunit/vision/n2b;", "logger", "Ljava/io/InputStream;", "e", "(ZLcom/oplus/aiunit/vision/n2b;)Ljava/io/InputStream;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfigCtrl", "Ljava/lang/String;", "configId", "c", "currentCountryCode", "currentHost", "Z", "isHostAvailableFlag", "j", "cloudconfig-area_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class ya3 implements ym0 {
    public static final AreaHostEntity f;
    public static final AreaHostEntity g;
    public static final String h;
    public static final String i;

    /* renamed from: a, reason: from kotlin metadata */
    public CloudConfigCtrl cloudConfigCtrl;

    /* renamed from: b, reason: from kotlin metadata */
    public final String configId = h;

    /* renamed from: c, reason: from kotlin metadata */
    public volatile String currentCountryCode = "";

    /* renamed from: d, reason: from kotlin metadata */
    public volatile String currentHost = "";

    /* renamed from: e, reason: from kotlin metadata */
    public volatile boolean isHostAvailableFlag;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"com/heytap/nearx/cloudconfig/CloudConfigInnerHost$onAttach$1$1", "Lcom/oplus/aiunit/vision/ds9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()[B", "cloudconfig-area_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements ds9 {
        public final /* synthetic */ byte[] a;
        public final /* synthetic */ ya3 b;
        public final /* synthetic */ CloudConfigCtrl c;
        public final /* synthetic */ n2b d;

        public b(byte[] bArr, ya3 ya3Var, CloudConfigCtrl cloudConfigCtrl, n2b n2bVar) {
            this.a = bArr;
            this.b = ya3Var;
            this.c = cloudConfigCtrl;
            this.d = n2bVar;
        }

        @Override // com.oplus.aiunit.vision.ds9
        @NotNull
        public byte[] a() {
            byte[] bArr = this.a;
            n2b.b(this.d, "DynamicAreaHost", ">>>>> 复制内置域名服务[" + this.b.configId + "] <<<<<<", null, null, 12, null);
            return bArr;
        }
    }

    static {
        String strHost = AreaCode.CN.host();
        Intrinsics.checkExpressionValueIsNotNull(strHost, "AreaCode.CN.host()");
        AreaHostEntity areaHostEntity = new AreaHostEntity("CN", strHost, null, 0, 12, null);
        f = areaHostEntity;
        String strHost2 = AreaCode.SEA.host();
        Intrinsics.checkExpressionValueIsNotNull(strHost2, "AreaCode.SEA.host()");
        g = new AreaHostEntity("SEA", strHost2, null, 0, 12, null);
        Uri uri = Uri.parse(vm0.b(""));
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(AreaEnv.configUrl(\"\"))");
        String host = uri.getHost();
        String str = host != null ? host : "";
        Intrinsics.checkExpressionValueIsNotNull(str, "Uri.parse(AreaEnv.configUrl(\"\")).host ?: \"\"");
        h = str;
        Uri uri2 = Uri.parse(vm0.a());
        Intrinsics.checkExpressionValueIsNotNull(uri2, "Uri.parse(AreaEnv.cnUrl())");
        String host2 = uri2.getHost();
        if (host2 == null) {
            host2 = areaHostEntity.getHost();
        }
        Intrinsics.checkExpressionValueIsNotNull(host2, "Uri.parse(AreaEnv.cnUrl(…?: DEFAULT_ENTITY_CN.host");
        i = host2;
    }

    @Override // com.oplus.aiunit.vision.ym0
    @NotNull
    /* renamed from: a */
    public String getConfigUrl() {
        n2b logger;
        n2b logger2;
        n2b logger3;
        CloudConfigCtrl cloudConfigCtrl = this.cloudConfigCtrl;
        if (cloudConfigCtrl != null) {
            String strH0 = cloudConfigCtrl.h0();
            String strA = (strH0 == null || strH0.length() == 0) ? CountryCodeHandler.INSTANCE.a(cloudConfigCtrl.getContext(), cloudConfigCtrl.getLogger()) : strH0;
            boolean zF = iao.f(cloudConfigCtrl.getContext());
            if (cloudConfigCtrl.U() && zF && (!Intrinsics.areEqual(strA, this.currentCountryCode) || !dz3.b.a().matches(this.currentHost) || this.isHostAvailableFlag)) {
                this.currentCountryCode = strA;
                this.currentHost = d(strA, cloudConfigCtrl);
            }
            if (strH0 == null || strH0.length() == 0) {
                cloudConfigCtrl.m0(strA);
                String strH02 = cloudConfigCtrl.h0();
                CloudConfigCtrl cloudConfigCtrl2 = this.cloudConfigCtrl;
                if (cloudConfigCtrl2 != null && (logger = cloudConfigCtrl2.getLogger()) != null) {
                    n2b.h(logger, "DynamicAreaHost", "获取当前CDN域名为" + this.currentHost + "  更新请求配置地区参数" + strH02 + ' ', null, null, 12, null);
                }
            }
            CloudConfigCtrl cloudConfigCtrl3 = this.cloudConfigCtrl;
            if (cloudConfigCtrl3 != null && (logger3 = cloudConfigCtrl3.getLogger()) != null) {
                n2b.h(logger3, "DynamicAreaHost", " 获取当前CDN域名为" + this.currentHost + "  当前国家或地区为" + strA + "    联网开关为" + cloudConfigCtrl.U() + "  网络状况为 " + zF, null, null, 12, null);
            }
            if (cloudConfigCtrl.y()) {
                String strCloudConfigUrl = TestEnv.cloudConfigUrl();
                Intrinsics.checkExpressionValueIsNotNull(strCloudConfigUrl, "com.heytap.env.TestEnv.cloudConfigUrl()");
                this.currentHost = strCloudConfigUrl;
                CloudConfigCtrl cloudConfigCtrl4 = this.cloudConfigCtrl;
                if (cloudConfigCtrl4 != null && (logger2 = cloudConfigCtrl4.getLogger()) != null) {
                    n2b.h(logger2, "DynamicAreaHost", "由于是测试环境最终还是使用host :  " + this.currentHost + "   ", null, null, 12, null);
                }
            }
        }
        return this.currentHost;
    }

    @Override // com.oplus.aiunit.vision.ym0
    public void b(@NotNull CloudConfigCtrl cloudConfig) {
        Intrinsics.checkParameterIsNotNull(cloudConfig, "cloudConfig");
        n2b logger = cloudConfig.getLogger();
        this.cloudConfigCtrl = cloudConfig;
        String strH0 = cloudConfig.h0();
        InputStream inputStreamE = e(cloudConfig.y(), logger);
        if (inputStreamE != null) {
            cloudConfig.r(new b(ByteStreamsKt.readBytes(inputStreamE), this, cloudConfig, logger));
            inputStreamE.close();
        }
        n2b.b(logger, "DynamicAreaHost", ">>>>> 初始化域名服务，默认国家或地区码为： " + strH0 + Typography.less, null, null, 12, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010a A[Catch: Exception -> 0x00fb, TryCatch #0 {Exception -> 0x00fb, blocks: (B:33:0x00aa, B:35:0x00da, B:38:0x00e6, B:41:0x00f4, B:44:0x00fe, B:45:0x0103, B:46:0x0104, B:48:0x010a, B:50:0x0113, B:49:0x010f, B:51:0x0119), top: B:59:0x00aa }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010f A[Catch: Exception -> 0x00fb, TryCatch #0 {Exception -> 0x00fb, blocks: (B:33:0x00aa, B:35:0x00da, B:38:0x00e6, B:41:0x00f4, B:44:0x00fe, B:45:0x0103, B:46:0x0104, B:48:0x010a, B:50:0x0113, B:49:0x010f, B:51:0x0119), top: B:59:0x00aa }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String d(String countryCode, CloudConfigCtrl cloudConfig) {
        String str;
        String strF;
        AreaHostEntity areaHostEntity = f;
        if (Intrinsics.areEqual(countryCode, areaHostEntity.getCountryCode())) {
            str = i;
        } else {
            if (countryCode == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String upperCase = countryCode.toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase()");
            if (!Intrinsics.areEqual(upperCase, "OC")) {
                str = this.configId;
            }
        }
        String strReplace$default = str;
        String str2 = "";
        if (strReplace$default == null || strReplace$default.length() == 0 || countryCode == null || countryCode.length() == 0) {
            return "";
        }
        try {
            String str3 = (String) StringsKt.split$default((CharSequence) strReplace$default, new char[]{'.'}, false, 0, 6, (Object) null).get(0);
            if (cloudConfig.y()) {
                strReplace$default = TestEnv.cloudConfigUrl();
                Intrinsics.checkExpressionValueIsNotNull(strReplace$default, "com.heytap.env.TestEnv.cloudConfigUrl()");
            } else {
                String lowerCase = "CN".toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                if (!StringsKt.contains$default((CharSequence) str3, (CharSequence) lowerCase, false, 2, (Object) null)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str3);
                    sb.append(Soundex.SILENT_MARKER);
                    if (countryCode == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String lowerCase2 = countryCode.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase2, "(this as java.lang.String).toLowerCase()");
                    sb.append(lowerCase2);
                    strReplace$default = StringsKt.replace$default(strReplace$default, str3, sb.toString(), false, 4, (Object) null);
                }
            }
            try {
                n2b.b(cloudConfig.getLogger(), "DynamicAreaHost", "根据国家或地区，当前使用的域名是  " + strReplace$default + "   ", null, null, 12, null);
                this.isHostAvailableFlag = g(strReplace$default) ^ true;
                if (!this.isHostAvailableFlag) {
                    strF = f(strReplace$default);
                } else if (Intrinsics.areEqual(countryCode, areaHostEntity.getCountryCode())) {
                    strF = !cloudConfig.y() ? TestEnv.cloudConfigUrl() : areaHostEntity.getHost();
                    Intrinsics.checkExpressionValueIsNotNull(strF, "if (cloudConfig.debuggab…                        }");
                } else {
                    if (countryCode == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String upperCase2 = countryCode.toUpperCase();
                    Intrinsics.checkExpressionValueIsNotNull(upperCase2, "(this as java.lang.String).toUpperCase()");
                    if (Intrinsics.areEqual(upperCase2, "OC")) {
                        if (!cloudConfig.y()) {
                        }
                        Intrinsics.checkExpressionValueIsNotNull(strF, "if (cloudConfig.debuggab…                        }");
                    } else {
                        strF = g.getHost();
                    }
                }
            } catch (Exception e) {
                e = e;
                str2 = strReplace$default;
                n2b.h(cloudConfig.getLogger(), "DynamicAreaHost", "获取CDN域名出现错误  " + e.getMessage(), null, null, 12, null);
                strF = str2;
                n2b.h(cloudConfig.getLogger(), "DynamicAreaHost", "域名连通性判断完成，最终使用域名为  " + strF, null, null, 12, null);
                return strF;
            }
        } catch (Exception e2) {
            e = e2;
        }
        n2b.h(cloudConfig.getLogger(), "DynamicAreaHost", "域名连通性判断完成，最终使用域名为  " + strF, null, null, 12, null);
        return strF;
    }

    public final InputStream e(boolean isTest, n2b logger) {
        String str = "hardcode_" + this.configId;
        if (!isTest) {
            ClassLoader classLoader = tm6.class.getClassLoader();
            if (classLoader != null) {
                return classLoader.getResourceAsStream(str);
            }
            return null;
        }
        try {
            return TestEnv.cloudConfigResource(str);
        } catch (Exception e) {
            n2b.l(logger, "DynamicAreaHost", "无可用hardcode 配置:" + str + Consistents.SPLIT_DOS + e, null, null, 12, null);
            return null;
        }
    }

    public final String f(@NotNull String str) {
        if (StringsKt.startsWith$default(str, "http", false, 2, (Object) null)) {
            return str;
        }
        return "https://" + str;
    }

    public final boolean g(String host) throws UnknownHostException {
        InetAddress[] addresses;
        b2b.g(b2b.b, "DynamicAreaHost", " 当前正在检查的host is  " + host + ' ', null, new Object[0], 4, null);
        try {
            addresses = InetAddress.getAllByName(host);
        } catch (Exception unused) {
            addresses = new InetAddress[0];
        }
        Intrinsics.checkExpressionValueIsNotNull(addresses, "addresses");
        return !(addresses.length == 0);
    }
}
