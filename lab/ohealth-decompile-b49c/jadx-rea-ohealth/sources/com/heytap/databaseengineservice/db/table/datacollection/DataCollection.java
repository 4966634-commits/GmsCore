package com.heytap.databaseengineservice.db.table.datacollection;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.h55;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 32\u00020\u00012\u00020\u0002:\u00013Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010B\t\b\u0016¢\u0006\u0004\b\u000f\u0010\u0011J\b\u0010 \u001a\u00020\u0004H\u0016J\b\u0010!\u001a\u00020\u000bH\u0016J\b\u0010\"\u001a\u00020\u000bH\u0016J\b\u0010#\u001a\u00020\u0004H\u0016J\b\u0010$\u001a\u00020\u0007H\u0016J\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0004J\u000e\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020\u000bJ\u000e\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020\u000bJ\u000e\u0010,\u001a\u00020&2\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010-\u001a\u00020\u0004H\u0016J\u0006\u0010.\u001a\u00020\u0007J\u0016\u0010/\u001a\u00020&2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0007R\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0006\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u0012\u0010\n\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001e\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015¨\u00064"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/datacollection/DBDataCollection;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "clientId", "date", "", DataCollection.FIELD, DataCollection.BUSINESS, "startTimestamp", "", "endTimestamp", DataCollection.COUNT, DataCollection.CONTENT, "<init>", "(Ljava/lang/String;Ljava/lang/String;IIIJJILjava/lang/String;)V", "()V", "getClientId", "()Ljava/lang/String;", "setClientId", "(Ljava/lang/String;)V", "getField", "()I", "setField", "(I)V", "getBusiness", "setBusiness", "getCount", "setCount", "getContent", "setContent", "getSsoid", "getStartTimestamp", "getEndTimestamp", "getDeviceUniqueId", "getDate", "setSsoid", "", "mSsoid", "setStartTimestamp", "mStartTimestamp", "setEndTimestamp", "mEndTimestamp", "setDate", "toString", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(primaryKeys = {"ssoid", "client_id", "date", DataCollection.FIELD, DataCollection.BUSINESS}, tableName = DataCollection.TABLE_NAME)
/* renamed from: com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection, reason: from toString */
/* loaded from: classes8.dex */
public final class DataCollection extends SportHealthData implements Parcelable {

    @NotNull
    public static final String BUSINESS = "business";

    @NotNull
    public static final String CLIENT_ID = "client_id";

    @NotNull
    public static final String CONTENT = "content";

    @NotNull
    public static final String COUNT = "count";

    @NotNull
    public static final String DATE = "date";

    @NotNull
    public static final String END_TIMESTAMP = "end_timestamp";

    @NotNull
    public static final String FIELD = "field";

    @NotNull
    public static final String SSOID = "ssoid";

    @NotNull
    public static final String START_TIMESTAMP = "start_timestamp";

    @NotNull
    public static final String TABLE_NAME = "DBDataCollection";

    @ColumnInfo(name = BUSINESS)
    private int business;

    @ColumnInfo(name = "client_id")
    @NotNull
    private String clientId;

    @ColumnInfo(name = CONTENT)
    @NotNull
    private String content;

    @ColumnInfo(name = COUNT)
    private int count;

    @ColumnInfo(name = "date")
    private int date;

    @ColumnInfo(name = "end_timestamp")
    private long endTimestamp;

    @ColumnInfo(name = FIELD)
    private int field;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    @ColumnInfo(name = "start_timestamp")
    private long startTimestamp;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DataCollection> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/datacollection/DBDataCollection$Companion;", "", "<init>", "()V", "TABLE_NAME", "", "SSOID", "CLIENT_ID", "DATE", "FIELD", "BUSINESS", "START_TIMESTAMP", "END_TIMESTAMP", "COUNT", "CONTENT", "createTable", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection$Companion, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBDataCollection(ssoid TEXT not null,client_id TEXT not null,date INTEGER not null,field INTEGER not null,business INTEGER not null,start_timestamp INTEGER not null,end_timestamp INTEGER not null,count INTEGER not null,content TEXT not null,primary key(ssoid" + Consistents.CONTACT_DOS + "client_id" + Consistents.CONTACT_DOS + "date" + Consistents.CONTACT_DOS + DataCollection.FIELD + Consistents.CONTACT_DOS + DataCollection.BUSINESS + "))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection$Creator */
    public static final class Creator implements Parcelable.Creator<DataCollection> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DataCollection createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DataCollection(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DataCollection[] newArray(int i) {
            return new DataCollection[i];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DataCollection(String str, String str2, int i, int i2, int i3, long j, long j2, int i4, String str3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i5 & 1) != 0 ? "" : str;
        str2 = (i5 & 2) != 0 ? "" : str2;
        i = (i5 & 4) != 0 ? h55.i(System.currentTimeMillis()) : i;
        int i6 = (i5 & 8) != 0 ? 1 : i2;
        int i7 = (i5 & 16) == 0 ? i3 : 1;
        long jR = (i5 & 32) != 0 ? h55.r(System.currentTimeMillis()) : j;
        this(str, str2, i, i6, i7, jR, (i5 & 64) != 0 ? jR : j2, (i5 & 128) != 0 ? 0 : i4, (i5 & 256) != 0 ? "" : str3);
    }

    @JvmStatic
    @NotNull
    public static final String createTable() {
        return INSTANCE.createTable();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int getBusiness() {
        return this.business;
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final int getCount() {
        return this.count;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public int getDate() {
        return this.date;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getDeviceUniqueId() {
        return this.clientId;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    /* renamed from: getEndTimestamp */
    public long getWorkoutStartTime() {
        return RangesKt.coerceAtLeast(this.endTimestamp, this.startTimestamp);
    }

    public final int getField() {
        return this.field;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public long getStartTimestamp() {
        return this.startTimestamp;
    }

    public final void setBusiness(int i) {
        this.business = i;
    }

    public final void setClientId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clientId = str;
    }

    public final void setContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setDate(int date) {
        this.date = date;
    }

    public final void setEndTimestamp(long mEndTimestamp) {
        this.endTimestamp = mEndTimestamp;
    }

    public final void setField(int i) {
        this.field = i;
    }

    public final void setSsoid(@NotNull String mSsoid) {
        Intrinsics.checkNotNullParameter(mSsoid, "mSsoid");
        this.ssoid = mSsoid;
    }

    public final void setStartTimestamp(long mStartTimestamp) {
        this.startTimestamp = mStartTimestamp;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "DataCollection(ssoid='" + this.ssoid + "', clientId='" + this.clientId + "', date=" + this.date + ", field=" + this.field + ", business=" + this.business + ", startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", count=" + this.count + ", content='" + this.content + "')";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.clientId);
        dest.writeInt(this.date);
        dest.writeInt(this.field);
        dest.writeInt(this.business);
        dest.writeLong(this.startTimestamp);
        dest.writeLong(this.endTimestamp);
        dest.writeInt(this.count);
        dest.writeString(this.content);
    }

    public DataCollection(@NotNull String ssoid, @NotNull String clientId, int i, int i2, int i3, long j, long j2, int i4, @NotNull String content) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(content, "content");
        this.ssoid = ssoid;
        this.clientId = clientId;
        this.date = i;
        this.field = i2;
        this.business = i3;
        this.startTimestamp = j;
        this.endTimestamp = j2;
        this.count = i4;
        this.content = content;
    }

    public DataCollection() {
        this("", "", h55.i(System.currentTimeMillis()), 1, 1, h55.r(System.currentTimeMillis()), h55.r(System.currentTimeMillis()), 0, "");
    }
}
