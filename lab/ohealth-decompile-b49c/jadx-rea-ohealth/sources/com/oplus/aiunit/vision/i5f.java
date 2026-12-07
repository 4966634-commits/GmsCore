package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.observable.Observable;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u000b\u0018\u0000 (2\u00020\u0001:\u0001\u0017B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u000e\"\u0004\b\u0000\u0010\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u0012\u0010\u0010J\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR\u001a\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001cR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/i5f;", "", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfig", "", "configCode", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/String;)V", "value", "b", "(Ljava/lang/Object;)Lcom/oplus/aiunit/vision/i5f;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "entityClass", "Lcom/heytap/nearx/cloudconfig/observable/Observable;", "c", "(Ljava/lang/Class;)Lcom/heytap/nearx/cloudconfig/observable/Observable;", "", "d", "R", "e", "()Lcom/heytap/nearx/cloudconfig/observable/Observable;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "Ljava/lang/reflect/Type;", "Ljava/lang/reflect/Type;", "collectionType", "Ljava/lang/Class;", "entityType", "", "Ljava/util/Map;", "queryMap", "queryLike", "Ljava/lang/Object;", "defaultValue", "f", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "g", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class i5f {

    /* renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public Type collectionType;

    /* renamed from: b, reason: from kotlin metadata */
    public Class<?> entityType;

    /* renamed from: c, reason: from kotlin metadata */
    public final Map<String, String> queryMap;

    /* renamed from: d, reason: from kotlin metadata */
    public final Map<String, String> queryLike;

    /* renamed from: e, reason: from kotlin metadata */
    public Object defaultValue;

    /* renamed from: f, reason: from kotlin metadata */
    public final CloudConfigCtrl cloudConfig;

    /* renamed from: g, reason: from kotlin metadata */
    public final String configCode;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/i5f$a;", "", "<init>", "()V", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfig", "", "configCode", "Lcom/oplus/aiunit/vision/i5f;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/String;)Lcom/oplus/aiunit/vision/i5f;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.i5f$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final i5f a(@NotNull CloudConfigCtrl cloudConfig, @NotNull String configCode) {
            Intrinsics.checkParameterIsNotNull(cloudConfig, "cloudConfig");
            Intrinsics.checkParameterIsNotNull(configCode, "configCode");
            return new i5f(cloudConfig, configCode, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public i5f(CloudConfigCtrl cloudConfigCtrl, String str) {
        this.cloudConfig = cloudConfigCtrl;
        this.configCode = str;
        this.entityType = Object.class;
        this.queryMap = new ConcurrentHashMap();
        this.queryLike = new ConcurrentHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z;
        Object obj = this.defaultValue;
        if (obj == null) {
            return;
        }
        if (this.collectionType == null) {
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            if (obj.getClass().isAssignableFrom(this.entityType)) {
                return;
            }
            throw new IllegalArgumentException(("QueryParams -> DefaultValue Error: " + this.defaultValue + " must be typeOf " + this.entityType).toString());
        }
        if (!(obj instanceof List)) {
            throw new IllegalArgumentException(("QueryParams -> DefaultValue Error: " + this.defaultValue + " must be typeOf " + this.collectionType).toString());
        }
        if (obj == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<*>");
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            z = true;
        } else {
            Object objFirst = CollectionsKt.first((List<? extends Object>) list);
            if (objFirst == null) {
                Intrinsics.throwNpe();
            }
            if (!objFirst.getClass().isAssignableFrom(this.entityType)) {
                z = false;
            }
        }
        if (z) {
            return;
        }
        throw new IllegalArgumentException(("QueryParams -> DefaultValue Error: " + this.defaultValue + " must be typeOf List<" + this.entityType + Typography.greater).toString());
    }

    @NotNull
    public final i5f b(@NotNull Object value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.defaultValue = value;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final <T> Observable<T> c(@NotNull Class<T> entityClass) {
        Intrinsics.checkParameterIsNotNull(entityClass, "entityClass");
        this.entityType = entityClass;
        a();
        return e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final <T> Observable<List<T>> d(@NotNull Class<T> entityClass) {
        Intrinsics.checkParameterIsNotNull(entityClass, "entityClass");
        this.collectionType = List.class;
        this.entityType = entityClass;
        a();
        return e();
    }

    public final <R> Observable<R> e() {
        l5f l5fVarA = l5f.INSTANCE.a(this.cloudConfig, this.configCode, true);
        String str = this.configCode;
        Map<String, String> map = this.queryMap;
        Map<String, String> map2 = this.queryLike;
        Object obj = this.defaultValue;
        Class<?> cls = Observable.INSTANCE.getClass();
        Type type = this.collectionType;
        if (type == null) {
            type = this.entityType;
        }
        Object objF = l5f.f(l5fVarA, new EntityQueryParams(str, map, map2, obj, null, CollectionsKt.listOf((Object[]) new Type[]{cls, type, this.entityType}), 16, null), null, 2, null);
        if (objF == null) {
            Intrinsics.throwNpe();
        }
        return (Observable) objF;
    }

    public /* synthetic */ i5f(CloudConfigCtrl cloudConfigCtrl, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(cloudConfigCtrl, str);
    }
}
