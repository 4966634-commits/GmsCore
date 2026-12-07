package com.heytap.sporthealth.blib.helper;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a \u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007\"\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"", "", "b", "(Ljava/lang/Object;)Ljava/lang/String;", "D", "Landroidx/lifecycle/LiveData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroidx/lifecycle/LiveData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/ViewModelStoreOwner;", "Landroidx/lifecycle/ViewModelStoreOwner;", "getAppVmStore", "()Landroidx/lifecycle/ViewModelStoreOwner;", "appVmStore", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExpand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Expand.kt\ncom/heytap/sporthealth/blib/helper/ExpandKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,107:1\n351#2,11:108\n*S KotlinDebug\n*F\n+ 1 Expand.kt\ncom/heytap/sporthealth/blib/helper/ExpandKt\n*L\n96#1:108,11\n*E\n"})
/* loaded from: classes10.dex */
public final class ExpandKt {

    @NotNull
    public static final ViewModelStoreOwner a = new ViewModelStoreOwner() { // from class: com.heytap.sporthealth.blib.helper.ExpandKt$appVmStore$1
        @Override // androidx.lifecycle.ViewModelStoreOwner
        /* renamed from: getViewModelStore */
        public ViewModelStore getStore() {
            return new ViewModelStore();
        }
    };

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function1<Throwable, Unit> {
        public final /* synthetic */ LiveData<D> i;
        public final /* synthetic */ ExpandKt$toCoroutine$2$observer$1 j;

        public a(LiveData<D> liveData, ExpandKt$toCoroutine$2$observer$1 expandKt$toCoroutine$2$observer$1) {
            this.i = liveData;
            this.j = expandKt$toCoroutine$2$observer$1;
        }

        public final void a(Throwable th) {
            this.i.removeObserver(this.j);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public static final <D> Object a(@NotNull final LiveData<D> liveData, @NotNull Continuation<? super D> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Observer<D> observer = new Observer<D>() { // from class: com.heytap.sporthealth.blib.helper.ExpandKt$toCoroutine$2$observer$1
            @Override // androidx.lifecycle.Observer
            public void onChanged(D value) {
                cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(value));
                liveData.removeObserver(this);
            }
        };
        liveData.observeForever(observer);
        cancellableContinuationImpl.invokeOnCancellation(new a(liveData, observer));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @NotNull
    public static final String b(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        String json = new Gson().toJson(obj);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
