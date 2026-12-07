package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@zzv
/* loaded from: classes3.dex */
public class AppTheme extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<AppTheme> CREATOR = new zzb();
    private int zza;
    private int zzb;
    private int zzc;
    private int zzd;
    private int zze;

    @zzv
    public static class Builder {
        private final AppTheme zza = new AppTheme();

        @zzv
        public Builder() {
        }

        @NonNull
        @zzv
        public AppTheme build() {
            return this.zza;
        }

        public int getColorTheme() {
            return this.zza.zza();
        }

        public int getDeviceExperience() {
            return this.zza.zzi();
        }

        public int getDynamicColor() {
            return this.zza.zzc();
        }

        public int getScreenAlignment() {
            return this.zza.zze();
        }

        public int getScreenItemsSize() {
            return this.zza.zzg();
        }

        @NonNull
        @zzv
        public Builder setColorTheme(int i) {
            this.zza.zzb(i);
            return this;
        }

        @NonNull
        @zzv
        public Builder setDeviceExperience(int i) {
            this.zza.zzj(i);
            return this;
        }

        @NonNull
        @zzv
        public Builder setDynamicColor(int i) {
            this.zza.zzd(i);
            return this;
        }

        @NonNull
        @zzv
        public Builder setScreenAlignment(int i) {
            this.zza.zzf(i);
            return this;
        }

        @NonNull
        @zzv
        public Builder setScreenItemsSize(int i) {
            this.zza.zzh(i);
            return this;
        }
    }

    @Target({ElementType.TYPE_USE, ElementType.PARAMETER})
    @zzv
    @Retention(RetentionPolicy.SOURCE)
    public @interface ColorTheme {

        @zzv
        public static final int DARK = 3;

        @zzv
        public static final int DEFAULT = 0;

        @zzv
        public static final int LIGHT = 2;

        @zzv
        public static final int SYSTEM = 1;
    }

    @Target({ElementType.TYPE_USE, ElementType.PARAMETER})
    @zzv
    @Retention(RetentionPolicy.SOURCE)
    public @interface DeviceExperience {

        @zzv
        public static final int DEFAULT = 0;

        @zzv
        public static final int MATERIAL3 = 1;
    }

    @Target({ElementType.TYPE_USE, ElementType.PARAMETER})
    @zzv
    @Retention(RetentionPolicy.SOURCE)
    public @interface DynamicColor {

        @zzv
        public static final int DEFAULT = 0;

        @zzv
        public static final int DISABLED = 2;

        @zzv
        public static final int ENABLED = 1;
    }

    @Target({ElementType.TYPE_USE, ElementType.PARAMETER})
    @zzv
    @Retention(RetentionPolicy.SOURCE)
    public @interface ScreenAlignment {

        @zzv
        public static final int CENTER = 2;

        @zzv
        public static final int DEFAULT = 0;

        @zzv
        public static final int START = 1;
    }

    @Target({ElementType.TYPE_USE, ElementType.PARAMETER})
    @zzv
    @Retention(RetentionPolicy.SOURCE)
    public @interface ScreenItemsSize {

        @zzv
        public static final int DEFAULT = 0;

        @zzv
        public static final int LARGE = 3;

        @zzv
        public static final int MEDIUM = 2;

        @zzv
        public static final int SMALL = 1;
    }

    public AppTheme() {
        this.zza = 0;
        this.zzb = 0;
        this.zzc = 0;
        this.zzd = 0;
        this.zze = 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppTheme)) {
            return false;
        }
        AppTheme appTheme = (AppTheme) obj;
        return this.zzb == appTheme.zzb && this.zza == appTheme.zza && this.zzc == appTheme.zzc && this.zzd == appTheme.zzd && this.zze == appTheme.zze;
    }

    @zzv
    public int getColorTheme() {
        int i = this.zza;
        if (i == 0) {
            return 1;
        }
        return i;
    }

    @zzv
    public int getDeviceExperience() {
        return this.zze;
    }

    @zzv
    public int getDynamicColor() {
        int i = this.zzb;
        if (i == 0) {
            return 1;
        }
        return i;
    }

    @zzv
    public int getScreenAlignment() {
        int i = this.zzc;
        if (i == 0) {
            return 1;
        }
        return i;
    }

    @zzv
    public int getScreenItemsSize() {
        int i = this.zzd;
        if (i == 0) {
            return 3;
        }
        return i;
    }

    public final int hashCode() {
        return (((((((this.zzb * 31) + this.zza) * 31) + this.zzc) * 31) + this.zzd) * 31) + this.zze;
    }

    @NonNull
    public final String toString() {
        int i = this.zze;
        int i2 = this.zza;
        int i3 = this.zzb;
        int i4 = this.zzd;
        int i5 = this.zzc;
        int length = String.valueOf(i).length();
        int length2 = String.valueOf(i2).length();
        int length3 = String.valueOf(i3).length();
        StringBuilder sb = new StringBuilder(length + 44 + length2 + 14 + length3 + 19 + String.valueOf(i4).length() + 19 + String.valueOf(i5).length() + 1);
        sb.append("AppTheme {, deviceExperience =");
        sb.append(i);
        sb.append(", colorTheme =");
        sb.append(i2);
        sb.append("dynamicColor =");
        sb.append(i3);
        sb.append(", screenItemsSize =");
        sb.append(i4);
        sb.append(", screenAlignment =");
        sb.append(i5);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, getColorTheme());
        xoh.u(parcel, 2, getDynamicColor());
        xoh.u(parcel, 3, getScreenAlignment());
        xoh.u(parcel, 4, getScreenItemsSize());
        xoh.u(parcel, 5, getDeviceExperience());
        xoh.b(parcel, iA);
    }

    public final /* synthetic */ int zza() {
        return this.zza;
    }

    public final /* synthetic */ void zzb(int i) {
        this.zza = i;
    }

    public final /* synthetic */ int zzc() {
        return this.zzb;
    }

    public final /* synthetic */ void zzd(int i) {
        this.zzb = i;
    }

    public final /* synthetic */ int zze() {
        return this.zzc;
    }

    public final /* synthetic */ void zzf(int i) {
        this.zzc = i;
    }

    public final /* synthetic */ int zzg() {
        return this.zzd;
    }

    public final /* synthetic */ void zzh(int i) {
        this.zzd = i;
    }

    public final /* synthetic */ int zzi() {
        return this.zze;
    }

    public final /* synthetic */ void zzj(int i) {
        this.zze = i;
    }

    public AppTheme(int i, int i2, int i3, int i4, int i5) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = i4;
        this.zze = i5;
    }
}
