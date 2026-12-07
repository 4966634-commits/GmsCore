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
public class COUISwitchWithDividerPreference extends COUISwitchPreference {
    public LinearLayout A;
    public LinearLayout B;
    public e C;
    public gse.c D;
    public gse E;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (COUISwitchWithDividerPreference.this.C != null) {
                COUISwitchWithDividerPreference.this.C.a();
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            COUISwitchWithDividerPreference.super.onClick();
        }
    }

    public class c implements gse.c {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.gse.c
        public void a(View view, int i, int i2) {
            COUISwitchWithDividerPreference.this.D.a(view, i, i2);
            if (COUISwitchWithDividerPreference.this.A == null || COUISwitchWithDividerPreference.this.C == null) {
                return;
            }
            COUISwitchWithDividerPreference.this.C.a();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (COUISwitchWithDividerPreference.this.C != null) {
                COUISwitchWithDividerPreference.this.C.a();
            }
        }
    }

    public interface e {
        void a();
    }

    public COUISwitchWithDividerPreference(Context context) {
        this(context, null);
    }

    private void p() {
        if (this.A == null || this.D == null) {
            return;
        }
        q();
        gse gseVar = new gse(this.A, new c());
        this.E = gseVar;
        gseVar.d();
    }

    @Override // com.coui.appcompat.preference.COUISwitchPreference, androidx.preference.SwitchPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        LinearLayout linearLayout = (LinearLayout) preferenceViewHolder.itemView.findViewById(R$id.main_layout);
        this.A = linearLayout;
        View view = preferenceViewHolder.itemView;
        if ((view instanceof COUICardListSelectedItemLayout) && linearLayout != null) {
            ((COUICardListSelectedItemLayout) view).setMainLayoutToSetExtraPadding(linearLayout);
        }
        super.onBindViewHolder(preferenceViewHolder);
        p();
        LinearLayout linearLayout2 = this.A;
        if (linearLayout2 != null) {
            if (this.D == null) {
                linearLayout2.setOnClickListener(new a());
            }
            this.A.setClickable(isSelectable());
        }
        LinearLayout linearLayout3 = (LinearLayout) preferenceViewHolder.itemView.findViewById(R$id.switch_layout);
        this.B = linearLayout3;
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(new b());
            this.B.setClickable(isSelectable());
        }
    }

    public void q() {
        gse gseVar = this.E;
        if (gseVar != null) {
            gseVar.e();
            this.E = null;
        }
        LinearLayout linearLayout = this.A;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new d());
        }
    }

    public void setOnMainLayoutListener(e eVar) {
        this.C = eVar;
    }

    public void setOnPreciseClickListener(gse.c cVar) {
        this.D = cVar;
        p();
    }

    public COUISwitchWithDividerPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSwitchWithDividerPreferenceStyle);
    }

    public COUISwitchWithDividerPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Preference_COUI_COUISwitchWithDividerPreference);
    }

    public COUISwitchWithDividerPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
