package com.heytap.health.menstrual_period.data;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.menstrual_period.R$drawable;
import com.heytap.health.menstrual_period.R$string;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u000b-./01234567B1\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0096\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\b\b\u0002\u0010\"\u001a\u00020\u0005H&J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 H&J\b\u0010$\u001a\u00020\u001aH&J\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020\u001aH\u0016J\u0016\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020\u0005J\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050 2\u0006\u0010\u0004\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f\u0082\u0001\t89:;<=>?@¨\u0006A"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType;", "Ljava/io/Serializable;", "typeValue", "Lcom/heytap/health/menstrual_period/data/SymptomType$Type;", "value", "", "modifiedTime", "", "createTime", "textId", "<init>", "(Lcom/heytap/health/menstrual_period/data/SymptomType$Type;IJJI)V", "getTypeValue", "()Lcom/heytap/health/menstrual_period/data/SymptomType$Type;", "getValue", "()I", "setValue", "(I)V", "getModifiedTime", "()J", "setModifiedTime", "(J)V", "getCreateTime", "setCreateTime", "getTextId", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "toString", "", "transBitToSymptomValue", "", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "bitValue", "getAllDefineSymptom", "isMultiChoice", "setSymptomChecked", "", "symptomValueBase", "checked", "isValueChecked", "symptomValueEnum", "symptomValue", "getBitPos", "Type", "Default", "Flow", "Dysmenorrhea", "PhysicalSymptom", "Feelings", "Skin", "Sexual", "SecretionForm", "OvulationTest", "SymptomValueBase", "Lcom/heytap/health/menstrual_period/data/SymptomType$Default;", "Lcom/heytap/health/menstrual_period/data/SymptomType$Dysmenorrhea;", "Lcom/heytap/health/menstrual_period/data/SymptomType$Feelings;", "Lcom/heytap/health/menstrual_period/data/SymptomType$Flow;", "Lcom/heytap/health/menstrual_period/data/SymptomType$OvulationTest;", "Lcom/heytap/health/menstrual_period/data/SymptomType$PhysicalSymptom;", "Lcom/heytap/health/menstrual_period/data/SymptomType$SecretionForm;", "Lcom/heytap/health/menstrual_period/data/SymptomType$Sexual;", "Lcom/heytap/health/menstrual_period/data/SymptomType$Skin;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class SymptomType implements Serializable {
    public static final int $stable = 8;
    private long createTime;
    private long modifiedTime;
    private final int textId;

    @NotNull
    private final Type typeValue;
    private int value;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$Default;", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "typeValue", "Lcom/heytap/health/menstrual_period/data/SymptomType$Type;", "value", "", DBHealthReviewPlan.TITLE, "modifiedTime", "", "createTime", "<init>", "(Lcom/heytap/health/menstrual_period/data/SymptomType$Type;IIJJ)V", "transBitToSymptomValue", "", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "bitValue", "getAllDefineSymptom", "isMultiChoice", "", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Default extends SymptomType {
        public static final int $stable = 8;

        public Default() {
            this(null, 0, 0, 0L, 0L, 31, null);
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> getAllDefineSymptom() {
            return CollectionsKt.emptyList();
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        public boolean isMultiChoice() {
            return false;
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> transBitToSymptomValue(int bitValue) {
            return CollectionsKt.emptyList();
        }

        public /* synthetic */ Default(Type type, int i, int i2, long j, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? Type.Default : type, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? R$string.menstrual_null_str : i2, (i3 & 8) != 0 ? -1L : j, (i3 & 16) != 0 ? -1L : j2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Default(@NotNull Type typeValue, int i, int i2, long j, long j2) {
            super(typeValue, i, j, j2, i2, null);
            Intrinsics.checkNotNullParameter(typeValue, "typeValue");
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "Ljava/io/Serializable;", "bitPos", "", "getBitPos", "()I", "textId", "getTextId", "drawableId", "getDrawableId", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface SymptomValueBase extends Serializable {
        int getBitPos();

        int getDrawableId();

        int getTextId();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$Type;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "Default", "Flow", "Dysmenorrhea", "PhysicalSymptom", "Feelings", "Skin", "Sexual", "SecretionForm", "OvulationTest", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        private final int type;
        public static final Type Default = new Type("Default", 0, -1);
        public static final Type Flow = new Type("Flow", 1, 1);
        public static final Type Dysmenorrhea = new Type("Dysmenorrhea", 2, 2);
        public static final Type PhysicalSymptom = new Type("PhysicalSymptom", 3, 3);
        public static final Type Feelings = new Type("Feelings", 4, 4);
        public static final Type Skin = new Type("Skin", 5, 5);
        public static final Type Sexual = new Type("Sexual", 6, 6);
        public static final Type SecretionForm = new Type("SecretionForm", 7, 7);
        public static final Type OvulationTest = new Type("OvulationTest", 8, 8);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{Default, Flow, Dysmenorrhea, PhysicalSymptom, Feelings, Skin, Sexual, SecretionForm, OvulationTest};
        }

        static {
            Type[] typeArr$values = $values();
            $VALUES = typeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr$values);
        }

        private Type(String str, int i, int i2) {
            this.type = i2;
        }

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        public final int getType() {
            return this.type;
        }
    }

    public /* synthetic */ SymptomType(Type type, int i, long j, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, i, j, j2, i2);
    }

    public static /* synthetic */ List transBitToSymptomValue$default(SymptomType symptomType, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transBitToSymptomValue");
        }
        if ((i2 & 1) != 0) {
            i = symptomType.value;
        }
        return symptomType.transBitToSymptomValue(i);
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof SymptomType)) {
            return false;
        }
        SymptomType symptomType = (SymptomType) other;
        return symptomType.typeValue == this.typeValue && this.value == symptomType.value;
    }

    @NotNull
    public abstract List<SymptomValueBase> getAllDefineSymptom();

    @NotNull
    public final List<Integer> getBitPos(int value) {
        ArrayList arrayList = new ArrayList();
        int i = 1;
        while (value > 0) {
            if ((value & 1) != 0) {
                arrayList.add(Integer.valueOf(i));
            }
            value >>= 1;
            i++;
        }
        return arrayList;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final long getModifiedTime() {
        return this.modifiedTime;
    }

    public final int getTextId() {
        return this.textId;
    }

    @NotNull
    public final Type getTypeValue() {
        return this.typeValue;
    }

    public final int getValue() {
        return this.value;
    }

    public abstract boolean isMultiChoice();

    public final boolean isValueChecked(@NotNull SymptomValueBase symptomValueEnum, int symptomValue) {
        Intrinsics.checkNotNullParameter(symptomValueEnum, "symptomValueEnum");
        return transBitToSymptomValue(symptomValue).contains(symptomValueEnum);
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setModifiedTime(long j) {
        this.modifiedTime = j;
    }

    public void setSymptomChecked(@NotNull SymptomValueBase symptomValueBase, boolean checked) {
        int bitPos;
        Intrinsics.checkNotNullParameter(symptomValueBase, "symptomValueBase");
        if (checked) {
            if (!isMultiChoice()) {
                this.value = 0;
            }
            bitPos = (1 << (symptomValueBase.getBitPos() - 1)) | this.value;
        } else {
            bitPos = (~(1 << (symptomValueBase.getBitPos() - 1))) & this.value;
        }
        this.value = bitPos;
    }

    public final void setValue(int i) {
        this.value = i;
    }

    @NotNull
    public String toString() {
        return this.typeValue + ",value:" + this.value;
    }

    @NotNull
    public abstract List<SymptomValueBase> transBitToSymptomValue(int bitValue);

    private SymptomType(Type type, int i, long j, long j2, int i2) {
        this.typeValue = type;
        this.value = i;
        this.modifiedTime = j;
        this.createTime = j2;
        this.textId = i2;
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$Dysmenorrhea;", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "value", "", "modifiedTime", "", "textId", "typeValue", "Lcom/heytap/health/menstrual_period/data/SymptomType$Type;", "createTime", "<init>", "(IJILcom/heytap/health/menstrual_period/data/SymptomType$Type;J)V", "transBitToSymptomValue", "", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "bitValue", "getAllDefineSymptom", "isMultiChoice", "", "VALUE", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSymptomType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$Dysmenorrhea\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,430:1\n3829#2:431\n4344#2,2:432\n*S KotlinDebug\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$Dysmenorrhea\n*L\n131#1:431\n131#1:432,2\n*E\n"})
    public static final class Dysmenorrhea extends SymptomType {
        public static final int $stable = 8;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$Dysmenorrhea$VALUE;", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "", "bitPos", "", "textId", "drawableId", "<init>", "(Ljava/lang/String;IIII)V", "getBitPos", "()I", "getTextId", "getDrawableId", "Level1", "Level2", "Level3", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class VALUE implements SymptomValueBase {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ VALUE[] $VALUES;
            public static final VALUE Level1 = new VALUE("Level1", 0, 1, R$string.menstrual_dysmenorrhea_slight, R$drawable.menstrual_dysmenorrea_level1);
            public static final VALUE Level2 = new VALUE("Level2", 1, 2, R$string.menstrual_dysmenorrhea_moderate, R$drawable.menstrual_dysmenorrea_level2);
            public static final VALUE Level3 = new VALUE("Level3", 2, 3, R$string.menstrual_dysmenorrhea_severe, R$drawable.menstrual_dysmenorrea_level3);
            private final int bitPos;
            private final int drawableId;
            private final int textId;

            private static final /* synthetic */ VALUE[] $values() {
                return new VALUE[]{Level1, Level2, Level3};
            }

            static {
                VALUE[] valueArr$values = $values();
                $VALUES = valueArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(valueArr$values);
            }

            private VALUE(String str, int i, int i2, int i3, int i4) {
                this.bitPos = i2;
                this.textId = i3;
                this.drawableId = i4;
            }

            @NotNull
            public static EnumEntries<VALUE> getEntries() {
                return $ENTRIES;
            }

            public static VALUE valueOf(String str) {
                return (VALUE) Enum.valueOf(VALUE.class, str);
            }

            public static VALUE[] values() {
                return (VALUE[]) $VALUES.clone();
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getBitPos() {
                return this.bitPos;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getDrawableId() {
                return this.drawableId;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getTextId() {
                return this.textId;
            }
        }

        public /* synthetic */ Dysmenorrhea(int i, long j, int i2, Type type, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i3 & 2) != 0 ? -1L : j, (i3 & 4) != 0 ? R$string.menstrual_dysmenorrhea : i2, (i3 & 8) != 0 ? Type.Dysmenorrhea : type, (i3 & 16) != 0 ? -1L : j2);
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> getAllDefineSymptom() {
            return ArraysKt.toList(VALUE.values());
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        public boolean isMultiChoice() {
            return false;
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> transBitToSymptomValue(int bitValue) {
            List<Integer> bitPos = getBitPos(bitValue);
            VALUE[] valueArrValues = VALUE.values();
            ArrayList arrayList = new ArrayList();
            for (VALUE value : valueArrValues) {
                if (bitPos.contains(Integer.valueOf(value.getBitPos()))) {
                    arrayList.add(value);
                }
            }
            return arrayList;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Dysmenorrhea(int i, long j, int i2, @NotNull Type typeValue, long j2) {
            super(typeValue, i, j, j2, i2, null);
            Intrinsics.checkNotNullParameter(typeValue, "typeValue");
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$Feelings;", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "value", "", "modifiedTime", "", "textId", "createTime", "typeValue", "Lcom/heytap/health/menstrual_period/data/SymptomType$Type;", "<init>", "(IJIJLcom/heytap/health/menstrual_period/data/SymptomType$Type;)V", "transBitToSymptomValue", "", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "bitValue", "getAllDefineSymptom", "isMultiChoice", "", "VALUE", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSymptomType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$Feelings\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,430:1\n3829#2:431\n4344#2,2:432\n*S KotlinDebug\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$Feelings\n*L\n251#1:431\n251#1:432,2\n*E\n"})
    public static final class Feelings extends SymptomType {
        public static final int $stable = 8;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$Feelings$VALUE;", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "", "bitPos", "", "textId", "drawableId", "<init>", "(Ljava/lang/String;IIII)V", "getBitPos", "()I", "getTextId", "getDrawableId", "Peace", "Happy", "Relax", "Sensitive", "Sad", "Angry", "Anxiety", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class VALUE implements SymptomValueBase {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ VALUE[] $VALUES;
            private final int bitPos;
            private final int drawableId;
            private final int textId;
            public static final VALUE Peace = new VALUE("Peace", 0, 1, R$string.menstrual_peace, R$drawable.menstrual_peace);
            public static final VALUE Happy = new VALUE("Happy", 1, 2, R$string.menstrual_happy, R$drawable.menstrual_happy);
            public static final VALUE Relax = new VALUE("Relax", 2, 3, R$string.menstrual_relax, R$drawable.menstrual_relax);
            public static final VALUE Sensitive = new VALUE("Sensitive", 3, 4, R$string.menstrual_sensitive, R$drawable.menstrual_sensitive);
            public static final VALUE Sad = new VALUE("Sad", 4, 5, R$string.menstrual_sad, R$drawable.menstrual_sad);
            public static final VALUE Angry = new VALUE("Angry", 5, 6, R$string.menstrual_angry, R$drawable.menstrual_angry);
            public static final VALUE Anxiety = new VALUE("Anxiety", 6, 7, R$string.menstrual_anxiety, R$drawable.menstrual_anxiety);

            private static final /* synthetic */ VALUE[] $values() {
                return new VALUE[]{Peace, Happy, Relax, Sensitive, Sad, Angry, Anxiety};
            }

            static {
                VALUE[] valueArr$values = $values();
                $VALUES = valueArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(valueArr$values);
            }

            private VALUE(String str, int i, int i2, int i3, int i4) {
                this.bitPos = i2;
                this.textId = i3;
                this.drawableId = i4;
            }

            @NotNull
            public static EnumEntries<VALUE> getEntries() {
                return $ENTRIES;
            }

            public static VALUE valueOf(String str) {
                return (VALUE) Enum.valueOf(VALUE.class, str);
            }

            public static VALUE[] values() {
                return (VALUE[]) $VALUES.clone();
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getBitPos() {
                return this.bitPos;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getDrawableId() {
                return this.drawableId;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getTextId() {
                return this.textId;
            }
        }

        public /* synthetic */ Feelings(int i, long j, int i2, long j2, Type type, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i3 & 2) != 0 ? -1L : j, (i3 & 4) != 0 ? R$string.menstrual_emotion : i2, (i3 & 8) != 0 ? -1L : j2, (i3 & 16) != 0 ? Type.Feelings : type);
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> getAllDefineSymptom() {
            return ArraysKt.toList(VALUE.values());
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        public boolean isMultiChoice() {
            return true;
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> transBitToSymptomValue(int bitValue) {
            List<Integer> bitPos = getBitPos(bitValue);
            VALUE[] valueArrValues = VALUE.values();
            ArrayList arrayList = new ArrayList();
            for (VALUE value : valueArrValues) {
                if (bitPos.contains(Integer.valueOf(value.getBitPos()))) {
                    arrayList.add(value);
                }
            }
            return arrayList;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Feelings(int i, long j, int i2, long j2, @NotNull Type typeValue) {
            super(typeValue, i, j, j2, i2, null);
            Intrinsics.checkNotNullParameter(typeValue, "typeValue");
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$Flow;", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "value", "", "modifiedTime", "", "textId", "typeValue", "Lcom/heytap/health/menstrual_period/data/SymptomType$Type;", "createTime", "<init>", "(IJILcom/heytap/health/menstrual_period/data/SymptomType$Type;J)V", "transBitToSymptomValue", "", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "bitValue", "getAllDefineSymptom", "isMultiChoice", "", "VALUE", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSymptomType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$Flow\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,430:1\n3829#2:431\n4344#2,2:432\n*S KotlinDebug\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$Flow\n*L\n98#1:431\n98#1:432,2\n*E\n"})
    public static final class Flow extends SymptomType {
        public static final int $stable = 8;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$Flow$VALUE;", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "", "bitPos", "", "textId", "drawableId", "<init>", "(Ljava/lang/String;IIII)V", "getBitPos", "()I", "getTextId", "getDrawableId", "Level1", "Level2", "Level3", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class VALUE implements SymptomValueBase {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ VALUE[] $VALUES;
            public static final VALUE Level1 = new VALUE("Level1", 0, 1, R$string.menstrual_flow_less, R$drawable.menstrual_flow_level1);
            public static final VALUE Level2 = new VALUE("Level2", 1, 2, R$string.menstrual_flow_middle, R$drawable.menstrual_flow_level2);
            public static final VALUE Level3 = new VALUE("Level3", 2, 3, R$string.menstrual_flow_much, R$drawable.menstrual_flow_level3);
            private final int bitPos;
            private final int drawableId;
            private final int textId;

            private static final /* synthetic */ VALUE[] $values() {
                return new VALUE[]{Level1, Level2, Level3};
            }

            static {
                VALUE[] valueArr$values = $values();
                $VALUES = valueArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(valueArr$values);
            }

            private VALUE(String str, int i, int i2, int i3, int i4) {
                this.bitPos = i2;
                this.textId = i3;
                this.drawableId = i4;
            }

            @NotNull
            public static EnumEntries<VALUE> getEntries() {
                return $ENTRIES;
            }

            public static VALUE valueOf(String str) {
                return (VALUE) Enum.valueOf(VALUE.class, str);
            }

            public static VALUE[] values() {
                return (VALUE[]) $VALUES.clone();
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getBitPos() {
                return this.bitPos;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getDrawableId() {
                return this.drawableId;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getTextId() {
                return this.textId;
            }
        }

        public /* synthetic */ Flow(int i, long j, int i2, Type type, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i3 & 2) != 0 ? -1L : j, (i3 & 4) != 0 ? R$string.menstrual_flow : i2, (i3 & 8) != 0 ? Type.Flow : type, (i3 & 16) != 0 ? -1L : j2);
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> getAllDefineSymptom() {
            return ArraysKt.toList(VALUE.values());
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        public boolean isMultiChoice() {
            return false;
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> transBitToSymptomValue(int bitValue) {
            List<Integer> bitPos = getBitPos(bitValue);
            VALUE[] valueArrValues = VALUE.values();
            ArrayList arrayList = new ArrayList();
            for (VALUE value : valueArrValues) {
                if (bitPos.contains(Integer.valueOf(value.getBitPos()))) {
                    arrayList.add(value);
                }
            }
            return arrayList;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Flow(int i, long j, int i2, @NotNull Type typeValue, long j2) {
            super(typeValue, i, j, j2, i2, null);
            Intrinsics.checkNotNullParameter(typeValue, "typeValue");
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$OvulationTest;", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "value", "", "modifiedTime", "", "textId", "typeValue", "Lcom/heytap/health/menstrual_period/data/SymptomType$Type;", "createTime", "<init>", "(IJILcom/heytap/health/menstrual_period/data/SymptomType$Type;J)V", "transBitToSymptomValue", "", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "bitValue", "getAllDefineSymptom", "isMultiChoice", "", "VALUE", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSymptomType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$OvulationTest\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,430:1\n3829#2:431\n4344#2,2:432\n*S KotlinDebug\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$OvulationTest\n*L\n415#1:431\n415#1:432,2\n*E\n"})
    public static final class OvulationTest extends SymptomType {
        public static final int $stable = 8;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$OvulationTest$VALUE;", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "", "bitPos", "", "textId", "drawableId", "<init>", "(Ljava/lang/String;IIII)V", "getBitPos", "()I", "getTextId", "getDrawableId", "Negative", "Weak", "Strong", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class VALUE implements SymptomValueBase {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ VALUE[] $VALUES;
            private final int bitPos;
            private final int drawableId;
            private final int textId;
            public static final VALUE Negative = new VALUE("Negative", 0, 1, R$string.menstrual_ovulation_test_negative, R$drawable.menstrual_ovulation_negative);
            public static final VALUE Weak = new VALUE("Weak", 1, 2, R$string.menstrual_ovulation_test_weak, R$drawable.menstrual_ovulation_weak);
            public static final VALUE Strong = new VALUE("Strong", 2, 3, R$string.menstrual_ovulation_test_strong, R$drawable.menstrual_ovulation_strong);

            private static final /* synthetic */ VALUE[] $values() {
                return new VALUE[]{Negative, Weak, Strong};
            }

            static {
                VALUE[] valueArr$values = $values();
                $VALUES = valueArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(valueArr$values);
            }

            private VALUE(String str, int i, int i2, int i3, int i4) {
                this.bitPos = i2;
                this.textId = i3;
                this.drawableId = i4;
            }

            @NotNull
            public static EnumEntries<VALUE> getEntries() {
                return $ENTRIES;
            }

            public static VALUE valueOf(String str) {
                return (VALUE) Enum.valueOf(VALUE.class, str);
            }

            public static VALUE[] values() {
                return (VALUE[]) $VALUES.clone();
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getBitPos() {
                return this.bitPos;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getDrawableId() {
                return this.drawableId;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getTextId() {
                return this.textId;
            }
        }

        public /* synthetic */ OvulationTest(int i, long j, int i2, Type type, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i3 & 2) != 0 ? -1L : j, (i3 & 4) != 0 ? R$string.menstrual_ovulation_test : i2, (i3 & 8) != 0 ? Type.OvulationTest : type, (i3 & 16) != 0 ? -1L : j2);
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> getAllDefineSymptom() {
            return ArraysKt.toList(VALUE.values());
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        public boolean isMultiChoice() {
            return false;
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> transBitToSymptomValue(int bitValue) {
            List<Integer> bitPos = getBitPos(bitValue);
            VALUE[] valueArrValues = VALUE.values();
            ArrayList arrayList = new ArrayList();
            for (VALUE value : valueArrValues) {
                if (bitPos.contains(Integer.valueOf(value.getBitPos()))) {
                    arrayList.add(value);
                }
            }
            return arrayList;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OvulationTest(int i, long j, int i2, @NotNull Type typeValue, long j2) {
            super(typeValue, i, j, j2, i2, null);
            Intrinsics.checkNotNullParameter(typeValue, "typeValue");
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001dB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$PhysicalSymptom;", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "", "value", "", "modifiedTime", "textId", "Lcom/heytap/health/menstrual_period/data/SymptomType$Type;", "typeValue", "createTime", "<init>", "(IJILcom/heytap/health/menstrual_period/data/SymptomType$Type;J)V", "bitValue", "", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "transBitToSymptomValue", "(I)Ljava/util/List;", "getAllDefineSymptom", "()Ljava/util/List;", "", "isMultiChoice", "()Z", "symptomValueBase", "checked", "", "setSymptomChecked", "(Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;Z)V", "Companion", "VALUE", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSymptomType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$PhysicalSymptom\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,430:1\n3829#2:431\n4344#2,2:432\n*S KotlinDebug\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$PhysicalSymptom\n*L\n181#1:431\n181#1:432,2\n*E\n"})
    public static final class PhysicalSymptom extends SymptomType {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final int NORMAL_BIT_MASK = 1 << (VALUE.Normal.getBitPos() - 1);

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$PhysicalSymptom$VALUE;", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "", "bitPos", "", "textId", "drawableId", "<init>", "(Ljava/lang/String;IIII)V", "getBitPos", "()I", "getTextId", "getDrawableId", "Normal", "Headache", "Dizzy", "Breast", "Diarrhea", "AbdominalDistension", "BackPain", "Fatigue", "Insomnia", "HotFlashes", "LossAppetite", "GreatAppetite", "Spotting", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class VALUE implements SymptomValueBase {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ VALUE[] $VALUES;
            private final int bitPos;
            private final int drawableId;
            private final int textId;
            public static final VALUE Normal = new VALUE("Normal", 0, 1, R$string.menstrual_physical_normal, R$drawable.ic_symptom_physical_good);
            public static final VALUE Headache = new VALUE("Headache", 1, 2, R$string.menstrual_physical_headache, R$drawable.ic_symptom_physical_headache);
            public static final VALUE Dizzy = new VALUE("Dizzy", 2, 3, R$string.menstrual_physical_dizzy, R$drawable.ic_symptom_physical_dizzy);
            public static final VALUE Breast = new VALUE("Breast", 3, 4, R$string.menstrual_physical_breast_tenderness, R$drawable.ic_symptom_physical_breast);
            public static final VALUE Diarrhea = new VALUE("Diarrhea", 4, 5, R$string.menstrual_physical_diarrhea, R$drawable.ic_symptom_physical_diarrhea);
            public static final VALUE AbdominalDistension = new VALUE("AbdominalDistension", 5, 6, R$string.menstrual_physical_abdominal_distension, R$drawable.ic_symptom_physical_abdominal);
            public static final VALUE BackPain = new VALUE("BackPain", 6, 8, R$string.menstrual_physical_back_pain, R$drawable.ic_symptom_physical_backpain);
            public static final VALUE Fatigue = new VALUE("Fatigue", 7, 9, R$string.menstrual_physical_fatigue, R$drawable.ic_symptom_physical_fatigue);
            public static final VALUE Insomnia = new VALUE("Insomnia", 8, 11, R$string.menstrual_physical_Insomnia, R$drawable.ic_symptom_physical_insomnia);
            public static final VALUE HotFlashes = new VALUE("HotFlashes", 9, 12, R$string.menstrual_physical_hot_flashes, R$drawable.ic_symptom_physical_hot_flashes);
            public static final VALUE LossAppetite = new VALUE("LossAppetite", 10, 13, R$string.menstrual_physical_loss_of_appetite, R$drawable.ic_symptom_physical_loss_appetite);
            public static final VALUE GreatAppetite = new VALUE("GreatAppetite", 11, 14, R$string.menstrual_physical_great_appetite, R$drawable.ic_symptom_physical_great_appetite);
            public static final VALUE Spotting = new VALUE("Spotting", 12, 15, R$string.menstrual_physical_spotting, R$drawable.ic_symptom_physical_spotting);

            private static final /* synthetic */ VALUE[] $values() {
                return new VALUE[]{Normal, Headache, Dizzy, Breast, Diarrhea, AbdominalDistension, BackPain, Fatigue, Insomnia, HotFlashes, LossAppetite, GreatAppetite, Spotting};
            }

            static {
                VALUE[] valueArr$values = $values();
                $VALUES = valueArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(valueArr$values);
            }

            private VALUE(String str, int i, int i2, int i3, int i4) {
                this.bitPos = i2;
                this.textId = i3;
                this.drawableId = i4;
            }

            @NotNull
            public static EnumEntries<VALUE> getEntries() {
                return $ENTRIES;
            }

            public static VALUE valueOf(String str) {
                return (VALUE) Enum.valueOf(VALUE.class, str);
            }

            public static VALUE[] values() {
                return (VALUE[]) $VALUES.clone();
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getBitPos() {
                return this.bitPos;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getDrawableId() {
                return this.drawableId;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getTextId() {
                return this.textId;
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$PhysicalSymptom$a;", "", "<init>", "()V", "", "value", "", "c", "(I)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "NORMAL_BIT_MASK", "I", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.menstrual_period.data.SymptomType$PhysicalSymptom$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final boolean a(int value) {
                return ((~PhysicalSymptom.NORMAL_BIT_MASK) & value) != 0;
            }

            public final boolean b(int value) {
                return c(value) && a(value);
            }

            public final boolean c(int value) {
                return (PhysicalSymptom.NORMAL_BIT_MASK & value) != 0;
            }

            public Companion() {
            }
        }

        public /* synthetic */ PhysicalSymptom(int i, long j, int i2, Type type, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i3 & 2) != 0 ? -1L : j, (i3 & 4) != 0 ? R$string.menstrual_physical_symptom : i2, (i3 & 8) != 0 ? Type.PhysicalSymptom : type, (i3 & 16) != 0 ? -1L : j2);
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> getAllDefineSymptom() {
            return ArraysKt.toList(VALUE.values());
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        public boolean isMultiChoice() {
            return true;
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        public void setSymptomChecked(@NotNull SymptomValueBase symptomValueBase, boolean checked) {
            int value;
            int value2;
            Intrinsics.checkNotNullParameter(symptomValueBase, "symptomValueBase");
            int bitPos = 1 << (symptomValueBase.getBitPos() - 1);
            if (symptomValueBase == VALUE.Normal) {
                if (checked) {
                    value2 = NORMAL_BIT_MASK;
                } else {
                    value = getValue();
                    value2 = value & (~bitPos);
                }
            } else if (checked) {
                value2 = (getValue() & (~NORMAL_BIT_MASK)) | bitPos;
            } else {
                value = getValue();
                value2 = value & (~bitPos);
            }
            setValue(value2);
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> transBitToSymptomValue(int bitValue) {
            List<Integer> bitPos = getBitPos(bitValue);
            VALUE[] valueArrValues = VALUE.values();
            ArrayList arrayList = new ArrayList();
            for (VALUE value : valueArrValues) {
                if (bitPos.contains(Integer.valueOf(value.getBitPos()))) {
                    arrayList.add(value);
                }
            }
            return arrayList;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhysicalSymptom(int i, long j, int i2, @NotNull Type typeValue, long j2) {
            super(typeValue, i, j, j2, i2, null);
            Intrinsics.checkNotNullParameter(typeValue, "typeValue");
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$SecretionForm;", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "value", "", "modifiedTime", "", "textId", "typeValue", "Lcom/heytap/health/menstrual_period/data/SymptomType$Type;", "createTime", "<init>", "(IJILcom/heytap/health/menstrual_period/data/SymptomType$Type;J)V", "transBitToSymptomValue", "", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "bitValue", "getAllDefineSymptom", "isMultiChoice", "", "VALUE", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSymptomType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$SecretionForm\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,430:1\n3829#2:431\n4344#2,2:432\n*S KotlinDebug\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$SecretionForm\n*L\n383#1:431\n383#1:432,2\n*E\n"})
    public static final class SecretionForm extends SymptomType {
        public static final int $stable = 8;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$SecretionForm$VALUE;", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "", "bitPos", "", "textId", "drawableId", "<init>", "(Ljava/lang/String;IIII)V", "getBitPos", "()I", "getTextId", "getDrawableId", "DRY", "STICKY", "MICKY", "WATER", "EGG_WHITE", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class VALUE implements SymptomValueBase {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ VALUE[] $VALUES;
            private final int bitPos;
            private final int drawableId;
            private final int textId;
            public static final VALUE DRY = new VALUE("DRY", 0, 1, R$string.menstrual_dry, R$drawable.menstrual_dry);
            public static final VALUE STICKY = new VALUE("STICKY", 1, 2, R$string.menstrual_Thick, R$drawable.menstrual_sticky);
            public static final VALUE MICKY = new VALUE("MICKY", 2, 3, R$string.menstrual_milky, R$drawable.menstrual_milky);
            public static final VALUE WATER = new VALUE("WATER", 3, 4, R$string.menstrual_water, R$drawable.menstrual_water);
            public static final VALUE EGG_WHITE = new VALUE("EGG_WHITE", 4, 5, R$string.menstrual_egg_white, R$drawable.menstrual_egg_white);

            private static final /* synthetic */ VALUE[] $values() {
                return new VALUE[]{DRY, STICKY, MICKY, WATER, EGG_WHITE};
            }

            static {
                VALUE[] valueArr$values = $values();
                $VALUES = valueArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(valueArr$values);
            }

            private VALUE(String str, int i, int i2, int i3, int i4) {
                this.bitPos = i2;
                this.textId = i3;
                this.drawableId = i4;
            }

            @NotNull
            public static EnumEntries<VALUE> getEntries() {
                return $ENTRIES;
            }

            public static VALUE valueOf(String str) {
                return (VALUE) Enum.valueOf(VALUE.class, str);
            }

            public static VALUE[] values() {
                return (VALUE[]) $VALUES.clone();
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getBitPos() {
                return this.bitPos;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getDrawableId() {
                return this.drawableId;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getTextId() {
                return this.textId;
            }
        }

        public /* synthetic */ SecretionForm(int i, long j, int i2, Type type, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i3 & 2) != 0 ? -1L : j, (i3 & 4) != 0 ? R$string.menstrual_secretion_form : i2, (i3 & 8) != 0 ? Type.SecretionForm : type, (i3 & 16) != 0 ? -1L : j2);
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> getAllDefineSymptom() {
            return ArraysKt.toList(VALUE.values());
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        public boolean isMultiChoice() {
            return false;
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> transBitToSymptomValue(int bitValue) {
            List<Integer> bitPos = getBitPos(bitValue);
            VALUE[] valueArrValues = VALUE.values();
            ArrayList arrayList = new ArrayList();
            for (VALUE value : valueArrValues) {
                if (bitPos.contains(Integer.valueOf(value.getBitPos()))) {
                    arrayList.add(value);
                }
            }
            return arrayList;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SecretionForm(int i, long j, int i2, @NotNull Type typeValue, long j2) {
            super(typeValue, i, j, j2, i2, null);
            Intrinsics.checkNotNullParameter(typeValue, "typeValue");
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$Sexual;", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "value", "", "modifiedTime", "", "textId", "typeValue", "Lcom/heytap/health/menstrual_period/data/SymptomType$Type;", "createTime", "<init>", "(IJILcom/heytap/health/menstrual_period/data/SymptomType$Type;J)V", "transBitToSymptomValue", "", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "bitValue", "getAllDefineSymptom", "isMultiChoice", "", "VALUE", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSymptomType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$Sexual\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,430:1\n3829#2:431\n4344#2,2:432\n*S KotlinDebug\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$Sexual\n*L\n349#1:431\n349#1:432,2\n*E\n"})
    public static final class Sexual extends SymptomType {
        public static final int $stable = 8;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$Sexual$VALUE;", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "", "bitPos", "", "textId", "drawableId", "<init>", "(Ljava/lang/String;IIII)V", "getBitPos", "()I", "getTextId", "getDrawableId", "None", "Protected", "UnProtected", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class VALUE implements SymptomValueBase {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ VALUE[] $VALUES;
            public static final VALUE None = new VALUE("None", 0, 1, R$string.menstrual_sexual_none, R$drawable.menstrual_sexual_none);
            public static final VALUE Protected = new VALUE("Protected", 1, 2, R$string.menstrual_sexual_protective, R$drawable.menstrual_sexual_protected);
            public static final VALUE UnProtected = new VALUE("UnProtected", 2, 3, R$string.menstrual_sexual_unprotective, R$drawable.menstrual_sexual_unprotected);
            private final int bitPos;
            private final int drawableId;
            private final int textId;

            private static final /* synthetic */ VALUE[] $values() {
                return new VALUE[]{None, Protected, UnProtected};
            }

            static {
                VALUE[] valueArr$values = $values();
                $VALUES = valueArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(valueArr$values);
            }

            private VALUE(String str, int i, int i2, int i3, int i4) {
                this.bitPos = i2;
                this.textId = i3;
                this.drawableId = i4;
            }

            @NotNull
            public static EnumEntries<VALUE> getEntries() {
                return $ENTRIES;
            }

            public static VALUE valueOf(String str) {
                return (VALUE) Enum.valueOf(VALUE.class, str);
            }

            public static VALUE[] values() {
                return (VALUE[]) $VALUES.clone();
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getBitPos() {
                return this.bitPos;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getDrawableId() {
                return this.drawableId;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getTextId() {
                return this.textId;
            }
        }

        public /* synthetic */ Sexual(int i, long j, int i2, Type type, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i3 & 2) != 0 ? -1L : j, (i3 & 4) != 0 ? R$string.menstrual_sexual : i2, (i3 & 8) != 0 ? Type.Sexual : type, (i3 & 16) != 0 ? -1L : j2);
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> getAllDefineSymptom() {
            return ArraysKt.toList(VALUE.values());
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        public boolean isMultiChoice() {
            return false;
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> transBitToSymptomValue(int bitValue) {
            List<Integer> bitPos = getBitPos(bitValue);
            VALUE[] valueArrValues = VALUE.values();
            ArrayList arrayList = new ArrayList();
            for (VALUE value : valueArrValues) {
                if (bitPos.contains(Integer.valueOf(value.getBitPos()))) {
                    arrayList.add(value);
                }
            }
            return arrayList;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Sexual(int i, long j, int i2, @NotNull Type typeValue, long j2) {
            super(typeValue, i, j, j2, i2, null);
            Intrinsics.checkNotNullParameter(typeValue, "typeValue");
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001dB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$Skin;", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "", "value", "", "modifiedTime", "textId", "Lcom/heytap/health/menstrual_period/data/SymptomType$Type;", "typeValue", "createTime", "<init>", "(IJILcom/heytap/health/menstrual_period/data/SymptomType$Type;J)V", "bitValue", "", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "transBitToSymptomValue", "(I)Ljava/util/List;", "getAllDefineSymptom", "()Ljava/util/List;", "", "isMultiChoice", "()Z", "symptomValueBase", "checked", "", "setSymptomChecked", "(Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;Z)V", "Companion", "VALUE", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSymptomType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$Skin\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,430:1\n3829#2:431\n4344#2,2:432\n*S KotlinDebug\n*F\n+ 1 SymptomType.kt\ncom/heytap/health/menstrual_period/data/SymptomType$Skin\n*L\n284#1:431\n284#1:432,2\n*E\n"})
    public static final class Skin extends SymptomType {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final int GOOD_BIT_MASK = 1 << (VALUE.Good.getBitPos() - 1);

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$Skin$VALUE;", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "", "bitPos", "", "textId", "drawableId", "<init>", "(Ljava/lang/String;IIII)V", "getBitPos", "()I", "getTextId", "getDrawableId", "Good", "Oliy", "Acne", "Dry", "Sensitive", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class VALUE implements SymptomValueBase {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ VALUE[] $VALUES;
            private final int bitPos;
            private final int drawableId;
            private final int textId;
            public static final VALUE Good = new VALUE("Good", 0, 1, R$string.menstrual_skin_good, R$drawable.menstrual_skin_good);
            public static final VALUE Oliy = new VALUE("Oliy", 1, 2, R$string.menstrual_skin_oliy, R$drawable.menstrual_skin_oliy);
            public static final VALUE Acne = new VALUE("Acne", 2, 3, R$string.menstrual_skin_acne, R$drawable.menstrual_skin_acne);
            public static final VALUE Dry = new VALUE("Dry", 3, 4, R$string.menstrual_skin_dry, R$drawable.menstrual_skin_dry);
            public static final VALUE Sensitive = new VALUE("Sensitive", 4, 5, R$string.menstrual_skin_sensitive, R$drawable.menstrual_skin_sensitive);

            private static final /* synthetic */ VALUE[] $values() {
                return new VALUE[]{Good, Oliy, Acne, Dry, Sensitive};
            }

            static {
                VALUE[] valueArr$values = $values();
                $VALUES = valueArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(valueArr$values);
            }

            private VALUE(String str, int i, int i2, int i3, int i4) {
                this.bitPos = i2;
                this.textId = i3;
                this.drawableId = i4;
            }

            @NotNull
            public static EnumEntries<VALUE> getEntries() {
                return $ENTRIES;
            }

            public static VALUE valueOf(String str) {
                return (VALUE) Enum.valueOf(VALUE.class, str);
            }

            public static VALUE[] values() {
                return (VALUE[]) $VALUES.clone();
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getBitPos() {
                return this.bitPos;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getDrawableId() {
                return this.drawableId;
            }

            @Override // com.heytap.health.menstrual_period.data.SymptomType.SymptomValueBase
            public int getTextId() {
                return this.textId;
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/menstrual_period/data/SymptomType$Skin$a;", "", "<init>", "()V", "", "value", "", "b", "(I)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "GOOD_BIT_MASK", "I", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.menstrual_period.data.SymptomType$Skin$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final boolean a(int value) {
                return ((~Skin.GOOD_BIT_MASK) & value) != 0;
            }

            public final boolean b(int value) {
                return (Skin.GOOD_BIT_MASK & value) != 0;
            }

            public final boolean c(int value) {
                return b(value) && a(value);
            }

            public Companion() {
            }
        }

        public /* synthetic */ Skin(int i, long j, int i2, Type type, long j2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i3 & 2) != 0 ? -1L : j, (i3 & 4) != 0 ? R$string.menstrual_skin : i2, (i3 & 8) != 0 ? Type.Skin : type, (i3 & 16) != 0 ? -1L : j2);
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> getAllDefineSymptom() {
            return ArraysKt.toList(VALUE.values());
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        public boolean isMultiChoice() {
            return true;
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        public void setSymptomChecked(@NotNull SymptomValueBase symptomValueBase, boolean checked) {
            int value;
            int value2;
            Intrinsics.checkNotNullParameter(symptomValueBase, "symptomValueBase");
            int bitPos = 1 << (symptomValueBase.getBitPos() - 1);
            if (symptomValueBase == VALUE.Good) {
                if (checked) {
                    value2 = GOOD_BIT_MASK;
                } else {
                    value = getValue();
                    value2 = value & (~bitPos);
                }
            } else if (checked) {
                value2 = (getValue() & (~GOOD_BIT_MASK)) | bitPos;
            } else {
                value = getValue();
                value2 = value & (~bitPos);
            }
            setValue(value2);
        }

        @Override // com.heytap.health.menstrual_period.data.SymptomType
        @NotNull
        public List<SymptomValueBase> transBitToSymptomValue(int bitValue) {
            List<Integer> bitPos = getBitPos(bitValue);
            VALUE[] valueArrValues = VALUE.values();
            ArrayList arrayList = new ArrayList();
            for (VALUE value : valueArrValues) {
                if (bitPos.contains(Integer.valueOf(value.getBitPos()))) {
                    arrayList.add(value);
                }
            }
            return arrayList;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Skin(int i, long j, int i2, @NotNull Type typeValue, long j2) {
            super(typeValue, i, j, j2, i2, null);
            Intrinsics.checkNotNullParameter(typeValue, "typeValue");
        }
    }
}
