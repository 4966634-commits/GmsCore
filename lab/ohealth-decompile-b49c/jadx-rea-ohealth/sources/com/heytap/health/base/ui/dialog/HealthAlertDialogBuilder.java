package com.heytap.health.base.ui.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.exifinterface.media.ExifInterface;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ!\u0010\f\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\u00020\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\rJ#\u0010\u0013\u001a\u00020\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J!\u0010\u0014\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0014\u0010\rJ#\u0010\u0015\u001a\u00020\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0011J!\u0010\u0019\u001a\u00020\u00182\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/base/ui/dialog/HealthAlertDialogBuilder;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "dialogStyleResId", "(Landroid/content/Context;I)V", "textId", "Landroid/content/DialogInterface$OnClickListener;", "listener", ExifInterface.GPS_DIRECTION_TRUE, "(ILandroid/content/DialogInterface$OnClickListener;)Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "", "text", "U", "(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "Y", "a0", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "X", "Landroid/content/DialogInterface;", "dialogInterface", "", "s0", "(Landroid/content/Context;Landroid/content/DialogInterface;)V", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class HealthAlertDialogBuilder extends COUIAlertDialogBuilder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthAlertDialogBuilder(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void t0(DialogInterface.OnClickListener onClickListener, HealthAlertDialogBuilder healthAlertDialogBuilder, DialogInterface dialogInterface, int i) {
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
        Context context = healthAlertDialogBuilder.getContext();
        Intrinsics.checkNotNull(dialogInterface);
        healthAlertDialogBuilder.s0(context, dialogInterface);
    }

    public static final void u0(DialogInterface.OnClickListener onClickListener, HealthAlertDialogBuilder healthAlertDialogBuilder, DialogInterface dialogInterface, int i) {
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
        Context context = healthAlertDialogBuilder.getContext();
        Intrinsics.checkNotNull(dialogInterface);
        healthAlertDialogBuilder.s0(context, dialogInterface);
    }

    public static final void v0(DialogInterface.OnClickListener onClickListener, HealthAlertDialogBuilder healthAlertDialogBuilder, DialogInterface dialogInterface, int i) {
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
        Context context = healthAlertDialogBuilder.getContext();
        Intrinsics.checkNotNull(dialogInterface);
        healthAlertDialogBuilder.s0(context, dialogInterface);
    }

    public static final void w0(DialogInterface.OnClickListener onClickListener, HealthAlertDialogBuilder healthAlertDialogBuilder, DialogInterface dialogInterface, int i) {
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
        Context context = healthAlertDialogBuilder.getContext();
        Intrinsics.checkNotNull(dialogInterface);
        healthAlertDialogBuilder.s0(context, dialogInterface);
    }

    public static final void x0(DialogInterface.OnClickListener onClickListener, HealthAlertDialogBuilder healthAlertDialogBuilder, DialogInterface dialogInterface, int i) {
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
        Context context = healthAlertDialogBuilder.getContext();
        Intrinsics.checkNotNull(dialogInterface);
        healthAlertDialogBuilder.s0(context, dialogInterface);
    }

    public static final void y0(DialogInterface.OnClickListener onClickListener, HealthAlertDialogBuilder healthAlertDialogBuilder, DialogInterface dialogInterface, int i) {
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
        Context context = healthAlertDialogBuilder.getContext();
        Intrinsics.checkNotNull(dialogInterface);
        healthAlertDialogBuilder.s0(context, dialogInterface);
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    @NotNull
    /* renamed from: T */
    public COUIAlertDialogBuilder setNegativeButton(int textId, @Nullable final DialogInterface.OnClickListener listener) {
        COUIAlertDialogBuilder negativeButton = super.setNegativeButton(textId, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.tr8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HealthAlertDialogBuilder.t0(listener, this, dialogInterface, i);
            }
        });
        Intrinsics.checkNotNullExpressionValue(negativeButton, "setNegativeButton(...)");
        return negativeButton;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    @NotNull
    /* renamed from: U */
    public COUIAlertDialogBuilder setNegativeButton(@Nullable CharSequence text, @Nullable final DialogInterface.OnClickListener listener) {
        COUIAlertDialogBuilder negativeButton = super.setNegativeButton(text, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.pr8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HealthAlertDialogBuilder.u0(listener, this, dialogInterface, i);
            }
        });
        Intrinsics.checkNotNullExpressionValue(negativeButton, "setNegativeButton(...)");
        return negativeButton;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    @NotNull
    /* renamed from: V */
    public COUIAlertDialogBuilder setNeutralButton(int textId, @Nullable final DialogInterface.OnClickListener listener) {
        COUIAlertDialogBuilder neutralButton = super.setNeutralButton(textId, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.rr8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HealthAlertDialogBuilder.v0(listener, this, dialogInterface, i);
            }
        });
        Intrinsics.checkNotNullExpressionValue(neutralButton, "setNeutralButton(...)");
        return neutralButton;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    @NotNull
    /* renamed from: X */
    public COUIAlertDialogBuilder setNeutralButton(@Nullable CharSequence text, @Nullable final DialogInterface.OnClickListener listener) {
        COUIAlertDialogBuilder neutralButton = super.setNeutralButton(text, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.sr8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HealthAlertDialogBuilder.w0(listener, this, dialogInterface, i);
            }
        });
        Intrinsics.checkNotNullExpressionValue(neutralButton, "setNeutralButton(...)");
        return neutralButton;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    @NotNull
    /* renamed from: Y */
    public COUIAlertDialogBuilder setPositiveButton(int textId, @Nullable final DialogInterface.OnClickListener listener) {
        COUIAlertDialogBuilder positiveButton = super.setPositiveButton(textId, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.qr8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HealthAlertDialogBuilder.x0(listener, this, dialogInterface, i);
            }
        });
        Intrinsics.checkNotNullExpressionValue(positiveButton, "setPositiveButton(...)");
        return positiveButton;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    @NotNull
    /* renamed from: a0 */
    public COUIAlertDialogBuilder setPositiveButton(@Nullable CharSequence text, @Nullable final DialogInterface.OnClickListener listener) {
        COUIAlertDialogBuilder positiveButton = super.setPositiveButton(text, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ur8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                HealthAlertDialogBuilder.y0(listener, this, dialogInterface, i);
            }
        });
        Intrinsics.checkNotNullExpressionValue(positiveButton, "setPositiveButton(...)");
        return positiveButton;
    }

    public final void s0(Context context, DialogInterface dialogInterface) {
        if (context == null) {
            return;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
        }
        dialogInterface.dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthAlertDialogBuilder(@NotNull Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
