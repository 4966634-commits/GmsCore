package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes2.dex */
public class avd extends yud {
    public int c;
    public String d;
    public String e;
    public int f;

    @Override // com.oplus.aiunit.vision.qg1
    public void j(Intent intent) {
        this.c = intent.getIntExtra("bundle_exception_type", 0);
        this.d = intent.getStringExtra("bundle_path_photo");
        this.e = intent.getStringExtra("bundle_watch_mac");
        this.f = intent.getIntExtra("bundle_skip_from", 0);
        hnp.a("OutfitsWatchFaceExceptionPresenter", "[initArguments] mExceptionType=" + this.c + " ,mPicturePath=" + this.d + " ,mCurrentMac=" + this.e + " ,mPageFrom=" + this.f);
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void k(Bundle bundle) {
        q(this.c);
    }

    @Override // com.oplus.aiunit.vision.yud
    public void p() {
        Context contextH = h();
        if (contextH != null) {
            Activity activity = (Activity) contextH;
            activity.setResult(-1, new Intent());
            activity.finish();
        }
    }

    public final void q(int i) {
        zud zudVarI = i();
        if (zudVarI == null) {
            return;
        }
        if (i == 1) {
            zudVarI.m0();
        } else if (i == 2) {
            zudVarI.E();
        } else {
            if (i != 3) {
                return;
            }
            zudVarI.H();
        }
    }
}
