package com.heytap.health.watch.watchface.business.outfits.widget;

import android.app.DialogFragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$style;

/* loaded from: classes2.dex */
public class OutfitsWatchFaceGuideDialog extends DialogFragment {
    public b i;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (OutfitsWatchFaceGuideDialog.this.i != null) {
                OutfitsWatchFaceGuideDialog.this.i.a(OutfitsWatchFaceGuideDialog.this, view);
            }
        }
    }

    public interface b {
        void a(DialogFragment dialogFragment, View view);
    }

    public static OutfitsWatchFaceGuideDialog d() {
        return new OutfitsWatchFaceGuideDialog();
    }

    public final /* synthetic */ void c(View view) {
        dismiss();
    }

    public void e(AppCompatActivity appCompatActivity, String str) {
        show(appCompatActivity.getFragmentManager(), str);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R$style.watch_face_outfits_guide_dialog);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R$layout.watch_face_dialog_outfits_guide, viewGroup, false);
        ((COUIButton) viewInflate.findViewById(R$id.cb_try_to_look)).setOnClickListener(new a());
        viewInflate.findViewById(R$id.iv_close_dialog).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.svd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.c(view);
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

    public void setOnConfirmListener(b bVar) {
        this.i = bVar;
    }
}
