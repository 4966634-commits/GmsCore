package com.heytap.health.core.widget.charts.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.github.mikephil.charting.model.GradientColor;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class HealthGradientColor extends GradientColor implements Parcelable {
    public static final Parcelable.Creator<HealthGradientColor> CREATOR = new Parcelable.Creator<HealthGradientColor>() { // from class: com.heytap.health.core.widget.charts.data.HealthGradientColor.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HealthGradientColor createFromParcel(Parcel parcel) {
            return new HealthGradientColor(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HealthGradientColor[] newArray(int i) {
            return new HealthGradientColor[i];
        }
    };

    public HealthGradientColor(int i, int i2) {
        super(i, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "HealthGradientColor{startColor: " + getStartColor() + ", endColor: " + getEndColor() + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(getStartColor());
        parcel.writeInt(getEndColor());
    }

    public HealthGradientColor(Parcel parcel) {
        super(parcel.readInt(), parcel.readInt());
    }
}
