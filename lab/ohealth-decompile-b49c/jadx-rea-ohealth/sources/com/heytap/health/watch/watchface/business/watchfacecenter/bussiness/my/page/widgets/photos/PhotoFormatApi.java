package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import com.heytap.health.base.base.BaseActivity;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.n4p;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062'\u0010\u000f\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\n0\t¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0010\u0010\u0011JA\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015¢\u0006\u0004\b\u0016\u0010\u0017JG\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00062\u0018\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0019\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoFormatApi;", "", "<init>", "()V", "Lcom/heytap/health/base/base/BaseActivity;", "activity", "", "favoriteId", "Lkotlin/Function1;", "", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;", "Lkotlin/ParameterName;", "name", "list", "", "onSuccess", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/base/base/BaseActivity;ILkotlin/jvm/functions/Function1;)V", "photoInfos", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;", "photoSupportType", "Lkotlin/Function0;", "b", "(Lcom/heytap/health/base/base/BaseActivity;ILjava/util/List;Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;Lkotlin/jvm/functions/Function0;)V", "numSelectedPhotos", "", "c", "(Lcom/heytap/health/base/base/BaseActivity;ILcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;ILkotlin/jvm/functions/Function1;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PhotoFormatApi {

    @NotNull
    public static final PhotoFormatApi a = new PhotoFormatApi();

    public final void a(@NotNull BaseActivity activity, int favoriteId, @NotNull Function1<? super List<WatchFacesModel.PhotoInfo>, Unit> onSuccess) {
        ValueStream<WatchFacesModel.PhotosStatus> syncedPhotos;
        Flow<WatchFacesModel.PhotosStatus> flow;
        Flow flowOnEach;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        WatchFacesModel watchFacesModelL = n4p.a.l();
        if (watchFacesModelL == null || (syncedPhotos = watchFacesModelL.getSyncedPhotos(favoriteId)) == null || (flow = syncedPhotos.toFlow()) == null || (flowOnEach = FlowKt.onEach(flow, new PhotoFormatApi$getSyncedPhotos$1(onSuccess, null))) == null) {
            return;
        }
        FlowKt.launchIn(flowOnEach, LifecycleOwnerKt.getLifecycleScope(activity));
    }

    public final void b(@NotNull BaseActivity activity, int favoriteId, @NotNull List<WatchFacesModel.PhotoInfo> photoInfos, @NotNull LiveWatchFaceEditor.PhotoSupportType photoSupportType, @NotNull Function0<Unit> onSuccess) {
        SingleValueStream<SuccessOrFailure> singleValueStreamSaveCombinedPhotos;
        Flow<SuccessOrFailure> flow;
        Flow flowOnEach;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(photoInfos, "photoInfos");
        Intrinsics.checkNotNullParameter(photoSupportType, "photoSupportType");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        hnp.a("PhotoOnFormatApi", "[saveCombinedPhotos] saveCombinedPhotos photoInfos " + photoInfos);
        WatchFacesModel watchFacesModelL = n4p.a.l();
        if (watchFacesModelL == null || (singleValueStreamSaveCombinedPhotos = watchFacesModelL.saveCombinedPhotos(favoriteId, photoInfos, photoSupportType)) == null || (flow = singleValueStreamSaveCombinedPhotos.toFlow()) == null || (flowOnEach = FlowKt.onEach(flow, new PhotoFormatApi$saveCombinedPhotos$1(onSuccess, null))) == null) {
            return;
        }
        FlowKt.launchIn(flowOnEach, LifecycleOwnerKt.getLifecycleScope(activity));
    }

    public final void c(@NotNull BaseActivity activity, int favoriteId, @NotNull LiveWatchFaceEditor.PhotoSupportType photoSupportType, int numSelectedPhotos, @NotNull Function1<? super List<WatchFacesModel.PhotoInfo>, Unit> onSuccess) {
        ValueStream<WatchFacesModel.PhotosStatus> valueStreamSelectPhotos;
        Flow<WatchFacesModel.PhotosStatus> flow;
        Flow flowOnEach;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(photoSupportType, "photoSupportType");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        WatchFacesModel watchFacesModelL = n4p.a.l();
        if (watchFacesModelL == null || (valueStreamSelectPhotos = watchFacesModelL.selectPhotos(favoriteId, photoSupportType, numSelectedPhotos + 22)) == null || (flow = valueStreamSelectPhotos.toFlow()) == null || (flowOnEach = FlowKt.onEach(flow, new PhotoFormatApi$selectPhotos$1(booleanRef, onSuccess, null))) == null) {
            return;
        }
        FlowKt.launchIn(flowOnEach, LifecycleOwnerKt.getLifecycleScope(activity));
    }
}
