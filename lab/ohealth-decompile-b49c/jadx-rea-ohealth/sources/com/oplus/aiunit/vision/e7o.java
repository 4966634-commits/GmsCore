package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.main.MainActivity;
import com.heytap.health.sport.IWatchSportAutoJumpService;
import java.io.IOException;

/* loaded from: classes11.dex */
public class e7o {
    public static final String a = "e7o";

    public static void a() {
        g(c() | 1);
    }

    public static void b() {
        g(c() | 2);
    }

    public static int c() {
        String ssoid = bm.a().getSsoid();
        try {
            ssoid = u1q.c(ssoid);
        } catch (IOException e) {
            f2b.g(a, e.getMessage());
        }
        return hnh.m(LaunchConstant.OOBE_NAME).p(LaunchConstant.USER_INFO_GUIDE_FLAG + ssoid, 0);
    }

    public static boolean d(int i) {
        return e(i) && f(i);
    }

    public static boolean e(int i) {
        return (i & 1) == 1;
    }

    public static boolean f(int i) {
        return (i & 2) == 2;
    }

    public static void g(int i) {
        String ssoid = bm.a().getSsoid();
        try {
            ssoid = u1q.c(ssoid);
        } catch (IOException e) {
            f2b.g(a, e.getMessage());
        }
        hnh.m(LaunchConstant.OOBE_NAME).z(LaunchConstant.USER_INFO_GUIDE_FLAG + ssoid, i);
    }

    public static void h(Context context) {
        String str = a;
        f2b.o(str, "startNextConfigurationPage");
        if (j63.d(context)) {
            int iC = c();
            f2b.o(str, "startNextConfigurationPage | flag=" + iC);
            d(iC);
            hnh.l().D(LaunchConstant.IS_OOBE_FINISH, true);
            Intent intent = new Intent(context, (Class<?>) MainActivity.class);
            intent.addFlags(67108864);
            intent.addFlags(268435456);
            if (context instanceof Activity) {
                IWatchSportAutoJumpService iWatchSportAutoJumpService = (IWatchSportAutoJumpService) u1.c().g(IWatchSportAutoJumpService.class);
                intent.putExtra("need_jump_record_details", iWatchSportAutoJumpService != null && iWatchSportAutoJumpService.D0(((Activity) context).getIntent()));
            }
            context.startActivity(intent);
        }
    }
}
