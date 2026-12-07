package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceCategory;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceOption;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/qva;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/qva$a;", "input", "", "Lcom/oplus/aiunit/vision/x4n;", "c", "(Lcom/oplus/aiunit/vision/qva$a;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/x2n;", "state", "", "stateIndex", "d", "(Lcom/oplus/aiunit/vision/x2n;I)Ljava/util/List;", "", "g", "(Lcom/oplus/aiunit/vision/qva$a;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkageWidgetPreviewResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkageWidgetPreviewResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/linkage/LinkageWidgetPreviewResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n774#2:92\n865#2,2:93\n1563#2:95\n1634#2,3:96\n774#2:99\n865#2,2:100\n1563#2:102\n1634#2,3:103\n1563#2:106\n1634#2,3:107\n1#3:110\n*S KotlinDebug\n*F\n+ 1 LinkageWidgetPreviewResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/linkage/LinkageWidgetPreviewResolver\n*L\n36#1:92\n36#1:93,2\n39#1:95\n39#1:96,3\n41#1:99\n41#1:100,2\n46#1:102\n46#1:103,3\n48#1:106\n48#1:107,3\n*E\n"})
/* loaded from: classes2.dex */
public final class qva {

    @NotNull
    public static final qva a = new qva();

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012#\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r\u0012#\b\u0002\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00130\r¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u001aR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b%\u0010*R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b+\u0010*R4\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b(\u0010-R2\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00130\r8\u0006¢\u0006\f\n\u0004\b \u0010,\u001a\u0004\b\"\u0010-¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/qva$a;", "", "", "isImageLinkage", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceCategory;", "category", "", "stateIndex", "", "Lcom/oplus/aiunit/vision/tpp;", "paletteSlots", "Lcom/oplus/aiunit/vision/x4n;", "widgetSlots", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "relative", "resolvePreviewAbsolutePath", "", "onPreviewUnresolved", "<init>", "(ZLcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceCategory;ILjava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "g", "()Z", "b", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceCategory;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/DataSourceCategory;", "c", "I", "e", "d", "Ljava/util/List;", "()Ljava/util/List;", "f", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.qva$a, reason: from toString */
    public static final /* data */ class Input {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isImageLinkage;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final DataSourceCategory category;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int stateIndex;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<WidgetSlot> paletteSlots;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<TemplateWidgetSlotState> widgetSlots;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<String, String> resolvePreviewAbsolutePath;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<String, Unit> onPreviewUnresolved;

        /* JADX WARN: Multi-variable type inference failed */
        public Input(boolean z, @Nullable DataSourceCategory dataSourceCategory, int i, @NotNull List<WidgetSlot> paletteSlots, @NotNull List<TemplateWidgetSlotState> widgetSlots, @NotNull Function1<? super String, String> resolvePreviewAbsolutePath, @NotNull Function1<? super String, Unit> onPreviewUnresolved) {
            Intrinsics.checkNotNullParameter(paletteSlots, "paletteSlots");
            Intrinsics.checkNotNullParameter(widgetSlots, "widgetSlots");
            Intrinsics.checkNotNullParameter(resolvePreviewAbsolutePath, "resolvePreviewAbsolutePath");
            Intrinsics.checkNotNullParameter(onPreviewUnresolved, "onPreviewUnresolved");
            this.isImageLinkage = z;
            this.category = dataSourceCategory;
            this.stateIndex = i;
            this.paletteSlots = paletteSlots;
            this.widgetSlots = widgetSlots;
            this.resolvePreviewAbsolutePath = resolvePreviewAbsolutePath;
            this.onPreviewUnresolved = onPreviewUnresolved;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final DataSourceCategory getCategory() {
            return this.category;
        }

        @NotNull
        public final Function1<String, Unit> b() {
            return this.onPreviewUnresolved;
        }

        @NotNull
        public final List<WidgetSlot> c() {
            return this.paletteSlots;
        }

        @NotNull
        public final Function1<String, String> d() {
            return this.resolvePreviewAbsolutePath;
        }

        /* renamed from: e, reason: from getter */
        public final int getStateIndex() {
            return this.stateIndex;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return this.isImageLinkage == input.isImageLinkage && Intrinsics.areEqual(this.category, input.category) && this.stateIndex == input.stateIndex && Intrinsics.areEqual(this.paletteSlots, input.paletteSlots) && Intrinsics.areEqual(this.widgetSlots, input.widgetSlots) && Intrinsics.areEqual(this.resolvePreviewAbsolutePath, input.resolvePreviewAbsolutePath) && Intrinsics.areEqual(this.onPreviewUnresolved, input.onPreviewUnresolved);
        }

        @NotNull
        public final List<TemplateWidgetSlotState> f() {
            return this.widgetSlots;
        }

        /* renamed from: g, reason: from getter */
        public final boolean getIsImageLinkage() {
            return this.isImageLinkage;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.isImageLinkage) * 31;
            DataSourceCategory dataSourceCategory = this.category;
            return ((((((((((iHashCode + (dataSourceCategory == null ? 0 : dataSourceCategory.hashCode())) * 31) + Integer.hashCode(this.stateIndex)) * 31) + this.paletteSlots.hashCode()) * 31) + this.widgetSlots.hashCode()) * 31) + this.resolvePreviewAbsolutePath.hashCode()) * 31) + this.onPreviewUnresolved.hashCode();
        }

        @NotNull
        public String toString() {
            return "Input(isImageLinkage=" + this.isImageLinkage + ", category=" + this.category + ", stateIndex=" + this.stateIndex + ", paletteSlots=" + this.paletteSlots + ", widgetSlots=" + this.widgetSlots + ", resolvePreviewAbsolutePath=" + this.resolvePreviewAbsolutePath + ", onPreviewUnresolved=" + this.onPreviewUnresolved + ")";
        }
    }

    public static final String e(qnm qnmVar, String rel) {
        Intrinsics.checkNotNullParameter(rel, "rel");
        File fileC = qnmVar.getAssetLoader().c(rel);
        if (fileC != null) {
            return fileC.getAbsolutePath();
        }
        return null;
    }

    public static final Unit f(int i, String rel) {
        Intrinsics.checkNotNullParameter(rel, "rel");
        hnp.g("LinkageWidgetPreview", "widgetPreview unresolved state=" + i + " rel=" + rel);
        return Unit.INSTANCE;
    }

    @NotNull
    public final List<TemplateWidgetSlotState> c(@NotNull Input input) {
        String strG;
        Set set;
        Set set2;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(input, "input");
        if (!input.getIsImageLinkage()) {
            return input.f();
        }
        List<WidgetSlot> listC = input.c();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listC) {
            if (((WidgetSlot) obj).getIsLinkage()) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty() && (strG = g(input)) != null) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((WidgetSlot) it.next()).getSlotId());
            }
            Set set3 = CollectionsKt.toSet(arrayList3);
            List<TemplateWidgetSlotState> listF = input.f();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : listF) {
                TemplateWidgetSlotState templateWidgetSlotState = (TemplateWidgetSlotState) obj2;
                if (set3.contains(templateWidgetSlotState.getSlotId()) && templateWidgetSlotState.getEnabled() && !spp.a.b(templateWidgetSlotState.getProviderId())) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                arrayList5.add(Integer.valueOf(((TemplateWidgetSlotState) it2.next()).getProviderId()));
            }
            Set set4 = CollectionsKt.toSet(arrayList5);
            List<TemplateWidgetSlotState> listF2 = input.f();
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listF2, 10));
            for (TemplateWidgetSlotState templateWidgetSlotStateA : listF2) {
                if (set3.contains(templateWidgetSlotStateA.getSlotId()) || (!spp.a.b(templateWidgetSlotStateA.getProviderId()) && set4.contains(Integer.valueOf(templateWidgetSlotStateA.getProviderId())))) {
                    set = set4;
                    set2 = set3;
                    arrayList = arrayList6;
                    templateWidgetSlotStateA = templateWidgetSlotStateA.a((15367 & 1) != 0 ? templateWidgetSlotStateA.slotId : null, (15367 & 2) != 0 ? templateWidgetSlotStateA.nameId : null, (15367 & 4) != 0 ? templateWidgetSlotStateA.widgetId : null, (15367 & 8) != 0 ? templateWidgetSlotStateA.providerId : 0, (15367 & 16) != 0 ? templateWidgetSlotStateA.providerNameId : null, (15367 & 32) != 0 ? templateWidgetSlotStateA.font : null, (15367 & 64) != 0 ? templateWidgetSlotStateA.color : null, (15367 & 128) != 0 ? templateWidgetSlotStateA.align : null, (15367 & 256) != 0 ? templateWidgetSlotStateA.textSize : null, (15367 & 512) != 0 ? templateWidgetSlotStateA.previewPath : strG, (15367 & 1024) != 0 ? templateWidgetSlotStateA.positionX : 0, (15367 & 2048) != 0 ? templateWidgetSlotStateA.positionY : 0, (15367 & 4096) != 0 ? templateWidgetSlotStateA.width : 0, (15367 & 8192) != 0 ? templateWidgetSlotStateA.height : 0, (15367 & 16384) != 0 ? templateWidgetSlotStateA.enabled : false);
                } else {
                    set2 = set3;
                    set = set4;
                    arrayList = arrayList6;
                }
                arrayList.add(templateWidgetSlotStateA);
                arrayList6 = arrayList;
                set4 = set;
                set3 = set2;
            }
            return arrayList6;
        }
        return input.f();
    }

    @NotNull
    public final List<TemplateWidgetSlotState> d(@NotNull TemplateUiState state, final int stateIndex) {
        List<WidgetSlot> listD;
        Intrinsics.checkNotNullParameter(state, "state");
        final qnm template = state.getTemplate();
        if (template == null) {
            return state.getWidget().b();
        }
        nva nvaVar = nva.a;
        if (!nvaVar.e(template)) {
            return state.getWidget().b();
        }
        rpp widgetPalette = template.getWidgetPalette();
        return (widgetPalette == null || (listD = widgetPalette.d()) == null) ? state.getWidget().b() : c(new Input(true, nvaVar.g(template, state.getDataSourceCategoryId()), stateIndex, listD, state.getWidget().b(), new Function1() { // from class: com.oplus.aiunit.vision.ova
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qva.e(template, (String) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.pva
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qva.f(stateIndex, (String) obj);
            }
        }));
    }

    public final String g(Input input) {
        List<DataSourceOption> options;
        DataSourceOption dataSourceOption;
        DataSourceCategory category = input.getCategory();
        String strInvoke = null;
        if (category != null && (options = category.getOptions()) != null && (dataSourceOption = (DataSourceOption) CollectionsKt.getOrNull(options, input.getStateIndex())) != null) {
            String widgetPreview = dataSourceOption.getWidgetPreview();
            if (StringsKt.isBlank(widgetPreview)) {
                widgetPreview = null;
            }
            if (widgetPreview == null) {
                return null;
            }
            strInvoke = input.d().invoke(widgetPreview);
            if (strInvoke == null) {
                input.b().invoke(widgetPreview);
            }
        }
        return strInvoke;
    }
}
