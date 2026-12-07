package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.healthbase.view.AddViewLinearLayout;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.R$string;
import com.heytap.health.step.detail.ui.stephistory2.net.MobileMsgBean;
import com.heytap.health.step.detail.ui.stephistory2.view.StepResItemView;
import com.oplus.aiunit.vision.f2b;
import com.support.dialog.R$style;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroidx/appcompat/app/AlertDialog;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.datamanager.StepResLogic$showResDialog$2", f = "StepResLogic.kt", i = {0, 0}, l = {151}, m = "invokeSuspend", n = {"dialogView", "deviceListView"}, s = {"L$0", "L$1"})
@SourceDebugExtension({"SMAP\nStepResLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepResLogic.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepResLogic$showResDialog$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,307:1\n1869#2,2:308\n*S KotlinDebug\n*F\n+ 1 StepResLogic.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepResLogic$showResDialog$2\n*L\n152#1:308,2\n*E\n"})
/* loaded from: classes11.dex */
final class StepResLogic$showResDialog$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AlertDialog>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<MobileMsgBean> $mobileList;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StepResLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepResLogic$showResDialog$2(StepResLogic stepResLogic, Context context, List<MobileMsgBean> list, Continuation<? super StepResLogic$showResDialog$2> continuation) {
        super(2, continuation);
        this.this$0 = stepResLogic;
        this.$context = context;
        this.$mobileList = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$3$lambda$1(DialogInterface dialogInterface, int i) {
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepResLogic$showResDialog$2(this.this$0, this.$context, this.$mobileList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        View viewInflate;
        AddViewLinearLayout addViewLinearLayout;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("StepDetailResLogic", "showResDialog");
            this.this$0.k();
            viewInflate = LayoutInflater.from(this.$context).inflate(R$layout.step_res_dialog, (ViewGroup) null, false);
            AddViewLinearLayout addViewLinearLayout2 = (AddViewLinearLayout) viewInflate.findViewById(R$id.device_list);
            StepResLogic stepResLogic = this.this$0;
            Context context = this.$context;
            List<MobileMsgBean> list = this.$mobileList;
            this.L$0 = viewInflate;
            this.L$1 = addViewLinearLayout2;
            this.label = 1;
            Object objF = stepResLogic.f(context, list, this);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
            addViewLinearLayout = addViewLinearLayout2;
            obj = objF;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            addViewLinearLayout = (AddViewLinearLayout) this.L$1;
            viewInflate = (View) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            addViewLinearLayout.a((StepResItemView) it.next());
        }
        addViewLinearLayout.requestLayout();
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.$context, R$style.COUIAlertDialog_Bottom);
        final StepResLogic stepResLogic2 = this.this$0;
        cOUIAlertDialogBuilder.setTitle(R$string.step_step_mixed_dialog_third_title);
        cOUIAlertDialogBuilder.setView(viewInflate);
        cOUIAlertDialogBuilder.setNeutralButton(com.heytap.health.base.R$string.lib_base_dialog_ok, new DialogInterface.OnClickListener() { // from class: com.heytap.health.step.detail.ui.stephistory2.datamanager.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                StepResLogic$showResDialog$2.invokeSuspend$lambda$3$lambda$1(dialogInterface, i2);
            }
        });
        cOUIAlertDialogBuilder.setNegativeButton(R$string.lib_base_dialog_notify_checkbox_no_notify, new DialogInterface.OnClickListener() { // from class: com.heytap.health.step.detail.ui.stephistory2.datamanager.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                StepResLogic.d(stepResLogic2);
            }
        });
        cOUIAlertDialogBuilder.f0(80);
        return cOUIAlertDialogBuilder.show();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AlertDialog> continuation) {
        return ((StepResLogic$showResDialog$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
