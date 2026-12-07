package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.health.SportHealthApplication;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.statement.DoubleCheckUserAgreementActivity;
import com.heytap.health.statement.UserAgreementActivity;
import com.heytap.health.statement.userset.UserRegionActivity;

/* loaded from: classes11.dex */
public class j63 {
    public static r2f a = new r2f();

    public static Intent b(Context context) {
        String strT = hnh.l().t("statement_region_key");
        if (TextUtils.isEmpty(strT)) {
            hnh.m(LaunchConstant.OOBE_NAME).D(LaunchConstant.IS_AGREE_PROTOCOL, false);
            f2b.c("ChooseRegionHelper", "choosePage | isOPPORoom is  , country is " + strT);
            Intent intent = new Intent(context, (Class<?>) UserRegionActivity.class);
            intent.putExtra("type", 4);
            return intent;
        }
        boolean zH = hnh.m(LaunchConstant.OOBE_NAME).h(LaunchConstant.IS_AGREE_PROTOCOL, false);
        f2b.o("ChooseRegionHelper", "ChooseRegionHelper choosePage isAgreeProtocol = " + zH);
        if (zH) {
            return new Intent(context, (Class<?>) UserAgreementActivity.class);
        }
        boolean zIsLogin = bm.a().isLogin();
        f2b.o("ChooseRegionHelper", "ChooseRegionHelper choosePage isLogin = " + zIsLogin);
        f2b.o("ChooseRegionHelper", "ChooseRegionHelper choosePage ");
        Intent intentF = f(context, zIsLogin);
        if (intentF != null) {
            return intentF;
        }
        Intent intent2 = new Intent(context, (Class<?>) UserRegionActivity.class);
        intent2.putExtra("type", 1);
        return intent2;
    }

    public static boolean c(Context context) {
        f2b.o("ChooseRegionHelper", "ChooseRegionHelper doubleCheck ");
        String strA = nl0.a(SportHealthApplication.b().getApplicationContext());
        f2b.c("ChooseRegionHelper", "ChooseRegionHelper doubleCheck country = " + strA);
        String strG = g();
        if (TextUtils.isEmpty(strA)) {
            f2b.c("ChooseRegionHelper", "ChooseRegionHelper doubleCheck country is empty!");
            if (TextUtils.isEmpty(strG)) {
                j();
                return true;
            }
            i(context);
            return false;
        }
        RegionUtils.AccountRegion accountRegionA = RegionUtils.a(strA);
        RegionUtils.AccountRegion accountRegion = RegionUtils.AccountRegion.IN;
        f2b.c("ChooseRegionHelper", "ChooseRegionHelper doubleCheck currentStatementRegion = " + strG + " allINRegion=" + (accountRegionA == accountRegion && RegionUtils.a(strG) == accountRegion));
        if (RegionUtils.b(strA, strG)) {
            j();
            f2b.v("ChooseRegionHelper", "ChooseRegionHelper doubleCheck the country value is the same!");
            return true;
        }
        f2b.o("ChooseRegionHelper", "ChooseRegionHelper doubleCheck need show statementdialog again!");
        i(context);
        k(strA);
        return false;
    }

    public static boolean d(Context context) {
        boolean zH = hnh.l().h("has_double_check_passed", false);
        boolean zIsLogin = bm.a().isLogin();
        f2b.o("ChooseRegionHelper", "doubleCheckStatementRegion | login=" + zIsLogin + " hasDoubleCheck is " + zH);
        if (zIsLogin) {
            return c(context);
        }
        f2b.o("ChooseRegionHelper", "ChooseRegionHelper doubleCheckStatementRegion is not login.");
        return true;
    }

    public static boolean e(Context context) {
        String strT = hnh.l().t("statement_region_key");
        if (!TextUtils.isEmpty(strT)) {
            return false;
        }
        hnh.m(LaunchConstant.OOBE_NAME).D(LaunchConstant.IS_AGREE_PROTOCOL, false);
        f2b.c("ChooseRegionHelper", "choosePage | isOPPORoom is  , country is " + strT);
        Intent intent = new Intent(context, (Class<?>) UserRegionActivity.class);
        intent.putExtra("type", 4);
        context.startActivity(intent);
        return true;
    }

    public static Intent f(Context context, boolean z) {
        if (!z) {
            return null;
        }
        f2b.o("ChooseRegionHelper", "getDoubleCheckIntent ChooseRegionHelper doubleCheck ");
        String strA = nl0.a(SportHealthApplication.b().getApplicationContext());
        String strG = g();
        f2b.o("ChooseRegionHelper", "getDoubleCheckIntent ChooseRegionHelper ,doubleCheck country = " + strA + ",currentStatementRegion=" + strG);
        if (TextUtils.isEmpty(strA)) {
            f2b.v("ChooseRegionHelper", "getDoubleCheckIntent ChooseRegionHelper doubleCheck country is empty!");
            if (!TextUtils.isEmpty(strG)) {
                return new Intent(context, (Class<?>) DoubleCheckUserAgreementActivity.class);
            }
            j();
            return null;
        }
        f2b.c("ChooseRegionHelper", "getDoubleCheckIntent ChooseRegionHelper doubleCheck currentStatementRegion = " + strG);
        if (!TextUtils.equals(strA, strG)) {
            f2b.o("ChooseRegionHelper", "getDoubleCheckIntent ChooseRegionHelper doubleCheck need show statementdialog again!");
            return new Intent(context, (Class<?>) DoubleCheckUserAgreementActivity.class);
        }
        j();
        f2b.v("ChooseRegionHelper", "getDoubleCheckIntent ChooseRegionHelper doubleCheck the country value is the same!");
        Intent intent = new Intent(context, (Class<?>) UserAgreementActivity.class);
        intent.putExtra("country_code", strA);
        intent.putExtra("type", 3);
        return intent;
    }

    public static String g() {
        return hnh.l().t("statement_region_key");
    }

    public static void h(Activity activity, String str) {
        String strG = g();
        f2b.c("ChooseRegionHelper", "showSwitchCountryIfNeed() called with: activity = [" + activity + "], country = [" + str + "], statementCountry is " + strG);
        if (!str.equalsIgnoreCase(strG)) {
            a.r(activity, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.i63
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
        }
        j();
        k(str);
    }

    public static void i(Context context) {
        f2b.o("ChooseRegionHelper", "startDoubleCheckActivity");
        hnh.m(LaunchConstant.OOBE_NAME).D(LaunchConstant.IS_AGREE_PROTOCOL, false);
        Intent intent = new Intent(context, (Class<?>) DoubleCheckUserAgreementActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public static void j() {
        hnh.l().D("has_double_check_passed", true);
        f2b.c("ChooseRegionHelper", "updateDoubleCheckFlag() called");
    }

    public static void k(String str) {
        f2b.c("ChooseRegionHelper", "updateSpValue country is " + str);
        hnh.l().B("statement_region_key", str);
    }
}
