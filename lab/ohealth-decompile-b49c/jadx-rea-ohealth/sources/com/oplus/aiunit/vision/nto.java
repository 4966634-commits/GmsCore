package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import java.util.List;

/* loaded from: classes2.dex */
public class nto {
    public static BaseWatchFaceBean a(u51 u51Var, String str) {
        return c(u51Var.k(), str);
    }

    public static BaseWatchFaceBean b(String str) {
        List<BaseWatchFaceBean> listI = onp.l().i();
        if (listI == null) {
            return null;
        }
        for (BaseWatchFaceBean baseWatchFaceBean : listI) {
            if (TextUtils.equals(baseWatchFaceBean.getWfUnique(), str)) {
                return baseWatchFaceBean;
            }
        }
        return null;
    }

    public static BaseWatchFaceBean c(List<BaseWatchFaceBean> list, String str) {
        hnp.a("WatchFaceFavoritesHelper", "[findWfBean] currentFavorites " + list);
        if (list == null) {
            return null;
        }
        for (BaseWatchFaceBean baseWatchFaceBean : list) {
            if (TextUtils.equals(baseWatchFaceBean.getWfUnique(), str)) {
                return baseWatchFaceBean;
            }
        }
        return null;
    }

    public static int d(String str) {
        ConfigHolder configHolderE = onp.l().g().e();
        if (TextUtils.equals(str, configHolderE.getAlbumWfUnique())) {
            return 4;
        }
        if (TextUtils.equals(str, configHolderE.getOutfitWfUnique())) {
            return 1;
        }
        if (TextUtils.equals(str, configHolderE.getHandPaintWfUnique())) {
            return 2;
        }
        if (TextUtils.equals(str, configHolderE.getClassicWfUnique())) {
            return 5;
        }
        if (TextUtils.equals(str, configHolderE.getWallpaperWfUnique())) {
            return 3;
        }
        if (TextUtils.equals(str, configHolderE.getAodWfUnique())) {
            return 6;
        }
        if (TextUtils.equals(str, configHolderE.getOmojiWfUnique())) {
            return 7;
        }
        return TextUtils.equals(str, configHolderE.getVideoWfUnique()) ? 8 : 0;
    }

    public static BaseWatchFaceBean e(List<BaseWatchFaceBean> list) {
        hnp.a("WatchFaceFavoritesHelper", "[getCurrent] currentFavorites " + list);
        if (list == null) {
            return null;
        }
        for (BaseWatchFaceBean baseWatchFaceBean : list) {
            if (baseWatchFaceBean.isCurrent()) {
                return baseWatchFaceBean;
            }
        }
        return null;
    }

    public static boolean f(String str) {
        return TextUtils.equals(str, onp.l().g().e().getAlbumWfUnique());
    }

    public static boolean g(String str) {
        return h(str, null);
    }

    public static boolean h(String str, String str2) {
        ConfigHolder configHolderE = onp.l().g().e();
        if (TextUtils.equals(str, configHolderE.getAlbumWfUnique()) || TextUtils.equals(str, configHolderE.getOutfitWfUnique()) || TextUtils.equals(str, configHolderE.getHandPaintWfUnique()) || TextUtils.equals(str, configHolderE.getClassicWfUnique()) || TextUtils.equals(str, configHolderE.getWallpaperWfUnique()) || TextUtils.equals(str, configHolderE.getAodWfUnique()) || TextUtils.equals(str, configHolderE.getOmojiWfUnique()) || TextUtils.equals(str, configHolderE.getVideoWfUnique())) {
            return true;
        }
        return !TextUtils.isEmpty(str2) && sz3.a.q(str2);
    }

    public static boolean i(String str) {
        return j(str, null);
    }

    public static boolean j(String str, String str2) {
        List<BaseWatchFaceBean> listI = onp.l().i();
        if (listI == null) {
            return false;
        }
        for (BaseWatchFaceBean baseWatchFaceBean : listI) {
            String wfUnique = baseWatchFaceBean.getWfUnique();
            String wfVersion = baseWatchFaceBean.getWfVersion();
            if (TextUtils.equals(wfUnique, str) && (TextUtils.isEmpty(str2) || TextUtils.equals(str2, wfVersion))) {
                return true;
            }
        }
        return false;
    }
}
