package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSource;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.FrameElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.ImageElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.StickerElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TextElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TimeElement;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.WidgetElement;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ@\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010)\u001a\u0004\b*\u0010!R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b,\u0010!R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010-\u001a\u0004\b.\u0010/R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/rom;", "", "", "templateId", "version", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSource;", "dataSource", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/a;", "elements", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSource;Ljava/util/List;)V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageElement;", "d", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/ImageElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TimeElement;", "g", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TimeElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextElement;", "f", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TextElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameElement;", "c", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/FrameElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StickerElement;", "e", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/StickerElement;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetElement;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/WidgetElement;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSource;Ljava/util/List;)Lcom/oplus/aiunit/vision/rom;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "k", "b", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSource;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSource;", "Ljava/util/List;", "j", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateConfig.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,592:1\n295#2,2:593\n295#2,2:595\n295#2,2:597\n295#2,2:599\n295#2,2:601\n295#2,2:603\n295#2,2:605\n*S KotlinDebug\n*F\n+ 1 TemplateConfig.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateConfig\n*L\n26#1:593,2\n27#1:595,2\n28#1:597,2\n29#1:599,2\n31#1:601,2\n33#1:603,2\n35#1:605,2\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.rom, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName("templateId")
    @NotNull
    private final String templateId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName("version")
    @NotNull
    private final String version;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @SerializedName("dataSource")
    @Nullable
    private final DataSource dataSource;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @SerializedName("elements")
    @NotNull
    private final List<com.heytap.health.watchface.business.creation.category.template.engine.parser.a> elements;

    public TemplateConfig() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateConfig b(TemplateConfig templateConfig, String str, String str2, DataSource dataSource, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = templateConfig.templateId;
        }
        if ((i & 2) != 0) {
            str2 = templateConfig.version;
        }
        if ((i & 4) != 0) {
            dataSource = templateConfig.dataSource;
        }
        if ((i & 8) != 0) {
            list = templateConfig.elements;
        }
        return templateConfig.a(str, str2, dataSource, list);
    }

    @NotNull
    public final TemplateConfig a(@NotNull String templateId, @NotNull String version, @Nullable DataSource dataSource, @NotNull List<? extends com.heytap.health.watchface.business.creation.category.template.engine.parser.a> elements) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(elements, "elements");
        return new TemplateConfig(templateId, version, dataSource, elements);
    }

    @Nullable
    public final FrameElement c() {
        Object next;
        Iterator<T> it = this.elements.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((com.heytap.health.watchface.business.creation.category.template.engine.parser.a) next) instanceof FrameElement) {
                break;
            }
        }
        if (next instanceof FrameElement) {
            return (FrameElement) next;
        }
        return null;
    }

    @Nullable
    public final ImageElement d() {
        Object next;
        Iterator<T> it = this.elements.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((com.heytap.health.watchface.business.creation.category.template.engine.parser.a) next) instanceof ImageElement) {
                break;
            }
        }
        if (next instanceof ImageElement) {
            return (ImageElement) next;
        }
        return null;
    }

    @Nullable
    public final StickerElement e() {
        Object next;
        Iterator<T> it = this.elements.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((com.heytap.health.watchface.business.creation.category.template.engine.parser.a) next) instanceof StickerElement) {
                break;
            }
        }
        if (next instanceof StickerElement) {
            return (StickerElement) next;
        }
        return null;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateConfig)) {
            return false;
        }
        TemplateConfig templateConfig = (TemplateConfig) other;
        return Intrinsics.areEqual(this.templateId, templateConfig.templateId) && Intrinsics.areEqual(this.version, templateConfig.version) && Intrinsics.areEqual(this.dataSource, templateConfig.dataSource) && Intrinsics.areEqual(this.elements, templateConfig.elements);
    }

    @Nullable
    public final TextElement f() {
        Object next;
        Iterator<T> it = this.elements.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((com.heytap.health.watchface.business.creation.category.template.engine.parser.a) next) instanceof TextElement) {
                break;
            }
        }
        if (next instanceof TextElement) {
            return (TextElement) next;
        }
        return null;
    }

    @Nullable
    public final TimeElement g() {
        Object next;
        Iterator<T> it = this.elements.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((com.heytap.health.watchface.business.creation.category.template.engine.parser.a) next) instanceof TimeElement) {
                break;
            }
        }
        if (next instanceof TimeElement) {
            return (TimeElement) next;
        }
        return null;
    }

    @Nullable
    public final WidgetElement h() {
        Object next;
        Iterator<T> it = this.elements.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((com.heytap.health.watchface.business.creation.category.template.engine.parser.a) next) instanceof WidgetElement) {
                break;
            }
        }
        if (next instanceof WidgetElement) {
            return (WidgetElement) next;
        }
        return null;
    }

    public int hashCode() {
        int iHashCode = ((this.templateId.hashCode() * 31) + this.version.hashCode()) * 31;
        DataSource dataSource = this.dataSource;
        return ((iHashCode + (dataSource == null ? 0 : dataSource.hashCode())) * 31) + this.elements.hashCode();
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final DataSource getDataSource() {
        return this.dataSource;
    }

    @NotNull
    public final List<com.heytap.health.watchface.business.creation.category.template.engine.parser.a> j() {
        return this.elements;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public String toString() {
        return "TemplateConfig(templateId=" + this.templateId + ", version=" + this.version + ", dataSource=" + this.dataSource + ", elements=" + this.elements + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TemplateConfig(@NotNull String templateId, @NotNull String version, @Nullable DataSource dataSource, @NotNull List<? extends com.heytap.health.watchface.business.creation.category.template.engine.parser.a> elements) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.templateId = templateId;
        this.version = version;
        this.dataSource = dataSource;
        this.elements = elements;
    }

    public /* synthetic */ TemplateConfig(String str, String str2, DataSource dataSource, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : dataSource, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }
}
