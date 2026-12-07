package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import com.customer.feedback.sdk.util.LogUtil;
import feedbackg.feedbacke;

/* loaded from: classes12.dex */
public class e8q implements feedbacke.c {
    public final /* synthetic */ h8q a;

    public e8q(h8q h8qVar) {
        this.a = h8qVar;
    }

    @Override // feedbackg.feedbacke.c
    public void a() {
        h8q h8qVar = this.a;
        h8qVar.getClass();
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + h8qVar.a.getPackageName()));
        try {
            h8qVar.a.startActivityForResult(intent, 1002);
        } catch (Exception e) {
            LogUtil.e("PermissionUtils", " intentAppDetails " + e.getMessage());
            h8qVar.a.finish();
        }
    }
}
