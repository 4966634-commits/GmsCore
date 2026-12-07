package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$menu;
import com.heytap.health.watch.watchface.R$plurals;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.main.util.GirdItemDecoration;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.WidgetsEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoFormatPreviewActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoPreviewAdapter;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.eje;
import com.oplus.aiunit.vision.fje;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ije;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vd8;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/watch_face/main/PhotoFormatPreviewActivity")
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 O2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u00042\u00020\u0005:\u0001PB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\n2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010\u0007J\u0017\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u001fH\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\n2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0016¢\u0006\u0004\b,\u0010\"J\u000f\u0010-\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010\u0007J\u0017\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020'H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\b1\u0010\u0007J\u0017\u00104\u001a\u00020\n2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\nH\u0002¢\u0006\u0004\b6\u0010\u0007R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u00109\u001a\u0004\b?\u0010@R\u001b\u0010D\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u00109\u001a\u0004\bC\u0010\u000fR\u0018\u0010G\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoFormatPreviewActivity;", "Lcom/heytap/health/watch/watchface/base/BaseWatchFaceActivity;", "Lcom/oplus/aiunit/vision/fje;", "Lcom/oplus/aiunit/vision/eje;", "Landroid/view/View$OnClickListener;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoPreviewAdapter$a;", "<init>", "()V", "", "isVisible", "", "La", "(Z)V", "Landroid/view/View;", "oa", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "ta", "(Landroid/os/Bundle;)V", "Ea", "()Lcom/oplus/aiunit/vision/eje;", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", "Lcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;", "photoInfos", "e6", "(Ljava/util/List;)V", "s2", "v", "onClick", "(Landroid/view/View;)V", "", "position", "photoInfo", "U8", "(ILcom/google/android/libraries/wear/companion/watchfaces/model/WatchFacesModel$PhotoInfo;)Z", "V0", "Ka", DataCollection.COUNT, "Ia", "(I)V", "Na", "Landroid/content/Context;", "context", "Aa", "(Landroid/content/Context;)V", "Ma", "Lcom/coui/appcompat/button/COUIButton;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Lazy;", "Ba", "()Lcom/coui/appcompat/button/COUIButton;", "mAddBtn", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.OBJECT_TYPE_MANIFEST, "Da", "()Landroidx/recyclerview/widget/RecyclerView;", "mRvContent", "n", "Ca", "mLayoutException", "o", "Landroid/view/MenuItem;", "mMenuItemSave", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoPreviewAdapter;", TtmlNode.TAG_P, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoPreviewAdapter;", "mPhotoPreviewAdapter", "q", "Z", "mMenuEnable", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class PhotoFormatPreviewActivity extends BaseWatchFaceActivity<fje, eje> implements fje, View.OnClickListener, PhotoPreviewAdapter.a {

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int s = 8;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy mAddBtn = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.aje
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhotoFormatPreviewActivity.Fa(this.i);
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy mRvContent = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bje
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhotoFormatPreviewActivity.Ha(this.i);
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy mLayoutException = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cje
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhotoFormatPreviewActivity.Ga(this.i);
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public MenuItem mMenuItemSave;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public PhotoPreviewAdapter mPhotoPreviewAdapter;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean mMenuEnable;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoFormatPreviewActivity$a;", "", "<init>", "()V", "", "source", "", "isSyncData", "favoriteId", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;", "photoSupportType", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IZILcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;)V", "", "TAG_SYNCED_DATA", "Ljava/lang/String;", "TAG_FAVORITE_ID", "TAG_PHOTO_SUPPORT_TYPE", "TAG_SOURCE", "SOURCE_FROM_PHONE", "I", "SOURCE_FROM_WATCH", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoFormatPreviewActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(int source, boolean isSyncData, int favoriteId, @NotNull LiveWatchFaceEditor.PhotoSupportType photoSupportType) {
            Intrinsics.checkNotNullParameter(photoSupportType, "photoSupportType");
            u1.c().a("/watch_face/main/PhotoFormatPreviewActivity").withBoolean("tag_is_sync_data", isSyncData).withInt("tag_is_favorite_id", favoriteId).withInt("tag_source", source).withInt("tag_photo_support_type", photoSupportType.ordinal()).navigation();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/photos/PhotoFormatPreviewActivity$b", "Lcom/heytap/health/watch/watchface/business/main/util/GirdItemDecoration$b;", "Landroid/graphics/Rect;", "outRect", "", "position", "spanCount", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Rect;II)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements GirdItemDecoration.b {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // com.heytap.health.watch.watchface.business.main.util.GirdItemDecoration.b
        public void a(Rect outRect, int position, int spanCount) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            if (position / spanCount == 0) {
                outRect.top = this.a;
            }
        }
    }

    public static final COUIButton Fa(PhotoFormatPreviewActivity photoFormatPreviewActivity) {
        return (COUIButton) photoFormatPreviewActivity.findViewById(R$id.btn_add);
    }

    public static final View Ga(PhotoFormatPreviewActivity photoFormatPreviewActivity) {
        return photoFormatPreviewActivity.findViewById(R$id.layout_exception);
    }

    public static final RecyclerView Ha(PhotoFormatPreviewActivity photoFormatPreviewActivity) {
        return (RecyclerView) photoFormatPreviewActivity.findViewById(R$id.recyclerview);
    }

    public static final void Ja(PhotoFormatPreviewActivity photoFormatPreviewActivity, int i) {
        COUIToolbar cOUIToolbar = photoFormatPreviewActivity.mToolbar;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = photoFormatPreviewActivity.getString(R$string.watch_face_photo_select_count_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        cOUIToolbar.setTitle(str);
    }

    private final void La(boolean isVisible) {
        Da().setVisibility(isVisible ? 0 : 8);
        Ca().setVisibility(isVisible ? 8 : 0);
    }

    public final void Aa(Context context) {
        Object next;
        if (bt.j().b(WidgetsEditActivity.class)) {
            return;
        }
        List<BaseWatchFaceBean> listI = onp.l().i();
        Intrinsics.checkNotNullExpressionValue(listI, "getCurrentFavorites(...)");
        Iterator<T> it = listI.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            BaseWatchFaceBean baseWatchFaceBean = (BaseWatchFaceBean) next;
            if (baseWatchFaceBean.getCompanionWatchFace() instanceof FavoriteWatchFace) {
                WatchFace companionWatchFace = baseWatchFaceBean.getCompanionWatchFace();
                Intrinsics.checkNotNull(companionWatchFace, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace");
                int favoriteId = ((FavoriteWatchFace) companionWatchFace).getFavoriteId();
                P p = this.k;
                Intrinsics.checkNotNull(p);
                if (favoriteId == ((eje) p).getMCurrentFavoriteId()) {
                    break;
                }
            }
        }
        BaseWatchFaceBean baseWatchFaceBean2 = (BaseWatchFaceBean) next;
        if (baseWatchFaceBean2 != null) {
            WidgetsEditActivity.Companion aVar = WidgetsEditActivity.INSTANCE;
            String wfName = baseWatchFaceBean2.getWfName();
            Intrinsics.checkNotNullExpressionValue(wfName, "getWfName(...)");
            String wfUnique = baseWatchFaceBean2.getWfUnique();
            Intrinsics.checkNotNullExpressionValue(wfUnique, "getWfUnique(...)");
            aVar.b(context, wfName, wfUnique, true);
        }
    }

    public final COUIButton Ba() {
        Object value = this.mAddBtn.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUIButton) value;
    }

    public final View Ca() {
        Object value = this.mLayoutException.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final RecyclerView Da() {
        Object value = this.mRvContent.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    @NotNull
    /* renamed from: Ea, reason: merged with bridge method [inline-methods] */
    public eje sa() {
        return new ije();
    }

    public final void Ia(final int count) {
        this.mToolbar.post(new Runnable() { // from class: com.oplus.aiunit.vision.dje
            @Override // java.lang.Runnable
            public final void run() {
                PhotoFormatPreviewActivity.Ja(this.i, count);
            }
        });
    }

    public final void Ka() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        initToolbar(cOUIToolbar, true);
        P p = this.k;
        Intrinsics.checkNotNull(p);
        int iR = ((eje) p).getMSupportMaxPhotoCount();
        this.mToolbar.setSubtitle(getResources().getQuantityString(R$plurals.watch_face_album_num_tip, iR, Integer.valueOf(iR)));
    }

    public final void Ma() {
        COUIButton cOUIButtonBa = Ba();
        PhotoPreviewAdapter photoPreviewAdapter = this.mPhotoPreviewAdapter;
        Intrinsics.checkNotNull(photoPreviewAdapter);
        int size = photoPreviewAdapter.v().size();
        P p = this.k;
        Intrinsics.checkNotNull(p);
        cOUIButtonBa.setEnabled(size < ((eje) p).getMSupportMaxPhotoCount());
    }

    public final void Na() {
        List<WatchFacesModel.PhotoInfo> listW;
        PhotoPreviewAdapter photoPreviewAdapter = this.mPhotoPreviewAdapter;
        int size = (photoPreviewAdapter == null || (listW = photoPreviewAdapter.w()) == null) ? 0 : listW.size();
        boolean z = size != 0;
        this.mMenuEnable = z;
        MenuItem menuItem = this.mMenuItemSave;
        if (menuItem != null) {
            menuItem.setEnabled(z);
        }
        La(size != 0);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoPreviewAdapter.a
    public boolean U8(int position, @NotNull WatchFacesModel.PhotoInfo photoInfo) {
        Intrinsics.checkNotNullParameter(photoInfo, "photoInfo");
        eje ejeVar = (eje) this.k;
        if (ejeVar != null) {
            ejeVar.t(photoInfo);
        }
        PhotoPreviewAdapter photoPreviewAdapter = this.mPhotoPreviewAdapter;
        if (photoPreviewAdapter != null) {
            photoPreviewAdapter.B(photoInfo);
        }
        Ma();
        return true;
    }

    @Override // com.oplus.aiunit.vision.fje
    public void V0(@Nullable List<WatchFacesModel.PhotoInfo> photoInfos) {
        PhotoPreviewAdapter photoPreviewAdapter = this.mPhotoPreviewAdapter;
        if (photoPreviewAdapter != null) {
            photoPreviewAdapter.u(photoInfos);
        }
        Ma();
    }

    @Override // com.oplus.aiunit.vision.fje
    public void e6(@Nullable List<WatchFacesModel.PhotoInfo> photoInfos) {
        String TAG = this.i;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        hnp.a(TAG, "[onGetRecords] photoInfos " + photoInfos);
        int size = photoInfos != null ? photoInfos.size() : 0;
        Ia(size);
        La(size != 0);
        PhotoPreviewAdapter photoPreviewAdapter = this.mPhotoPreviewAdapter;
        Intrinsics.checkNotNull(photoPreviewAdapter);
        photoPreviewAdapter.C(photoInfos);
        Ma();
        Na();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    @NotNull
    public View oa() {
        View viewInflate = View.inflate(this, R$layout.watch_face_activity_photo_format_preview, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        eje ejeVar;
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getId() != R$id.btn_add || (ejeVar = (eje) this.k) == null) {
            return;
        }
        PhotoPreviewAdapter photoPreviewAdapter = this.mPhotoPreviewAdapter;
        Intrinsics.checkNotNull(photoPreviewAdapter);
        ejeVar.s(photoPreviewAdapter.getJ());
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.watch_face_photo_format_edit_menu_save, menu);
        MenuItem menuItemFindItem = menu.findItem(R$id.menu_save);
        menuItemFindItem.setEnabled(this.mMenuEnable);
        this.mMenuItemSave = menuItemFindItem;
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        if (item.getItemId() == R$id.menu_save) {
            if (ph6.c()) {
                return true;
            }
            eje ejeVar = (eje) this.k;
            if (ejeVar != null) {
                ejeVar.u();
            }
            Aa(this);
            finish();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.oplus.aiunit.vision.fje
    public void s2() {
        Na();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        Ka();
        Ba().setText(R$string.watch_face_photo_format_add);
        Ba().setOnClickListener(this);
        PhotoPreviewAdapter photoPreviewAdapter = new PhotoPreviewAdapter(this);
        this.mPhotoPreviewAdapter = photoPreviewAdapter;
        Intrinsics.checkNotNull(photoPreviewAdapter);
        photoPreviewAdapter.setListener(this);
        Da().setHasFixedSize(true);
        Da().setItemAnimator(null);
        Da().setAdapter(this.mPhotoPreviewAdapter);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        Da().setLayoutManager(gridLayoutManager);
        Da().setItemAnimator(null);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.watch_face_margin_16);
        vd8.Companion aVar = vd8.INSTANCE;
        PhotoPreviewAdapter photoPreviewAdapter2 = this.mPhotoPreviewAdapter;
        Intrinsics.checkNotNull(photoPreviewAdapter2);
        aVar.e(this, gridLayoutManager, photoPreviewAdapter2, Da()).b(new b(dimensionPixelSize));
    }
}
