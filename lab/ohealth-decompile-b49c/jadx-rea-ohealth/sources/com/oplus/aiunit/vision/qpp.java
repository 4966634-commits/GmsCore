package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.MatchedColorInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.OverlayRole;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006Jc\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016J;\u0010\u0018\u001a\u0004\u0018\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/qpp;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "", "Lcom/oplus/aiunit/vision/x4n;", "slotStates", "Lcom/oplus/aiunit/vision/x2n;", "state", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "images", "isLinkageTemplate", "pageImage", "", "pageIndex", "", "pageTimeColor", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "c", "(Ljava/util/List;Lcom/oplus/aiunit/vision/x2n;Ljava/util/List;ZLcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/Integer;Ljava/lang/String;)Ljava/util/List;", "selectedPreviewPageIndex", "b", "(Ljava/util/List;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/Integer;I)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Ljava/lang/String;", "TAG", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetOverlayTint.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetOverlayTint.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/linkage/WidgetOverlayTint\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1#2:135\n1#2:146\n1#2:161\n1617#3,9:136\n1869#3:145\n1870#3:147\n1626#3:148\n1617#3,9:149\n1869#3:158\n295#3,2:159\n1870#3:162\n1626#3:163\n*S KotlinDebug\n*F\n+ 1 WidgetOverlayTint.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/linkage/WidgetOverlayTint\n*L\n84#1:146\n89#1:161\n84#1:136,9\n84#1:145\n84#1:147\n84#1:148\n89#1:149,9\n89#1:158\n90#1:159,2\n89#1:162\n89#1:163\n*E\n"})
/* loaded from: classes2.dex */
public final class qpp {

    @NotNull
    public static final qpp a = new qpp();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String TAG = "WidgetOverlayTint";

    public final boolean a() {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (currentConnectId == null) {
            hnp.g(TAG, "firmwareSupports: disconnected, no mac");
            return false;
        }
        boolean zF4 = tkp.a(currentConnectId).F4();
        if (!zF4) {
            hnp.d(TAG, "firmwareSupports: device unsupported");
        }
        return zF4;
    }

