package com.heytap.databaseengine.model.cervicalspine;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.heytap.databaseengine.model.SportHealthData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002Bk\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012B\t\b\u0016¢\u0006\u0004\b\u0011\u0010\u0013J\n\u0010(\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010)\u001a\u00020\u0006H\u0016J\b\u0010*\u001a\u00020\u0006H\u0016J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0004J\u000e\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020\u0006J\u000e\u00100\u001a\u00020,2\u0006\u00101\u001a\u00020\u0006J\b\u00102\u001a\u00020\u0004H\u0016J\u0006\u00103\u001a\u00020\u000bJ\u0016\u00104\u001a\u00020,2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u000bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001a\u0010\r\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\u001a\u0010\u000e\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\u001a\u0010\u000f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001d¨\u00068"}, d2 = {"Lcom/heytap/databaseengine/model/cervicalspine/CervicalSpine;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "startTimestamp", "", "endTimestamp", "dataClient", "clientModel", "lowHeadSeconds", "", "wearSeconds", "goodSeconds", "mildSeconds", "heavySeconds", "lowHeadPercent", "<init>", "(Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;IIIIII)V", "()V", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "getClientModel", "setClientModel", "getLowHeadSeconds", "()I", "setLowHeadSeconds", "(I)V", "getWearSeconds", "setWearSeconds", "getGoodSeconds", "setGoodSeconds", "getMildSeconds", "setMildSeconds", "getHeavySeconds", "setHeavySeconds", "getLowHeadPercent", "setLowHeadPercent", "getSsoid", "getStartTimestamp", "getEndTimestamp", "setSsoid", "", "mSsoid", "setStartTimestamp", "mStartTimestamp", "setEndTimestamp", "mEndTimestamp", "toString", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CervicalSpine extends SportHealthData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CervicalSpine> CREATOR = new Creator();

    @Nullable
    private String clientModel;

    @Nullable
    private String dataClient;
    private long endTimestamp;
    private int goodSeconds;
    private int heavySeconds;
    private int lowHeadPercent;
    private int lowHeadSeconds;
    private int mildSeconds;

    @Nullable
    private String ssoid;
    private long startTimestamp;
    private int wearSeconds;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CervicalSpine> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CervicalSpine createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CervicalSpine(parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CervicalSpine[] newArray(int i) {
            return new CervicalSpine[i];
        }
    }

    public /* synthetic */ CervicalSpine(String str, long j, long j2, String str2, String str3, int i, int i2, int i3, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : str, j, j2, (i7 & 8) != 0 ? null : str2, (i7 & 16) != 0 ? null : str3, i, i2, i3, i4, i5, i6);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Nullable
    public final String getClientModel() {
        return this.clientModel;
    }

    @Nullable
    public final String getDataClient() {
        return this.dataClient;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public long getEndTimestamp() {
        return this.endTimestamp;
    }

    public final int getGoodSeconds() {
        return this.goodSeconds;
    }

    public final int getHeavySeconds() {
        return this.heavySeconds;
    }

    public final int getLowHeadPercent() {
        return this.lowHeadPercent;
    }

    public final int getLowHeadSeconds() {
        return this.lowHeadSeconds;
    }

    public final int getMildSeconds() {
        return this.mildSeconds;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @Nullable
    public String getSsoid() {
        return this.ssoid;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public long getStartTimestamp() {
        return this.startTimestamp;
    }

    public final int getWearSeconds() {
        return this.wearSeconds;
    }

    public final void setClientModel(@Nullable String str) {
        this.clientModel = str;
    }

    public final void setDataClient(@Nullable String str) {
        this.dataClient = str;
    }

    public final void setEndTimestamp(long mEndTimestamp) {
        this.endTimestamp = mEndTimestamp;
    }

    public final void setGoodSeconds(int i) {
        this.goodSeconds = i;
    }

    public final void setHeavySeconds(int i) {
        this.heavySeconds = i;
    }

    public final void setLowHeadPercent(int i) {
        this.lowHeadPercent = i;
    }

    public final void setLowHeadSeconds(int i) {
        this.lowHeadSeconds = i;
    }

    public final void setMildSeconds(int i) {
        this.mildSeconds = i;
    }

    public final void setSsoid(@NotNull String mSsoid) {
        Intrinsics.checkNotNullParameter(mSsoid, "mSsoid");
        this.ssoid = mSsoid;
    }

    public final void setStartTimestamp(long mStartTimestamp) {
        this.startTimestamp = mStartTimestamp;
    }

    public final void setWearSeconds(int i) {
        this.wearSeconds = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "CervicalSpine(ssoid=" + this.ssoid + ", startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", dataClient=" + this.dataClient + ", clientModel=" + this.clientModel + ", lowHeadSeconds=" + this.lowHeadSeconds + ", wearSeconds=" + this.wearSeconds + ", goodSeconds=" + this.goodSeconds + ", mildSeconds=" + this.mildSeconds + ", heavySeconds=" + this.heavySeconds + ", lowHeadPercent=" + this.lowHeadPercent + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeLong(this.startTimestamp);
        dest.writeLong(this.endTimestamp);
        dest.writeString(this.dataClient);
        dest.writeString(this.clientModel);
        dest.writeInt(this.lowHeadSeconds);
        dest.writeInt(this.wearSeconds);
        dest.writeInt(this.goodSeconds);
        dest.writeInt(this.mildSeconds);
        dest.writeInt(this.heavySeconds);
        dest.writeInt(this.lowHeadPercent);
    }

    public CervicalSpine(@Nullable String str, long j, long j2, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, int i5, int i6) {
        this.ssoid = str;
        this.startTimestamp = j;
        this.endTimestamp = j2;
        this.dataClient = str2;
        this.clientModel = str3;
        this.lowHeadSeconds = i;
        this.wearSeconds = i2;
        this.goodSeconds = i3;
        this.mildSeconds = i4;
        this.heavySeconds = i5;
        this.lowHeadPercent = i6;
    }

    public CervicalSpine() {
        this(null, 0L, 0L, null, null, 0, 0, 0, 0, 0, 0);
    }
}
