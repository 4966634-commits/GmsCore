package com.heytap.health.video.depth;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/video/depth/MaskedSlotComposePass;", "", "<init>", "(Ljava/lang/String;I)V", "BASE", "PORTRAIT", "STROKE", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MaskedSlotComposePass {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MaskedSlotComposePass[] $VALUES;
    public static final MaskedSlotComposePass BASE = new MaskedSlotComposePass("BASE", 0);
    public static final MaskedSlotComposePass PORTRAIT = new MaskedSlotComposePass("PORTRAIT", 1);
    public static final MaskedSlotComposePass STROKE = new MaskedSlotComposePass("STROKE", 2);

    private static final /* synthetic */ MaskedSlotComposePass[] $values() {
        return new MaskedSlotComposePass[]{BASE, PORTRAIT, STROKE};
    }

    static {
        MaskedSlotComposePass[] maskedSlotComposePassArr$values = $values();
        $VALUES = maskedSlotComposePassArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(maskedSlotComposePassArr$values);
    }

    private MaskedSlotComposePass(String str, int i) {
    }

    @NotNull
    public static EnumEntries<MaskedSlotComposePass> getEntries() {
        return $ENTRIES;
    }

    public static MaskedSlotComposePass valueOf(String str) {
        return (MaskedSlotComposePass) Enum.valueOf(MaskedSlotComposePass.class, str);
    }

    public static MaskedSlotComposePass[] values() {
        return (MaskedSlotComposePass[]) $VALUES.clone();
    }
}
