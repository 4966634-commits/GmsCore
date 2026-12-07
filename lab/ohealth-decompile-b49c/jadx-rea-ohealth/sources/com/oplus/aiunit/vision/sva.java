package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSource;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceCategory;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013JD\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152#\u0010\u001c\u001a\u001f\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/sva;", "", "<init>", "()V", "", "isImageLinkage", "", "Lcom/oplus/aiunit/vision/tpp;", "paletteSlots", "f", "(ZLjava/util/List;)Z", "Lcom/oplus/aiunit/vision/sva$a;", "input", "Lcom/oplus/aiunit/vision/x4n;", "b", "(Lcom/oplus/aiunit/vision/sva$a;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/x2n;", "state", "d", "(Lcom/oplus/aiunit/vision/x2n;)Lcom/oplus/aiunit/vision/x2n;", "slot", "Lcom/oplus/aiunit/vision/opp;", "option", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "relative", "resolvePreviewAbsolutePath", "c", "(Lcom/oplus/aiunit/vision/x4n;Lcom/oplus/aiunit/vision/opp;Lkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/x4n;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkageWidgetSync.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkageWidgetSync.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/linkage/LinkageWidgetSync\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1761#2,3:107\n774#2:110\n865#2,2:111\n1563#2:113\n1634#2,3:114\n1563#2:118\n1634#2,2:119\n295#2,2:121\n295#2,2:123\n1636#2:125\n295#2,2:126\n1#3:117\n*S KotlinDebug\n*F\n+ 1 LinkageWidgetSync.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/linkage/LinkageWidgetSync\n*L\n30#1:107,3\n34#1:110\n34#1:111,2\n34#1:113\n34#1:114,3\n37#1:118\n37#1:119,2\n39#1:121,2\n46#1:123,2\n37#1:125\n68#1:126,2\n*E\n"})
/* loaded from: classes2.dex */
public final class sva {

    @NotNull
    public static final sva a = new sva();

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001Bd\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012#\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00060\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001f\u0010\u0015R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010&R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b'\u0010&R4\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00060\r8\u0006¢\u0006\f\n\u0004\b\u001d\u0010(\u001a\u0004\b$\u0010)¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/sva$a;", "", "", "isImageLinkage", "", "categoryProviderId", "", "focusBgColorHex", "", "Lcom/oplus/aiunit/vision/tpp;", "paletteSlots", "Lcom/oplus/aiunit/vision/x4n;", "widgetSlots", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "relative", "resolvePreviewAbsolutePath", "<init>", "(ZLjava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "f", "()Z", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "c", "Ljava/lang/String;", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.sva$a, reason: from toString */
    public static final /* data */ class LinkageSyncInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isImageLinkage;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Integer categoryProviderId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String focusBgColorHex;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<WidgetSlot> paletteSlots;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<TemplateWidgetSlotState> widgetSlots;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<String, String> resolvePreviewAbsolutePath;

        /* JADX WARN: Multi-variable type inference failed */
        public LinkageSyncInput(boolean z, @Nullable Integer num, @Nullable String str, @NotNull List<WidgetSlot> paletteSlots, @NotNull List<TemplateWidgetSlotState> widgetSlots, @NotNull Function1<? super String, String> resolvePreviewAbsolutePath) {
            Intrinsics.checkNotNullParameter(paletteSlots, "paletteSlots");
            Intrinsics.checkNotNullParameter(widgetSlots, "widgetSlots");
            Intrinsics.checkNotNullParameter(resolvePreviewAbsolutePath, "resolvePreviewAbsolutePath");
            this.isImageLinkage = z;
            this.categoryProviderId = num;
            this.focusBgColorHex = str;
            this.paletteSlots = paletteSlots;
            this.widgetSlots = widgetSlots;
            this.resolvePreviewAbsolutePath = resolvePreviewAbsolutePath;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Integer getCategoryProviderId() {
            return this.categoryProviderId;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final String getFocusBgColorHex() {
            return this.focusBgColorHex;
        }

        @NotNull
        public final List<WidgetSlot> c() {
            return this.paletteSlots;
        }

        @NotNull
        public final Function1<String, String> d() {
            return this.resolvePreviewAbsolutePath;
        }

        @NotNull
        public final List<TemplateWidgetSlotState> e() {
            return this.widgetSlots;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkageSyncInput)) {
                return false;
            }
            LinkageSyncInput linkageSyncInput = (LinkageSyncInput) other;
            return this.isImageLinkage == linkageSyncInput.isImageLinkage && Intrinsics.areEqual(this.categoryProviderId, linkageSyncInput.categoryProviderId) && Intrinsics.areEqual(this.focusBgColorHex, linkageSyncInput.focusBgColorHex) && Intrinsics.areEqual(this.paletteSlots, linkageSyncInput.paletteSlots) && Intrinsics.areEqual(this.widgetSlots, linkageSyncInput.widgetSlots) && Intrinsics.areEqual(this.resolvePreviewAbsolutePath, linkageSyncInput.resolvePreviewAbsolutePath);
        }

