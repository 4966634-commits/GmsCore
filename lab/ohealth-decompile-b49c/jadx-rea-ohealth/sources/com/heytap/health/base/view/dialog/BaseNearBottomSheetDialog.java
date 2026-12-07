package com.heytap.health.base.view.dialog;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.f2b;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class BaseNearBottomSheetDialog extends COUIBottomSheetDialog {
    public LinearLayout i;
    public COUIToolbar j;
    public View k;
    public boolean l;

    public BaseNearBottomSheetDialog(@NonNull @NotNull Context context, int i) {
        super(context, i);
        getBehavior().setDraggable(false);
    }

    private LinearLayout d() {
        if (this.i == null) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.i = linearLayout;
            linearLayout.setOrientation(1);
            this.i.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            super.setContentView(this.i);
        }
        return this.i;
    }

    private void e(CharSequence charSequence) {
        if (this.j == null) {
            COUIToolbar cOUIToolbar = new COUIToolbar(getContext());
            this.j = cOUIToolbar;
            cOUIToolbar.setIsTitleCenterStyle(true);
            d().addView(this.j, 0, new LinearLayout.LayoutParams(-1, -2));
        }
        this.j.setTitle(charSequence);
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        f2b.c("BaseNearBottomSheetDial", "dismiss");
        if (!this.l) {
            super.dismiss();
        }
        this.l = true;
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

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, android.app.Dialog
    public void show() {
        this.l = false;
        f2b.c("BaseNearBottomSheetDial", "show");
        super.show();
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
