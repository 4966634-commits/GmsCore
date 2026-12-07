package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.oplus.aiunit.vision.gse;
import com.support.preference.R$attr;
import com.support.preference.R$id;
import com.support.preference.R$style;

/* loaded from: classes9.dex */
public class COUIMarkWithDividerPreference extends COUIMarkPreference {
    public LinearLayout v;
    public LinearLayout w;
    public e x;
    public gse.c y;
    public gse z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (COUIMarkWithDividerPreference.this.x != null) {
                COUIMarkWithDividerPreference.this.x.a();
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            COUIMarkWithDividerPreference.super.onClick();
        }
    }

    public class c implements gse.c {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.gse.c
        public void a(View view, int i, int i2) {
            COUIMarkWithDividerPreference.this.y.a(view, i, i2);
            if (COUIMarkWithDividerPreference.this.v == null || COUIMarkWithDividerPreference.this.x == null) {
                return;
            }
            COUIMarkWithDividerPreference.this.x.a();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (COUIMarkWithDividerPreference.this.x != null) {
                COUIMarkWithDividerPreference.this.x.a();
            }
        }
    }

    public interface e {
        void a();
    }

    public COUIMarkWithDividerPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    private void k() {
        if (this.v == null || this.y == null) {
            return;
        }
        l();
        gse gseVar = new gse(this.v, new c());
        this.z = gseVar;
        gseVar.d();
    }

    public void l() {
        gse gseVar = this.z;
        if (gseVar != null) {
            gseVar.e();
            this.z = null;
        }
        LinearLayout linearLayout = this.v;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new d());
        }
    }

    @Override // com.coui.appcompat.preference.COUIMarkPreference, androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        LinearLayout linearLayout = (LinearLayout) preferenceViewHolder.itemView.findViewById(R$id.main_layout);
        this.v = linearLayout;
        View view = preferenceViewHolder.itemView;
        if ((view instanceof COUICardListSelectedItemLayout) && linearLayout != null) {
            ((COUICardListSelectedItemLayout) view).setMainLayoutToSetExtraPadding(linearLayout);
        }
        super.onBindViewHolder(preferenceViewHolder);
        k();
        LinearLayout linearLayout2 = this.v;
        if (linearLayout2 != null) {
            if (this.y == null) {
                linearLayout2.setOnClickListener(new a());
            }
            this.v.setClickable(isSelectable());
        }
        LinearLayout linearLayout3 = (LinearLayout) preferenceViewHolder.itemView.findViewById(R$id.radio_layout);
        this.w = linearLayout3;
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(new b());
            this.w.setClickable(isSelectable());
        }
    }

    public void setOnMainLayoutListener(e eVar) {
        this.x = eVar;
    }

    public void setOnPreciseClickListener(gse.c cVar) {
        this.y = cVar;
        k();
    }

    public COUIMarkWithDividerPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Preference_COUI_COUIRadioWithDividerPreference);
    }

    public COUIMarkWithDividerPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiRadioWithDividerPreferenceStyle);
    }

    public COUIMarkWithDividerPreference(Context context) {
        this(context, null);
    }
}
