package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b#\u0010\u001aR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010$\u001a\u0004\b%\u0010&R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b'\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b-\u0010&R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b)\u0010.\u001a\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/hy6;", "", "", "configCode", "", "queryMap", "queryLike", "defaultValue", "extInfo", "", "Ljava/lang/reflect/Type;", "entityType", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Object;Ljava/util/Map;Ljava/util/List;)V", "j", "()Ljava/lang/reflect/Type;", "c", "key", "value", "", "b", "(Ljava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "(Ljava/lang/String;Ljava/lang/Object;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "Ljava/util/Map;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/util/Map;", CmcdData.STREAMING_FORMAT_HLS, "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "k", "(Ljava/lang/Object;)V", "g", "Ljava/util/List;", "getEntityType", "()Ljava/util/List;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.hy6, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class EntityQueryParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String configCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> queryMap;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> queryLike;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public Object defaultValue;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, Object> extInfo;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Type> entityType;

    /* JADX WARN: Multi-variable type inference failed */
    public EntityQueryParams(@NotNull String configCode, @NotNull Map<String, String> queryMap, @NotNull Map<String, String> queryLike, @Nullable Object obj, @NotNull Map<String, Object> extInfo, @NotNull List<? extends Type> entityType) {
        Intrinsics.checkParameterIsNotNull(configCode, "configCode");
        Intrinsics.checkParameterIsNotNull(queryMap, "queryMap");
        Intrinsics.checkParameterIsNotNull(queryLike, "queryLike");
        Intrinsics.checkParameterIsNotNull(extInfo, "extInfo");
        Intrinsics.checkParameterIsNotNull(entityType, "entityType");
        this.configCode = configCode;
        this.queryMap = queryMap;
        this.queryLike = queryLike;
        this.defaultValue = obj;
        this.extInfo = extInfo;
        this.entityType = entityType;
    }

    public final void a(@NotNull String key, @NotNull String value) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.queryLike.put(key, value);
    }

    public final void b(@NotNull String key, @NotNull String value) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.queryMap.put(key, value);
    }

    @NotNull
    public final Type c() {
        return (Type) CollectionsKt.last((List) this.entityType);
    }

    public final void d(@NotNull String key, @NotNull Object value) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        Intrinsics.checkParameterIsNotNull(value, "value");
        this.extInfo.put(key, value);
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getConfigCode() {
        return this.configCode;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityQueryParams)) {
            return false;
        }
        EntityQueryParams entityQueryParams = (EntityQueryParams) other;
        return Intrinsics.areEqual(this.configCode, entityQueryParams.configCode) && Intrinsics.areEqual(this.queryMap, entityQueryParams.queryMap) && Intrinsics.areEqual(this.queryLike, entityQueryParams.queryLike) && Intrinsics.areEqual(this.defaultValue, entityQueryParams.defaultValue) && Intrinsics.areEqual(this.extInfo, entityQueryParams.extInfo) && Intrinsics.areEqual(this.entityType, entityQueryParams.entityType);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final Object getDefaultValue() {
        return this.defaultValue;
    }

    @NotNull
    public final Map<String, Object> g() {
        return this.extInfo;
    }

    @NotNull
    public final Map<String, String> h() {
        return this.queryLike;
    }

    public int hashCode() {
        String str = this.configCode;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map<String, String> map = this.queryMap;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        Map<String, String> map2 = this.queryLike;
        int iHashCode3 = (iHashCode2 + (map2 != null ? map2.hashCode() : 0)) * 31;
        Object obj = this.defaultValue;
        int iHashCode4 = (iHashCode3 + (obj != null ? obj.hashCode() : 0)) * 31;
        Map<String, Object> map3 = this.extInfo;
        int iHashCode5 = (iHashCode4 + (map3 != null ? map3.hashCode() : 0)) * 31;
        List<Type> list = this.entityType;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public final Map<String, String> i() {
        return this.queryMap;
    }

    @NotNull
    public final Type j() {
        return this.entityType.get(1);
    }

    public final void k(@Nullable Object obj) {
        this.defaultValue = obj;
    }

    @NotNull
    public String toString() {
        return "EntityQueryParams(configCode=" + this.configCode + ", queryMap=" + this.queryMap + ", queryLike=" + this.queryLike + ", defaultValue=" + this.defaultValue + ", extInfo=" + this.extInfo + ", entityType=" + this.entityType + ")";
    }

    public /* synthetic */ EntityQueryParams(String str, Map map, Map map2, Object obj, Map map3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? new ConcurrentHashMap() : map, (i & 4) != 0 ? new ConcurrentHashMap() : map2, (i & 8) != 0 ? null : obj, (i & 16) != 0 ? new ConcurrentHashMap() : map3, (i & 32) != 0 ? CollectionsKt.emptyList() : list);
    }
}
