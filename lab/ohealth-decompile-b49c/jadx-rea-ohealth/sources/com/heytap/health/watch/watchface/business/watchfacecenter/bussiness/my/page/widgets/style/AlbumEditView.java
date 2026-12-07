package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.panel.COUIListBottomSheetDialog;
import com.heytap.health.base.R$style;
import com.heytap.health.watch.watchface.R$array;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.edit.AlbumEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home.AlbumCustomItemAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.memory.AlbumWatchFaceMemory2Activity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.WidgetsEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.AlbumEditView;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.b40;
import com.oplus.aiunit.vision.bh0;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.if8;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.o30;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.pkp;
import com.oplus.aiunit.vision.rlp;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.ufl;
import com.oplus.aiunit.vision.vh6;
import com.oplus.aiunit.vision.xim;
import com.oplus.gallery.openapi.OpenApiConstants;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 b2\u00020\u00012\u00020\u0002:\u0001cB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0019\u0010\u001e\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010\u0013J\u0015\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\r¢\u0006\u0004\b%\u0010\u0013J\u0017\u0010'\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u00102R\u001b\u00106\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010+\u001a\u0004\b5\u00102R\u001b\u00109\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010+\u001a\u0004\b8\u0010-R\u001b\u0010<\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010+\u001a\u0004\b;\u0010-R\u001b\u0010?\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010+\u001a\u0004\b>\u0010-R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010+\u001a\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010+\u001a\u0004\bG\u0010HR\u001b\u0010L\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010+\u001a\u0004\bK\u0010-R\u001b\u0010O\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010+\u001a\u0004\bN\u00102R\u001b\u0010R\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010+\u001a\u0004\bQ\u0010-R\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006d"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/AlbumEditView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/album/page/home/AlbumCustomItemAdapter$a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isShow", "", ExifInterface.GPS_DIRECTION_TRUE, "(Z)V", "isSupportMemory", "setClickEvent", "Q", "()V", "isSelectedCustomAlbum", "w", "isCustomAlbum", "isHasImages", "U", "(ZZ)V", "isMemoryNoImages", ExifInterface.LONGITUDE_WEST, "Lcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;", "albumItem", "I", "(Lcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;)V", "v", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;", "activity", "setActivity", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;)V", "N", "position", "k0", "(I)V", "Landroid/view/View;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "getMAlbumItem", "()Landroid/view/View;", "mAlbumItem", "Landroid/widget/TextView;", "j", "getMAlbumName", "()Landroid/widget/TextView;", "mAlbumName", "k", "getMAlbumTitle", "mAlbumTitle", CmcdData.STREAM_TYPE_LIVE, "getMAlbumEdit", "mAlbumEdit", CmcdData.OBJECT_TYPE_MANIFEST, "getMTvMemoryNoPhotosToAdd", "mTvMemoryNoPhotosToAdd", "n", "getMVAlbumContent", "mVAlbumContent", "Landroidx/recyclerview/widget/RecyclerView;", "o", "getMRvCustomAlbumContent", "()Landroidx/recyclerview/widget/RecyclerView;", "mRvCustomAlbumContent", "Lcom/coui/appcompat/imageview/COUIRoundImageView;", TtmlNode.TAG_P, "getMMemoryAlbumCover", "()Lcom/coui/appcompat/imageview/COUIRoundImageView;", "mMemoryAlbumCover", "q", "getMMemoryAlbumCoverMask", "mMemoryAlbumCoverMask", "r", "getMTvAlbumTip", "mTvAlbumTip", CmcdData.STREAMING_FORMAT_SS, "getMIvDoNext", "mIvDoNext", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/album/page/home/AlbumCustomItemAdapter;", "t", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/album/page/home/AlbumCustomItemAdapter;", "mAlbumCustomItemAdapter", "u", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;", "mActivity", "Z", "mIsCustomAlbumType", "Lcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;", "mMemoryAlbumItem", "Lcom/oplus/aiunit/vision/b40;", "x", "Lcom/oplus/aiunit/vision/b40;", "mPhotoDataViewModel", "y", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class AlbumEditView extends ConstraintLayout implements AlbumCustomItemAdapter.a {
    public static final int z = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy mAlbumItem;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy mAlbumName;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy mAlbumTitle;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy mAlbumEdit;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy mTvMemoryNoPhotosToAdd;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy mVAlbumContent;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy mRvCustomAlbumContent;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy mMemoryAlbumCover;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy mMemoryAlbumCoverMask;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy mTvAlbumTip;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy mIvDoNext;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public AlbumCustomItemAdapter mAlbumCustomItemAdapter;

    /* renamed from: u, reason: from kotlin metadata */
    public WidgetsEditActivity mActivity;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean mIsCustomAlbumType;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public AlbumItem mMemoryAlbumItem;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public b40 mPhotoDataViewModel;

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
    public AlbumEditView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final TextView A(AlbumEditView albumEditView) {
        return (TextView) albumEditView.findViewById(R$id.tv_album_title);
    }

    public static final View B(AlbumEditView albumEditView) {
        return albumEditView.findViewById(R$id.iv_do_next);
    }

    public static final View C(AlbumEditView albumEditView) {
        return albumEditView.findViewById(R$id.view_mask);
    }

    public static final COUIRoundImageView D(AlbumEditView albumEditView) {
        return (COUIRoundImageView) albumEditView.findViewById(R$id.iv_memory_album_cover);
    }

    public static final RecyclerView E(AlbumEditView albumEditView) {
        return (RecyclerView) albumEditView.findViewById(R$id.rv_custom_album_content);
    }

    public static final TextView F(AlbumEditView albumEditView) {
        return (TextView) albumEditView.findViewById(R$id.tv_album_tip);
    }

    public static final View G(AlbumEditView albumEditView) {
        return albumEditView.findViewById(R$id.tv_add_memory);
    }

    public static final View H(AlbumEditView albumEditView) {
        return albumEditView.findViewById(R$id.cl_album_content);
    }

    private final void I(final AlbumItem albumItem) {
        WidgetsEditActivity widgetsEditActivity = this.mActivity;
        if (widgetsEditActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            widgetsEditActivity = null;
        }
        widgetsEditActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.l10
            @Override // java.lang.Runnable
            public final void run() {
                AlbumEditView.J(albumItem, this);
            }
        });
    }

    public static final void J(AlbumItem albumItem, AlbumEditView albumEditView) {
        if (albumItem != null) {
            WidgetsEditActivity widgetsEditActivity = albumEditView.mActivity;
            if (widgetsEditActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                widgetsEditActivity = null;
            }
            if8.c(widgetsEditActivity, albumItem.getCoverUriPath(), albumEditView.getMMemoryAlbumCover());
        }
    }

    public static final void K(boolean z2, AlbumEditView albumEditView, View view) {
        if (z2) {
            if (rlp.l().q()) {
                iin.e(albumEditView.getContext().getString(R$string.watch_face_album_operate_no_allow));
            } else {
                albumEditView.Q();
            }
        }
    }

    public static final void L(AlbumEditView albumEditView, View view) {
        if (rlp.l().q()) {
            iin.e(albumEditView.getContext().getString(R$string.watch_face_album_operate_no_allow));
        } else {
            albumEditView.w(albumEditView.mIsCustomAlbumType);
        }
    }

    public static final void M(AlbumEditView albumEditView, View view) {
        albumEditView.v();
    }

    public static final Unit O(AlbumEditView albumEditView, List list) {
        hnp.a("AlbumEditView", "CustomAlbum list " + list);
        AlbumCustomItemAdapter albumCustomItemAdapter = albumEditView.mAlbumCustomItemAdapter;
        if (albumCustomItemAdapter != null) {
            albumCustomItemAdapter.u(list);
            albumCustomItemAdapter.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    public static final Unit P(AlbumEditView albumEditView, AlbumItem albumItem) {
        hnp.a("AlbumEditView", "MemoryAlbum item " + albumItem + " mIsCustomAlbumType " + albumEditView.mIsCustomAlbumType);
        albumEditView.mMemoryAlbumItem = albumItem;
        if (!albumEditView.mIsCustomAlbumType) {
            albumEditView.W((albumItem != null ? albumItem.getKey() : null) == null, false);
        }
        albumEditView.I(albumItem);
        return Unit.INSTANCE;
    }

    public static final void R(final AlbumEditView albumEditView, DialogInterface dialogInterface, int i) {
        final boolean z2 = i == 0;
        WidgetsEditActivity widgetsEditActivity = albumEditView.mActivity;
        if (widgetsEditActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            widgetsEditActivity = null;
        }
        widgetsEditActivity.mb(z2, new Function0() { // from class: com.oplus.aiunit.vision.m10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AlbumEditView.S(this.i, z2);
            }
        });
        dialogInterface.dismiss();
    }

    public static final Unit S(AlbumEditView albumEditView, boolean z2) {
        ConfigHolder configHolderE;
        albumEditView.mIsCustomAlbumType = z2;
        u51 u51VarG = onp.l().g();
        if (u51VarG != null && (configHolderE = u51VarG.e()) != null) {
            configHolderE.setCurrentAlbum(z2 ? ConfigHolder.CUSTOM_ALBUM : "");
        }
        AlbumItem albumItem = albumEditView.mMemoryAlbumItem;
        albumEditView.U(z2, (albumItem != null ? albumItem.getKey() : null) != null);
        return Unit.INSTANCE;
    }

    private final void U(final boolean isCustomAlbum, boolean isHasImages) {
        hnp.a("AlbumEditView", "[showAlbumType] isSelectedCustomAlbum " + isCustomAlbum + " isHasImages " + isHasImages);
        final boolean z2 = (isCustomAlbum || isHasImages) ? false : true;
        WidgetsEditActivity widgetsEditActivity = this.mActivity;
        if (widgetsEditActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            widgetsEditActivity = null;
        }
        widgetsEditActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.n10
            @Override // java.lang.Runnable
            public final void run() {
                AlbumEditView.V(this.i, isCustomAlbum, z2);
            }
        });
    }

    public static final void V(AlbumEditView albumEditView, boolean z2, boolean z3) {
        albumEditView.getMTvAlbumTip().setText(z2 ? R$string.watch_face_album_custom_change_tips : R$string.watch_face_album_memory_change_tips);
        albumEditView.getMAlbumName().setText(albumEditView.getResources().getStringArray(R$array.watch_face_album_select_titles)[!z2 ? 1 : 0]);
        albumEditView.W(z3, z2);
    }

    private final View getMAlbumEdit() {
        Object value = this.mAlbumEdit.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final View getMAlbumItem() {
        Object value = this.mAlbumItem.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final TextView getMAlbumName() {
        Object value = this.mAlbumName.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getMAlbumTitle() {
        Object value = this.mAlbumTitle.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final View getMIvDoNext() {
        Object value = this.mIvDoNext.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final COUIRoundImageView getMMemoryAlbumCover() {
        Object value = this.mMemoryAlbumCover.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUIRoundImageView) value;
    }

    private final View getMMemoryAlbumCoverMask() {
        Object value = this.mMemoryAlbumCoverMask.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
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

    private final View getMTvMemoryNoPhotosToAdd() {
        Object value = this.mTvMemoryNoPhotosToAdd.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final View getMVAlbumContent() {
        Object value = this.mVAlbumContent.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final void setClickEvent(final boolean isSupportMemory) {
        getMAlbumItem().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.h10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlbumEditView.K(isSupportMemory, this, view);
            }
        });
        getMAlbumEdit().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.i10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlbumEditView.L(this.i, view);
            }
        });
        getMTvMemoryNoPhotosToAdd().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.j10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlbumEditView.M(this.i, view);
            }
        });
    }

    public static final View x(AlbumEditView albumEditView) {
        return albumEditView.findViewById(R$id.tv_album_edit);
    }

    public static final View y(AlbumEditView albumEditView) {
        return albumEditView.findViewById(R$id.ll_album);
    }

    public static final TextView z(AlbumEditView albumEditView) {
        return (TextView) albumEditView.findViewById(R$id.tv_album_name);
    }

    public final void N() {
        hnp.a("AlbumEditView", "setData...");
        u51 u51VarG = onp.l().g();
        WidgetsEditActivity widgetsEditActivity = null;
        if (u51VarG != null) {
            b40 b40Var = b40.a;
            WidgetsEditActivity widgetsEditActivity2 = this.mActivity;
            if (widgetsEditActivity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                widgetsEditActivity2 = null;
            }
            ufl uflVarN = u51VarG.n();
            Intrinsics.checkNotNullExpressionValue(uflVarN, "getStoreHelper(...)");
            b40Var.i(widgetsEditActivity2, uflVarN);
            WidgetsEditActivity widgetsEditActivity3 = this.mActivity;
            if (widgetsEditActivity3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                widgetsEditActivity3 = null;
            }
            ufl uflVarN2 = u51VarG.n();
            Intrinsics.checkNotNullExpressionValue(uflVarN2, "getStoreHelper(...)");
            b40Var.h(widgetsEditActivity3, uflVarN2);
            this.mIsCustomAlbumType = TextUtils.equals(u51VarG.e().getCurrentAlbum(), ConfigHolder.CUSTOM_ALBUM);
        } else {
            WidgetsEditActivity widgetsEditActivity4 = this.mActivity;
            if (widgetsEditActivity4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                widgetsEditActivity4 = null;
            }
            widgetsEditActivity4.finish();
        }
        a3a.g().q(24);
        WidgetsEditActivity widgetsEditActivity5 = this.mActivity;
        if (widgetsEditActivity5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            widgetsEditActivity5 = null;
        }
        boolean zF = o30.f(widgetsEditActivity5);
        T(zF);
        getMAlbumName().setText(getResources().getStringArray(R$array.watch_face_album_select_titles)[!this.mIsCustomAlbumType ? 1 : 0]);
        WidgetsEditActivity widgetsEditActivity6 = this.mActivity;
        if (widgetsEditActivity6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            widgetsEditActivity6 = null;
        }
        AlbumCustomItemAdapter albumCustomItemAdapter = new AlbumCustomItemAdapter(widgetsEditActivity6, null, true);
        albumCustomItemAdapter.setOnItemClickListener(this);
        this.mAlbumCustomItemAdapter = albumCustomItemAdapter;
        getMRvCustomAlbumContent().setItemAnimator(null);
        getMRvCustomAlbumContent().setAdapter(this.mAlbumCustomItemAdapter);
        setClickEvent(zF);
        if (this.mPhotoDataViewModel == null) {
            b40 b40Var2 = b40.a;
            LiveData<List<ImageItem>> liveDataJ = b40Var2.j();
            WidgetsEditActivity widgetsEditActivity7 = this.mActivity;
            if (widgetsEditActivity7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                widgetsEditActivity7 = null;
            }
            liveDataJ.observe(widgetsEditActivity7, new b(new Function1() { // from class: com.oplus.aiunit.vision.d10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AlbumEditView.O(this.i, (List) obj);
                }
            }));
            LiveData<AlbumItem> liveDataK = b40Var2.k();
            WidgetsEditActivity widgetsEditActivity8 = this.mActivity;
            if (widgetsEditActivity8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            } else {
                widgetsEditActivity = widgetsEditActivity8;
            }
            liveDataK.observe(widgetsEditActivity, new b(new Function1() { // from class: com.oplus.aiunit.vision.o10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AlbumEditView.P(this.i, (AlbumItem) obj);
                }
            }));
            this.mPhotoDataViewModel = b40Var2;
        }
    }

    public final void Q() {
        new COUIListBottomSheetDialog.Builder(getContext(), R$style.lib_base_AppTheme).setTitle(R$string.watch_face_album_from).setSingleChoiceItems(R$array.watch_face_album_select_titles, !this.mIsCustomAlbumType ? 1 : 0, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.k10
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AlbumEditView.R(this.i, dialogInterface, i);
            }
        }).createDialog().show();
    }

    public final void T(boolean isShow) {
        findViewById(R$id.tv_title).setVisibility(isShow ? 0 : 8);
        findViewById(R$id.ll_album).setVisibility(isShow ? 0 : 8);
        findViewById(R$id.view_bottom_line1).setVisibility(isShow ? 0 : 8);
    }

    public final void W(boolean isMemoryNoImages, boolean isSelectedCustomAlbum) {
        if (isMemoryNoImages) {
            getMVAlbumContent().setVisibility(8);
            getMTvMemoryNoPhotosToAdd().setVisibility(0);
            return;
        }
        getMVAlbumContent().setVisibility(0);
        getMTvMemoryNoPhotosToAdd().setVisibility(8);
        getMRvCustomAlbumContent().setVisibility(isSelectedCustomAlbum ? 0 : 8);
        getMMemoryAlbumCover().setVisibility(isSelectedCustomAlbum ? 8 : 0);
        getMMemoryAlbumCoverMask().setVisibility(isSelectedCustomAlbum ? 8 : 0);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.home.AlbumCustomItemAdapter.a
    public void k0(int position) {
        if (rlp.l().q()) {
            iin.e(getContext().getString(R$string.watch_face_album_operate_no_allow));
            return;
        }
        if (position == 0) {
            pkp pkpVarA = tkp.a(lo4.managerApi.getCurrentConnectId());
            if (!pkpVarA.isConnected()) {
                iin.e(getContext().getString(pkpVarA.b2()));
                return;
            }
            if (vh6.b()) {
                return;
            }
            WidgetsEditActivity widgetsEditActivity = this.mActivity;
            if (widgetsEditActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                widgetsEditActivity = null;
            }
            widgetsEditActivity.hb();
        }
    }

    public final void setActivity(@NotNull WidgetsEditActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mActivity = activity;
    }

    public final void v() {
        if (bh0.b(xim.C() ? OpenApiConstants.GALLERY_PACKAGE_NAME_ONEPLUS : OpenApiConstants.GALLERY_PACKAGE_NAME, getContext().getString(R$string.watch_face_album_memory_album))) {
            a3a.g().d();
            Intent intent = new Intent(getContext(), (Class<?>) AlbumWatchFaceMemory2Activity.class);
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).startActivityForResult(intent, 3);
        }
    }

    public final void w(boolean isSelectedCustomAlbum) {
        WidgetsEditActivity widgetsEditActivity = null;
        if (!isSelectedCustomAlbum) {
            WidgetsEditActivity widgetsEditActivity2 = this.mActivity;
            if (widgetsEditActivity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                widgetsEditActivity2 = null;
            }
            Intent intent = new Intent(widgetsEditActivity2, (Class<?>) AlbumWatchFaceMemory2Activity.class);
            WidgetsEditActivity widgetsEditActivity3 = this.mActivity;
            if (widgetsEditActivity3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            } else {
                widgetsEditActivity = widgetsEditActivity3;
            }
            widgetsEditActivity.startActivityForResult(intent, 3);
            return;
        }
        u51 u51VarG = onp.l().g();
        if (u51VarG != null) {
            a3a.g().d();
            a3a.g().l(AlbumSPUtil.m(getContext(), u51VarG.n()));
            WidgetsEditActivity widgetsEditActivity4 = this.mActivity;
            if (widgetsEditActivity4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                widgetsEditActivity4 = null;
            }
            Intent intentZa = AlbumEditActivity.za(widgetsEditActivity4, u51VarG.h(), 0);
            WidgetsEditActivity widgetsEditActivity5 = this.mActivity;
            if (widgetsEditActivity5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            } else {
                widgetsEditActivity = widgetsEditActivity5;
            }
            Intrinsics.checkNotNull(intentZa);
            widgetsEditActivity.startActivityForResult(intentZa, 4);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AlbumEditView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AlbumEditView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AlbumEditView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mAlbumItem = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.p10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AlbumEditView.y(this.i);
            }
        });
        this.mAlbumName = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.r10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AlbumEditView.z(this.i);
            }
        });
        this.mAlbumTitle = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.s10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AlbumEditView.A(this.i);
            }
        });
        this.mAlbumEdit = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.t10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AlbumEditView.x(this.i);
            }
        });
        this.mTvMemoryNoPhotosToAdd = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.u10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AlbumEditView.G(this.i);
            }
        });
        this.mVAlbumContent = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.v10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AlbumEditView.H(this.i);
            }
        });
        this.mRvCustomAlbumContent = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.w10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AlbumEditView.E(this.i);
            }
        });
        this.mMemoryAlbumCover = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.e10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AlbumEditView.D(this.i);
            }
        });
        this.mMemoryAlbumCoverMask = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.f10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AlbumEditView.C(this.i);
            }
        });
        this.mTvAlbumTip = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.g10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AlbumEditView.F(this.i);
            }
        });
        this.mIvDoNext = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.q10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AlbumEditView.B(this.i);
            }
        });
        this.mIsCustomAlbumType = true;
        LayoutInflater.from(context).inflate(R$layout.watch_face_album_view_layout, (ViewGroup) this, true);
    }
}
