package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.oplus.aiunit.vision.se2;
import com.support.preference.R$dimen;
import com.support.preference.R$layout;
import com.support.preference.R$styleable;

/* loaded from: classes9.dex */
public class COUIPagerFooterPreference extends Preference {
    public boolean i;
    public boolean j;

    public COUIPagerFooterPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = true;
        setLayoutResource(R$layout.coui_pager_footer_preference);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPagerFooterPreference, 0, 0);
        this.i = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIPagerFooterPreference_withExtraMarginBottom, this.i);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreference, 0, 0);
        this.j = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIPreference_couiEnalbeClickSpan, false);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public void f(boolean z) {
        if (this.j != z) {
            this.j = z;
            notifyChanged();
        }
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        if (preferenceViewHolder.itemView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) preferenceViewHolder.itemView.getLayoutParams();
            if (this.i) {
                marginLayoutParams.bottomMargin = getContext().getResources().getDimensionPixelSize(R$dimen.support_preference_footer_preference_margin_bottom);
            } else {
                marginLayoutParams.bottomMargin = 0;
            }
            preferenceViewHolder.itemView.setLayoutParams(marginLayoutParams);
        }
        if (this.j) {
            se2.e(getContext(), preferenceViewHolder);
        }
    }
}
