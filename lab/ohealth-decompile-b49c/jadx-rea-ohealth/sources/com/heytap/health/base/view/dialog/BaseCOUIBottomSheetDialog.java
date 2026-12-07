package com.heytap.health.base.view.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class BaseCOUIBottomSheetDialog extends COUIBottomSheetDialog {
    public LinearLayout i;
    public COUIToolbar j;
    public View k;

    public BaseCOUIBottomSheetDialog(@NonNull @NotNull Context context, int i) {
        super(context, i);
    }

    public final LinearLayout d() {
        if (this.i == null) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.i = linearLayout;
            linearLayout.setOrientation(1);
            this.i.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            super.setContentView(this.i);
        }
        return this.i;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dismiss() {
        Activity activity;
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else if (context instanceof ContextWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            activity = contextWrapper.getBaseContext() instanceof Activity ? (Activity) contextWrapper.getBaseContext() : null;
        }
        boolean z = (activity == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
        if (z) {
            super.dismiss();
        }
        f2b.c("BaseCOUIBottomSheetDialog", "dismiss | dismiss is " + z + " context is " + context);
    }

    public final void e(CharSequence charSequence) {
        if (this.j == null) {
            COUIToolbar cOUIToolbar = new COUIToolbar(getContext());
            this.j = cOUIToolbar;
            cOUIToolbar.setIsTitleCenterStyle(true);
            d().addView(this.j, 0, new LinearLayout.LayoutParams(-1, oth.a(getContext(), 50.0f)));
        }
        this.j.setTitle(charSequence);
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public void setContentView(int i) {
        setContentView(getLayoutInflater().inflate(i, (ViewGroup) null));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        e(getContext().getString(i));
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public void setContentView(View view) {
        if (this.k != null) {
            d().removeView(this.k);
        }
        this.k = view;
        d().addView(view);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        e(charSequence);
    }
}
