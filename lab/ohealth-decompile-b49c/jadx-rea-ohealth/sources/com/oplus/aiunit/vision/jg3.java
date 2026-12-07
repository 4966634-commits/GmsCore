package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.core.widget.charts.data.HealthGradientColor;

/* loaded from: classes10.dex */
public final class jg3 {
    public final Context a;
    public final boolean b = false;

    public jg3(Context context) {
        this.a = context;
    }

    public int a() {
        return this.b ? this.a.getResources().getColor(com.heytap.health.health_base.R$color.health_daily_activity_activity_frequency_one_plus, null) : this.a.getResources().getColor(com.heytap.health.health_base.R$color.health_daily_activity_activity_frequency_OPlus, null);
    }

    public HealthGradientColor b() {
        if (this.b) {
            return new HealthGradientColor(this.a.getColor(com.heytap.health.daily.R$color.health_daily_activity_activity_frequency_gradient_start_one_plus), this.a.getColor(com.heytap.health.daily.R$color.health_daily_activity_activity_frequency_gradient_end_one_plus));
        }
        Context context = this.a;
        int i = com.heytap.health.health_base.R$color.health_daily_activity_activity_frequency_OPlus;
        return new HealthGradientColor(context.getColor(i), this.a.getColor(i));
    }

    public int c() {
        return this.b ? this.a.getResources().getColor(com.heytap.health.health_base.R$color.health_daily_activity_calories_one_plus, null) : this.a.getResources().getColor(com.heytap.health.health_base.R$color.health_daily_activity_calories_OPlus, null);
    }

    public HealthGradientColor d() {
        if (this.b) {
            return new HealthGradientColor(this.a.getColor(com.heytap.health.daily.R$color.health_daily_activity_calories_gradient_start_one_plus), this.a.getColor(com.heytap.health.daily.R$color.health_daily_activity_calories_gradient_end_one_plus));
        }
        Context context = this.a;
        int i = com.heytap.health.health_base.R$color.health_daily_activity_calories_OPlus;
        return new HealthGradientColor(context.getColor(i), this.a.getColor(i));
    }

    public int e() {
        return this.b ? this.a.getResources().getColor(com.heytap.health.health_base.R$color.health_daily_activity_exercise_duration_one_plus, null) : this.a.getResources().getColor(com.heytap.health.health_base.R$color.health_daily_activity_exercise_duration_OPlus, null);
    }

    public HealthGradientColor f() {
        if (this.b) {
            return new HealthGradientColor(this.a.getColor(com.heytap.health.daily.R$color.health_daily_activity_exercise_duration_gradient_start_one_plus), this.a.getColor(com.heytap.health.daily.R$color.health_daily_activity_exercise_duration_gradient_end_one_plus));
        }
        Context context = this.a;
        int i = com.heytap.health.health_base.R$color.health_daily_activity_exercise_duration_OPlus;
        return new HealthGradientColor(context.getColor(i), this.a.getColor(i));
    }

    public int g() {
        return this.b ? this.a.getResources().getColor(com.heytap.health.health_base.R$color.health_daily_activity_step_one_plus, null) : this.a.getResources().getColor(com.heytap.health.health_base.R$color.health_daily_activity_step_OPlus, null);
    }

    public HealthGradientColor h() {
        if (this.b) {
            return new HealthGradientColor(this.a.getColor(com.heytap.health.daily.R$color.health_daily_activity_step_gradient_start_one_plus), this.a.getColor(com.heytap.health.daily.R$color.health_daily_activity_step_gradient_end_one_plus));
        }
        Context context = this.a;
        int i = com.heytap.health.health_base.R$color.health_daily_activity_step_OPlus;
        return new HealthGradientColor(context.getColor(i), this.a.getColor(i));
    }
}
