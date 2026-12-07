package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSource;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceCategory;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FrameElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.StickerElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TextElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TimeElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.WidgetElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u00100\u001a\u0004\u0018\u00010,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u0019\u00106\u001a\u0004\u0018\u0001018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0019\u0010;\u001a\u0004\u0018\u0001078\u0006¢\u0006\f\n\u0004\b#\u00108\u001a\u0004\b9\u0010:R\u0019\u0010?\u001a\u0004\u0018\u00010<8\u0006¢\u0006\f\n\u0004\b\u001c\u0010=\u001a\u0004\b'\u0010>R\u0019\u0010E\u001a\u0004\u0018\u00010@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010J\u001a\u0004\u0018\u00010F8\u0006¢\u0006\f\n\u0004\b9\u0010G\u001a\u0004\bH\u0010IR\u0011\u0010K\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bA\u0010\u001dR\u0011\u0010M\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bL\u0010\u001dR\u0011\u0010O\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b2\u0010N¨\u0006P"}, d2 = {"Lcom/oplus/aiunit/vision/qnm;", "", "Lcom/oplus/aiunit/vision/rom;", DBTableConstants.BreathRateTable.CONFIG, "", "rootDir", "Lcom/oplus/aiunit/vision/com;", "assetLoader", "Lcom/oplus/aiunit/vision/xzm;", "resourceResolver", "<init>", "(Lcom/oplus/aiunit/vision/rom;Ljava/lang/String;Lcom/oplus/aiunit/vision/com;Lcom/oplus/aiunit/vision/xzm;)V", "", "Lcom/oplus/aiunit/vision/qym;", TtmlNode.TAG_P, "()Ljava/util/List;", "elementId", "o", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/qym;", "titleId", "Lkotlin/Function0;", "defaultTitle", "q", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/rom;", "b", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/lang/String;", "c", "Lcom/oplus/aiunit/vision/com;", "d", "()Lcom/oplus/aiunit/vision/com;", "Lcom/oplus/aiunit/vision/xzm;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/xzm;", "Lcom/oplus/aiunit/vision/w53;", "Lcom/oplus/aiunit/vision/c25;", "e", "Lcom/oplus/aiunit/vision/w53;", "getDataSources", "()Lcom/oplus/aiunit/vision/w53;", "dataSources", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;", "f", "Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/palette/a;", "imagePalette", "Lcom/oplus/aiunit/vision/hen;", "g", "Lcom/oplus/aiunit/vision/hen;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/oplus/aiunit/vision/hen;", "timePalette", "Lcom/oplus/aiunit/vision/n7n;", "Lcom/oplus/aiunit/vision/n7n;", "k", "()Lcom/oplus/aiunit/vision/n7n;", "textPalette", "Lcom/oplus/aiunit/vision/l78;", "Lcom/oplus/aiunit/vision/l78;", "()Lcom/oplus/aiunit/vision/l78;", "framePalette", "Lcom/oplus/aiunit/vision/bfl;", "j", "Lcom/oplus/aiunit/vision/bfl;", "getStickerPalette", "()Lcom/oplus/aiunit/vision/bfl;", "stickerPalette", "Lcom/oplus/aiunit/vision/rpp;", "Lcom/oplus/aiunit/vision/rpp;", "n", "()Lcom/oplus/aiunit/vision/rpp;", "widgetPalette", "templateId", CmcdData.OBJECT_TYPE_MANIFEST, "version", "()Lcom/oplus/aiunit/vision/rom;", "internalConfig", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Template.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/Template\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n295#2,2:102\n1563#2:104\n1634#2,3:105\n295#2,2:109\n1#3:108\n*S KotlinDebug\n*F\n+ 1 Template.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/Template\n*L\n43#1:102,2\n48#1:104\n48#1:105,3\n86#1:109,2\n*E\n"})
/* loaded from: classes2.dex */
public final class qnm {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TemplateConfig config;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String rootDir;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final com assetLoader;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final xzm resourceResolver;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final w53<DataSourceChoice> dataSources;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public final hen timePalette;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public final n7n textPalette;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public final l78 framePalette;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final bfl stickerPalette;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public final rpp widgetPalette;

