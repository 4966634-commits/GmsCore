package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/h96;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "text", "Landroid/content/DialogInterface$OnClickListener;", "onItemClickListener", "Landroidx/appcompat/app/AlertDialog;", "c", "(Landroid/content/Context;Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog;", "positiveText", "onPositiveListener", "negativeText", "onNegativeListener", "e", "(Landroid/content/Context;Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class h96 {

    @NotNull
    public static final h96 a = new h96();

    public static final void d(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public static final void f(DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface dialogInterface, int i) {
        if (i == 0) {
            onClickListener.onClick(dialogInterface, i);
        } else {
            onClickListener2.onClick(dialogInterface, i);
        }
    }

    @NotNull
    public final AlertDialog c(@NotNull Context context, @NotNull CharSequence text, @NotNull DialogInterface.OnClickListener onItemClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        String string = context.getString(com.heytap.health.watch.watchface.R$string.watch_face_cancel);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return e(context, text, onItemClickListener, string, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.f96
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                h96.d(dialogInterface, i);
            }
        });
    }

    @NotNull
    public final AlertDialog e(@NotNull Context context, @NotNull CharSequence positiveText, @NotNull final DialogInterface.OnClickListener onPositiveListener, @NotNull CharSequence negativeText, @NotNull final DialogInterface.OnClickListener onNegativeListener) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        Intrinsics.checkNotNullParameter(onPositiveListener, "onPositiveListener");
        Intrinsics.checkNotNullParameter(negativeText, "negativeText");
        Intrinsics.checkNotNullParameter(onNegativeListener, "onNegativeListener");
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context, com.support.dialog.R$style.COUIAlertDialog_Bottom);
        cOUIAlertDialogBuilder.setItems(new CharSequence[]{positiveText, negativeText}, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.g96
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                h96.f(onPositiveListener, onNegativeListener, dialogInterface, i);
            }
        });
        cOUIAlertDialogBuilder.create();
        AlertDialog alertDialogShow = cOUIAlertDialogBuilder.show();
        Intrinsics.checkNotNullExpressionValue(alertDialogShow, "let(...)");
        return alertDialogShow;
    }
}
