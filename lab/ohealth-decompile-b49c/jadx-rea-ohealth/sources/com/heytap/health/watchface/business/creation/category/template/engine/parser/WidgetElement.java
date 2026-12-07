package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JL\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\"\u0010\rR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0012R\u0014\u0010(\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/a;", "", "id", "titleId", "defaultTintColor", "forceTintColor", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetContentItem;", DataCollection.CONTENT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetElement;", "toString", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getTitleId", "getDefaultTintColor", "getForceTintColor", "Ljava/util/List;", "getContent", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "getType", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "type", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class WidgetElement extends a {
    public static final int $stable = 8;

    @SerializedName(DataCollection.CONTENT)
    @NotNull
    private final List<WidgetContentItem> content;

    @SerializedName("defaultTintColor")
    @Nullable
    private final String defaultTintColor;

    @SerializedName("forceTintColor")
    @Nullable
    private final String forceTintColor;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("titleId")
    @NotNull
    private final String titleId;

    public WidgetElement() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ WidgetElement copy$default(WidgetElement widgetElement, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = widgetElement.id;
        }
        if ((i & 2) != 0) {
            str2 = widgetElement.titleId;
        }
        if ((i & 4) != 0) {
            str3 = widgetElement.defaultTintColor;
        }
        if ((i & 8) != 0) {
            str4 = widgetElement.forceTintColor;
        }
        if ((i & 16) != 0) {
            list = widgetElement.content;
        }
        List list2 = list;
        String str5 = str3;
        return widgetElement.copy(str, str2, str5, str4, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitleId() {
        return this.titleId;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getDefaultTintColor() {
        return this.defaultTintColor;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getForceTintColor() {
        return this.forceTintColor;
    }

    @NotNull
    public final List<WidgetContentItem> component5() {
        return this.content;
    }

    @NotNull
    public final WidgetElement copy(@NotNull String id, @NotNull String titleId, @Nullable String defaultTintColor, @Nullable String forceTintColor, @NotNull List<WidgetContentItem> content) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titleId, "titleId");
        Intrinsics.checkNotNullParameter(content, "content");
        return new WidgetElement(id, titleId, defaultTintColor, forceTintColor, content);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetElement)) {
            return false;
        }
        WidgetElement widgetElement = (WidgetElement) other;
        return Intrinsics.areEqual(this.id, widgetElement.id) && Intrinsics.areEqual(this.titleId, widgetElement.titleId) && Intrinsics.areEqual(this.defaultTintColor, widgetElement.defaultTintColor) && Intrinsics.areEqual(this.forceTintColor, widgetElement.forceTintColor) && Intrinsics.areEqual(this.content, widgetElement.content);
    }

    @NotNull
    public final List<WidgetContentItem> getContent() {
        return this.content;
    }

    @Nullable
    public final String getDefaultTintColor() {
        return this.defaultTintColor;
    }

    @Nullable
    public final String getForceTintColor() {
        return this.forceTintColor;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.engine.parser.a
    @NotNull
    public String getId() {
        return this.id;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.engine.parser.a
    @NotNull
    public String getTitleId() {
        return this.titleId;
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.engine.parser.a
    @NotNull
    public TemplateElementType getType() {
        return TemplateElementType.WIDGET;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.titleId.hashCode()) * 31;
        String str = this.defaultTintColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.forceTintColor;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "WidgetElement(id=" + this.id + ", titleId=" + this.titleId + ", defaultTintColor=" + this.defaultTintColor + ", forceTintColor=" + this.forceTintColor + ", content=" + this.content + ")";
    }

    public /* synthetic */ WidgetElement(String str, String str2, String str3, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetElement(@NotNull String id, @NotNull String titleId, @Nullable String str, @Nullable String str2, @NotNull List<WidgetContentItem> content) {
        super(null);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titleId, "titleId");
        Intrinsics.checkNotNullParameter(content, "content");
        this.id = id;
        this.titleId = titleId;
        this.defaultTintColor = str;
        this.forceTintColor = str2;
        this.content = content;
    }
}
