package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.main.card.common.HealthBaseCard;

/* loaded from: classes10.dex */
public abstract class gt8 extends HealthBaseCard {
    public int y;
    public long z;

    public gt8(@NonNull FragmentActivity fragmentActivity, MultiLayoutAdapter multiLayoutAdapter) {
        super(fragmentActivity, multiLayoutAdapter);
        this.y = 0;
    }

    public boolean B() {
        return true;
    }

    public boolean C() {
        return wv8.a.m(this.x, System.currentTimeMillis()) > 0;
    }

    public void D() {
        this.z = System.currentTimeMillis();
    }
}
