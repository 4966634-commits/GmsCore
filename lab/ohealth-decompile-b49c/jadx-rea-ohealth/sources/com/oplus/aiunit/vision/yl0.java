package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSource;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceCategory;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.utils.ApplyTimeBeanBi;
import com.heytap.health.watchface.utils.ApplyTimeCurrentBi;
import com.heytap.health.watchface.utils.ApplyWidgetBiItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0011J3\u0010\u0017\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0011J\u001f\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u0004\u0018\u00010\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/yl0;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/x2n;", "state", "", "isEdit", "Lcom/oplus/aiunit/vision/xl0;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/x2n;I)Lcom/oplus/aiunit/vision/xl0;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/x2n;)Ljava/lang/String;", "e", "j", "", "items", "Lkotlin/Pair;", "f", "(Ljava/util/List;)Lkotlin/Pair;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "d", "(Ljava/util/List;)Ljava/lang/String;", "g", "(Ljava/util/List;)Ljava/lang/Integer;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApplyBiSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApplyBiSnapshot.kt\ncom/heytap/health/watchface/utils/ApplyBiSnapshotBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,282:1\n774#2:283\n865#2,2:284\n295#2,2:287\n1617#2,9:289\n1869#2:298\n1870#2:300\n1626#2:301\n295#2,2:302\n1#3:286\n1#3:299\n*S KotlinDebug\n*F\n+ 1 ApplyBiSnapshot.kt\ncom/heytap/health/watchface/utils/ApplyBiSnapshotBuilder\n*L\n101#1:283\n101#1:284,2\n177#1:287,2\n185#1:289,9\n185#1:298\n185#1:300\n185#1:301\n252#1:302,2\n185#1:299\n*E\n"})
/* loaded from: classes2.dex */
public final class yl0 {

    @NotNull
    public static final yl0 a = new yl0();

    public static /* synthetic */ ApplyBiSnapshot b(yl0 yl0Var, TemplateUiState templateUiState, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        return yl0Var.a(templateUiState, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a6 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:3:0x000a, B:4:0x001e, B:6:0x0024, B:8:0x0031, B:11:0x0038, B:15:0x004b, B:18:0x0052, B:20:0x0077, B:35:0x0098, B:37:0x00a6, B:39:0x00ac, B:43:0x00b7, B:27:0x0084, B:29:0x008a, B:31:0x0090), top: B:77:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0123  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ApplyBiSnapshot a(@NotNull TemplateUiState state, int isEdit) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        String templateId;
        qnm template;
        qnm template2;
        String str;
        String id;
        Intrinsics.checkNotNullParameter(state, "state");
        try {
            Result.Companion companion = Result.INSTANCE;
            List<TemplateImageItem> listB = jzm.a.b(state);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listB) {
                if (c((TemplateImageItem) obj)) {
                    arrayList.add(obj);
                }
            }
            Integer numValueOf = Integer.valueOf(arrayList.size());
            Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
            if (!arrayList.isEmpty()) {
                listB = arrayList;
            }
            Pair<List<Integer>, Integer> pairF = f(listB);
            List<Integer> listComponent1 = pairF.component1();
            Integer numComponent2 = pairF.component2();
            String strI = i(state);
            String strD = d(arrayList);
            Integer numG = g(arrayList);
            String templateId2 = state.getTemplateId();
            if (templateId2 == null) {
                template2 = state.getTemplate();
                if (template2 != null || (templateId2 = template2.j()) == null || StringsKt.isBlank(templateId2)) {
                    str = null;
                    String strH = h(state);
                    TemplateFrameItem selectedItem = state.getFrame().getSelectedItem();
                    objM4889constructorimpl = Result.m4889constructorimpl(new ApplyBiSnapshot(0, 0, str, isEdit, null, strH, strI, listComponent1, numComponent2, (selectedItem != null || (id = selectedItem.getId()) == null || StringsKt.isBlank(id)) ? null : id, strD, num, e(state), numG, j(state), null, 3, null));
                } else {
                    str = templateId2;
                    String strH2 = h(state);
                    TemplateFrameItem selectedItem2 = state.getFrame().getSelectedItem();
                    if (selectedItem2 != null) {
                        objM4889constructorimpl = Result.m4889constructorimpl(new ApplyBiSnapshot(0, 0, str, isEdit, null, strH2, strI, listComponent1, numComponent2, (selectedItem2 != null || (id = selectedItem2.getId()) == null || StringsKt.isBlank(id)) ? null : id, strD, num, e(state), numG, j(state), null, 3, null));
                    }
                }
            } else {
                if (StringsKt.isBlank(templateId2)) {
                    templateId2 = null;
                }
                if (templateId2 == null) {
                    template2 = state.getTemplate();
                    if (template2 != null) {
                    }
                    str = null;
                    String strH22 = h(state);
                    TemplateFrameItem selectedItem22 = state.getFrame().getSelectedItem();
                }
                str = templateId2;
                String strH222 = h(state);
                TemplateFrameItem selectedItem222 = state.getFrame().getSelectedItem();
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
            try {
                templateId = state.getTemplateId();
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
            if (templateId == null) {
                template = state.getTemplate();
                if (template != null || (templateId = template.j()) == null || StringsKt.isBlank(templateId)) {
                    templateId = null;
                }
                objM4889constructorimpl2 = Result.m4889constructorimpl(templateId);
                objM4889constructorimpl = new ApplyBiSnapshot(0, 0, (String) (Result.m4895isFailureimpl(objM4889constructorimpl2) ? null : objM4889constructorimpl2), isEdit, null, null, null, null, null, null, null, null, null, null, null, null, 65523, null);
            } else {
                if (StringsKt.isBlank(templateId)) {
                    templateId = null;
                }
                if (templateId == null) {
                    template = state.getTemplate();
                    if (template != null) {
                        templateId = null;
                    }
                }
                objM4889constructorimpl2 = Result.m4889constructorimpl(templateId);
                objM4889constructorimpl = new ApplyBiSnapshot(0, 0, (String) (Result.m4895isFailureimpl(objM4889constructorimpl2) ? null : objM4889constructorimpl2), isEdit, null, null, null, null, null, null, null, null, null, null, null, null, 65523, null);
            }
        }
        return (ApplyBiSnapshot) objM4889constructorimpl;
    }

    public final boolean c(TemplateImageItem templateImageItem) {
        String userImagePath;
        stm stmVar;
        String strN;
        String strL;
        if (templateImageItem.isVideoSlot()) {
            String sourceUri = templateImageItem.getSourceUri();
            return ((sourceUri == null || StringsKt.isBlank(sourceUri)) && ((strN = (stmVar = stm.a).n(templateImageItem)) == null || StringsKt.isBlank(strN)) && ((strL = stmVar.l(templateImageItem)) == null || StringsKt.isBlank(strL))) ? false : true;
        }
        String strN2 = stm.a.n(templateImageItem);
        return ((strN2 == null || StringsKt.isBlank(strN2)) && ((userImagePath = templateImageItem.getUserImagePath()) == null || StringsKt.isBlank(userImagePath))) ? false : true;
    }

    public final String d(List<TemplateImageItem> items) {
        Object next;
        Iterator<T> it = items.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String bgColor = ((TemplateImageItem) next).getBgColor();
            if (!(bgColor == null || StringsKt.isBlank(bgColor))) {
                break;
            }
        }
        TemplateImageItem templateImageItem = (TemplateImageItem) next;
        if (templateImageItem != null) {
            return templateImageItem.getBgColor();
        }
        return null;
    }

