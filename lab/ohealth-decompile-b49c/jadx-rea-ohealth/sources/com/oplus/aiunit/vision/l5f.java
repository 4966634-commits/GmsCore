package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.impl.EntityDBProvider;
import com.heytap.nearx.cloudconfig.impl.ObservableQueryExecutor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0010\u0018\u0000 -*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u001aB\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\t2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0004¢\u0006\u0004\b\u0010\u0010\u000fJ9\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0013\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001a\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\u00020\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0006\u0012\u0002\b\u00030%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010\u001d\u001a\u0004\b,\u0010\u001f¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/l5f;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfig", "", "configCode", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/String;)V", "R", "Lcom/oplus/aiunit/vision/hy6;", "queryParams", "Lcom/oplus/aiunit/vision/vq9;", "adapter", "e", "(Lcom/oplus/aiunit/vision/hy6;Lcom/oplus/aiunit/vision/vq9;)Ljava/lang/Object;", "g", "Ljava/lang/Class;", "entityClass", "Lcom/oplus/aiunit/vision/ay6;", "b", "(Lcom/oplus/aiunit/vision/hy6;Ljava/lang/Class;)Lcom/oplus/aiunit/vision/ay6;", "queryConverter", "", "queryMap", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Object;Ljava/util/Map;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "d", "()Ljava/lang/String;", "TAG", "Ljava/util/concurrent/atomic/AtomicBoolean;", "j", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isQueryConverted", "Lcom/oplus/aiunit/vision/ey6;", "k", "Lcom/oplus/aiunit/vision/ey6;", "entityProvider", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", CmcdData.OBJECT_TYPE_MANIFEST, "c", "n", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public class l5f<T> {

    /* renamed from: n, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: j, reason: from kotlin metadata */
    public final AtomicBoolean isQueryConverted;

    /* renamed from: k, reason: from kotlin metadata */
    public final ey6<?> entityProvider;

    /* renamed from: l, reason: from kotlin metadata */
    public final CloudConfigCtrl cloudConfig;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String configCode;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/l5f$a;", "", "<init>", "()V", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfig", "", "configCode", "", "async", "Lcom/oplus/aiunit/vision/l5f;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/String;Z)Lcom/oplus/aiunit/vision/l5f;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.l5f$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final <T> l5f<T> a(@NotNull CloudConfigCtrl cloudConfig, @NotNull String configCode, boolean async) {
            Intrinsics.checkParameterIsNotNull(cloudConfig, "cloudConfig");
            Intrinsics.checkParameterIsNotNull(configCode, "configCode");
            return async ? new ObservableQueryExecutor(cloudConfig, configCode) : new l5f<>(cloudConfig, configCode);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public l5f(@NotNull CloudConfigCtrl cloudConfig, @NotNull String configCode) {
        Intrinsics.checkParameterIsNotNull(cloudConfig, "cloudConfig");
        Intrinsics.checkParameterIsNotNull(configCode, "configCode");
        this.cloudConfig = cloudConfig;
        this.configCode = configCode;
        this.TAG = "Observable[" + configCode + AbstractJsonLexerKt.END_LIST;
        this.isQueryConverted = new AtomicBoolean(false);
        ey6<?> ey6VarW = CloudConfigCtrl.W(cloudConfig, configCode, cloudConfig.G(configCode), false, 4, null);
        if (ey6VarW == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.heytap.nearx.cloudconfig.api.EntityProvider<kotlin.Any>");
        }
        this.entityProvider = ey6VarW;
    }

    public static /* synthetic */ Object f(l5f l5fVar, EntityQueryParams entityQueryParams, vq9 vq9Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queryEntities");
        }
        if ((i & 2) != 0) {
            vq9Var = vq9.INSTANCE.a();
        }
        return l5fVar.e(entityQueryParams, vq9Var);
    }

    public final void a(Object queryConverter, Map<String, String> queryMap) {
        if (queryMap == null || queryMap.isEmpty() || !(queryConverter instanceof j5f)) {
            return;
        }
        Map<? extends String, ? extends String> map = (Map) ((j5f) queryConverter).a(queryMap);
        queryMap.clear();
        queryMap.putAll(map);
    }

    public final <T> ay6<T, Object> b(EntityQueryParams queryParams, Class<T> entityClass) {
        Map<String, String> mapH;
        ay6<T, Object> ay6VarB = this.cloudConfig.B(entityClass, queryParams.c());
        Map<String, String> mapI = queryParams.i();
        if (((mapI == null || mapI.isEmpty()) && ((mapH = queryParams.h()) == null || mapH.isEmpty())) || this.isQueryConverted.get()) {
            return ay6VarB;
        }
        a(ay6VarB, queryParams.i());
        a(ay6VarB, queryParams.h());
        this.isQueryConverted.set(true);
        return ay6VarB;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getConfigCode() {
        return this.configCode;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }

    @Nullable
    public <R> R e(@NotNull EntityQueryParams queryParams, @NotNull vq9 adapter) {
        Intrinsics.checkParameterIsNotNull(queryParams, "queryParams");
        Intrinsics.checkParameterIsNotNull(adapter, "adapter");
        return (R) g(queryParams, adapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final <R> R g(@NotNull EntityQueryParams queryParams, @NotNull vq9 adapter) {
        Collection collectionE;
        Object objConvert;
        Intrinsics.checkParameterIsNotNull(queryParams, "queryParams");
        Intrinsics.checkParameterIsNotNull(adapter, "adapter");
        try {
            ey6<?> ey6Var = this.entityProvider;
            if (ey6Var instanceof EntityDBProvider) {
                ay6<T, Object> ay6VarB = b(queryParams, CoreEntity.class);
                List<CoreEntity> listFilterNotNull = CollectionsKt.filterNotNull(((EntityDBProvider) this.entityProvider).i(queryParams));
                collectionE = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFilterNotNull, 10));
                for (CoreEntity coreEntity : listFilterNotNull) {
                    if (ay6VarB != null && (objConvert = ay6VarB.convert(coreEntity)) != 0) {
                        coreEntity = objConvert;
                    }
                    collectionE.add(coreEntity);
                }
            } else {
                collectionE = ey6Var instanceof dy6 ? ((dy6) ey6Var).e(queryParams) : ey6Var instanceof cy6 ? ((cy6) ey6Var).d(queryParams) : CollectionsKt.emptyList();
            }
            n2b.h(this.cloudConfig.getLogger(), "Query[" + this.configCode + AbstractJsonLexerKt.END_LIST, '\n' + queryParams + ", \nEntityProvider：" + this.entityProvider.getClass().getSimpleName() + ", \nQueryResult：" + collectionE, null, null, 12, null);
            if (collectionE != null) {
                return (R) adapter.b(queryParams, collectionE);
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<T>");
        } catch (Exception e) {
            n2b.d(this.cloudConfig.getLogger(), "Query[" + this.configCode + AbstractJsonLexerKt.END_LIST, "query entities failed , reason is " + e, null, null, 12, null);
            return (R) adapter.b(queryParams, CollectionsKt.emptyList());
        }
    }
}
