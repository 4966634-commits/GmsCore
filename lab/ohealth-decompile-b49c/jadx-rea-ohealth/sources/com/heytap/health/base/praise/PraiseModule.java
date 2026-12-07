package com.heytap.health.base.praise;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/base/praise/PraiseModule;", "", "", "value", "", "netModuleKey", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "getValue", "()I", "Ljava/lang/String;", "getNetModuleKey", "()Ljava/lang/String;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "INVALID_MODULE", "H5_POINTS_LOTTERY", "APP_COURSE_SHARE", "APP_RECORD_SHARE", "H5_POINTS_FLOATING_WINDOW", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PraiseModule {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PraiseModule[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String netModuleKey;
    private final int value;
    public static final PraiseModule INVALID_MODULE = new PraiseModule("INVALID_MODULE", 0, -1, "invalidModule");
    public static final PraiseModule H5_POINTS_LOTTERY = new PraiseModule("H5_POINTS_LOTTERY", 1, 0, "androidIntIuckPopWin");
    public static final PraiseModule APP_COURSE_SHARE = new PraiseModule("APP_COURSE_SHARE", 2, 1, "androidShareCurr");
    public static final PraiseModule APP_RECORD_SHARE = new PraiseModule("APP_RECORD_SHARE", 3, 2, "androidShareSport");
    public static final PraiseModule H5_POINTS_FLOATING_WINDOW = new PraiseModule("H5_POINTS_FLOATING_WINDOW", 4, 3, "androidIntSusWin");

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/base/praise/PraiseModule$a;", "", "<init>", "()V", "", "value", "Lcom/heytap/health/base/praise/PraiseModule;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/heytap/health/base/praise/PraiseModule;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.base.praise.PraiseModule$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final PraiseModule a(int value) {
            PraiseModule praiseModule = PraiseModule.H5_POINTS_LOTTERY;
            if (value == praiseModule.getValue()) {
                return praiseModule;
            }
            PraiseModule praiseModule2 = PraiseModule.APP_COURSE_SHARE;
            if (value == praiseModule2.getValue()) {
                return praiseModule2;
            }
            PraiseModule praiseModule3 = PraiseModule.APP_RECORD_SHARE;
            return value == praiseModule3.getValue() ? praiseModule3 : PraiseModule.INVALID_MODULE;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ PraiseModule[] $values() {
        return new PraiseModule[]{INVALID_MODULE, H5_POINTS_LOTTERY, APP_COURSE_SHARE, APP_RECORD_SHARE, H5_POINTS_FLOATING_WINDOW};
    }

    static {
        PraiseModule[] praiseModuleArr$values = $values();
        $VALUES = praiseModuleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(praiseModuleArr$values);
        INSTANCE = new Companion(null);
    }

    private PraiseModule(String str, int i, int i2, String str2) {
        this.value = i2;
        this.netModuleKey = str2;
    }

    @NotNull
    public static EnumEntries<PraiseModule> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    @NotNull
    public static final PraiseModule getModuleFromValue(int i) {
        return INSTANCE.a(i);
    }

    public static PraiseModule valueOf(String str) {
        return (PraiseModule) Enum.valueOf(PraiseModule.class, str);
    }

    public static PraiseModule[] values() {
        return (PraiseModule[]) $VALUES.clone();
    }

    @NotNull
    public final String getNetModuleKey() {
        return this.netModuleKey;
    }

    public final int getValue() {
        return this.value;
    }
}
