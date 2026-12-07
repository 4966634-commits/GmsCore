package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import com.support.preference.R$attr;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* loaded from: classes9.dex */
public class COUISlideSelectPreference extends COUIPreference {
    public int Z;
    public Context d0;
    public CharSequence e0;
    public TextView f0;

    public COUISlideSelectPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSlideSelectPreferenceStyle);
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        super.onBindViewHolder(preferenceViewHolder);
        View viewFindViewById = preferenceViewHolder.findViewById(R$id.coui_preference);
        if (viewFindViewById != null) {
            viewFindViewById.setTag(new Object());
            int i = this.Z;
            if (i == 1) {
                viewFindViewById.setClickable(false);
            } else if (i == 2) {
                viewFindViewById.setClickable(true);
            }
        }
        View viewFindViewById2 = preferenceViewHolder.findViewById(R$id.coui_statusText_select);
        if (viewFindViewById2 == null || !(viewFindViewById2 instanceof TextView)) {
            return;
        }
        this.f0 = (TextView) viewFindViewById2;
        CharSequence charSequence = this.e0;
        if (TextUtils.isEmpty(charSequence)) {
            this.f0.setVisibility(8);
        } else {
            this.f0.setText(charSequence);
            this.f0.setVisibility(0);
        }
    }

    public COUISlideSelectPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Preference_COUI_COUISelectPreference);
    }

    public COUISlideSelectPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.Z = 0;
        this.d0 = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISlideSelectPreference, i, i2);
        this.e0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUISlideSelectPreference_coui_select_status1);
        typedArrayObtainStyledAttributes.recycle();
    }
}
