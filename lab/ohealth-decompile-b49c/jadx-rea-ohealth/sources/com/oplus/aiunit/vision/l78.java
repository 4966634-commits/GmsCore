package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FrameContentItem;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FrameElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FrameSubContentItem;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateElementType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001\rB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\r\u0010\bR\u0017\u0010\u001e\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u0014\u0010\u001dR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u000f\u0010\bR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0019\u0010#¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/l78;", "Lcom/oplus/aiunit/vision/qym;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameElement;", "element", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameElement;)V", "", "e", "()Ljava/lang/String;", "relatedId", "Lcom/oplus/aiunit/vision/n78;", "f", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/n78;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameElement;", "b", "Ljava/lang/String;", "getId", "id", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "c", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "getType", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "type", "d", "titleId", "", "Z", "()Z", "showTab", "currentId", "", "g", "Ljava/util/List;", "()Ljava/util/List;", "slots", CmcdData.STREAMING_FORMAT_HLS, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFramePalette.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FramePalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/FramePalette\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1563#2:187\n1634#2,2:188\n1563#2:190\n1634#2,3:191\n1636#2:194\n1761#2,3:196\n295#2,2:199\n1#3:195\n*S KotlinDebug\n*F\n+ 1 FramePalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/FramePalette\n*L\n41#1:187\n41#1:188,2\n53#1:190\n53#1:191,3\n41#1:194\n72#1:196,3\n78#1:199,2\n*E\n"})
/* loaded from: classes2.dex */
public final class l78 implements qym {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int i = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final FrameElement element;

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

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final String currentId;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final List<FrameSlot> slots;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/l78$a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameSubContentItem;", "Lcom/oplus/aiunit/vision/s78;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameSubContentItem;)Lcom/oplus/aiunit/vision/s78;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.l78$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FrameSubSlot b(FrameSubContentItem frameSubContentItem) {
            return new FrameSubSlot(frameSubContentItem.getBgMask(), frameSubContentItem.getBgShadeMask(), frameSubContentItem.getFgMask(), frameSubContentItem.getVideoFgMask(), frameSubContentItem.getBorder(), frameSubContentItem.getGuideLines());
        }

        public Companion() {
        }
    }

    public l78(@NotNull FrameElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.element = element;
        if (element.getContent().isEmpty()) {
            throw new TemplateParseException("frame element '" + element.getId() + "' has empty content", null, 2, null);
        }
        this.id = element.getId();
        this.type = element.getType();
        this.titleId = element.getTitleId();
        this.showTab = element.getEditable();
        this.currentId = element.getCurrent();
        List<FrameContentItem> content = element.getContent();
        int i2 = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(content, 10));
        for (FrameContentItem frameContentItem : content) {
            String id = frameContentItem.getId();
            String relatedId = frameContentItem.getRelatedId();
            String mask = frameContentItem.getMask();
            String preview = frameContentItem.getPreview();
            String bgMask = frameContentItem.getBgMask();
            String bgShadeMask = frameContentItem.getBgShadeMask();
            String fgMask = frameContentItem.getFgMask();
            String videoFgMask = frameContentItem.getVideoFgMask();
            String border = frameContentItem.getBorder();
            List<TemplateLine> guideLines = frameContentItem.getGuideLines();
            List<FrameSubContentItem> subContents = frameContentItem.getSubContents();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(subContents, i2));
            Iterator<T> it = subContents.iterator();
            while (it.hasNext()) {
                arrayList2.add(INSTANCE.b((FrameSubContentItem) it.next()));
            }
            FrameSlot n78Var = new FrameSlot(id, relatedId, mask, preview, bgMask, bgShadeMask, fgMask, videoFgMask, border, guideLines, arrayList2, this.element.getForceNoTint());
            if (n78Var.o() == null) {
                throw new TemplateParseException("frame content '" + frameContentItem.getId() + "' in '" + this.element.getId() + "' has empty mask fields", null, 2, null);
            }
            arrayList.add(n78Var);
            i2 = 10;
        }
        this.slots = arrayList;
    }

    @Override // com.oplus.aiunit.vision.qym
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getTitleId() {
        return this.titleId;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getCurrentId() {
        return this.currentId;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShowTab() {
        return this.showTab;
    }

    @NotNull
    public final List<FrameSlot> d() {
        return this.slots;
    }

    @NotNull
    public final String e() {
        if (!this.showTab) {
            return ((FrameSlot) CollectionsKt.first((List) this.slots)).getId();
        }
        String str = this.currentId;
        if (str == null || StringsKt.isBlank(str)) {
            str = null;
        }
        if (str != null) {
            List<FrameSlot> list = this.slots;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((FrameSlot) it.next()).getId(), str)) {
                        return str;
                    }
                }
            }
        }
        return ((FrameSlot) CollectionsKt.first((List) this.slots)).getId();
    }

    @Nullable
    public final FrameSlot f(@Nullable String relatedId) {
        Object next;
        Iterator<T> it = this.slots.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((FrameSlot) next).getRelatedId(), relatedId)) {
                break;
            }
        }
        return (FrameSlot) next;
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
