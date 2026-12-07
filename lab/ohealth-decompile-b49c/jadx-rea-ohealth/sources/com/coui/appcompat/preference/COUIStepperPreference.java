package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.stepper.COUIStepperView;
import com.oplus.aiunit.vision.ax9;
import com.oplus.aiunit.vision.mgd;
import com.support.preference.R$attr;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* loaded from: classes9.dex */
public class COUIStepperPreference extends COUIPreference implements ax9, mgd {
    public COUIStepperView Z;
    public mgd d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;

    public COUIStepperPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiStepperPreferenceStyle);
    }

    @Override // com.oplus.aiunit.vision.mgd
    public void a(int i, int i2) {
        this.f0 = i;
        persistInt(i);
        if (i != i2) {
            callChangeListener(Integer.valueOf(i));
        }
        mgd mgdVar = this.d0;
        if (mgdVar != null) {
            mgdVar.a(i, i2);
        }
    }

    public void o(int i) {
        this.Z.setCurStep(i);
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        super.onBindViewHolder(preferenceViewHolder);
        COUIStepperView cOUIStepperView = (COUIStepperView) preferenceViewHolder.findViewById(R$id.stepper);
        this.Z = cOUIStepperView;
        if (cOUIStepperView != null) {
            p(this.h0);
            q(this.i0);
            o(this.f0);
            r(this.e0);
            this.Z.setOnStepChangeListener(this);
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onDetached() {
        super.onDetached();
        COUIStepperView cOUIStepperView = this.Z;
        if (cOUIStepperView != null) {
            cOUIStepperView.release();
        }
    }

    @Override // androidx.preference.Preference
    public Object onGetDefaultValue(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }

    @Override // androidx.preference.Preference
    public void onSetInitialValue(@Nullable Object obj) {
        if (obj == null) {
            obj = 0;
        }
        this.f0 = getPersistedInt(((Integer) obj).intValue());
    }

    public void p(int i) {
        this.h0 = i;
        this.Z.setMaximum(i);
    }

    public void q(int i) {
        this.i0 = i;
        this.Z.setMinimum(i);
    }

    public void r(int i) {
        this.e0 = i;
        this.Z.setUnit(i);
    }

    @Override // com.oplus.aiunit.vision.ax9
    public void setOnStepChangeListener(mgd mgdVar) {
        this.d0 = mgdVar;
    }

    public COUIStepperPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Preference_COUI_COUIStepperPreference);
    }

    public COUIStepperPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIStepperPreference, i, i2);
        this.h0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiMaximum, 9999);
        this.i0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiMinimum, -999);
        int i3 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiDefStep, 0);
        this.f0 = i3;
        this.g0 = i3;
        this.e0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIStepperPreference_couiUnit, 1);
        typedArrayObtainStyledAttributes.recycle();
    }
}
