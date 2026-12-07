package com.heytap.health.watchface.business.creation.category.template.editor;

import com.heytap.health.watchface.business.creation.category.template.editor.a;
import com.oplus.aiunit.vision.LoadingDialogState;
import com.oplus.aiunit.vision.MediaEditUiState;
import com.oplus.aiunit.vision.q83;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.MutableStateFlow;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.MediaEditViewModel$onDofClicked$4", f = "MediaEditViewModel.kt", i = {1}, l = {473, 489}, m = "invokeSuspend", n = {"result"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nMediaEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel$onDofClicked$4\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1218:1\n230#2,5:1219\n1#3:1224\n*S KotlinDebug\n*F\n+ 1 MediaEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/MediaEditViewModel$onDofClicked$4\n*L\n483#1:1219,5\n*E\n"})
/* loaded from: classes2.dex */
public final class MediaEditViewModel$onDofClicked$4 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ q83 $prep;
    Object L$0;
    int label;
    final /* synthetic */ MediaEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaEditViewModel$onDofClicked$4(q83 q83Var, MediaEditViewModel mediaEditViewModel, Continuation<? super MediaEditViewModel$onDofClicked$4> continuation) {
        super(1, continuation);
        this.$prep = q83Var;
        this.this$0 = mediaEditViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(MediaEditViewModel mediaEditViewModel, q83 q83Var, int i) {
        mediaEditViewModel._loadingLv.postValue(new LoadingDialogState(true, ((q83.a) q83Var).getLoadingMessageRes(), Integer.valueOf(i)));
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MediaEditViewModel$onDofClicked$4(this.$prep, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a7, code lost:
    
        if (r4.Y0(r19) == r1) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objInvoke;
        Object value;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function2<Function1<? super Integer, Unit>, Continuation<? super q83.Cached>, Object> function2C = ((q83.a) this.$prep).c();
            final MediaEditViewModel mediaEditViewModel = this.this$0;
            final q83 q83Var = this.$prep;
            Function1<? super Integer, Unit> function1 = new Function1() { // from class: com.heytap.health.watchface.business.creation.category.template.editor.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MediaEditViewModel$onDofClicked$4.invokeSuspend$lambda$0(mediaEditViewModel, q83Var, ((Integer) obj2).intValue());
                }
            };
            this.label = 1;
            objInvoke = function2C.invoke(function1, this);
            if (objInvoke != coroutine_suspended) {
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
        objInvoke = obj;
        q83.Cached cached = (q83.Cached) objInvoke;
        if (cached.getSupported()) {
            this.this$0._templateItem.setValue(cached.getTemplateItem());
            MediaEditViewModel mediaEditViewModel2 = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(cached);
            this.label = 2;
        } else {
            MutableStateFlow mutableStateFlow = this.this$0._uiState;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, MediaEditUiState.b((MediaEditUiState) value, Boxing.boxBoolean(false), null, null, null, null, false, false, false, null, false, false, 2014, null)));
            Integer notSupportedToastRes = cached.getNotSupportedToastRes();
            if (notSupportedToastRes != null) {
                this.this$0.l0(new a.ShowToast(notSupportedToastRes.intValue()));
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((MediaEditViewModel$onDofClicked$4) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
