package com.heytap.health.video.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/video/model/PlayerPresentationShape;", "", "<init>", "(Ljava/lang/String;I)V", "RECT", "CORNER_PATH_RECT", "CIRCLE", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PlayerPresentationShape {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlayerPresentationShape[] $VALUES;
    public static final PlayerPresentationShape RECT = new PlayerPresentationShape("RECT", 0);
    public static final PlayerPresentationShape CORNER_PATH_RECT = new PlayerPresentationShape("CORNER_PATH_RECT", 1);
    public static final PlayerPresentationShape CIRCLE = new PlayerPresentationShape("CIRCLE", 2);

    private static final /* synthetic */ PlayerPresentationShape[] $values() {
        return new PlayerPresentationShape[]{RECT, CORNER_PATH_RECT, CIRCLE};
    }

    static {
        PlayerPresentationShape[] playerPresentationShapeArr$values = $values();
        $VALUES = playerPresentationShapeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(playerPresentationShapeArr$values);
    }

    private PlayerPresentationShape(String str, int i) {
    }

    @NotNull
    public static EnumEntries<PlayerPresentationShape> getEntries() {
        return $ENTRIES;
    }

    public static PlayerPresentationShape valueOf(String str) {
        return (PlayerPresentationShape) Enum.valueOf(PlayerPresentationShape.class, str);
    }

    public static PlayerPresentationShape[] values() {
        return (PlayerPresentationShape[]) $VALUES.clone();
    }
}