    public final TemplateImageItem b(List<TemplateImageItem> images, TemplateImageItem pageImage, Integer pageIndex, int selectedPreviewPageIndex) {
        if (pageImage != null) {
            return pageImage;
        }
        if (images.isEmpty()) {
            return null;
        }
        if (pageIndex != null) {
            selectedPreviewPageIndex = pageIndex.intValue();
        }
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(images, RangesKt.coerceIn(selectedPreviewPageIndex, 0, CollectionsKt.getLastIndex(images)));
        return templateImageItem == null ? (TemplateImageItem) CollectionsKt.firstOrNull((List) images) : templateImageItem;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0137  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<TemplateTopOverlayData> c(@NotNull List<TemplateWidgetSlotState> slotStates, @NotNull TemplateUiState state, @NotNull List<TemplateImageItem> images, boolean isLinkageTemplate, @Nullable TemplateImageItem pageImage, @Nullable Integer pageIndex, @Nullable String pageTimeColor) {
        String str;
        Object next;
        String widgetId;
        String str2;
        String widgetId2;
        MatchedColorInfo matched;
        Pair pair;
        rpp widgetPalette;
        rpp widgetPalette2;
        rpp widgetPalette3;
        Intrinsics.checkNotNullParameter(slotStates, "slotStates");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(images, "images");
        boolean zA = a();
        TemplateTimeState templateTimeStateF = state.getTimeRender().f();
        String finalColorHex = templateTimeStateF.getFinalColorHex();
        if (finalColorHex == null) {
            finalColorHex = templateTimeStateF.getColorHex();
        }
        if (pageTimeColor == null) {
            str = finalColorHex;
        } else {
            String str3 = !StringsKt.isBlank(pageTimeColor) ? pageTimeColor : null;
            if (str3 != null) {
                str = str3;
            }
        }
        qnm template = state.getTemplate();
        String defaultTintColorHex = (template == null || (widgetPalette3 = template.getWidgetPalette()) == null) ? null : widgetPalette3.getDefaultTintColorHex();
        qnm template2 = state.getTemplate();
        String forceTintColorHex = (template2 == null || (widgetPalette2 = template2.getWidgetPalette()) == null) ? null : widgetPalette2.getForceTintColorHex();
        qnm template3 = state.getTemplate();
        List<WidgetSlot> listD = (template3 == null || (widgetPalette = template3.getWidgetPalette()) == null) ? null : widgetPalette.d();
        if (listD == null) {
            listD = CollectionsKt.emptyList();
        }
        List<WidgetSlot> list = listD;
        TemplateImageItem templateImageItemB = b(images, pageImage, pageIndex, state.getSelectedPreviewPageIndex());
        ArrayList arrayList = new ArrayList();
        for (TemplateImageItem templateImageItem : images) {
            String widgetId3 = templateImageItem.getWidgetId();
            if (widgetId3 == null) {
                pair = null;
            } else {
                if (StringsKt.isBlank(widgetId3) || Intrinsics.areEqual(widgetId3, "0")) {
                    widgetId3 = null;
                }
                if (widgetId3 != null) {
                    MatchedColorInfo matched2 = templateImageItem.getMatched();
                    pair = TuplesKt.to(widgetId3, matched2 != null ? matched2.getColor() : null);
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map<String, String> map = MapsKt.toMap(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = slotStates.iterator();
        while (it.hasNext()) {
            TemplateWidgetSlotState templateWidgetSlotState = (TemplateWidgetSlotState) it.next();
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                if (Intrinsics.areEqual(((WidgetSlot) next).getSlotId(), templateWidgetSlotState.getSlotId())) {
                    break;
                }
            }
            WidgetSlot widgetSlot = (WidgetSlot) next;
            boolean z = widgetSlot != null && widgetSlot.getIsLinkage();
            if (widgetSlot == null || (widgetId = widgetSlot.getWidgetId()) == null) {
                widgetId = templateWidgetSlotState.getWidgetId();
            } else {
                if (StringsKt.isBlank(widgetId)) {
                    widgetId = null;
                }
                if (widgetId == null) {
                }
            }
            String str4 = widgetId;
            aqp aqpVar = aqp.a;
            String strA = aqpVar.a(isLinkageTemplate, z, str4, (templateImageItemB == null || (matched = templateImageItemB.getMatched()) == null) ? null : matched.getColor(), map);
            String strB = aqpVar.b(zA, isLinkageTemplate, strA, str, defaultTintColorHex, forceTintColorHex);
            Integer numA = strB != null ? ColorChoice.INSTANCE.a(strB) : null;
            String str5 = TAG;
            Iterator it3 = it;
            String slotId = templateWidgetSlotState.getSlotId();
            if (templateImageItemB != null) {
                str2 = defaultTintColorHex;
                widgetId2 = templateImageItemB.getWidgetId();
            } else {
                str2 = defaultTintColorHex;
                widgetId2 = null;
            }
            String str6 = forceTintColorHex;
            StringBuilder sb = new StringBuilder();
            List<WidgetSlot> list2 = list;
            sb.append("overlay slot=");
            sb.append(slotId);
            sb.append(" linkageSlot=");
            sb.append(z);
            sb.append(" widgetId=");
            sb.append(str4);
            sb.append(" matched=");
            sb.append(strA);
            sb.append(" hex=");
            sb.append(strB);
            sb.append(" pageTime=");
            sb.append(pageTimeColor);
            sb.append(" timeColor=");
            sb.append(str);
            sb.append(" focus=");
            sb.append(widgetId2);
            sb.append(" firmware=");
            sb.append(zA);
            hnp.a(str5, sb.toString());
            TemplateTopOverlayData templateTopOverlayDataQ = templateWidgetSlotState.q(numA);
            TemplateTopOverlayData templateTopOverlayDataB = templateTopOverlayDataQ != null ? TemplateTopOverlayData.b(templateTopOverlayDataQ, null, OverlayRole.WIDGET_ICON, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 4194301, null) : null;
            if (templateTopOverlayDataB != null) {
                arrayList2.add(templateTopOverlayDataB);
            }
            it = it3;
            defaultTintColorHex = str2;
            forceTintColorHex = str6;
            list = list2;
        }
        return arrayList2;
    }
}
