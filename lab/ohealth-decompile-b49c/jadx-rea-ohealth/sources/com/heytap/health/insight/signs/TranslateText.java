package com.heytap.health.insight.signs;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/insight/signs/TranslateText;", "", "appTranslateText", "Lcom/heytap/health/insight/signs/AppTranslateText;", "watchTranslateText", "Lcom/heytap/health/insight/signs/WatchTranslateText;", "<init>", "(Lcom/heytap/health/insight/signs/AppTranslateText;Lcom/heytap/health/insight/signs/WatchTranslateText;)V", "getAppTranslateText", "()Lcom/heytap/health/insight/signs/AppTranslateText;", "getWatchTranslateText", "()Lcom/heytap/health/insight/signs/WatchTranslateText;", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class TranslateText {
    public static final int $stable = 8;

    @NotNull
    private final AppTranslateText appTranslateText;

    @NotNull
    private final WatchTranslateText watchTranslateText;

    public TranslateText(@NotNull AppTranslateText appTranslateText, @NotNull WatchTranslateText watchTranslateText) {
        Intrinsics.checkNotNullParameter(appTranslateText, "appTranslateText");
        Intrinsics.checkNotNullParameter(watchTranslateText, "watchTranslateText");
        this.appTranslateText = appTranslateText;
        this.watchTranslateText = watchTranslateText;
    }

    public static /* synthetic */ TranslateText copy$default(TranslateText translateText, AppTranslateText appTranslateText, WatchTranslateText watchTranslateText, int i, Object obj) {
        if ((i & 1) != 0) {
            appTranslateText = translateText.appTranslateText;
        }
        if ((i & 2) != 0) {
            watchTranslateText = translateText.watchTranslateText;
        }
        return translateText.copy(appTranslateText, watchTranslateText);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final AppTranslateText getAppTranslateText() {
        return this.appTranslateText;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final WatchTranslateText getWatchTranslateText() {
        return this.watchTranslateText;
    }

    @NotNull
    public final TranslateText copy(@NotNull AppTranslateText appTranslateText, @NotNull WatchTranslateText watchTranslateText) {
        Intrinsics.checkNotNullParameter(appTranslateText, "appTranslateText");
        Intrinsics.checkNotNullParameter(watchTranslateText, "watchTranslateText");
        return new TranslateText(appTranslateText, watchTranslateText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslateText)) {
            return false;
        }
        TranslateText translateText = (TranslateText) other;
        return Intrinsics.areEqual(this.appTranslateText, translateText.appTranslateText) && Intrinsics.areEqual(this.watchTranslateText, translateText.watchTranslateText);
    }

    @NotNull
    public final AppTranslateText getAppTranslateText() {
        return this.appTranslateText;
    }

    @NotNull
    public final WatchTranslateText getWatchTranslateText() {
        return this.watchTranslateText;
    }

    public int hashCode() {
        return (this.appTranslateText.hashCode() * 31) + this.watchTranslateText.hashCode();
    }

    @NotNull
    public String toString() {
        return "TranslateText(appTranslateText=" + this.appTranslateText + ", watchTranslateText=" + this.watchTranslateText + ")";
    }
}