    public final String e(TemplateUiState state) {
        Object next;
        String categoryName;
        TemplateConfig config;
        DataSource dataSource;
        String dataSourceCategoryId = state.getDataSourceCategoryId();
        if (dataSourceCategoryId != null) {
            if (StringsKt.isBlank(dataSourceCategoryId)) {
                dataSourceCategoryId = null;
            }
            if (dataSourceCategoryId != null) {
                qnm template = state.getTemplate();
                List<DataSourceCategory> options = (template == null || (config = template.getConfig()) == null || (dataSource = config.getDataSource()) == null) ? null : dataSource.getOptions();
                if (options == null) {
                    options = CollectionsKt.emptyList();
                }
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
                if (dataSourceCategory == null) {
                    dataSourceCategory = (DataSourceCategory) CollectionsKt.firstOrNull((List) options);
                }
                if (dataSourceCategory != null && (categoryName = dataSourceCategory.getCategoryName()) != null && !StringsKt.isBlank(categoryName)) {
                    return categoryName;
                }
            }
        }
        return null;
    }

    public final Pair<List<Integer>, Integer> f(List<TemplateImageItem> items) {
        String userImagePath;
        String borderDofBitmapPath;
        String strokeCoverImagePath;
        String dofBitmapPath;
        String videoMaskUri;
        if (items.isEmpty()) {
            return TuplesKt.to(null, null);
        }
        Iterator<TemplateImageItem> it = items.iterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            TemplateImageItem next = it.next();
            if (next.getDofEnabled() || next.getVideoDof() || (((dofBitmapPath = next.getDofBitmapPath()) != null && !StringsKt.isBlank(dofBitmapPath)) || ((videoMaskUri = next.getVideoMaskUri()) != null && !StringsKt.isBlank(videoMaskUri)))) {
                z = true;
            }
            if (next.getCutoutEnabled()) {
                z2 = true;
            }
            if (next.getStrokeParams().getEnabled() || (((borderDofBitmapPath = next.getBorderDofBitmapPath()) != null && !StringsKt.isBlank(borderDofBitmapPath)) || ((strokeCoverImagePath = next.getStrokeCoverImagePath()) != null && !StringsKt.isBlank(strokeCoverImagePath)))) {
                z3 = true;
            }
            if (next.getUserImageReplaced() || ((userImagePath = next.getUserImagePath()) != null && !StringsKt.isBlank(userImagePath))) {
                z4 = true;
            }
            if (next.isVideoSlot()) {
                z5 = true;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(1);
        }
        if (z2) {
            arrayList.add(2);
        }
        if (z3) {
            arrayList.add(3);
        }
        if (z4) {
            arrayList.add(4);
        }
        if (z5) {
            arrayList.add(5);
        }
        ArrayList arrayList2 = arrayList.isEmpty() ? null : arrayList;
        return TuplesKt.to(arrayList2, Integer.valueOf(arrayList2 == null ? 2 : 1));
    }

