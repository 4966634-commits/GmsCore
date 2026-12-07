package com.heytap.health.watchface.business.creation.category.template.engine.palette;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageContentItem;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateElementType;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.DataSourceChoice;
import com.oplus.aiunit.vision.com;
import com.oplus.aiunit.vision.p3a;
import com.oplus.aiunit.vision.qym;
import com.oplus.aiunit.vision.w53;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010!\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0011\u0010\u0017R\u0017\u0010(\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010+\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R\u0017\u0010.\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'R\u0017\u00101\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b0\u0010'R\u0017\u00106\u001a\u0002028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b\u0014\u00105R\u0017\u00108\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b7\u0010%\u001a\u0004\b3\u0010'R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020:098\u0006¢\u0006\f\n\u0004\b-\u0010;\u001a\u0004\b7\u0010<R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020:098\u0006¢\u0006\f\n\u0004\b*\u0010;\u001a\u0004\b\u001d\u0010<R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020:098\u0006¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b$\u0010<R\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\bA\u0010\u0013\u001a\u0004\bB\u0010CR\u0013\u0010F\u001a\u0004\u0018\u00010:8F¢\u0006\u0006\u001a\u0004\b,\u0010ER\u0011\u0010I\u001a\u00020G8F¢\u0006\u0006\u001a\u0004\b)\u0010HR\u0013\u0010J\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b/\u0010\u0017R\u0013\u0010K\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017¨\u0006L"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;", "Lcom/oplus/aiunit/vision/qym;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageElement;", "element", "Lcom/oplus/aiunit/vision/w53;", "Lcom/oplus/aiunit/vision/c25;", "sharedDataSources", "Lcom/oplus/aiunit/vision/com;", "assetLoader", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageElement;Lcom/oplus/aiunit/vision/w53;Lcom/oplus/aiunit/vision/com;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "dataSourceId", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageElement;", "Lcom/oplus/aiunit/vision/w53;", "c", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "elementBgShadeMaskPath", "d", "getId", "id", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "e", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "getType", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateElementType;", "type", "titleId", "", "g", "Z", "getSupportsDof", "()Z", "supportsDof", CmcdData.STREAMING_FORMAT_HLS, "n", "supportsVideoDof", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_MANIFEST, "supportsFrameSplit", "j", "getSupportsBackgroundColor", "supportsBackgroundColor", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;", "k", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/ImageContentType;", "contentType", CmcdData.STREAM_TYPE_LIVE, "showTimeOverlayInImageEditor", "", "Lcom/oplus/aiunit/vision/p3a;", "Ljava/util/List;", "()Ljava/util/List;", "slots", "editableSlots", "o", "lockedSlots", TtmlNode.TAG_P, "getDataSources", "()Lcom/oplus/aiunit/vision/w53;", "dataSources", "()Lcom/oplus/aiunit/vision/p3a;", "primarySlot", "", "()I", "maxImageCount", "primaryWidgetId", "defaultDataSourceId", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImagePalette.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImagePalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/ImagePalette\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n1#2:99\n1563#3:100\n1634#3,3:101\n774#3:104\n865#3,2:105\n774#3:107\n865#3,2:108\n*S KotlinDebug\n*F\n+ 1 ImagePalette.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/palette/ImagePalette\n*L\n48#1:100\n48#1:101,3\n51#1:104\n51#1:105,2\n54#1:107\n54#1:108,2\n*E\n"})
/* loaded from: classes2.dex */
public final class a implements qym {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ImageElement element;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final w53<DataSourceChoice> sharedDataSources;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final String elementBgShadeMaskPath;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String id;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TemplateElementType type;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String titleId;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean supportsDof;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean supportsVideoDof;

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean supportsFrameSplit;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean supportsBackgroundColor;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final ImageContentType contentType;

    /* renamed from: l, reason: from kotlin metadata */
    public final boolean showTimeOverlayInImageEditor;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final List<p3a> slots;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final List<p3a> editableSlots;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final List<p3a> lockedSlots;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final w53<DataSourceChoice> dataSources;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.palette.a$a, reason: collision with other inner class name */
    public static final /* synthetic */ class C0447a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageContentType.values().length];
            try {
                iArr[ImageContentType.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public a(@NotNull ImageElement element, @NotNull w53<DataSourceChoice> sharedDataSources, @NotNull com assetLoader) {
        File fileC;
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(sharedDataSources, "sharedDataSources");
        Intrinsics.checkNotNullParameter(assetLoader, "assetLoader");
        this.element = element;
        this.sharedDataSources = sharedDataSources;
        String string = StringsKt.trim((CharSequence) element.getBgShadeMask()).toString();
        String absolutePath = null;
        string = StringsKt.isBlank(string) ? null : string;
        if (string != null && (fileC = assetLoader.c(string)) != null) {
            absolutePath = fileC.getAbsolutePath();
        }
        this.elementBgShadeMaskPath = absolutePath;
        this.id = element.getId();
        this.type = element.getType();
        this.titleId = element.getTitleId();
        this.supportsDof = element.getCapabilities().getDof();
        this.supportsVideoDof = element.getCapabilities().getVideoDof();
        this.supportsFrameSplit = element.getCapabilities().getFrameSplit();
        this.supportsBackgroundColor = element.getCapabilities().getBackgroundColor();
        this.contentType = ImageContentType.INSTANCE.a(element.getContentType());
        this.showTimeOverlayInImageEditor = element.getShowTimeOverlayInImageEditor();
        List<ImageContentItem> content = element.getContent();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(content, 10));
        Iterator<T> it = content.iterator();
        while (it.hasNext()) {
            arrayList.add(new p3a((ImageContentItem) it.next()));
        }
        this.slots = arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((p3a) obj).getLocked()) {
                arrayList2.add(obj);
            }
        }
        this.editableSlots = arrayList2;
        List<p3a> list = this.slots;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (((p3a) obj2).getLocked()) {
                arrayList3.add(obj2);
            }
        }
        this.lockedSlots = arrayList3;
        this.dataSources = this.sharedDataSources;
    }

    @Override // com.oplus.aiunit.vision.qym
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getTitleId() {
        return this.titleId;
    }

    @NotNull
    public final TemplateImageItem b(@NotNull TemplateImageItem item, @Nullable String dataSourceId) {
        TemplateImageItem templateImageItemA;
        Intrinsics.checkNotNullParameter(item, "item");
        p3a p3aVarI = i();
        return (p3aVarI == null || (templateImageItemA = p3aVarI.a(item, dataSourceId)) == null) ? TemplateImageItem.copy$default(item, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, dataSourceId, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1048577, -1, 3, null) : templateImageItemA;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ImageContentType getContentType() {
        return this.contentType;
    }

    @Nullable
    public final String d() {
        return this.dataSources.getDefaultId();
    }

    @NotNull
    public final List<p3a> e() {
        return this.editableSlots;
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final String getElementBgShadeMaskPath() {
        return this.elementBgShadeMaskPath;
    }

    @NotNull
    public final List<p3a> g() {
        return this.lockedSlots;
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

    public final int h() {
        Integer num;
        if (C0447a.$EnumSwitchMapping$0[this.contentType.ordinal()] == 1) {
            Integer numValueOf = Integer.valueOf(this.element.getMaxCount());
            num = numValueOf.intValue() > 0 ? numValueOf : null;
            if (num != null) {
                return num.intValue();
            }
            return 10;
        }
        p3a p3aVarI = i();
        if (p3aVarI != null) {
            return p3aVarI.getMaxCount();
        }
        Integer numValueOf2 = Integer.valueOf(this.element.getMaxCount());
        num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        if (num != null) {
            return num.intValue();
        }
        return 10;
    }

    @Nullable
    public final p3a i() {
        p3a p3aVar = (p3a) CollectionsKt.firstOrNull((List) this.editableSlots);
        return p3aVar == null ? (p3a) CollectionsKt.firstOrNull((List) this.slots) : p3aVar;
    }

    @Nullable
    public final String j() {
        p3a p3aVarI = i();
        if (p3aVarI != null) {
            return p3aVarI.getWidgetId();
        }
        return null;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getShowTimeOverlayInImageEditor() {
        return this.showTimeOverlayInImageEditor;
    }

    @NotNull
    public final List<p3a> l() {
        return this.slots;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getSupportsFrameSplit() {
        return this.supportsFrameSplit;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getSupportsVideoDof() {
        return this.supportsVideoDof;
    }
}
