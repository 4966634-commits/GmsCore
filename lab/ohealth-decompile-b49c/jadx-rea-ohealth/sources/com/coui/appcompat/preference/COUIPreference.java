package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.oplus.aiunit.vision.gse;
import com.oplus.aiunit.vision.sa2;
import com.oplus.aiunit.vision.se2;
import com.oplus.aiunit.vision.ta2;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$styleable;

/* loaded from: classes9.dex */
public class COUIPreference extends Preference implements ta2, COUIRecyclerView.ICOUIDividerDecorationInterface {
    public CharSequence A;
    public Drawable B;
    public int C;
    public View D;
    public TextView E;
    public TextView F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean L;
    public gse.c M;
    public gse Q;
    public ColorStateList R;
    public ColorStateList W;
    public boolean X;
    public int Y;
    public Context i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public View p;
    public COUIHintRedDot q;
    public COUIHintRedDot r;
    public COUIRoundImageView s;
    public Drawable t;
    public boolean u;
    public CharSequence v;
    public int w;
    public boolean x;
    public int y;
    public int z;

    public class a implements gse.c {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.gse.c
        public void a(View view, int i, int i2) {
            COUIPreference.this.M.a(view, i, i2);
        }
    }

    public COUIPreference(Context context) {
        this(context, null);
    }

    private void h() {
        if (this.D == null || this.M == null) {
            return;
        }
        i();
        gse gseVar = new gse(this.D, new a());
        this.Q = gseVar;
        gseVar.d();
    }

    @Override // com.oplus.aiunit.vision.ta2
    public boolean c() {
        return this.I;
    }

