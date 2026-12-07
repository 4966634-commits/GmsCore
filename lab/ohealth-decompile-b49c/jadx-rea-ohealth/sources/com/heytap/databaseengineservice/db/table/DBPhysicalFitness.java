package com.heytap.databaseengineservice.db.table;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(tableName = DBTableConstants.PhysicalFitnessTable.TABLE_NAME)
@Keep
/* loaded from: classes8.dex */
public class DBPhysicalFitness extends SportHealthData implements Parcelable {
    public static final Parcelable.Creator<DBPhysicalFitness> CREATOR = new Parcelable.Creator<DBPhysicalFitness>() { // from class: com.heytap.databaseengineservice.db.table.DBPhysicalFitness.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBPhysicalFitness createFromParcel(Parcel parcel) {
            return new DBPhysicalFitness(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DBPhysicalFitness[] newArray(int i) {
            return new DBPhysicalFitness[i];
        }
    };

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.AEROBIC_LEVEL)
    private float aerobicLevel;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.ANAEROBIC_LEVEL)
    private float anaerobicLevel;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.CHECKSUM)
    private String checksum;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.CHECKSUM_01)
    private String checksum_01;

    @ColumnInfo(name = "client_data_id")
    private String clientDataId;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.DISTANCE_KM_MAX)
    private float distanceKmMax;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.HEART_RATE_AVG)
    private int heartRateAvg;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.HEART_RATE_MAX)
    private int heartRateMax;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.HEART_RATE_MIN)
    private int heartRateMin;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.HEYTAP_LEVEL)
    private float heytapLevel;

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    private long id;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.MODIFIED_TIME_STAMP)
    private long modifiedTimestamp;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.PREV_AEROBIC_PTC)
    private float prevAerobicPtc;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.PREV_ANAEROBIC_PTC)
    private float prevAnaerobicPtc;

    @ColumnInfo(name = "ssoid")
    private String ssoid;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.STAMINA_AEROBIC_END)
    private int staminaAerobicEnd;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.STAMINA_AEROBIC_MAX_USE)
    private int staminaAerobicMaxUse;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.STAMINA_CHANGE)
    private float staminaChange;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.STAMINA_END)
    private int staminaEnd;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.STAMINA_LEVEL)
    private float staminaLevel;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.TRAINING_EFFECT_AEROBIC)
    private float trainingEffectAerobic;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.TYPE_ID)
    private String typeId;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.USER_WORKOUT_ID)
    private int userWorkoutId;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.VO2_MAX)
    private float vo2Max;

    @ColumnInfo(name = DBTableConstants.PhysicalFitnessTable.WORKOUT_STATUS)
    private int workoutStatus;

    public DBPhysicalFitness() {
    }

    public static String createPhysicalFitnessTableSQL() {
        return "create table if not exists DBPhysicalFitness(_id INTEGER primary key autoincrement not null,client_data_id TEXT,ssoid TEXT,type_id TEXT,stamina_level REAL not null,stamina_change REAL not null,aerobic_level REAL not null,anaerobic_level REAL not null,heart_rate_max INTEGER not null,heart_rate_avg INTEGER not null,heart_rate_min INTEGER not null,stamina_aerobic_max_use INTEGER not null,stamina_end INTEGER not null,stamina_aerobic_end INTEGER not null,vo2_max REAL not null,training_effect_aerobic REAL not null,distance_km_max REAL not null,prev_aerobic_ptc REAL not null,prev_anaerobic_ptc REAL not null,checksum TEXT,checksum_01 TEXT,modified_Time_stamp INTEGER not null,workout_status INTEGER not null)";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getAerobicLevel() {
        return this.aerobicLevel;
    }

    public float getAnaerobicLevel() {
        return this.anaerobicLevel;
    }

    public String getChecksum() {
        return this.checksum;
    }

    public String getChecksum_01() {
        return this.checksum_01;
    }

    public String getClientDataId() {
        return this.clientDataId;
    }

    public float getDistanceKmMax() {
        return this.distanceKmMax;
    }

    public int getHeartRateAvg() {
        return this.heartRateAvg;
    }

    public int getHeartRateMax() {
        return this.heartRateMax;
    }

    public int getHeartRateMin() {
        return this.heartRateMin;
    }

    public float getHeytapLevel() {
        return this.heytapLevel;
    }

    public long getId() {
        return this.id;
    }

    public long getModifiedTimestamp() {
        return this.modifiedTimestamp;
    }

    public float getPrevAerobicPtc() {
        return this.prevAerobicPtc;
    }

    public float getPrevAnaerobicPtc() {
        return this.prevAnaerobicPtc;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String getSsoid() {
        return this.ssoid;
    }

    public int getStaminaAerobicEnd() {
        return this.staminaAerobicEnd;
    }

    public int getStaminaAerobicMaxUse() {
        return this.staminaAerobicMaxUse;
    }

    public float getStaminaChange() {
        return this.staminaChange;
    }

    public int getStaminaEnd() {
        return this.staminaEnd;
    }

    public float getStaminaLevel() {
        return this.staminaLevel;
    }

    public float getTrainingEffectAerobic() {
        return this.trainingEffectAerobic;
    }

    public String getTypeId() {
        return this.typeId;
    }

    public int getUserWorkoutId() {
        return this.userWorkoutId;
    }

    public float getVo2Max() {
        return this.vo2Max;
    }

    public int getWorkoutStatus() {
        return this.workoutStatus;
    }

    public void setAerobicLevel(float f) {
        this.aerobicLevel = f;
    }

    public void setAnaerobicLevel(float f) {
        this.anaerobicLevel = f;
    }

    public void setChecksum(String str) {
        this.checksum = str;
    }

    public void setChecksum_01(String str) {
        this.checksum_01 = str;
    }

    public void setClientDataId(String str) {
        this.clientDataId = str;
    }

    public void setDistanceKmMax(float f) {
        this.distanceKmMax = f;
    }

    public void setHeartRateAvg(int i) {
        this.heartRateAvg = i;
    }

    public void setHeartRateMax(int i) {
        this.heartRateMax = i;
    }

    public void setHeartRateMin(int i) {
        this.heartRateMin = i;
    }

    public void setHeytapLevel(float f) {
        this.heytapLevel = f;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setModifiedTimestamp(long j) {
        this.modifiedTimestamp = j;
    }

    public void setPrevAerobicPtc(float f) {
        this.prevAerobicPtc = f;
    }

    public void setPrevAnaerobicPtc(float f) {
        this.prevAnaerobicPtc = f;
    }

    public void setSsoid(String str) {
        this.ssoid = str;
    }

    public void setStaminaAerobicEnd(int i) {
        this.staminaAerobicEnd = i;
    }

    public void setStaminaAerobicMaxUse(int i) {
        this.staminaAerobicMaxUse = i;
    }

    public void setStaminaChange(float f) {
        this.staminaChange = f;
    }

    public void setStaminaEnd(int i) {
        this.staminaEnd = i;
    }

    public void setStaminaLevel(float f) {
        this.staminaLevel = f;
    }

    public void setTrainingEffectAerobic(float f) {
        this.trainingEffectAerobic = f;
    }

    public void setTypeId(String str) {
        this.typeId = str;
    }

    public void setUserWorkoutId(int i) {
        this.userWorkoutId = i;
    }

    public void setVo2Max(float f) {
        this.vo2Max = f;
    }

    public void setWorkoutStatus(int i) {
        this.workoutStatus = i;
    }

    @Override // com.heytap.databaseengine.model.SportHealthData
    public String toString() {
        return "DBPhysicalFitness{id=" + this.id + ", clientDataId='" + this.clientDataId + "', userWorkoutId=" + this.userWorkoutId + ", ssoid='" + this.ssoid + "', typeId='" + this.typeId + "', staminaLevel=" + this.staminaLevel + ", heytapLevel=" + this.heytapLevel + ", staminaChange=" + this.staminaChange + ", aerobicLevel=" + this.aerobicLevel + ", anaerobicLevel=" + this.anaerobicLevel + ", heartRateMax=" + this.heartRateMax + ", heartRateAvg=" + this.heartRateAvg + ", heartRateMin=" + this.heartRateMin + ", staminaAerobicMaxUse=" + this.staminaAerobicMaxUse + ", staminaEnd=" + this.staminaEnd + ", staminaAerobicEnd=" + this.staminaAerobicEnd + ", vo2Max=" + this.vo2Max + ", trainingEffectAerobic=" + this.trainingEffectAerobic + ", distanceKmMax=" + this.distanceKmMax + ", prevAerobicPtc=" + this.prevAerobicPtc + ", prevAnaerobicPtc=" + this.prevAnaerobicPtc + ", checksum=" + this.checksum + ", checksum_01=" + this.checksum_01 + ", modifiedTimestamp=" + this.modifiedTimestamp + ", workoutStatus=" + this.workoutStatus + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.clientDataId);
        parcel.writeInt(this.userWorkoutId);
        parcel.writeString(this.ssoid);
        parcel.writeString(this.typeId);
        parcel.writeFloat(this.staminaLevel);
        parcel.writeFloat(this.heytapLevel);
        parcel.writeFloat(this.staminaChange);
        parcel.writeFloat(this.aerobicLevel);
        parcel.writeFloat(this.anaerobicLevel);
        parcel.writeInt(this.heartRateMax);
        parcel.writeInt(this.heartRateAvg);
        parcel.writeInt(this.heartRateMin);
        parcel.writeInt(this.staminaAerobicMaxUse);
        parcel.writeInt(this.staminaEnd);
        parcel.writeInt(this.staminaAerobicEnd);
        parcel.writeFloat(this.vo2Max);
        parcel.writeFloat(this.trainingEffectAerobic);
        parcel.writeFloat(this.distanceKmMax);
        parcel.writeFloat(this.prevAerobicPtc);
        parcel.writeFloat(this.prevAnaerobicPtc);
        parcel.writeString(this.checksum);
        parcel.writeString(this.checksum_01);
        parcel.writeLong(this.modifiedTimestamp);
        parcel.writeInt(this.workoutStatus);
    }

    public DBPhysicalFitness(Parcel parcel) {
        this.clientDataId = parcel.readString();
        this.userWorkoutId = parcel.readInt();
        this.ssoid = parcel.readString();
        this.typeId = parcel.readString();
        this.staminaLevel = parcel.readFloat();
        this.heytapLevel = parcel.readFloat();
        this.staminaChange = parcel.readFloat();
        this.aerobicLevel = parcel.readFloat();
        this.anaerobicLevel = parcel.readFloat();
        this.heartRateMax = parcel.readInt();
        this.heartRateAvg = parcel.readInt();
        this.heartRateMin = parcel.readInt();
        this.staminaAerobicMaxUse = parcel.readInt();
        this.staminaEnd = parcel.readInt();
        this.staminaAerobicEnd = parcel.readInt();
        this.vo2Max = parcel.readFloat();
        this.trainingEffectAerobic = parcel.readFloat();
        this.distanceKmMax = parcel.readFloat();
        this.prevAerobicPtc = parcel.readFloat();
        this.prevAnaerobicPtc = parcel.readFloat();
        this.checksum = parcel.readString();
        this.checksum_01 = parcel.readString();
        this.modifiedTimestamp = parcel.readLong();
        this.workoutStatus = parcel.readInt();
    }
}
