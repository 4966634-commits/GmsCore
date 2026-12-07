package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.heytap.health.homev4.cards.timeline.ContinuousStepConfig;
import com.heytap.health.homev4.cards.timeline.SedentaryConfig;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000bR#\u0010\u0015\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0019\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/ejm;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/homev4/cards/timeline/ContinuousStepConfig;", "c", "()Lcom/heytap/health/homev4/cards/timeline/ContinuousStepConfig;", "Lcom/heytap/health/homev4/cards/timeline/SedentaryConfig;", "d", "()Lcom/heytap/health/homev4/cards/timeline/SedentaryConfig;", "e", "f", "g", "Lcom/oplus/aiunit/vision/hnh;", "kotlin.jvm.PlatformType", "b", "Lkotlin/Lazy;", "getSpInstance", "()Lcom/oplus/aiunit/vision/hnh;", "spInstance", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "gson", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTLConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TLConfig.kt\ncom/heytap/health/homev4/cards/timeline/TLConfig\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,177:1\n46#2,4:178\n*S KotlinDebug\n*F\n+ 1 TLConfig.kt\ncom/heytap/health/homev4/cards/timeline/TLConfig\n*L\n29#1:178,4\n*E\n"})
/* loaded from: classes10.dex */
public final class ejm {

    @NotNull
    public static final ejm a = new ejm();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy spInstance = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cjm
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ejm.j();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy gson = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.djm
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ejm.h();
        }
    });

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineExceptionHandler exceptionHandler = new a(CoroutineExceptionHandler.INSTANCE);
    public static final int e = 8;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 TLConfig.kt\ncom/heytap/health/homev4/cards/timeline/TLConfig\n*L\n1#1,48:1\n30#2,3:49\n*E\n"})
    public static final class a extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public a(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("TLConfig", "exception:" + exception.getMessage());
            f2b.c("TLConfig", "exception:" + ExceptionsKt.stackTraceToString(exception));
        }
    }

    public static final Gson h() {
        return new Gson();
    }

    public static final hnh j() {
        return hnh.m("tl_config_sp");
    }

    @NotNull
    public final ContinuousStepConfig c() {
        return e();
    }

    @NotNull
    public final SedentaryConfig d() {
        return ml0.s() ? f() : g();
    }

    public final ContinuousStepConfig e() {
        return new ContinuousStepConfig(30, 300, 3, 5);
    }

    public final SedentaryConfig f() {
        return new SedentaryConfig(60, 5, 1);
    }

    public final SedentaryConfig g() {
        return new SedentaryConfig(10, 5, 1);
    }

    public final void i() {
    }
}
