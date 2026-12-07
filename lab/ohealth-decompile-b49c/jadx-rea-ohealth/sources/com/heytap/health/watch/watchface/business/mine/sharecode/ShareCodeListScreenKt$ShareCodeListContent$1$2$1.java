package com.heytap.health.watch.watchface.business.mine.sharecode;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListLayoutInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.SnapshotStateKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.mine.sharecode.ShareCodeListScreenKt$ShareCodeListContent$1$2$1", f = "ShareCodeListScreen.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ShareCodeListScreenKt$ShareCodeListContent$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $hasMore;
    final /* synthetic */ boolean $isLoadingMore;
    final /* synthetic */ boolean $isRefreshing;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ Function0<Unit> $onLoadMore;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements FlowCollector {
        public final /* synthetic */ boolean i;
        public final /* synthetic */ boolean j;
        public final /* synthetic */ boolean k;
        public final /* synthetic */ Function0<Unit> l;

        public a(boolean z, boolean z2, boolean z3, Function0<Unit> function0) {
            this.i = z;
            this.j = z2;
            this.k = z3;
            this.l = function0;
        }

        public final Object a(boolean z, Continuation<? super Unit> continuation) {
            if (z && this.i && !this.j && !this.k) {
                this.l.invoke();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Boolean) obj).booleanValue(), continuation);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCodeListScreenKt$ShareCodeListContent$1$2$1(LazyListState lazyListState, boolean z, boolean z2, boolean z3, Function0<Unit> function0, Continuation<? super ShareCodeListScreenKt$ShareCodeListContent$1$2$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$hasMore = z;
        this.$isLoadingMore = z2;
        this.$isRefreshing = z3;
        this.$onLoadMore = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(LazyListState lazyListState) {
        LazyListLayoutInfo layoutInfo = lazyListState.getLayoutInfo();
        int totalItemsCount = layoutInfo.getTotalItemsCount();
        if (totalItemsCount == 0) {
            return false;
        }
        LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) CollectionsKt.lastOrNull((List) layoutInfo.getVisibleItemsInfo());
        return (lazyListItemInfo != null ? lazyListItemInfo.getIndex() : 0) >= totalItemsCount + (-3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareCodeListScreenKt$ShareCodeListContent$1$2$1(this.$listState, this.$hasMore, this.$isLoadingMore, this.$isRefreshing, this.$onLoadMore, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final LazyListState lazyListState = this.$listState;
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.heytap.health.watch.watchface.business.mine.sharecode.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(ShareCodeListScreenKt$ShareCodeListContent$1$2$1.invokeSuspend$lambda$0(lazyListState));
                }
            });
            a aVar = new a(this.$hasMore, this.$isLoadingMore, this.$isRefreshing, this.$onLoadMore);
            this.label = 1;
            if (flowSnapshotFlow.collect(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ShareCodeListScreenKt$ShareCodeListContent$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
