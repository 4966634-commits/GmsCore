package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/a;", "", "<init>", "()V", "", "getId", "()Ljava/lang/String;", "id", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "getType", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "type", "getTitleId", "titleId", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StickerElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateParser$a;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TimeElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetElement;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class a {
    public static final int $stable = 0;

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String getId();

    @NotNull
    public abstract String getTitleId();

    @NotNull
    public abstract TemplateElementType getType();

    private a() {
    }
}
