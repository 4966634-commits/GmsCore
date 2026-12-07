package com.heytap.health.watch.watchface.business.album.utils;

import android.content.ComponentName;
import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.oplus.aiunit.vision.cvo;
import com.oplus.aiunit.vision.enh;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.hto;
import com.oplus.aiunit.vision.ufl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumSPUtil {
    public static void A(Context context, AlbumItem albumItem) {
        String strQ = hto.k().q();
        if (albumItem != null) {
            enh.m(context, strQ, "tag_album_memory_item_flag", new Gson().toJson(albumItem));
        } else {
            enh.m(context, strQ, "tag_album_memory_item_flag", "");
        }
    }

    public static void B(Context context, AlbumItem albumItem, ufl uflVar) {
        String strC = uflVar.C();
        if (albumItem != null) {
            enh.m(context, strC, "tag_album_memory_item_flag", new Gson().toJson(albumItem));
        } else {
            enh.m(context, strC, "tag_album_memory_item_flag", "");
        }
    }

    public static int a(Context context, ImageItem imageItem) {
        List<ImageItem> listL = l(context);
        listL.add(imageItem);
        v(context, listL);
        return listL.size();
    }

    public static int b(Context context, ImageItem imageItem, ufl uflVar) {
        List<ImageItem> listM = m(context, uflVar);
        if (!listM.contains(imageItem)) {
            listM.add(imageItem);
        }
        w(context, listM, uflVar);
        return listM.size();
    }

    public static int c(Context context, ImageItem imageItem) {
        List<ImageItem> listN = n(context);
        listN.add(imageItem);
        x(context, listN);
        return listN.size();
    }

    public static boolean d(Context context) {
        return TextUtils.equals(enh.g(context, hto.k().q(), "tag_album_current"), ConfigHolder.CUSTOM_ALBUM);
    }

    public static boolean e() {
        int currentStyleIndex;
        List<WatchFaceBean> listP = hto.k().p();
        ComponentName componentNameB = cvo.b(hto.k().h());
        if (componentNameB == null) {
            return true;
        }
        Iterator<WatchFaceBean> it = listP.iterator();
        while (true) {
            if (!it.hasNext()) {
                currentStyleIndex = 0;
                break;
            }
            WatchFaceBean next = it.next();
            if (TextUtils.equals(componentNameB.getPackageName(), next.getPackageName()) && TextUtils.equals(componentNameB.getClassName(), next.getServiceName())) {
                currentStyleIndex = next.getCurrentStyleIndex();
                break;
            }
        }
        return currentStyleIndex == 0;
    }

    public static void f(Context context) {
        x(context, null);
    }

    public static void g(Context context, ufl uflVar) {
        y(context, null, uflVar);
    }

    public static void h(Context context, List<ImageItem> list) {
        List<ImageItem> listL = l(context);
        listL.removeAll(list);
        v(context, listL);
    }

    public static void i(Context context, List<ImageItem> list, ufl uflVar) {
        List<ImageItem> listM = m(context, uflVar);
        listM.removeAll(list);
        w(context, listM, uflVar);
    }

    public static List<ImageItem> j(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        String strB = enh.b(context, hto.k().q(), str);
        if (!TextUtils.isEmpty(strB)) {
            try {
                return (List) new Gson().fromJson(strB, new TypeToken<List<ImageItem>>() { // from class: com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil.2
                }.getType());
            } catch (Exception e) {
                f2b.c("AlbumSPUtil", "[getImageItems] json error" + e.getMessage());
            }
        }
        return arrayList;
    }

    public static List<ImageItem> k(Context context, String str, ufl uflVar) {
        ArrayList arrayList = new ArrayList();
        if (uflVar == null) {
            hnp.g("AlbumSPUtil", "getImageItems storeHelper is null.");
            return arrayList;
        }
        String strB = enh.b(context, uflVar.C(), str);
        if (!TextUtils.isEmpty(strB)) {
            try {
                return (List) new Gson().fromJson(strB, new TypeToken<List<ImageItem>>() { // from class: com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil.1
                }.getType());
            } catch (Exception e) {
                hnp.g("AlbumSPUtil", "[getImageItems] json error" + e.getMessage());
            }
        }
        return arrayList;
    }

    public static List<ImageItem> l(Context context) {
        return j(context, "tag_album_custom_selected_photos");
    }

    public static List<ImageItem> m(Context context, ufl uflVar) {
        return k(context, "tag_album_custom_selected_photos", uflVar);
    }

    public static List<ImageItem> n(Context context) {
        return j(context, "tag_album_memory_selected_photos");
    }

    public static List<ImageItem> o(Context context, ufl uflVar) {
        return k(context, "tag_album_memory_selected_photos", uflVar);
    }

    public static AlbumItem p(Context context) {
        String strB = enh.b(context, hto.k().q(), "tag_album_memory_item_flag");
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        try {
            return (AlbumItem) new Gson().fromJson(strB, AlbumItem.class);
        } catch (Exception e) {
            f2b.c("AlbumSPUtil", "[getSelectedMemoryAlbumInfo] json error" + e.getMessage());
            return null;
        }
    }

    public static AlbumItem q(Context context, ufl uflVar) {
        String strB = enh.b(context, uflVar.C(), "tag_album_memory_item_flag");
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        try {
            return (AlbumItem) new Gson().fromJson(strB, AlbumItem.class);
        } catch (Exception e) {
            hnp.g("AlbumSPUtil", "[getSelectedMemoryAlbumInfo] json error" + e.getMessage());
            return null;
        }
    }

    public static void r(Context context, String str) {
        enh.o(context, hto.k().q(), "tag_album_current", str);
    }

    public static void s(Context context, String str, ufl uflVar) {
        enh.o(context, uflVar.C(), "tag_album_current", str);
    }

    public static void t(Context context, String str, List<ImageItem> list) {
        String strQ = hto.k().q();
        if (list == null || list.size() == 0) {
            enh.m(context, strQ, str, "");
        } else {
            enh.m(context, strQ, str, new Gson().toJson(list));
        }
    }

    public static void u(Context context, String str, List<ImageItem> list, ufl uflVar) {
        String strC = uflVar.C();
        if (list == null || list.size() == 0) {
            enh.m(context, strC, str, "");
        } else {
            enh.m(context, strC, str, new Gson().toJson(list));
        }
    }

    public static void v(Context context, List<ImageItem> list) {
        t(context, "tag_album_custom_selected_photos", list);
    }

    public static void w(Context context, List<ImageItem> list, ufl uflVar) {
        u(context, "tag_album_custom_selected_photos", list, uflVar);
    }

    public static void x(Context context, List<ImageItem> list) {
        t(context, "tag_album_memory_selected_photos", list);
    }

    public static void y(Context context, List<ImageItem> list, ufl uflVar) {
        u(context, "tag_album_memory_selected_photos", list, uflVar);
    }

    public static void z(Context context, long j) {
        enh.n(context, hto.k().q(), "tag_album_memory_transmit_time", j);
    }
}
