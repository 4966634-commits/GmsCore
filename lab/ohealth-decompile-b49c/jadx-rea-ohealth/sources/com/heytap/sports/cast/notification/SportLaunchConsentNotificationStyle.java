package com.heytap.sports.cast.notification;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.sportcast.R$string;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/sports/cast/notification/SportLaunchConsentNotificationStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "OPPO_LIVE_UPDATE", "GOOGLE_LIVE_UPDATE", "API36_STANDARD", "COMPAT_STANDARD", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportLaunchConsentNotificationStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportLaunchConsentNotificationStyle[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final SportLaunchConsentNotificationStyle OPPO_LIVE_UPDATE = new SportLaunchConsentNotificationStyle("OPPO_LIVE_UPDATE", 0);
    public static final SportLaunchConsentNotificationStyle GOOGLE_LIVE_UPDATE = new SportLaunchConsentNotificationStyle("GOOGLE_LIVE_UPDATE", 1);
    public static final SportLaunchConsentNotificationStyle API36_STANDARD = new SportLaunchConsentNotificationStyle("API36_STANDARD", 2);
    public static final SportLaunchConsentNotificationStyle COMPAT_STANDARD = new SportLaunchConsentNotificationStyle("COMPAT_STANDARD", 3);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\tJ%\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/notification/SportLaunchConsentNotificationStyle$a;", "", "<init>", "()V", "", "useFluidCloudTitle", "useOldCopy", "", "c", "(ZZ)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sdkInt", "canPostPromoted", "isColorOS16", "d", "(IZZ)Z", "supportCustomCard", "Lcom/heytap/sports/cast/notification/SportLaunchConsentNotificationStyle$b;", "b", "(IZZZ)Lcom/heytap/sports/cast/notification/SportLaunchConsentNotificationStyle$b;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.notification.SportLaunchConsentNotificationStyle$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(boolean useFluidCloudTitle, boolean useOldCopy) {
            return !useFluidCloudTitle ? R$string.sport_cast_watch_always_allow_dialog_message_notification : useOldCopy ? R$string.sport_cast_watch_always_allow_dialog_message_old : R$string.sport_cast_watch_always_allow_dialog_message;
        }

        @NotNull
        public final Decision b(int sdkInt, boolean canPostPromoted, boolean isColorOS16, boolean supportCustomCard) {
            return sdkInt < 36 ? new Decision(SportLaunchConsentNotificationStyle.COMPAT_STANDARD, false, false) : (canPostPromoted && isColorOS16) ? new Decision(SportLaunchConsentNotificationStyle.OPPO_LIVE_UPDATE, true, supportCustomCard) : canPostPromoted ? new Decision(SportLaunchConsentNotificationStyle.GOOGLE_LIVE_UPDATE, true, false) : new Decision(SportLaunchConsentNotificationStyle.API36_STANDARD, false, false);
        }

        public final int c(boolean useFluidCloudTitle, boolean useOldCopy) {
            return !useFluidCloudTitle ? R$string.sport_cast_watch_launch_consent_title_notification : useOldCopy ? R$string.sport_cast_watch_launch_consent_title_old : R$string.sport_cast_watch_launch_consent_title;
        }

        public final boolean d(int sdkInt, boolean canPostPromoted, boolean isColorOS16) {
            return sdkInt >= 36 && canPostPromoted && isColorOS16;
        }

        public Companion() {
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/sports/cast/notification/SportLaunchConsentNotificationStyle$b;", "", "Lcom/heytap/sports/cast/notification/SportLaunchConsentNotificationStyle;", "style", "", "requestPromoted", "attachCustomCard", "<init>", "(Lcom/heytap/sports/cast/notification/SportLaunchConsentNotificationStyle;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/notification/SportLaunchConsentNotificationStyle;", "c", "()Lcom/heytap/sports/cast/notification/SportLaunchConsentNotificationStyle;", "b", "Z", "()Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.notification.SportLaunchConsentNotificationStyle$b, reason: from toString */
    public static final /* data */ class Decision {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SportLaunchConsentNotificationStyle style;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean requestPromoted;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean attachCustomCard;

        public Decision(@NotNull SportLaunchConsentNotificationStyle style, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(style, "style");
            this.style = style;
            this.requestPromoted = z;
            this.attachCustomCard = z2;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getAttachCustomCard() {
            return this.attachCustomCard;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getRequestPromoted() {
            return this.requestPromoted;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final SportLaunchConsentNotificationStyle getStyle() {
            return this.style;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Decision)) {
                return false;
            }
            Decision decision = (Decision) other;
            return this.style == decision.style && this.requestPromoted == decision.requestPromoted && this.attachCustomCard == decision.attachCustomCard;
        }

        public int hashCode() {
            return (((this.style.hashCode() * 31) + Boolean.hashCode(this.requestPromoted)) * 31) + Boolean.hashCode(this.attachCustomCard);
        }

        @NotNull
        public String toString() {
            return "Decision(style=" + this.style + ", requestPromoted=" + this.requestPromoted + ", attachCustomCard=" + this.attachCustomCard + ")";
        }
    }

    private static final /* synthetic */ SportLaunchConsentNotificationStyle[] $values() {
        return new SportLaunchConsentNotificationStyle[]{OPPO_LIVE_UPDATE, GOOGLE_LIVE_UPDATE, API36_STANDARD, COMPAT_STANDARD};
    }

    static {
        SportLaunchConsentNotificationStyle[] sportLaunchConsentNotificationStyleArr$values = $values();
        $VALUES = sportLaunchConsentNotificationStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportLaunchConsentNotificationStyleArr$values);
        INSTANCE = new Companion(null);
    }

    private SportLaunchConsentNotificationStyle(String str, int i) {
    }

    @NotNull
    public static EnumEntries<SportLaunchConsentNotificationStyle> getEntries() {
        return $ENTRIES;
    }

    public static SportLaunchConsentNotificationStyle valueOf(String str) {
        return (SportLaunchConsentNotificationStyle) Enum.valueOf(SportLaunchConsentNotificationStyle.class, str);
    }

    public static SportLaunchConsentNotificationStyle[] values() {
        return (SportLaunchConsentNotificationStyle[]) $VALUES.clone();
    }
}
