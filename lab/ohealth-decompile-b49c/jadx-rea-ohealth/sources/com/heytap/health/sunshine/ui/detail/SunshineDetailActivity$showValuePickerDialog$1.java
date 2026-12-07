package com.heytap.health.sunshine.ui.detail;

import android.R;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.heytap.health.sunshine.R$string;
import com.heytap.health.sunshine.viewmodel.SimpleSunshineDurationViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.ui.detail.SunshineDetailActivity$showValuePickerDialog$1", f = "SunshineDetailActivity.kt", i = {}, l = {221}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SunshineDetailActivity$showValuePickerDialog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SunshineDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SunshineDetailActivity$showValuePickerDialog$1(SunshineDetailActivity sunshineDetailActivity, Continuation<? super SunshineDetailActivity$showValuePickerDialog$1> continuation) {
        super(2, continuation);
        this.this$0 = sunshineDetailActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invokeSuspend$lambda$2$lambda$0(int i) {
        return c3d.h(i * 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$4(Ref.IntRef intRef, SunshineDetailActivity sunshineDetailActivity, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        int iCoerceIn = RangesKt.coerceIn(intRef.element * 5, 10, 120);
        f2b.c("SunshineDetailActivity", "showValuePickerDialog save minutes=" + iCoerceIn);
        sunshineDetailActivity.Ga().x(iCoerceIn);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SunshineDetailActivity$showValuePickerDialog$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SimpleSunshineDurationViewModel simpleSunshineDurationViewModelGa = this.this$0.Ga();
            this.label = 1;
            obj = simpleSunshineDurationViewModelGa.w(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        int iIntValue = ((Number) obj).intValue();
        if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
            return Unit.INSTANCE;
        }
        int iCoerceIn = RangesKt.coerceIn(iIntValue / 5, this.this$0.minPickerValue, this.this$0.maxPickerValue);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = iCoerceIn;
        COUINumberPicker cOUINumberPicker = new COUINumberPicker(this.this$0);
        SunshineDetailActivity sunshineDetailActivity = this.this$0;
        cOUINumberPicker.setHasBackground(true);
        cOUINumberPicker.setMinValue(sunshineDetailActivity.minPickerValue);
        cOUINumberPicker.setMaxValue(sunshineDetailActivity.maxPickerValue);
        cOUINumberPicker.setValue(iCoerceIn);
        cOUINumberPicker.setWrapSelectorWheel(false);
        cOUINumberPicker.setSelectedValueWidth(w0h.b(30.0f));
        cOUINumberPicker.setFormatter(new COUINumberPicker.c() { // from class: com.heytap.health.sunshine.ui.detail.a
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i2) {
                return SunshineDetailActivity$showValuePickerDialog$1.invokeSuspend$lambda$2$lambda$0(i2);
            }
        });
        cOUINumberPicker.setUnitText(w0h.j(R$string.health_sunshine_minute));
        cOUINumberPicker.setOnValueChangedListener(new COUINumberPicker.f() { // from class: com.heytap.health.sunshine.ui.detail.b
            @Override // com.coui.appcompat.picker.COUINumberPicker.f
            public final void a(COUINumberPicker cOUINumberPicker2, int i2, int i3) {
                intRef.element = i3;
            }
        });
        SunshineDetailActivity sunshineDetailActivity2 = this.this$0;
        AlertDialog.Builder negativeButton = new COUIAlertDialogBuilder(this.this$0).setTitle(w0h.j(R$string.health_sunshine_title)).setView(cOUINumberPicker).setNegativeButton(w0h.j(com.heytap.health.base.R$string.lib_base_share_dialog_cancel), new DialogInterface.OnClickListener() { // from class: com.heytap.health.sunshine.ui.detail.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        });
        String strJ = w0h.j(R.string.ok);
        final SunshineDetailActivity sunshineDetailActivity3 = this.this$0;
        sunshineDetailActivity2.valuePickerDialog = negativeButton.setPositiveButton(strJ, new DialogInterface.OnClickListener() { // from class: com.heytap.health.sunshine.ui.detail.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                SunshineDetailActivity$showValuePickerDialog$1.invokeSuspend$lambda$4(intRef, sunshineDetailActivity3, dialogInterface, i2);
            }
        }).show();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SunshineDetailActivity$showValuePickerDialog$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
