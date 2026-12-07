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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JT\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b&\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b'\u0010\u0012R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010\u0016R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/a;", "", "id", "titleId", "", "editable", "current", "forceNoTint", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameContentItem;", DataCollection.CONTENT, "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "component5", "component6", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/util/List;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameElement;", "toString", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getTitleId", "Z", "getEditable", "getCurrent", "getForceNoTint", "Ljava/util/List;", "getContent", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "getType", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "type", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class FrameElement extends a {
    public static final int $stable = 8;

    @SerializedName(DataCollection.CONTENT)
    @NotNull
    private final List<FrameContentItem> content;

    @SerializedName("current")
    @Nullable
    private final String current;

    @SerializedName("editable")
    private final boolean editable;

    @SerializedName("forceNoTint")
    private final boolean forceNoTint;

    @SerializedName("id")
    @NotNull
    private final String id;

    @SerializedName("titleId")
    @NotNull
    private final String titleId;

    public FrameElement() {
        this(null, null, false, null, false, null, 63, null);
    }

    public static /* synthetic */ FrameElement copy$default(FrameElement frameElement, String str, String str2, boolean z, String str3, boolean z2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = frameElement.id;
        }
        if ((i & 2) != 0) {
            str2 = frameElement.titleId;
        }
        if ((i & 4) != 0) {
            z = frameElement.editable;
        }
        if ((i & 8) != 0) {
            str3 = frameElement.current;
        }
        if ((i & 16) != 0) {
            z2 = frameElement.forceNoTint;
        }
        if ((i & 32) != 0) {
            list = frameElement.content;
        }
        boolean z3 = z2;
        List list2 = list;
        return frameElement.copy(str, str2, z, str3, z3, list2);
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

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getCurrent() {
        return this.current;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getForceNoTint() {
        return this.forceNoTint;
    }

    @NotNull
    public final List<FrameContentItem> component6() {
        return this.content;
    }

    @NotNull
    public final FrameElement copy(@NotNull String id, @NotNull String titleId, boolean editable, @Nullable String current, boolean forceNoTint, @NotNull List<FrameContentItem> content) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titleId, "titleId");
        Intrinsics.checkNotNullParameter(content, "content");
        return new FrameElement(id, titleId, editable, current, forceNoTint, content);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FrameElement)) {
            return false;
        }
        FrameElement frameElement = (FrameElement) other;
        return Intrinsics.areEqual(this.id, frameElement.id) && Intrinsics.areEqual(this.titleId, frameElement.titleId) && this.editable == frameElement.editable && Intrinsics.areEqual(this.current, frameElement.current) && this.forceNoTint == frameElement.forceNoTint && Intrinsics.areEqual(this.content, frameElement.content);
    }

    @NotNull
    public final List<FrameContentItem> getContent() {
        return this.content;
    }

    @Nullable
    public final String getCurrent() {
        return this.current;
    }

    public final boolean getEditable() {
        return this.editable;
    }

    public final boolean getForceNoTint() {
        return this.forceNoTint;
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
        return TemplateElementType.FRAME;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.titleId.hashCode()) * 31) + Boolean.hashCode(this.editable)) * 31;
        String str = this.current;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.forceNoTint)) * 31) + this.content.hashCode();
    }

    @NotNull
    public String toString() {
        return "FrameElement(id=" + this.id + ", titleId=" + this.titleId + ", editable=" + this.editable + ", current=" + this.current + ", forceNoTint=" + this.forceNoTint + ", content=" + this.content + ")";
    }

    public /* synthetic */ FrameElement(String str, String str2, boolean z, String str3, boolean z2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameElement(@NotNull String id, @NotNull String titleId, boolean z, @Nullable String str, boolean z2, @NotNull List<FrameContentItem> content) {
        super(null);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titleId, "titleId");
        Intrinsics.checkNotNullParameter(content, "content");
        this.id = id;
        this.titleId = titleId;
        this.editable = z;
        this.current = str;
        this.forceNoTint = z2;
        this.content = content;
    }
}
