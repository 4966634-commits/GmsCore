package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.observable.Observable;
import com.oplus.aiunit.vision.yx6;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\b\u0016\u0018\u0000 &*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u00020\u0004:\u0001\u001fB)\b\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0017\u001a\u0004\u0018\u00018\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u001f\u001a\u0004\u0018\u00018\u0003\"\u0004\b\u0002\u0010\u0019\"\u0004\b\u0003\u0010\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/xx6;", ExifInterface.GPS_DIRECTION_TRUE, "R", "Lcom/oplus/aiunit/vision/yx6;", "Lcom/oplus/aiunit/vision/vq9;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "ccfit", "Ljava/lang/reflect/Type;", "returnType", "entityType", "", "isAsync", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;Z)V", "d", "()Ljava/lang/reflect/Type;", "", "configId", "Lcom/oplus/aiunit/vision/c8c;", "methodParams", "", "", "args", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/aiunit/vision/c8c;[Ljava/lang/Object;)Ljava/lang/Object;", "ResultT", "ReturnT", "Lcom/oplus/aiunit/vision/hy6;", "queryParams", "", "queryList", "b", "(Lcom/oplus/aiunit/vision/hy6;Ljava/util/List;)Ljava/lang/Object;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "c", "Ljava/lang/reflect/Type;", "e", "Z", "g", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public class xx6<T, R> implements yx6<T, R>, vq9 {

    /* renamed from: b, reason: from kotlin metadata */
    public final CloudConfigCtrl ccfit;

    /* renamed from: c, reason: from kotlin metadata */
    public final Type returnType;

    /* renamed from: d, reason: from kotlin metadata */
    public final Type entityType;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean isAsync;

    /* renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final yx6.a f = new a();

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J8\u0010\n\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/xx6$a", "Lcom/oplus/aiunit/vision/yx6$a;", "Ljava/lang/reflect/Type;", "returnType", "", "", "annotations", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfig", "Lcom/oplus/aiunit/vision/yx6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;)Lcom/oplus/aiunit/vision/yx6;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class a extends yx6.a {
        @Override // com.oplus.aiunit.vision.yx6.a
        @Nullable
        public yx6<?, ?> a(@NotNull Type returnType, @NotNull Annotation[] annotations, @NotNull CloudConfigCtrl cloudConfig) {
            Intrinsics.checkParameterIsNotNull(returnType, "returnType");
            Intrinsics.checkParameterIsNotNull(annotations, "annotations");
            Intrinsics.checkParameterIsNotNull(cloudConfig, "cloudConfig");
            Class<?> clsC = iao.c(returnType);
            if (!Intrinsics.areEqual(clsC, Observable.class)) {
                return new xx6(cloudConfig, returnType, clsC, false);
            }
            if (returnType instanceof ParameterizedType) {
                return new xx6(cloudConfig, returnType, iao.c(iao.b(0, (ParameterizedType) returnType)), true);
            }
            throw new IllegalStateException("Observable return type must be parameterized as Observable<Foo> or Observable<? extends Foo>");
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/xx6$b;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/yx6$a;", "FACTORY", "Lcom/oplus/aiunit/vision/yx6$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/yx6$a;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.xx6$b, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final yx6.a a() {
            return xx6.f;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public xx6(@NotNull CloudConfigCtrl ccfit, @NotNull Type returnType, @NotNull Type entityType, boolean z) {
        Intrinsics.checkParameterIsNotNull(ccfit, "ccfit");
        Intrinsics.checkParameterIsNotNull(returnType, "returnType");
        Intrinsics.checkParameterIsNotNull(entityType, "entityType");
        this.ccfit = ccfit;
        this.returnType = returnType;
        this.entityType = entityType;
        this.isAsync = z;
    }

    @Override // com.oplus.aiunit.vision.yx6
    @Nullable
    public R a(@Nullable String configId, @NotNull c8c methodParams, @NotNull Object[] args) throws IOException {
        int i;
        Object obj;
        Intrinsics.checkParameterIsNotNull(methodParams, "methodParams");
        Intrinsics.checkParameterIsNotNull(args, "args");
        EntityQueryParams entityQueryParams = new EntityQueryParams(configId != null ? configId : methodParams.getModuleId(), null, null, null, null, CollectionsKt.listOf((Object[]) new Type[]{this.returnType, this.entityType, d()}), 30, null);
        v7e<Object>[] v7eVarArrB = methodParams.b();
        if (v7eVarArrB != null) {
            int i2 = 0;
            for (v7e<Object> v7eVar : v7eVarArrB) {
                if (v7eVar != null) {
                    if (args != null) {
                        i = i2 + 1;
                        obj = args[i2];
                    } else {
                        i = i2;
                        obj = null;
                    }
                    v7eVar.a(entityQueryParams, obj);
                    i2 = i;
                }
            }
        }
        entityQueryParams.d("config_code", entityQueryParams.getConfigCode());
        return (R) l5f.INSTANCE.a(this.ccfit, configId != null ? configId : methodParams.getModuleId(), this.isAsync).e(entityQueryParams, this);
    }

    @Override // com.oplus.aiunit.vision.vq9
    @Nullable
    public <ResultT, ReturnT> ReturnT b(@NotNull EntityQueryParams queryParams, @Nullable List<? extends ResultT> queryList) {
        Intrinsics.checkParameterIsNotNull(queryParams, "queryParams");
        return (ReturnT) vq9.INSTANCE.a().b(queryParams, queryList);
    }

    @NotNull
    public Type d() {
        if (!Intrinsics.areEqual(this.entityType, List.class)) {
            return this.entityType;
        }
        Type type = this.returnType;
        if (type == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        }
        Type typeB = iao.b(0, (ParameterizedType) type);
        if (this.isAsync) {
            if (typeB == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
            }
            typeB = iao.b(0, (ParameterizedType) typeB);
        }
        return iao.c(typeB);
    }
}
