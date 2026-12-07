package com.oplus.aiunit.vision;

import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.adapter.MultiLayoutAdapter;
import com.heytap.health.homecard.recycle.CardSerializeHelper;
import com.heytap.health.main.card.CervicalSpineCard;
import com.heytap.health.main.card.DailyConsumptionCard;
import com.heytap.health.main.card.MenstrualPeriodCard;
import com.heytap.health.main.card.StepCard;
import com.heytap.health.main.card.common.HealthBaseCard;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/* loaded from: classes10.dex */
public class at8 {
    public BaseFragment b;
    public MultiLayoutAdapter c;
    public final String a = "HealthCardViewV2";
    public List<HealthBaseCard> d = new ArrayList();

    public at8(BaseFragment baseFragment, MultiLayoutAdapter multiLayoutAdapter) {
        this.b = baseFragment;
        this.c = multiLayoutAdapter;
        c();
    }

    public List<HealthBaseCard> b() {
        this.d.clear();
        CardSerializeHelper.e(HealthBaseCard.CardMode.COMMON, this.b.requireActivity(), this.c).forEach(new Consumer() { // from class: com.oplus.aiunit.vision.zs8
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.i.d((HealthBaseCard) obj);
            }
        });
        return this.d;
    }

    public void c() {
    }

    public final /* synthetic */ void d(HealthBaseCard healthBaseCard) {
        if (healthBaseCard.f().followed) {
            this.d.add(healthBaseCard);
        }
    }

    public void e(int... iArr) {
        for (int i : iArr) {
            f2b.o("HealthCardViewV2", "refreshCardView:" + i);
            for (HealthBaseCard healthBaseCard : this.d) {
                if (i == 0) {
                    healthBaseCard.P();
                } else if (i == 2) {
                    if (healthBaseCard instanceof akk) {
                        healthBaseCard.P();
                    }
                } else if (i == 3) {
                    if ((healthBaseCard instanceof vq4) || (healthBaseCard instanceof StepCard) || (healthBaseCard instanceof DailyConsumptionCard)) {
                        healthBaseCard.P();
                    }
                } else if (i == 4) {
                    if (healthBaseCard instanceof x29) {
                        healthBaseCard.P();
                    }
                } else if (i == 5) {
                    if (healthBaseCard instanceof tvi) {
                        healthBaseCard.P();
                    }
                } else if (i == 6) {
                    if (healthBaseCard instanceof gvj) {
                        healthBaseCard.P();
                    }
                } else if (i == 15) {
                    if (healthBaseCard instanceof csg) {
                        healthBaseCard.P();
                    }
                } else if (i == 9) {
                    if (healthBaseCard instanceof hil) {
                        healthBaseCard.P();
                    }
                } else if (i == 17) {
                    if (healthBaseCard instanceof CervicalSpineCard) {
                        healthBaseCard.P();
                    }
                } else if (i == 1) {
                    if (healthBaseCard instanceof DailyConsumptionCard) {
                        healthBaseCard.P();
                    }
                } else if (i == 20) {
                    if (healthBaseCard instanceof rwp) {
                        healthBaseCard.P();
                    }
                } else if (i == 16) {
                    if (healthBaseCard instanceof iy2) {
                        healthBaseCard.P();
                    }
                } else if (i == 21) {
                    if (healthBaseCard instanceof an8) {
                        healthBaseCard.P();
                    }
                } else if (i == 22) {
                    if (healthBaseCard instanceof MenstrualPeriodCard) {
                        healthBaseCard.P();
                    }
                } else if (i == 23 && "com.oplus.aiunit.vision.wtl".equals(healthBaseCard.getClass().getName())) {
                    healthBaseCard.P();
                }
            }
        }
    }
}
