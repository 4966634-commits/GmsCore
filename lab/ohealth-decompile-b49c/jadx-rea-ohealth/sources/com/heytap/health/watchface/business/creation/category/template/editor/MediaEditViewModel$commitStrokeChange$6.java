package com.heytap.health.watchface.business.creation.category.template.editor;

import com.heytap.health.watchface.business.creation.category.template.editor.a;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.LoadingDialogState;
import com.oplus.aiunit.vision.StrokeApplyPlan;
import com.oplus.aiunit.vision.q83;
import com.oplus.aiunit.vision.vnb;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$commitStrokeChange$6", f = "MediaEditViewModel.kt", i = {1}, l = {967, 991}, m = "invokeSuspend", n = {"result"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nMediaEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel$commitStrokeChange$6\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1218:1\n1#2:1219\n*E\n"})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$commitStrokeChange$6 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateImageItem $item;
    final /* synthetic */ StrokeParams $nextParams;
    final /* synthetic */ StrokeApplyPlan $plan;
    final /* synthetic */ q83 $prep;
    final /* synthetic */ StrokeParams $previousParams;
    final /* synthetic */ vnb $strategy;
    Object L$0;
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$commitStrokeChange$6(q83 q83Var, MediaEditViewModel mediaEditViewModel, TemplateImageItem templateImageItem, StrokeParams strokeParams, StrokeApplyPlan strokeApplyPlan, StrokeParams strokeParams2, vnb vnbVar, Continuation<? super MediaEditViewModel$commitStrokeChange$6> continuation) {
        super(1, continuation);
        this.$prep = q83Var;
        this.this$0 = mediaEditViewModel;
        this.$item = templateImageItem;
        this.$previousParams = strokeParams;
        this.$plan = strokeApplyPlan;
        this.$nextParams = strokeParams2;
        this.$strategy = vnbVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(MediaEditViewModel mediaEditViewModel, q83 q83Var, int i) {
        mediaEditViewModel._loadingLv.postValue(new LoadingDialogState(true, ((q83.a) q83Var).getLoadingMessageRes(), Integer.valueOf(i)));
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MediaEditViewModel$commitStrokeChange$6(this.$prep, this.this$0, this.$item, this.$previousParams, this.$plan, this.$nextParams, this.$strategy, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x008b, code lost:
    
        if (r4.W(r1, r6, r7, r8, r10) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function2<Function1<? super Integer, Unit>, Continuation<? super q83.Cached>, Object> function2C = ((q83.a) this.$prep).c();
            final MediaEditViewModel mediaEditViewModel = this.this$0;
            final q83 q83Var = this.$prep;
            Function1<? super Integer, Unit> function1 = new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MediaEditViewModel$commitStrokeChange$6.invokeSuspend$lambda$0(mediaEditViewModel, q83Var, ((Integer) obj2).intValue());
                }
            };
            this.label = 1;
            obj = function2C.invoke(function1, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        q83.Cached cached = (q83.Cached) obj;
        if (!cached.getSupported()) {
            this.this$0.f1(this.$item, this.$previousParams);
            Integer notSupportedToastRes = cached.getNotSupportedToastRes();
            if (notSupportedToastRes != null) {
                this.this$0.l0(new a.ShowToast(notSupportedToastRes.intValue()));
            }
            return Unit.INSTANCE;
        }
        this.this$0._templateItem.setValue(cached.getTemplateItem());
        this.this$0._loadingLv.postValue(new LoadingDialogState(true, this.$plan.getLoadingMessageRes(), null, 4, null));
        MediaEditViewModel mediaEditViewModel2 = this.this$0;
        TemplateImageItem templateItem = cached.getTemplateItem();
        if (templateItem == null) {
            templateItem = this.$item;
        }
        StrokeParams strokeParams = this.$previousParams;
        StrokeParams strokeParams2 = this.$nextParams;
        vnb vnbVar = this.$strategy;
        this.L$0 = SpillingKt.nullOutSpilledVariable(cached);
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((MediaEditViewModel$commitStrokeChange$6) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
