package com.heytap.sports.record.details.cards;

import android.text.TextUtils;
import android.view.View;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportMetaData;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.nk8;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.SkiDetailCard$renderView$1$1$1", f = "SkiDetailCard.kt", i = {0}, l = {83}, m = "invokeSuspend", n = {"metaData"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class SkiDetailCard$renderView$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $cardView;
    final /* synthetic */ OneTimeSport $oneTimeSport;
    Object L$0;
    int label;
    final /* synthetic */ SkiDetailCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkiDetailCard$renderView$1$1$1(OneTimeSport oneTimeSport, View view, SkiDetailCard skiDetailCard, Continuation<? super SkiDetailCard$renderView$1$1$1> continuation) {
        super(2, continuation);
        this.$oneTimeSport = oneTimeSport;
        this.$cardView = view;
        this.this$0 = skiDetailCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SkiDetailCard$renderView$1$1$1(this.$oneTimeSport, this.$cardView, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OneTimeSport oneTimeSport = this.$oneTimeSport;
            SportMetaData sportMetaData = (SportMetaData) nk8.a(oneTimeSport != null ? oneTimeSport.getMetaData() : null, SportMetaData.class);
            OneTimeSport oneTimeSport2 = this.$oneTimeSport;
            if (oneTimeSport2 == null || oneTimeSport2.getSportMode() != 705 || sportMetaData == null || TextUtils.isEmpty(sportMetaData.getRunExtra())) {
                View view = this.$cardView;
                if (view != null) {
                    view.setVisibility(8);
                }
                return Unit.INSTANCE;
            }
            CoroutineContext coroutineContextB = fw8.a.b("SkiDetailUI");
            SkiDetailCard$renderView$1$1$1$list$1 skiDetailCard$renderView$1$1$1$list$1 = new SkiDetailCard$renderView$1$1$1$list$1(this.this$0, sportMetaData, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(sportMetaData);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineContextB, skiDetailCard$renderView$1$1$1$list$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List list = (List) obj;
        if (!list.isEmpty()) {
            this.this$0.listData.setValue(list);
            return Unit.INSTANCE;
        }
        View view2 = this.$cardView;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SkiDetailCard$renderView$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
