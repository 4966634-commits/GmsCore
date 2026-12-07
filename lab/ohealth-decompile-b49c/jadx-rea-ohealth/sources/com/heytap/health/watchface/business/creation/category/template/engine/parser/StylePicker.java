package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\nHÆ\u0003JT\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0004HÖ\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;", ExifInterface.GPS_DIRECTION_TRUE, "", "current", "", "source", "showStyleList", "", "hideOption", "options", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;)V", "getCurrent", "()Ljava/lang/String;", "getSource", "getShowStyleList", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHideOption", "getOptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StylePicker;", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class StylePicker<T> {
    public static final int $stable = 8;

    @SerializedName("current")
    @Nullable
    private final String current;

    @SerializedName("hideOption")
    @Nullable
    private final Boolean hideOption;

    @SerializedName("options")
    @NotNull
    private final List<T> options;

    @SerializedName("showStyleList")
    @Nullable
    private final Boolean showStyleList;

    @SerializedName("source")
    @Nullable
    private final String source;

    public StylePicker() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ StylePicker copy$default(StylePicker stylePicker, String str, String str2, Boolean bool, Boolean bool2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stylePicker.current;
        }
        if ((i & 2) != 0) {
            str2 = stylePicker.source;
        }
        if ((i & 4) != 0) {
            bool = stylePicker.showStyleList;
        }
        if ((i & 8) != 0) {
            bool2 = stylePicker.hideOption;
        }
        if ((i & 16) != 0) {
            list = stylePicker.options;
        }
        List list2 = list;
        Boolean bool3 = bool;
        return stylePicker.copy(str, str2, bool3, bool2, list2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getCurrent() {
        return this.current;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Boolean getShowStyleList() {
        return this.showStyleList;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Boolean getHideOption() {
        return this.hideOption;
    }

    @NotNull
    public final List<T> component5() {
        return this.options;
    }

    @NotNull
    public final StylePicker<T> copy(@Nullable String current, @Nullable String source, @Nullable Boolean showStyleList, @Nullable Boolean hideOption, @NotNull List<? extends T> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return new StylePicker<>(current, source, showStyleList, hideOption, options);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StylePicker)) {
            return false;
        }
        StylePicker stylePicker = (StylePicker) other;
        return Intrinsics.areEqual(this.current, stylePicker.current) && Intrinsics.areEqual(this.source, stylePicker.source) && Intrinsics.areEqual(this.showStyleList, stylePicker.showStyleList) && Intrinsics.areEqual(this.hideOption, stylePicker.hideOption) && Intrinsics.areEqual(this.options, stylePicker.options);
    }

    @Nullable
    public final String getCurrent() {
        return this.current;
    }

    @Nullable
    public final Boolean getHideOption() {
        return this.hideOption;
    }

    @NotNull
    public final List<T> getOptions() {
        return this.options;
    }

    @Nullable
    public final Boolean getShowStyleList() {
        return this.showStyleList;
    }

    @Nullable
    public final String getSource() {
        return this.source;
    }

    public int hashCode() {
        String str = this.current;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.source;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.showStyleList;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hideOption;
        return ((iHashCode3 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + this.options.hashCode();
    }

    @NotNull
    public String toString() {
        return "StylePicker(current=" + this.current + ", source=" + this.source + ", showStyleList=" + this.showStyleList + ", hideOption=" + this.hideOption + ", options=" + this.options + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StylePicker(@Nullable String str, @Nullable String str2, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull List<? extends T> options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.current = str;
        this.source = str2;
        this.showStyleList = bool;
        this.hideOption = bool2;
        this.options = options;
    }

    public /* synthetic */ StylePicker(String str, String str2, Boolean bool, Boolean bool2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? CollectionsKt.emptyList() : list);
    }
}
