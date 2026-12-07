package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.preference.MultiSelectListPreference;
import androidx.preference.PreferenceViewHolder;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.uiutil.AnimLevel;
import com.oplus.aiunit.vision.sa2;
import com.oplus.aiunit.vision.se2;
import com.oplus.aiunit.vision.ta2;
import com.oplus.aiunit.vision.uxn;
import com.support.preference.R$dimen;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* loaded from: classes9.dex */
public class COUIMultiSelectListPreference extends MultiSelectListPreference implements ta2, COUIRecyclerView.ICOUIDividerDecorationInterface {
    public Context i;
    public CharSequence j;
    public Drawable k;
    public int l;
    public CharSequence m;
    public CharSequence[] n;
    public boolean o;
    public Point p;
    public View q;
    public View r;
    public TextView s;
    public boolean t;
    public boolean u;
    public AnimLevel v;

    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() != 0) {
                return false;
            }
            COUIMultiSelectListPreference.this.p.set((int) motionEvent.getX(), (int) motionEvent.getY());
            return false;
        }
    }

    public COUIMultiSelectListPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p = new Point();
        this.t = true;
        this.u = false;
        this.i = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, 0, R$style.Preference_COUI_COUIWithPopupIcon);
        this.o = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_isSupportCardUse, true);
        this.m = typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_couiAssignment);
        this.k = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIPreference_coui_jump_mark);
        this.j = typedArrayObtainStyledAttributes.getText(R$styleable.COUIPreference_coui_jump_status1);
        this.t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiIfFollowHand, true);
        this.u = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPreference_couiDialogBlurBackground, false);
        this.v = AnimLevel.valueOf(typedArrayObtainStyledAttributes.getInt(R$styleable.COUIPreference_couiBlurAnimLevel, uxn.a.getIntValue()));
        typedArrayObtainStyledAttributes.recycle();
        this.l = getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_divider_default_horizontal_padding);
    }

    @Override // com.oplus.aiunit.vision.ta2
    public boolean c() {
        return this.o;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public boolean drawDivider() {
        if (!(this.r instanceof COUICardListSelectedItemLayout)) {
            return false;
        }
        int iB = sa2.b(this);
        return iB == 1 || iB == 2;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public View getDividerEndAlignView() {
        return null;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public int getDividerEndInset() {
        return this.l;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public View getDividerStartAlignView() {
        return this.s;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public int getDividerStartInset() {
        return this.l;
    }

    public CharSequence h() {
        return this.m;
    }

    public AnimLevel i() {
        return this.v;
    }

    public Point j() {
        return this.p;
    }

    public View k() {
        return this.q;
    }

    public CharSequence[] l() {
        return this.n;
    }

    public boolean m() {
        return this.u;
    }

    public boolean n() {
        return this.t;
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        this.r = preferenceViewHolder.itemView;
        se2.b(preferenceViewHolder, this.k, this.j, h());
        sa2.d(preferenceViewHolder.itemView, sa2.b(this));
        this.s = (TextView) preferenceViewHolder.findViewById(R.id.title);
        View view = preferenceViewHolder.itemView;
        this.q = view;
        view.setOnTouchListener(new a());
    }
}
