package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0003R\"\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR%\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00180\u001c8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u001f\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u001c8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\"\u0010\u001f¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/b40;", "", "<init>", "()V", "Lcom/heytap/health/base/base/BaseActivity;", "activity", "Lcom/oplus/aiunit/vision/ufl;", "storeHelper", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/base/base/BaseActivity;Lcom/oplus/aiunit/vision/ufl;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "item", "c", "(Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;)V", "Lcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;", "d", "(Lcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;)V", "", "e", "(Ljava/util/List;)V", CmcdData.STREAM_TYPE_LIVE, "Landroidx/lifecycle/MutableLiveData;", "", "b", "Landroidx/lifecycle/MutableLiveData;", "_customPhotosLiveData", "Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/LiveData;", "j", "()Landroidx/lifecycle/LiveData;", "sharedCustomPhotosData", "_memoryPhotosLiveData", "k", "sharedMemoryPhotosData", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlbumPhotoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumPhotoViewModel.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/album/AlbumPhotoViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
/* loaded from: classes2.dex */
public final class b40 {

    @NotNull
    public static final b40 a = new b40();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final MutableLiveData<List<ImageItem>> _customPhotosLiveData;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final LiveData<List<ImageItem>> sharedCustomPhotosData;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final MutableLiveData<AlbumItem> _memoryPhotosLiveData;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final LiveData<AlbumItem> sharedMemoryPhotosData;
    public static final int f;

    static {
        MutableLiveData<List<ImageItem>> mutableLiveData = new MutableLiveData<>();
        _customPhotosLiveData = mutableLiveData;
        sharedCustomPhotosData = mutableLiveData;
        MutableLiveData<AlbumItem> mutableLiveData2 = new MutableLiveData<>();
        _memoryPhotosLiveData = mutableLiveData2;
        sharedMemoryPhotosData = mutableLiveData2;
        f = 8;
    }

    public static final boolean f(List list, ImageItem photo) {
        Object next;
        Intrinsics.checkNotNullParameter(photo, "photo");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((ImageItem) next).mUriPath, photo.mUriPath)) {
                break;
            }
        }
        return next != null;
    }

    public static final boolean g(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public final void c(@NotNull ImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        List<ImageItem> value = sharedCustomPhotosData.getValue();
        if (value != null) {
            if (value.contains(item)) {
                value.remove(item);
            }
            value.add(item);
        }
        _customPhotosLiveData.postValue(value);
    }

    public final void d(@NotNull AlbumItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        hnp.a("AlbumPhotoViewModel", "addMemoryPhoto item " + item);
        AlbumItem value = sharedMemoryPhotosData.getValue();
        if (value != null) {
            value.setId(item.getId());
            value.setCoverPath(item.getCoverPath());
            value.setCoverUriPath(item.getCoverUriPath());
            value.setName(item.getName());
            value.setKey(item.getKey());
            value.setDate(item.getDate());
        }
        _memoryPhotosLiveData.postValue(value);
    }

    public final void e(@NotNull final List<? extends ImageItem> item) {
        Intrinsics.checkNotNullParameter(item, "item");
        List<ImageItem> value = sharedCustomPhotosData.getValue();
        if (value != null) {
            final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.z30
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(b40.f(item, (ImageItem) obj));
                }
            };
            value.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.a40
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return b40.g(function1, obj);
                }
            });
        }
        _customPhotosLiveData.postValue(value);
    }

    public final void h(@NotNull BaseActivity activity, @NotNull ufl storeHelper) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(storeHelper, "storeHelper");
        _customPhotosLiveData.postValue(AlbumSPUtil.m(activity, storeHelper));
    }

    public final void i(@NotNull BaseActivity activity, @NotNull ufl storeHelper) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(storeHelper, "storeHelper");
        _memoryPhotosLiveData.postValue(AlbumSPUtil.q(activity, storeHelper));
    }

    @NotNull
    public final LiveData<List<ImageItem>> j() {
        return sharedCustomPhotosData;
    }

    @NotNull
    public final LiveData<AlbumItem> k() {
        return sharedMemoryPhotosData;
    }

    public final void l() {
        hnp.a("AlbumPhotoViewModel", "onCleared");
        List<ImageItem> value = _customPhotosLiveData.getValue();
        if (value != null) {
            value.clear();
        }
        List<ImageItem> value2 = sharedCustomPhotosData.getValue();
        if (value2 != null) {
            value2.clear();
        }
    }
}
