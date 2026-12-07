package com.google.android.libraries.wear.companion.calendar;

import androidx.annotation.ColorInt;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/google/android/libraries/wear/companion/calendar/Calendar;", "", "id", "", "name", "", "color", "isEnabled", "", "isDefault", "<init>", "(ILjava/lang/String;IZZ)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getColor", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "java.com.google.android.libraries.wear.companion.calendar_calendar"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Calendar {

    /* renamed from: zza, reason: from toString */
    private final int id;

    /* renamed from: zzb, reason: from toString */
    private final String name;

    /* renamed from: zzc, reason: from toString */
    private final int color;

    /* renamed from: zzd, reason: from toString */
    private final boolean isEnabled;

    /* renamed from: zze, reason: from toString */
    private final boolean isDefault;

    public Calendar(int i, String name, @ColorInt int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = i;
        this.name = name;
        this.color = i2;
        this.isEnabled = z;
        this.isDefault = z2;
    }

    public static /* synthetic */ Calendar copy$default(Calendar calendar, int i, String str, int i2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = calendar.id;
        }
        if ((i3 & 2) != 0) {
            str = calendar.name;
        }
        if ((i3 & 4) != 0) {
            i2 = calendar.color;
        }
        if ((i3 & 8) != 0) {
            z = calendar.isEnabled;
        }
        if ((i3 & 16) != 0) {
            z2 = calendar.isDefault;
        }
        boolean z3 = z2;
        int i4 = i2;
        return calendar.copy(i, str, i4, z, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsDefault() {
        return this.isDefault;
    }

    public final Calendar copy(int id, String name, @ColorInt int color, boolean isEnabled, boolean isDefault) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new Calendar(id, name, color, isEnabled, isDefault);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Calendar)) {
            return false;
        }
        Calendar calendar = (Calendar) other;
        return this.id == calendar.id && Intrinsics.areEqual(this.name, calendar.name) && this.color == calendar.color && this.isEnabled == calendar.isEnabled && this.isDefault == calendar.isDefault;
    }

    public final int getColor() {
        return this.color;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.color)) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Boolean.hashCode(this.isDefault);
    }

    public final boolean isDefault() {
        return this.isDefault;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public String toString() {
        int i = this.id;
        int length = String.valueOf(i).length();
        String str = this.name;
        int length2 = String.valueOf(str).length();
        int i2 = this.color;
        int length3 = String.valueOf(i2).length();
        boolean z = this.isEnabled;
        int length4 = String.valueOf(z).length();
        boolean z2 = this.isDefault;
        StringBuilder sb = new StringBuilder(length + 19 + length2 + 8 + length3 + 12 + length4 + 12 + String.valueOf(z2).length() + 1);
        sb.append("Calendar(id=");
        sb.append(i);
        sb.append(", name=");
        sb.append(str);
        sb.append(", color=");
        sb.append(i2);
        sb.append(", isEnabled=");
        sb.append(z);
        sb.append(", isDefault=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }
}
