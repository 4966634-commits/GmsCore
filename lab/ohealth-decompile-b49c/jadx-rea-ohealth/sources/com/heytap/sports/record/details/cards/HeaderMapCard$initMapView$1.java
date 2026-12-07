package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.heytap.databaseengine.model.RunExtra;
import com.oplus.aiunit.vision.SportHeadCardMainDataState;
import com.oplus.aiunit.vision.kln;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.zs9;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.HeaderMapCard$initMapView$1", f = "HeaderMapCard.kt", i = {}, l = {305}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class HeaderMapCard$initMapView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ ViewGroup $mapLayout;
    int label;
    final /* synthetic */ HeaderMapCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderMapCard$initMapView$1(HeaderMapCard headerMapCard, ViewGroup viewGroup, Context context, Continuation<? super HeaderMapCard$initMapView$1> continuation) {
        super(2, continuation);
        this.this$0 = headerMapCard;
        this.$mapLayout = viewGroup;
        this.$context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(HeaderMapCard headerMapCard) {
        headerMapCard.s2(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(HeaderMapCard headerMapCard, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScopeT = headerMapCard.t();
        if (lifecycleCoroutineScopeT != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScopeT, null, null, new HeaderMapCard$initMapView$1$2$1(headerMapCard, null), 3, null);
        }
        pqc.a().a("moduleid", 6).b();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HeaderMapCard$initMapView$1(this.this$0, this.$mapLayout, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RunExtra runExtra;
        Integer fatMode;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            View view = this.this$0.ivMapTransparentBg;
            if (view != null) {
                view.setVisibility(0);
            }
            this.this$0.X().setValue(SportHeadCardMainDataState.b(this.this$0.X().getValue(), null, false, false, null, null, 0, null, false, null, null, null, null, null, false, null, null, kln.INSTANCE.f(this.this$0.getMSportMode()) && ((runExtra = this.this$0.getRunExtra()) == null || (fatMode = runExtra.getFatMode()) == null || fatMode.intValue() != 1), false, 0, 0, 0, 0, null, 0L, null, 33488895, null));
            ViewGroup viewGroup = this.$mapLayout;
            if (viewGroup != null) {
                viewGroup.addView(this.this$0.mMapHelper.f(this.$context));
            }
            this.this$0.mMapHelper.l();
            zs9 zs9Var = this.this$0.mMapHelper;
            final HeaderMapCard headerMapCard = this.this$0;
            zs9Var.i(new Function0() { // from class: com.heytap.sports.record.details.cards.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HeaderMapCard$initMapView$1.invokeSuspend$lambda$0(headerMapCard);
                }
            });
            ImageButton imageButton = this.this$0.mBtnBackOrigin;
            if (imageButton != null) {
                final HeaderMapCard headerMapCard2 = this.this$0;
                imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.heytap.sports.record.details.cards.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HeaderMapCard$initMapView$1.invokeSuspend$lambda$1(headerMapCard2, view2);
                    }
                });
            }
            ImageButton imageButton2 = this.this$0.mBtnBackOrigin;
            if (imageButton2 != null) {
                imageButton2.setVisibility(0);
            }
            this.this$0.Z1();
            HeaderMapCard headerMapCard3 = this.this$0;
            this.label = 1;
            if (headerMapCard3.W1(this) == coroutine_suspended) {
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
        return ((HeaderMapCard$initMapView$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
