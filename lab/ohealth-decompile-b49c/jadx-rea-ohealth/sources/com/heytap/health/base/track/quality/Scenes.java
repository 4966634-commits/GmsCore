package com.heytap.health.base.track.quality;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b'\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'¨\u0006("}, d2 = {"Lcom/heytap/health/base/track/quality/Scenes;", "", "<init>", "(Ljava/lang/String;I)V", "WALLET_BUS_OPEN", "WALLET_BUS_MOVE_IN", "WALLET_BUS_MOVE_OUT", "WALLET_BUS_OPEN_RECHARGE", "WALLET_BUS_RECHARGE", "WALLET_BUS_DELETE", "WALLET_BUS_THIRD_DELETE", "WALLET_ENTRANCE_OPEN", "WALLET_ENTRANCE_DELETE", "WALLET_ENTRANCE_CRACK", "WALLET_COMMAND_TAI_INSTALL", "WALLET_COMMAND_OPENAPI_ENABLE", "WALLET_COMMAND_OPENAPI_DISABLE", "LINK_CONNECT", "LINK_DISCONNECT", "OTA_TRANSFER", "CLASSIC_WATCH_RES", "WATCH_FACE_INSTALL", "WATCH_FACE_SYNC", "WATCH_APP_SHOW", "WATCH_APP_INSTALL", "WEATHER_LOCATION", "WEATHER_P2W", "WEATHER_W2P", "NOTIFICATION_SERVICE", "NOTIFICATION_POST", "NOTIFICATION_INTERCEPT", "DB_RECOVERY", "STEP_CLEAN", "PAIR", "KEEP", "DATA_SYNC", "OPERATION_ACCOUNT_LOGIN", "VO2_MAX_CALCULATE", "TIME_SYNC", "PROCESS_KILL", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class Scenes {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Scenes[] $VALUES;
    public static final Scenes WALLET_BUS_OPEN = new Scenes("WALLET_BUS_OPEN", 0);
    public static final Scenes WALLET_BUS_MOVE_IN = new Scenes("WALLET_BUS_MOVE_IN", 1);
    public static final Scenes WALLET_BUS_MOVE_OUT = new Scenes("WALLET_BUS_MOVE_OUT", 2);
    public static final Scenes WALLET_BUS_OPEN_RECHARGE = new Scenes("WALLET_BUS_OPEN_RECHARGE", 3);
    public static final Scenes WALLET_BUS_RECHARGE = new Scenes("WALLET_BUS_RECHARGE", 4);
    public static final Scenes WALLET_BUS_DELETE = new Scenes("WALLET_BUS_DELETE", 5);
    public static final Scenes WALLET_BUS_THIRD_DELETE = new Scenes("WALLET_BUS_THIRD_DELETE", 6);
    public static final Scenes WALLET_ENTRANCE_OPEN = new Scenes("WALLET_ENTRANCE_OPEN", 7);
    public static final Scenes WALLET_ENTRANCE_DELETE = new Scenes("WALLET_ENTRANCE_DELETE", 8);
    public static final Scenes WALLET_ENTRANCE_CRACK = new Scenes("WALLET_ENTRANCE_CRACK", 9);
    public static final Scenes WALLET_COMMAND_TAI_INSTALL = new Scenes("WALLET_COMMAND_TAI_INSTALL", 10);
    public static final Scenes WALLET_COMMAND_OPENAPI_ENABLE = new Scenes("WALLET_COMMAND_OPENAPI_ENABLE", 11);
    public static final Scenes WALLET_COMMAND_OPENAPI_DISABLE = new Scenes("WALLET_COMMAND_OPENAPI_DISABLE", 12);
    public static final Scenes LINK_CONNECT = new Scenes("LINK_CONNECT", 13);
    public static final Scenes LINK_DISCONNECT = new Scenes("LINK_DISCONNECT", 14);
    public static final Scenes OTA_TRANSFER = new Scenes("OTA_TRANSFER", 15);
    public static final Scenes CLASSIC_WATCH_RES = new Scenes("CLASSIC_WATCH_RES", 16);
    public static final Scenes WATCH_FACE_INSTALL = new Scenes("WATCH_FACE_INSTALL", 17);
    public static final Scenes WATCH_FACE_SYNC = new Scenes("WATCH_FACE_SYNC", 18);
    public static final Scenes WATCH_APP_SHOW = new Scenes("WATCH_APP_SHOW", 19);
    public static final Scenes WATCH_APP_INSTALL = new Scenes("WATCH_APP_INSTALL", 20);
    public static final Scenes WEATHER_LOCATION = new Scenes("WEATHER_LOCATION", 21);
    public static final Scenes WEATHER_P2W = new Scenes("WEATHER_P2W", 22);
    public static final Scenes WEATHER_W2P = new Scenes("WEATHER_W2P", 23);
    public static final Scenes NOTIFICATION_SERVICE = new Scenes("NOTIFICATION_SERVICE", 24);
    public static final Scenes NOTIFICATION_POST = new Scenes("NOTIFICATION_POST", 25);
    public static final Scenes NOTIFICATION_INTERCEPT = new Scenes("NOTIFICATION_INTERCEPT", 26);
    public static final Scenes DB_RECOVERY = new Scenes("DB_RECOVERY", 27);
    public static final Scenes STEP_CLEAN = new Scenes("STEP_CLEAN", 28);
    public static final Scenes PAIR = new Scenes("PAIR", 29);
    public static final Scenes KEEP = new Scenes("KEEP", 30);
    public static final Scenes DATA_SYNC = new Scenes("DATA_SYNC", 31);
    public static final Scenes OPERATION_ACCOUNT_LOGIN = new Scenes("OPERATION_ACCOUNT_LOGIN", 32);
    public static final Scenes VO2_MAX_CALCULATE = new Scenes("VO2_MAX_CALCULATE", 33);
    public static final Scenes TIME_SYNC = new Scenes("TIME_SYNC", 34);
    public static final Scenes PROCESS_KILL = new Scenes("PROCESS_KILL", 35);

    private static final /* synthetic */ Scenes[] $values() {
        return new Scenes[]{WALLET_BUS_OPEN, WALLET_BUS_MOVE_IN, WALLET_BUS_MOVE_OUT, WALLET_BUS_OPEN_RECHARGE, WALLET_BUS_RECHARGE, WALLET_BUS_DELETE, WALLET_BUS_THIRD_DELETE, WALLET_ENTRANCE_OPEN, WALLET_ENTRANCE_DELETE, WALLET_ENTRANCE_CRACK, WALLET_COMMAND_TAI_INSTALL, WALLET_COMMAND_OPENAPI_ENABLE, WALLET_COMMAND_OPENAPI_DISABLE, LINK_CONNECT, LINK_DISCONNECT, OTA_TRANSFER, CLASSIC_WATCH_RES, WATCH_FACE_INSTALL, WATCH_FACE_SYNC, WATCH_APP_SHOW, WATCH_APP_INSTALL, WEATHER_LOCATION, WEATHER_P2W, WEATHER_W2P, NOTIFICATION_SERVICE, NOTIFICATION_POST, NOTIFICATION_INTERCEPT, DB_RECOVERY, STEP_CLEAN, PAIR, KEEP, DATA_SYNC, OPERATION_ACCOUNT_LOGIN, VO2_MAX_CALCULATE, TIME_SYNC, PROCESS_KILL};
    }

    static {
        Scenes[] scenesArr$values = $values();
        $VALUES = scenesArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(scenesArr$values);
    }

    private Scenes(String str, int i) {
    }

    @NotNull
    public static EnumEntries<Scenes> getEntries() {
        return $ENTRIES;
    }

    public static Scenes valueOf(String str) {
        return (Scenes) Enum.valueOf(Scenes.class, str);
    }

    public static Scenes[] values() {
        return (Scenes[]) $VALUES.clone();
    }
}
