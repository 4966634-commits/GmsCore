package com.coui.appcompat.calendar;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.autofill.AutofillValue;
import android.widget.FrameLayout;
import com.support.calendar.R$dimen;
import com.support.calendar.R$styleable;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes9.dex */
public class COUICalendarPicker extends FrameLayout {
    public static final String k = "COUICalendarPicker";
    public final b i;
    public final int j;

    public static abstract class AbstractDatePickerDelegate implements b {
        public COUICalendarPicker a;
        public Context b;
        public Calendar c;
        public Locale d;
        public boolean e = true;

        public static class SavedState extends View.BaseSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();
            private final long mCurrentTimeMillis;
            private final int mCurrentView;
            private final int mListPosition;
            private final int mListPositionOffset;
            private final long mMaxDate;
            private final long mMinDate;
            private final int mSelectedDay;
            private final int mSelectedMonth;
            private final int mSelectedYear;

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

            public long getCurrentTimeMillis() {
                return this.mCurrentTimeMillis;
            }

            public int getCurrentView() {
                return this.mCurrentView;
            }

            public int getListPosition() {
                return this.mListPosition;
            }

            public int getListPositionOffset() {
                return this.mListPositionOffset;
            }

            public long getMaxDate() {
                return this.mMaxDate;
            }

            public long getMinDate() {
                return this.mMinDate;
            }

            public int getSelectedDay() {
                return this.mSelectedDay;
            }

            public int getSelectedMonth() {
                return this.mSelectedMonth;
            }

            public int getSelectedYear() {
                return this.mSelectedYear;
            }

            @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeInt(this.mSelectedYear);
                parcel.writeInt(this.mSelectedMonth);
                parcel.writeInt(this.mSelectedDay);
                parcel.writeLong(this.mMinDate);
                parcel.writeLong(this.mMaxDate);
                parcel.writeInt(this.mCurrentView);
                parcel.writeInt(this.mListPosition);
                parcel.writeInt(this.mListPositionOffset);
                parcel.writeLong(this.mCurrentTimeMillis);
            }

            public SavedState(Parcelable parcelable, int i, int i2, int i3, long j, long j2) {
                this(parcelable, i, i2, i3, j, j2, 0, 0, 0, 0L);
            }

            public SavedState(Parcelable parcelable, int i, int i2, int i3, long j, long j2, int i4, int i5, int i6, long j3) {
                super(parcelable);
                this.mSelectedYear = i;
                this.mSelectedMonth = i2;
                this.mSelectedDay = i3;
                this.mMinDate = j;
                this.mMaxDate = j2;
                this.mCurrentView = i4;
                this.mListPosition = i5;
                this.mListPositionOffset = i6;
                this.mCurrentTimeMillis = j3;
            }

