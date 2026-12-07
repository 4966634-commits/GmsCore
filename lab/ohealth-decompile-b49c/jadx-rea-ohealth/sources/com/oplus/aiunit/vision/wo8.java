package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.google.gson.JsonObject;
import com.heytap.accessory.connectivity.constant.ConnectConstant;
import com.heytap.sporthealth.blib.Consistents;
import java.lang.reflect.Field;
import java.util.Map;

/* loaded from: classes12.dex */
public class wo8 extends l6a {
    public String a;
    public int b;
    public String c;
    public String d;
    public String e;
    public String f;

    @Override // com.oplus.aiunit.vision.l6a
    public boolean b(Context context) {
        i(context);
        h(context);
        f(context);
        g(context);
        e(context);
        return false;
    }

    @Override // com.oplus.aiunit.vision.l6a
    public void c(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("screenSize", this.a);
        jsonObject2.addProperty("screenDpi", Integer.valueOf(this.b));
        jsonObject2.addProperty("cpuID", this.c);
        jsonObject2.addProperty("cpuType", this.d);
        jsonObject2.addProperty("btName", this.e);
        jsonObject2.addProperty("btMac", this.f);
        jsonObject.add("HardInfo", jsonObject2);
    }

    public final String d() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object objInvoke;
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            Field declaredField = defaultAdapter.getClass().getDeclaredField("mService");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(defaultAdapter);
            return (obj == null || (objInvoke = obj.getClass().getMethod("getAddress", null).invoke(obj, null)) == null || !(objInvoke instanceof String)) ? ConnectConstant.DEFAULT_WIFI_LOCAL_ADDRESS : (String) objInvoke;
        } catch (Exception e) {
            x1b.b(e.toString());
            return "ERR";
        }
    }

    public final void e(Context context) {
        if (context.getPackageManager().checkPermission("android.permission.BLUETOOTH", context.getPackageName()) != 0) {
            this.e = "NOP";
            return;
        }
        try {
            this.e = BluetoothAdapter.getDefaultAdapter().getName();
            this.f = d();
        } catch (Exception e) {
            x1b.b(e.toString());
            this.e = "ERR";
        }
    }

    public final void f(Context context) {
        String str;
        Map<String, String> mapB = k94.b();
        if (mapB != null) {
            str = mapB.get("Features") + Consistents.CONTACT_DOS + mapB.get("Processor") + Consistents.CONTACT_DOS + mapB.get("CPU architecture") + Consistents.CONTACT_DOS + mapB.get("Hardware") + Consistents.CONTACT_DOS + mapB.get("Serial");
        } else {
            str = "";
        }
        this.c = str;
    }

    public final void g(Context context) {
        this.d = wpl.a(Build.SUPPORTED_ABIS);
    }

    public final void h(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.b = displayMetrics != null ? displayMetrics.densityDpi : 0;
    }

    public final void i(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        this.a = displayMetrics.widthPixels + Consistents.CONTACT_DOS + displayMetrics.heightPixels;
    }
}
