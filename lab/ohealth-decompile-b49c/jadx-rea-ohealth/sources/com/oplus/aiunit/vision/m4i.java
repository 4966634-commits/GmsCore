package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.accessory.constant.Constants;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\t\b\u0000\u0018\u0000 \u0015*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003:\u0001\u000fB%\b\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ*\u0010\u000f\u001a\u0004\u0018\u00018\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0090\u0002¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/m4i;", "ResultT", "ReturnT", "Lcom/oplus/aiunit/vision/k4i;", "Lcom/oplus/aiunit/vision/yx6;", "adapter", "Lcom/oplus/aiunit/vision/c8c;", "methodParams", "<init>", "(Lcom/oplus/aiunit/vision/yx6;Lcom/oplus/aiunit/vision/c8c;)V", "", "configId", "", "", "args", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", "b", "Lcom/oplus/aiunit/vision/yx6;", "c", "Lcom/oplus/aiunit/vision/c8c;", "d", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class m4i<ResultT, ReturnT> extends k4i<ReturnT> {

    /* renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b, reason: from kotlin metadata */
    public final yx6<ResultT, ReturnT> adapter;

    /* renamed from: c, reason: from kotlin metadata */
    public final c8c methodParams;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\f\"\u0004\b\u0002\u0010\u0004\"\u0004\b\u0003\u0010\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0010\"\u0004\b\u0002\u0010\u0004\"\u0004\b\u0003\u0010\u00052\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/m4i$a;", "", "<init>", "()V", "ResultT", "ReturnT", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "ccfit", "Ljava/lang/reflect/Method;", HttpHeaders.METHOD, "Lcom/oplus/aiunit/vision/c8c;", Constants.EXTRA_PARAMS, "Lcom/oplus/aiunit/vision/m4i;", "b", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/reflect/Method;Lcom/oplus/aiunit/vision/c8c;)Lcom/oplus/aiunit/vision/m4i;", "cloudConfig", "Lcom/oplus/aiunit/vision/yx6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/reflect/Method;)Lcom/oplus/aiunit/vision/yx6;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.oplus.aiunit.vision.m4i$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        public final <ResultT, ReturnT> yx6<ResultT, ReturnT> a(CloudConfigCtrl cloudConfig, Method method) {
            try {
                Type genericReturnType = method.getGenericReturnType();
                Intrinsics.checkExpressionValueIsNotNull(genericReturnType, "method.genericReturnType");
                Annotation[] annotations = method.getAnnotations();
                Intrinsics.checkExpressionValueIsNotNull(annotations, "method.annotations");
                yx6<ResultT, ReturnT> yx6Var = (yx6<ResultT, ReturnT>) cloudConfig.A(genericReturnType, annotations);
                if (yx6Var != null) {
                    return yx6Var;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.heytap.nearx.cloudconfig.api.EntityAdapter<ResultT, ReturnT>");
            } catch (RuntimeException e) {
                Type genericReturnType2 = method.getGenericReturnType();
                Intrinsics.checkExpressionValueIsNotNull(genericReturnType2, "method.genericReturnType");
                throw iao.k(method, e, "Unable to just call adapter for %s", genericReturnType2);
            }
        }

        @NotNull
        public final <ResultT, ReturnT> m4i<ResultT, ReturnT> b(@NotNull CloudConfigCtrl ccfit, @NotNull Method method, @NotNull c8c params) {
            Intrinsics.checkParameterIsNotNull(ccfit, "ccfit");
            Intrinsics.checkParameterIsNotNull(method, "method");
            Intrinsics.checkParameterIsNotNull(params, "params");
            return new m4i<>(a(ccfit, method), params, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ m4i(yx6 yx6Var, c8c c8cVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(yx6Var, c8cVar);
    }

    @Override // com.oplus.aiunit.vision.k4i
    @Nullable
    public ReturnT a(@Nullable String configId, @NotNull Object[] args) {
        Intrinsics.checkParameterIsNotNull(args, "args");
        return this.adapter.a(configId, this.methodParams, args);
    }

    public m4i(yx6<ResultT, ReturnT> yx6Var, c8c c8cVar) {
        this.adapter = yx6Var;
        this.methodParams = c8cVar;
    }
}
