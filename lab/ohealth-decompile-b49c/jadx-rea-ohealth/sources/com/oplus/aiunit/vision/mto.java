package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch0.watchface.datamanager.rswatch.bean.DialOnlineBean;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class mto {
    public static boolean a(DialOnlineBean dialOnlineBean) {
        if (dialOnlineBean == null) {
            return false;
        }
        List<BaseWatchFaceBean> listF = rnp.j().f();
        String dialKey = dialOnlineBean.getDialKey();
        if (listF != null) {
            Iterator<BaseWatchFaceBean> it = listF.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().getWfUnique(), dialKey)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b(String str) {
        Iterator<BaseWatchFaceBean> it = rnp.j().f().iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().getWfUnique(), str)) {
                return true;
            }
        }
        return false;
    }
}
