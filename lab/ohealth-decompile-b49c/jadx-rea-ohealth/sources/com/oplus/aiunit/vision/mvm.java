package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ColorOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSource;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FontOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FrameElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageContentItem;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageMatchedInfo;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.StickerElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.StylePicker;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateParser;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TextContentItem;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TextElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TimeElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TimeStyleOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.WidgetContentItem;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.WidgetElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.WidgetOptionGroupItem;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallConfig;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateStickerSnapshotState;
import com.heytap.health.watchface.business.creation.category.template.preview.MatchedColorInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\u0016\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ/\u0010 \u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b \u0010!J3\u0010$\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u0004\u0018\u00010\u00062\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b0\u00101J'\u00105\u001a\b\u0012\u0004\u0012\u0002040\b2\b\u00103\u001a\u0004\u0018\u0001022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00106J)\u00108\u001a\u0004\u0018\u00010\u00062\b\u00103\u001a\u0004\u0018\u0001022\f\u00107\u001a\b\u0012\u0004\u0012\u0002040\bH\u0002¢\u0006\u0004\b8\u00109JQ\u0010A\u001a\u000204*\u00020:2\u0006\u0010;\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>2\b\b\u0002\u0010@\u001a\u00020\u0012H\u0002¢\u0006\u0004\bA\u0010BJ'\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\b2\b\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\bF\u0010GJ\u001b\u0010I\u001a\u00020E*\u00020H2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\bI\u0010JJ'\u0010N\u001a\b\u0012\u0004\u0012\u00020M0\b2\b\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\bN\u0010OJ%\u0010Q\u001a\u0004\u0018\u00010M*\u00020P2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\bQ\u0010RJ#\u0010S\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\bS\u0010\u001fJ)\u0010T\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\bT\u0010UJ'\u0010X\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010W\u001a\u00020VH\u0002¢\u0006\u0004\bX\u0010YJ!\u0010[\u001a\u0004\u0018\u00010\u00062\u0006\u0010W\u001a\u00020V2\u0006\u0010Z\u001a\u00020\u0006H\u0002¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010b\u001a\u00020a2\u0006\u0010`\u001a\u00020\u0006H\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010d\u001a\u00020a2\u0006\u0010`\u001a\u00020\u0006H\u0002¢\u0006\u0004\bd\u0010cJ+\u0010g\u001a\u0004\u0018\u00010f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010]\u001a\u00020\u00062\b\u0010e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bg\u0010h¨\u0006i"}, d2 = {"Lcom/oplus/aiunit/vision/mvm;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/rom;", DBTableConstants.BreathRateTable.CONFIG, "", "packRoot", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "b", "(Lcom/oplus/aiunit/vision/rom;Ljava/lang/String;)Ljava/util/List;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageContentItem;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageElement;", "imageElement", "Lcom/oplus/aiunit/vision/com;", "loader", "", "isMulti", "", "index", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageContentItem;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageElement;Lcom/oplus/aiunit/vision/com;ZI)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "persisted", "fromSlot", TtmlNode.TAG_P, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "candidate", "fallback", "g", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageContentItem;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageElement;I)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "relativeOrAbsolute", "prefix", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;", "path", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Z", "j", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TimeElement;", "timeElement", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TimeElement;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "r", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TimeElement;)Ljava/lang/String;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextElement;", "textElement", "Lcom/oplus/aiunit/vision/f2n;", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextElement;Ljava/lang/String;)Ljava/util/List;", "textSlots", "u", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextElement;Ljava/util/List;)Ljava/lang/String;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextContentItem;", "textElementId", "drawableLeftPath", "drawableRightPath", "", "drawableSpacing", "forceNoTint", "x", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextContentItem;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Float;Z)Lcom/oplus/aiunit/vision/f2n;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetElement;", "widgetElement", "Lcom/oplus/aiunit/vision/x4n;", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetElement;Ljava/lang/String;)Ljava/util/List;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetContentItem;", "y", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetContentItem;Ljava/lang/String;)Lcom/oplus/aiunit/vision/x4n;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StickerElement;", "stickerElement", "Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateStickerSnapshotState;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StickerElement;Ljava/lang/String;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/qel;", "w", "(Lcom/oplus/aiunit/vision/qel;Ljava/lang/String;I)Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateStickerSnapshotState;", "q", "t", "(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;", "Ljava/io/File;", "customDir", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/io/File;)Ljava/util/List;", "widgetKey", "k", "(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;", "configFileName", "v", "(Ljava/lang/String;)Ljava/lang/String;", "message", "", "n", "(Ljava/lang/String;)V", "o", "packageName", "Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/install/TemplateInstallConfig;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateOutConfigLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateOutConfigLoader.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateOutConfigLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,560:1\n1#2:561\n1#2:595\n1#2:612\n1573#3:562\n1604#3,4:563\n295#3,2:567\n295#3,2:569\n1573#3:571\n1604#3,4:572\n295#3,2:576\n1563#3:578\n1634#3,3:579\n1583#3,11:582\n1878#3,2:593\n1880#3:596\n1594#3:597\n1056#3:601\n1617#3,9:602\n1869#3:611\n1870#3:613\n1626#3:614\n1563#3:615\n1634#3,3:616\n295#3,2:619\n3829#4:598\n4344#4,2:599\n*S KotlinDebug\n*F\n+ 1 TemplateOutConfigLoader.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateOutConfigLoader\n*L\n423#1:595\n473#1:612\n101#1:562\n101#1:563,4\n304#1:567,2\n324#1:569,2\n332#1:571\n332#1:572,4\n348#1:576,2\n397#1:578\n397#1:579,3\n423#1:582,11\n423#1:593,2\n423#1:596\n423#1:597\n471#1:601\n473#1:602,9\n473#1:611\n473#1:613\n473#1:614\n539#1:615\n539#1:616,3\n542#1:619,2\n470#1:598\n470#1:599,2\n*E\n"})
/* loaded from: classes2.dex */
public final class mvm {

    @NotNull
    public static final mvm a = new mvm();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TemplateOutConfigLoader.kt\ncom/heytap/health/watchface/business/creation/category/template/install/TemplateOutConfigLoader\n*L\n1#1,328:1\n471#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
        }
    }

    public final TemplateImageItem a(ImageContentItem item, String packRoot, ImageElement imageElement, com loader, boolean isMulti, int index) {
        TemplateImageItem templateImageItemH = h(item, packRoot, imageElement, index);
        p3a p3aVar = new p3a(item);
        TemplateImageItem templateImageItemG = !item.getLocked() ? qtm.g(qtm.a, p3aVar, loader, null, isMulti, false, false, null, null, null, 496, null) : qtm.i(qtm.a, p3aVar, loader, null, 4, null);
        return templateImageItemG == null ? templateImageItemH : p(templateImageItemH, templateImageItemG);
    }

    public final List<TemplateImageItem> b(TemplateConfig config, String packRoot) {
        ImageElement imageElementD = config.d();
        if (imageElementD == null) {
            return CollectionsKt.emptyList();
        }
        com comVar = new com(packRoot, 0, 0, 6, null);
        boolean zIsMulti = ImageContentType.INSTANCE.a(imageElementD.getContentType()).isMulti();
        List<ImageContentItem> content = imageElementD.getContent();
        if (content.isEmpty()) {
            return j(packRoot);
        }
        List<ImageContentItem> list = content;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(a.a((ImageContentItem) obj, packRoot, imageElementD, comVar, zIsMulti, i));
            i = i2;
        }
        return arrayList;
    }

    public final List<TemplateStickerSnapshotState> c(StickerElement stickerElement, String packRoot) {
        if (stickerElement == null || stickerElement.getContent().isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<StickerContentItem> content = stickerElement.getContent();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : content) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TemplateStickerSnapshotState templateStickerSnapshotStateW = a.w((StickerContentItem) obj, packRoot, i);
            if (templateStickerSnapshotStateW != null) {
                arrayList.add(templateStickerSnapshotStateW);
            }
            i = i2;
        }
        return arrayList;
    }

    public final List<TemplateTextState> d(TextElement textElement, String packRoot) {
        if (textElement == null) {
            return CollectionsKt.emptyList();
        }
        String strQ = q(textElement.getDrawableLeft(), packRoot);
        String strQ2 = q(textElement.getDrawableRight(), packRoot);
        Integer drawableSpacing = textElement.getDrawableSpacing();
        Float fValueOf = null;
        if (drawableSpacing != null) {
            if (drawableSpacing.intValue() < 0) {
                drawableSpacing = null;
            }
            if (drawableSpacing != null) {
                fValueOf = Float.valueOf(drawableSpacing.intValue());
            }
        }
        Float f = fValueOf;
        List<TextContentItem> content = textElement.getContent();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(content, 10));
        int i = 0;
        for (Object obj : content) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(a.x((TextContentItem) obj, textElement.getId(), i, strQ, strQ2, f, textElement.getForceNoTint()));
            i = i2;
        }
        return arrayList;
    }

    public final TemplateTimeState e(TimeElement timeElement) {
        Object next;
        String current;
        StylePicker<FontOption> fontStyles;
        if (timeElement == null) {
            return new TemplateTimeState(null, null, null, null, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
        }
        String current2 = timeElement.getTimeStyles().getCurrent();
        Iterator<T> it = timeElement.getTimeStyles().getOptions().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((TimeStyleOption) next).getId(), current2)) {
                break;
            }
        }
        TimeStyleOption timeStyleOption = (TimeStyleOption) next;
        if (timeStyleOption == null || (fontStyles = timeStyleOption.getFontStyles()) == null || (current = fontStyles.getCurrent()) == null) {
            current = timeElement.getFontStyle().getCurrent();
        }
        return new TemplateTimeState(current2, current, timeElement.getFontWeight().getCurrent(), r(timeElement), 0.0f, r(timeElement), null, null, null, null, null, null, null, null, null, null, null, null, 262096, null);
    }

    public final List<TemplateWidgetSlotState> f(WidgetElement widgetElement, String packRoot) {
        if (widgetElement == null) {
            return CollectionsKt.emptyList();
        }
        List<WidgetContentItem> content = widgetElement.getContent();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(content, 10));
        Iterator<T> it = content.iterator();
        while (it.hasNext()) {
            arrayList.add(a.y((WidgetContentItem) it.next(), packRoot));
        }
        return arrayList;
    }

    public final String g(String candidate, String fallback) {
        return (candidate == null || StringsKt.isBlank(candidate) || !new File(candidate).exists()) ? ((fallback == null || StringsKt.isBlank(fallback) || !new File(fallback).exists()) && candidate != null) ? candidate : fallback : candidate;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem h(ImageContentItem item, String packRoot, ImageElement imageElement, int index) {
        String strQ;
        String time;
        String str = (String) CollectionsKt.firstOrNull((List) item.getSrc());
        String strQ2 = q(str, packRoot);
        String strS = s(item.getBgPath(), packRoot, index, "bg");
        String fgPath = item.getFgPath();
        if (fgPath == null) {
            strQ = null;
        } else {
            if (StringsKt.isBlank(fgPath) || a.l(fgPath)) {
                fgPath = null;
            }
            if (fgPath != null) {
                strQ = a.q(fgPath, packRoot);
            }
        }
        boolean zIsMulti = ImageContentType.INSTANCE.a(imageElement.getContentType()).isMulti();
        String strE = (!zIsMulti || item.getLocked()) ? null : jvm.a.e(packRoot, new TemplateImageItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, item.getWidgetId(), null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -262145, -1, 3, null));
        boolean z = item.getUserImageReplaced() || (str != null && StringsKt.contains$default((CharSequence) str, (CharSequence) "images/custom", false, 2, (Object) null)) || (strQ2 != null && StringsKt.contains$default((CharSequence) strQ2, (CharSequence) "images/custom", false, 2, (Object) null));
        Pair<TemplateStrokeParams, String> pairA = lql.a.a(item.getStroke());
        TemplateStrokeParams templateStrokeParamsComponent1 = pairA.component1();
        String strQ3 = q(pairA.component2(), packRoot);
        String widgetId = item.getWidgetId();
        if (widgetId == null || StringsKt.isBlank(widgetId)) {
            widgetId = null;
        }
        String strN = widgetId != null ? pym.a.n(packRoot, widgetId, index) : null;
        q3a q3aVar = q3a.a;
        TemplateSlotMediaType templateSlotMediaTypeC = q3aVar.c(item.getMediaType());
        boolean zE = q3aVar.e(item.getMotionEnabled());
        boolean zIsVideoLike = templateSlotMediaTypeC.isVideoLike();
        String strQ4 = q(item.getVideoFusedUri(), packRoot);
        if (strQ4 == null) {
            strQ4 = q(item.getPortraitSplitVideoPath(), packRoot);
        }
        String str2 = strQ4;
        String widgetId2 = item.getWidgetId();
        String relatedId = item.getRelatedId();
        if (strE != null) {
            strS = strE;
        }
        if (strE != null) {
            strQ = strE;
        }
        String str3 = (zIsVideoLike && strQ2 == null) ? strN : strQ2;
        String strD = q3aVar.d(item.getCovers(), packRoot);
        String str4 = z ? strQ2 : null;
        boolean dof = item.getDof();
        String strQ5 = q(item.getDofBitmapPath(), packRoot);
        boolean cutout = item.getCutout();
        float contentScale = item.getContentScale();
        float contentTranslateX = item.getContentTranslateX();
        float contentTranslateY = item.getContentTranslateY();
        int contentViewWidth = item.getContentViewWidth();
        int contentViewHeight = item.getContentViewHeight();
        String bgColor = item.getBgColor();
        ImageMatchedInfo matched = item.getMatched();
        if (matched == null || (time = matched.getTime()) == null || StringsKt.isBlank(time)) {
            time = null;
        }
        ImageMatchedInfo matched2 = item.getMatched();
        String color = matched2 != null ? matched2.getColor() : null;
        ImageMatchedInfo matched3 = item.getMatched();
        return new TemplateImageItem(strS, strQ, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, widgetId2, relatedId, null, null, str3, strD, zE, strQ2, str4, z, dof, false, zIsMulti && !item.getLocked(), null, item.getLocked(), item.getEdgeLimit(), cutout, contentScale, contentTranslateX, contentTranslateY, contentViewWidth, contentViewHeight, bgColor, new MatchedColorInfo(time, color, matched3 != null ? matched3.getPrimaryColor() : null).withPrimaryBgFallback(item.getBgColor()), null, false, strQ5, null, 0L, null, templateSlotMediaTypeC, q(item.getVideoMaskUri(), packRoot), q(item.getVideoStrokeMaskUri(), packRoot), str2, item.getVideoFusionModeName(), 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, templateStrokeParamsComponent1, strQ3, null, null, null, null, -1607204868, -807343104, 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0313  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<TemplateImageItem> i(String packRoot, File customDir) {
        List listEmptyList;
        Iterator it;
        boolean z;
        TemplateImageItem templateImageItem;
        String absolutePath;
        String absolutePath2;
        TemplateImageItem templateImageItem2;
        Object obj = null;
        if (!customDir.isDirectory()) {
            return null;
        }
        File[] fileArrListFiles = customDir.listFiles();
        boolean z2 = false;
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    arrayList.add(file);
                }
            }
            listEmptyList = CollectionsKt.sortedWith(arrayList, new a());
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listEmptyList.iterator();
        while (it2.hasNext()) {
            File file2 = (File) it2.next();
            String name = file2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.startsWith$default(name, "src_", z2, 2, obj)) {
                Intrinsics.checkNotNull(file2);
                if (StringsKt.equals(FilesKt.getExtension(file2), "png", true) || StringsKt.equals(FilesKt.getExtension(file2), "jpg", true)) {
                    String name2 = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    String strSubstringBeforeLast$default = StringsKt.substringBeforeLast$default(StringsKt.substringAfter$default(name2, "src_", (String) null, 2, (Object) null), '.', (String) null, 2, (Object) null);
                    if (new File(customDir, "video_" + strSubstringBeforeLast$default + ".mp4").isFile()) {
                        it = it2;
                        templateImageItem = null;
                        z = false;
                    } else {
                        Integer intOrNull = StringsKt.toIntOrNull(strSubstringBeforeLast$default);
                        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
                        File file3 = new File(customDir, "dof_" + strSubstringBeforeLast$default + ".png");
                        String strT = a.t(packRoot, iIntValue, "bg");
                        if (strT == null) {
                            strT = file2.getAbsolutePath();
                        }
                        String str = strT;
                        String absolutePath3 = file2.getAbsolutePath();
                        String absolutePath4 = file2.getAbsolutePath();
                        if (!file3.isFile()) {
                            file3 = null;
                        }
                        templateImageItem2 = new TemplateImageItem(str, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, strSubstringBeforeLast$default, null, null, null, absolutePath3, null, false, null, absolutePath4, true, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, file3 != null ? file3.getAbsolutePath() : null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -205783044, -4097, 3, null);
                    }
                } else {
                    String name3 = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                    if (StringsKt.startsWith$default(name3, "video_", false, 2, (Object) null)) {
                        Intrinsics.checkNotNull(file2);
                        if (StringsKt.equals(FilesKt.getExtension(file2), "mp4", true)) {
                            String name4 = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                            String strRemoveSuffix = StringsKt.removeSuffix(StringsKt.removePrefix(name4, (CharSequence) "video_"), (CharSequence) ".mp4");
                            Integer intOrNull2 = StringsKt.toIntOrNull(strRemoveSuffix);
                            int iIntValue2 = intOrNull2 != null ? intOrNull2.intValue() : 0;
                            File file4 = new File(customDir, "portrait_video_" + strRemoveSuffix + ".mp4");
                            File file5 = new File(customDir, "dof_" + strRemoveSuffix + ".png");
                            mvm mvmVar = a;
                            String strT2 = mvmVar.t(packRoot, iIntValue2, "bg");
                            String absolutePath5 = file2.getAbsolutePath();
                            String strK = mvmVar.k(customDir, strRemoveSuffix);
                            String absolutePath6 = file2.getAbsolutePath();
                            TemplateSlotMediaType templateSlotMediaType = TemplateSlotMediaType.VIDEO;
                            File file6 = file4.isFile() ? file4 : null;
                            String absolutePath7 = file6 != null ? file6.getAbsolutePath() : null;
                            boolean zIsFile = file4.isFile();
                            if (!file5.isFile()) {
                                file5 = null;
                            }
                            templateImageItem2 = new TemplateImageItem(strT2, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, strRemoveSuffix, null, null, null, absolutePath5, strK, false, null, absolutePath6, true, zIsFile, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, file5 != null ? file5.getAbsolutePath() : null, null, 0L, null, templateSlotMediaType, null, null, absolutePath7, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -482607108, -593921, 3, null);
                        }
                    }
                    String name5 = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
                    it = it2;
                    z = false;
                    if (StringsKt.startsWith$default(name5, "portrait_video_", false, 2, (Object) null)) {
                        Intrinsics.checkNotNull(file2);
                        if (StringsKt.equals(FilesKt.getExtension(file2), "mp4", true)) {
                            String name6 = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name6, "getName(...)");
                            String strRemoveSuffix2 = StringsKt.removeSuffix(StringsKt.removePrefix(name6, (CharSequence) "portrait_video_"), (CharSequence) ".mp4");
                            if (new File(customDir, "video_" + strRemoveSuffix2 + ".mp4").isFile()) {
                                templateImageItem = null;
                            } else {
                                Integer intOrNull3 = StringsKt.toIntOrNull(strRemoveSuffix2);
                                int iIntValue3 = intOrNull3 != null ? intOrNull3.intValue() : 0;
                                File file7 = new File(customDir, "video_" + strRemoveSuffix2 + ".mp4");
                                File file8 = new File(customDir, "dof_" + strRemoveSuffix2 + ".png");
                                mvm mvmVar2 = a;
                                String strT3 = mvmVar2.t(packRoot, iIntValue3, "bg");
                                File file9 = file7.isFile() ? file7 : null;
                                if (file9 == null || (absolutePath = file9.getAbsolutePath()) == null) {
                                    absolutePath = file2.getAbsolutePath();
                                }
                                String str2 = absolutePath;
                                String strK2 = mvmVar2.k(customDir, strRemoveSuffix2);
                                File file10 = file7.isFile() ? file7 : null;
                                if (file10 == null || (absolutePath2 = file10.getAbsolutePath()) == null) {
                                    absolutePath2 = file2.getAbsolutePath();
                                }
                                String str3 = absolutePath2;
                                boolean zIsFile2 = file7.isFile();
                                TemplateSlotMediaType templateSlotMediaType2 = TemplateSlotMediaType.VIDEO;
                                String absolutePath8 = file2.getAbsolutePath();
                                File file11 = file8.isFile() ? file8 : null;
                                templateImageItem = new TemplateImageItem(strT3, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, strRemoveSuffix2, null, null, null, str2, strK2, false, null, str3, zIsFile2, true, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, file11 != null ? file11.getAbsolutePath() : null, null, 0L, null, templateSlotMediaType2, null, null, absolutePath8, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -482607108, -593921, 3, null);
                            }
                        }
                    }
                }
                it = it2;
                templateImageItem = templateImageItem2;
                z = false;
            }
            if (templateImageItem != null) {
                arrayList2.add(templateImageItem);
            }
            it2 = it;
            z2 = z;
            obj = null;
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    public final List<TemplateImageItem> j(String packRoot) {
        List<TemplateImageItem> listI = i(packRoot, q1n.a.k(packRoot));
        return listI == null ? CollectionsKt.emptyList() : listI;
    }

    public final String k(File customDir, String widgetKey) {
        Object next;
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"jpg", "jpeg", "png", "webp"});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(new File(customDir, "src_" + widgetKey + "." + ((String) it.next())));
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (((File) next).isFile()) {
                break;
            }
        }
        File file = (File) next;
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    public final boolean l(String path) {
        String name = new File(path).getName();
        return Intrinsics.areEqual(name, "template_bg.png") || Intrinsics.areEqual(name, "template_fg.png");
    }

    @Nullable
    public final TemplateInstallConfig m(@Nullable String packRoot, @NotNull String configFileName, @Nullable String packageName) {
        Object objM4889constructorimpl;
        StylePicker<ColorOption> colorStyle;
        String current;
        String string;
        StylePicker<ColorOption> colorStyle2;
        String current2;
        String string2;
        Intrinsics.checkNotNullParameter(configFileName, "configFileName");
        Object obj = null;
        if (packRoot == null || StringsKt.isBlank(packRoot)) {
            o("load skip blank packRoot");
            return null;
        }
        File file = new File(packRoot, v(configFileName));
        if (!file.exists() || !file.canRead()) {
            o("load skip missing " + file.getAbsolutePath());
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            TemplateConfig templateConfigH = TemplateParser.a.h(FilesKt.readText(file, Charsets.UTF_8));
            List<TemplateImageItem> listB = b(templateConfigH, packRoot);
            TimeElement timeElementG = templateConfigH.g();
            TextElement textElementF = templateConfigH.f();
            List<TemplateTextState> listD = d(textElementF, packRoot);
            WidgetElement widgetElementH = templateConfigH.h();
            FrameElement frameElementC = templateConfigH.c();
            StickerElement stickerElementE = templateConfigH.e();
            String templateId = templateConfigH.getTemplateId();
            String name = file.getName();
            DataSource dataSource = templateConfigH.getDataSource();
            TemplateInstallConfig templateInstallConfig = new TemplateInstallConfig(templateId, name, packageName, dataSource != null ? dataSource.getCurrent() : null, u(textElementF, listD), listB.isEmpty() ? CollectionsKt.emptyList() : vum.a.j(listB, packRoot), e(timeElementG), listD, f(widgetElementH, packRoot), frameElementC != null ? frameElementC.getCurrent() : null, c(stickerElementE, packRoot), false, (textElementF == null || (colorStyle2 = textElementF.getColorStyle()) == null || (current2 = colorStyle2.getCurrent()) == null || (string2 = StringsKt.trim((CharSequence) current2).toString()) == null || string2.length() <= 0) ? null : string2, (timeElementG == null || (colorStyle = timeElementG.getColorStyle()) == null || (current = colorStyle.getCurrent()) == null || (string = StringsKt.trim((CharSequence) current).toString()) == null || string.length() <= 0) ? null : string, 2048, null);
            n("load ok path=" + file.getAbsolutePath() + " images=" + listB.size() + " stickers=" + templateInstallConfig.getStickerSnapshots().size());
            objM4889constructorimpl = Result.m4889constructorimpl(templateInstallConfig);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            obj = objM4889constructorimpl;
        } else {
            a.o("load failed path=" + file.getAbsolutePath() + " " + thM4892exceptionOrNullimpl.getMessage());
        }
        return (TemplateInstallConfig) obj;
    }

    public final void n(String message) {
        try {
            Result.Companion companion = Result.INSTANCE;
            hnp.d("TemplateOutConfigLoader", message);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void o(String message) {
        try {
            Result.Companion companion = Result.INSTANCE;
            hnp.g("TemplateOutConfigLoader", message);
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final TemplateImageItem p(TemplateImageItem persisted, TemplateImageItem fromSlot) {
        String sourceUri;
        String strG = g(persisted.getBgPath(), fromSlot.getBgPath());
        String strG2 = g(persisted.getFgPath(), fromSlot.getFgPath());
        if (persisted.isVideoType()) {
            sourceUri = persisted.getSourceUri();
        } else {
            sourceUri = persisted.getSourceUri();
            if (sourceUri == null) {
                sourceUri = fromSlot.getSourceUri();
            }
        }
        String str = sourceUri;
        String cover = persisted.getCover();
        if (cover == null) {
            cover = fromSlot.getCover();
        }
        String str2 = cover;
        boolean motionEnabled = persisted.getMotionEnabled();
        String userImagePath = persisted.getUserImagePath();
        if (userImagePath == null) {
            userImagePath = fromSlot.getUserImagePath();
        }
        String str3 = userImagePath;
        boolean z = persisted.getUserImageReplaced() || fromSlot.getUserImageReplaced();
        boolean dofEnabled = persisted.getDofEnabled();
        String strG3 = g(persisted.getDofBitmapPath(), fromSlot.getDofBitmapPath());
        TemplateStrokeParams strokeParams = persisted.getStrokeParams();
        String strG4 = g(persisted.getBorderDofBitmapPath(), fromSlot.getBorderDofBitmapPath());
        boolean cutoutEnabled = persisted.getCutoutEnabled();
        float contentScale = persisted.getContentScale();
        float contentTranslateX = persisted.getContentTranslateX();
        float contentTranslateY = persisted.getContentTranslateY();
        Integer numValueOf = Integer.valueOf(persisted.getContentViewWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : fromSlot.getContentViewWidth();
        Integer numValueOf2 = Integer.valueOf(persisted.getContentViewHeight());
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        int iIntValue2 = num != null ? num.intValue() : fromSlot.getContentViewHeight();
        String bgColor = persisted.getBgColor();
        if (bgColor == null) {
            bgColor = fromSlot.getBgColor();
        }
        String str4 = bgColor;
        MatchedColorInfo matched = persisted.getMatched();
        if (matched == null) {
            matched = fromSlot.getMatchedColors();
        }
        MatchedColorInfo matchedColorInfo = matched;
        String widgetId = persisted.getWidgetId();
        if (widgetId == null) {
            widgetId = fromSlot.getWidgetId();
        }
        String str5 = widgetId;
        TemplateSlotMediaType mediaType = persisted.getMediaType();
        String videoMaskUri = persisted.getVideoMaskUri();
        if (videoMaskUri == null) {
            videoMaskUri = fromSlot.getVideoMaskUri();
        }
        String str6 = videoMaskUri;
        String videoStrokeMaskUri = persisted.getVideoStrokeMaskUri();
        if (videoStrokeMaskUri == null) {
            videoStrokeMaskUri = fromSlot.getVideoStrokeMaskUri();
        }
        String str7 = videoStrokeMaskUri;
        String videoFusedUri = persisted.getVideoFusedUri();
        if (videoFusedUri == null) {
            videoFusedUri = fromSlot.getVideoFusedUri();
        }
        String str8 = videoFusedUri;
        String videoFusionModeName = persisted.getVideoFusionModeName();
        if (videoFusionModeName == null) {
            videoFusionModeName = fromSlot.getVideoFusionModeName();
        }
        return TemplateImageItem.copy$default(fromSlot, strG, strG2, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, str5, null, null, null, str, str2, motionEnabled, null, str3, z, dofEnabled, false, false, null, false, false, cutoutEnabled, contentScale, contentTranslateX, contentTranslateY, iIntValue, iIntValue2, str4, matchedColorInfo, null, false, strG3, null, 0L, null, mediaType, str6, str7, str8, videoFusionModeName, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, strokeParams, strG4, null, null, null, null, -499384324, -807343101, 3, null);
    }

    public final String q(String relativeOrAbsolute, String packRoot) {
        String strO = pym.a.o(relativeOrAbsolute, packRoot);
        if (strO != null) {
            return strO;
        }
        if (relativeOrAbsolute == null || StringsKt.isBlank(relativeOrAbsolute)) {
            return null;
        }
        String name = new File(relativeOrAbsolute).getName();
        Intrinsics.checkNotNull(name);
        if (StringsKt.isBlank(name)) {
            return null;
        }
        File file = new File(q1n.a.k(packRoot), name);
        if (!file.exists()) {
            file = null;
        }
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    public final String r(TimeElement timeElement) {
        String string;
        Object next;
        String current = timeElement.getColorStyle().getCurrent();
        if (current != null && (string = StringsKt.trim((CharSequence) current).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null && !StringsKt.equals(string, "AUTO", true) && !StringsKt.equals(string, "REVERSED", true)) {
                if (StringsKt.startsWith$default(string, "#", false, 2, (Object) null)) {
                    return string;
                }
                Iterator<T> it = timeElement.getColorStyle().getOptions().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(((ColorOption) next).getId(), string)) {
                        break;
                    }
                }
                ColorOption colorOption = (ColorOption) next;
                if (colorOption != null) {
                    return colorOption.getValue();
                }
            }
        }
        return null;
    }

    public final String s(String relativeOrAbsolute, String packRoot, int index, String prefix) {
        String strQ;
        return (relativeOrAbsolute == null || StringsKt.isBlank(relativeOrAbsolute) || l(relativeOrAbsolute) || (strQ = q(relativeOrAbsolute, packRoot)) == null) ? t(packRoot, index, prefix) : strQ;
    }

    public final String t(String packRoot, int index, String prefix) {
        File fileI = q1n.a.i(packRoot, index, prefix);
        if (!fileI.exists()) {
            fileI = null;
        }
        if (fileI != null) {
            return fileI.getAbsolutePath();
        }
        return null;
    }

    public final String u(TextElement textElement, List<TemplateTextState> textSlots) {
        Object next;
        String id;
        String slotId;
        Iterator<T> it = textSlots.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!StringsKt.isBlank(((TemplateTextState) next).getSlotId())) {
                break;
            }
        }
        TemplateTextState templateTextState = (TemplateTextState) next;
        if (templateTextState != null && (slotId = templateTextState.getSlotId()) != null) {
            return slotId;
        }
        if (textElement != null && (id = textElement.getId()) != null) {
            if (StringsKt.isBlank(id)) {
                id = null;
            }
            if (id != null) {
                return id + "_0";
            }
        }
        return null;
    }

    public final String v(String configFileName) {
        String string = StringsKt.trim((CharSequence) configFileName).toString();
        if (StringsKt.isBlank(string)) {
            return "template.json";
        }
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(string, '/', (String) null, 2, (Object) null);
        String str = StringsKt.endsWith$default(strSubstringAfterLast$default, ".json", false, 2, (Object) null) ? strSubstringAfterLast$default : null;
        return str == null ? "template.json" : str;
    }

    public final TemplateStickerSnapshotState w(StickerContentItem stickerContentItem, String str, int i) {
        String strD = w1n.a.d(stickerContentItem.getId(), stickerContentItem.getPath(), str, i);
        if (strD != null && new File(strD).exists()) {
            return new TemplateStickerSnapshotState(stickerContentItem.getId(), strD, stickerContentItem.getScale(), stickerContentItem.getRotation(), stickerContentItem.getCenterX(), stickerContentItem.getCenterY());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateTextState x(TextContentItem textContentItem, String str, int i, String str2, String str3, Float f, boolean z) {
        Float fValueOf;
        Float fValueOf2;
        String str4 = str + "_" + i;
        String slotName = textContentItem.getSlotName();
        String relatedId = textContentItem.getRelatedId();
        int maxLength = textContentItem.getMaxLength();
        String dataSourceId = textContentItem.getDataSourceId();
        String text = textContentItem.getText();
        String textColor = textContentItem.getTextColor();
        StylePicker<FontOption> fontStyle = textContentItem.getFontStyle();
        Float fValueOf3 = null;
        String current = fontStyle != null ? fontStyle.getCurrent() : null;
        Integer fontWeight = textContentItem.getFontWeight();
        float fontSize = textContentItem.getFontSize();
        String strC = d2n.a.c(textContentItem.getAlign());
        boolean changed = textContentItem.getChanged();
        Float fValueOf4 = textContentItem.getRect() != null ? Float.valueOf(r9.getX() + (r9.getW() / 2.0f)) : null;
        Float fValueOf5 = textContentItem.getRect() != null ? Float.valueOf(r9.getY() + (r9.getH() / 2.0f)) : null;
        Float fValueOf6 = textContentItem.getRect() != null ? Float.valueOf(r9.getW()) : null;
        Float fValueOf7 = textContentItem.getRect() != null ? Float.valueOf(r9.getH()) : null;
        Integer maxFontSize = textContentItem.getMaxFontSize();
        if (maxFontSize == null) {
            fValueOf = null;
        } else {
            if (maxFontSize.intValue() <= 0) {
                maxFontSize = null;
            }
            if (maxFontSize != null) {
                fValueOf = Float.valueOf(maxFontSize.intValue());
            }
        }
        Integer minFontSize = textContentItem.getMinFontSize();
        if (minFontSize == null) {
            fValueOf2 = null;
        } else {
            if (minFontSize.intValue() <= 0) {
                minFontSize = null;
            }
            if (minFontSize != null) {
                fValueOf2 = Float.valueOf(minFontSize.intValue());
            }
        }
        Integer maxWidth = textContentItem.getMaxWidth();
        if (maxWidth != null) {
            if (maxWidth.intValue() <= 0) {
                maxWidth = null;
            }
            if (maxWidth != null) {
                fValueOf3 = Float.valueOf(maxWidth.intValue());
            }
        }
        return new TemplateTextState(str4, slotName, relatedId, maxLength, dataSourceId, text, textColor, null, current, fontWeight, Float.valueOf(fontSize), fValueOf4, fValueOf5, fValueOf6, fValueOf7, changed, fValueOf, fValueOf2, fValueOf3, str2, str3, f, strC, textContentItem.getSupportColor(), z, 128, null);
    }

    public final TemplateWidgetSlotState y(WidgetContentItem widgetContentItem, String str) {
        String preview;
        WidgetOptionGroupItem widgetOptionGroupItem = (WidgetOptionGroupItem) CollectionsKt.firstOrNull((List) widgetContentItem.getOptions());
        String strQ = (widgetOptionGroupItem == null || (preview = widgetOptionGroupItem.getPreview()) == null) ? null : a.q(preview, str);
        String slotId = widgetContentItem.getSlotId();
        String nameId = widgetContentItem.getNameId();
        String widgetId = widgetContentItem.getWidgetId();
        int currentProviderId = widgetContentItem.getCurrentProviderId();
        TemplateRect position = widgetContentItem.getPosition();
        int x = position != null ? position.getX() : 0;
        TemplateRect position2 = widgetContentItem.getPosition();
        int y = position2 != null ? position2.getY() : 0;
        TemplateRect position3 = widgetContentItem.getPosition();
        int w = position3 != null ? position3.getW() : 0;
        TemplateRect position4 = widgetContentItem.getPosition();
        return new TemplateWidgetSlotState(slotId, nameId, widgetId, currentProviderId, null, null, null, null, null, strQ, x, y, w, position4 != null ? position4.getH() : 0, widgetContentItem.getCurrentProviderId() > 0, 496, null);
    }
}
