package com.oplus.aiunit.vision;

import com.alibaba.android.arouter.facade.Postcard;
import com.heytap.health.sport.model.MovingGoal;

/* loaded from: classes11.dex */
public final class ifc {
    public static void a() {
        MovingGoal movingGoal = (MovingGoal) nk8.a(hnh.l().t("user_moving_goal"), MovingGoal.class);
        Postcard postcardA = u1.c().a("/sports/MovingActivity");
        if (movingGoal != null) {
            postcardA.withParcelable("EXTRA_KEY_MOVEMENT_GOAL", movingGoal);
        }
        postcardA.navigation();
    }
}