            private SavedState(Parcel parcel) {
                super(parcel);
                this.mSelectedYear = parcel.readInt();
                this.mSelectedMonth = parcel.readInt();
                this.mSelectedDay = parcel.readInt();
                this.mMinDate = parcel.readLong();
                this.mMaxDate = parcel.readLong();
                this.mCurrentView = parcel.readInt();
                this.mListPosition = parcel.readInt();
                this.mListPositionOffset = parcel.readInt();
                this.mCurrentTimeMillis = parcel.readLong();
            }
        }

        public AbstractDatePickerDelegate(COUICalendarPicker cOUICalendarPicker, Context context) {
            this.a = cOUICalendarPicker;
            this.b = context;
            o(Locale.getDefault());
        }

        @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
        public void d(long j) {
            Calendar calendar = Calendar.getInstance(this.d);
            calendar.setTimeInMillis(j);
            h(calendar.get(1), calendar.get(2), calendar.get(5));
        }

        @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
        public void f(d dVar) {
        }

        @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
        public long getDate() {
            return this.c.getTimeInMillis();
        }

        @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
        public void l(boolean z) {
            this.e = z;
        }

        public String m() {
            return DateUtils.formatDateTime(this.b, this.c.getTimeInMillis(), 22);
        }

        public void n(Locale locale) {
        }

        public void o(Locale locale) {
            if (locale.equals(this.d)) {
                return;
            }
            this.d = locale;
            n(locale);
        }

        @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
        public void setAutoFillChangeListener(c cVar) {
        }

        @Override // com.coui.appcompat.calendar.COUICalendarPicker.b
        public void setOnDateChangedListener(c cVar) {
        }
    }

    public interface b {
        Calendar a();

        void b(long j);

        Calendar c();

        void d(long j);

        void e(int i);

        void f(d dVar);

        void g(long j);

        long getDate();

        int getMonth();

        int getYear();

        void h(int i, int i2, int i3);

        Parcelable i(Parcelable parcelable);

        boolean isEnabled();

        int j();

        int k();

        void l(boolean z);

        void onConfigurationChanged(Configuration configuration);

        void onRestoreInstanceState(Parcelable parcelable);

        void setAutoFillChangeListener(c cVar);

        void setEnabled(boolean z);

        void setOnDateChangedListener(c cVar);
    }

    public interface c {
    }

    public interface d {
    }

    public COUICalendarPicker(Context context) {
        this(context, null);
    }

    public final b a(Context context, AttributeSet attributeSet, int i, int i2) {
        return new com.coui.appcompat.calendar.a(this, context, attributeSet, i, i2);
    }

    @Override // android.view.View
    public void autofill(AutofillValue autofillValue) {
        if (isEnabled()) {
            if (autofillValue.isDate()) {
                this.i.d(autofillValue.getDateValue());
                return;
            }
            Log.w(k, autofillValue + " could not be autofilled into " + this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return COUICalendarPicker.class.getName();
    }

    @Override // android.view.View
    public int getAutofillType() {
        return isEnabled() ? 4 : 0;
    }

    @Override // android.view.View
    public AutofillValue getAutofillValue() {
        if (isEnabled()) {
            return AutofillValue.forDate(this.i.getDate());
        }
        return null;
    }

    public int getDayOfMonth() {
        return this.i.k();
    }

    public int getFirstDayOfWeek() {
        return this.i.j();
    }

    public long getMaxDate() {
        return this.i.a().getTimeInMillis();
    }

    public long getMinDate() {
        return this.i.c().getTimeInMillis();
    }

    public int getMonth() {
        return this.i.getMonth();
    }

    public int getYear() {
        return this.i.getYear();
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return this.i.isEnabled();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.i.onConfigurationChanged(configuration);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.j), View.MeasureSpec.getMode(i)), i2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View.BaseSavedState baseSavedState = (View.BaseSavedState) parcelable;
        super.onRestoreInstanceState(baseSavedState.getSuperState());
        this.i.onRestoreInstanceState(baseSavedState);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return this.i.i(super.onSaveInstanceState());
    }

    public void setCurrentItemAnimate(boolean z) {
        this.i.l(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.i.isEnabled() == z) {
            return;
        }
        super.setEnabled(z);
        this.i.setEnabled(z);
    }

    public void setFirstDayOfWeek(int i) {
        if (i < 1 || i > 7) {
            throw new IllegalArgumentException("firstDayOfWeek must be between 1 and 7");
        }
        this.i.e(i);
    }

    public void setMaxDate(long j) {
        this.i.b(j);
    }

    public void setMinDate(long j) {
        this.i.g(j);
    }

    public void setOnDateChangedListener(c cVar) {
        this.i.setOnDateChangedListener(cVar);
    }

    public void setValidationCallback(d dVar) {
        this.i.f(dVar);
    }

    public COUICalendarPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.datePickerStyle);
    }

    public COUICalendarPicker(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUICalendarPicker(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICalendarPicker, i, i2);
        int i3 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUICalendarPicker_android_firstDayOfWeek, 1);
        typedArrayObtainStyledAttributes.recycle();
        this.i = a(context, attributeSet, i, i2);
        this.j = context.getResources().getDimensionPixelOffset(R$dimen.calendar_picker_max_width);
        if (i3 != 0) {
            setFirstDayOfWeek(i3);
        }
    }
}
