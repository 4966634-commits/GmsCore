package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.customer.feedback.sdk.FeedbackHelper;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.base.oplus.RegionUtils;

/* loaded from: classes11.dex */
public class kk7 {
    public static boolean a(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || "No Login".equals(str) || "13579000".equals(str2) || jf8.a().getPackageName().equals(str2)) ? false : true;
    }

    public static void b(Context context, Activity activity) {
        RegionUtils.AccountRegion accountRegionB = nl0.b(context);
        int i = accountRegionB == RegionUtils.AccountRegion.SG ? 3 : accountRegionB == RegionUtils.AccountRegion.IN ? 1 : accountRegionB == RegionUtils.AccountRegion.VN ? 2 : -1;
        f2b.c("FeedbackUtils", "openFeedback | region=" + accountRegionB);
        if (i == -1) {
            c(false);
            return;
        }
        FeedbackHelper.setUserPrivacyBehaviorAgree(hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_HAVE_INTERNET, false), hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_AGREE_PROTOCOL, false));
        c(true);
        FeedbackHelper.setThemeColor(zb2.a(context, com.support.appcompat.R$attr.couiColorPrimary));
        FeedbackHelper.setDataSavedCountry(i);
        String strV = bm.a().v();
        String ssoid = bm.a().getSsoid();
        if (a(strV, ssoid)) {
            f2b.o("FeedbackUtils", "openFeedback accountInfoValid");
            FeedbackHelper.setUserAccountName(strV);
            FeedbackHelper.setUserAccountID(ssoid);
        }
        boolean z = xim.E() || xim.I() || xim.C();
        FeedbackHelper.setId(xim.i());
        f2b.c("FeedbackUtils", "openFeedback | accountName=" + strV + " ssoid=" + ssoid + " oplus=" + z);
        FeedbackHelper.getInstance(context).openFeedbackRedirect(activity, true, "50001");
    }

    public static void c(boolean z) {
        FeedbackHelper.setNetworkUserAgree(z);
    }
}
