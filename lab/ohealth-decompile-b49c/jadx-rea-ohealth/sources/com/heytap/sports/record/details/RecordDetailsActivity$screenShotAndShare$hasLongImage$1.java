package com.heytap.sports.record.details;

import android.graphics.Bitmap;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.sports.record.details.cards.BaseRecordHeaderCard;
import com.oplus.aiunit.vision.nq9;
import com.oplus.aiunit.vision.sc5;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.RecordDetailsActivity$screenShotAndShare$hasLongImage$1", f = "RecordDetailsActivity.kt", i = {}, l = {668}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class RecordDetailsActivity$screenShotAndShare$hasLongImage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ RecordDetailsActivity this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements nq9.a {
        public final /* synthetic */ RecordDetailsActivity a;
        public final /* synthetic */ Continuation<Boolean> b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(RecordDetailsActivity recordDetailsActivity, Continuation<? super Boolean> continuation) {
            this.a = recordDetailsActivity;
            this.b = continuation;
        }

        @Override // com.oplus.aiunit.vision.nq9.a
        public final void a(Bitmap bitmap) {
            RecordDetailsActivity recordDetailsActivity = this.a;
            Intrinsics.checkNotNull(bitmap);
            Bitmap bitmapHa = recordDetailsActivity.Ha(bitmap);
            RecordDetailsActivity recordDetailsActivity2 = this.a;
            Continuation<Boolean> continuation = this.b;
            if (bitmapHa == null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m4889constructorimpl(Boolean.FALSE));
            } else {
                recordDetailsActivity2.ib("VIEW_SHOT_MGS_CHART_LIST", bitmapHa);
                Result.Companion companion2 = Result.INSTANCE;
                continuation.resumeWith(Result.m4889constructorimpl(Boolean.TRUE));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordDetailsActivity$screenShotAndShare$hasLongImage$1(RecordDetailsActivity recordDetailsActivity, Continuation<? super RecordDetailsActivity$screenShotAndShare$hasLongImage$1> continuation) {
        super(2, continuation);
        this.this$0 = recordDetailsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordDetailsActivity$screenShotAndShare$hasLongImage$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        RecyclerView recyclerViewL;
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
        RecordDetailsActivity recordDetailsActivity = this.this$0;
        this.L$0 = recordDetailsActivity;
        this.label = 1;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
        RecyclerCardController cardController = recordDetailsActivity.getCardController();
        if (cardController == null || (recyclerViewL = cardController.l()) == null) {
            Result.Companion companion = Result.INSTANCE;
            safeContinuation.resumeWith(Result.m4889constructorimpl(Boxing.boxBoolean(false)));
        } else {
            BaseRecordHeaderCard baseRecordHeaderCard = recordDetailsActivity.mHeaderCard;
            if (baseRecordHeaderCard != null) {
                baseRecordHeaderCard.B0();
            }
            new sc5().a(recyclerViewL, new a(recordDetailsActivity, safeContinuation));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((RecordDetailsActivity$screenShotAndShare$hasLongImage$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
