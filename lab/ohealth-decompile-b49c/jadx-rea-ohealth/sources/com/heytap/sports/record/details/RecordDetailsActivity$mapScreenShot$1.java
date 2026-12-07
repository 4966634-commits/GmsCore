package com.heytap.sports.record.details;

import androidx.appcompat.app.AlertDialog;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.sports.record.details.cards.BaseRecordHeaderCard;
import com.heytap.sports.record.details.cards.e0;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.n4a;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.RecordDetailsActivity$mapScreenShot$1", f = "RecordDetailsActivity.kt", i = {0, 0, 0, 0, 0, 0, 1, 2}, l = {611, 614, 615}, m = "invokeSuspend", n = {"dialog", "$this$forEach$iv", "element$iv", "card", "$i$f$forEach", "$i$a$-forEach-RecordDetailsActivity$mapScreenShot$1$1", "dialog", "dialog"}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$1", "L$0", "L$0"})
@SourceDebugExtension({"SMAP\nRecordDetailsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordDetailsActivity.kt\ncom/heytap/sports/record/details/RecordDetailsActivity$mapScreenShot$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1014:1\n1869#2,2:1015\n*S KotlinDebug\n*F\n+ 1 RecordDetailsActivity.kt\ncom/heytap/sports/record/details/RecordDetailsActivity$mapScreenShot$1\n*L\n609#1:1015,2\n*E\n"})
/* loaded from: classes7.dex */
public final class RecordDetailsActivity$mapScreenShot$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ RecordDetailsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordDetailsActivity$mapScreenShot$1(RecordDetailsActivity recordDetailsActivity, Continuation<? super RecordDetailsActivity$mapScreenShot$1> continuation) {
        super(2, continuation);
        this.this$0 = recordDetailsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordDetailsActivity$mapScreenShot$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c7 A[PHI: r14
  0x00c7: PHI (r14v10 androidx.appcompat.app.AlertDialog) = (r14v3 androidx.appcompat.app.AlertDialog), (r14v11 androidx.appcompat.app.AlertDialog) binds: [B:32:0x00c4, B:10:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00dd  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        AlertDialog alertDialogA;
        List<com.heytap.health.base.view.recyclercard.a> listK;
        Iterator it;
        AlertDialog alertDialog;
        Iterable iterable;
        int i;
        BaseRecordHeaderCard baseRecordHeaderCard;
        RecordDetailsActivity recordDetailsActivity;
        AlertDialog alertDialog2;
        BaseRecordHeaderCard baseRecordHeaderCard2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            alertDialogA = n4a.a.a(this.this$0);
            ed0.INSTANCE.c(alertDialogA);
            RecyclerCardController cardController = this.this$0.getCardController();
            if (cardController != null && (listK = cardController.k()) != null) {
                List<com.heytap.health.base.view.recyclercard.a> list = listK;
                it = list.iterator();
                alertDialog = alertDialogA;
                iterable = list;
                i = 0;
            }
            baseRecordHeaderCard = this.this$0.mHeaderCard;
            if (baseRecordHeaderCard != null) {
                baseRecordHeaderCard.x0();
            }
            this.L$0 = alertDialogA;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.label = 2;
            if (DelayKt.delay(200L, this) != coroutine_suspended) {
                recordDetailsActivity = this.this$0;
                this.L$0 = alertDialogA;
                this.label = 3;
                if (recordDetailsActivity.eb(this) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                alertDialog2 = (AlertDialog) this.L$0;
                ResultKt.throwOnFailure(obj);
                baseRecordHeaderCard2 = this.this$0.mHeaderCard;
                if (baseRecordHeaderCard2 != null) {
                    baseRecordHeaderCard2.w0();
                }
                alertDialog2.dismiss();
                return Unit.INSTANCE;
            }
            AlertDialog alertDialog3 = (AlertDialog) this.L$0;
            ResultKt.throwOnFailure(obj);
            alertDialogA = alertDialog3;
            recordDetailsActivity = this.this$0;
            this.L$0 = alertDialogA;
            this.label = 3;
            if (recordDetailsActivity.eb(this) != coroutine_suspended) {
                alertDialog2 = alertDialogA;
                baseRecordHeaderCard2 = this.this$0.mHeaderCard;
                if (baseRecordHeaderCard2 != null) {
                }
                alertDialog2.dismiss();
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        i = this.I$0;
        it = (Iterator) this.L$2;
        iterable = (Iterable) this.L$1;
        alertDialog = (AlertDialog) this.L$0;
        ResultKt.throwOnFailure(obj);
        while (it.hasNext()) {
            Object next = it.next();
            com.heytap.health.base.view.recyclercard.a aVar = (com.heytap.health.base.view.recyclercard.a) next;
            e0 e0Var = aVar instanceof e0 ? (e0) aVar : null;
            if (e0Var != null) {
                this.L$0 = alertDialog;
                this.L$1 = SpillingKt.nullOutSpilledVariable(iterable);
                this.L$2 = it;
                this.L$3 = SpillingKt.nullOutSpilledVariable(next);
                this.L$4 = SpillingKt.nullOutSpilledVariable(aVar);
                this.I$0 = i;
                this.I$1 = 0;
                this.label = 1;
                if (e0Var.o(this) == coroutine_suspended) {
                    break;
                }
            }
        }
        alertDialogA = alertDialog;
        baseRecordHeaderCard = this.this$0.mHeaderCard;
        if (baseRecordHeaderCard != null) {
        }
        this.L$0 = alertDialogA;
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = null;
        this.L$4 = null;
        this.label = 2;
        if (DelayKt.delay(200L, this) != coroutine_suspended) {
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecordDetailsActivity$mapScreenShot$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
