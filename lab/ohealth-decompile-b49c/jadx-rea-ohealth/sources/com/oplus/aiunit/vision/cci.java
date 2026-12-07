package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J8\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/cci;", "", "<init>", "()V", "", "d", "()Z", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "shareDays", "", "onConfirm", "b", "(Landroidx/appcompat/app/AppCompatActivity;Lkotlin/jvm/functions/Function1;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class cci {

    @NotNull
    public static final cci a = new cci();

    public static final void c(COUICheckBox cOUICheckBox, Function1 function1, DialogInterface dialogInterface, int i) {
        if (cOUICheckBox.isChecked()) {
            dci.a.a(true);
        }
        function1.invoke(180);
    }

    public final void b(@NotNull AppCompatActivity activity, @NotNull final Function1<? super Integer, Unit> onConfirm) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        if (!d()) {
            onConfirm.invoke(180);
            return;
        }
        View viewInflate = LayoutInflater.from(activity).inflate(com.heytap.health.watch.watchface.R$layout.watch_face_share_compliance_dialog, (ViewGroup) null, false);
        final COUICheckBox cOUICheckBox = (COUICheckBox) viewInflate.findViewById(com.heytap.health.watch.watchface.R$id.watch_face_share_compliance_checkbox);
        cOUICheckBox.setChecked(true);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(activity, com.support.appcompat.R$style.Theme_COUI_Main_Dark, com.support.dialog.R$style.COUIAlertDialog_Security);
        cOUIAlertDialogBuilder.setTitle(com.heytap.health.watch.watchface.R$string.watch_face_share_compliance_title);
        cOUIAlertDialogBuilder.setView(viewInflate);
        cOUIAlertDialogBuilder.f0(80);
        cOUIAlertDialogBuilder.setNegativeButton(com.heytap.health.watch.watchface.R$string.watch_face_share_compliance_disagree, null);
        cOUIAlertDialogBuilder.setPositiveButton(com.heytap.health.watch.watchface.R$string.watch_face_share_compliance_confirm, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.bci
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                cci.c(cOUICheckBox, onConfirm, dialogInterface, i);
            }
        });
        cOUIAlertDialogBuilder.show();
    }

    public final boolean d() {
        return !dci.a.b();
    }
}
