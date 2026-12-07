package com.heytap.health.videosdk;

import com.heytap.health.videosdk.IPaly;
import com.heytap.health.videosdk.PlayManager;
import com.heytap.health.videosdk.utils.LogHelper;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.heytap.health.videosdk.PlayManager$seekFlow$2$1$1", f = "PlayManager.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PlayManager$seekFlow$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableSharedFlow<PlayManager.SeekBean> $flow;
    int label;
    final /* synthetic */ PlayManager this$0;

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "seekBean", "Lcom/heytap/health/videosdk/PlayManager$SeekBean;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.videosdk.PlayManager$seekFlow$2$1$1$2", f = "PlayManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.videosdk.PlayManager$seekFlow$2$1$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<PlayManager.SeekBean, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PlayManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PlayManager playManager, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = playManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull PlayManager.SeekBean seekBean, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(seekBean, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PlayManager.SeekBean seekBean = (PlayManager.SeekBean) this.L$0;
            LogHelper logHelper = LogHelper.INSTANCE;
            logHelper.i(this.this$0.TAG, "flow seek start: " + seekBean + ",callStop:" + this.this$0.callStop + ",callCutting:" + this.this$0.callCutting);
            if (this.this$0.callStop || this.this$0.callCutting) {
                return Unit.INSTANCE;
            }
            this.this$0.getSeekDoneFlow().setValue(Boxing.boxBoolean(false));
            IPaly iPaly = this.this$0.mProxy;
            if (iPaly == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mProxy");
                iPaly = null;
            }
            IPaly.DefaultImpls.seekTo$default(iPaly, seekBean.getSeekTime(), null, 2, null);
            this.this$0.getSeekDoneFlow().setValue(Boxing.boxBoolean(true));
            logHelper.i(this.this$0.TAG, "flow seek end: " + seekBean);
            this.this$0.nextStep(seekBean.getNextStep());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayManager$seekFlow$2$1$1(MutableSharedFlow<PlayManager.SeekBean> mutableSharedFlow, PlayManager playManager, Continuation<? super PlayManager$seekFlow$2$1$1> continuation) {
        super(2, continuation);
        this.$flow = mutableSharedFlow;
        this.this$0 = playManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PlayManager$seekFlow$2$1$1(this.$flow, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowOnEach = FlowKt.onEach(FlowKt.distinctUntilChanged(this.$flow, new Function2<PlayManager.SeekBean, PlayManager.SeekBean, Boolean>() { // from class: com.heytap.health.videosdk.PlayManager$seekFlow$2$1$1.1
                @Override // kotlin.jvm.functions.Function2
                @NotNull
                public final Boolean invoke(@NotNull PlayManager.SeekBean old, @NotNull PlayManager.SeekBean seekBean) {
                    Intrinsics.checkNotNullParameter(old, "old");
                    Intrinsics.checkNotNullParameter(seekBean, "new");
                    return Boolean.valueOf((old.getSeekTime() == 0 && seekBean.getSeekTime() == 0) ? false : Intrinsics.areEqual(old, seekBean));
                }
            }), new AnonymousClass2(this.this$0, null));
            this.label = 1;
            if (FlowKt.collect(flowOnEach, this) == coroutine_suspended) {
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
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PlayManager$seekFlow$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
