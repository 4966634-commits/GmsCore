package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.gson.annotations.SerializedName;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.oplus.aiunit.vision.StickerContentItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J>\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u0010R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0012R\u0014\u0010'\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StickerElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/a;", "", "id", "titleId", "", "editable", "", "Lcom/oplus/aiunit/vision/qel;", DBDataCollection.CONTENT, "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StickerElement;", "toString", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getTitleId", "Z", "getEditable", "Ljava/util/List;", "getContent", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "getType", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "type", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class StickerElement extends a {
    public static final int $stable = 8;

    @SerializedName(DBDataCollection.CONTENT)
    @NotNull
    private final List<StickerContentItem> content;

    @SerializedName("editable")
    private final boolean editable;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("titleId")
    @NotNull
    private final String titleId;

    public StickerElement() {
        this(null, null, false, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StickerElement copy$default(StickerElement stickerElement, String str, String str2, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stickerElement.id;
        }
        if ((i & 2) != 0) {
            str2 = stickerElement.titleId;
        }
        if ((i & 4) != 0) {
            z = stickerElement.editable;
        }
        if ((i & 8) != 0) {
            list = stickerElement.content;
        }
        return stickerElement.copy(str, str2, z, list);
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

    /* renamed from: component3, reason: from getter */
    public final boolean getEditable() {
        return this.editable;
    }

    @NotNull
    public final List<StickerContentItem> component4() {
        return this.content;
    }

    @NotNull
    public final StickerElement copy(@NotNull String id, @NotNull String titleId, boolean editable, @NotNull List<StickerContentItem> content) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titleId, "titleId");
        Intrinsics.checkNotNullParameter(content, "content");
        return new StickerElement(id, titleId, editable, content);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StickerElement)) {
            return false;
        }
        StickerElement stickerElement = (StickerElement) other;
        return Intrinsics.areEqual(this.id, stickerElement.id) && Intrinsics.areEqual(this.titleId, stickerElement.titleId) && this.editable == stickerElement.editable && Intrinsics.areEqual(this.content, stickerElement.content);
    }

    @NotNull
    public final List<StickerContentItem> getContent() {
        return this.content;
    }

    public final boolean getEditable() {
        return this.editable;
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
        return TemplateElementType.STICKER;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.titleId.hashCode()) * 31) + Boolean.hashCode(this.editable)) * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "StickerElement(id=" + this.id + ", titleId=" + this.titleId + ", editable=" + this.editable + ", content=" + this.content + ")";
    }

    public /* synthetic */ StickerElement(String str, String str2, boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? true : z, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerElement(@NotNull String id, @NotNull String titleId, boolean z, @NotNull List<StickerContentItem> content) {
        super(null);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titleId, "titleId");
        Intrinsics.checkNotNullParameter(content, "content");
        this.id = id;
        this.titleId = titleId;
        this.editable = z;
        this.content = content;
    }
}
