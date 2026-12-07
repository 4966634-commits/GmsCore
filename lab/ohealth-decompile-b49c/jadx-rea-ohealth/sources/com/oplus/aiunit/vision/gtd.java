package com.oplus.aiunit.vision;

import android.app.DialogFragment;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.heytap.health.watch.watchface.business.outfits.widget.OutfitsWatchFaceGuideDialog;

/* loaded from: classes2.dex */
public class gtd {
    public long a;

    public static class a {
        public static final gtd a = new gtd();
    }

    public interface b {
        void onSuccess();
    }

    public interface c {
        void a();

        void request();
    }

    public static /* synthetic */ void a(b bVar, c cVar, DialogFragment dialogFragment, View view) {
        dialogFragment.dismiss();
        boolean zJ = zde.j(6, "android.permission.CAMERA");
        hnp.a("OutfitsRouterUtil", "[jumpToOpenCamera] hasPermissions =  " + zJ);
        if (!zJ) {
            cVar.request();
        } else if (bVar != null) {
            bVar.onSuccess();
        }
    }

    public static gtd b() {
        return a.a;
    }

    public void c(AppCompatActivity appCompatActivity, final b bVar, final c cVar) {
        boolean zC = enh.c(appCompatActivity);
        hnp.a("OutfitsRouterUtil", "[jumpToOpenCamera] isFirstGuideFlag " + zC);
        if (zC) {
            OutfitsWatchFaceGuideDialog outfitsWatchFaceGuideDialogD = OutfitsWatchFaceGuideDialog.d();
            outfitsWatchFaceGuideDialogD.setOnConfirmListener(new OutfitsWatchFaceGuideDialog.b() { // from class: com.oplus.aiunit.vision.ftd
                @Override // com.heytap.health.watch.watchface.business.outfits.widget.OutfitsWatchFaceGuideDialog.b
                public final void a(DialogFragment dialogFragment, View view) {
                    gtd.a(bVar, cVar, dialogFragment, view);
                }
            });
            outfitsWatchFaceGuideDialogD.e(appCompatActivity, "tag_outfits_guide_dialog");
            enh.p(appCompatActivity, false);
            return;
        }
        boolean zJ = zde.j(6, "android.permission.CAMERA");
        hnp.a("OutfitsRouterUtil", "[jumpToOpenCamera] hasPermissions " + zJ);
        if (!zJ) {
            cVar.request();
        } else if (bVar != null) {
            bVar.onSuccess();
        }
    }

    public void d(AppCompatActivity appCompatActivity, OutfitsWatchFaceGuideDialog.b bVar, c cVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.a < 500) {
            return;
        }
        this.a = jElapsedRealtime;
        if (enh.c(appCompatActivity)) {
            OutfitsWatchFaceGuideDialog outfitsWatchFaceGuideDialogD = OutfitsWatchFaceGuideDialog.d();
            outfitsWatchFaceGuideDialogD.setOnConfirmListener(bVar);
            outfitsWatchFaceGuideDialogD.e(appCompatActivity, "tag_outfits_guide_dialog");
            enh.p(appCompatActivity, false);
            return;
        }
        if (zde.j(6, "android.permission.CAMERA")) {
            cVar.a();
        } else {
            cVar.request();
        }
    }

    public gtd() {
    }
}
