package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/uy9;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/lang/Runnable;", "jumpClick", "", "g", "(Landroid/content/Context;Ljava/lang/Runnable;)V", "Lcom/oplus/aiunit/vision/uy9$a;", "iWatchSetup", "d", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/uy9$a;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class uy9 {

    @NotNull
    public static final uy9 a = new uy9();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0013\u0010\u0012R$\u0010\u001c\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001e\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0010\u0010\u0019\"\u0004\b\u001d\u0010\u001bR$\u0010$\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R$\u0010&\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010 \u001a\u0004\b\u0015\u0010!\"\u0004\b%\u0010#¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/uy9$a;", "", "", DBHealthReviewPlan.TITLE, "message", "", ResourcesUtil.ResourceType.DRAWABLE, "positiveTip", "negativeTip", "<init>", "(Ljava/lang/String;Ljava/lang/String;III)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/lang/String;", "b", "c", "I", "()I", "d", "g", "e", "Landroid/content/DialogInterface$OnClickListener;", "f", "Landroid/content/DialogInterface$OnClickListener;", "()Landroid/content/DialogInterface$OnClickListener;", "setPositiveClick", "(Landroid/content/DialogInterface$OnClickListener;)V", "positiveClick", "setNegativeClick", "negativeClick", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/uy9$a;", "()Lcom/oplus/aiunit/vision/uy9$a;", "k", "(Lcom/oplus/aiunit/vision/uy9$a;)V", "preSetup", "j", "nextSetup", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String message;

        /* renamed from: c, reason: from kotlin metadata */
        public final int drawable;

        /* renamed from: d, reason: from kotlin metadata */
        public final int positiveTip;

        /* renamed from: e, reason: from kotlin metadata */
        public final int negativeTip;

        /* renamed from: f, reason: from kotlin metadata */
        @Nullable
        public DialogInterface.OnClickListener positiveClick;

        /* renamed from: g, reason: from kotlin metadata */
        @Nullable
        public DialogInterface.OnClickListener negativeClick;

        /* renamed from: h, reason: from kotlin metadata */
        @Nullable
        public a preSetup;

        /* renamed from: i, reason: from kotlin metadata */
        @Nullable
        public a nextSetup;

        public a(@NotNull String title, @NotNull String message, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            this.title = title;
            this.message = message;
            this.drawable = i;
            this.positiveTip = i2;
            this.negativeTip = i3;
        }

        /* renamed from: a, reason: from getter */
        public final int getDrawable() {
            return this.drawable;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final DialogInterface.OnClickListener getNegativeClick() {
            return this.negativeClick;
        }

        /* renamed from: d, reason: from getter */
        public final int getNegativeTip() {
            return this.negativeTip;
        }

        @Nullable
        /* renamed from: e, reason: from getter */
        public final a getNextSetup() {
            return this.nextSetup;
        }

        @Nullable
        /* renamed from: f, reason: from getter */
        public final DialogInterface.OnClickListener getPositiveClick() {
            return this.positiveClick;
        }

        /* renamed from: g, reason: from getter */
        public final int getPositiveTip() {
            return this.positiveTip;
        }

        @Nullable
        /* renamed from: h, reason: from getter */
        public final a getPreSetup() {
            return this.preSetup;
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final void j(@Nullable a aVar) {
            this.nextSetup = aVar;
        }

        public final void k(@Nullable a aVar) {
            this.preSetup = aVar;
        }

        public final void setNegativeClick(@Nullable DialogInterface.OnClickListener onClickListener) {
            this.negativeClick = onClickListener;
        }

        public final void setPositiveClick(@Nullable DialogInterface.OnClickListener onClickListener) {
            this.positiveClick = onClickListener;
        }
    }

    public static final void e(a aVar, Context context, DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        dialogInterface.dismiss();
        DialogInterface.OnClickListener positiveClick = aVar.getPositiveClick();
        if (positiveClick != null) {
            positiveClick.onClick(dialogInterface, i);
        }
        a nextSetup = aVar.getNextSetup();
        if (nextSetup != null) {
            a.d(context, nextSetup);
        }
    }

    public static final void f(a aVar, Context context, DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        dialogInterface.dismiss();
        DialogInterface.OnClickListener negativeClick = aVar.getNegativeClick();
        if (negativeClick != null) {
            negativeClick.onClick(dialogInterface, i);
        }
        a preSetup = aVar.getPreSetup();
        if (preSetup != null) {
            a.d(context, preSetup);
        }
    }

    public static final void h(Runnable runnable, DialogInterface dialogInterface, int i) {
        runnable.run();
    }

    public final void d(final Context context, final a iWatchSetup) throws Resources.NotFoundException {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context, com.support.dialog.R$style.COUIAlertDialog_Custom);
        cOUIAlertDialogBuilder.M(iWatchSetup.getTitle());
        cOUIAlertDialogBuilder.J(AppCompatResources.getDrawable(context, iWatchSetup.getDrawable()));
        cOUIAlertDialogBuilder.L(iWatchSetup.getMessage());
        cOUIAlertDialogBuilder.setPositiveButton(context.getString(iWatchSetup.getPositiveTip()), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ry9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
                uy9.e(iWatchSetup, context, dialogInterface, i);
            }
        });
        cOUIAlertDialogBuilder.setNegativeButton(context.getString(iWatchSetup.getNegativeTip()), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.sy9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
                uy9.f(iWatchSetup, context, dialogInterface, i);
            }
        });
        cOUIAlertDialogBuilder.show();
    }

    public final void g(@NotNull Context context, @NotNull final Runnable jumpClick) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jumpClick, "jumpClick");
        int i = vnd.a.c() ? com.heytap.health.watchpair.R$string.pair_iwatch_setup_dialog_msg1_new : com.heytap.health.watchpair.R$string.pair_iwatch_setup_dialog_msg1_2_new;
        String string = context.getString(com.heytap.health.watchpair.R$string.pair_iwatch_setup_dialog_title1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(i, context.getString(com.heytap.health.base.R$string.lib_base_share_title_health));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        a aVar = new a(string, string2, com.heytap.health.watchpair.R$drawable.icon_iwatch_dialog_setup1, com.heytap.health.watchpair.R$string.pair_iwatch_setup_dialog_startpair, com.heytap.health.watchpair.R$string.pair_iwatch_setup_dialog_close);
        String string3 = context.getString(com.heytap.health.watchpair.R$string.pair_iwatch_setup_dialog_title2);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        int i2 = com.heytap.health.watchpair.R$string.pair_iwatch_setup_dialog_msg2;
        int i3 = com.heytap.health.watchpair.R$string.pair_iwatch_app_name;
        String string4 = context.getString(i2, context.getString(i3));
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        a aVar2 = new a(string3, string4, com.heytap.health.watchpair.R$drawable.icon_iwatch_dialog_setup2, com.heytap.health.watchpair.R$string.pair_iwatch_setup_dialog_next, com.heytap.health.base.R$string.lib_base_share_dialog_cancel);
        String string5 = context.getString(com.heytap.health.watchpair.R$string.pair_iwatch_setup_dialog_title3);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = context.getString(com.heytap.health.watchpair.R$string.pair_iwatch_setup_dialog_msg3, context.getString(i3));
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        a aVar3 = new a(string5, string6, com.heytap.health.watchpair.R$drawable.icon_iwatch_dialog_setup3, com.heytap.health.watchpair.R$string.pair_iwatch_setup_dialog_scanpair, com.heytap.health.watchpair.R$string.pair_iwatch_setup_dialog_pre);
        aVar3.setPositiveClick(new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ty9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                uy9.h(jumpClick, dialogInterface, i4);
            }
        });
        aVar.j(aVar2);
        aVar2.j(aVar3);
        aVar3.k(aVar2);
        d(context, aVar);
    }
}
