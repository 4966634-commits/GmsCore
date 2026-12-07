package com.heytap.health.cervical_vertebra.datamodel;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "PREPARE", "ROTATE_LEFT", "ROTATE_RIGHT", "FORWARD", "BACKWARD", "LEFT_FLEXION", "RIGHT_FLEXION", "END", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class Procedure {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Procedure[] $VALUES;
    private final int type;
    public static final Procedure PREPARE = new Procedure("PREPARE", 0, 0);
    public static final Procedure ROTATE_LEFT = new Procedure("ROTATE_LEFT", 1, 5);
    public static final Procedure ROTATE_RIGHT = new Procedure("ROTATE_RIGHT", 2, 6);
    public static final Procedure FORWARD = new Procedure("FORWARD", 3, 2);
    public static final Procedure BACKWARD = new Procedure("BACKWARD", 4, 1);
    public static final Procedure LEFT_FLEXION = new Procedure("LEFT_FLEXION", 5, 3);
    public static final Procedure RIGHT_FLEXION = new Procedure("RIGHT_FLEXION", 6, 4);
    public static final Procedure END = new Procedure("END", 7, -1);

    private static final /* synthetic */ Procedure[] $values() {
        return new Procedure[]{PREPARE, ROTATE_LEFT, ROTATE_RIGHT, FORWARD, BACKWARD, LEFT_FLEXION, RIGHT_FLEXION, END};
    }

    static {
        Procedure[] procedureArr$values = $values();
        $VALUES = procedureArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(procedureArr$values);
    }

    private Procedure(String str, int i, int i2) {
        this.type = i2;
    }

    @NotNull
    public static EnumEntries<Procedure> getEntries() {
        return $ENTRIES;
    }

    public static Procedure valueOf(String str) {
        return (Procedure) Enum.valueOf(Procedure.class, str);
    }

    public static Procedure[] values() {
        return (Procedure[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
