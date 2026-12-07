package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.homecard.constant.HomeCardDataEnum$CardUiMode;
import com.heytap.health.homecard.constant.HomeCardDataEnum$DataType;
import com.heytap.health.homecard.constant.HomeCardDataEnum$TextOneSpanStyle;
import com.heytap.health.main.card.common.HealthBaseCard;

/* loaded from: classes10.dex */
public class g7n extends HealthBaseCard {
    public HomeCardDataEnum$TextOneSpanStyle y;
    public String z;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[HomeCardDataEnum$TextOneSpanStyle.values().length];
            a = iArr;
            try {
                iArr[HomeCardDataEnum$TextOneSpanStyle.TITLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[HomeCardDataEnum$TextOneSpanStyle.SECOND_TITLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[HomeCardDataEnum$TextOneSpanStyle.TIPS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[HomeCardDataEnum$TextOneSpanStyle.CONTENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[HomeCardDataEnum$TextOneSpanStyle.SECOND_CONTENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public g7n() {
        super(null, null);
        this.y = HomeCardDataEnum$TextOneSpanStyle.TITLE;
    }

    public HomeCardDataEnum$TextOneSpanStyle B() {
        return this.y;
    }

    public void C(HomeCardDataEnum$TextOneSpanStyle homeCardDataEnum$TextOneSpanStyle) {
        this.y = homeCardDataEnum$TextOneSpanStyle;
    }

    public g7n D(String str) {
        this.z = str;
        return this;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard, com.oplus.aiunit.vision.hkc
    public int a() {
        int i = a.a[this.y.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? com.heytap.health.health.impl.R$layout.health_viewholder_data_text_one_span_title : com.heytap.health.health.impl.R$layout.health_viewholder_data_text_one_span_second_no_data_content : com.heytap.health.health.impl.R$layout.health_viewholder_data_text_one_span_no_data_content : com.heytap.health.health.impl.R$layout.health_viewholder_data_text_one_span_drag_tips : com.heytap.health.health.impl.R$layout.health_viewholder_data_text_one_span_second_title : com.heytap.health.health.impl.R$layout.health_viewholder_data_text_one_span_title;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard, com.oplus.aiunit.vision.hkc
    public void b(RecyclerView.ViewHolder viewHolder, int i, Context context) {
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$DataType i() {
        return HomeCardDataEnum$DataType.NOT_VALID_DATA;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public HomeCardDataEnum$CardUiMode l() {
        return HomeCardDataEnum$CardUiMode.TEXT_ONE_LINE;
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void p(RecyclerView.ViewHolder viewHolder, int i, Context context) {
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void q() {
    }

    @Override // com.heytap.health.main.card.common.HealthBaseCard
    public void v(Context context) {
    }

    public g7n(HomeCardDataEnum$TextOneSpanStyle homeCardDataEnum$TextOneSpanStyle) {
        super(null, null);
        HomeCardDataEnum$TextOneSpanStyle homeCardDataEnum$TextOneSpanStyle2 = HomeCardDataEnum$TextOneSpanStyle.TITLE;
        this.y = homeCardDataEnum$TextOneSpanStyle;
    }
}
