package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.accessory.constant.Constants;
import com.heytap.nearx.cloudconfig.observable.Observable;
import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004\t\u000b\f\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/v7e;", "P", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/hy6;", Constants.EXTRA_PARAMS, "value", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/hy6;Ljava/lang/Object;)V", "b", "c", "d", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public abstract class v7e<P> {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/v7e$a;", "Lcom/oplus/aiunit/vision/v7e;", "", "Ljava/lang/reflect/Method;", HttpHeaders.METHOD, "", TtmlNode.TAG_P, "<init>", "(Ljava/lang/reflect/Method;I)V", "Lcom/oplus/aiunit/vision/hy6;", Constants.EXTRA_PARAMS, "value", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/hy6;Ljava/lang/Object;)V", "Ljava/lang/reflect/Method;", "b", "I", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class a extends v7e<Object> {

        /* renamed from: a, reason: from kotlin metadata */
        public final Method method;

        /* renamed from: b, reason: from kotlin metadata */
        public final int p;

        public a(@NotNull Method method, int i) {
            Intrinsics.checkParameterIsNotNull(method, "method");
            this.method = method;
            this.p = i;
        }

        @Override // com.oplus.aiunit.vision.v7e
        public void a(@NotNull EntityQueryParams params, @Nullable Object value) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            if (value == null) {
                throw iao.l(this.method, this.p, "@Default parameter is null.", new Object[0]);
            }
            if (!Observable.class.isAssignableFrom(value.getClass())) {
                Type typeJ = params.j();
                if (typeJ == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<*>");
                }
                if (((Class) typeJ).isAssignableFrom(value.getClass())) {
                    params.k(value);
                    return;
                }
            }
            throw iao.l(this.method, this.p, "@Default parameter must be " + this.method.getReturnType() + " or Observable.", new Object[0]);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u00030\u0002B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/v7e$b;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/v7e;", "", "", "Ljava/lang/reflect/Method;", HttpHeaders.METHOD, "", TtmlNode.TAG_P, "<init>", "(Ljava/lang/reflect/Method;I)V", "Lcom/oplus/aiunit/vision/hy6;", Constants.EXTRA_PARAMS, "value", "", "b", "(Lcom/oplus/aiunit/vision/hy6;Ljava/util/Map;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/reflect/Method;", "I", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class b<T> extends v7e<Map<String, ? extends T>> {

        /* renamed from: a, reason: from kotlin metadata */
        public final Method method;

        /* renamed from: b, reason: from kotlin metadata */
        public final int p;

        public b(@NotNull Method method, int i) {
            Intrinsics.checkParameterIsNotNull(method, "method");
            this.method = method;
            this.p = i;
        }

        @Override // com.oplus.aiunit.vision.v7e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(@NotNull EntityQueryParams params, @Nullable Map<String, ? extends T> value) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            if (value == null) {
                throw iao.l(this.method, this.p, "QueryLike map was null", new Object[0]);
            }
            for (Map.Entry<String, ? extends T> entry : value.entrySet()) {
                String key = entry.getKey();
                T value2 = entry.getValue();
                if (key == null) {
                    throw iao.l(this.method, this.p, "Query map contained null key.", new Object[0]);
                }
                if (value2 == null) {
                    throw iao.l(this.method, this.p, "QueryLike map contained null value for key '" + key + "'.", new Object[0]);
                }
                Map<String, String> mapI = params.i();
                if (mapI != null && !mapI.isEmpty()) {
                    throw iao.l(this.method, this.p, "Method @QueryMap and @QueryLike Annotations cannot be used simultaneously.", new Object[0]);
                }
                params.a(key, value2.toString());
            }
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u00030\u0002B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/v7e$c;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/v7e;", "", "", "Ljava/lang/reflect/Method;", HttpHeaders.METHOD, "", TtmlNode.TAG_P, "<init>", "(Ljava/lang/reflect/Method;I)V", "Lcom/oplus/aiunit/vision/hy6;", Constants.EXTRA_PARAMS, "value", "", "b", "(Lcom/oplus/aiunit/vision/hy6;Ljava/util/Map;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/reflect/Method;", "I", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class c<T> extends v7e<Map<String, ? extends T>> {

        /* renamed from: a, reason: from kotlin metadata */
        public final Method method;

        /* renamed from: b, reason: from kotlin metadata */
        public final int p;

        public c(@NotNull Method method, int i) {
            Intrinsics.checkParameterIsNotNull(method, "method");
            this.method = method;
            this.p = i;
        }

        @Override // com.oplus.aiunit.vision.v7e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(@NotNull EntityQueryParams params, @Nullable Map<String, ? extends T> value) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            if (value == null) {
                throw iao.l(this.method, this.p, "Query map was null", new Object[0]);
            }
            for (Map.Entry<String, ? extends T> entry : value.entrySet()) {
                String key = entry.getKey();
                T value2 = entry.getValue();
                if (key == null) {
                    throw iao.l(this.method, this.p, "Query map contained null key.", new Object[0]);
                }
                if (value2 == null) {
                    throw iao.l(this.method, this.p, "Query map contained null value for key '" + key + "'.", new Object[0]);
                }
                Map<String, String> mapH = params.h();
                if (mapH != null && !mapH.isEmpty()) {
                    throw iao.l(this.method, this.p, "Method @QueryMap and @QueryLike Annotations cannot be used simultaneously.", new Object[0]);
                }
                params.b(key, value2.toString());
            }
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/v7e$d;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/v7e;", "Ljava/lang/reflect/Method;", HttpHeaders.METHOD, "", TtmlNode.TAG_P, "", "methodName", "<init>", "(Ljava/lang/reflect/Method;ILjava/lang/String;)V", "Lcom/oplus/aiunit/vision/hy6;", Constants.EXTRA_PARAMS, "value", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/hy6;Ljava/lang/Object;)V", "Ljava/lang/reflect/Method;", "b", "I", "c", "Ljava/lang/String;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class d<T> extends v7e<T> {

        /* renamed from: a, reason: from kotlin metadata */
        public final Method method;

        /* renamed from: b, reason: from kotlin metadata */
        public final int p;

        /* renamed from: c, reason: from kotlin metadata */
        public final String methodName;

        public d(@NotNull Method method, int i, @NotNull String methodName) {
            Intrinsics.checkParameterIsNotNull(method, "method");
            Intrinsics.checkParameterIsNotNull(methodName, "methodName");
            this.method = method;
            this.p = i;
            this.methodName = methodName;
        }

        @Override // com.oplus.aiunit.vision.v7e
        public void a(@NotNull EntityQueryParams params, @Nullable T value) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            if (value == null) {
                throw iao.l(this.method, this.p, "Query was null", new Object[0]);
            }
            params.b(this.methodName, value.toString());
        }
    }

    public abstract void a(@NotNull EntityQueryParams params, @Nullable P value) throws IOException;
}
