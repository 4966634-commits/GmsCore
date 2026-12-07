package com.heytap.databaseengine.model.strengthtraining;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\bG\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÓ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010G\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010H\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010I\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010J\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010K\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010L\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010M\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010N\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010O\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010+JÚ\u0001\u0010P\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010QJ\u0006\u0010R\u001a\u00020\fJ\u0013\u0010S\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010VHÖ\u0003J\t\u0010W\u001a\u00020\fHÖ\u0001J\t\u0010X\u001a\u00020YHÖ\u0001J\u0016\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020\fR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b\u001f\u0010\u001aR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b \u0010\u0018\"\u0004\b!\u0010\u001aR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b$\u0010\u0018\"\u0004\b%\u0010\u001aR\u001e\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010\u001aR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b(\u0010\u0018\"\u0004\b)\u0010\u001aR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010\r\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b1\u0010+\"\u0004\b2\u0010-R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b3\u0010+\"\u0004\b4\u0010-R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b5\u0010+\"\u0004\b6\u0010-R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b7\u0010+\"\u0004\b8\u0010-R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b9\u0010+\"\u0004\b:\u0010-R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b;\u0010+\"\u0004\b<\u0010-R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b=\u0010+\"\u0004\b>\u0010-¨\u0006_"}, d2 = {"Lcom/heytap/databaseengine/model/strengthtraining/StrengthTrainingExtra;", "Landroid/os/Parcelable;", "bodyWeight", "", "totalTrainingVolume", "muscleVolumeCore", "muscleVolumeBack", "muscleVolumeArm", "muscleVolumeLeg", "muscleVolumeShoulder", "muscleVolumeChest", "topMuscle1Id", "", "topMuscle1Pct", "topMuscle2Id", "topMuscle2Pct", "topMuscle3Id", "topMuscle3Pct", "topMuscleOtherPct", "totalExerciseCount", "totalSetCount", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getBodyWeight", "()Ljava/lang/Long;", "setBodyWeight", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getTotalTrainingVolume", "setTotalTrainingVolume", "getMuscleVolumeCore", "setMuscleVolumeCore", "getMuscleVolumeBack", "setMuscleVolumeBack", "getMuscleVolumeArm", "setMuscleVolumeArm", "getMuscleVolumeLeg", "setMuscleVolumeLeg", "getMuscleVolumeShoulder", "setMuscleVolumeShoulder", "getMuscleVolumeChest", "setMuscleVolumeChest", "getTopMuscle1Id", "()Ljava/lang/Integer;", "setTopMuscle1Id", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTopMuscle1Pct", "setTopMuscle1Pct", "getTopMuscle2Id", "setTopMuscle2Id", "getTopMuscle2Pct", "setTopMuscle2Pct", "getTopMuscle3Id", "setTopMuscle3Id", "getTopMuscle3Pct", "setTopMuscle3Pct", "getTopMuscleOtherPct", "setTopMuscleOtherPct", "getTotalExerciseCount", "setTotalExerciseCount", "getTotalSetCount", "setTotalSetCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/heytap/databaseengine/model/strengthtraining/StrengthTrainingExtra;", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "databaseengine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class StrengthTrainingExtra implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<StrengthTrainingExtra> CREATOR = new Creator();

    @Nullable
    private Long bodyWeight;

    @Nullable
    private Long muscleVolumeArm;

    @Nullable
    private Long muscleVolumeBack;

    @Nullable
    private Long muscleVolumeChest;

    @Nullable
    private Long muscleVolumeCore;

    @Nullable
    private Long muscleVolumeLeg;

    @Nullable
    private Long muscleVolumeShoulder;

    @Nullable
    private Integer topMuscle1Id;

    @Nullable
    private Integer topMuscle1Pct;

    @Nullable
    private Integer topMuscle2Id;

    @Nullable
    private Integer topMuscle2Pct;

    @Nullable
    private Integer topMuscle3Id;

    @Nullable
    private Integer topMuscle3Pct;

    @Nullable
    private Integer topMuscleOtherPct;

    @Nullable
    private Integer totalExerciseCount;

    @Nullable
    private Integer totalSetCount;

    @Nullable
    private Long totalTrainingVolume;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StrengthTrainingExtra> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StrengthTrainingExtra createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StrengthTrainingExtra(parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StrengthTrainingExtra[] newArray(int i) {
            return new StrengthTrainingExtra[i];
        }
    }

    public StrengthTrainingExtra() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    public static /* synthetic */ StrengthTrainingExtra copy$default(StrengthTrainingExtra strengthTrainingExtra, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, int i, Object obj) {
        Integer num10;
        Integer num11;
        Long l9;
        StrengthTrainingExtra strengthTrainingExtra2;
        Integer num12;
        Long l10;
        Long l11;
        Long l12;
        Long l13;
        Long l14;
        Long l15;
        Long l16;
        Integer num13;
        Integer num14;
        Integer num15;
        Integer num16;
        Integer num17;
        Integer num18;
        Long l17 = (i & 1) != 0 ? strengthTrainingExtra.bodyWeight : l;
        Long l18 = (i & 2) != 0 ? strengthTrainingExtra.totalTrainingVolume : l2;
        Long l19 = (i & 4) != 0 ? strengthTrainingExtra.muscleVolumeCore : l3;
        Long l20 = (i & 8) != 0 ? strengthTrainingExtra.muscleVolumeBack : l4;
        Long l21 = (i & 16) != 0 ? strengthTrainingExtra.muscleVolumeArm : l5;
        Long l22 = (i & 32) != 0 ? strengthTrainingExtra.muscleVolumeLeg : l6;
        Long l23 = (i & 64) != 0 ? strengthTrainingExtra.muscleVolumeShoulder : l7;
        Long l24 = (i & 128) != 0 ? strengthTrainingExtra.muscleVolumeChest : l8;
        Integer num19 = (i & 256) != 0 ? strengthTrainingExtra.topMuscle1Id : num;
        Integer num20 = (i & 512) != 0 ? strengthTrainingExtra.topMuscle1Pct : num2;
        Integer num21 = (i & 1024) != 0 ? strengthTrainingExtra.topMuscle2Id : num3;
        Integer num22 = (i & 2048) != 0 ? strengthTrainingExtra.topMuscle2Pct : num4;
        Integer num23 = (i & 4096) != 0 ? strengthTrainingExtra.topMuscle3Id : num5;
        Integer num24 = (i & 8192) != 0 ? strengthTrainingExtra.topMuscle3Pct : num6;
        Long l25 = l17;
        Integer num25 = (i & 16384) != 0 ? strengthTrainingExtra.topMuscleOtherPct : num7;
        Integer num26 = (i & 32768) != 0 ? strengthTrainingExtra.totalExerciseCount : num8;
        if ((i & 65536) != 0) {
            num11 = num26;
            num10 = strengthTrainingExtra.totalSetCount;
            num12 = num25;
            l10 = l18;
            l11 = l19;
            l12 = l20;
            l13 = l21;
            l14 = l22;
            l15 = l23;
            l16 = l24;
            num13 = num19;
            num14 = num20;
            num15 = num21;
            num16 = num22;
            num17 = num23;
            num18 = num24;
            l9 = l25;
            strengthTrainingExtra2 = strengthTrainingExtra;
        } else {
            num10 = num9;
            num11 = num26;
            l9 = l25;
            strengthTrainingExtra2 = strengthTrainingExtra;
            num12 = num25;
            l10 = l18;
            l11 = l19;
            l12 = l20;
            l13 = l21;
            l14 = l22;
            l15 = l23;
            l16 = l24;
            num13 = num19;
            num14 = num20;
            num15 = num21;
            num16 = num22;
            num17 = num23;
            num18 = num24;
        }
        return strengthTrainingExtra2.copy(l9, l10, l11, l12, l13, l14, l15, l16, num13, num14, num15, num16, num17, num18, num12, num11, num10);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Long getBodyWeight() {
        return this.bodyWeight;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Integer getTopMuscle1Pct() {
        return this.topMuscle1Pct;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Integer getTopMuscle2Id() {
        return this.topMuscle2Id;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final Integer getTopMuscle2Pct() {
        return this.topMuscle2Pct;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final Integer getTopMuscle3Id() {
        return this.topMuscle3Id;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final Integer getTopMuscle3Pct() {
        return this.topMuscle3Pct;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final Integer getTopMuscleOtherPct() {
        return this.topMuscleOtherPct;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final Integer getTotalExerciseCount() {
        return this.totalExerciseCount;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final Integer getTotalSetCount() {
        return this.totalSetCount;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Long getTotalTrainingVolume() {
        return this.totalTrainingVolume;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Long getMuscleVolumeCore() {
        return this.muscleVolumeCore;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Long getMuscleVolumeBack() {
        return this.muscleVolumeBack;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Long getMuscleVolumeArm() {
        return this.muscleVolumeArm;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Long getMuscleVolumeLeg() {
        return this.muscleVolumeLeg;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Long getMuscleVolumeShoulder() {
        return this.muscleVolumeShoulder;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Long getMuscleVolumeChest() {
        return this.muscleVolumeChest;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Integer getTopMuscle1Id() {
        return this.topMuscle1Id;
    }

    @NotNull
    public final StrengthTrainingExtra copy(@Nullable Long bodyWeight, @Nullable Long totalTrainingVolume, @Nullable Long muscleVolumeCore, @Nullable Long muscleVolumeBack, @Nullable Long muscleVolumeArm, @Nullable Long muscleVolumeLeg, @Nullable Long muscleVolumeShoulder, @Nullable Long muscleVolumeChest, @Nullable Integer topMuscle1Id, @Nullable Integer topMuscle1Pct, @Nullable Integer topMuscle2Id, @Nullable Integer topMuscle2Pct, @Nullable Integer topMuscle3Id, @Nullable Integer topMuscle3Pct, @Nullable Integer topMuscleOtherPct, @Nullable Integer totalExerciseCount, @Nullable Integer totalSetCount) {
        return new StrengthTrainingExtra(bodyWeight, totalTrainingVolume, muscleVolumeCore, muscleVolumeBack, muscleVolumeArm, muscleVolumeLeg, muscleVolumeShoulder, muscleVolumeChest, topMuscle1Id, topMuscle1Pct, topMuscle2Id, topMuscle2Pct, topMuscle3Id, topMuscle3Pct, topMuscleOtherPct, totalExerciseCount, totalSetCount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StrengthTrainingExtra)) {
            return false;
        }
        StrengthTrainingExtra strengthTrainingExtra = (StrengthTrainingExtra) other;
        return Intrinsics.areEqual(this.bodyWeight, strengthTrainingExtra.bodyWeight) && Intrinsics.areEqual(this.totalTrainingVolume, strengthTrainingExtra.totalTrainingVolume) && Intrinsics.areEqual(this.muscleVolumeCore, strengthTrainingExtra.muscleVolumeCore) && Intrinsics.areEqual(this.muscleVolumeBack, strengthTrainingExtra.muscleVolumeBack) && Intrinsics.areEqual(this.muscleVolumeArm, strengthTrainingExtra.muscleVolumeArm) && Intrinsics.areEqual(this.muscleVolumeLeg, strengthTrainingExtra.muscleVolumeLeg) && Intrinsics.areEqual(this.muscleVolumeShoulder, strengthTrainingExtra.muscleVolumeShoulder) && Intrinsics.areEqual(this.muscleVolumeChest, strengthTrainingExtra.muscleVolumeChest) && Intrinsics.areEqual(this.topMuscle1Id, strengthTrainingExtra.topMuscle1Id) && Intrinsics.areEqual(this.topMuscle1Pct, strengthTrainingExtra.topMuscle1Pct) && Intrinsics.areEqual(this.topMuscle2Id, strengthTrainingExtra.topMuscle2Id) && Intrinsics.areEqual(this.topMuscle2Pct, strengthTrainingExtra.topMuscle2Pct) && Intrinsics.areEqual(this.topMuscle3Id, strengthTrainingExtra.topMuscle3Id) && Intrinsics.areEqual(this.topMuscle3Pct, strengthTrainingExtra.topMuscle3Pct) && Intrinsics.areEqual(this.topMuscleOtherPct, strengthTrainingExtra.topMuscleOtherPct) && Intrinsics.areEqual(this.totalExerciseCount, strengthTrainingExtra.totalExerciseCount) && Intrinsics.areEqual(this.totalSetCount, strengthTrainingExtra.totalSetCount);
    }

    @Nullable
    public final Long getBodyWeight() {
        return this.bodyWeight;
    }

    @Nullable
    public final Long getMuscleVolumeArm() {
        return this.muscleVolumeArm;
    }

    @Nullable
    public final Long getMuscleVolumeBack() {
        return this.muscleVolumeBack;
    }

    @Nullable
    public final Long getMuscleVolumeChest() {
        return this.muscleVolumeChest;
    }

    @Nullable
    public final Long getMuscleVolumeCore() {
        return this.muscleVolumeCore;
    }

    @Nullable
    public final Long getMuscleVolumeLeg() {
        return this.muscleVolumeLeg;
    }

    @Nullable
    public final Long getMuscleVolumeShoulder() {
        return this.muscleVolumeShoulder;
    }

    @Nullable
    public final Integer getTopMuscle1Id() {
        return this.topMuscle1Id;
    }

    @Nullable
    public final Integer getTopMuscle1Pct() {
        return this.topMuscle1Pct;
    }

    @Nullable
    public final Integer getTopMuscle2Id() {
        return this.topMuscle2Id;
    }

    @Nullable
    public final Integer getTopMuscle2Pct() {
        return this.topMuscle2Pct;
    }

    @Nullable
    public final Integer getTopMuscle3Id() {
        return this.topMuscle3Id;
    }

    @Nullable
    public final Integer getTopMuscle3Pct() {
        return this.topMuscle3Pct;
    }

    @Nullable
    public final Integer getTopMuscleOtherPct() {
        return this.topMuscleOtherPct;
    }

    @Nullable
    public final Integer getTotalExerciseCount() {
        return this.totalExerciseCount;
    }

    @Nullable
    public final Integer getTotalSetCount() {
        return this.totalSetCount;
    }

    @Nullable
    public final Long getTotalTrainingVolume() {
        return this.totalTrainingVolume;
    }

    public int hashCode() {
        Long l = this.bodyWeight;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.totalTrainingVolume;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.muscleVolumeCore;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.muscleVolumeBack;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.muscleVolumeArm;
        int iHashCode5 = (iHashCode4 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.muscleVolumeLeg;
        int iHashCode6 = (iHashCode5 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.muscleVolumeShoulder;
        int iHashCode7 = (iHashCode6 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.muscleVolumeChest;
        int iHashCode8 = (iHashCode7 + (l8 == null ? 0 : l8.hashCode())) * 31;
        Integer num = this.topMuscle1Id;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.topMuscle1Pct;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.topMuscle2Id;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.topMuscle2Pct;
        int iHashCode12 = (iHashCode11 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.topMuscle3Id;
        int iHashCode13 = (iHashCode12 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.topMuscle3Pct;
        int iHashCode14 = (iHashCode13 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.topMuscleOtherPct;
        int iHashCode15 = (iHashCode14 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.totalExerciseCount;
        int iHashCode16 = (iHashCode15 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.totalSetCount;
        return iHashCode16 + (num9 != null ? num9.hashCode() : 0);
    }

    public final void setBodyWeight(@Nullable Long l) {
        this.bodyWeight = l;
    }

    public final void setMuscleVolumeArm(@Nullable Long l) {
        this.muscleVolumeArm = l;
    }

    public final void setMuscleVolumeBack(@Nullable Long l) {
        this.muscleVolumeBack = l;
    }

    public final void setMuscleVolumeChest(@Nullable Long l) {
        this.muscleVolumeChest = l;
    }

    public final void setMuscleVolumeCore(@Nullable Long l) {
        this.muscleVolumeCore = l;
    }

    public final void setMuscleVolumeLeg(@Nullable Long l) {
        this.muscleVolumeLeg = l;
    }

    public final void setMuscleVolumeShoulder(@Nullable Long l) {
        this.muscleVolumeShoulder = l;
    }

    public final void setTopMuscle1Id(@Nullable Integer num) {
        this.topMuscle1Id = num;
    }

    public final void setTopMuscle1Pct(@Nullable Integer num) {
        this.topMuscle1Pct = num;
    }

    public final void setTopMuscle2Id(@Nullable Integer num) {
        this.topMuscle2Id = num;
    }

    public final void setTopMuscle2Pct(@Nullable Integer num) {
        this.topMuscle2Pct = num;
    }

    public final void setTopMuscle3Id(@Nullable Integer num) {
        this.topMuscle3Id = num;
    }

    public final void setTopMuscle3Pct(@Nullable Integer num) {
        this.topMuscle3Pct = num;
    }

    public final void setTopMuscleOtherPct(@Nullable Integer num) {
        this.topMuscleOtherPct = num;
    }

    public final void setTotalExerciseCount(@Nullable Integer num) {
        this.totalExerciseCount = num;
    }

    public final void setTotalSetCount(@Nullable Integer num) {
        this.totalSetCount = num;
    }

    public final void setTotalTrainingVolume(@Nullable Long l) {
        this.totalTrainingVolume = l;
    }

    @NotNull
    public String toString() {
        return "StrengthTrainingExtra(bodyWeight=" + this.bodyWeight + ", totalTrainingVolume=" + this.totalTrainingVolume + ", muscleVolumeCore=" + this.muscleVolumeCore + ", muscleVolumeBack=" + this.muscleVolumeBack + ", muscleVolumeArm=" + this.muscleVolumeArm + ", muscleVolumeLeg=" + this.muscleVolumeLeg + ", muscleVolumeShoulder=" + this.muscleVolumeShoulder + ", muscleVolumeChest=" + this.muscleVolumeChest + ", topMuscle1Id=" + this.topMuscle1Id + ", topMuscle1Pct=" + this.topMuscle1Pct + ", topMuscle2Id=" + this.topMuscle2Id + ", topMuscle2Pct=" + this.topMuscle2Pct + ", topMuscle3Id=" + this.topMuscle3Id + ", topMuscle3Pct=" + this.topMuscle3Pct + ", topMuscleOtherPct=" + this.topMuscleOtherPct + ", totalExerciseCount=" + this.totalExerciseCount + ", totalSetCount=" + this.totalSetCount + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Long l = this.bodyWeight;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Long l2 = this.totalTrainingVolume;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        Long l3 = this.muscleVolumeCore;
        if (l3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l3.longValue());
        }
        Long l4 = this.muscleVolumeBack;
        if (l4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l4.longValue());
        }
        Long l5 = this.muscleVolumeArm;
        if (l5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l5.longValue());
        }
        Long l6 = this.muscleVolumeLeg;
        if (l6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l6.longValue());
        }
        Long l7 = this.muscleVolumeShoulder;
        if (l7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l7.longValue());
        }
        Long l8 = this.muscleVolumeChest;
        if (l8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l8.longValue());
        }
        Integer num = this.topMuscle1Id;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.topMuscle1Pct;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.topMuscle2Id;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Integer num4 = this.topMuscle2Pct;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        Integer num5 = this.topMuscle3Id;
        if (num5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num5.intValue());
        }
        Integer num6 = this.topMuscle3Pct;
        if (num6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num6.intValue());
        }
        Integer num7 = this.topMuscleOtherPct;
        if (num7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num7.intValue());
        }
        Integer num8 = this.totalExerciseCount;
        if (num8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num8.intValue());
        }
        Integer num9 = this.totalSetCount;
        if (num9 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num9.intValue());
        }
    }

    public StrengthTrainingExtra(@Nullable Long l, @Nullable Long l2, @Nullable Long l3, @Nullable Long l4, @Nullable Long l5, @Nullable Long l6, @Nullable Long l7, @Nullable Long l8, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Integer num5, @Nullable Integer num6, @Nullable Integer num7, @Nullable Integer num8, @Nullable Integer num9) {
        this.bodyWeight = l;
        this.totalTrainingVolume = l2;
        this.muscleVolumeCore = l3;
        this.muscleVolumeBack = l4;
        this.muscleVolumeArm = l5;
        this.muscleVolumeLeg = l6;
        this.muscleVolumeShoulder = l7;
        this.muscleVolumeChest = l8;
        this.topMuscle1Id = num;
        this.topMuscle1Pct = num2;
        this.topMuscle2Id = num3;
        this.topMuscle2Pct = num4;
        this.topMuscle3Id = num5;
        this.topMuscle3Pct = num6;
        this.topMuscleOtherPct = num7;
        this.totalExerciseCount = num8;
        this.totalSetCount = num9;
    }

    public /* synthetic */ StrengthTrainingExtra(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, Long l8, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : l2, (i & 4) != 0 ? null : l3, (i & 8) != 0 ? null : l4, (i & 16) != 0 ? null : l5, (i & 32) != 0 ? null : l6, (i & 64) != 0 ? null : l7, (i & 128) != 0 ? null : l8, (i & 256) != 0 ? null : num, (i & 512) != 0 ? null : num2, (i & 1024) != 0 ? null : num3, (i & 2048) != 0 ? null : num4, (i & 4096) != 0 ? null : num5, (i & 8192) != 0 ? null : num6, (i & 16384) != 0 ? null : num7, (i & 32768) != 0 ? null : num8, (i & 65536) != 0 ? null : num9);
    }
}
