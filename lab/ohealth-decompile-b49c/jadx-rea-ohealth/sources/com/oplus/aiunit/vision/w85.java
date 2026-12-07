package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home.AlbumHomeActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.camera.OutfitsCameraActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.business.PaintCreationActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.page.WatchFaceStoreActivity;
import java.util.Arrays;
import java.util.Iterator;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class w85 {
    public static final String[] a = {"oaps"};

    public static String a(String str, int i, String str2) {
        if (str == null || str2 == null) {
            hnp.g("DeepLinkUtil", "[getBannerActionPageUrl] storeUrl == null || actionParam == null.");
            return null;
        }
        String strSubstring = str.substring(0, str.indexOf("#") + 1);
        if (i != 1) {
            if (i != 2) {
                switch (i) {
                    case 5:
                    case 7:
                    case 8:
                    case 9:
                        break;
                    case 6:
                        break;
                    default:
                        return null;
                }
            }
            return strSubstring + "/list?params=" + str2 + SmartXAxisRenderer.STR + "ppid=0&pcid=0&pp=0&ppic=0&pbid=0&stat=%7B%22pid%22%3A0%2C%22cid%22%3A0%2C%22pos%22%3A0%2C%22pic%22%3A0%2C%22bid%22%3A0%2C%22ppid%22%3Anull%2C%22pcid%22%3Anull%2C%22pp%22%3Anull%2C%22ppic%22%3Anull%2C%22pbid%22%3Anull%7D";
        }
        return strSubstring + "/detail/" + str2.substring(str2.indexOf(zzfjs.zzaO) + 1) + "?ppid=0&pcid=0&pp=0&ppic=0&pbid=0&stat=%7B%22pid%22%3A0%2C%22cid%22%3A0%2C%22pos%22%3A0%2C%22pic%22%3A0%2C%22bid%22%3A0%2C%22ppid%22%3Anull%2C%22pcid%22%3Anull%2C%22pp%22%3Anull%2C%22ppic%22%3Anull%2C%22pbid%22%3Anull%7D";
    }

    public static void b(Context context, u51 u51Var, String str, int i, String str2) {
        if (i == 3) {
            f(context, u51Var, str2);
        } else if (i != 4) {
            f(context, u51Var, a(str, i, str2));
        }
    }

    public static boolean c(Context context, Intent intent) {
        boolean z = false;
        if (context != null && intent != null) {
            try {
                if (context.getApplicationContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                    z = true;
                }
            } catch (Exception e) {
                hnp.b("DeepLinkUtil", "[isActivityExist] activity is not exist1" + e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[isActivityExist] intent=");
        sb.append(intent != null ? intent.toString() : AbstractJsonLexerKt.NULL);
        sb.append(",result=");
        sb.append(z);
        hnp.a("DeepLinkUtil", sb.toString());
        return z;
    }

    public static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator it = Arrays.asList(a).iterator();
        while (it.hasNext()) {
            if (str.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean e() {
        return xim.o() >= 11;
    }

    public static void f(Context context, u51 u51Var, String str) {
        if (str == null) {
            hnp.g("DeepLinkUtil", "[onBannerClick] not support banner skip!");
            return;
        }
        Intent intent = new Intent(context, (Class<?>) WatchFaceStoreActivity.class);
        intent.putExtra("bundle_device_info", u51Var.h().toByteArray());
        intent.putExtra("store_url", str);
        context.startActivity(intent);
    }

    public static void g(Context context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("oaps://theme/home"));
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public static void h(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            hnp.g("DeepLinkUtil", "[skipToLocalPage] context == null or uri = null. ");
            return;
        }
        str.getClass();
        switch (str) {
            case "healthap://app/path=403":
                AlbumHomeActivity.Kb(context);
                break;
            case "healthap://app/path=404":
                context.startActivity(new Intent(context, (Class<?>) OutfitsCameraActivity.class));
                break;
            case "healthap://app/path=406":
                context.startActivity(new Intent(context, (Class<?>) PaintCreationActivity.class));
                break;
            case "healthap://app/path=411":
                u51 u51VarG = onp.l().g();
                if (u51VarG != null) {
                    u1.c().a("/watch_face/main/VideoCustomActivity").withString("currentMac", u51VarG.i()).withByteArray("bundle_device_info", u51VarG.h().toByteArray()).navigation();
                    break;
                }
                break;
            case "healthap://app/path=417":
                u1.c().a("/watch_face/main/TemplateSelectActivity").navigation();
                break;
            default:
                hnp.g("DeepLinkUtil", "[skipToLocalPage] not support skip." + str);
                break;
        }
    }
}
