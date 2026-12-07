package com.heytap.health.watch.watchface.business.flexible.bean;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.flexible.bean.AlbumPhotoBean;
import com.heytap.health.watch.watchface.utils.DeepCloneUtils;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.o30;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010!\n\u0002\b\t\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001b\u0010!\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u001bR2\u0010%\u001a\u0012\u0012\u0004\u0012\u00020#0\"j\b\u0012\u0004\u0012\u00020#`$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R2\u0010+\u001a\u0012\u0012\u0004\u0012\u00020#0\"j\b\u0012\u0004\u0012\u00020#`$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R\"\u0010.\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0014\u001a\u0004\b/\u0010\u0012\"\u0004\b0\u0010\u0017R\"\u00101\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u000f\"\u0004\b4\u00105R\"\u00106\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00102\u001a\u0004\b7\u0010\u000f\"\u0004\b8\u00105R\"\u00109\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00102\u001a\u0004\b:\u0010\u000f\"\u0004\b;\u00105R(\u0010=\u001a\b\u0012\u0004\u0012\u00020\r0<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumPhotoBean;", "Lcom/heytap/health/watch/watchface/business/flexible/bean/b;", "<init>", "()V", "bean", "", "copyFrom", "(Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumPhotoBean;)V", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "source", "I", "getSource", "setSource", "(I)V", "deviceSupportMemory", "Z", "getDeviceSupportMemory", "()Z", "setDeviceSupportMemory", "(Z)V", "phoneSupportMemory$delegate", "Lkotlin/Lazy;", "getPhoneSupportMemory", "phoneSupportMemory", "Ljava/util/ArrayList;", "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "Lkotlin/collections/ArrayList;", "photos", "Ljava/util/ArrayList;", "getPhotos", "()Ljava/util/ArrayList;", "setPhotos", "(Ljava/util/ArrayList;)V", "caches", "getCaches", "setCaches", "maxCount", "getMaxCount", "setMaxCount", "coverPath", "Ljava/lang/String;", "getCoverPath", "setCoverPath", "(Ljava/lang/String;)V", "name", "getName", "setName", "date", "getDate", "setDate", "", "allResource", "Ljava/util/List;", "getAllResource", "()Ljava/util/List;", "setAllResource", "(Ljava/util/List;)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class AlbumPhotoBean extends b {
    public static final int SOURCE_LIVEPHOTO = 2;
    public static final int SOURCE_MEMORY = 1;
    public static final int SOURCE_PHOTOS = 0;

    @NotNull
    private List<String> allResource;

    @NotNull
    private transient ArrayList<ImageItem> caches;

    @NotNull
    private String coverPath;

    @NotNull
    private String date;
    private boolean deviceSupportMemory;
    private int maxCount;

    @NotNull
    private String name;

    /* renamed from: phoneSupportMemory$delegate, reason: from kotlin metadata */
    @NotNull
    private final transient Lazy phoneSupportMemory;

    @NotNull
    private ArrayList<ImageItem> photos;
    private int source;
    public static final int $stable = 8;

    public AlbumPhotoBean() {
        super("tag_album_photo");
        this.deviceSupportMemory = true;
        this.phoneSupportMemory = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.q30
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AlbumPhotoBean.phoneSupportMemory_delegate$lambda$0());
            }
        });
        this.photos = new ArrayList<>();
        this.caches = new ArrayList<>();
        this.maxCount = -1;
        this.coverPath = "";
        this.name = "";
        this.date = "";
        this.allResource = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean phoneSupportMemory_delegate$lambda$0() {
        return o30.h(jf8.a()) != null;
    }

    public final void copyFrom(@NotNull AlbumPhotoBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.source = bean.source;
        ArrayList<ImageItem> arrayListB = DeepCloneUtils.b(bean.photos, ImageItem.class);
        Intrinsics.checkNotNullExpressionValue(arrayListB, "deepCopyList(...)");
        this.photos = arrayListB;
        this.coverPath = bean.coverPath;
        this.name = bean.name;
        this.date = bean.date;
        this.allResource = CollectionsKt.toMutableList((Collection) bean.allResource);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(AlbumPhotoBean.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.flexible.bean.AlbumPhotoBean");
        AlbumPhotoBean albumPhotoBean = (AlbumPhotoBean) other;
        return this.source == albumPhotoBean.source && Intrinsics.areEqual(this.photos, albumPhotoBean.photos) && Intrinsics.areEqual(this.coverPath, albumPhotoBean.coverPath) && Intrinsics.areEqual(this.name, albumPhotoBean.name) && Intrinsics.areEqual(this.date, albumPhotoBean.date) && Intrinsics.areEqual(this.allResource, albumPhotoBean.allResource);
    }

    @NotNull
    public final List<String> getAllResource() {
        return this.allResource;
    }

    @NotNull
    public final ArrayList<ImageItem> getCaches() {
        return this.caches;
    }

    @NotNull
    public final String getCoverPath() {
        return this.coverPath;
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    public final boolean getDeviceSupportMemory() {
        return this.deviceSupportMemory;
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean getPhoneSupportMemory() {
        return ((Boolean) this.phoneSupportMemory.getValue()).booleanValue();
    }

    @NotNull
    public final ArrayList<ImageItem> getPhotos() {
        return this.photos;
    }

    public final int getSource() {
        return this.source;
    }

    public int hashCode() {
        return (((((((((this.source * 31) + this.photos.hashCode()) * 31) + this.coverPath.hashCode()) * 31) + this.name.hashCode()) * 31) + this.date.hashCode()) * 31) + this.allResource.hashCode();
    }

    public final void setAllResource(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.allResource = list;
    }

    public final void setCaches(@NotNull ArrayList<ImageItem> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.caches = arrayList;
    }

    public final void setCoverPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverPath = str;
    }

    public final void setDate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.date = str;
    }

    public final void setDeviceSupportMemory(boolean z) {
        this.deviceSupportMemory = z;
    }

    public final void setMaxCount(int i) {
        this.maxCount = i;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setPhotos(@NotNull ArrayList<ImageItem> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.photos = arrayList;
    }

    public final void setSource(int i) {
        this.source = i;
    }

    @NotNull
    public String toString() {
        return "AlbumPhotoBean(source=" + this.source + ", photos=" + this.photos + ", allResource=" + this.allResource + ")";
    }
}
