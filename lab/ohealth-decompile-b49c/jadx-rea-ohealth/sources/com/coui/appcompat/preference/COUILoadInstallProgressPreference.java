package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.coui.appcompat.progressbar.COUILoadProgress;
import com.oplus.aiunit.vision.ua2;
import com.oplus.aiunit.vision.zb2;
import com.oplus.aiunit.vision.zg2;
import com.support.appcompat.R$color;
import com.support.preference.R$attr;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;
import com.support.progressbar.R$dimen;

/* loaded from: classes9.dex */
public class COUILoadInstallProgressPreference extends COUIPreference {
    public COUILoadProgress.e Z;
    public COUIInstallLoadProgress d0;
    public CharSequence e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public int j0;
    public final int k0;
    public ColorStateList l0;
    public ColorStateList m0;
    public ColorStateList n0;

    public class a implements COUILoadProgress.e {
        public a() {
        }

        @Override // com.coui.appcompat.progressbar.COUILoadProgress.e
        public void a(COUILoadProgress cOUILoadProgress, int i) {
            COUILoadInstallProgressPreference.o(COUILoadInstallProgressPreference.this);
        }
    }

    public interface b {
    }

    public COUILoadInstallProgressPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiLoadInstallProgressPreferenceStyle);
    }

    public static /* synthetic */ b o(COUILoadInstallProgressPreference cOUILoadInstallProgressPreference) {
        cOUILoadInstallProgressPreference.getClass();
        return null;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        super.onBindViewHolder(preferenceViewHolder);
        COUIInstallLoadProgress cOUIInstallLoadProgress = (COUIInstallLoadProgress) preferenceViewHolder.findViewById(R$id.coui_load_progress);
        this.d0 = cOUIInstallLoadProgress;
        if (cOUIInstallLoadProgress != null) {
            cOUIInstallLoadProgress.setText(q().toString());
            this.d0.setDefaultTextSize(r());
            ColorStateList colorStateList = this.l0;
            if (colorStateList != null) {
                this.d0.setBtnTextColorStateList(colorStateList);
            }
            ColorStateList colorStateList2 = this.m0;
            if (colorStateList2 != null) {
                this.d0.setThemeSecondaryColorStateList(colorStateList2);
            }
            ColorStateList colorStateList3 = this.n0;
            if (colorStateList3 != null) {
                this.d0.setThemeColorStateList(colorStateList3);
            }
            if (p() != 0) {
                this.d0.setBtnTextColorBySurpassProgress(p());
            }
            int i = this.h0;
            if (i != 0) {
                this.d0.setMax(i);
            }
            this.d0.setProgress(this.i0);
            this.d0.setState(this.j0);
            this.d0.setOnStateChangeListener(this.Z);
        }
    }

    public final int p() {
        return this.g0;
    }

    public CharSequence q() {
        return this.e0;
    }

    public int r() {
        return this.f0;
    }

    public void setOnStateChangeListener(b bVar) {
    }

    public COUILoadInstallProgressPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Preference_COUI_COUILoadInstallProgressPreference);
    }

    public COUILoadInstallProgressPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.Z = new a();
        this.e0 = "";
        int iH = zb2.h(getContext(), R$color.coui_color_disabled_neutral);
        this.k0 = iH;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadInstallProgressPreference, i, i2);
        this.e0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUILoadInstallProgressPreference_progressText);
        this.f0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUILoadInstallProgressPreference_progressTextSize, context.getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_textsize));
        this.f0 = (int) ua2.g(this.f0, context.getResources().getConfiguration().fontScale, 2);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadInstallProgressPreference_progressTextColor, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadInstallProgressPreference_backgroundColor, 0);
        int color3 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadInstallProgressPreference_installBackgroundColor, 0);
        this.g0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUILoadInstallProgressPreference_installProgressTextColor, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (color != 0) {
            this.l0 = zg2.a(color, iH);
        }
        if (color2 != 0) {
            this.m0 = zg2.a(color2, iH);
        }
        if (color3 != 0) {
            this.n0 = zg2.a(color3, iH);
        }
    }
}