    public qnm(@NotNull TemplateConfig config, @NotNull String rootDir, @NotNull com assetLoader, @NotNull xzm resourceResolver) {
        Object next;
        w53<DataSourceChoice> w53Var;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        Intrinsics.checkNotNullParameter(assetLoader, "assetLoader");
        Intrinsics.checkNotNullParameter(resourceResolver, "resourceResolver");
        this.config = config;
        this.rootDir = rootDir;
        this.assetLoader = assetLoader;
        this.resourceResolver = resourceResolver;
        DataSource dataSource = config.getDataSource();
        if (dataSource == null) {
            w53Var = w53.INSTANCE.a();
        } else {
            Iterator<T> it = dataSource.getOptions().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((DataSourceCategory) next).getCategoryId(), dataSource.getCurrent())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            DataSourceCategory dataSourceCategory = (DataSourceCategory) next;
            dataSourceCategory = dataSourceCategory == null ? (DataSourceCategory) CollectionsKt.firstOrNull((List) dataSource.getOptions()) : dataSourceCategory;
            if (dataSourceCategory == null) {
                w53Var = w53.INSTANCE.a();
            } else {
                List<DataSourceOption> options = dataSourceCategory.getOptions();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(options, 10));
                for (DataSourceOption dataSourceOption : options) {
                    arrayList.add(new DataSourceChoice(dataSourceOption.getId(), dataSourceOption.getNameId()));
                }
                DataSourceOption dataSourceOption2 = (DataSourceOption) CollectionsKt.firstOrNull((List) dataSourceCategory.getOptions());
                w53Var = new w53<>(arrayList, dataSourceOption2 != null ? dataSourceOption2.getId() : null);
            }
        }
        this.dataSources = w53Var;
        ImageElement imageElementD = this.config.d();
        this.imagePalette = imageElementD != null ? new com.heytap.health.watchface.business.creation.category.template.engine.palette.a(imageElementD, w53Var, this.assetLoader) : null;
        TimeElement timeElementG = this.config.g();
        this.timePalette = timeElementG != null ? new hen(timeElementG, new Function0() { // from class: com.oplus.aiunit.vision.nnm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return qnm.t(this.i);
            }
        }) : null;
        TextElement textElementF = this.config.f();
        this.textPalette = textElementF != null ? new n7n(textElementF, w53Var, new Function0() { // from class: com.oplus.aiunit.vision.onm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return qnm.r(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.pnm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return qnm.s(this.i);
            }
        }) : null;
        FrameElement frameElementC = this.config.c();
        this.framePalette = frameElementC != null ? new l78(frameElementC) : null;
        StickerElement stickerElementE = this.config.e();
        this.stickerPalette = stickerElementE != null ? new bfl(stickerElementE) : null;
        WidgetElement widgetElementH = this.config.h();
        this.widgetPalette = widgetElementH != null ? new rpp(widgetElementH) : null;
    }

    public static final com r(qnm qnmVar) {
        return qnmVar.assetLoader;
    }

    public static final xzm s(qnm qnmVar) {
        return qnmVar.resourceResolver;
    }

    public static final com t(qnm qnmVar) {
        return qnmVar.assetLoader;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final com getAssetLoader() {
        return this.assetLoader;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final l78 getFramePalette() {
        return this.framePalette;
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final com.heytap.health.watchface.business.creation.category.template.engine.palette.a getImagePalette() {
        return this.imagePalette;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final TemplateConfig getConfig() {
        return this.config;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final xzm getResourceResolver() {
        return this.resourceResolver;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRootDir() {
        return this.rootDir;
    }

    @NotNull
    public final String j() {
        return this.config.getTemplateId();
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final n7n getTextPalette() {
        return this.textPalette;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final hen getTimePalette() {
        return this.timePalette;
    }

    @NotNull
    public final String m() {
        return this.config.getVersion();
    }

    @Nullable
    /* renamed from: n, reason: from getter */
    public final rpp getWidgetPalette() {
        return this.widgetPalette;
    }

    @Nullable
    public final qym o(@NotNull String elementId) {
        Object next;
        Intrinsics.checkNotNullParameter(elementId, "elementId");
        Iterator<T> it = p().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((qym) next).getId(), elementId)) {
                break;
            }
        }
        return (qym) next;
    }

    @NotNull
    public final List<qym> p() {
        return CollectionsKt.listOfNotNull((Object[]) new qym[]{this.imagePalette, this.timePalette, this.textPalette, this.framePalette, this.stickerPalette, this.widgetPalette});
    }

    @NotNull
    public final String q(@NotNull String titleId, @NotNull Function0<String> defaultTitle) {
        String strA;
        Intrinsics.checkNotNullParameter(titleId, "titleId");
        Intrinsics.checkNotNullParameter(defaultTitle, "defaultTitle");
        return (StringsKt.isBlank(titleId) || (strA = this.resourceResolver.a(titleId)) == null) ? defaultTitle.invoke() : strA;
    }
}
