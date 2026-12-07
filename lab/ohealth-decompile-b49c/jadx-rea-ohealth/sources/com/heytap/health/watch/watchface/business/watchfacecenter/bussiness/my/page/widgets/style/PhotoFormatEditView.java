package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$plurals;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.WidgetsEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoFormatApi;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoFormatPreviewActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoItemAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.PhotoFormatEditView;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.kje;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pkp;
import com.oplus.aiunit.vision.tje;
import com.oplus.aiunit.vision.tkp;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 92\u00020\u00012\u00020\u0002:\u0001:B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"R\u001b\u0010&\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001dR\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/PhotoFormatEditView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoItemAdapter$b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;", "activity", "", "setActivity", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;)V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;", "photoType", "setData", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;)V", "position", "k0", "(I)V", CmcdData.STREAMING_FORMAT_HLS, "()V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "getMAlbumEdit", "()Landroid/widget/TextView;", "mAlbumEdit", "Landroidx/recyclerview/widget/RecyclerView;", "j", "getMRvCustomAlbumContent", "()Landroidx/recyclerview/widget/RecyclerView;", "mRvCustomAlbumContent", "k", "getMTvAlbumTip", "mTvAlbumTip", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoItemAdapter;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoItemAdapter;", "mPhotoItemAdapter", "Lcom/oplus/aiunit/vision/kje;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/kje;", "mPhotoDataViewModel", "n", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;", "mPhotoType", "o", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;", "mActivity", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", TtmlNode.TAG_P, "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "mCurrentFavoriteWatchFace", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PhotoFormatEditView extends ConstraintLayout implements PhotoItemAdapter.b {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int r = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy mAlbumEdit;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy mRvCustomAlbumContent;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy mTvAlbumTip;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public PhotoItemAdapter mPhotoItemAdapter;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public kje mPhotoDataViewModel;

    /* renamed from: n, reason: from kotlin metadata */
    public LiveWatchFaceEditor.PhotoSupportType mPhotoType;

    /* renamed from: o, reason: from kotlin metadata */
    public WidgetsEditActivity mActivity;

    /* renamed from: p, reason: from kotlin metadata */
    public FavoriteWatchFace mCurrentFavoriteWatchFace;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/PhotoFormatEditView$a;", "", "<init>", "()V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;", "photoType", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;)I", "", "TAG", "Ljava/lang/String;", "PHOTO_MAX_COUNT", "I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.PhotoFormatEditView$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final int a(@NotNull LiveWatchFaceEditor.PhotoSupportType photoType) {
            Intrinsics.checkNotNullParameter(photoType, "photoType");
            return photoType == LiveWatchFaceEditor.PhotoSupportType.SUPPORT_SINGLE ? 1 : 8;
        }

        public Companion() {
        }
    }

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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoFormatEditView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final TextView getMAlbumEdit() {
        Object value = this.mAlbumEdit.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final RecyclerView getMRvCustomAlbumContent() {
        Object value = this.mRvCustomAlbumContent.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    private final TextView getMTvAlbumTip() {
        Object value = this.mTvAlbumTip.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public static final Unit i(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        kje.a.g(it);
        return Unit.INSTANCE;
    }

    public static final TextView j(PhotoFormatEditView photoFormatEditView) {
        return (TextView) photoFormatEditView.findViewById(R$id.tv_album_edit);
    }

    public static final RecyclerView k(PhotoFormatEditView photoFormatEditView) {
        return (RecyclerView) photoFormatEditView.findViewById(R$id.rv_custom_album_content);
    }

    public static final TextView l(PhotoFormatEditView photoFormatEditView) {
        return (TextView) photoFormatEditView.findViewById(R$id.tv_album_tip);
    }

    public static final void m(PhotoFormatEditView photoFormatEditView, View view) {
        PhotoFormatPreviewActivity.Companion companion = PhotoFormatPreviewActivity.INSTANCE;
        FavoriteWatchFace favoriteWatchFace = photoFormatEditView.mCurrentFavoriteWatchFace;
        LiveWatchFaceEditor.PhotoSupportType photoSupportType = null;
        if (favoriteWatchFace == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurrentFavoriteWatchFace");
            favoriteWatchFace = null;
        }
        int favoriteId = favoriteWatchFace.getFavoriteId();
        LiveWatchFaceEditor.PhotoSupportType photoSupportType2 = photoFormatEditView.mPhotoType;
        if (photoSupportType2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPhotoType");
        } else {
            photoSupportType = photoSupportType2;
        }
        companion.a(0, true, favoriteId, photoSupportType);
    }

    public static final Unit n(PhotoFormatEditView photoFormatEditView, List list) {
        PhotoItemAdapter photoItemAdapter = photoFormatEditView.mPhotoItemAdapter;
        if (photoItemAdapter != null) {
            photoItemAdapter.w(list);
            photoItemAdapter.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    public final void h() {
        FavoriteWatchFace favoriteWatchFace = this.mCurrentFavoriteWatchFace;
        LiveWatchFaceEditor.PhotoSupportType photoSupportType = null;
        if (favoriteWatchFace == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurrentFavoriteWatchFace");
            favoriteWatchFace = null;
        }
        hnp.a("PhotoEditView", "[onItemClickListener] currentFavoriteWatchFace " + favoriteWatchFace);
        FavoriteWatchFace favoriteWatchFace2 = this.mCurrentFavoriteWatchFace;
        if (favoriteWatchFace2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurrentFavoriteWatchFace");
            favoriteWatchFace2 = null;
        }
        int favoriteId = favoriteWatchFace2.getFavoriteId();
        if (tje.a()) {
            PhotoFormatPreviewActivity.Companion companion = PhotoFormatPreviewActivity.INSTANCE;
            LiveWatchFaceEditor.PhotoSupportType photoSupportType2 = this.mPhotoType;
            if (photoSupportType2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPhotoType");
            } else {
                photoSupportType = photoSupportType2;
            }
            companion.a(0, true, favoriteId, photoSupportType);
            return;
        }
        tje.g(true);
        PhotoFormatApi photoFormatApi = PhotoFormatApi.a;
        WidgetsEditActivity widgetsEditActivity = this.mActivity;
        if (widgetsEditActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            widgetsEditActivity = null;
        }
        LiveWatchFaceEditor.PhotoSupportType photoSupportType3 = this.mPhotoType;
        if (photoSupportType3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPhotoType");
            photoSupportType3 = null;
        }
        PhotoItemAdapter photoItemAdapter = this.mPhotoItemAdapter;
        photoFormatApi.c(widgetsEditActivity, favoriteId, photoSupportType3, photoItemAdapter != null ? photoItemAdapter.getJ() : 0, new Function1() { // from class: com.oplus.aiunit.vision.zie
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhotoFormatEditView.i((List) obj);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoItemAdapter.b
    public void k0(int position) {
        hnp.a("PhotoEditView", "[onItemClickListener] position " + position);
        if (position == 0) {
            pkp pkpVarA = tkp.a(lo4.managerApi.getCurrentConnectId());
            if (pkpVarA.isConnected()) {
                h();
            } else {
                iin.e(getContext().getString(pkpVarA.b2()));
            }
        }
    }

    public final void setActivity(@NotNull WidgetsEditActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mActivity = activity;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setData(@NotNull LiveWatchFaceEditor.PhotoSupportType photoType) {
        Intrinsics.checkNotNullParameter(photoType, "photoType");
        hnp.a("PhotoEditView", "setData " + photoType);
        if (this.mPhotoItemAdapter == null) {
            PhotoItemAdapter photoItemAdapter = new PhotoItemAdapter();
            photoItemAdapter.setOnItemClickListener(this);
            this.mPhotoItemAdapter = photoItemAdapter;
            getMRvCustomAlbumContent().setAdapter(this.mPhotoItemAdapter);
        }
        this.mPhotoType = photoType;
        int iA = INSTANCE.a(photoType);
        getMTvAlbumTip().setText(getResources().getQuantityString(R$plurals.watch_face_album_num_tip, iA, Integer.valueOf(iA)));
        WidgetsEditActivity widgetsEditActivity = this.mActivity;
        FavoriteWatchFace favoriteWatchFace = null;
        if (widgetsEditActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            widgetsEditActivity = null;
        }
        FavoriteWatchFace favoriteWatchFaceRa = widgetsEditActivity.Ra();
        Intrinsics.checkNotNull(favoriteWatchFaceRa);
        this.mCurrentFavoriteWatchFace = favoriteWatchFaceRa;
        getMAlbumEdit().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.xie
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoFormatEditView.m(this.i, view);
            }
        });
        if (this.mPhotoDataViewModel == null) {
            kje kjeVar = kje.a;
            LiveData<List<WatchFacesModel.PhotoInfo>> liveDataB = kjeVar.b();
            WidgetsEditActivity widgetsEditActivity2 = this.mActivity;
            if (widgetsEditActivity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                widgetsEditActivity2 = null;
            }
            liveDataB.observe(widgetsEditActivity2, new b(new Function1() { // from class: com.oplus.aiunit.vision.yie
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PhotoFormatEditView.n(this.i, (List) obj);
                }
            }));
            WidgetsEditActivity widgetsEditActivity3 = this.mActivity;
            if (widgetsEditActivity3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                widgetsEditActivity3 = null;
            }
            if (!widgetsEditActivity3.Xa()) {
                WidgetsEditActivity widgetsEditActivity4 = this.mActivity;
                if (widgetsEditActivity4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                    widgetsEditActivity4 = null;
                }
                FavoriteWatchFace favoriteWatchFace2 = this.mCurrentFavoriteWatchFace;
                if (favoriteWatchFace2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCurrentFavoriteWatchFace");
                } else {
                    favoriteWatchFace = favoriteWatchFace2;
                }
                kjeVar.d(widgetsEditActivity4, favoriteWatchFace.getFavoriteId());
            }
            this.mPhotoDataViewModel = kjeVar;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoFormatEditView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PhotoFormatEditView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoFormatEditView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mAlbumEdit = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.uie
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhotoFormatEditView.j(this.i);
            }
        });
        this.mRvCustomAlbumContent = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vie
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhotoFormatEditView.k(this.i);
            }
        });
        this.mTvAlbumTip = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wie
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhotoFormatEditView.l(this.i);
            }
        });
        LayoutInflater.from(context).inflate(R$layout.watch_face_photo_format_support_layout, (ViewGroup) this, true);
    }
}
