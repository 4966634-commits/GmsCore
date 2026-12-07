package com.heytap.sports.cast.fluidcloudlottie;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/heytap/sports/cast/fluidcloudlottie/SportCastFluidCloudLottieStyle;", "", "", "dirName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getDirName", "()Ljava/lang/String;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "CLASSIC", "TRANSCENDENT", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastFluidCloudLottieStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportCastFluidCloudLottieStyle[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String dirName;
    public static final SportCastFluidCloudLottieStyle CLASSIC = new SportCastFluidCloudLottieStyle("CLASSIC", 0, "classic");
    public static final SportCastFluidCloudLottieStyle TRANSCENDENT = new SportCastFluidCloudLottieStyle("TRANSCENDENT", 1, "transcendent");

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/cast/fluidcloudlottie/SportCastFluidCloudLottieStyle$a;", "", "<init>", "()V", "", "isFatBurnMode", "Lcom/heytap/sports/cast/fluidcloudlottie/SportCastFluidCloudLottieStyle;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)Lcom/heytap/sports/cast/fluidcloudlottie/SportCastFluidCloudLottieStyle;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.fluidcloudlottie.SportCastFluidCloudLottieStyle$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SportCastFluidCloudLottieStyle a(boolean isFatBurnMode) {
            return isFatBurnMode ? SportCastFluidCloudLottieStyle.TRANSCENDENT : SportCastFluidCloudLottieStyle.CLASSIC;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ SportCastFluidCloudLottieStyle[] $values() {
        return new SportCastFluidCloudLottieStyle[]{CLASSIC, TRANSCENDENT};
    }

    static {
        SportCastFluidCloudLottieStyle[] sportCastFluidCloudLottieStyleArr$values = $values();
        $VALUES = sportCastFluidCloudLottieStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportCastFluidCloudLottieStyleArr$values);
        INSTANCE = new Companion(null);
    }

    private SportCastFluidCloudLottieStyle(String str, int i, String str2) {
        this.dirName = str2;
    }

    @NotNull
    public static EnumEntries<SportCastFluidCloudLottieStyle> getEntries() {
        return $ENTRIES;
    }

    public static SportCastFluidCloudLottieStyle valueOf(String str) {
        return (SportCastFluidCloudLottieStyle) Enum.valueOf(SportCastFluidCloudLottieStyle.class, str);
    }

    public static SportCastFluidCloudLottieStyle[] values() {
        return (SportCastFluidCloudLottieStyle[]) $VALUES.clone();
    }

    @NotNull
    public final String getDirName() {
        return this.dirName;
    }
}
