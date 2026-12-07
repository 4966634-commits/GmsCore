package com.heytap.databaseengineservice.db.table.snore;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.sporthealth.blib.Consistents;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\bC\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 Y2\u00020\u00012\u00020\u0002:\u0001YBÛ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dB\t\b\u0016¢\u0006\u0004\b\u001c\u0010\u001eJ\b\u0010O\u001a\u00020\u0004H\u0016J\u000e\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\u0004J\b\u0010S\u001a\u00020\u0004H\u0016J\u0006\u0010T\u001a\u00020\u000bJ\u0016\u0010U\u001a\u00020Q2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020\u000bR\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\u001e\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001e\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00100\"\u0004\b4\u00102R\u001e\u0010\u000f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010,\"\u0004\b6\u0010.R\u001e\u0010\u0010\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010,\"\u0004\b8\u0010.R\u001e\u0010\u0011\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00100\"\u0004\b:\u00102R\u001e\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010,\"\u0004\b<\u0010.R\u001e\u0010\u0013\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u00100\"\u0004\b>\u00102R \u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010 \"\u0004\b@\u0010\"R\u001e\u0010\u0015\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010,\"\u0004\bB\u0010.R\u001e\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010,\"\u0004\bD\u0010.R\u001e\u0010\u0017\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010,\"\u0004\bF\u0010.R\u001e\u0010\u0018\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010,\"\u0004\bH\u0010.R\u001e\u0010\u0019\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010$\"\u0004\bJ\u0010&R\u001e\u0010\u001a\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010,\"\u0004\bL\u0010.R\u001e\u0010\u001b\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010,\"\u0004\bN\u0010.¨\u0006Z"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/snore/DBSnoreOsaSummarize;", "Lcom/heytap/databaseengine/model/SportHealthData;", "Landroid/os/Parcelable;", "ssoid", "", "dataClient", "dataCreatedTimestamp", "", "recordStartTimestamp", "recordEndTimestamp", "resultCode", "", DBSnoreOsaSummarize.AI, "", DBSnoreOsaSummarize.REI, "snoreNum", "validSignalLen", "snoreFreq", "totalSignalLen", "meanRespRate", "snoreFeats", "silencedRatio", "silencedTime", "audioStates", "syncStatus", "modifiedTimestamp", "display", "updated", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJJIFFIIFIFLjava/lang/String;IIIIJII)V", "()V", "getDataClient", "()Ljava/lang/String;", "setDataClient", "(Ljava/lang/String;)V", "getDataCreatedTimestamp", "()J", "setDataCreatedTimestamp", "(J)V", "getRecordStartTimestamp", "setRecordStartTimestamp", "getRecordEndTimestamp", "setRecordEndTimestamp", "getResultCode", "()I", "setResultCode", "(I)V", "getAi", "()F", "setAi", "(F)V", "getRei", "setRei", "getSnoreNum", "setSnoreNum", "getValidSignalLen", "setValidSignalLen", "getSnoreFreq", "setSnoreFreq", "getTotalSignalLen", "setTotalSignalLen", "getMeanRespRate", "setMeanRespRate", "getSnoreFeats", "setSnoreFeats", "getSilencedRatio", "setSilencedRatio", "getSilencedTime", "setSilencedTime", "getAudioStates", "setAudioStates", "getSyncStatus", "setSyncStatus", "getModifiedTimestamp", "setModifiedTimestamp", "getDisplay", "setDisplay", "getUpdated", "setUpdated", "getSsoid", "setSsoid", "", "mSsoid", "toString", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Entity(primaryKeys = {"ssoid", "data_client", "data_created_timestamp"}, tableName = DBSnoreOsaSummarize.TABLE_NAME)
/* loaded from: classes8.dex */
public final class DBSnoreOsaSummarize extends SportHealthData implements Parcelable {

    @NotNull
    public static final String AI = "ai";

    @NotNull
    public static final String AUDIO_STATES = "audio_states";

    @NotNull
    public static final String DATA_CLIENT = "data_client";

    @NotNull
    public static final String DATA_CREATED_TIMESTAMP = "data_created_timestamp";

    @NotNull
    public static final String DISPLAY = "display";

    @NotNull
    public static final String MEAN_RESP_RATE = "mean_resp_rate";

