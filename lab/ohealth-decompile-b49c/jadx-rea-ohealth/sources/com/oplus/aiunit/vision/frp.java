package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProvider;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationSlot;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.BooleanUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.model.WatchFacesModel;
import com.heytap.databaseengine.apiv3.data.Element;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.photos.PhotoFormatApi;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 22\u00020\u0001:\u0001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ?\u0010\"\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010\u0003J\u0019\u0010'\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010)H\u0014¢\u0006\u0004\b+\u0010,J!\u0010-\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b-\u0010.J%\u00102\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000b00H\u0016¢\u0006\u0004\b2\u00103J\u0011\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0017H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0004H\u0016¢\u0006\u0004\b;\u0010:J\u0017\u0010=\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u0004H\u0016¢\u0006\u0004\b=\u0010\u0016J\u000f\u0010>\u001a\u00020\u000bH\u0016¢\u0006\u0004\b>\u0010\u0003R\u0016\u0010@\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010?R\u0016\u0010A\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010?R\u0016\u0010C\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010\fR\u0018\u0010F\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001e\u0010N\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010Q\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010PR\u0018\u0010T\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010SR\u0018\u0010W\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010VR\u0018\u0010Z\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010YR\u0018\u0010\\\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010[R\u001e\u0010]\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010MR\u0018\u0010`\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010_¨\u0006b"}, d2 = {"Lcom/oplus/aiunit/vision/frp;", "Lcom/oplus/aiunit/vision/tqp;", "<init>", "()V", "", "isCustom", "Lcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;", "albumItem", "", "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "imageItems", "", "Z", "(ZLcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;Ljava/util/List;)V", "", "successCount", "imageItem", Element.ELEMENT_NAME_TOTAL, "X", "(ZLcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;ILcom/heytap/health/watch/watchface/business/album/bean/ImageItem;I)V", "isCut", "L", "(Z)V", "", "M", "(Ljava/util/List;)Ljava/lang/String;", "path", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Ljava/lang/String;)Z", "isComplete", "currentCount", "successResId", "allFailResId", "partFailResId", ExifInterface.LONGITUDE_WEST, "(IZIIII)V", "b0", "Landroid/content/Intent;", "intent", "k", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", CmcdData.STREAM_TYPE_LIVE, "(Landroid/os/Bundle;)V", "q", "(ZLcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;)V", "isSelectedCustomAlbum", "Lkotlin/Function0;", "callback", "x", "(ZLkotlin/jvm/functions/Function0;)V", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "r", "()Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", CmcdData.STREAMING_FORMAT_SS, "()Ljava/lang/String;", "u", "()Z", "t", "saveChanges", "w", "v", "Ljava/lang/String;", "mDisplayName", "mWfUnique", CmcdData.OBJECT_TYPE_MANIFEST, "mWatchPull", "n", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "mFavoriteWatchFace", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;", "o", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;", "mEditor", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationSlot;", TtmlNode.TAG_P, "Ljava/util/List;", "mComplicationSlots", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;", "mPhotoSupportType", "Lcom/oplus/aiunit/vision/t30;", "Lcom/oplus/aiunit/vision/t30;", "mAlbumPhotoSyncFileModel", "Lcom/oplus/aiunit/vision/b8h;", "Lcom/oplus/aiunit/vision/b8h;", "mAlbumEventHelper", "Lcom/oplus/aiunit/vision/ufl;", "Lcom/oplus/aiunit/vision/ufl;", "mStoreHelper", "Lcom/heytap/health/watch/watchface/business/album/bean/AlbumItem;", "mMemoryAlbumItem", "mCustomAlbumImages", "Lcom/oplus/aiunit/vision/f6;", "Lcom/oplus/aiunit/vision/f6;", "mCreationWfAbility", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetsEditPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetsEditPresenter.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,437:1\n1#2:438\n1869#3,2:439\n1869#3,2:441\n*S KotlinDebug\n*F\n+ 1 WidgetsEditPresenter.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditPresenter\n*L\n402#1:439,2\n131#1:441,2\n*E\n"})
/* loaded from: classes2.dex */
public final class frp extends tqp {
    public static final int y = 8;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean mWatchPull;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public FavoriteWatchFace mFavoriteWatchFace;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public LiveWatchFaceEditor mEditor;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public List<? extends ComplicationSlot> mComplicationSlots;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public t30 mAlbumPhotoSyncFileModel;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public b8h mAlbumEventHelper;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public ufl mStoreHelper;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public AlbumItem mMemoryAlbumItem;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public List<? extends ImageItem> mCustomAlbumImages;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public f6 mCreationWfAbility;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public String mDisplayName = "";

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public String mWfUnique = "";

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public LiveWatchFaceEditor.PhotoSupportType mPhotoSupportType = LiveWatchFaceEditor.PhotoSupportType.SUPPORT_NONE;

    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001c\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, d2 = {"com/oplus/aiunit/vision/frp$b", "Lcom/oplus/aiunit/vision/bed;", "", "Lio/reactivex/rxjava3/disposables/a;", "d", "", "onSubscribe", "(Lio/reactivex/rxjava3/disposables/a;)V", "path", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "onComplete", "()V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "getCount", "()I", "setCount", "(I)V", DataCollection.COUNT, "j", "getSuccessCount", "setSuccessCount", "successCount", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements bed<String> {

        /* renamed from: i, reason: from kotlin metadata */
        public int count;

        /* renamed from: j, reason: from kotlin metadata */
        public int successCount;
        public final /* synthetic */ boolean k;
        public final /* synthetic */ frp l;
        public final /* synthetic */ AlbumItem m;
        public final /* synthetic */ int n;

        public b(boolean z, frp frpVar, AlbumItem albumItem, int i) {
            this.k = z;
            this.l = frpVar;
            this.m = albumItem;
            this.n = i;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(String path) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(path, "path");
            hnp.a("WidgetsEditPresenter", "[addFiles] onNext ... albumType = " + this.k + " ,path = " + path + " count = " + this.count + "  successCount = " + this.successCount);
            this.count = this.count + 1;
            this.successCount = this.successCount + 1;
            ImageItem imageItem = new ImageItem();
            imageItem.mUriPath = path;
            this.l.X(this.k, this.m, this.successCount, imageItem, this.n);
            if (this.k) {
                b40.a.c(imageItem);
            } else {
                b40 b40Var = b40.a;
                AlbumItem albumItem = this.m;
                Intrinsics.checkNotNull(albumItem);
                b40Var.d(albumItem);
            }
            frp frpVar = this.l;
            int i = this.successCount;
            int i2 = this.count;
            frpVar.W(i, i2 == this.n, i2, com.heytap.health.watch.watchface.R$string.watch_face_album_sync_success, com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later, com.heytap.health.watch.watchface.R$plurals.watch_face_album_sync_failed_format);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            hnp.a("WidgetsEditPresenter", "[addFiles] onComplete ... ");
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable e) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(e, "e");
            this.count++;
            hnp.a("WidgetsEditPresenter", "[addFiles] onError ... " + e.getMessage());
            if (!TextUtils.equals(e.getMessage(), "ERROR_FT_USER_LOCKED")) {
                frp frpVar = this.l;
                int i = this.successCount;
                int i2 = this.count;
                frpVar.W(i, i2 == this.n, i2, com.heytap.health.watch.watchface.R$string.watch_face_album_sync_success, com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later, com.heytap.health.watch.watchface.R$plurals.watch_face_album_sync_failed_format);
                return;
            }
            if (this.count == this.n) {
                uqp uqpVarI = frp.I(this.l);
                if (uqpVarI != null) {
                    uqpVarI.h();
                }
                iin.e(jf8.a().getString(com.heytap.health.watch.watchface.R$string.watch_face_disconnect_error_fbe));
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a d) {
            Intrinsics.checkNotNullParameter(d, "d");
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/oplus/aiunit/vision/frp$c", "Lcom/oplus/aiunit/vision/eli;", "", "Lio/reactivex/rxjava3/disposables/a;", "d", "", "onSubscribe", "(Lio/reactivex/rxjava3/disposables/a;)V", "aBoolean", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements eli<Boolean> {
        public final /* synthetic */ boolean i;
        public final /* synthetic */ Function0<Unit> j;

        public c(boolean z, Function0<Unit> function0) {
            this.i = z;
            this.j = function0;
        }

        public void a(boolean aBoolean) {
            this.j.invoke();
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            hnp.g("WidgetsEditPresenter", "[onError] -->error = " + e);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a d) {
            Intrinsics.checkNotNullParameter(d, "d");
            hnp.a("WidgetsEditPresenter", "[onSubscribe] --> sendMessageReplace isCustomAlbum=" + this.i);
        }

        @Override // com.oplus.aiunit.vision.eli
        public /* bridge */ /* synthetic */ void onSuccess(Boolean bool) {
            a(bool.booleanValue());
        }
    }

    public static final /* synthetic */ uqp I(frp frpVar) {
        return frpVar.j();
    }

    private final void L(boolean isCut) {
        List<ImageItem> listM = AlbumSPUtil.m(i(), this.mStoreHelper);
        String strM = M(listM);
        String strM2 = M(this.mCustomAlbumImages);
        hnp.a("WidgetsEditPresenter", "[compareCoverAndUpdate] newCustomCoverPath " + strM + " oldCustomCoverPath " + strM2);
        if (!TextUtils.equals(strM, strM2) || isCut) {
            this.mCustomAlbumImages = listM;
        }
    }

    private final String M(List<? extends ImageItem> imageItems) {
        List<? extends ImageItem> list = imageItems;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return imageItems.get(0).mUriPath;
    }

    public static final void N(frp frpVar, LiveWatchFaceEditor liveWatchFaceEditor) {
        uqp uqpVar;
        Reference reference = frpVar.i;
        if (reference == null || (uqpVar = (uqp) reference.get()) == null) {
            return;
        }
        uqpVar.Z3(liveWatchFaceEditor, new PhotoTypeSlot(com.heytap.health.watch.watchface.R$string.watch_face_photo_format_bg_title));
    }

    public static final Unit O(frp frpVar, SuccessOrFailure result) {
        Reference reference;
        uqp uqpVar;
        Intrinsics.checkNotNullParameter(result, "result");
        hnp.d("WidgetsEditPresenter", "startEditing result: " + result);
        if (!result.isSuccess() && (reference = frpVar.i) != null && (uqpVar = (uqp) reference.get()) != null) {
            uqpVar.T0();
        }
        return Unit.INSTANCE;
    }

    public static final Unit P(frp frpVar, LiveWatchFaceEditor.EditingState state) {
        uqp uqpVar;
        Intrinsics.checkNotNullParameter(state, "state");
        hnp.d("WidgetsEditPresenter", "state: " + state);
        Reference reference = frpVar.i;
        if (reference != null && (uqpVar = (uqp) reference.get()) != null) {
            uqpVar.O7(state);
        }
        return Unit.INSTANCE;
    }

    public static final Unit Q(frp frpVar, LiveWatchFaceEditor liveWatchFaceEditor, List complicationSlots) {
        uqp uqpVar;
        Intrinsics.checkNotNullParameter(complicationSlots, "complicationSlots");
        hnp.a("WidgetsEditPresenter", "complicationSlots: " + complicationSlots);
        frpVar.mComplicationSlots = complicationSlots;
        Reference reference = frpVar.i;
        if (reference != null && (uqpVar = (uqp) reference.get()) != null) {
            uqpVar.D0(liveWatchFaceEditor, complicationSlots);
        }
        return Unit.INSTANCE;
    }

    public static final Unit R(frp frpVar, Drawable preview) {
        uqp uqpVar;
        uqp uqpVar2;
        Intrinsics.checkNotNullParameter(preview, "preview");
        Reference reference = frpVar.i;
        if (reference != null && (uqpVar2 = (uqp) reference.get()) != null) {
            uqpVar2.h();
        }
        Reference reference2 = frpVar.i;
        if (reference2 != null && (uqpVar = (uqp) reference2.get()) != null) {
            uqpVar.P4(preview);
        }
        return Unit.INSTANCE;
    }

    public static final Unit S(frp frpVar, LiveWatchFaceEditor liveWatchFaceEditor, List styleSettings) {
        uqp uqpVar;
        Intrinsics.checkNotNullParameter(styleSettings, "styleSettings");
        ArrayList arrayList = new ArrayList();
        Iterator it = styleSettings.iterator();
        while (it.hasNext()) {
            UserStyleSetting userStyleSetting = (UserStyleSetting) it.next();
            hnp.a("WidgetsEditPresenter", "styleSetting: " + userStyleSetting);
            if ((userStyleSetting instanceof ComplicationsUserStyleSetting) || (userStyleSetting instanceof ListUserStyleSetting) || (userStyleSetting instanceof BooleanUserStyleSetting)) {
                arrayList.add(userStyleSetting);
            }
        }
        Reference reference = frpVar.i;
        if (reference != null && (uqpVar = (uqp) reference.get()) != null) {
            uqpVar.e1(liveWatchFaceEditor, arrayList);
        }
        return Unit.INSTANCE;
    }

    public static final Unit T(frp frpVar, LiveWatchFaceEditor liveWatchFaceEditor, LiveWatchFaceEditor.PhotoSupportType supportType) {
        uqp uqpVar;
        Intrinsics.checkNotNullParameter(supportType, "supportType");
        hnp.a("WidgetsEditPresenter", "photoSupportType " + supportType);
        frpVar.mPhotoSupportType = supportType;
        Reference reference = frpVar.i;
        if (reference != null && (uqpVar = (uqp) reference.get()) != null) {
            uqpVar.Q3(liveWatchFaceEditor, supportType);
        }
        return Unit.INSTANCE;
    }

    public static final boolean U(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.p8();
    }

    private final boolean V(String path) {
        ImageItem imageItem = new ImageItem();
        imageItem.mUriPath = path;
        List<? extends ImageItem> list = this.mCustomAlbumImages;
        Intrinsics.checkNotNull(list);
        return list.contains(imageItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W(int successCount, boolean isComplete, int currentCount, int successResId, int allFailResId, int partFailResId) throws Resources.NotFoundException {
        String quantityString;
        if (isComplete) {
            uqp uqpVarJ = j();
            if (uqpVarJ != null) {
                uqpVarJ.h();
            }
            b0();
            a3a.g().b();
            boolean z = currentCount == successCount;
            boolean z2 = successCount == 0;
            Context contextA = jf8.a();
            if (z) {
                quantityString = contextA.getString(successResId);
            } else if (z2) {
                quantityString = contextA.getString(allFailResId);
            } else {
                int i = currentCount - successCount;
                quantityString = contextA.getResources().getQuantityString(partFailResId, i, Integer.valueOf(i));
            }
            il0.f(quantityString);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X(boolean isCustom, AlbumItem albumItem, int successCount, ImageItem imageItem, int total) {
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        if (!isCustom) {
            if (successCount == 1) {
                AlbumSPUtil.B(contextA, albumItem, this.mStoreHelper);
                this.mMemoryAlbumItem = albumItem;
                return;
            }
            return;
        }
        String mUriPath = imageItem.mUriPath;
        Intrinsics.checkNotNullExpressionValue(mUriPath, "mUriPath");
        boolean zV = V(mUriPath);
        if (!zV) {
            AlbumSPUtil.b(contextA, imageItem, this.mStoreHelper);
        }
        if (successCount == 1) {
            b8h b8hVar = this.mAlbumEventHelper;
            if (b8hVar != null) {
                b8hVar.c(true);
            }
            L(zV);
        }
    }

    public static final Unit Y(frp frpVar) {
        frpVar.w(true);
        hnp.d("WidgetsEditPresenter", "savePhotoFormat success");
        return Unit.INSTANCE;
    }

    private final void Z(boolean isCustom, AlbumItem albumItem, List<? extends ImageItem> imageItems) {
        List<? extends ImageItem> list = imageItems;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = imageItems.size();
        hnp.a("WidgetsEditPresenter", "[addAlbumFiles] isCustom = " + isCustom + " ,coverPath = " + albumItem + " total= " + size + ",imageItems " + imageItems);
        uqp uqpVarJ = j();
        if (uqpVarJ != null) {
            uqpVarJ.l();
        }
        t30 t30Var = this.mAlbumPhotoSyncFileModel;
        if (t30Var != null) {
            t30Var.d(isCustom, imageItems, new b(isCustom, this, albumItem, size));
        }
    }

    public static final Unit a0(boolean z, frp frpVar, SuccessOrFailure it) {
        Reference reference;
        uqp uqpVar;
        Intrinsics.checkNotNullParameter(it, "it");
        hnp.d("WidgetsEditPresenter", "stopEditing saveChanges: " + z + ", result: " + it.isSuccess());
        if (it.isSuccess() && (reference = frpVar.i) != null && (uqpVar = (uqp) reference.get()) != null) {
            uqpVar.T0();
        }
        return Unit.INSTANCE;
    }

    private final void b0() {
        mq9 mq9VarA;
        this.mCustomAlbumImages = AlbumSPUtil.m(i(), this.mStoreHelper);
        f6 f6Var = this.mCreationWfAbility;
        if (f6Var == null || (mq9VarA = f6Var.a()) == null || !mq9VarA.f()) {
            return;
        }
        this.mMemoryAlbumItem = AlbumSPUtil.q(i(), this.mStoreHelper);
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void k(@Nullable Intent intent) {
        Object next;
        mq9 mq9VarA;
        if (intent == null) {
            return;
        }
        String strH = oea.h(intent, "tag_display_name");
        if (strH == null) {
            strH = "";
        }
        this.mDisplayName = strH;
        String strH2 = oea.h(intent, "tag_wf_unique");
        this.mWfUnique = strH2 != null ? strH2 : "";
        this.mWatchPull = oea.b(intent, "tag_is_watch_pull", false);
        u51 u51VarG = onp.l().g();
        if (u51VarG != null) {
            List<BaseWatchFaceBean> listK = u51VarG.k();
            Intrinsics.checkNotNullExpressionValue(listK, "getFavorites(...)");
            Iterator<T> it = listK.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.areEqual(((BaseWatchFaceBean) next).getWfUnique(), this.mWfUnique)) {
                        break;
                    }
                }
            }
            BaseWatchFaceBean baseWatchFaceBean = (BaseWatchFaceBean) next;
            WatchFace companionWatchFace = baseWatchFaceBean != null ? baseWatchFaceBean.getCompanionWatchFace() : null;
            Intrinsics.checkNotNull(companionWatchFace, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace");
            this.mFavoriteWatchFace = (FavoriteWatchFace) companionWatchFace;
            this.mAlbumPhotoSyncFileModel = new t30(u51VarG.h());
            this.mAlbumEventHelper = new b8h(u51VarG.h());
            this.mStoreHelper = u51VarG.n();
            this.mCustomAlbumImages = AlbumSPUtil.m(i(), this.mStoreHelper);
            f6 f6VarF = u51VarG.f();
            this.mCreationWfAbility = f6VarF;
            if (f6VarF == null || (mq9VarA = f6VarF.a()) == null || !mq9VarA.f()) {
                return;
            }
            this.mMemoryAlbumItem = AlbumSPUtil.q(i(), this.mStoreHelper);
        }
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(@Nullable Bundle savedInstanceState) {
        LiveWatchFaceEditor liveEditor;
        uqp uqpVar;
        FavoriteWatchFace favoriteWatchFace = this.mFavoriteWatchFace;
        if (favoriteWatchFace == null || (liveEditor = favoriteWatchFace.getLiveEditor()) == null) {
            return;
        }
        this.mEditor = liveEditor;
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        if (deviceInfoH == null) {
            return;
        }
        Reference reference = this.i;
        if (reference != null && (uqpVar = (uqp) reference.get()) != null) {
            uqpVar.l();
        }
        final LiveWatchFaceEditor liveWatchFaceEditor = this.mEditor;
        if (liveWatchFaceEditor != null) {
            if (liveWatchFaceEditor.getEditingState().getCurrentValue() == LiveWatchFaceEditor.EditingState.CAN_EDIT) {
                liveWatchFaceEditor.startEditing(deviceInfoH.getScreenWidth(), LiveWatchFaceEditor.PreviewCompressionType.WEBP_LOSSY, 75).subscribe(new Function1() { // from class: com.oplus.aiunit.vision.xqp
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return frp.O(this.i, (SuccessOrFailure) obj);
                    }
                });
            }
            liveWatchFaceEditor.getEditingState().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.yqp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return frp.P(this.i, (LiveWatchFaceEditor.EditingState) obj);
                }
            });
            liveWatchFaceEditor.getComplicationSlots().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.zqp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return frp.Q(this.i, liveWatchFaceEditor, (List) obj);
                }
            });
            liveWatchFaceEditor.getPreview().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.arp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return frp.R(this.i, (Drawable) obj);
                }
            });
            liveWatchFaceEditor.getUserStyleSettings().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.brp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return frp.S(this.i, liveWatchFaceEditor, (List) obj);
                }
            });
            liveWatchFaceEditor.getPhotoSupportType().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.crp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return frp.T(this.i, liveWatchFaceEditor, (LiveWatchFaceEditor.PhotoSupportType) obj);
                }
            });
            if ((((Boolean) ur5.d(lo4.managerApi.getCurrActiveMac()).a(new Function1() { // from class: com.oplus.aiunit.vision.drp
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(frp.U((uv5) obj));
                }
            })).booleanValue() && TextUtils.equals(this.mWfUnique, "a2bba1a3480548f023cf806dfd39c49b")) || TextUtils.equals(this.mWfUnique, "1078a089f16ea3529ab277c30a47ccf7")) {
                new Handler().postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.erp
                    @Override // java.lang.Runnable
                    public final void run() {
                        frp.N(this.i, liveWatchFaceEditor);
                    }
                }, 500L);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.tqp
    public void q(boolean isCustom, @Nullable AlbumItem albumItem) {
        List<ImageItem> listC;
        if (isCustom) {
            listC = a3a.g().j();
        } else {
            Context contextI = i();
            u51 u51VarG = onp.l().g();
            List<ImageItem> listO = AlbumSPUtil.o(contextI, u51VarG != null ? u51VarG.n() : null);
            Context contextI2 = i();
            Intrinsics.checkNotNull(albumItem);
            listC = o30.c(contextI2, listO, albumItem.getKey(), 8);
            hnp.a("WidgetsEditPresenter", "[addAlbumImageFiles] " + albumItem);
            if (listC != null) {
                Iterator<ImageItem> it = listC.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (TextUtils.equals(it.next().mUriPath, albumItem.getCoverUriPath())) {
                        it.remove();
                        break;
                    }
                }
                ImageItem imageItem = new ImageItem();
                imageItem.mUriPath = albumItem.getCoverUriPath();
                if (listC.size() == 8) {
                    listC.set(0, imageItem);
                } else {
                    listC.add(0, imageItem);
                }
            }
        }
        Z(isCustom, albumItem, listC);
    }

    @Override // com.oplus.aiunit.vision.tqp
    @Nullable
    /* renamed from: r, reason: from getter */
    public FavoriteWatchFace getMFavoriteWatchFace() {
        return this.mFavoriteWatchFace;
    }

    @Override // com.oplus.aiunit.vision.tqp
    @NotNull
    /* renamed from: s, reason: from getter */
    public String getMDisplayName() {
        return this.mDisplayName;
    }

    @Override // com.oplus.aiunit.vision.tqp
    public boolean t() {
        List<? extends ComplicationSlot> list = this.mComplicationSlots;
        if (list == null) {
            return false;
        }
        for (ComplicationSlot complicationSlot : list) {
            if (complicationSlot.getCurrentComplication().getProvider() != null) {
                ol3 ol3Var = ol3.a;
                ComplicationProvider provider = complicationSlot.getCurrentComplication().getProvider();
                if (ol3Var.a(provider != null ? provider.getComponentName() : null) == -1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.tqp
    /* renamed from: u, reason: from getter */
    public boolean getMWatchPull() {
        return this.mWatchPull;
    }

    @Override // com.oplus.aiunit.vision.tqp
    public void v() {
        if (this.mPhotoSupportType == LiveWatchFaceEditor.PhotoSupportType.SUPPORT_NONE) {
            w(true);
            return;
        }
        PhotoFormatApi photoFormatApi = PhotoFormatApi.a;
        Object objJ = j();
        Intrinsics.checkNotNull(objJ, "null cannot be cast to non-null type com.heytap.health.base.base.BaseActivity");
        BaseActivity baseActivity = (BaseActivity) objJ;
        FavoriteWatchFace favoriteWatchFace = this.mFavoriteWatchFace;
        Intrinsics.checkNotNull(favoriteWatchFace);
        int favoriteId = favoriteWatchFace.getFavoriteId();
        List<WatchFacesModel.PhotoInfo> value = kje.a.b().getValue();
        Intrinsics.checkNotNull(value);
        photoFormatApi.b(baseActivity, favoriteId, CollectionsKt.toMutableList((Collection) value), this.mPhotoSupportType, new Function0() { // from class: com.oplus.aiunit.vision.wqp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return frp.Y(this.i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.tqp
    public void w(final boolean saveChanges) {
        SingleValueStream<SuccessOrFailure> singleValueStreamStopEditing;
        LiveWatchFaceEditor liveWatchFaceEditor = this.mEditor;
        if (liveWatchFaceEditor == null || (singleValueStreamStopEditing = liveWatchFaceEditor.stopEditing(saveChanges)) == null) {
            return;
        }
        singleValueStreamStopEditing.subscribe(new Function1() { // from class: com.oplus.aiunit.vision.vqp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return frp.a0(saveChanges, this, (SuccessOrFailure) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.tqp
    public void x(boolean isSelectedCustomAlbum, @NotNull Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        hnp.a("WidgetsEditPresenter", "[switchAlbumType] isSelectedCustomAlbum " + isSelectedCustomAlbum);
        b8h b8hVar = this.mAlbumEventHelper;
        if (b8hVar != null) {
            b8hVar.m(isSelectedCustomAlbum, new c(isSelectedCustomAlbum, callback));
        }
    }
}
