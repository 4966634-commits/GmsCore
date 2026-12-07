package com.heytap.health.base.utils;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.utils.AsyncResultCoroutine;
import com.oplus.aiunit.vision.ebo;
import com.oplus.aiunit.vision.lsh;
import com.oplus.aiunit.vision.z2h;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BG\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00124\u0010\u000b\u001a0\b\u0001\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010RB\u0010\u000b\u001a0\b\u0001\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R'\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/base/utils/AsyncResultCoroutine;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/ebo;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function2;", "Lkotlin/Function1;", "Lkotlin/Result;", "", "Lkotlin/coroutines/Continuation;", "", "block", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineScope;", "b", "Lkotlin/jvm/functions/Function2;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/oplus/aiunit/vision/z2h;", "c", "Lkotlin/Lazy;", "f", "()Landroidx/lifecycle/MutableLiveData;", "liveData", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncResult.kt\ncom/heytap/health/base/utils/AsyncResultCoroutine\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,148:1\n314#2,11:149\n*S KotlinDebug\n*F\n+ 1 AsyncResult.kt\ncom/heytap/health/base/utils/AsyncResultCoroutine\n*L\n112#1:149,11\n*E\n"})
/* loaded from: classes8.dex */
public final class AsyncResultCoroutine<T> implements ebo<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<Function1<? super Result<? extends T>, Unit>, Continuation<? super Unit>, Object> block;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy liveData;

    /* JADX WARN: Multi-variable type inference failed */
    public AsyncResultCoroutine(@NotNull CoroutineScope scope, @NotNull Function2<? super Function1<? super Result<? extends T>, Unit>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(block, "block");
        this.scope = scope;
        this.block = block;
        this.liveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rp0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AsyncResultCoroutine.g();
            }
        });
    }

    public static final MutableLiveData g() {
        return new MutableLiveData();
    }

    @Override // com.oplus.aiunit.vision.ebo
    @Nullable
    public Object a(@NotNull Continuation<? super T> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AsyncResultCoroutine$toCoroutine$2$1(this, cancellableContinuationImpl, null), 3, null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final MutableLiveData<z2h<T>> f() {
        return (MutableLiveData) this.liveData.getValue();
    }

    public /* synthetic */ AsyncResultCoroutine(CoroutineScope coroutineScope, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? lsh.j : coroutineScope, function2);
    }
}
