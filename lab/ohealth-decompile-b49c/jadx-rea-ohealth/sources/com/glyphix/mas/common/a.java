package com.glyphix.mas.common;

import android.content.Context;
import android.location.LocationManager;
import androidx.camera.video.AudioStats;
import androidx.core.app.NotificationCompat;
import com.glyphix.mas.common.GlyphixLocationProvider;
import com.glyphix.mas.utils.GxLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class a {
    public static Context a;
    private static GlyphixLocationProvider b;

    private static String a(GlyphixLocationProvider.GxLocation gxLocation) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", gxLocation.getCode());
            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, gxLocation.getMsg());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("longitude", gxLocation.getLongitude());
            jSONObject2.put("latitude", gxLocation.getLatitude());
            jSONObject2.put("coordType", gxLocation.getCoordType());
            jSONObject.put("data", jSONObject2.toString());
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "{\"code\": 1100, \"msg\": \"unknown  error\", \"data\": \"{\"longitude\": 0, \"latitude\": 0, \"coordType\": \"unknown\"}\"}";
        }
    }

    private static String b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        if (b == null) {
            jSONObject2.put("code", GlyphixLocationProvider.LocationCode.PROVIDER_DISABLE);
            jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, "Not set location provider");
            return jSONObject2.toString();
        }
        if (a()) {
            return a(b.getLocation(jSONObject.has("appId") ? jSONObject.getString("appId") : "", jSONObject.has("mode") ? jSONObject.getString("mode") : "", jSONObject.has("timeout") ? Integer.valueOf(jSONObject.getInt("timeout")) : 7000));
        }
        return a(new GlyphixLocationProvider.GxLocation(GlyphixLocationProvider.LocationCode.PROVIDER_DISABLE, "location provider disable"));
    }

    private static String c(JSONObject jSONObject) {
        if (b == null) {
            return a(new GlyphixLocationProvider.GxLocation(GlyphixLocationProvider.LocationCode.PROVIDER_DISABLE, "Not set location provider"));
        }
        if (!a()) {
            return a(new GlyphixLocationProvider.GxLocation(GlyphixLocationProvider.LocationCode.PROVIDER_DISABLE, "location provider disable"));
        }
        String string = jSONObject.has("appId") ? jSONObject.getString("appId") : "";
        String string2 = jSONObject.has("mode") ? jSONObject.getString("mode") : "";
        GxLogger.getInstance().info("start request location");
        GlyphixLocationProvider.LocationCode locationCodeRegisterListen = b.registerListen(string, string2);
        return a(new GlyphixLocationProvider.GxLocation(locationCodeRegisterListen, locationCodeRegisterListen.getMsg()));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(JSONObject jSONObject) throws JSONException {
        char c;
        try {
            GxLogger.getInstance().info("location params", jSONObject.toString());
            String string = jSONObject.getString("type");
            int iHashCode = string.hashCode();
            if (iHashCode != 514841930) {
                if (iHashCode != 583281361) {
                    c = (iHashCode == 1095692943 && string.equals("request")) ? (char) 0 : (char) 65535;
                } else if (string.equals("unsubscribe")) {
                    c = 2;
                }
            } else if (string.equals("subscribe")) {
                c = 1;
            }
            return c != 0 ? c != 1 ? c != 2 ? "{\"code\": 1101, \"msg\": \"unknown request type\"}" : b() : c(jSONObject) : b(jSONObject);
        } catch (JSONException e) {
            return "{\"code\": 1100, \"msg\": \"" + e.toString() + "\", \"data\": {\"longitude\": 0, \"latitude\": 0, \"coordType\": \"unknown\"}}";
        }
    }

    private static String b() throws JSONException {
        if (b == null) {
            GlyphixLocationProvider.GxLocation gxLocation = new GlyphixLocationProvider.GxLocation(GlyphixLocationProvider.LocationCode.PROVIDER_DISABLE, "Not set location provider");
            b.sendLocationToDevice(AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, "", GlyphixLocationProvider.LocationCode.UNKNOWN_ERROR);
            return a(gxLocation);
        }
        GxLogger.getInstance().info("stop request location");
        GlyphixLocationProvider.LocationCode locationCodeUnregisterListen = b.unregisterListen();
        return a(new GlyphixLocationProvider.GxLocation(locationCodeUnregisterListen, locationCodeUnregisterListen.getMsg()));
    }

    public static void c() {
        GlyphixLocationProvider glyphixLocationProvider = b;
        if (glyphixLocationProvider != null) {
            glyphixLocationProvider.unregisterListen();
        }
    }

    public static boolean a() {
        LocationManager locationManager = (LocationManager) a.getSystemService("location");
        if (locationManager == null) {
            return false;
        }
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    public static void a(GlyphixLocationProvider glyphixLocationProvider) {
        b = glyphixLocationProvider;
    }
}
