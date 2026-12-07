package com.heytap.sports.record.details.cards;

import android.view.View;
import android.widget.TextView;
import com.heytap.sports.R$id;
import com.heytap.sports.R$string;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.BaseRecordHeaderCard$initGpsButton$1", f = "BaseRecordHeaderCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class BaseRecordHeaderCard$initGpsButton$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $this_initGpsButton;
    int label;
    final /* synthetic */ BaseRecordHeaderCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRecordHeaderCard$initGpsButton$1(View view, BaseRecordHeaderCard baseRecordHeaderCard, Continuation<? super BaseRecordHeaderCard$initGpsButton$1> continuation) {
        super(2, continuation);
        this.$this_initGpsButton = view;
        this.this$0 = baseRecordHeaderCard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1$lambda$0(View view) {
        BaseRecordHeaderCard.INSTANCE.a();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseRecordHeaderCard$initGpsButton$1(this.$this_initGpsButton, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        View viewFindViewById = this.$this_initGpsButton.findViewById(R$id.gps_tips_button_layout);
        if (viewFindViewById != null) {
            BaseRecordHeaderCard baseRecordHeaderCard = this.this$0;
            baseRecordHeaderCard.gpsTipsButton = viewFindViewById;
            TextView textView = (TextView) viewFindViewById.findViewById(R$id.sports_record_tips_bt);
            if (baseRecordHeaderCard.getMSportMode() == 809) {
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.heytap.sports.record.details.cards.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BaseRecordHeaderCard$initGpsButton$1.invokeSuspend$lambda$1$lambda$0(view);
                    }
                });
                if (textView != null) {
                    textView.setText(R$string.sports_open_water_swim_gps_tips_bt);
                }
                if (baseRecordHeaderCard.m0()) {
                    viewFindViewById.setVisibility(0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseRecordHeaderCard$initGpsButton$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
