package com.heytap.health.band.watchface.online;

import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.heytap.health.band.R$color;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.R$style;
import java.io.Serializable;

/* loaded from: classes8.dex */
public class BandBottomDialog extends DialogFragment implements View.OnClickListener {
    public TextView i;
    public TextView j;
    public TextView k;
    public View l;
    public b m;
    public int n;

    public class a implements View.OnSystemUiVisibilityChangeListener {
        public final /* synthetic */ Dialog a;

        public a(Dialog dialog) {
            this.a = dialog;
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i) {
            this.a.getWindow().getDecorView().setSystemUiVisibility(5894);
        }
    }

    public interface b {
        void a(int i);
    }

    public static BandBottomDialog h0(int i) {
        BandBottomDialog bandBottomDialog = new BandBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("extra_type", Integer.valueOf(i));
        bandBottomDialog.setArguments(bundle);
        return bandBottomDialog;
    }

    public final Dialog g0() {
        Dialog dialog = new Dialog(getActivity(), R$style.band_bottom_dialog);
        dialog.getWindow().getAttributes().windowAnimations = R$style.band_anim_dialog;
        dialog.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new a(dialog));
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R$layout.band_dialog_bottom, (ViewGroup) null);
        this.k = (TextView) viewInflate.findViewById(R$id.tv_cancel);
        this.l = viewInflate.findViewById(R$id.view_div1);
        this.k.setOnClickListener(this);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_op1);
        this.i = textView;
        textView.setOnClickListener(this);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_op2);
        this.j = textView2;
        textView2.setOnClickListener(this);
        int i = this.n;
        if (i == 1) {
            this.i.setText(R$string.band_face_set_it_as_cur_watch_face);
            this.i.setTextColor(getResources().getColor(R$color.band_common_green));
            this.j.setVisibility(8);
            viewInflate.findViewById(R$id.view_div2).setVisibility(8);
            this.k.setTextColor(getResources().getColor(R$color.band_settings_sport_button_enable_color));
        } else if (i == 2) {
            this.i.setText(R$string.band_face_already_current_watch_face);
            this.i.setTextColor(getResources().getColor(R$color.band_bootm_text_color));
            this.j.setVisibility(8);
            viewInflate.findViewById(R$id.view_div2).setVisibility(8);
            this.k.setTextColor(getResources().getColor(R$color.band_settings_sport_button_enable_color));
        } else if (i == 3) {
            this.l.setVisibility(8);
            this.i.setText(R$string.band_face_album_select);
            TextView textView3 = this.i;
            Resources resources = getResources();
            int i2 = R$color.band_settings_sport_button_enable_color;
            textView3.setTextColor(resources.getColor(i2));
            this.j.setText(R$string.band_face_photo_select);
            this.j.setTextColor(getResources().getColor(i2));
            this.k.setTextColor(getResources().getColor(i2));
        } else if (i == 4) {
            this.i.setText(R$string.band_settings_delete);
            this.i.setTextColor(getResources().getColor(R$color.band_red));
            this.j.setVisibility(8);
            viewInflate.findViewById(R$id.view_div2).setVisibility(8);
        }
        dialog.setContentView(viewInflate);
        return dialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.tv_cancel) {
            b bVar = this.m;
            if (bVar != null) {
                bVar.a(-1);
            }
            dismissAllowingStateLoss();
            return;
        }
        if (view.getId() == R$id.tv_op1) {
            b bVar2 = this.m;
            if (bVar2 != null) {
                bVar2.a(0);
            }
            dismissAllowingStateLoss();
            return;
        }
        if (view.getId() == R$id.tv_op2) {
            b bVar3 = this.m;
            if (bVar3 != null) {
                bVar3.a(1);
            }
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        super.onCreate(bundle);
        if (getArguments() == null || (serializable = getArguments().getSerializable("extra_type")) == null) {
            return;
        }
        this.n = ((Integer) serializable).intValue();
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return g0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.m = null;
        super.onDestroy();
    }

    public void setOnConfirmListener(b bVar) {
        this.m = bVar;
    }
}
