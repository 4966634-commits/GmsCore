package com.heytap.health.watch0.watchface.business.outfits.business.guide;

import android.app.DialogFragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.R$style;
import com.oplus.aiunit.vision.zde;

/* loaded from: classes2.dex */
public class OutfitsWatchFaceGuideDialog extends DialogFragment {
    public a i;

    public interface a {
        void a(DialogFragment dialogFragment, View view);
    }

    public static OutfitsWatchFaceGuideDialog e() {
        return new OutfitsWatchFaceGuideDialog();
    }

    public final /* synthetic */ void c(View view) {
        a aVar = this.i;
        if (aVar != null) {
            aVar.a(this, view);
        }
    }

    public final /* synthetic */ void d(View view) {
        dismiss();
    }

    public void f(AppCompatActivity appCompatActivity, String str) {
        show(appCompatActivity.getFragmentManager(), str);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R$style.watch_face_outfits_guide_dialog);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R$layout.watch_face_op_dialog_outfits_guide, viewGroup, false);
        ((COUIButton) viewInflate.findViewById(R$id.cb_try_to_look)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rvd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.c(view);
            }
        });
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_pop_content);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_camera_tips);
        boolean zJ = zde.j(6, "android.permission.CAMERA");
        textView.setText(zJ ? R$string.watch_face_outfits_dialog_take_photo_tips : R$string.watch_face_outfits_dialog_no_permission_tips);
        textView2.setVisibility(zJ ? 8 : 0);
        viewInflate.findViewById(R$id.iv_close_dialog).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tvd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.d(view);
            }
        });
        return viewInflate;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        if (getDialog() != null) {
            getDialog().setCancelable(false);
            getDialog().getWindow().getAttributes().width = getResources().getDisplayMetrics().widthPixels;
        }
        super.onStart();
    }

    public void setOnConfirmListener(a aVar) {
        this.i = aVar;
    }
}
