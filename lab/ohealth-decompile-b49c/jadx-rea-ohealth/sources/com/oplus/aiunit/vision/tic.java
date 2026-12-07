package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.sport.moving.ISportLifecycle;
import com.heytap.health.sport.moving.MoveLifecycleManager;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/tic;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "sportMode", "", "e", "(Landroid/content/Context;I)Z", "walk", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Z)V", "Lcom/oplus/aiunit/vision/g8k;", "transformer", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/g8k;)V", "Landroidx/appcompat/app/AlertDialog;", "b", "Landroidx/appcompat/app/AlertDialog;", "mMovingDialog", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class tic {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static AlertDialog mMovingDialog;

    @NotNull
    public static final tic a = new tic();
    public static final int c = 8;

    public static final void f(g8k g8kVar, Context context, DialogInterface dialogInterface, int i) {
        if (g8kVar.h0()) {
            MoveLifecycleManager.l(MoveLifecycleManager.a, ISportLifecycle.State.STOP, 0, 2, null);
        } else {
            a.i(context, g8kVar.k0());
        }
        dialogInterface.dismiss();
    }

    public static final void g(g8k g8kVar, DialogInterface dialogInterface, int i) {
        a.h(g8kVar);
        dialogInterface.dismiss();
    }

    public static final void j(DialogInterface dialogInterface, int i) {
        MoveLifecycleManager.l(MoveLifecycleManager.a, ISportLifecycle.State.STOP, 0, 2, null);
    }

    public static final void k(DialogInterface dialogInterface, int i) {
        a.h(g8k.INSTANCE.a());
    }

    public final boolean e(@NotNull final Context context, int sportMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!ArraysKt.contains(new ISportLifecycle.State[]{ISportLifecycle.State.START, ISportLifecycle.State.PAUSE, ISportLifecycle.State.RECOVERY}, MoveLifecycleManager.a.m())) {
            return false;
        }
        final g8k g8kVarA = g8k.INSTANCE.a();
        if (g8kVarA.getMMovingGoal().getSportMode() == sportMode) {
            h(g8kVarA);
            return true;
        }
        AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(context);
        builder.setTitle(com.heytap.health.home.R$string.home_dialog_continue_to_exercise);
        builder.setCancelable(false);
        mMovingDialog = builder.setNegativeButton(com.heytap.health.base.R$string.lib_base_dialog_finish, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.pic
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                tic.f(g8kVarA, context, dialogInterface, i);
            }
        }).setPositiveButton(com.heytap.health.base.R$string.lib_base_continue, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.qic
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                tic.g(g8kVarA, dialogInterface, i);
            }
        }).show();
        return true;
    }

    public final void h(g8k transformer) {
        u1.c().a("/sports/MovingActivity").withParcelable("EXTRA_KEY_MOVEMENT_GOAL", transformer.getMMovingGoal()).navigation();
    }

    public final void i(Context context, boolean walk) {
        View viewInflate = View.inflate(context, com.heytap.sports.R$layout.sports_dialog_too_short_textview, null);
        ((TextView) viewInflate.findViewById(com.heytap.sports.R$id.abnormal_exit_tv)).setText(walk ? fwk.L() ? com.heytap.sports.R$string.sports_dialog_less_than_200_walk_british : com.heytap.sports.R$string.sports_dialog_less_than_200_walk : fwk.L() ? com.heytap.sports.R$string.sports_dialog_less_than_200_british : com.heytap.sports.R$string.sports_dialog_less_than_200);
        mMovingDialog = new AlertDismissDialog.Builder(context).setCancelable(false).setCustomTitle(viewInflate).setNegativeButton(com.heytap.sports.R$string.sports_dialog_finish, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ric
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                tic.j(dialogInterface, i);
            }
        }).setPositiveButton(com.heytap.sports.R$string.sports_dialog_keep_moving, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.sic
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                tic.k(dialogInterface, i);
            }
        }).show();
    }
}