    public final Integer g(List<TemplateImageItem> items) {
        if (items.isEmpty()) {
            return null;
        }
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (TemplateImageItem templateImageItem : items) {
            if (c(templateImageItem)) {
                if (rtm.b(templateImageItem)) {
                    z2 = true;
                } else if (templateImageItem.isVideoType()) {
                    z3 = true;
                } else {
                    z = true;
                }
            }
        }
        if (!z && !z2 && !z3) {
            return null;
        }
        if (z && !z2 && !z3) {
            return 0;
        }
        if (!z && z2 && !z3) {
            return 1;
        }
        if (!z && !z2 && z3) {
            return 2;
        }
        if (z && z2 && !z3) {
            return 3;
        }
        return (z && !z2 && z3) ? 4 : 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String h(TemplateUiState state) {
        ApplyTimeCurrentBi applyTimeCurrentBi;
        ApplyTimeCurrentBi applyTimeCurrentBi2;
        ApplyTimeCurrentBi applyTimeCurrentBi3;
        TemplateTimeState templateTimeStateF = state.getTimeRender().f();
        String timeStyleId = templateTimeStateF.getTimeStyleId();
        if (timeStyleId == null) {
            applyTimeCurrentBi = null;
        } else {
            if (StringsKt.isBlank(timeStyleId)) {
                timeStyleId = null;
            }
            if (timeStyleId != null) {
                applyTimeCurrentBi = new ApplyTimeCurrentBi(timeStyleId);
            }
        }
        String fontId = templateTimeStateF.getFontId();
        if (fontId == null) {
            applyTimeCurrentBi2 = null;
        } else {
            if (StringsKt.isBlank(fontId)) {
                fontId = null;
            }
            if (fontId != null) {
                applyTimeCurrentBi2 = new ApplyTimeCurrentBi(fontId);
            }
        }
        String fontWeightId = templateTimeStateF.getFontWeightId();
        if (fontWeightId == null) {
            applyTimeCurrentBi3 = null;
        } else {
            if (StringsKt.isBlank(fontWeightId)) {
                fontWeightId = null;
            }
            if (fontWeightId != null) {
                applyTimeCurrentBi3 = new ApplyTimeCurrentBi(fontWeightId);
            }
        }
        if (applyTimeCurrentBi == null && applyTimeCurrentBi2 == null && applyTimeCurrentBi3 == null) {
            return null;
        }
        return GsonUtil.e(new ApplyTimeBeanBi(applyTimeCurrentBi, applyTimeCurrentBi2, applyTimeCurrentBi3));
    }

    public final String i(TemplateUiState state) {
        TemplateTimeState templateTimeStateF = state.getTimeRender().f();
        String finalColorHex = templateTimeStateF.getFinalColorHex();
        return finalColorHex == null ? templateTimeStateF.getColorHex() : finalColorHex;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045 A[PHI: r2
  0x0045: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:12:0x0033, B:17:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String j(TemplateUiState state) {
        ApplyWidgetBiItem applyWidgetBiItem;
        List<TemplateWidgetSlotState> listB = state.getWidget().b();
        if (listB.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (TemplateWidgetSlotState templateWidgetSlotState : listB) {
            String slotId = templateWidgetSlotState.getSlotId();
            if (StringsKt.isBlank(slotId)) {
                slotId = null;
            }
            if (slotId == null) {
                slotId = templateWidgetSlotState.getWidgetId();
                if (StringsKt.isBlank(slotId)) {
                    slotId = null;
                }
                applyWidgetBiItem = slotId == null ? null : new ApplyWidgetBiItem(slotId, templateWidgetSlotState.getProviderId());
            }
            if (applyWidgetBiItem != null) {
                arrayList.add(applyWidgetBiItem);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return GsonUtil.e(arrayList);
    }
}
