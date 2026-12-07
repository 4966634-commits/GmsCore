package com.heytap.health.account_impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.account.IAccount;
import com.heytap.health.account.impl.R$id;
import com.heytap.health.account.impl.R$layout;
import com.heytap.health.account.impl.R$string;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.dialog.BaseNearBottomSheetDialog;
import com.heytap.health.ui.R$color;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.xim;
import com.support.panel.R$style;

/* loaded from: classes8.dex */
public class ChooseBrandDialog extends BaseNearBottomSheetDialog implements View.OnClickListener {
    public a m;
    public final COUIButton n;
    public final Button o;
    public final TextView p;
    public boolean q;

    public interface a {
        void a();

        void b(IAccount.HealthBrand healthBrand);

        void c();
    }

    @SuppressLint({"CutPasteId"})
    public ChooseBrandDialog(@NonNull Context context, boolean z) throws Resources.NotFoundException {
        super(context, R$style.DefaultBottomSheetDialog);
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.layout_choose_brand, (ViewGroup) null);
        setContentView(viewInflate);
        setCanceledOnTouchOutside(false);
        getBehavior().setDraggable(false);
        COUIButton cOUIButton = (COUIButton) viewInflate.findViewById(R$id.btn_login);
        this.n = cOUIButton;
        Button button = (Button) viewInflate.findViewById(R$id.btn_login_other);
        this.o = button;
        TextView textView = (TextView) viewInflate.findViewById(R$id.btn_skip);
        this.p = textView;
        cOUIButton.setOnClickListener(this);
        button.setOnClickListener(this);
        textView.setOnClickListener(this);
        int i = R$id.btn_exit;
        viewInflate.findViewById(i).setOnClickListener(this);
        if (z) {
            viewInflate.findViewById(i).setVisibility(8);
        } else {
            textView.setVisibility(8);
        }
        l();
        if (xim.E()) {
            n(false);
        } else {
            String strT = hnh.l().t("statement_region_key");
            n(xim.C() || "US".equalsIgnoreCase(strT) || "IN".equalsIgnoreCase(strT));
        }
    }

    public static void m(Context context, a aVar, boolean z) {
        Log.d("ChooseBrandDialog", "showDialog() called with: context = [" + context + "], listener = [" + aVar + "], onLaunch = [" + z + "]");
        ChooseBrandDialog chooseBrandDialog = new ChooseBrandDialog(context, z);
        chooseBrandDialog.m = aVar;
        chooseBrandDialog.show();
    }

    public final /* synthetic */ void i() {
        a aVar = this.m;
        if (aVar != null) {
            aVar.b(this.q ? IAccount.HealthBrand.ONEPLUS : IAccount.HealthBrand.OPPO);
        }
    }

    public final /* synthetic */ void j() {
        a aVar = this.m;
        if (aVar != null) {
            aVar.b(this.q ? IAccount.HealthBrand.OPPO : IAccount.HealthBrand.ONEPLUS);
        }
    }

    public final /* synthetic */ void k() {
        a aVar = this.m;
        if (aVar != null) {
            aVar.c();
        }
    }

    public final void l() throws Resources.NotFoundException {
        setTitle(R$string.account_login_title);
        this.j.setTitleTextViewTypeface(Typeface.DEFAULT_BOLD);
        this.j.setTitleTextSize(18.0f);
        this.j.setTitleTextColor(getContext().getColor(R$color.black_90alpha));
    }

    public final void n(boolean z) {
        this.q = z;
        if (z) {
            this.n.setText(R$string.account_signin_oneplus_btn_v1);
            this.n.setDrawableColor(Color.parseColor("#FFEC3E50"));
        } else {
            this.n.setText(R$string.account_signin_heytap_btn_v1);
            this.n.setDrawableColor(Color.parseColor("#FF006AFF"));
        }
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        a aVar = this.m;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.btn_login) {
            dismiss();
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.y53
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.i();
                }
            }, 200L);
        } else if (id == R$id.btn_login_other) {
            dismiss();
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.z53
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.j();
                }
            }, 200L);
        } else if (id == R$id.btn_skip) {
            dismiss();
            a aVar = this.m;
            if (aVar != null) {
                aVar.a();
            }
        } else if (id == R$id.btn_exit) {
            dismiss();
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.a63
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.k();
                }
            }, 200L);
        }
        f2b.c("ChooseBrandDialog", "onClick id is " + id);
    }
}
