package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoFormatApi;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.PhotoFormatEditView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001eR\u0016\u0010'\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001eR\u0016\u0010)\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001cR\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010+R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010+¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/ije;", "Lcom/oplus/aiunit/vision/eje;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "k", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", CmcdData.STREAM_TYPE_LIVE, "(Landroid/os/Bundle;)V", "z", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;", "photoInfo", "t", "(Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;)V", "", "numSelectedPhotos", CmcdData.STREAMING_FORMAT_SS, "(I)V", "u", "r", "()I", "q", "x", "", "Z", "mSyncData", "I", "mCurrentFavoriteId", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;", "mPhotoType", "n", "mSource", "o", "mSupportMaxPhotoCount", TtmlNode.TAG_P, "mSavingPhoto", "", "Ljava/util/List;", "mDelPhotos", "mAddPhotos", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ije extends eje {
    public static final int t = 8;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean mSyncData;

    /* renamed from: l, reason: from kotlin metadata */
    public int mCurrentFavoriteId;

    /* renamed from: n, reason: from kotlin metadata */
    public int mSource;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean mSavingPhoto;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public LiveWatchFaceEditor.PhotoSupportType mPhotoType = LiveWatchFaceEditor.PhotoSupportType.SUPPORT_NONE;

    /* renamed from: o, reason: from kotlin metadata */
    public int mSupportMaxPhotoCount = 1;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final List<WatchFacesModel.PhotoInfo> mDelPhotos = new ArrayList();

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final List<WatchFacesModel.PhotoInfo> mAddPhotos = new ArrayList();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final Unit A(ije ijeVar, fje fjeVar, List list) {
        if (ijeVar.mSavingPhoto) {
            hnp.d("PhotoPreviewPresenter", "prepareData photo is saving,and not update list.");
            return Unit.INSTANCE;
        }
        fjeVar.e6(list);
        if (ijeVar.mSource == 1 && !tje.d()) {
            tje.i(true);
            ijeVar.s(list != null ? list.size() : 0);
        }
        return Unit.INSTANCE;
    }

    public static final Unit y(fje fjeVar, ije ijeVar, List photoInfos) {
        Intrinsics.checkNotNullParameter(photoInfos, "photoInfos");
        hnp.a("PhotoPreviewPresenter", "onAddPhotos " + photoInfos);
        fjeVar.V0(photoInfos);
        ijeVar.mAddPhotos.addAll(photoInfos);
        ijeVar.x();
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void k(@Nullable Intent intent) {
        if (intent != null) {
            this.mSyncData = oea.b(intent, "tag_is_sync_data", false);
            this.mCurrentFavoriteId = oea.e(intent, "tag_is_favorite_id", 0);
            this.mPhotoType = LiveWatchFaceEditor.PhotoSupportType.values()[oea.e(intent, "tag_photo_support_type", 0)];
            this.mSource = oea.e(intent, "tag_source", 0);
            this.mSupportMaxPhotoCount = PhotoFormatEditView.INSTANCE.a(this.mPhotoType);
            hnp.d("PhotoPreviewPresenter", "[initArguments] --> mSyncData " + this.mSyncData + " mCurrentFavoriteId " + this.mCurrentFavoriteId + " mPhotoType " + this.mPhotoType + " mSource " + this.mSource);
        }
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(@Nullable Bundle savedInstanceState) {
        z();
    }

    @Override // com.oplus.aiunit.vision.eje
    /* renamed from: q, reason: from getter */
    public int getMCurrentFavoriteId() {
        return this.mCurrentFavoriteId;
    }

    @Override // com.oplus.aiunit.vision.eje
    /* renamed from: r, reason: from getter */
    public int getMSupportMaxPhotoCount() {
        return this.mSupportMaxPhotoCount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.eje
    public void s(int numSelectedPhotos) {
        final fje fjeVarJ = j();
        if (fjeVarJ != 0) {
            PhotoFormatApi.a.c((BaseActivity) fjeVarJ, this.mCurrentFavoriteId, this.mPhotoType, numSelectedPhotos, new Function1() { // from class: com.oplus.aiunit.vision.hje
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ije.y(fjeVarJ, this, (List) obj);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.eje
    public void t(@NotNull WatchFacesModel.PhotoInfo photoInfo) {
        Intrinsics.checkNotNullParameter(photoInfo, "photoInfo");
        hnp.a("PhotoPreviewPresenter", "onDelPhoto " + photoInfo);
        this.mDelPhotos.add(photoInfo);
        x();
    }

    @Override // com.oplus.aiunit.vision.eje
    public void u() {
        this.mSavingPhoto = true;
        kje.a.f(this.mDelPhotos, this.mAddPhotos);
    }

    public final void x() {
        fje fjeVarJ = j();
        if (fjeVarJ != null) {
            fjeVarJ.s2();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void z() {
        final fje fjeVarJ = j();
        if (fjeVarJ != 0) {
            kje kjeVar = kje.a;
            kjeVar.b().observe((LifecycleOwner) fjeVarJ, new b(new Function1() { // from class: com.oplus.aiunit.vision.gje
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ije.A(this.i, fjeVarJ, (List) obj);
                }
            }));
            if (this.mSyncData) {
                return;
            }
            kjeVar.d((BaseActivity) fjeVarJ, this.mCurrentFavoriteId);
        }
    }
}
