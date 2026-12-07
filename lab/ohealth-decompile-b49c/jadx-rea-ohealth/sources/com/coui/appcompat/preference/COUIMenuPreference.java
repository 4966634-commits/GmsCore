package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.NonNull;
import androidx.core.content.res.TypedArrayUtils;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.uiutil.AnimLevel;
import com.oplus.aiunit.vision.gse;
import com.oplus.aiunit.vision.jre;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.tb2;
import com.oplus.aiunit.vision.uxn;
import com.support.preference.R$attr;
import com.support.preference.R$styleable;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class COUIMenuPreference extends COUIPreference {
    public final AdapterView.OnItemClickListener Z;
    public CharSequence[] d0;
    public CharSequence[] e0;
    public int[] f0;
    public String g0;
    public String h0;
    public boolean i0;
    public ArrayList<jre> j0;
    public tb2 k0;
    public boolean l0;
    public gse.c m0;
    public ColorStateList n0;
    public boolean o0;
    public int p0;
    public boolean q0;

    /* renamed from: r0, reason: collision with root package name */
    public AnimLevel f87r0;
    public int s0;
    public boolean t0;

    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (COUIMenuPreference.this.d0 != null && i < COUIMenuPreference.this.d0.length && i >= 0) {
                COUIMenuPreference cOUIMenuPreference = COUIMenuPreference.this;
                if (cOUIMenuPreference.callChangeListener(cOUIMenuPreference.d0[i].toString())) {
                    COUIMenuPreference cOUIMenuPreference2 = COUIMenuPreference.this;
                    cOUIMenuPreference2.setValue(cOUIMenuPreference2.d0[i].toString());
                }
            } else if (COUIMenuPreference.this.d0 == null) {
                sd2.c("COUIMenuPreference", "OnItemClick, mEntryValues is null");
            } else {
                sd2.c("COUIMenuPreference", "OnItemClick, position is error:" + i + ",length:" + COUIMenuPreference.this.d0.length);
            }
            COUIMenuPreference.this.k0.c();
        }
    }

    public class b implements View.OnAttachStateChangeListener {
        public final /* synthetic */ PreferenceViewHolder i;

        public b(PreferenceViewHolder preferenceViewHolder) {
            this.i = preferenceViewHolder;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.i.itemView.removeOnAttachStateChangeListener(this);
            if (COUIMenuPreference.this.k0 == null || !COUIMenuPreference.this.k0.d().isShowing()) {
                return;
            }
            COUIMenuPreference.this.k0.d().dismiss();
        }
    }

    public COUIMenuPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public int findIndexOfValue(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.d0) == null) {
            return 0;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (!TextUtils.isEmpty(this.d0[length]) && this.d0[length].equals(str)) {
                return length;
            }
        }
        return 0;
    }

    @Override // androidx.preference.Preference
    public CharSequence getSummary() {
        if (getSummaryProvider() != null) {
            return getSummaryProvider().provideSummary(this);
        }
        String value = getValue();
        CharSequence summary = super.getSummary();
        String str = this.h0;
        if (str != null) {
            if (value == null) {
                value = "";
            }
            String str2 = String.format(str, value);
            if (!TextUtils.equals(str2, summary)) {
                Log.w("COUIMenuPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return str2;
            }
        }
        return summary;
    }

    public String getValue() {
        return this.g0;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        super.onBindViewHolder(preferenceViewHolder);
        if (this.k0 == null) {
            this.k0 = new tb2(getContext(), preferenceViewHolder.itemView);
        }
        r(this.t0);
        this.k0.d().p0(this.q0, this.f87r0);
        this.k0.d().setInputMethodMode(this.s0);
        ColorStateList colorStateList = this.n0;
        if (colorStateList != null) {
            this.k0.f(preferenceViewHolder.itemView, this.j0, colorStateList.getDefaultColor());
        } else {
            this.k0.e(preferenceViewHolder.itemView, this.j0);
        }
        this.k0.g(this.o0);
        this.k0.h(this.l0);
        gse.c cVar = this.m0;
        if (cVar != null) {
            this.k0.setOnPreciseClickListener(cVar);
        }
        this.k0.setOnItemClickListener(this.Z);
        this.k0.i(this.p0);
        preferenceViewHolder.itemView.addOnAttachStateChangeListener(new b(preferenceViewHolder));
    }

    @Override // androidx.preference.Preference
    public Object onGetDefaultValue(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    @Override // androidx.preference.Preference
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(SavedState.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (this.i0) {
            return;
        }
        setValue(savedState.mValue);
    }

    @Override // androidx.preference.Preference
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (isPersistent()) {
            return parcelableOnSaveInstanceState;
        }
        SavedState savedState = new SavedState(parcelableOnSaveInstanceState);
        savedState.mValue = getValue();
        return savedState;
    }

    @Override // androidx.preference.Preference
    public void onSetInitialValue(Object obj) {
        setValue(getPersistedString((String) obj));
    }

    public void q(boolean z) {
        this.l0 = z;
        tb2 tb2Var = this.k0;
        if (tb2Var != null) {
            tb2Var.h(z);
        }
    }

    public void r(boolean z) {
        this.t0 = z;
        tb2 tb2Var = this.k0;
        if (tb2Var != null) {
            tb2Var.d().d0(z);
        }
    }

    @Override // androidx.preference.Preference
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        q(z);
    }

    public void setEntries(CharSequence[] charSequenceArr) {
        this.e0 = charSequenceArr;
        this.i0 = false;
        if (charSequenceArr == null || charSequenceArr.length <= 0) {
            return;
        }
        this.j0.clear();
        jre.a aVar = new jre.a();
        for (int i = 0; i < charSequenceArr.length; i++) {
            jre.a aVarI = aVar.y().I((String) charSequenceArr[i]);
            int[] iArr = this.f0;
            aVarI.A(iArr != null ? iArr[i] : -1);
            this.j0.add(aVar.x());
        }
    }

    public void setEntryValues(CharSequence[] charSequenceArr) {
        this.d0 = charSequenceArr;
        this.i0 = false;
        if (this.e0 != null || charSequenceArr == null || charSequenceArr.length <= 0) {
            return;
        }
        this.j0.clear();
        jre.a aVar = new jre.a();
        for (int i = 0; i < charSequenceArr.length; i++) {
            jre.a aVarI = aVar.y().I((String) charSequenceArr[i]);
            int[] iArr = this.f0;
            aVarI.A(iArr != null ? iArr[i] : -1);
            this.j0.add(aVar.x());
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreference
    public void setOnPreciseClickListener(gse.c cVar) {
        this.m0 = cVar;
    }

    @Override // androidx.preference.Preference
    public void setSummary(CharSequence charSequence) {
        super.setSummary(charSequence);
        if (charSequence == null && this.h0 != null) {
            this.h0 = null;
        } else {
            if (charSequence == null || charSequence.equals(this.h0)) {
                return;
            }
            this.h0 = charSequence.toString();
        }
    }

    public void setValue(String str) {
        if (TextUtils.equals(this.g0, str) && this.i0) {
            return;
        }
        this.g0 = str;
        this.i0 = true;
        if (this.j0.size() > 0 && !TextUtils.isEmpty(str)) {
            for (int i = 0; i < this.j0.size(); i++) {
                jre jreVar = this.j0.get(i);
                String strS = jreVar.s();
                CharSequence[] charSequenceArr = this.e0;
                if (TextUtils.equals(strS, charSequenceArr != null ? charSequenceArr[findIndexOfValue(str)] : str)) {
                    jreVar.z(true);
                } else {
                    jreVar.z(false);
                }
            }
        }
        persistString(str);
        notifyChanged();
    }

    public void u(boolean z) {
        this.q0 = z;
        tb2 tb2Var = this.k0;
        if (tb2Var != null) {
            tb2Var.d().p0(this.q0, this.f87r0);
        }
    }

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        String mValue;

        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.mValue = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.mValue);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public COUIMenuPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.Z = new a();
        this.j0 = new ArrayList<>();
        this.l0 = true;
        this.o0 = true;
        this.p0 = -1;
        this.q0 = false;
        this.f87r0 = uxn.a;
        this.t0 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIMenuPreference, i, 0);
        int i3 = R$styleable.COUIMenuPreference_android_entryValues;
        this.d0 = TypedArrayUtils.getTextArray(typedArrayObtainStyledAttributes, i3, i3);
        int i4 = R$styleable.COUIMenuPreference_android_entries;
        this.e0 = TypedArrayUtils.getTextArray(typedArrayObtainStyledAttributes, i4, i4);
        this.p0 = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIMenuPreference_maxShowItemCount, -1);
        this.s0 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIMenuPreference_popInputMethod, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUIMenuPreference_groupIds, 0);
        if (resourceId != 0) {
            this.f0 = context.getResources().getIntArray(resourceId);
        }
        this.g0 = typedArrayObtainStyledAttributes.getString(R$styleable.COUIMenuPreference_android_value);
        typedArrayObtainStyledAttributes.recycle();
        setEntryValues(this.d0);
        setEntries(this.e0);
        setValue(this.g0);
    }

    public COUIMenuPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiMenuPreferenceStyle);
    }

    public COUIMenuPreference(Context context) {
        this(context, null);
    }
}
