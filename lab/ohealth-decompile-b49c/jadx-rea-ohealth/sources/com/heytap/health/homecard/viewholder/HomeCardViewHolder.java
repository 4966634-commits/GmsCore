package com.heytap.health.homecard.viewholder;

import android.view.View;
import androidx.annotation.NonNull;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.main.card.common.HealthBaseCard;

/* loaded from: classes10.dex */
public class HomeCardViewHolder extends MultiLayoutAdapter.GeneralViewHolder {
    public HealthBaseCard i;

    public HomeCardViewHolder(@NonNull View view) {
        super(view);
    }

    public HomeCardDataEnum$CardUiMode G() {
        HealthBaseCard healthBaseCard = this.i;
        return healthBaseCard != null ? healthBaseCard.f() : HomeCardDataEnum$CardUiMode.NOT_VALID_DATA;
    }

    public HealthBaseCard H() {
        return this.i;
    }

    public void I(HealthBaseCard healthBaseCard) {
        this.i = healthBaseCard;
    }
}
