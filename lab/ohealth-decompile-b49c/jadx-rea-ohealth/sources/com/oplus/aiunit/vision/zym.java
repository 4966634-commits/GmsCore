package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSource;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceCategory;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceOption;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/zym;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/x2n;", "state", "", "relatedId", "dataSourceId", "", "d", "(Lcom/oplus/aiunit/vision/x2n;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Integer;", "rawIndex", "c", "(Lcom/oplus/aiunit/vision/x2n;Ljava/lang/Integer;)Ljava/lang/Integer;", "slotId", "e", "(Lcom/oplus/aiunit/vision/x2n;Ljava/lang/String;)Ljava/lang/Integer;", "", "Lcom/oplus/aiunit/vision/f2n;", "f", "(Lcom/oplus/aiunit/vision/x2n;)Ljava/util/List;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/x2n;)Ljava/util/Set;", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Set;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePreviewFocusResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewFocusResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewFocusResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n360#2,3:97\n1761#2,3:100\n363#2,4:103\n360#2,7:108\n360#2,7:115\n360#2,7:122\n774#2:129\n865#2,2:130\n774#2:132\n865#2,2:133\n295#2,2:135\n1563#2:137\n1634#2,3:138\n1#3:107\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewFocusResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewFocusResolver\n*L\n19#1:97,3\n21#1:100,3\n19#1:103,4\n38#1:108,7\n44#1:115,7\n58#1:122,7\n69#1:129\n69#1:130,2\n71#1:132\n71#1:133,2\n83#1:135,2\n86#1:137\n86#1:138,3\n*E\n"})
/* loaded from: classes2.dex */
public final class zym {

    @NotNull
    public static final zym a = new zym();

