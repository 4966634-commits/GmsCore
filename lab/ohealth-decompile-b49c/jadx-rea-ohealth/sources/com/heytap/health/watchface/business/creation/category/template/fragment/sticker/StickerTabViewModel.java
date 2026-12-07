package com.heytap.health.watchface.business.creation.category.template.fragment.sticker;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.oplus.aiunit.vision.StickerCategory;
import com.oplus.aiunit.vision.StickerSnapshot;
import com.oplus.aiunit.vision.afl;
import com.oplus.aiunit.vision.jfl;
import com.oplus.aiunit.vision.lfl;
import com.oplus.aiunit.vision.vrf;
import com.oplus.aiunit.vision.w0h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0003J1\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00100\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R#\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00100#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010!R\u001f\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060#8\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020/038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001c\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00120\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006>"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerTabViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/oplus/aiunit/vision/hfl;", "snapshot", "v", "(Lcom/oplus/aiunit/vision/hfl;)V", "C", "", "granted", "B", "(Z)V", "onCleared", "", "recents", "Lcom/oplus/aiunit/vision/mel;", "categories", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "w", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerRepository;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerRepository;", "repository", "Lcom/oplus/aiunit/vision/vrf;", "j", "Lcom/oplus/aiunit/vision/vrf;", "recentlyUsedRepo", "Lkotlinx/coroutines/flow/MutableStateFlow;", "k", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_uiItems", "Lkotlinx/coroutines/flow/StateFlow;", CmcdData.STREAM_TYPE_LIVE, "Lkotlinx/coroutines/flow/StateFlow;", "z", "()Lkotlinx/coroutines/flow/StateFlow;", "uiItems", CmcdData.OBJECT_TYPE_MANIFEST, "_selectedSticker", "n", "x", "selectedSticker", "Lkotlinx/coroutines/channels/Channel;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/sticker/b;", "o", "Lkotlinx/coroutines/channels/Channel;", "_uiEffect", "Lkotlinx/coroutines/flow/Flow;", TtmlNode.TAG_P, "Lkotlinx/coroutines/flow/Flow;", "y", "()Lkotlinx/coroutines/flow/Flow;", "uiEffect", "q", "Ljava/util/List;", "cachedCategories", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStickerTabViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerTabViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerTabViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n1869#2,2:165\n1869#2,2:167\n1869#2:169\n1869#2,2:170\n1870#2:172\n*S KotlinDebug\n*F\n+ 1 StickerTabViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerTabViewModel\n*L\n106#1:165,2\n136#1:167,2\n146#1:169\n149#1:170,2\n146#1:172\n*E\n"})
/* loaded from: classes2.dex */
public final class StickerTabViewModel extends ViewModel {
    public static final int s = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final StickerRepository repository = new StickerRepository();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final vrf recentlyUsedRepo = new vrf();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<List<JViewBean>> _uiItems;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<List<JViewBean>> uiItems;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<StickerSnapshot> _selectedSticker;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<StickerSnapshot> selectedSticker;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Channel<b> _uiEffect;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Flow<b> uiEffect;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public List<StickerCategory> cachedCategories;

    public StickerTabViewModel() {
        MutableStateFlow<List<JViewBean>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._uiItems = MutableStateFlow;
        this.uiItems = MutableStateFlow;
        MutableStateFlow<StickerSnapshot> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._selectedSticker = MutableStateFlow2;
        this.selectedSticker = MutableStateFlow2;
        Channel<b> channelChannel$default = ChannelKt.Channel$default(-2, null, null, 6, null);
        this._uiEffect = channelChannel$default;
        this.uiEffect = FlowKt.receiveAsFlow(channelChannel$default);
        this.cachedCategories = CollectionsKt.emptyList();
        A();
    }

    public final void A() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new StickerTabViewModel$loadStickers$1(this, null), 3, null);
    }

    public final void B(boolean granted) {
        if (granted) {
            A();
        }
    }

    public final void C() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new StickerTabViewModel$onAlbumPermissionTipClick$1(this, null), 3, null);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.recentlyUsedRepo.d();
        super.onCleared();
    }

    public final void v(@NotNull StickerSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        this._selectedSticker.setValue(snapshot);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new StickerTabViewModel$addStickerToRecent$1(this, snapshot, null), 3, null);
        this._selectedSticker.setValue(null);
    }

    public final List<JViewBean> w(List<StickerSnapshot> recents, List<StickerCategory> categories) {
        ArrayList arrayList = new ArrayList();
        if (!recents.isEmpty()) {
            arrayList.add(new lfl(w0h.j(R$string.watch_face_sticker_recent), true, false, 4, null));
            Iterator<T> it = recents.iterator();
            while (it.hasNext()) {
                arrayList.add(new afl((StickerSnapshot) it.next(), "recent"));
            }
        }
        if (categories.size() > 1) {
            categories = CollectionsKt.toMutableList((Collection) categories);
            StickerCategory stickerCategoryRemove = categories.remove(0);
            List<StickerSnapshot> listB = stickerCategoryRemove.b();
            if (listB == null) {
                arrayList.add(new lfl(stickerCategoryRemove.getCategoryName(), false, false, 4, null));
                arrayList.add(new jfl(w0h.j(R$string.watch_face_sticker_album_need_permission), true));
            } else if (listB.isEmpty()) {
                arrayList.add(new lfl(stickerCategoryRemove.getCategoryName(), false, true));
                arrayList.add(new jfl(w0h.j(R$string.watch_face_sticker_album_empty), false));
            } else {
                arrayList.add(new lfl(stickerCategoryRemove.getCategoryName(), false, true));
                Iterator<T> it2 = listB.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new afl((StickerSnapshot) it2.next(), stickerCategoryRemove.getCategoryName()));
                }
            }
        }
        for (StickerCategory stickerCategory : categories) {
            arrayList.add(new lfl(stickerCategory.getCategoryName(), false, false, 4, null));
            List<StickerSnapshot> listB2 = stickerCategory.b();
            if (listB2 != null) {
                Iterator<T> it3 = listB2.iterator();
                while (it3.hasNext()) {
                    arrayList.add(new afl((StickerSnapshot) it3.next(), stickerCategory.getCategoryName()));
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final StateFlow<StickerSnapshot> x() {
        return this.selectedSticker;
    }

    @NotNull
    public final Flow<b> y() {
        return this.uiEffect;
    }

    @NotNull
    public final StateFlow<List<JViewBean>> z() {
        return this.uiItems;
    }
}
