package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.autofill.HintConstants;
import com.google.gson.JsonObject;

/* loaded from: classes12.dex */
public class lp5 extends l6a {
    public String a = "";
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "";
    public String f = HintConstants.AUTOFILL_HINT_PHONE;

    public static double d(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getDefaultDisplay().getRealMetrics(new DisplayMetrics());
        return Math.sqrt(Math.pow(r0.widthPixels, 2.0d) + Math.pow(r0.heightPixels, 2.0d)) / r0.densityDpi;
    }

    public static int e(Context context) {
        return context.getResources().getConfiguration().screenLayout & 192;
    }

    @Override // com.oplus.aiunit.vision.l6a
    public boolean b(Context context) {
        g(context);
        i(context);
        k(context);
        f(context);
        h(context);
        j(context);
        return false;
    }

    @Override // com.oplus.aiunit.vision.l6a
    public void c(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("buildID", this.a);
        jsonObject2.addProperty("model", this.b);
        jsonObject2.addProperty("product", this.c);
        jsonObject2.addProperty("brand", this.d);
        jsonObject2.addProperty("hwName", this.e);
        jsonObject2.addProperty("platform", this.f);
        jsonObject.add("DevInfo", jsonObject2);
    }

    public final void f(Context context) {
        this.d = Build.BRAND;
    }

    public final void g(Context context) {
        this.a = Build.getRadioVersion();
    }

    public final void h(Context context) {
        this.e = Build.HARDWARE;
    }

    public void i(Context context) {
        this.b = Build.MODEL;
    }

    public final void j(Context context) {
        double d = d(context);
        int iE = e(context);
        boolean z = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra("plugged", -1) == 1;
        if (d >= 10.0d && iE > 3 && z) {
            this.f = "TV";
        } else if (d <= 2.5d) {
            this.f = "watch";
        } else {
            this.f = HintConstants.AUTOFILL_HINT_PHONE;
        }
    }

    public final void k(Context context) {
        this.c = Build.PRODUCT;
    }
}
