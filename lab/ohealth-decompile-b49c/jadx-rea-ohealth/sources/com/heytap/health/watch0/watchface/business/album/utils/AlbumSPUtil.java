package com.heytap.health.watch0.watchface.business.album.utils;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch0.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch0.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import com.oplus.aiunit.vision.dnh;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.vfl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumSPUtil {
    public static int a(Context context, ImageItem imageItem, vfl vflVar) {
        List<ImageItem> listH = h(context, vflVar);
        listH.add(imageItem);
        m(context, listH, vflVar);
        return listH.size();
    }

    public static int b(Context context, ImageItem imageItem, vfl vflVar) {
        List<ImageItem> listI = i(context, vflVar);
        listI.add(imageItem);
        n(context, listI, vflVar);
        return listI.size();
    }

    public static boolean c(Context context, vfl vflVar) {
        return TextUtils.equals(dnh.g(context, vflVar.t(), "tag_album_current"), ConfigHolder.CUSTOM_ALBUM);
    }

    public static boolean d(com.heytap.health.watch0.watchface.datamanager.common.ConfigHolder configHolder) {
        int currentStyleIndex;
        String albumWfUnique = configHolder.getAlbumWfUnique();
        Iterator<BaseWatchFaceBean> it = rnp.j().f().iterator();
        while (true) {
            if (!it.hasNext()) {
                currentStyleIndex = 0;
                break;
            }
            BaseWatchFaceBean next = it.next();
            if (TextUtils.equals(next.getWfUnique(), albumWfUnique)) {
                currentStyleIndex = next.getCurrentStyleIndex();
                break;
            }
        }
        return currentStyleIndex == 0;
    }

    public static void e(Context context, vfl vflVar) {
        n(context, null, vflVar);
    }

    public static void f(Context context, List<ImageItem> list, vfl vflVar) {
        List<ImageItem> listH = h(context, vflVar);
        listH.removeAll(list);
        m(context, listH, vflVar);
    }

    public static List<ImageItem> g(Context context, String str, vfl vflVar) {
        ArrayList arrayList = new ArrayList();
        String strA = dnh.a(context, vflVar.t(), str);
        if (!TextUtils.isEmpty(strA)) {
            try {
                return (List) new Gson().fromJson(strA, new TypeToken<List<ImageItem>>() { // from class: com.heytap.health.watch0.watchface.business.album.utils.AlbumSPUtil.1
                }.getType());
            } catch (Exception e) {
                hnp.g("AlbumSPUtil", "[getImageItems] json error" + e.getMessage());
            }
        }
        return arrayList;
    }

    public static List<ImageItem> h(Context context, vfl vflVar) {
        return g(context, "tag_album_custom_selected_photos", vflVar);
    }

    public static List<ImageItem> i(Context context, vfl vflVar) {
        return g(context, "tag_album_memory_selected_photos", vflVar);
    }

    public static AlbumItem j(Context context, vfl vflVar) {
        String strA = dnh.a(context, vflVar.t(), "tag_album_memory_item_flag");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        try {
            return (AlbumItem) new Gson().fromJson(strA, AlbumItem.class);
        } catch (Exception e) {
            hnp.g("AlbumSPUtil", "[getSelectedMemoryAlbumInfo] json error" + e.getMessage());
            return null;
        }
    }

    public static void k(Context context, String str, vfl vflVar) {
        dnh.n(context, vflVar.t(), "tag_album_current", str);
    }

    public static void l(Context context, String str, List<ImageItem> list, vfl vflVar) {
        String strT = vflVar.t();
        if (list == null || list.size() == 0) {
            dnh.k(context, strT, str, "");
        } else {
            dnh.k(context, strT, str, new Gson().toJson(list));
        }
    }

    public static void m(Context context, List<ImageItem> list, vfl vflVar) {
        l(context, "tag_album_custom_selected_photos", list, vflVar);
    }

    public static void n(Context context, List<ImageItem> list, vfl vflVar) {
        l(context, "tag_album_memory_selected_photos", list, vflVar);
    }

    public static void o(Context context, long j, vfl vflVar) {
        dnh.l(context, vflVar.t(), "tag_album_memory_transmit_time", j);
    }

    public static void p(Context context, AlbumItem albumItem, vfl vflVar) {
        String strT = vflVar.t();
        if (albumItem != null) {
            dnh.k(context, strT, "tag_album_memory_item_flag", new Gson().toJson(albumItem));
        } else {
            dnh.k(context, strT, "tag_album_memory_item_flag", "");
        }
    }
}
