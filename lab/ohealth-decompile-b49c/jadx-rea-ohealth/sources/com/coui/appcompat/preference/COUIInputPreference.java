package com.coui.appcompat.preference;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.preference.Preference;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.edittext.COUIScrolledEditText;
import com.oplus.aiunit.vision.sa2;
import com.support.input.R$attr;
import com.support.input.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* loaded from: classes9.dex */
public class COUIInputPreference extends COUIPreference {
    public COUIEditText Z;
    public COUICardListItemInputView d0;
    public CharSequence e0;
    public CharSequence f0;
    public View g0;

    public static class COUICardListItemInputView extends COUIInputView {
        public boolean R;

        public COUICardListItemInputView(Context context) {
            this(context, null);
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public int getEdittextPaddingBottom() {
            return !TextUtils.isEmpty(this.q) ? getResources().getDimensionPixelSize(R$dimen.coui_input_edit_error_text_has_title_padding_bottom) : (int) getResources().getDimension(R$dimen.coui_input_edit_text_no_title_padding_bottom_inPreference);
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public int getEdittextPaddingTop() {
            return !TextUtils.isEmpty(this.q) ? getResources().getDimensionPixelSize(R$dimen.coui_input_edit_text_has_title_padding_top) : (int) getResources().getDimension(R$dimen.coui_input_edit_text_no_title_padding_top_inPreference);
        }

        public void setJustShowFocusLine(boolean z) {
            if (this.R != z) {
                this.R = z;
                COUIEditText cOUIEditText = this.n;
                if (cOUIEditText != null) {
                    cOUIEditText.setJustShowFocusLine(z);
                }
            }
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public COUIEditText v(Context context, AttributeSet attributeSet) {
            context.getTheme().applyStyle(R$style.COUIInputPreferenceTheme, true);
            COUIScrolledEditText cOUIScrolledEditText = new COUIScrolledEditText(context, attributeSet, R$attr.couiInputPreferenceEditTextStyle);
            cOUIScrolledEditText.setTextDirection(5);
            cOUIScrolledEditText.setShowDeleteIcon(false);
            cOUIScrolledEditText.setVerticalScrollBarEnabled(false);
            return cOUIScrolledEditText;
        }

        @Override // com.coui.appcompat.edittext.COUIInputView
        public boolean y() {
            return true;
        }

        public COUICardListItemInputView(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        public COUICardListItemInputView(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.R = false;
        }
    }

    public COUIInputPreference(Context context) {
        this(context, null);
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.recyclerview.widget.COUIRecyclerView.ICOUIDividerDecorationInterface
    public boolean drawDivider() {
        if (this.Z.B()) {
            return false;
        }
        return super.drawDivider();
    }

    public CharSequence o() {
        return this.d0.getHint();
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        super.onBindViewHolder(preferenceViewHolder);
        View view = preferenceViewHolder.itemView;
        this.g0 = view;
        if (view instanceof COUICardListSelectedItemLayout) {
            ((COUICardListSelectedItemLayout) view).a(true);
        }
        ViewGroup viewGroup = (ViewGroup) this.g0.findViewById(R$id.edittext_container);
        if (viewGroup != null) {
            if (!this.d0.equals((COUICardListItemInputView) viewGroup.findViewById(R.id.input))) {
                this.d0.getEditText().K();
                ViewParent parent = this.d0.getParent();
                if (parent != null) {
                    ((ViewGroup) parent).removeView(this.d0);
                }
                viewGroup.removeAllViews();
                viewGroup.addView(this.d0, -1, -2);
                int iB = sa2.b(this);
                if (iB == 3 || iB == 4) {
                    this.d0.getEditText().setBoxBackgroundMode(3);
                }
            }
        }
        this.d0.setEnabled(isEnabled());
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
        q(savedState.mText);
    }

    @Override // androidx.preference.Preference
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (isPersistent()) {
            return parcelableOnSaveInstanceState;
        }
        SavedState savedState = new SavedState(parcelableOnSaveInstanceState);
        CharSequence charSequence = this.e0;
        if (charSequence != null) {
            savedState.mText = charSequence.toString();
        }
        return savedState;
    }

    @Override // androidx.preference.Preference
    public void onSetInitialValue(boolean z, Object obj) {
        if (TextUtils.isEmpty(this.e0)) {
            return;
        }
        q(z ? getPersistedString(this.e0.toString()) : (String) obj);
    }

    public COUIInputView p() {
        return this.d0;
    }

    public void q(CharSequence charSequence) {
        COUIEditText cOUIEditText = this.Z;
        if (cOUIEditText != null) {
            cOUIEditText.setCouiEditTexttNoEllipsisText((String) charSequence);
            this.e0 = charSequence;
            return;
        }
        if (!TextUtils.equals(this.e0, charSequence)) {
            notifyChanged();
        }
        boolean zShouldDisableDependents = shouldDisableDependents();
        this.e0 = charSequence;
        if (charSequence != null) {
            persistString(charSequence.toString());
        }
        boolean zShouldDisableDependents2 = shouldDisableDependents();
        if (zShouldDisableDependents2 != zShouldDisableDependents) {
            notifyDependencyChange(zShouldDisableDependents2);
        }
    }

    public void r(CharSequence charSequence) {
        CharSequence charSequenceO = o();
        if ((charSequence != null || charSequenceO == null) && (charSequence == null || charSequence.equals(charSequenceO))) {
            return;
        }
        this.d0.setHint(charSequence);
        notifyChanged();
    }

    @Override // androidx.preference.Preference
    public boolean shouldDisableDependents() {
        return TextUtils.isEmpty(this.e0) || super.shouldDisableDependents();
    }

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        String mText;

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
            this.mText = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.mText);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public COUIInputPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.preference.R$attr.couiInputPreferenceStyle);
    }

    public COUIInputPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Preference_COUI_COUIInputPreference);
    }

    public COUIInputPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInputPreference, i, i2);
        this.e0 = typedArrayObtainStyledAttributes.getText(R$styleable.COUIInputPreference_couiContent);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIInputPreference_couiJustShowFocusLine, true);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, androidx.preference.R.styleable.Preference, i, i2);
        this.f0 = typedArrayObtainStyledAttributes2.getText(androidx.preference.R.styleable.Preference_android_title);
        typedArrayObtainStyledAttributes2.recycle();
        COUICardListItemInputView cOUICardListItemInputView = new COUICardListItemInputView(context, attributeSet);
        this.d0 = cOUICardListItemInputView;
        cOUICardListItemInputView.setId(R.id.input);
        this.d0.setTitle(this.f0);
        this.Z = this.d0.getEditText();
        this.d0.setJustShowFocusLine(z);
    }
}
