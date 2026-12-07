package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.preference.CheckBoxPreference;
import androidx.preference.PreferenceViewHolder;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.oplus.aiunit.vision.gse;
import com.oplus.aiunit.vision.sa2;
import com.oplus.aiunit.vision.se2;
import com.oplus.aiunit.vision.ta2;
import com.support.preference.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* loaded from: classes9.dex */
public class COUICheckBoxWithDividerPreference extends CheckBoxPreference implements ta2, COUIRecyclerView.ICOUIDividerDecorationInterface {
    public boolean i;
    public int j;
    public CharSequence k;
    public int l;
    public LinearLayout m;
    public LinearLayout n;
    public TextView o;
    public View p;
    public gse.c q;
    public gse r;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            COUICheckBoxWithDividerPreference.f(COUICheckBoxWithDividerPreference.this);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            COUICheckBoxWithDividerPreference.super.onClick();
        }
    }

    public class c implements gse.c {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.gse.c
        public void a(View view, int i, int i2) {
            COUICheckBoxWithDividerPreference.this.q.a(view, i, i2);
            if (COUICheckBoxWithDividerPreference.this.m != null) {
                COUICheckBoxWithDividerPreference.f(COUICheckBoxWithDividerPreference.this);
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            COUICheckBoxWithDividerPreference.f(COUICheckBoxWithDividerPreference.this);
        }
    }

    public interface e {
    }

    public COUICheckBoxWithDividerPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiCheckBoxWithDividerPreferenceStyle);
    }

    public static /* synthetic */ e f(COUICheckBoxWithDividerPreference cOUICheckBoxWithDividerPreference) {
        cOUICheckBoxWithDividerPreference.getClass();
        return null;
    }

    @Override // com.oplus.aiunit.vision.ta2
    public boolean c() {
        return this.i;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public boolean drawDivider() {
        if (!(this.p instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int iB = sa2.b(this);
        return iB == 1 || iB == 2;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public int getDividerEndInset() {
        return this.j;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public View getDividerStartAlignView() {
        return this.o;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public int getDividerStartInset() {
        return this.j;
    }

    public final void k() {
        if (this.m == null || this.q == null) {
            return;
        }
        l();
        gse gseVar = new gse(this.m, new c());
        this.r = gseVar;
        gseVar.d();
    }

    public void l() {
        gse gseVar = this.r;
        if (gseVar != null) {
            gseVar.e();
            this.r = null;
        }
        LinearLayout linearLayout = this.m;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new d());
        }
    }

    @Override // androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        LinearLayout linearLayout = (LinearLayout) preferenceViewHolder.itemView.findViewById(R$id.main_layout);
        this.m = linearLayout;
        View view = preferenceViewHolder.itemView;
        if ((view instanceof COUICardListSelectedItemLayout) && linearLayout != null) {
            ((COUICardListSelectedItemLayout) view).setMainLayoutToSetExtraPadding(linearLayout);
        }
        this.p = preferenceViewHolder.itemView;
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.checkbox);
        View viewFindViewById2 = preferenceViewHolder.findViewById(R.id.icon);
        View viewFindViewById3 = preferenceViewHolder.findViewById(R$id.img_layout);
        if (viewFindViewById3 != null) {
            if (viewFindViewById2 != null) {
                viewFindViewById3.setVisibility(viewFindViewById2.getVisibility());
            } else {
                viewFindViewById3.setVisibility(8);
            }
        }
        if (viewFindViewById != null && (viewFindViewById instanceof COUICheckBox)) {
            ((COUICheckBox) viewFindViewById).setState(isChecked() ? 2 : 0);
        }
        this.o = (TextView) preferenceViewHolder.findViewById(R.id.title);
        k();
        LinearLayout linearLayout2 = this.m;
        if (linearLayout2 != null) {
            if (this.q == null) {
                linearLayout2.setOnClickListener(new a());
            }
            this.m.setClickable(isSelectable());
        }
        LinearLayout linearLayout3 = (LinearLayout) preferenceViewHolder.itemView.findViewById(R$id.check_box_layout);
        this.n = linearLayout3;
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(new b());
            this.n.setClickable(isSelectable());
        }
        se2.a(preferenceViewHolder, this.k, this.l);
        sa2.d(preferenceViewHolder.itemView, sa2.b(this));
    }

    public void setOnMainLayoutListener(e eVar) {
    }

    public void setOnPreciseClickListener(gse.c cVar) {
        this.q = cVar;
        k();
    }

    public COUICheckBoxWithDividerPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Preference_COUI_COUICheckBoxWithDividerPreference);
    }

    public COUICheckBoxWithDividerPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.l = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICheckBoxPreference, i, i2);
        this.k = typedArrayObtainStyledAttributes.getText(R$styleable.COUICheckBoxPreference_couiCheckBoxAssignment);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i, i2);
        this.i = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        this.l = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiAssignmentColor, 0);
        typedArrayObtainStyledAttributes2.recycle();
        this.j = getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
    }
}
