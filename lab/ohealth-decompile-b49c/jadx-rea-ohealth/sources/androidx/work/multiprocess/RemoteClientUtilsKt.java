package androidx.work.multiprocess;

import androidx.arch.core.util.Function;
import androidx.concurrent.futures.ListenableFutureKt;
import androidx.concurrent.futures.SuspendToFutureAdapter;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.dwa;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"I", UserInfo.SEX_OTHER, "Lcom/oplus/aiunit/vision/dwa;", "Landroidx/arch/core/util/Function;", "transformation", "Ljava/util/concurrent/Executor;", "executor", "map", "(Lcom/oplus/aiunit/vision/dwa;Landroidx/arch/core/util/Function;Ljava/util/concurrent/Executor;)Lcom/oplus/aiunit/vision/dwa;", "work-multiprocess_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class RemoteClientUtilsKt {

    /* JADX INFO: Add missing generic type declarations: [O] */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", UserInfo.SEX_OTHER, "I", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.work.multiprocess.RemoteClientUtilsKt$map$1", f = "RemoteClientUtils.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.work.multiprocess.RemoteClientUtilsKt$map$1, reason: invalid class name */
    public static final class AnonymousClass1<O> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super O>, Object> {
        final /* synthetic */ dwa<I> $this_map;
        final /* synthetic */ Function<I, O> $transformation;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function<I, O> function, dwa<I> dwaVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$transformation = function;
            this.$this_map = dwaVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$transformation, this.$this_map, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Function function;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function function2 = this.$transformation;
                dwa<I> dwaVar = this.$this_map;
                this.L$0 = function2;
                this.label = 1;
                Object objAwait = ListenableFutureKt.await(dwaVar, this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objAwait;
                function = function2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function = (Function) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return function.apply(obj);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super O> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final <I, O> dwa<O> map(@NotNull dwa<I> dwaVar, @NotNull Function<I, O> transformation, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(dwaVar, "<this>");
        Intrinsics.checkNotNullParameter(transformation, "transformation");
        Intrinsics.checkNotNullParameter(executor, "executor");
        return SuspendToFutureAdapter.INSTANCE.launchFuture(ExecutorsKt.from(executor), false, new AnonymousClass1(transformation, dwaVar, null));
    }
}
