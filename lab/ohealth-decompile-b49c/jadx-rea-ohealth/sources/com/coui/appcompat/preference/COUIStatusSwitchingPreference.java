package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.anim.EffectiveAnimationView;
import com.support.preference.R$attr;
import com.support.preference.R$id;

/* loaded from: classes9.dex */
public class COUIStatusSwitchingPreference extends COUIPreference {
    public EffectiveAnimationView Z;
    public COUITextView d0;
    public ImageView e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public CharSequence j0;
    public Drawable k0;

    public COUIStatusSwitchingPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiStatusSwitchingPreferenceStyle);
    }

    public final void B() {
        EffectiveAnimationView effectiveAnimationView = this.Z;
        if (effectiveAnimationView == null || !effectiveAnimationView.r()) {
            return;
        }
        this.Z.k();
    }

    public final void o() {
        EffectiveAnimationView effectiveAnimationView = this.Z;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.setVisibility(0);
            this.d0.setVisibility(8);
            this.e0.setVisibility(8);
            u();
            r();
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        super.onBindViewHolder(preferenceViewHolder);
        this.Z = (EffectiveAnimationView) preferenceViewHolder.findViewById(R$id.coui_anim);
        this.d0 = (COUITextView) preferenceViewHolder.findViewById(R$id.coui_text);
        this.e0 = (ImageView) preferenceViewHolder.findViewById(R$id.coui_image);
        int i = this.f0;
        if (i == 1) {
            o();
        } else if (i == 2) {
            q();
        } else {
            if (i != 3) {
                return;
            }
            p();
        }
    }

    public final void p() {
        if (this.e0 == null || this.k0 == null) {
            return;
        }
        B();
        this.Z.setVisibility(8);
        this.d0.setVisibility(8);
        this.e0.setVisibility(0);
        this.e0.setImageDrawable(this.k0);
    }

    public final void q() {
        if (this.d0 != null) {
            B();
            this.Z.setVisibility(8);
            this.d0.setVisibility(0);
            this.e0.setVisibility(8);
            this.d0.setText(this.j0);
        }
    }

    public final void r() {
        B();
        this.Z.setAnimation(this.i0);
        this.Z.s(true);
        this.Z.u();
    }

    public final void u() {
        ViewGroup.LayoutParams layoutParams = this.Z.getLayoutParams();
        layoutParams.width = this.g0;
        layoutParams.height = this.h0;
        this.Z.setLayoutParams(layoutParams);
    }

    public COUIStatusSwitchingPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, i);
    }

    public COUIStatusSwitchingPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.f0 = 0;
        this.g0 = -2;
        this.h0 = -2;
    }
}
