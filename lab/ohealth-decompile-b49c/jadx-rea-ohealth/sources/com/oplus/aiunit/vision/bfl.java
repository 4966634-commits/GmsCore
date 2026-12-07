package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.StickerElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateElementType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0006\u0010\fR\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/bfl;", "Lcom/oplus/aiunit/vision/qym;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StickerElement;", "element", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StickerElement;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StickerElement;", "", "b", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "id", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "c", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "getType", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "type", "d", "titleId", "", "e", "Z", "getShowTab", "()Z", "showTab", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class bfl implements qym {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final StickerElement element;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TemplateElementType type;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String titleId;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean showTab;

    public bfl(@NotNull StickerElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.element = element;
        this.id = element.getId();
        this.type = element.getType();
        this.titleId = element.getTitleId();
        this.showTab = element.getEditable();
    }

    @Override // com.oplus.aiunit.vision.qym
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getTitleId() {
        return this.titleId;
    }

    @Override // com.oplus.aiunit.vision.qym
    @NotNull
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.aiunit.vision.qym
    @NotNull
    public TemplateElementType getType() {
        return this.type;
    }
}
