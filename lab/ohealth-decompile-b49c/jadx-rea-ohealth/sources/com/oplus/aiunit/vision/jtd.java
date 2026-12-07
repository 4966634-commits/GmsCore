package com.oplus.aiunit.vision;

import android.app.DialogFragment;
import android.content.Intent;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.heytap.health.watch0.watchface.business.outfits.business.camera.OutfitsWatchFaceCustomCameraActivity;
import com.heytap.health.watch0.watchface.business.outfits.business.guide.OutfitsWatchFaceGuideDialog;

/* loaded from: classes2.dex */
public class jtd {
    public long a;

    public static class a {
        public static final jtd a = new jtd();
    }

    public interface b {
        void a();

        void request();
    }

    public static /* synthetic */ void a(b bVar, DialogFragment dialogFragment, View view) {
        dialogFragment.dismiss();
        boolean zJ = zde.j(6, "android.permission.CAMERA");
        hnp.a("OutfitsRouterUtil", "[jumpToOpenCamera] hasPermissions =  " + zJ);
        if (zJ) {
            return;
        }
        bVar.request();
    }

    public static jtd b() {
        return a.a;
    }

    public void c(AppCompatActivity appCompatActivity, final b bVar) {
        boolean zD = dnh.d(appCompatActivity);
        hnp.a("OutfitsRouterUtil", "[jumpToOpenCamera] isFirstGuideFlag " + zD);
        if (zD) {
            OutfitsWatchFaceGuideDialog outfitsWatchFaceGuideDialogE = OutfitsWatchFaceGuideDialog.e();
            outfitsWatchFaceGuideDialogE.setOnConfirmListener(new OutfitsWatchFaceGuideDialog.a() { // from class: com.oplus.aiunit.vision.etd
                @Override // com.heytap.health.watch0.watchface.business.outfits.business.guide.OutfitsWatchFaceGuideDialog.a
                public final void a(DialogFragment dialogFragment, View view) {
                    jtd.a(bVar, dialogFragment, view);
                }
            });
            outfitsWatchFaceGuideDialogE.f(appCompatActivity, "tag_outfits_guide_dialog");
            dnh.p(appCompatActivity, false);
            return;
        }
        boolean zJ = zde.j(6, "android.permission.CAMERA");
        hnp.a("OutfitsRouterUtil", "[jumpToOpenCamera] hasPermissions " + zJ);
        if (zJ) {
            bVar.a();
        } else {
            bVar.request();
        }
    }

    public void d(AppCompatActivity appCompatActivity, OutfitsWatchFaceGuideDialog.a aVar, b bVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.a < 500) {
            return;
        }
        this.a = jElapsedRealtime;
        if (dnh.d(appCompatActivity)) {
            OutfitsWatchFaceGuideDialog outfitsWatchFaceGuideDialogE = OutfitsWatchFaceGuideDialog.e();
            outfitsWatchFaceGuideDialogE.setOnConfirmListener(aVar);
            outfitsWatchFaceGuideDialogE.f(appCompatActivity, "tag_outfits_guide_dialog");
            dnh.p(appCompatActivity, false);
            return;
        }
        if (zde.j(6, "android.permission.CAMERA")) {
            bVar.a();
        } else {
            bVar.request();
        }
    }

    public void e(AppCompatActivity appCompatActivity) {
        Intent intent = new Intent(appCompatActivity, (Class<?>) OutfitsWatchFaceCustomCameraActivity.class);
        intent.putExtra("bundle_skip_from", 1);
        appCompatActivity.startActivity(intent);
    }

    public jtd() {
    }
}