    @NotNull
    public static final String MODIFIED_TIMESTAMP = "modified_timestamp";

    @NotNull
    public static final String RECORD_END_TIMESTAMP = "record_end_timestamp";

    @NotNull
    public static final String RECORD_START_TIMESTAMP = "record_start_timestamp";

    @NotNull
    public static final String REI = "rei";

    @NotNull
    public static final String RESULT_CODE = "result_code";

    @NotNull
    public static final String SILENCED_RATIO = "silenced_ratio";

    @NotNull
    public static final String SILENCED_TIME = "silenced_time";

    @NotNull
    public static final String SNORE_FEATURES = "snore_features";

    @NotNull
    public static final String SNORE_FREQ = "snore_freq";

    @NotNull
    public static final String SNORE_NUM = "snore_num";

    @NotNull
    public static final String SSOID = "ssoid";

    @NotNull
    public static final String SYNC_STATUS = "sync_status";

    @NotNull
    public static final String TABLE_NAME = "DBSnoreOsaSummarize";

    @NotNull
    public static final String TOTAL_SIGNAL_LEN = "total_signal_len";

    @NotNull
    public static final String UPDATED = "updated";

    @NotNull
    public static final String VALID_SIGNAL_LEN = "valid_signal_len";

    @ColumnInfo(name = AI)
    private float ai;

    @ColumnInfo(name = AUDIO_STATES)
    private int audioStates;

    @ColumnInfo(name = "data_client")
    @NotNull
    private String dataClient;

    @ColumnInfo(name = "data_created_timestamp")
    private long dataCreatedTimestamp;

    @ColumnInfo(name = "display")
    private int display;

    @ColumnInfo(name = MEAN_RESP_RATE)
    private float meanRespRate;

    @ColumnInfo(name = "modified_timestamp")
    private long modifiedTimestamp;

    @ColumnInfo(name = "record_end_timestamp")
    private long recordEndTimestamp;

    @ColumnInfo(name = "record_start_timestamp")
    private long recordStartTimestamp;

    @ColumnInfo(name = REI)
    private float rei;

    @ColumnInfo(name = "result_code")
    private int resultCode;

    @ColumnInfo(name = SILENCED_RATIO)
    private int silencedRatio;

    @ColumnInfo(name = SILENCED_TIME)
    private int silencedTime;

    @ColumnInfo(name = SNORE_FEATURES)
    @Nullable
    private String snoreFeats;

    @ColumnInfo(name = SNORE_FREQ)
    private float snoreFreq;

    @ColumnInfo(name = SNORE_NUM)
    private int snoreNum;

    @ColumnInfo(name = "ssoid")
    @NotNull
    private String ssoid;

    @ColumnInfo(name = "sync_status")
    private int syncStatus;

    @ColumnInfo(name = "total_signal_len")
    private int totalSignalLen;

    @ColumnInfo(name = "updated")
    private int updated;

