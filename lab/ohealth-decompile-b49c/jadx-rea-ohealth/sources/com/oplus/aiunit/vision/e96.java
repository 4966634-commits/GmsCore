package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ=\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/e96;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "titleRes", "Landroid/view/View;", "view", "neutralRes", "Landroid/content/DialogInterface$OnClickListener;", "listener", "", "d", "(Landroid/content/Context;ILandroid/view/View;ILandroid/content/DialogInterface$OnClickListener;)V", "positiveRes", "negativeRes", "positiveListener", "negativeListener", "f", "(Landroid/content/Context;IIILandroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface$OnClickListener;)V", "e", "(Landroid/content/Context;IILandroid/content/DialogInterface$OnClickListener;)V", "", "positiveText", "onPositiveListener", "negativeText", "onNegativeListener", "Landroidx/appcompat/app/AlertDialog;", "b", "(Landroid/content/Context;Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog;", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class e96 {

    @NotNull
    public static final e96 a = new e96();

    public static final void c(DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface dialogInterface, int i) {
        if (i == 0) {
            if (onClickListener != null) {
                onClickListener.onClick(dialogInterface, i);
            }
        } else if (onClickListener2 != null) {
            onClickListener2.onClick(dialogInterface, i);
        }
    }

    @NotNull
    public final AlertDialog b(@NotNull Context context, @NotNull CharSequence positiveText, @Nullable final DialogInterface.OnClickListener onPositiveListener, @NotNull CharSequence negativeText, @Nullable final DialogInterface.OnClickListener onNegativeListener) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        Intrinsics.checkNotNullParameter(negativeText, "negativeText");
        HealthAlertDialogBuilder healthAlertDialogBuilder = new HealthAlertDialogBuilder(context);
        healthAlertDialogBuilder.setItems(new CharSequence[]{positiveText, negativeText}, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.d96
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                e96.c(onPositiveListener, onNegativeListener, dialogInterface, i);
            }
        });
        healthAlertDialogBuilder.f0(80);
        healthAlertDialogBuilder.create();
        AlertDialog alertDialogShow = healthAlertDialogBuilder.show();
        Intrinsics.checkNotNullExpressionValue(alertDialogShow, "let(...)");
        return alertDialogShow;
    }

    public final void d(@NotNull Context context, int titleRes, @NotNull View view, int neutralRes, @NotNull DialogInterface.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        new HealthAlertDialogBuilder(context).setTitle(titleRes).setView(view).setPositiveButton(neutralRes, listener).setCancelable(true).show();
    }

    public final void e(@NotNull Context context, int titleRes, int positiveRes, @NotNull DialogInterface.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        new HealthAlertDialogBuilder(context).setTitle(titleRes).setPositiveButton(positiveRes, listener).setCancelable(true).show();
    }

    public final void f(@NotNull Context context, int titleRes, int positiveRes, int negativeRes, @NotNull DialogInterface.OnClickListener positiveListener, @NotNull DialogInterface.OnClickListener negativeListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(positiveListener, "positiveListener");
        Intrinsics.checkNotNullParameter(negativeListener, "negativeListener");
        new HealthAlertDialogBuilder(context).setTitle(titleRes).setPositiveButton(positiveRes, positiveListener).setNeutralButton(negativeRes, negativeListener).create().show();
    }
}
