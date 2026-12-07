package com.heytap.sporthealth.blib.compose.modifier;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/sporthealth/blib/compose/modifier/BackgroundAnimationType;", "", "<init>", "(Ljava/lang/String;I)V", "Alpha", "TransitionUp", "TransitionDown", "TransitionRight", "TransitionLeft", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class BackgroundAnimationType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BackgroundAnimationType[] $VALUES;
    public static final BackgroundAnimationType Alpha = new BackgroundAnimationType("Alpha", 0);
    public static final BackgroundAnimationType TransitionUp = new BackgroundAnimationType("TransitionUp", 1);
    public static final BackgroundAnimationType TransitionDown = new BackgroundAnimationType("TransitionDown", 2);
    public static final BackgroundAnimationType TransitionRight = new BackgroundAnimationType("TransitionRight", 3);
    public static final BackgroundAnimationType TransitionLeft = new BackgroundAnimationType("TransitionLeft", 4);

    private static final /* synthetic */ BackgroundAnimationType[] $values() {
        return new BackgroundAnimationType[]{Alpha, TransitionUp, TransitionDown, TransitionRight, TransitionLeft};
    }

    static {
        BackgroundAnimationType[] backgroundAnimationTypeArr$values = $values();
        $VALUES = backgroundAnimationTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(backgroundAnimationTypeArr$values);
    }

    private BackgroundAnimationType(String str, int i) {
    }

    @NotNull
    public static EnumEntries<BackgroundAnimationType> getEntries() {
        return $ENTRIES;
    }

    public static BackgroundAnimationType valueOf(String str) {
        return (BackgroundAnimationType) Enum.valueOf(BackgroundAnimationType.class, str);
    }

    public static BackgroundAnimationType[] values() {
        return (BackgroundAnimationType[]) $VALUES.clone();
    }
}