    public boolean drawDivider() {
        if (!this.j || !(this.D instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int iB = sa2.b(this);
        return iB == 1 || iB == 2;
    }

    public CharSequence f() {
        return this.v;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public View getDividerEndAlignView() {
        return null;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public int getDividerEndInset() {
        return this.o;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public View getDividerStartAlignView() {
        return this.E;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public int getDividerStartInset() {
        return this.o;
    }

    public void i() {
        gse gseVar = this.Q;
        if (gseVar != null) {
            gseVar.e();
            this.Q = null;
        }
    }

    public void j(CharSequence charSequence) {
        if (TextUtils.equals(this.v, charSequence)) {
            return;
        }
        this.v = charSequence;
        notifyChanged();
    }

    public void k(int i) {
        if (this.z != i) {
            this.z = i;
            notifyChanged();
        }
    }

    public void l(int i) {
        if (this.l != i) {
            this.l = i;
            notifyChanged();
        }
    }

    public void m(boolean z) {
        this.u = z;
    }

    public void n(CharSequence charSequence) {
        if ((charSequence != null || this.A == null) && (charSequence == null || charSequence.equals(this.A))) {
            return;
        }
        this.A = charSequence;
        notifyChanged();
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        boolean z;
        super.onBindViewHolder(preferenceViewHolder);
        sa2.d(preferenceViewHolder.itemView, sa2.b(this));
        View view = preferenceViewHolder.itemView;
        if (view instanceof COUICardListSelectedItemLayout) {
            ((COUICardListSelectedItemLayout) view).a(false);
        }
        View viewFindViewById = preferenceViewHolder.findViewById(R$id.coui_preference);
        boolean z2 = true;
        if (viewFindViewById != null) {
            int i = this.C;
            if (i == 1) {
                viewFindViewById.setClickable(false);
            } else if (i == 2) {
                viewFindViewById.setClickable(true);
            }
        }
        this.D = preferenceViewHolder.itemView;
        h();
        View view2 = this.D;
        if (view2 != null) {
            if (view2 instanceof ListSelectedItemLayout) {
                ((ListSelectedItemLayout) view2).setBackgroundAnimationEnabled(this.H);
            }
            View view3 = this.D;
            if (view3 instanceof COUICardListSelectedItemLayout) {
                ((COUICardListSelectedItemLayout) view3).setIsSelected(this.G);
            }
        }
        if (this.z == 0) {
            se2.b(preferenceViewHolder, this.B, this.A, f());
        } else {
            se2.c(preferenceViewHolder, this.B, this.A, f(), this.z);
        }
        se2.g(getContext(), preferenceViewHolder, this.R);
        se2.d(preferenceViewHolder, getContext(), this.y, this.x, this.w, this.L);
        se2.f(preferenceViewHolder, this.W);
        if (this.u) {
            se2.e(getContext(), preferenceViewHolder);
        }
        this.E = (TextView) preferenceViewHolder.findViewById(R.id.title);
        TextView textView = (TextView) preferenceViewHolder.findViewById(R.id.summary);
        this.F = textView;
        if (textView != null) {
            int i2 = this.Y;
            if (i2 == 0) {
                textView.setMaxLines(Integer.MAX_VALUE);
                this.F.setEllipsize(null);
            } else {
                textView.setMaxLines(i2);
                this.F.setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        this.p = preferenceViewHolder.findViewById(R$id.img_red_dot);
        this.q = (COUIHintRedDot) preferenceViewHolder.findViewById(R$id.jump_icon_red_dot);
        this.r = (COUIHintRedDot) preferenceViewHolder.findViewById(R$id.assignment_red_dot);
        this.s = (COUIRoundImageView) preferenceViewHolder.findViewById(R$id.assignment_icon);
        View view4 = this.p;
        if (view4 instanceof COUIHintRedDot) {
            if (this.k != 0) {
                ((COUIHintRedDot) view4).c();
                this.p.setVisibility(0);
                ((COUIHintRedDot) this.p).setPointMode(this.k);
                this.p.invalidate();
            } else {
                view4.setVisibility(8);
            }
        }
        COUIRoundImageView cOUIRoundImageView = this.s;
        if (cOUIRoundImageView == null) {
            z = false;
        } else {
            Drawable drawable = this.t;
            if (drawable != null) {
                cOUIRoundImageView.setImageDrawable(drawable);
                this.s.setVisibility(0);
                z = true;
            } else {
                cOUIRoundImageView.setVisibility(8);
                z = false;
            }
        }
        if (this.q != null) {
            if (this.l != 0) {
                this.q.c();
                this.q.setVisibility(0);
                this.q.setPointMode(this.l);
                this.q.setPointNumber(this.n);
                this.q.invalidate();
                z = true;
            } else {
                this.q.setVisibility(8);
            }
        }
        if (this.r == null) {
            z2 = z;
        } else if (this.m != 0) {
            this.r.c();
            this.r.setVisibility(0);
            this.r.setPointMode(this.m);
            this.r.invalidate();
        } else {
            this.r.setVisibility(8);
            z2 = z;
        }
        COUIHintRedDot cOUIHintRedDot = this.r;
        if (cOUIHintRedDot != null) {
            ((ViewGroup) cOUIHintRedDot.getParent()).setVisibility(z2 ? 0 : 8);
        }
    }

    @Override // androidx.preference.Preference
    public void onDetached() {
        i();
        super.onDetached();
    }

    public void setOnPreciseClickListener(gse.c cVar) {
        this.M = cVar;
        h();
    }

    public COUIPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.preference.R.attr.preferenceStyle);
    }

    public COUIPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUIPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.j = true;
        this.C = 0;
        this.G = false;
        this.H = true;
        this.L = false;
        this.R = null;
        this.W = null;
        this.X = false;
        this.Y = 0;
        this.i = context;
        this.o = context.getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, i, i2);
        this.j = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiShowDivider, this.j);
        this.u = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiEnalbeClickSpan, false);
        this.B = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIPreference_coui_jump_mark);
        this.t = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIPreference_coui_assign_icon);
        this.A = typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_coui_jump_status1);
        this.C = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiClickStyle, 0);
        this.v = typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_couiAssignment);
        this.z = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiAssignmentColor, 0);
        this.w = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiIconStyle, 1);
        this.x = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_hasBorder, false);
        this.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIPreference_preference_icon_radius, 14);
        this.k = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_iconRedDotMode, 0);
        this.l = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_endRedDotMode, 0);
        this.m = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_assignRedDotMode, 0);
        this.n = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_endRedDotNum, 0);
        this.H = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isBackgroundAnimationEnabled, true);
        this.I = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiSetDefaultColor, false);
        this.X = z;
        if (z) {
            this.R = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUIPreference_titleTextColor);
            this.W = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.COUIPreference_couiSummaryColor);
        }
        this.L = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiIsCustomIcon, false);
        this.Y = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiSummaryLineLimit, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
