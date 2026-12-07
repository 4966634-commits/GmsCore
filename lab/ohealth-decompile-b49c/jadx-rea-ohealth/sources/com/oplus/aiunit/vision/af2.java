package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.anim.EffectiveAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u0006*\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u0006*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/af2;", "", "<init>", "()V", "Landroidx/appcompat/app/AlertDialog;", "dialog", "", "e", "(Landroidx/appcompat/app/AlertDialog;)V", "Landroid/content/Context;", "context", "", "text", "c", "(Landroid/content/Context;Ljava/lang/String;)Landroidx/appcompat/app/AlertDialog;", "", "textId", "b", "(Landroid/content/Context;I)Landroidx/appcompat/app/AlertDialog;", "d", "(Landroidx/appcompat/app/AlertDialog;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class af2 {

    @NotNull
    public static final af2 a = new af2();

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/oplus/aiunit/vision/af2$a", "Landroid/view/ViewTreeObserver$OnWindowAttachListener;", "", "onWindowAttached", "()V", "onWindowDetached", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements ViewTreeObserver.OnWindowAttachListener {
        public final /* synthetic */ EffectiveAnimationView a;

        public a(EffectiveAnimationView effectiveAnimationView) {
            this.a = effectiveAnimationView;
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public void onWindowAttached() {
            EffectiveAnimationView effectiveAnimationView = this.a;
            if (effectiveAnimationView != null) {
                effectiveAnimationView.u();
            }
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public void onWindowDetached() {
            this.a.t();
        }
    }

    public final void a(AlertDialog alertDialog) {
        Window window;
        View decorView;
        if (alertDialog == null || (window = alertDialog.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) decorView.findViewById(com.support.dialog.R$id.progress);
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnWindowAttachListener(new a(effectiveAnimationView));
        }
    }

    @NotNull
    public final AlertDialog b(@NotNull Context context, int textId) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(textId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return c(context, string);
    }

    @NotNull
    public final AlertDialog c(@NotNull Context context, @NotNull String text) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context, com.support.dialog.R$style.COUIAlertDialog_Rotating);
        cOUIAlertDialogBuilder.setCancelable(false);
        AlertDialog alertDialogShow = cOUIAlertDialogBuilder.show();
        af2 af2Var = a;
        af2Var.d(alertDialogShow, text);
        af2Var.a(alertDialogShow);
        Intrinsics.checkNotNullExpressionValue(alertDialogShow, "apply(...)");
        return alertDialogShow;
    }

    public final void d(AlertDialog alertDialog, String str) {
        Window window;
        View decorView;
        if (alertDialog == null || (window = alertDialog.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        TextView textView = (TextView) decorView.findViewById(com.support.dialog.R$id.progress_tips);
        ua2.c(textView, 4);
        textView.setText(str);
    }

    public final void e(@Nullable AlertDialog dialog) {
        if (dialog != null) {
            dialog.show();
            a.a(dialog);
        }
    }
}