    @ColumnInfo(name = VALID_SIGNAL_LEN)
    private int validSignalLen;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<DBSnoreOsaSummarize> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001b\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/heytap/databaseengineservice/db/table/snore/DBSnoreOsaSummarize$Companion;", "", "<init>", "()V", "TABLE_NAME", "", "SSOID", "DATA_CLIENT", "DATA_CREATED_TIMESTAMP", "RECORD_START_TIMESTAMP", "RECORD_END_TIMESTAMP", "RESULT_CODE", "AI", "REI", "SNORE_NUM", "VALID_SIGNAL_LEN", "SNORE_FREQ", "TOTAL_SIGNAL_LEN", "MEAN_RESP_RATE", "SNORE_FEATURES", "SILENCED_RATIO", "SILENCED_TIME", "AUDIO_STATES", "SYNC_STATUS", "MODIFIED_TIMESTAMP", "DISPLAY", "UPDATED", "createTable", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String createTable() {
            String str = "create table if not exists DBSnoreOsaSummarize(ssoid TEXT not null,data_client TEXT not null,data_created_timestamp INTEGER not null,record_start_timestamp INTEGER not null,record_end_timestamp INTEGER not null,result_code INTEGER not null,ai REAL not null,rei REAL not null,snore_num INTEGER not null,valid_signal_len INTEGER not null,snore_freq REAL not null,total_signal_len INTEGER not null,mean_resp_rate REAL not null,snore_features TEXT,sync_status INTEGER not null,modified_timestamp INTEGER not null,display INTEGER not null,updated INTEGER not null,primary key(ssoid" + Consistents.CONTACT_DOS + "data_client" + Consistents.CONTACT_DOS + "data_created_timestamp))";
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DBSnoreOsaSummarize> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBSnoreOsaSummarize createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DBSnoreOsaSummarize(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readFloat(), parcel.readFloat(), parcel.readInt(), parcel.readInt(), parcel.readFloat(), parcel.readInt(), parcel.readFloat(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DBSnoreOsaSummarize[] newArray(int i) {
            return new DBSnoreOsaSummarize[i];
        }
    }

    public /* synthetic */ DBSnoreOsaSummarize(String str, String str2, long j, long j2, long j3, int i, float f, float f2, int i2, int i3, float f3, int i4, float f4, String str3, int i5, int i6, int i7, int i8, long j4, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) == 0 ? str2 : "", (i11 & 4) != 0 ? 0L : j, (i11 & 8) != 0 ? 0L : j2, (i11 & 16) != 0 ? 0L : j3, (i11 & 32) != 0 ? 0 : i, (i11 & 64) != 0 ? 0.0f : f, (i11 & 128) != 0 ? 0.0f : f2, (i11 & 256) != 0 ? 0 : i2, (i11 & 512) != 0 ? 0 : i3, (i11 & 1024) != 0 ? 0.0f : f3, (i11 & 2048) != 0 ? 0 : i4, (i11 & 4096) != 0 ? 0.0f : f4, (i11 & 8192) != 0 ? null : str3, (i11 & 16384) != 0 ? 0 : i5, (i11 & 32768) != 0 ? 0 : i6, (i11 & 65536) != 0 ? 0 : i7, (i11 & 131072) != 0 ? 0 : i8, (i11 & 262144) != 0 ? 0L : j4, (i11 & 524288) != 0 ? 1 : i9, (i11 & 1048576) != 0 ? 0 : i10);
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

    public final float getAi() {
        return this.ai;
    }

    public final int getAudioStates() {
        return this.audioStates;
    }

    @NotNull
    public final String getDataClient() {
        return this.dataClient;
    }

    public final long getDataCreatedTimestamp() {
        return this.dataCreatedTimestamp;
    }

    public final int getDisplay() {
        return this.display;
    }

    public final float getMeanRespRate() {
        return this.meanRespRate;
    }

    public final long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public final long getRecordEndTimestamp() {
        return this.recordEndTimestamp;
    }

    public final long getRecordStartTimestamp() {
        return this.recordStartTimestamp;
    }

    public final float getRei() {
        return this.rei;
    }

    public final int getResultCode() {
        return this.resultCode;
    }

    public final int getSilencedRatio() {
        return this.silencedRatio;
    }

    public final int getSilencedTime() {
        return this.silencedTime;
    }

    @Nullable
    public final String getSnoreFeats() {
        return this.snoreFeats;
    }

    public final float getSnoreFreq() {
        return this.snoreFreq;
    }

