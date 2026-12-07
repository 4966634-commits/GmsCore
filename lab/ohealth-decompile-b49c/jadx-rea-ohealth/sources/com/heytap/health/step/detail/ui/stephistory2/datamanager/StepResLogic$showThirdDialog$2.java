package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.step.R$string;
import com.oplus.aiunit.vision.f2b;
import com.support.dialog.R$style;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroidx/appcompat/app/AlertDialog;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.datamanager.StepResLogic$showThirdDialog$2", f = "StepResLogic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class StepResLogic$showThirdDialog$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AlertDialog>, Object> {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ StepResLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepResLogic$showThirdDialog$2(StepResLogic stepResLogic, Context context, Continuation<? super StepResLogic$showThirdDialog$2> continuation) {
        super(2, continuation);
        this.this$0 = stepResLogic;
        this.$context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$2$lambda$0(DialogInterface dialogInterface, int i) {
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepResLogic$showThirdDialog$2(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f2b.o("StepDetailResLogic", "showThirdDialog");
        this.this$0.k();
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.$context, R$style.COUIAlertDialog_Bottom);
        final StepResLogic stepResLogic = this.this$0;
        cOUIAlertDialogBuilder.setTitle(R$string.step_step_mixed_dialog_third_title);
        cOUIAlertDialogBuilder.setMessage(R$string.step_step_mixed_dialog_third_content);
        cOUIAlertDialogBuilder.setPositiveButton(com.heytap.health.base.R$string.lib_base_dialog_ok, new DialogInterface.OnClickListener() { // from class: com.heytap.health.step.detail.ui.stephistory2.datamanager.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                StepResLogic$showThirdDialog$2.invokeSuspend$lambda$2$lambda$0(dialogInterface, i);
            }
        });
        cOUIAlertDialogBuilder.setNegativeButton(R$string.lib_base_dialog_notify_checkbox_no_notify, new DialogInterface.OnClickListener() { // from class: com.heytap.health.step.detail.ui.stephistory2.datamanager.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                StepResLogic.d(stepResLogic);
            }
        });
        cOUIAlertDialogBuilder.f0(80);
        return cOUIAlertDialogBuilder.show();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AlertDialog> continuation) {
        return ((StepResLogic$showThirdDialog$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
