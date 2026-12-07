package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B-\u0012$\u0010\u0006\u001a \u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\u00020\u00052\u001a\u0010\u000f\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u001b\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R2\u0010\u0006\u001a \u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R'\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/pp0;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/ebo;", "Lkotlin/Function1;", "Lkotlin/Result;", "", "block", "<init>", "(Lkotlin/jvm/functions/Function1;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/LiveData;", "Lcom/oplus/aiunit/vision/z2h;", CmcdData.STREAM_TYPE_LIVE, "()Landroidx/lifecycle/LiveData;", "callback", "j", "Lcom/oplus/aiunit/vision/ocd;", "n", "()Lcom/oplus/aiunit/vision/ocd;", "Lkotlin/jvm/functions/Function1;", "Landroidx/lifecycle/MutableLiveData;", "b", "Lkotlin/Lazy;", CmcdData.STREAMING_FORMAT_HLS, "()Landroidx/lifecycle/MutableLiveData;", "mLiveData", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncResult.kt\ncom/heytap/health/base/utils/AsyncResult\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,148:1\n314#2,11:149\n*S KotlinDebug\n*F\n+ 1 AsyncResult.kt\ncom/heytap/health/base/utils/AsyncResult\n*L\n68#1:149,11\n*E\n"})
/* loaded from: classes8.dex */
public final class pp0<T> implements ebo<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<Function1<? super Result<? extends T>, Unit>, Unit> block;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy mLiveData;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<Result<? extends T>, Unit> {
        public final /* synthetic */ CancellableContinuation<T> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CancellableContinuation<? super T> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        public final void a(Object obj) {
            this.i.resumeWith(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            a(((Result) obj).getValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public pp0(@NotNull Function1<? super Function1<? super Result<? extends T>, Unit>, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.block = block;
        this.mLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mp0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return pp0.i();
            }
        });
    }

    public static final MutableLiveData i() {
        return new MutableLiveData();
    }

    public static final Unit k(Function1 function1, Result result) {
        if (function1 != null) {
            function1.invoke(new z2h(result.getValue()));
        }
        return Unit.INSTANCE;
    }

    public static final Unit m(pp0 pp0Var, Result result) {
        pp0Var.h().postValue(new z2h<>(result.getValue()));
        return Unit.INSTANCE;
    }

    public static final void o(pp0 pp0Var, final add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        pp0Var.block.invoke(new Function1() { // from class: com.oplus.aiunit.vision.np0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return pp0.p(emitter, (Result) obj);
            }
        });
    }

    public static final Unit p(add addVar, Result result) {
        addVar.onNext(new z2h(result.getValue()));
        addVar.onComplete();
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.ebo
    @Nullable
    public Object a(@NotNull Continuation<? super T> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        this.block.invoke(new a(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final MutableLiveData<z2h<T>> h() {
        return (MutableLiveData) this.mLiveData.getValue();
    }

    public void j(@Nullable final Function1<? super z2h<T>, Unit> callback) {
        this.block.invoke(new Function1() { // from class: com.oplus.aiunit.vision.kp0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return pp0.k(callback, (Result) obj);
            }
        });
    }

    @NotNull
    public LiveData<z2h<T>> l() {
        this.block.invoke(new Function1() { // from class: com.oplus.aiunit.vision.op0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return pp0.m(this.i, (Result) obj);
            }
        });
        return h();
    }

    @NotNull
    public ocd<z2h<T>> n() {
        ocd<z2h<T>> ocdVarQ = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.lp0
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                pp0.o(this.a, addVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(ocdVarQ, "create(...)");
        return ocdVarQ;
    }
}