    public final int getSnoreNum() {
        return this.snoreNum;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String getSsoid() {
        return this.ssoid;
    }

    public final int getSyncStatus() {
        return this.syncStatus;
    }

    public final int getTotalSignalLen() {
        return this.totalSignalLen;
    }

    public final int getUpdated() {
        return this.updated;
    }

    public final int getValidSignalLen() {
        return this.validSignalLen;
    }

    public final void setAi(float f) {
        this.ai = f;
    }

    public final void setAudioStates(int i) {
        this.audioStates = i;
    }

    public final void setDataClient(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dataClient = str;
    }

    public final void setDataCreatedTimestamp(long j) {
        this.dataCreatedTimestamp = j;
    }

    public final void setDisplay(int i) {
        this.display = i;
    }

    public final void setMeanRespRate(float f) {
        this.meanRespRate = f;
    }

    public final void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public final void setRecordEndTimestamp(long j) {
        this.recordEndTimestamp = j;
    }

    public final void setRecordStartTimestamp(long j) {
        this.recordStartTimestamp = j;
    }

    public final void setRei(float f) {
        this.rei = f;
    }

    public final void setResultCode(int i) {
        this.resultCode = i;
    }

    public final void setSilencedRatio(int i) {
        this.silencedRatio = i;
    }

    public final void setSilencedTime(int i) {
        this.silencedTime = i;
    }

    public final void setSnoreFeats(@Nullable String str) {
        this.snoreFeats = str;
    }

    public final void setSnoreFreq(float f) {
        this.snoreFreq = f;
    }

    public final void setSnoreNum(int i) {
        this.snoreNum = i;
    }

    public final void setSsoid(@NotNull String mSsoid) {
        Intrinsics.checkNotNullParameter(mSsoid, "mSsoid");
        this.ssoid = mSsoid;
    }

    public final void setSyncStatus(int i) {
        this.syncStatus = i;
    }

    public final void setTotalSignalLen(int i) {
        this.totalSignalLen = i;
    }

    public final void setUpdated(int i) {
        this.updated = i;
    }

    public final void setValidSignalLen(int i) {
        this.validSignalLen = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    @NotNull
    public String toString() {
        return "DBSnoreOsaSummarize(ssoid='" + this.ssoid + "', dataClient='" + this.dataClient + "', dataCreatedTimestamp=" + this.dataCreatedTimestamp + ", recordStartTimestamp=" + this.recordStartTimestamp + ", recordEndTimestamp=" + this.recordEndTimestamp + ", resultCode=" + this.resultCode + ", ai=" + this.ai + ", rei=" + this.rei + ", snoreNum=" + this.snoreNum + ", validSignalLen=" + this.validSignalLen + ", snoreFreq=" + this.snoreFreq + ", totalSignalLen=" + this.totalSignalLen + ", meanRespRate=" + this.meanRespRate + ", snoreFeats=" + this.snoreFeats + ", silencedRatio=" + this.silencedRatio + ", silencedTime=" + this.silencedTime + ", audioStates=" + this.audioStates + ", syncStatus=" + this.syncStatus + ", modifiedTimestamp=" + this.modifiedTimestamp + ", display=" + this.display + ", updated=" + this.updated + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ssoid);
        dest.writeString(this.dataClient);
        dest.writeLong(this.dataCreatedTimestamp);
        dest.writeLong(this.recordStartTimestamp);
        dest.writeLong(this.recordEndTimestamp);
        dest.writeInt(this.resultCode);
        dest.writeFloat(this.ai);
        dest.writeFloat(this.rei);
        dest.writeInt(this.snoreNum);
        dest.writeInt(this.validSignalLen);
        dest.writeFloat(this.snoreFreq);
        dest.writeInt(this.totalSignalLen);
        dest.writeFloat(this.meanRespRate);
        dest.writeString(this.snoreFeats);
        dest.writeInt(this.silencedRatio);
        dest.writeInt(this.silencedTime);
        dest.writeInt(this.audioStates);
        dest.writeInt(this.syncStatus);
        dest.writeLong(this.modifiedTimestamp);
        dest.writeInt(this.display);
        dest.writeInt(this.updated);
    }

    public DBSnoreOsaSummarize(@NotNull String ssoid, @NotNull String dataClient, long j, long j2, long j3, int i, float f, float f2, int i2, int i3, float f3, int i4, float f4, @Nullable String str, int i5, int i6, int i7, int i8, long j4, int i9, int i10) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        this.ssoid = ssoid;
        this.dataClient = dataClient;
        this.dataCreatedTimestamp = j;
        this.recordStartTimestamp = j2;
        this.recordEndTimestamp = j3;
        this.resultCode = i;
        this.ai = f;
        this.rei = f2;
        this.snoreNum = i2;
        this.validSignalLen = i3;
        this.snoreFreq = f3;
        this.totalSignalLen = i4;
        this.meanRespRate = f4;
        this.snoreFeats = str;
        this.silencedRatio = i5;
        this.silencedTime = i6;
        this.audioStates = i7;
        this.syncStatus = i8;
        this.modifiedTimestamp = j4;
        this.display = i9;
        this.updated = i10;
    }

    public DBSnoreOsaSummarize() {
        this("", "", 0L, 0L, 0L, 0, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0.0f, null, 0, 0, 0, 0, 0L, 1, 0);
    }
}
