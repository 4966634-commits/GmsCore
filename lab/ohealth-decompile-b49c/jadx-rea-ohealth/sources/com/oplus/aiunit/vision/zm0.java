package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.AreaHostEntity;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.observable.Observable;
import com.oplus.aiunit.vision.yx6;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.language.Soundex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 .*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003:\u0001\u0013B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0013\u001a\u0004\u0018\u00018\u0003\"\u0004\b\u0002\u0010\r\"\u0004\b\u0003\u0010\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u001d*\u00020\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/zm0;", ExifInterface.GPS_DIRECTION_TRUE, "R", "Lcom/oplus/aiunit/vision/xx6;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfig", "Ljava/lang/reflect/Type;", "returnType", "entityType", "", "isAsync", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;Z)V", "ResultT", "ReturnT", "Lcom/oplus/aiunit/vision/hy6;", "queryParams", "", "queryList", "b", "(Lcom/oplus/aiunit/vision/hy6;Ljava/util/List;)Ljava/lang/Object;", "", "configCode", "areaCode", "sourceHost", "tag", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "code", "", "e", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/n2b;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/n2b;", "logger", "Lkotlin/text/Regex;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/text/Regex;", "URL_REGEX", "j", "HOST_REGEX", "k", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "getCloudConfig", "()Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", CmcdData.OBJECT_TYPE_MANIFEST, "cloudconfig-area_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class zm0<T, R> extends xx6<T, R> {

    /* renamed from: h, reason: from kotlin metadata */
    public final n2b logger;

    /* renamed from: i, reason: from kotlin metadata */
    public final Regex URL_REGEX;

    /* renamed from: j, reason: from kotlin metadata */
    public final Regex HOST_REGEX;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final CloudConfigCtrl cloudConfig;

    /* renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final yx6.a l = new a();

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J8\u0010\n\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/oplus/aiunit/vision/zm0$a", "Lcom/oplus/aiunit/vision/yx6$a;", "Ljava/lang/reflect/Type;", "returnType", "", "", "annotations", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfig", "Lcom/oplus/aiunit/vision/yx6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;)Lcom/oplus/aiunit/vision/yx6;", "entityType", "b", "(Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;", "cloudconfig-area_release"}, k = 1, mv = {1, 4, 0})
    public static final class a extends yx6.a {
        @Override // com.oplus.aiunit.vision.yx6.a
        @Nullable
        public yx6<?, ?> a(@NotNull Type returnType, @NotNull Annotation[] annotations, @NotNull CloudConfigCtrl cloudConfig) {
            Intrinsics.checkParameterIsNotNull(returnType, "returnType");
            Intrinsics.checkParameterIsNotNull(annotations, "annotations");
            Intrinsics.checkParameterIsNotNull(cloudConfig, "cloudConfig");
            Class<?> clsC = iao.c(returnType);
            if (Intrinsics.areEqual(b(returnType, clsC), AreaHostEntity.class)) {
                return new zm0(cloudConfig, returnType, clsC, false);
            }
            if (!(returnType instanceof ParameterizedType)) {
                return null;
            }
            Type typeB = iao.b(0, (ParameterizedType) returnType);
            Class<?> clsC2 = iao.c(typeB);
            if (Intrinsics.areEqual(clsC, Observable.class) && Intrinsics.areEqual(b(typeB, clsC2), AreaHostEntity.class)) {
                return new zm0(cloudConfig, returnType, clsC2, true);
            }
            return null;
        }

        @NotNull
        public final Type b(@NotNull Type returnType, @NotNull Type entityType) {
            Intrinsics.checkParameterIsNotNull(returnType, "returnType");
            Intrinsics.checkParameterIsNotNull(entityType, "entityType");
            return Intrinsics.areEqual(entityType, List.class) ? iao.c(iao.b(0, (ParameterizedType) returnType)) : entityType;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/zm0$b;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/yx6$a;", "FACTORY", "Lcom/oplus/aiunit/vision/yx6$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/yx6$a;", "cloudconfig-area_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.zm0$b, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final yx6.a a() {
            return zm0.l;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm0(@NotNull CloudConfigCtrl cloudConfig, @NotNull Type returnType, @NotNull Type entityType, boolean z) {
        super(cloudConfig, returnType, entityType, z);
        Intrinsics.checkParameterIsNotNull(cloudConfig, "cloudConfig");
        Intrinsics.checkParameterIsNotNull(returnType, "returnType");
        Intrinsics.checkParameterIsNotNull(entityType, "entityType");
        this.cloudConfig = cloudConfig;
        this.logger = cloudConfig.getLogger();
        this.URL_REGEX = new Regex("((http|ftp|https):\\/\\/)?[\\w\\-_]+(\\.[\\w\\-_]+)+([\\w\\-\\.,@?^=%&:/~\\+#]*[\\w\\-\\@?^=%&/~\\+#])?");
        this.HOST_REGEX = new Regex("[0-9a-zA-Z]([-.\\\\w]*[0-9a-zA-Z])*(:(0-9)*)*");
    }

    public static /* synthetic */ List g(zm0 zm0Var, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = "";
        }
        return zm0Var.f(str, str2, str3, str4);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
    @Override // com.oplus.aiunit.vision.xx6, com.oplus.aiunit.vision.vq9
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <ResultT, ReturnT> ReturnT b(@NotNull EntityQueryParams queryParams, @Nullable List<? extends ResultT> queryList) throws UnknownHostException {
        Pair pair;
        zm0<T, R> zm0Var;
        List<? extends ResultT> listG;
        String string;
        Intrinsics.checkParameterIsNotNull(queryParams, "queryParams");
        Object defaultValue = queryParams.getDefaultValue();
        Map<String, Object> mapG = queryParams.g();
        Object obj = mapG.get("config_code");
        String str = (obj == null || (string = obj.toString()) == null) ? "" : string;
        Object obj2 = mapG.get("countryCode");
        String string2 = obj2 != null ? obj2.toString() : null;
        Object obj3 = mapG.get("areaHost");
        Pair pair2 = new Pair(string2, obj3 != null ? obj3.toString() : null);
        String str2 = (String) pair2.component1();
        String str3 = (String) pair2.component2();
        if (defaultValue == null) {
            pair = new Pair("", "");
        } else {
            if (defaultValue instanceof AreaHostEntity) {
                AreaHostEntity areaHostEntity = (AreaHostEntity) defaultValue;
                String countryCode = areaHostEntity.getCountryCode();
                if (countryCode == null) {
                    countryCode = "";
                }
                pair = new Pair(countryCode, areaHostEntity.getHost());
            } else {
                pair = null;
            }
            if (pair == null) {
            }
        }
        String str4 = (String) pair.component1();
        List<? extends ResultT> list = queryList;
        if (list == null || list.isEmpty()) {
            e("①>> 未查询到匹配的国家或地区码和对应域名", str);
            zm0Var = this;
            listG = g(zm0Var, str, str2 != null ? str2 : str4, str3, null, 8, null);
        } else {
            List<? extends ResultT> list2 = queryList;
            listG = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (AreaHostEntity areaHostEntity2 : list2) {
                if (areaHostEntity2 instanceof AreaHostEntity) {
                    AreaHostEntity areaHostEntity3 = (AreaHostEntity) areaHostEntity2;
                    areaHostEntity3.setState(1);
                    String host = areaHostEntity3.getHost();
                    if ((host == null || host.length() == 0) && areaHostEntity3.getArea().length() > 0) {
                        List<T> listF = f(str, areaHostEntity3.getArea(), str3, areaHostEntity3.getTag());
                        areaHostEntity2 = listF != null ? (Object) CollectionsKt.firstOrNull((List) listF) : null;
                    }
                }
                listG.add(areaHostEntity2);
            }
            e("①>> 查询匹配的国家或地区码和对应域名为： " + queryList, str);
            zm0Var = this;
        }
        return (ReturnT) super.b(queryParams, listG);
    }

    public final void e(@NotNull String str, String str2) {
        n2b.h(this.logger, "DynamicAreaHost[" + str2 + AbstractJsonLexerKt.END_LIST, str, null, null, 12, null);
    }

    public final List<T> f(String configCode, String areaCode, String sourceHost, String tag) throws UnknownHostException {
        String host;
        InetAddress[] addresses;
        List<T> listEmptyList;
        List<String> groupValues;
        if (!this.cloudConfig.U()) {
            e("②>> 降级拼接域名失败，无可用网络", configCode);
            return CollectionsKt.emptyList();
        }
        if (sourceHost == null || sourceHost.length() == 0 || !this.URL_REGEX.matches(sourceHost)) {
            e("②>> 降级拼接域名失败，未知的域名: " + sourceHost, configCode);
            return CollectionsKt.emptyList();
        }
        MatchResult matchResultFind$default = Regex.find$default(this.HOST_REGEX, sourceHost, 0, 2, null);
        if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (host = groupValues.get(0)) == null) {
            Uri uri = Uri.parse(sourceHost);
            Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(sourceHost)");
            host = uri.getHost();
        }
        String str = host;
        if (str == null) {
            return null;
        }
        String str2 = (String) StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null).get(0);
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(Soundex.SILENT_MARKER);
        if (areaCode == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = areaCode.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
        sb.append(lowerCase);
        String strReplace$default = StringsKt.replace$default(str, str2, sb.toString(), false, 4, (Object) null);
        try {
            addresses = InetAddress.getAllByName(strReplace$default);
        } catch (Exception unused) {
            addresses = new InetAddress[0];
        }
        Intrinsics.checkExpressionValueIsNotNull(addresses, "addresses");
        if (addresses.length == 0) {
            e("②>> 降级拼接域名失败，未知的域名: " + strReplace$default, configCode);
            listEmptyList = CollectionsKt.emptyList();
        } else {
            e("②>> 使用域名降级策略, 尝试拼接域名: " + strReplace$default, configCode);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(Soundex.SILENT_MARKER);
            String lowerCase2 = areaCode.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase2, "(this as java.lang.String).toLowerCase()");
            sb2.append(lowerCase2);
            listEmptyList = CollectionsKt.listOf(new AreaHostEntity(areaCode, StringsKt.replace$default(sourceHost, str2, sb2.toString(), false, 4, (Object) null), areaCode, tag, 2));
        }
        if (listEmptyList != null) {
            return listEmptyList;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<T>");
    }
}
