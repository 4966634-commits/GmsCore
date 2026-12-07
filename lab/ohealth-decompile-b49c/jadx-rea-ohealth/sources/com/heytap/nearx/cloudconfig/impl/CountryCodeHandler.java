package com.heytap.nearx.cloudconfig.impl;

import android.content.Context;
import android.content.res.Resources;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.accessory.constant.Constants;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.oplus.aiunit.vision.EntityQueryParams;
import com.oplus.aiunit.vision.ef0;
import com.oplus.aiunit.vision.iao;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.qim;
import com.oplus.aiunit.vision.r84;
import com.oplus.aiunit.vision.tm6;
import com.oplus.aiunit.vision.v7e;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u0000 \u001e*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0017B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0016\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/CountryCodeHandler;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/v7e;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfigCtrl", "Ljava/lang/reflect/Method;", HttpHeaders.METHOD, "", TtmlNode.TAG_P, "", "methodName", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/reflect/Method;ILjava/lang/String;)V", "Lcom/oplus/aiunit/vision/hy6;", Constants.EXTRA_PARAMS, "value", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/hy6;Ljava/lang/Object;)V", "Lkotlin/Lazy;", "d", "()Ljava/lang/String;", "countryCode", "b", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "c", "Ljava/lang/reflect/Method;", "I", "e", "Ljava/lang/String;", "g", "cloudconfig-area_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class CountryCodeHandler<T> extends v7e<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public final Lazy countryCode;

    /* renamed from: b, reason: from kotlin metadata */
    public final CloudConfigCtrl cloudConfigCtrl;

    /* renamed from: c, reason: from kotlin metadata */
    public final Method method;

    /* renamed from: d, reason: from kotlin metadata */
    public final int p;

    /* renamed from: e, reason: from kotlin metadata */
    public final String methodName;

    /* renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final ef0 f = new a();

    @Metadata(d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006JQ\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/heytap/nearx/cloudconfig/impl/CountryCodeHandler$a", "Lcom/oplus/aiunit/vision/ef0;", "", "annotation", "", "b", "(Ljava/lang/annotation/Annotation;)Z", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfigCtrl", "Ljava/lang/reflect/Method;", HttpHeaders.METHOD, "", TtmlNode.TAG_P, "Ljava/lang/reflect/Type;", "type", "", "annotations", "Lcom/oplus/aiunit/vision/v7e;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/reflect/Method;ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljava/lang/annotation/Annotation;)Lcom/oplus/aiunit/vision/v7e;", "cloudconfig-area_release"}, k = 1, mv = {1, 4, 0})
    public static final class a implements ef0 {
        @Override // com.oplus.aiunit.vision.ef0
        @NotNull
        public <T> v7e<T> a(@NotNull CloudConfigCtrl cloudConfigCtrl, @NotNull Method method, int p, @NotNull Type type, @NotNull Annotation[] annotations, @NotNull Annotation annotation) {
            Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
            Intrinsics.checkParameterIsNotNull(method, "method");
            Intrinsics.checkParameterIsNotNull(type, "type");
            Intrinsics.checkParameterIsNotNull(annotations, "annotations");
            Intrinsics.checkParameterIsNotNull(annotation, "annotation");
            if (iao.e(type)) {
                throw iao.l(method, p, "Parameter type must not include a type variable or wildcard: %s", type);
            }
            if (annotation instanceof r84) {
                return new CountryCodeHandler(cloudConfigCtrl, method, p, ((r84) annotation).fieldName());
            }
            throw iao.l(method, p, "Parameter <areaHost> must not be null or empty", type);
        }

        @Override // com.oplus.aiunit.vision.ef0
        public boolean b(@NotNull Annotation annotation) {
            Intrinsics.checkParameterIsNotNull(annotation, "annotation");
            return annotation instanceof r84;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/CountryCodeHandler$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/n2b;", "logger", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/n2b;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/ef0;", "DEFAULT_PARSER", "Lcom/oplus/aiunit/vision/ef0;", "b", "()Lcom/oplus/aiunit/vision/ef0;", "cloudconfig-area_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.nearx.cloudconfig.impl.CountryCodeHandler$b, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @JvmStatic
        @NotNull
        public final String a(@NotNull Context context, @Nullable n2b logger) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            try {
                String strB = qim.b.b("persist.sys.oplus.region", "");
                if (strB.length() > 0) {
                    if (logger == null) {
                        return strB;
                    }
                    n2b.l(logger, "DynamicAreaHost", "==== getOplusCountryCode【" + strB + "】 from UserRegionCode", null, null, 12, null);
                    return strB;
                }
            } catch (Exception e) {
                if (logger != null) {
                    String message = e.getMessage();
                    n2b.d(logger, "DynamicAreaHost", message != null ? message : "getUserRegionError", e, null, 8, null);
                }
            }
            try {
                String strB2 = qim.b.b(tm6.INSTANCE.b(), "");
                if (strB2 != null && strB2.length() != 0) {
                    if (logger != null) {
                        n2b.l(logger, "DynamicAreaHost", "==== getCountryCode【" + strB2 + "】 from UserRegionCode", null, null, 12, null);
                    }
                    return strB2;
                }
            } catch (Exception e2) {
                if (logger != null) {
                    String message2 = e2.getMessage();
                    n2b.d(logger, "DynamicAreaHost", message2 != null ? message2 : "getUserRegionError", e2, null, 8, null);
                }
            }
            try {
                String strB3 = qim.b.b("ro.oplus.pipeline.region", "");
                if (strB3.length() > 0) {
                    if (logger != null) {
                        n2b.l(logger, "DynamicAreaHost", "==== getPICountryCode【" + strB3 + "】 from TrackRegionCode", null, null, 12, null);
                    }
                    return strB3;
                }
            } catch (Exception e3) {
                if (logger != null) {
                    String message3 = e3.getMessage();
                    n2b.d(logger, "DynamicAreaHost", message3 != null ? message3 : "getTrackRegionError", e3, null, 8, null);
                }
            }
            try {
                String strB4 = qim.b.b(tm6.INSTANCE.a(), "");
                if (strB4 != null && strB4.length() != 0) {
                    if (logger != null) {
                        n2b.l(logger, "DynamicAreaHost", "==== getCountryCode【" + strB4 + "】 from TrackRegionCode", null, null, 12, null);
                    }
                    return strB4;
                }
            } catch (Exception e4) {
                if (logger != null) {
                    String message4 = e4.getMessage();
                    n2b.d(logger, "DynamicAreaHost", message4 != null ? message4 : "getTrackRegionError", e4, null, 8, null);
                }
            }
            try {
                String strB5 = qim.b.b("ro.vendor.oplus.regionmark", "");
                if (strB5 != null && strB5.length() != 0) {
                    if (logger != null) {
                        n2b.l(logger, "DynamicAreaHost", "==== getCountryCode【" + strB5 + "】 from TrackRegionCode", null, null, 12, null);
                    }
                    return strB5;
                }
            } catch (Exception e5) {
                if (logger != null) {
                    String message5 = e5.getMessage();
                    n2b.d(logger, "DynamicAreaHost", message5 != null ? message5 : "getTrackRegionError", e5, null, 8, null);
                }
            }
            try {
                Resources resources = context.getResources();
                Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
                Locale locale = resources.getConfiguration().locale;
                Intrinsics.checkExpressionValueIsNotNull(locale, "context.resources.configuration.locale");
                String country = locale.getCountry();
                if (country != null && country.length() != 0) {
                    if (logger != null) {
                        n2b.l(logger, "DynamicAreaHost", "==== getCountryCode【" + country + "】 from SettingRegionCode", null, null, 12, null);
                    }
                    return country;
                }
            } catch (Exception e6) {
                if (logger != null) {
                    String message6 = e6.getMessage();
                    if (message6 == null) {
                        message6 = "getSettingRegionError";
                    }
                    n2b.d(logger, "DynamicAreaHost", message6, e6, null, 8, null);
                }
            }
            return "";
        }

        @NotNull
        public final ef0 b() {
            return CountryCodeHandler.f;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public CountryCodeHandler(@NotNull CloudConfigCtrl cloudConfigCtrl, @NotNull Method method, int i, @NotNull String methodName) {
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
        Intrinsics.checkParameterIsNotNull(method, "method");
        Intrinsics.checkParameterIsNotNull(methodName, "methodName");
        this.cloudConfigCtrl = cloudConfigCtrl;
        this.method = method;
        this.p = i;
        this.methodName = methodName;
        this.countryCode = LazyKt.lazy(new Function0<String>() { // from class: com.heytap.nearx.cloudconfig.impl.CountryCodeHandler$countryCode$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                String strH0 = this.this$0.cloudConfigCtrl.h0();
                return strH0.length() == 0 ? CountryCodeHandler.INSTANCE.a(this.this$0.cloudConfigCtrl.getContext(), this.this$0.cloudConfigCtrl.getLogger()) : strH0;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.v7e
    public void a(@NotNull EntityQueryParams params, @Nullable T value) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        String strD = (value == null || value.toString().length() == 0) ? d() : value.toString();
        if (strD == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String upperCase = strD.toUpperCase();
        Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase()");
        if (Intrinsics.areEqual("OC", upperCase)) {
            upperCase = "CN";
        }
        Map<String, String> mapH = params.h();
        Pair pair = TuplesKt.to(this.methodName, upperCase);
        mapH.put(pair.getFirst(), pair.getSecond());
        params.d("countryCode", upperCase);
        params.d("areaHost", params.getConfigCode());
    }

    public final String d() {
        return (String) this.countryCode.getValue();
    }
}
