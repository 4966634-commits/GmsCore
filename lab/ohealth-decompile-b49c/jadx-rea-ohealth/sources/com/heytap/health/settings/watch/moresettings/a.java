package com.heytap.health.settings.watch.moresettings;

import com.heytap.sporthealth.blib.weiget.CardViewBean;
import com.oplus.aiunit.vision.bd1;
import com.oplus.aiunit.vision.pf1;
import java.util.List;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: com.heytap.health.settings.watch.moresettings.a$a, reason: collision with other inner class name */
    public interface InterfaceC0381a extends bd1 {
        List<CardViewBean> N();

        void U();

        void j0(int i);

        void onDestroy();

        void v(String str);
    }

    public interface b extends pf1<InterfaceC0381a> {
        int F2();

        void v2(int i);
    }

    public static boolean a(String str, int i) {
        return i == 5 || i == 32;
    }
}
