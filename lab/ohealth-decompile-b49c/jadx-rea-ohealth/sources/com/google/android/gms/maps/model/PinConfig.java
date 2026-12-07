package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.oplus.aiunit.vision.fm1;
import com.oplus.aiunit.vision.qks;
import com.oplus.aiunit.vision.xoh;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class PinConfig extends AbstractSafeParcelable {
    public static final int BITMAP_LENGTH_DP = 37;
    public static final int BITMAP_WIDTH_DP = 26;

    @NonNull
    public static final Parcelable.Creator<PinConfig> CREATOR = new b();
    public static final int DEFAULT_PIN_BACKGROUND_COLOR = -1424587;
    public static final int DEFAULT_PIN_BORDER_COLOR = -3857889;
    public static final int DEFAULT_PIN_GLYPH_COLOR = -5041134;
    private final int zza;
    private final int zzb;
    private final Glyph zzc;

    public static class Glyph extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<Glyph> CREATOR = new com.google.android.gms.maps.model.a();
        public static final float DEFAULT_CIRCLE_RADIUS_DP = 5.0f;
        public static final float X_COORDINATE_DP = 13.0f;
        public static final float Y_COORDINATE_DP = 13.0f;

        @Nullable
        private String zza;

        @Nullable
        private fm1 zzb;
        private int zzc;

        @ColorInt
        private int zzd;

        public Glyph(@ColorInt int i) {
            this.zzd = ViewCompat.MEASURED_STATE_MASK;
            this.zzc = i;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Glyph)) {
                return false;
            }
            Glyph glyph = (Glyph) obj;
            if (this.zzc != glyph.zzc || !qks.a(this.zza, glyph.zza) || this.zzd != glyph.zzd) {
                return false;
            }
            fm1 fm1Var = this.zzb;
            if ((fm1Var == null && glyph.zzb != null) || (fm1Var != null && glyph.zzb == null)) {
                return false;
            }
            fm1 fm1Var2 = glyph.zzb;
            if (fm1Var == null || fm1Var2 == null) {
                return true;
            }
            return qks.a(ObjectWrapper.unwrap(fm1Var.a()), ObjectWrapper.unwrap(fm1Var2.a()));
        }

        @Nullable
        public fm1 getBitmapDescriptor() {
            return this.zzb;
        }

        public int getGlyphColor() {
            return this.zzc;
        }

        @Nullable
        public String getText() {
            return this.zza;
        }

        public int getTextColor() {
            return this.zzd;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.zza, this.zzb, Integer.valueOf(this.zzc)});
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            int iA = xoh.a(parcel);
            xoh.H(parcel, 2, getText(), false);
            fm1 fm1Var = this.zzb;
            xoh.t(parcel, 3, fm1Var == null ? null : fm1Var.a().asBinder(), false);
            xoh.u(parcel, 4, getGlyphColor());
            xoh.u(parcel, 5, getTextColor());
            xoh.b(parcel, iA);
        }

        public Glyph(@Nullable fm1 fm1Var) {
            this.zzc = PinConfig.DEFAULT_PIN_GLYPH_COLOR;
            this.zzd = ViewCompat.MEASURED_STATE_MASK;
            this.zzb = fm1Var;
        }

        public Glyph(@NonNull String str) {
            this(str, ViewCompat.MEASURED_STATE_MASK);
        }

        public Glyph(@NonNull String str, @ColorInt int i) {
            this.zzc = PinConfig.DEFAULT_PIN_GLYPH_COLOR;
            this.zza = str;
            this.zzd = i;
        }

        public Glyph(String str, IBinder iBinder, int i, int i2) {
            this.zzc = PinConfig.DEFAULT_PIN_GLYPH_COLOR;
            this.zzd = ViewCompat.MEASURED_STATE_MASK;
            this.zza = str;
            this.zzb = iBinder == null ? null : new fm1(IObjectWrapper.Stub.asInterface(iBinder));
            this.zzc = i;
            this.zzd = i2;
        }
    }

    public static class a {
        public int a = PinConfig.DEFAULT_PIN_BACKGROUND_COLOR;
        public int b = PinConfig.DEFAULT_PIN_BORDER_COLOR;
        public Glyph c = new Glyph(PinConfig.DEFAULT_PIN_GLYPH_COLOR);
    }

    public PinConfig(@ColorInt int i, @ColorInt int i2, Glyph glyph) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = glyph;
    }

    @NonNull
    public static a builder() {
        return new a();
    }

    public int getBackgroundColor() {
        return this.zza;
    }

    public int getBorderColor() {
        return this.zzb;
    }

    @NonNull
    public Glyph getGlyph() {
        return this.zzc;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, getBackgroundColor());
        xoh.u(parcel, 3, getBorderColor());
        xoh.F(parcel, 4, getGlyph(), i, false);
        xoh.b(parcel, iA);
    }
}
