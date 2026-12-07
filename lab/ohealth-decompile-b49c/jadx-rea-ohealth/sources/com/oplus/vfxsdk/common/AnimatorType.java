package com.oplus.vfxsdk.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/vfxsdk/common/AnimatorType;", "", "(Ljava/lang/String;I)V", Animator.TAG, "Slot", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class AnimatorType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AnimatorType[] $VALUES;
    public static final AnimatorType Animator = new AnimatorType(Animator.TAG, 0);
    public static final AnimatorType Slot = new AnimatorType("Slot", 1);

    private static final /* synthetic */ AnimatorType[] $values() {
        return new AnimatorType[]{Animator, Slot};
    }

    static {
        AnimatorType[] animatorTypeArr$values = $values();
        $VALUES = animatorTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(animatorTypeArr$values);
    }

    private AnimatorType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<AnimatorType> getEntries() {
        return $ENTRIES;
    }

    public static AnimatorType valueOf(String str) {
        return (AnimatorType) Enum.valueOf(AnimatorType.class, str);
    }

    public static AnimatorType[] values() {
        return (AnimatorType[]) $VALUES.clone();
    }
}
