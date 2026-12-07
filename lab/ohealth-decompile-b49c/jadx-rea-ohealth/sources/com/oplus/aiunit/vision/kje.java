package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoFormatApi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0012\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0003R\"\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R%\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00160\u001a8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/kje;", "", "<init>", "()V", "Lcom/heytap/health/base/base/BaseActivity;", "activity", "", "favoriteId", "", "d", "(Lcom/heytap/health/base/base/BaseActivity;I)V", "", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;", "photoInfos", "g", "(Ljava/util/List;)V", "delPhotoInfos", "addPhotoInfos", "f", "(Ljava/util/List;Ljava/util/List;)V", "c", "Landroidx/lifecycle/MutableLiveData;", "", "b", "Landroidx/lifecycle/MutableLiveData;", "_photoInfoLiveData", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "sharedData", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class kje {

    @NotNull
    public static final kje a = new kje();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final MutableLiveData<List<WatchFacesModel.PhotoInfo>> _photoInfoLiveData;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final LiveData<List<WatchFacesModel.PhotoInfo>> sharedData;
    public static final int d;

    static {
        MutableLiveData<List<WatchFacesModel.PhotoInfo>> mutableLiveData = new MutableLiveData<>();
        _photoInfoLiveData = mutableLiveData;
        sharedData = mutableLiveData;
        d = 8;
    }

    public static final Unit e(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        _photoInfoLiveData.postValue(list);
        return Unit.INSTANCE;
    }

    @NotNull
    public final LiveData<List<WatchFacesModel.PhotoInfo>> b() {
        return sharedData;
    }

    public final void c() {
        hnp.a("PhotoDataViewModel", "onCleared");
        List<WatchFacesModel.PhotoInfo> value = _photoInfoLiveData.getValue();
        if (value != null) {
            value.clear();
        }
        List<WatchFacesModel.PhotoInfo> value2 = sharedData.getValue();
        if (value2 != null) {
            value2.clear();
        }
    }

    public final void d(@NotNull BaseActivity activity, int favoriteId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        PhotoFormatApi.a.a(activity, favoriteId, new Function1() { // from class: com.oplus.aiunit.vision.jje
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kje.e((List) obj);
            }
        });
    }

    public final void f(@NotNull List<WatchFacesModel.PhotoInfo> delPhotoInfos, @NotNull List<WatchFacesModel.PhotoInfo> addPhotoInfos) {
        Intrinsics.checkNotNullParameter(delPhotoInfos, "delPhotoInfos");
        Intrinsics.checkNotNullParameter(addPhotoInfos, "addPhotoInfos");
        ArrayList arrayList = new ArrayList();
        List<WatchFacesModel.PhotoInfo> value = sharedData.getValue();
        if (value != null) {
            arrayList.addAll(value);
        }
        arrayList.addAll(addPhotoInfos);
        arrayList.removeAll(delPhotoInfos);
        _photoInfoLiveData.postValue(arrayList);
    }

    public final void g(@NotNull List<WatchFacesModel.PhotoInfo> photoInfos) {
        Intrinsics.checkNotNullParameter(photoInfos, "photoInfos");
        ArrayList arrayList = new ArrayList();
        List<WatchFacesModel.PhotoInfo> value = sharedData.getValue();
        if (value != null) {
            arrayList.addAll(value);
        }
        arrayList.addAll(photoInfos);
        _photoInfoLiveData.postValue(arrayList);
    }
}
