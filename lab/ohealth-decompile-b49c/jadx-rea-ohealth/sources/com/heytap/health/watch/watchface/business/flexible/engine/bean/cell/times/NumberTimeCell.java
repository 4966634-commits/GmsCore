package com.heytap.health.watch.watchface.business.flexible.engine.bean.cell.times;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.hlc;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0005\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/engine/bean/cell/times/NumberTimeCell;", "Lcom/oplus/aiunit/vision/hlc;", "<init>", "()V", "", "e", "Ljava/lang/String;", "getAttribute", "()Ljava/lang/String;", "setAttribute", "(Ljava/lang/String;)V", "attribute", "f", "getType", "setType", "type", "g", "getColor", "color", "Type", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NumberTimeCell extends hlc {

    /* renamed from: e, reason: from kotlin metadata */
    @SerializedName("attribute")
    @NotNull
    private String attribute;

    /* renamed from: f, reason: from kotlin metadata */
    @SerializedName("type")
    @NotNull
    private String type;

    /* renamed from: g, reason: from kotlin metadata */
    @SerializedName("color")
    @NotNull
    private String color;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/engine/bean/cell/times/NumberTimeCell$Type;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MINUTE_LOW", "MINUTE_HIGH", "HOUR_LOW", "HOUR_HIGH", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;

        @NotNull
        private final String value;
        public static final Type MINUTE_LOW = new Type("MINUTE_LOW", 0, "MINUTE_LOW_INDEX");
        public static final Type MINUTE_HIGH = new Type("MINUTE_HIGH", 1, "MINUTE_HIGH_INDEX");
        public static final Type HOUR_LOW = new Type("HOUR_LOW", 2, "HOUR_LOW_INDEX");
        public static final Type HOUR_HIGH = new Type("HOUR_HIGH", 3, "HOUR_HIGH_INDEX");

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{MINUTE_LOW, MINUTE_HIGH, HOUR_LOW, HOUR_HIGH};
        }

        static {
            Type[] typeArr$values = $values();
            $VALUES = typeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr$values);
        }

        private Type(String str, int i, String str2) {
            this.value = str2;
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

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public NumberTimeCell() {
        super("NumberImage");
        this.attribute = "TIME";
        this.type = Type.HOUR_HIGH.getValue();
        this.color = "#FFFFFF";
    }

    public final void e(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.color = str;
    }
}
