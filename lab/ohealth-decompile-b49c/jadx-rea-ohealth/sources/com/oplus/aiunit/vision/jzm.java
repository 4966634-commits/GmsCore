package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSource;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceCategory;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceOption;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.ArrayList;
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

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/jzm;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/x2n;", "state", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "b", "(Lcom/oplus/aiunit/vision/x2n;)Ljava/util/List;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/x2n;)Ljava/util/Set;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePreviewImageFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewImageFilter.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewImageFilter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n774#2:36\n865#2:37\n866#2:39\n295#2,2:40\n1563#2:42\n1634#2,3:43\n1#3:38\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewImageFilter.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewImageFilter\n*L\n17#1:36\n17#1:37\n17#1:39\n29#1:40,2\n32#1:42\n32#1:43,3\n*E\n"})
/* loaded from: classes2.dex */
public final class jzm {

    @NotNull
    public static final jzm a = new jzm();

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

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<TemplateImageItem> b(@NotNull TemplateUiState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (nva.a.e(state.getTemplate())) {
            return state.getImage().b();
        }
        Set<String> setA = a(state);
        if (setA.isEmpty()) {
            return state.getImage().b();
        }
        List<TemplateImageItem> listB = state.getImage().b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            TemplateImageItem templateImageItem = (TemplateImageItem) obj;
            String relatedId = templateImageItem.getRelatedId();
            String str = null;
            if (relatedId == null) {
                String dataSourceId = templateImageItem.getDataSourceId();
                if (dataSourceId != null && !StringsKt.isBlank(dataSourceId)) {
                    str = dataSourceId;
                }
            } else {
                if (StringsKt.isBlank(relatedId)) {
                    relatedId = null;
                }
                if (relatedId != null) {
                    str = relatedId;
                }
            }
            if (str != null && setA.contains(str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
