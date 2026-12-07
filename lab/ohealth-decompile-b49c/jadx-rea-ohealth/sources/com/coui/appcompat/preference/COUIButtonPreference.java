package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.button.COUIButton;
import com.support.preference.R$attr;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* loaded from: classes9.dex */
public class COUIButtonPreference extends COUIPreference {
    public View.OnClickListener Z;
    public CharSequence d0;
    public int e0;
    public int f0;
    public int g0;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            COUIButtonPreference.o(COUIButtonPreference.this);
        }
    }

    public interface b {
    }

    public COUIButtonPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiButtonPreferenceStyle);
    }

    public static /* synthetic */ b o(COUIButtonPreference cOUIButtonPreference) {
        cOUIButtonPreference.getClass();
        return null;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        super.onBindViewHolder(preferenceViewHolder);
        COUIButton cOUIButton = (COUIButton) preferenceViewHolder.findViewById(R$id.coui_btn);
        if (cOUIButton != null) {
            cOUIButton.setText(p());
            cOUIButton.setTextSize(u());
            if (r() != 0) {
                cOUIButton.setTextColor(r());
            }
            if (q() != 0) {
                cOUIButton.setDrawableColor(q());
            }
            cOUIButton.setOnClickListener(this.Z);
        }
    }

    public CharSequence p() {
        return this.d0;
    }

    public int q() {
        return this.f0;
    }

    public int r() {
        return this.e0;
    }

    public void setOnButtonClickListener(b bVar) {
    }

    public int u() {
        return this.g0;
    }

    public COUIButtonPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Preference_COUI_COUIButtonPreference);
    }

    public COUIButtonPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.Z = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIButtonPreference, i, i2);
        this.d0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIButtonPreference_btnText);
        this.g0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIButtonPreference_btnTextSize, 14);
        this.e0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIButtonPreference_btnTextColor, 0);
        this.f0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIButtonPreference_btnDrawableColor, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}
