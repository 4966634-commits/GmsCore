package com.google.android.gms.fitness.data;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.fitness.zzkq$zzb$zzc;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.k7s;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.yoh;
import java.util.Locale;

/* loaded from: classes3.dex */
public class DataSource extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<DataSource> CREATOR;

    @RecentlyNonNull
    public static final String EXTRA_DATA_SOURCE = "vnd.google.fitness.data_source";
    public static final int TYPE_DERIVED = 1;
    public static final int TYPE_RAW = 0;
    private static final String zzlt;
    private static final String zzlu;
    private final int type;
    private final DataType zzkp;

    @Nullable
    private final Device zzlv;

    @Nullable
    private final zza zzlw;
    private final String zzlx;
    private final String zzly;

    public static final class a {
        public DataType a;
        public Device c;
        public zza d;
        public int b = -1;
        public String e = "";

        @RecentlyNonNull
        public final DataSource a() {
            ise.s(this.a != null, "Must set data type");
            ise.s(this.b >= 0, "Must set data source type");
            return new DataSource(this);
        }

        @RecentlyNonNull
        public final a b(@RecentlyNonNull DataType dataType) {
            this.a = dataType;
            return this;
        }

        @RecentlyNonNull
        public final a c(@RecentlyNonNull String str) {
            ise.b(str != null, "Must specify a valid stream name");
            this.e = str;
            return this;
        }

        @RecentlyNonNull
        public final a d(int i) {
            this.b = i;
            return this;
        }
    }

    static {
        String strName = zzkq$zzb$zzc.RAW.name();
        Locale locale = Locale.ROOT;
        zzlt = strName.toLowerCase(locale);
        zzlu = zzkq$zzb$zzc.DERIVED.name().toLowerCase(locale);
        CREATOR = new k7s();
    }

    public DataSource(DataType dataType, int i, @Nullable Device device, @Nullable zza zzaVar, String str) {
        this.zzkp = dataType;
        this.type = i;
        this.zzlv = device;
        this.zzlw = zzaVar;
        this.zzlx = str;
        StringBuilder sb = new StringBuilder();
        sb.append(zzd(i));
        sb.append(":");
        sb.append(dataType.getName());
        if (zzaVar != null) {
            sb.append(":");
            sb.append(zzaVar.getPackageName());
        }
        if (device != null) {
            sb.append(":");
            sb.append(device.getStreamIdentifier());
        }
        if (str != null) {
            sb.append(":");
            sb.append(str);
        }
        this.zzly = sb.toString();
    }

    @RecentlyNullable
    public static DataSource extract(@RecentlyNonNull Intent intent) {
        if (intent == null) {
            return null;
        }
        return (DataSource) yoh.b(intent, EXTRA_DATA_SOURCE, CREATOR);
    }

    private static String zzd(int i) {
        return i != 0 ? i != 1 ? zzlu : zzlu : zzlt;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof DataSource) {
            return this.zzly.equals(((DataSource) obj).zzly);
        }
        return false;
    }

    @RecentlyNullable
    public String getAppPackageName() {
        zza zzaVar = this.zzlw;
        if (zzaVar == null) {
            return null;
        }
        return zzaVar.getPackageName();
    }

    @RecentlyNonNull
    public DataType getDataType() {
        return this.zzkp;
    }

    @RecentlyNullable
    public Device getDevice() {
        return this.zzlv;
    }

    @RecentlyNonNull
    public String getStreamIdentifier() {
        return this.zzly;
    }

    @RecentlyNonNull
    public String getStreamName() {
        return this.zzlx;
    }

    public int getType() {
        return this.type;
    }

    public int hashCode() {
        return this.zzly.hashCode();
    }

    @RecentlyNonNull
    public final String toDebugString() {
        String strConcat;
        String string;
        int i = this.type;
        String str = i != 0 ? i != 1 ? "?" : "d" : "r";
        String strZzm = this.zzkp.zzm();
        zza zzaVar = this.zzlw;
        String strConcat2 = "";
        if (zzaVar == null) {
            strConcat = "";
        } else if (zzaVar.equals(zza.zzlb)) {
            strConcat = ":gms";
        } else {
            String strValueOf = String.valueOf(this.zzlw.getPackageName());
            strConcat = strValueOf.length() != 0 ? ":".concat(strValueOf) : new String(":");
        }
        Device device = this.zzlv;
        if (device != null) {
            String model = device.getModel();
            String uid = this.zzlv.getUid();
            StringBuilder sb = new StringBuilder(String.valueOf(model).length() + 2 + String.valueOf(uid).length());
            sb.append(":");
            sb.append(model);
            sb.append(":");
            sb.append(uid);
            string = sb.toString();
        } else {
            string = "";
        }
        String str2 = this.zzlx;
        if (str2 != null) {
            String strValueOf2 = String.valueOf(str2);
            strConcat2 = strValueOf2.length() != 0 ? ":".concat(strValueOf2) : new String(":");
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + String.valueOf(strZzm).length() + String.valueOf(strConcat).length() + String.valueOf(string).length() + String.valueOf(strConcat2).length());
        sb2.append(str);
        sb2.append(":");
        sb2.append(strZzm);
        sb2.append(strConcat);
        sb2.append(string);
        sb2.append(strConcat2);
        return sb2.toString();
    }

    @RecentlyNonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("DataSource{");
        sb.append(zzd(this.type));
        if (this.zzlw != null) {
            sb.append(":");
            sb.append(this.zzlw);
        }
        if (this.zzlv != null) {
            sb.append(":");
            sb.append(this.zzlv);
        }
        if (this.zzlx != null) {
            sb.append(":");
            sb.append(this.zzlx);
        }
        sb.append(":");
        sb.append(this.zzkp);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, getDataType(), i, false);
        xoh.u(parcel, 3, getType());
        xoh.F(parcel, 4, getDevice(), i, false);
        xoh.F(parcel, 5, this.zzlw, i, false);
        xoh.H(parcel, 6, getStreamName(), false);
        xoh.b(parcel, iA);
    }

    @Nullable
    public final zza zzj() {
        return this.zzlw;
    }

    private DataSource(a aVar) {
        this(aVar.a, aVar.b, aVar.c, aVar.d, aVar.e);
    }
}