        /* renamed from: f, reason: from getter */
        public final boolean getIsImageLinkage() {
            return this.isImageLinkage;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.isImageLinkage) * 31;
            Integer num = this.categoryProviderId;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.focusBgColorHex;
            return ((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.paletteSlots.hashCode()) * 31) + this.widgetSlots.hashCode()) * 31) + this.resolvePreviewAbsolutePath.hashCode();
        }

        @NotNull
        public String toString() {
            return "LinkageSyncInput(isImageLinkage=" + this.isImageLinkage + ", categoryProviderId=" + this.categoryProviderId + ", focusBgColorHex=" + this.focusBgColorHex + ", paletteSlots=" + this.paletteSlots + ", widgetSlots=" + this.widgetSlots + ", resolvePreviewAbsolutePath=" + this.resolvePreviewAbsolutePath + ")";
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

    @NotNull
    public final List<TemplateWidgetSlotState> b(@NotNull LinkageSyncInput input) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(input, "input");
        if (!f(input.getIsImageLinkage(), input.c())) {
            return input.e();
        }
        List<WidgetSlot> listC = input.c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (((WidgetSlot) obj).getIsLinkage()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((WidgetSlot) it.next()).getSlotId());
        }
        Set set = CollectionsKt.toSet(arrayList2);
        String focusBgColorHex = input.getFocusBgColorHex();
        String str = (focusBgColorHex == null || ColorChoice.INSTANCE.a(focusBgColorHex) == null) ? null : focusBgColorHex;
        List<TemplateWidgetSlotState> listE = input.e();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listE, 10));
        for (TemplateWidgetSlotState templateWidgetSlotStateA : listE) {
            if (set.contains(templateWidgetSlotStateA.getSlotId())) {
                Iterator<T> it2 = input.c().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    if (Intrinsics.areEqual(((WidgetSlot) next).getSlotId(), templateWidgetSlotStateA.getSlotId())) {
                        break;
                    }
                }
                WidgetSlot widgetSlot = (WidgetSlot) next;
                if (widgetSlot != null) {
                    Integer categoryProviderId = input.getCategoryProviderId();
                    Integer numValueOf = categoryProviderId != null ? Integer.valueOf(spp.e(spp.a, categoryProviderId.intValue(), null, 2, null)) : null;
                    if (numValueOf != null && !spp.a.b(numValueOf.intValue())) {
                        Iterator<T> it3 = widgetSlot.e().iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it3.next();
                            if (((WidgetOption) next2).getProviderId() == numValueOf.intValue()) {
                                break;
                            }
                        }
                        WidgetOption widgetOption = (WidgetOption) next2;
                        if (widgetOption != null) {
                            templateWidgetSlotStateA = a.c(templateWidgetSlotStateA, widgetOption, input.d());
                        } else {
                            hnp.g("LinkageWidgetSync", "linkage options miss providerId=" + numValueOf + " slot=" + templateWidgetSlotStateA.getSlotId());
                        }
                    }
                    TemplateWidgetSlotState templateWidgetSlotState = templateWidgetSlotStateA;
                    templateWidgetSlotStateA = str != null ? templateWidgetSlotState.a((15367 & 1) != 0 ? templateWidgetSlotState.slotId : null, (15367 & 2) != 0 ? templateWidgetSlotState.nameId : null, (15367 & 4) != 0 ? templateWidgetSlotState.widgetId : null, (15367 & 8) != 0 ? templateWidgetSlotState.providerId : 0, (15367 & 16) != 0 ? templateWidgetSlotState.providerNameId : null, (15367 & 32) != 0 ? templateWidgetSlotState.font : null, (15367 & 64) != 0 ? templateWidgetSlotState.color : str, (15367 & 128) != 0 ? templateWidgetSlotState.align : null, (15367 & 256) != 0 ? templateWidgetSlotState.textSize : null, (15367 & 512) != 0 ? templateWidgetSlotState.previewPath : null, (15367 & 1024) != 0 ? templateWidgetSlotState.positionX : 0, (15367 & 2048) != 0 ? templateWidgetSlotState.positionY : 0, (15367 & 4096) != 0 ? templateWidgetSlotState.width : 0, (15367 & 8192) != 0 ? templateWidgetSlotState.height : 0, (15367 & 16384) != 0 ? templateWidgetSlotState.enabled : false) : templateWidgetSlotState;
                }
            }
            arrayList3.add(templateWidgetSlotStateA);
        }
        return arrayList3;
    }

    public final TemplateWidgetSlotState c(TemplateWidgetSlotState slot, WidgetOption option, Function1<? super String, String> resolvePreviewAbsolutePath) {
        String preview = option.getPreview();
        if (StringsKt.isBlank(preview)) {
            preview = null;
        }
        String strInvoke = preview != null ? resolvePreviewAbsolutePath.invoke(preview) : null;
        if (strInvoke == null) {
            strInvoke = slot.getPreviewPath();
        }
        String str = strInvoke;
        return slot.a((15367 & 1) != 0 ? slot.slotId : null, (15367 & 2) != 0 ? slot.nameId : null, (15367 & 4) != 0 ? slot.widgetId : null, (15367 & 8) != 0 ? slot.providerId : option.getProviderId(), (15367 & 16) != 0 ? slot.providerNameId : option.getNameId(), (15367 & 32) != 0 ? slot.font : null, (15367 & 64) != 0 ? slot.color : null, (15367 & 128) != 0 ? slot.align : null, (15367 & 256) != 0 ? slot.textSize : null, (15367 & 512) != 0 ? slot.previewPath : str, (15367 & 1024) != 0 ? slot.positionX : 0, (15367 & 2048) != 0 ? slot.positionY : 0, (15367 & 4096) != 0 ? slot.width : 0, (15367 & 8192) != 0 ? slot.height : 0, (15367 & 16384) != 0 ? slot.enabled : (spp.a.b(option.getProviderId()) || str == null || StringsKt.isBlank(str)) ? false : true);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dc  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateUiState d(@NotNull TemplateUiState state) {
        rpp widgetPalette;
        DataSourceCategory dataSourceCategory;
        List<DataSourceCategory> options;
        TemplateImageItem templateImageItem;
        List<TemplateWidgetSlotState> listB;
        List<DataSourceCategory> options2;
        Object next;
        ImageContentType contentType;
        Intrinsics.checkNotNullParameter(state, "state");
        final qnm template = state.getTemplate();
        if (template != null && (widgetPalette = template.getWidgetPalette()) != null) {
            com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette = template.getImagePalette();
            boolean z = false;
            if (imagePalette != null && (contentType = imagePalette.getContentType()) != null && contentType.isLinkage()) {
                z = true;
            }
            if (f(z, widgetPalette.d())) {
                DataSource dataSource = template.getConfig().getDataSource();
                if (dataSource == null || (options2 = dataSource.getOptions()) == null) {
                    DataSource dataSource2 = template.getConfig().getDataSource();
                    dataSourceCategory = (dataSource2 == null || (options = dataSource2.getOptions()) == null) ? null : (DataSourceCategory) CollectionsKt.firstOrNull((List) options);
                    List<TemplateImageItem> listB2 = jzm.a.b(state);
                    templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(listB2, state.getSelectedPreviewPageIndex());
                    if (templateImageItem == null) {
                        templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) listB2);
                    }
                    listB = b(new LinkageSyncInput(true, dataSourceCategory != null ? dataSourceCategory.getProviderId() : null, nva.a.i(templateImageItem), widgetPalette.d(), state.getWidget().b(), new Function1() { // from class: com.oplus.aiunit.vision.rva
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return sva.e(template, (String) obj);
                        }
                    }));
                    if (!Intrinsics.areEqual(listB, state.getWidget().b())) {
                        return TemplateUiState.b(state, null, null, null, null, null, null, null, null, 0, null, 0, null, null, null, state.getWidget().a(listB), null, null, null, null, null, 1032191, null);
                    }
                } else {
                    Iterator<T> it = options2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (Intrinsics.areEqual(((DataSourceCategory) next).getCategoryId(), state.getDataSourceCategoryId())) {
                            break;
                        }
                    }
                    dataSourceCategory = (DataSourceCategory) next;
                    if (dataSourceCategory == null) {
                    }
                    List<TemplateImageItem> listB22 = jzm.a.b(state);
                    templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(listB22, state.getSelectedPreviewPageIndex());
                    if (templateImageItem == null) {
                    }
                    listB = b(new LinkageSyncInput(true, dataSourceCategory != null ? dataSourceCategory.getProviderId() : null, nva.a.i(templateImageItem), widgetPalette.d(), state.getWidget().b(), new Function1() { // from class: com.oplus.aiunit.vision.rva
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return sva.e(template, (String) obj);
                        }
                    }));
                    if (!Intrinsics.areEqual(listB, state.getWidget().b())) {
                    }
                }
            }
        }
        return state;
    }

    public final boolean f(boolean isImageLinkage, @NotNull List<WidgetSlot> paletteSlots) {
        Intrinsics.checkNotNullParameter(paletteSlots, "paletteSlots");
        if (!isImageLinkage) {
            return false;
        }
        List<WidgetSlot> list = paletteSlots;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((WidgetSlot) it.next()).getIsLinkage()) {
                return true;
            }
        }
        return false;
    }
}
