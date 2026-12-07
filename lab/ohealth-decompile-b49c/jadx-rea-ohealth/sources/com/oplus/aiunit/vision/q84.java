package com.oplus.aiunit.vision;

import android.content.Context;
import android.preference.PreferenceManager;
import com.airbnb.lottie.LottieAnimationView;

/* loaded from: classes7.dex */
public class q84 {
    public final Context a;
    public final LottieAnimationView b;
    public final rfc c;

    public q84(Context context, LottieAnimationView lottieAnimationView, rfc rfcVar) {
        this.a = context;
        this.b = lottieAnimationView;
        this.c = rfcVar;
    }

    public void a() {
        this.b.l();
    }

    public boolean b() {
        boolean z = PreferenceManager.getDefaultSharedPreferences(this.a).getBoolean(this.a.getString(com.heytap.sports.R$string.sports_key_switch_voice), true);
        if (z) {
            new w2l(this.c.f6()).E();
        }
        return z;
    }

    public void c(int i) {
        this.b.setVisibility(i);
    }
}
