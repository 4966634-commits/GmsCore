package com.google.android.gms.fitness.data;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.bas;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.knq;
import com.oplus.aiunit.vision.sc9;
import com.oplus.aiunit.vision.xoh;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class Value extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<Value> CREATOR = new knq();
    private final int format;
    private float value;
    private boolean zzos;

    @Nullable
    private String zzot;

    @Nullable
    private Map<String, MapValue> zzou;

    @Nullable
    private int[] zzov;

    @Nullable
    private float[] zzow;

    @Nullable
    private byte[] zzox;

    public Value(int i) {
        this(i, false, 0.0f, null, null, null, null, null);
    }

    @RecentlyNonNull
    public final String asActivity() {
        return bas.a(asInt());
    }

    public final float asFloat() {
        ise.s(this.format == 2, "Value is not in float format");
        return this.value;
    }

    public final int asInt() {
        ise.s(this.format == 1, "Value is not in int format");
        return Float.floatToRawIntBits(this.value);
    }

    @RecentlyNonNull
    public final String asString() {
        ise.s(this.format == 3, "Value is not in string format");
        String str = this.zzot;
        return str == null ? "" : str;
    }

    @Deprecated
    public final void clearKey(@RecentlyNonNull String str) {
        ise.s(this.format == 4, "Attempting to set a key's value to a field that is not in FLOAT_MAP format.  Please check the data type definition and use the right format.");
        Map<String, MapValue> map = this.zzou;
        if (map != null) {
            map.remove(str);
        }
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Value)) {
            return false;
        }
        Value value = (Value) obj;
        int i = this.format;
        if (i == value.format && this.zzos == value.zzos) {
            if (i != 1) {
                return i != 3 ? i != 4 ? i != 5 ? i != 6 ? i != 7 ? this.value == value.value : Arrays.equals(this.zzox, value.zzox) : Arrays.equals(this.zzow, value.zzow) : Arrays.equals(this.zzov, value.zzov) : icd.a(this.zzou, value.zzou) : icd.a(this.zzot, value.zzot);
            }
            if (asInt() == value.asInt()) {
                return true;
            }
        }
        return false;
    }

    public final int getFormat() {
        return this.format;
    }

    @RecentlyNullable
    public final Float getKeyValue(@RecentlyNonNull String str) {
        ise.s(this.format == 4, "Value is not in float map format");
        Map<String, MapValue> map = this.zzou;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return Float.valueOf(this.zzou.get(str).asFloat());
    }

    public final int hashCode() {
        return icd.b(Float.valueOf(this.value), this.zzot, this.zzou, this.zzov, this.zzow, this.zzox);
    }

    public final boolean isSet() {
        return this.zzos;
    }

    @Deprecated
    public final void setActivity(@RecentlyNonNull String str) {
        setInt(bas.b(str));
    }

    @Deprecated
    public final void setFloat(float f) {
        ise.s(this.format == 2, "Attempting to set an float value to a field that is not in FLOAT format.  Please check the data type definition and use the right format.");
        this.zzos = true;
        this.value = f;
    }

    @Deprecated
    public final void setInt(int i) {
        ise.s(this.format == 1, "Attempting to set an int value to a field that is not in INT32 format.  Please check the data type definition and use the right format.");
        this.zzos = true;
        this.value = Float.intBitsToFloat(i);
    }

    @Deprecated
    public final void setKeyValue(@RecentlyNonNull String str, float f) {
        ise.s(this.format == 4, "Attempting to set a key's value to a field that is not in FLOAT_MAP format.  Please check the data type definition and use the right format.");
        this.zzos = true;
        if (this.zzou == null) {
            this.zzou = new HashMap();
        }
        this.zzou.put(str, MapValue.zza(f));
    }

    @Deprecated
    public final void setString(@RecentlyNonNull String str) {
        ise.s(this.format == 3, "Attempting to set a string value to a field that is not in STRING format.  Please check the data type definition and use the right format.");
        this.zzos = true;
        this.zzot = str;
    }

    @RecentlyNonNull
    public final String toString() {
        if (!this.zzos) {
            return "unset";
        }
        switch (this.format) {
            case 3:
                String str = this.zzot;
                if (str == null) {
                }
                break;
            case 4:
                if (this.zzou != null) {
                    break;
                }
                break;
            case 7:
                byte[] bArr = this.zzox;
                if (bArr != null && (r3 = sc9.a(bArr, 0, bArr.length, false)) != null) {
                }
                break;
        }
        return "";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        Bundle bundle;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, getFormat());
        xoh.g(parcel, 2, isSet());
        xoh.q(parcel, 3, this.value);
        xoh.H(parcel, 4, this.zzot, false);
        if (this.zzou == null) {
            bundle = null;
        } else {
            bundle = new Bundle(this.zzou.size());
            for (Map.Entry<String, MapValue> entry : this.zzou.entrySet()) {
                bundle.putParcelable(entry.getKey(), entry.getValue());
            }
        }
        xoh.j(parcel, 5, bundle, false);
        xoh.v(parcel, 6, this.zzov, false);
        xoh.r(parcel, 7, this.zzow, false);
        xoh.l(parcel, 8, this.zzox, false);
        xoh.b(parcel, iA);
    }

    @Deprecated
    public final void zza(@RecentlyNonNull Map<String, Float> map) {
        ise.s(this.format == 4, "Attempting to set a float map value to a field that is not in FLOAT_MAP format.  Please check the data type definition and use the right format.");
        this.zzos = true;
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Float> entry : map.entrySet()) {
            map2.put(entry.getKey(), MapValue.zza(entry.getValue().floatValue()));
        }
        this.zzou = map2;
    }

    public Value(int i, boolean z, float f, @Nullable String str, @Nullable Bundle bundle, @Nullable int[] iArr, @Nullable float[] fArr, @Nullable byte[] bArr) {
        ArrayMap arrayMap;
        this.format = i;
        this.zzos = z;
        this.value = f;
        this.zzot = str;
        if (bundle == null) {
            arrayMap = null;
        } else {
            bundle.setClassLoader((ClassLoader) ise.l(MapValue.class.getClassLoader()));
            arrayMap = new ArrayMap(bundle.size());
            for (String str2 : bundle.keySet()) {
                arrayMap.put(str2, (MapValue) ise.l((MapValue) bundle.getParcelable(str2)));
            }
        }
        this.zzou = arrayMap;
        this.zzov = iArr;
        this.zzow = fArr;
        this.zzox = bArr;
    }
}
