package com.heytap.sporthealth.blib.compose.modifier;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/sporthealth/blib/compose/modifier/AnimationButtonState;", "", "<init>", "(Ljava/lang/String;I)V", "Pressed", "Idle", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AnimationButtonState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AnimationButtonState[] $VALUES;
    public static final AnimationButtonState Pressed = new AnimationButtonState("Pressed", 0);
    public static final AnimationButtonState Idle = new AnimationButtonState("Idle", 1);

    private static final /* synthetic */ AnimationButtonState[] $values() {
        return new AnimationButtonState[]{Pressed, Idle};
    }

    static {
        AnimationButtonState[] animationButtonStateArr$values = $values();
        $VALUES = animationButtonStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(animationButtonStateArr$values);
    }

    private AnimationButtonState(String str, int i) {
    }

    @NotNull
    public static EnumEntries<AnimationButtonState> getEntries() {
        return $ENTRIES;
    }

    public static AnimationButtonState valueOf(String str) {
        return (AnimationButtonState) Enum.valueOf(AnimationButtonState.class, str);
    }

    public static AnimationButtonState[] values() {
        return (AnimationButtonState[]) $VALUES.clone();
    }
}
