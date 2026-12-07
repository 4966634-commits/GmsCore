package com.oplus.aiunit.vision;

import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.anim.EffectiveAnimationView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ed0;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ed0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/ed0$a;", "", "<init>", "()V", "Landroid/app/Dialog;", "dialog", "c", "(Landroid/app/Dialog;)Landroid/app/Dialog;", "Landroidx/appcompat/app/AlertDialog;", "", "b", "(Landroidx/appcompat/app/AlertDialog;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/app/Dialog;)V", "", "TAG", "Ljava/lang/String;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ed0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Dialog dialog) {
            dialog.show();
            EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) dialog.findViewById(com.support.dialog.R$id.progress);
            if (effectiveAnimationView != null) {
                effectiveAnimationView.u();
            }
        }

        public final void b(AlertDialog dialog) {
            View decorView;
            ViewParent parent;
            ViewParent parent2;
            ViewParent parent3;
            f2b.o("AnimLoadingHelper", "resetDialogBg");
            try {
                af2.a.e(dialog);
                Window window = dialog.getWindow();
                if (window == null || (decorView = window.getDecorView()) == null) {
                    return;
                }
                TextView textView = (TextView) decorView.findViewById(com.support.dialog.R$id.alertTitle);
                CharSequence text = textView.getText();
                if (text != null && text.length() != 0) {
                    ViewGroup viewGroup = (ViewGroup) decorView.findViewById(com.support.dialog.R$id.topPanel);
                    TextView textView2 = (TextView) decorView.findViewById(com.support.dialog.R$id.progress_tips);
                    LinearLayout linearLayout = (LinearLayout) decorView.findViewById(com.support.dialog.R$id.body);
                    ViewParent parent4 = linearLayout.getParent();
                    ViewGroup viewGroup2 = (ViewGroup) ((parent4 == null || (parent = parent4.getParent()) == null || (parent2 = parent.getParent()) == null || (parent3 = parent2.getParent()) == null) ? null : parent3.getParent());
                    if (viewGroup2 != null) {
                        viewGroup2.setBackground(null);
                    }
                    ViewGroup viewGroup3 = (ViewGroup) linearLayout.getParent();
                    if (viewGroup3 != null) {
                        f2b.o("AnimLoadingHelper", "final child:" + viewGroup3);
                        ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        layoutParams2.gravity = 1;
                        layoutParams2.width = oth.a(viewGroup3.getContext(), 152.0f);
                        viewGroup3.setBackground(w0h.g(com.heytap.health.base.R$drawable.lib_base_radius_white_bg_18));
                    }
                    ua2.c(textView2, 4);
                    if (textView2 != null) {
                        textView2.setText(textView.getText());
                    }
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                        return;
                    }
                    return;
                }
                ed0.INSTANCE.a(dialog);
            } catch (Exception e) {
                f2b.g("AnimLoadingHelper", "show wrong:" + e.getMessage());
                a(dialog);
            }
        }

        @JvmStatic
        @Nullable
        public final Dialog c(@Nullable Dialog dialog) {
            if (dialog == null) {
                return null;
            }
            if (dialog instanceof AlertDialog) {
                b((AlertDialog) dialog);
                return dialog;
            }
            a(dialog);
            return dialog;
        }

        public Companion() {
        }
    }

    @JvmStatic
    @Nullable
    public static final Dialog a(@Nullable Dialog dialog) {
        return INSTANCE.c(dialog);
    }
}
