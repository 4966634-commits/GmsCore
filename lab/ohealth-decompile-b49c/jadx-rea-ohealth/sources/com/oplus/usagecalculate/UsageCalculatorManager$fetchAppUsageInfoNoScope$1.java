package com.oplus.usagecalculate;

import com.oplus.aiunit.vision.i45;
import com.oplus.aiunit.vision.t4o;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a(\u0012\u0004\u0012\u00020\u0002\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0001\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "", "Lcom/oplus/aiunit/vision/i45;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/Map;"}, k = 3, mv = {1, 6, 0})
@DebugMetadata(c = "com.oplus.usagecalculate.UsageCalculatorManager$fetchAppUsageInfoNoScope$1", f = "UsageCalculatorManager.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes12.dex */
final class UsageCalculatorManager$fetchAppUsageInfoNoScope$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends Map<String, ? extends Map<String, ? extends i45>>>>, Object> {
    final /* synthetic */ long $beginTime;
    final /* synthetic */ long $endTime;
    final /* synthetic */ boolean $mode;
    int label;
    final /* synthetic */ t4o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UsageCalculatorManager$fetchAppUsageInfoNoScope$1(t4o t4oVar, long j, long j2, boolean z, Continuation<? super UsageCalculatorManager$fetchAppUsageInfoNoScope$1> continuation) {
        super(2, continuation);
        this.this$0 = t4oVar;
        this.$beginTime = j;
        this.$endTime = j2;
        this.$mode = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new UsageCalculatorManager$fetchAppUsageInfoNoScope$1(this.this$0, this.$beginTime, this.$endTime, this.$mode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends Map<String, ? extends Map<String, ? extends i45>>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Map<String, ? extends Map<String, ? extends Map<String, i45>>>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        t4o t4oVar = this.this$0;
        long j = this.$beginTime;
        long j2 = this.$endTime;
        boolean z = this.$mode;
        this.label = 1;
        Object objD = t4oVar.d(j, j2, z, this);
        return objD == coroutine_suspended ? coroutine_suspended : objD;
    }

    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Map<String, ? extends Map<String, ? extends Map<String, i45>>>> continuation) {
        return ((UsageCalculatorManager$fetchAppUsageInfoNoScope$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
