package com.heytap.sports.track;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.StyleData;
import com.oplus.aiunit.vision.de7;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\r\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/sports/track/Repository;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lcom/oplus/aiunit/vision/de7;", "source", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/oplus/aiunit/vision/de7;)V", "Lcom/oplus/aiunit/vision/isl;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/de7;", "()Lcom/oplus/aiunit/vision/de7;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class Repository {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final de7 source;

    public Repository(@NotNull CoroutineScope scope, @NotNull de7 source) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(source, "source");
        this.scope = scope;
        this.source = source;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final de7 getSource() {
        return this.source;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull Continuation<? super StyleData> continuation) {
        Repository$styleData$1 repository$styleData$1;
        Deferred deferredAsync$default;
        Deferred deferredAsync$default2;
        List list;
        if (continuation instanceof Repository$styleData$1) {
            repository$styleData$1 = (Repository$styleData$1) continuation;
            int i = repository$styleData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                repository$styleData$1.label = i - Integer.MIN_VALUE;
            } else {
                repository$styleData$1 = new Repository$styleData$1(this, continuation);
            }
        }
        Object objAwait = repository$styleData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = repository$styleData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(this.scope, Dispatchers.getIO(), null, new Repository$styleData$mapStyles$1(this, null), 2, null);
            deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(this.scope, Dispatchers.getIO(), null, new Repository$styleData$trackStyles$1(null), 2, null);
            repository$styleData$1.L$0 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
            repository$styleData$1.L$1 = deferredAsync$default2;
            repository$styleData$1.label = 1;
            objAwait = deferredAsync$default.await(repository$styleData$1);
            if (objAwait != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) repository$styleData$1.L$2;
            ResultKt.throwOnFailure(objAwait);
            return new StyleData(list, (List) objAwait);
        }
        deferredAsync$default2 = (Deferred) repository$styleData$1.L$1;
        deferredAsync$default = (Deferred) repository$styleData$1.L$0;
        ResultKt.throwOnFailure(objAwait);
        List list2 = (List) objAwait;
        repository$styleData$1.L$0 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
        repository$styleData$1.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
        repository$styleData$1.L$2 = list2;
        repository$styleData$1.label = 2;
        Object objAwait2 = deferredAsync$default2.await(repository$styleData$1);
        if (objAwait2 != coroutine_suspended) {
            objAwait = objAwait2;
            list = list2;
            return new StyleData(list, (List) objAwait);
        }
        return coroutine_suspended;
    }

    public /* synthetic */ Repository(CoroutineScope coroutineScope, de7 de7Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, (i & 2) != 0 ? new de7() : de7Var);
    }
}