    public final Set<String> a(TemplateUiState state) {
        TemplateConfig config;
        DataSource dataSource;
        Object next;
        qnm template = state.getTemplate();
        if (template == null || (config = template.getConfig()) == null || (dataSource = config.getDataSource()) == null) {
            return SetsKt.emptySet();
        }
        List<DataSourceCategory> options = dataSource.getOptions();
        if (options.isEmpty()) {
            return SetsKt.emptySet();
        }
        String dataSourceCategoryId = state.getDataSourceCategoryId();
        Iterator<T> it = options.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((DataSourceCategory) next).getCategoryId(), dataSourceCategoryId)) {
                break;
            }
        }
        DataSourceCategory dataSourceCategory = (DataSourceCategory) next;
        if (dataSourceCategory == null && (dataSourceCategory = (DataSourceCategory) CollectionsKt.firstOrNull((List) options)) == null) {
            return SetsKt.emptySet();
        }
        List<DataSourceOption> options2 = dataSourceCategory.getOptions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(options2, 10));
        Iterator<T> it2 = options2.iterator();
        while (it2.hasNext()) {
            arrayList.add(((DataSourceOption) it2.next()).getId());
        }
        return CollectionsKt.toSet(arrayList);
    }

    public final Set<String> b(String relatedId, String dataSourceId) {
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        if (relatedId != null) {
            if (StringsKt.isBlank(relatedId)) {
                relatedId = null;
            }
            if (relatedId != null) {
                setCreateSetBuilder.add(relatedId);
            }
        }
        if (dataSourceId != null) {
            if (StringsKt.isBlank(dataSourceId)) {
                dataSourceId = null;
            }
            if (dataSourceId != null) {
                setCreateSetBuilder.add(dataSourceId);
            }
        }
        return SetsKt.build(setCreateSetBuilder);
    }

    @Nullable
    public final Integer c(@NotNull TemplateUiState state, @Nullable Integer rawIndex) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (rawIndex != null) {
            TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(state.getImage().b(), rawIndex.intValue());
            if (templateImageItem != null) {
                List<TemplateImageItem> listB = jzm.a.b(state);
                if (listB.isEmpty()) {
                    return null;
                }
                int iIndexOf = listB.indexOf(templateImageItem);
                if (iIndexOf >= 0) {
                    return Integer.valueOf(iIndexOf);
                }
                Integer numD = d(state, templateImageItem.getRelatedId(), templateImageItem.getDataSourceId());
                if (numD != null) {
                    return Integer.valueOf(numD.intValue());
                }
                String widgetId = templateImageItem.getWidgetId();
                if (widgetId == null || StringsKt.isBlank(widgetId)) {
                    widgetId = null;
                }
                int i = -1;
                int i2 = 0;
                if (widgetId != null) {
                    Iterator<TemplateImageItem> it = listB.iterator();
                    int i3 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = -1;
                            break;
                        }
                        if (Intrinsics.areEqual(it.next().getWidgetId(), widgetId)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 >= 0) {
                        return Integer.valueOf(i3);
                    }
                }
                String sourceUri = templateImageItem.getSourceUri();
                if (sourceUri == null || StringsKt.isBlank(sourceUri)) {
                    sourceUri = null;
                }
                if (sourceUri != null) {
                    Iterator<TemplateImageItem> it2 = listB.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(it2.next().getSourceUri(), sourceUri)) {
                            i = i2;
                            break;
                        }
                        i2++;
                    }
                    if (i >= 0) {
                        return Integer.valueOf(i);
                    }
                }
            }
        }
        return null;
    }

    @Nullable
    public final Integer d(@NotNull TemplateUiState state, @Nullable String relatedId, @Nullable String dataSourceId) {
        Intrinsics.checkNotNullParameter(state, "state");
        Set<String> setB = b(relatedId, dataSourceId);
        if (setB.isEmpty()) {
            return null;
        }
        Iterator<TemplateImageItem> it = jzm.a.b(state).iterator();
        int i = 0;
        loop0: while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            TemplateImageItem next = it.next();
            Set<String> setB2 = a.b(next.getRelatedId(), next.getDataSourceId());
            if (!(setB2 instanceof Collection) || !setB2.isEmpty()) {
                Iterator<T> it2 = setB2.iterator();
                while (it2.hasNext()) {
                    if (setB.contains((String) it2.next())) {
                        break loop0;
                    }
                }
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() >= 0) {
            return numValueOf;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer e(@NotNull TemplateUiState state, @Nullable String slotId) {
        int size;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette;
        ImageContentType contentType;
        Intrinsics.checkNotNullParameter(state, "state");
        if (slotId == null) {
            slotId = state.getSelectedTextSlotId();
            if (slotId == null) {
                return null;
            }
        } else {
            if (StringsKt.isBlank(slotId)) {
                slotId = null;
            }
            if (slotId == null) {
            }
        }
        qnm template = state.getTemplate();
        if (template != null && (imagePalette = template.getImagePalette()) != null && (contentType = imagePalette.getContentType()) != null && contentType.isMulti()) {
            return null;
        }
        Iterator<TemplateTextState> it = f(state).iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(it.next().getSlotId(), slotId)) {
                break;
            }
            i++;
        }
        if (i >= 0 && (size = jzm.a.b(state).size()) > 0 && i < size) {
            return Integer.valueOf(i);
        }
        return null;
    }

    public final List<TemplateTextState> f(TemplateUiState state) {
        if (nva.a.e(state.getTemplate())) {
            return state.o();
        }
        Set<String> setA = a(state);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setA) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        if (set.isEmpty()) {
            return state.o();
        }
        List<TemplateTextState> listO = state.o();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listO) {
            TemplateTextState templateTextState = (TemplateTextState) obj2;
            String relatedId = templateTextState.getRelatedId();
            String str = null;
            if (relatedId == null || StringsKt.isBlank(relatedId)) {
                relatedId = null;
            }
            String dataSourceId = templateTextState.getDataSourceId();
            if (dataSourceId != null && !StringsKt.isBlank(dataSourceId)) {
                str = dataSourceId;
            }
            if ((relatedId != null && set.contains(relatedId)) || (str != null && set.contains(str))) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }
}
