package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes2.dex */
public class xud extends vud {
    public int k;
    public String l;
    public String m;
    public int n;

    @Override // com.oplus.aiunit.vision.rg1
    public void k(Intent intent) {
        this.k = oea.e(intent, "bundle_exception_type", 0);
        this.l = oea.h(intent, "bundle_path_photo");
        this.m = oea.h(intent, "bundle_watch_mac");
        this.n = oea.e(intent, "bundle_skip_from", 0);
        hnp.a("OutfitsWatchFaceException2Presenter", "[initArguments] mExceptionType=" + this.k + " ,mPicturePath=" + this.l + " ,mCurrentMac=" + this.m + " ,mPageFrom=" + this.n);
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        r(this.k);
    }

    @Override // com.oplus.aiunit.vision.vud
    public void q() {
        Context contextI = i();
        if (contextI != null) {
            Activity activity = (Activity) contextI;
            activity.setResult(-1, new Intent());
            activity.finish();
        }
    }

    public final void r(int i) {
        wud wudVarJ = j();
        if (wudVarJ == null) {
            return;
        }
        if (i == 1) {
            wudVarJ.m0();
        } else if (i == 2) {
            wudVarJ.E();
        } else {
            if (i != 3) {
                return;
            }
            wudVarJ.H();
        }
    }
}
