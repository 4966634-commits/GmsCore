package com.heytap.health.watchface.business.creation.category.template.fragment;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.FrameSlotListItem;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.TemplateFrameState;
import com.oplus.aiunit.vision.hnp;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R#\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/FrameTabViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ltm;", TypedValues.AttributesType.S_FRAME, "", "o", "(Lcom/oplus/aiunit/vision/ltm;)V", "Lcom/oplus/aiunit/vision/itm;", "selectedItem", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/itm;)V", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/oplus/aiunit/vision/p78;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlinx/coroutines/flow/MutableStateFlow;", "_uiItems", "Lkotlinx/coroutines/flow/StateFlow;", "j", "Lkotlinx/coroutines/flow/StateFlow;", "n", "()Lkotlinx/coroutines/flow/StateFlow;", "uiItems", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFrameTabViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameTabViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/FrameTabViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,62:1\n1563#2:63\n1634#2,3:64\n1563#2:70\n1634#2,3:71\n230#3,3:67\n233#3,2:74\n*S KotlinDebug\n*F\n+ 1 FrameTabViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/FrameTabViewModel\n*L\n33#1:63\n33#1:64,3\n49#1:70\n49#1:71,3\n48#1:67,3\n48#1:74,2\n*E\n"})
/* loaded from: classes2.dex */
public final class FrameTabViewModel extends ViewModel {
    public static final int l = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<List<FrameSlotListItem>> _uiItems;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<List<FrameSlotListItem>> uiItems;

    public FrameTabViewModel() {
        MutableStateFlow<List<FrameSlotListItem>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._uiItems = MutableStateFlow;
        this.uiItems = MutableStateFlow;
    }

    @NotNull
    public final StateFlow<List<FrameSlotListItem>> n() {
        return this.uiItems;
    }

    public final void o(@NotNull TemplateFrameState frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        TemplateFrameItem selectedItem = frame.getSelectedItem();
        String id = selectedItem != null ? selectedItem.getId() : null;
        MutableStateFlow<List<FrameSlotListItem>> mutableStateFlow = this._uiItems;
        List<TemplateFrameItem> listC = frame.c();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listC, 10));
        for (TemplateFrameItem templateFrameItem : listC) {
            arrayList.add(new FrameSlotListItem(templateFrameItem, templateFrameItem.getId() != null && Intrinsics.areEqual(templateFrameItem.getId(), id)));
        }
        mutableStateFlow.setValue(arrayList);
        hnp.d("FrameTabViewModel", "onFrameChanged items=" + frame.c().size() + " selectedId=" + id);
    }

    public final void p(@NotNull TemplateFrameItem selectedItem) {
        List<FrameSlotListItem> value;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(selectedItem, "selectedItem");
        MutableStateFlow<List<FrameSlotListItem>> mutableStateFlow = this._uiItems;
        do {
            value = mutableStateFlow.getValue();
            List<FrameSlotListItem> list = value;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (FrameSlotListItem frameSlotListItem : list) {
                arrayList.add(FrameSlotListItem.b(frameSlotListItem, null, frameSlotListItem.getItem().getId() != null && Intrinsics.areEqual(frameSlotListItem.getItem().getId(), selectedItem.getId()), 1, null));
            }
        } while (!mutableStateFlow.compareAndSet(value, arrayList));
        hnp.d("FrameTabViewModel", "selectItem id=" + selectedItem.getId());
    }
}
