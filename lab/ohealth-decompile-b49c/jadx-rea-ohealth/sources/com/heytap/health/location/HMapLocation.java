package com.heytap.health.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b,\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\"\u0010\u001b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R\"\u0010*\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001c\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010\u001fR\"\u0010-\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\"\u001a\u0004\b.\u0010$\"\u0004\b/\u0010&R$\u00100\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u0010\"\u0004\b3\u00104R$\u00105\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00101\u001a\u0004\b6\u0010\u0010\"\u0004\b7\u00104R$\u00108\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00101\u001a\u0004\b9\u0010\u0010\"\u0004\b:\u00104R\"\u0010;\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010\u001c\u001a\u0004\b<\u0010\r\"\u0004\b=\u0010\u001fR$\u0010>\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u00101\u001a\u0004\b?\u0010\u0010\"\u0004\b@\u00104R$\u0010A\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u00101\u001a\u0004\bB\u0010\u0010\"\u0004\bC\u00104R\"\u0010D\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010\u001c\u001a\u0004\bE\u0010\r\"\u0004\bF\u0010\u001fR$\u0010G\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u00101\u001a\u0004\bH\u0010\u0010\"\u0004\bI\u00104¨\u0006L"}, d2 = {"Lcom/heytap/health/location/HMapLocation;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "", "latitude", "D", "getLatitude", "()D", "setLatitude", "(D)V", "longitude", "getLongitude", "setLongitude", "gpsAccuracyStatus", "I", "getGpsAccuracyStatus", "setGpsAccuracyStatus", "(I)V", "", "bearing", UserInfo.SEX_FEMALE, "getBearing", "()F", "setBearing", "(F)V", RecordCombinedLineChart.KEY_SPEED, "getSpeed", "setSpeed", "conScenario", "getConScenario", "setConScenario", "accuracy", "getAccuracy", "setAccuracy", "city", "Ljava/lang/String;", "getCity", "setCity", "(Ljava/lang/String;)V", "district", "getDistrict", "setDistrict", "adCode", "getAdCode", "setAdCode", "locType", "getLocType", "setLocType", "province", "getProvince", "setProvince", "addrStr", "getAddrStr", "setAddrStr", "errorCode", "getErrorCode", "setErrorCode", "coordType", "getCoordType", "setCoordType", "CREATOR", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "location_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HMapLocation implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private float accuracy;

    @Nullable
    private String adCode;

    @Nullable
    private String addrStr;
    private float bearing;

    @Nullable
    private String city;
    private int conScenario;

    @Nullable
    private String coordType;

    @Nullable
    private String district;
    private int errorCode;
    private int gpsAccuracyStatus;
    private double latitude;
    private int locType;
    private double longitude;

    @Nullable
    private String province;
    private float speed;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/location/HMapLocation$a;", "Landroid/os/Parcelable$Creator;", "Lcom/heytap/health/location/HMapLocation;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/os/Parcel;)Lcom/heytap/health/location/HMapLocation;", "", "size", "", "b", "(I)[Lcom/heytap/health/location/HMapLocation;", "location_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.location.HMapLocation$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<HMapLocation> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HMapLocation createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HMapLocation(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HMapLocation[] newArray(int size) {
            return new HMapLocation[size];
        }

        public Companion() {
        }
    }

    public HMapLocation() {
        this.gpsAccuracyStatus = -1;
        this.city = "";
        this.district = "";
        this.adCode = "";
        this.locType = -1;
        this.province = "";
        this.addrStr = "";
        this.errorCode = -1;
        this.coordType = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final float getAccuracy() {
        return this.accuracy;
    }

    @Nullable
    public final String getAdCode() {
        return this.adCode;
    }

    @Nullable
    public final String getAddrStr() {
        return this.addrStr;
    }

    public final float getBearing() {
        return this.bearing;
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    public final int getConScenario() {
        return this.conScenario;
    }

    @Nullable
    public final String getCoordType() {
        return this.coordType;
    }

    @Nullable
    public final String getDistrict() {
        return this.district;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final int getGpsAccuracyStatus() {
        return this.gpsAccuracyStatus;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final int getLocType() {
        return this.locType;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    @Nullable
    public final String getProvince() {
        return this.province;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final void setAccuracy(float f) {
        this.accuracy = f;
    }

    public final void setAdCode(@Nullable String str) {
        this.adCode = str;
    }

    public final void setAddrStr(@Nullable String str) {
        this.addrStr = str;
    }

    public final void setBearing(float f) {
        this.bearing = f;
    }

    public final void setCity(@Nullable String str) {
        this.city = str;
    }

    public final void setConScenario(int i) {
        this.conScenario = i;
    }

    public final void setCoordType(@Nullable String str) {
        this.coordType = str;
    }

    public final void setDistrict(@Nullable String str) {
        this.district = str;
    }

    public final void setErrorCode(int i) {
        this.errorCode = i;
    }

    public final void setGpsAccuracyStatus(int i) {
        this.gpsAccuracyStatus = i;
    }

    public final void setLatitude(double d) {
        this.latitude = d;
    }

    public final void setLocType(int i) {
        this.locType = i;
    }

    public final void setLongitude(double d) {
        this.longitude = d;
    }

    public final void setProvince(@Nullable String str) {
        this.province = str;
    }

    public final void setSpeed(float f) {
        this.speed = f;
    }

    @NotNull
    public String toString() {
        return "HMapLocation(latitude=" + this.latitude + ", longitude=" + this.longitude + ", gpsAccuracyStatus=" + this.gpsAccuracyStatus + ", bearing=" + this.bearing + ", speed=" + this.speed + ", conScenario=" + this.conScenario + ", accuracy=" + this.accuracy + ", city=" + this.city + ", district=" + this.district + ", adCode=" + this.adCode + ", locType=" + this.locType + ", province=" + this.province + ", addrStr=" + this.addrStr + ", errorCode=" + this.errorCode + ", coordType=" + this.coordType + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeDouble(this.latitude);
        parcel.writeDouble(this.longitude);
        parcel.writeInt(this.gpsAccuracyStatus);
        parcel.writeFloat(this.bearing);
        parcel.writeFloat(this.speed);
        parcel.writeInt(this.conScenario);
        parcel.writeFloat(this.accuracy);
        parcel.writeString(this.city);
        parcel.writeString(this.district);
        parcel.writeString(this.adCode);
        parcel.writeInt(this.locType);
        parcel.writeString(this.province);
        parcel.writeString(this.addrStr);
        parcel.writeInt(this.errorCode);
        parcel.writeString(this.coordType);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HMapLocation(@NotNull Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.latitude = parcel.readDouble();
        this.longitude = parcel.readDouble();
        this.gpsAccuracyStatus = parcel.readInt();
        this.bearing = parcel.readFloat();
        this.speed = parcel.readFloat();
        this.conScenario = parcel.readInt();
        this.accuracy = parcel.readFloat();
        this.city = parcel.readString();
        this.district = parcel.readString();
        this.adCode = parcel.readString();
        this.locType = parcel.readInt();
        this.province = parcel.readString();
        this.addrStr = parcel.readString();
        this.errorCode = parcel.readInt();
        this.coordType = parcel.readString();
    }
}
