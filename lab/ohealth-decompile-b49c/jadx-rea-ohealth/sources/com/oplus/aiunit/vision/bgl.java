package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Looper;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.network.bean.share.ShareCreateResp;
import com.heytap.health.watch.watchface.network.bean.share.ShareUploadFile;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.sporthealth.blib.Consistents;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001,B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J/\u0010%\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J3\u0010*\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\u00172\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/oplus/aiunit/vision/bgl;", "", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/net/bean/WatchFaceHomeCard$Item;", "item", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/net/bean/WatchFaceHomeCard$Item;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "", "shareDays", "o", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/net/bean/WatchFaceHomeCard$Item;I)V", "", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareUploadFile;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/net/bean/WatchFaceHomeCard$Item;)Ljava/util/List;", "", "previewUrl", "Landroid/graphics/Bitmap;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "bitmap", "Ljava/io/File;", "outputFile", "q", "(Landroid/graphics/Bitmap;Ljava/io/File;)V", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateResp;", "resp", "Landroidx/appcompat/app/AlertDialog;", "loadingDialog", "j", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/net/bean/WatchFaceHomeCard$Item;ILcom/heytap/health/watch/watchface/network/bean/share/ShareCreateResp;Landroidx/appcompat/app/AlertDialog;)V", "shareCode", "", "expireTimeMillis", "k", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/net/bean/WatchFaceHomeCard$Item;Ljava/lang/String;Ljava/lang/Long;Landroidx/appcompat/app/AlertDialog;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/appcompat/app/AppCompatActivity;", "b", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "Lcom/oplus/aiunit/vision/fai;", "c", "Lcom/oplus/aiunit/vision/fai;", "shareRepository", "Lcom/oplus/aiunit/vision/mei;", "d", "Lcom/oplus/aiunit/vision/mei;", "preSignUploader", "Lio/reactivex/rxjava3/disposables/a;", "e", "Lio/reactivex/rxjava3/disposables/a;", "flowDisposable", "f", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoreShareFlowCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoreShareFlowCoordinator.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/StoreShareFlowCoordinator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n1#2:213\n*E\n"})
/* loaded from: classes2.dex */
public final class bgl {
    public static final int g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AppCompatActivity activity;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Proto.DeviceInfo deviceInfo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final fai shareRepository;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final mei preSignUploader;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public io.reactivex.rxjava3.disposables.a flowDisposable;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final lli<? extends SharePreSignSession> apply(List<ShareUploadFile> list) {
            mei meiVar = bgl.this.preSignUploader;
            Intrinsics.checkNotNull(list);
            return meiVar.n(list);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public final /* synthetic */ WatchFaceHomeCard.Item j;
        public final /* synthetic */ int k;

        public c(WatchFaceHomeCard.Item item, int i) {
            this.j = item;
            this.k = i;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final lli<? extends ShareCreateResp> apply(SharePreSignSession session) {
            Intrinsics.checkNotNullParameter(session, "session");
            return bgl.this.shareRepository.a(zei.a.a(bgl.this.activity, this.j, bgl.this.deviceInfo, this.k, session));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ WatchFaceHomeCard.Item j;
        public final /* synthetic */ int k;
        public final /* synthetic */ AlertDialog l;

        public d(WatchFaceHomeCard.Item item, int i, AlertDialog alertDialog) {
            this.j = item;
            this.k = i;
            this.l = alertDialog;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(ShareCreateResp resp) {
            Intrinsics.checkNotNullParameter(resp, "resp");
            bgl.this.j(this.j, this.k, resp, this.l);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public final /* synthetic */ AlertDialog i;
        public final /* synthetic */ bgl j;

        public e(AlertDialog alertDialog, bgl bglVar) {
            this.i = alertDialog;
            this.j = bglVar;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.i.dismiss();
            hnp.b("StoreShareFlowCoordinator", "store share failed: " + error.getMessage());
            String string = this.j.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_submit_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iin.e(wci.a(error, string));
        }
    }

    public bgl(@NotNull AppCompatActivity activity, @NotNull Proto.DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        this.activity = activity;
        this.deviceInfo = deviceInfo;
        this.shareRepository = new fai();
        this.preSignUploader = new mei();
    }

    public static final void n(bgl bglVar, WatchFaceHomeCard.Item item) {
        bglVar.m(item);
    }

    public static final List p(bgl bglVar, WatchFaceHomeCard.Item item) {
        return bglVar.h(item);
    }

    public final List<ShareUploadFile> h(WatchFaceHomeCard.Item item) {
        Bitmap bitmapL = l(item.getThumbnailPic());
        if (bitmapL == null) {
            throw new IllegalStateException("store preview missing");
        }
        File file = new File(this.activity.getCacheDir(), "share_upload");
        file.mkdirs();
        File file2 = new File(file, "preview_" + System.currentTimeMillis() + ".png");
        q(bitmapL, file2);
        return CollectionsKt.listOf(new ShareUploadFile(file2, "preview.png", MimeTypes.IMAGE_PNG, MimeTypes.IMAGE_PNG, null, 16, null));
    }

    public final void i() {
        io.reactivex.rxjava3.disposables.a aVar = this.flowDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.flowDisposable = null;
    }

    public final void j(WatchFaceHomeCard.Item item, int shareDays, ShareCreateResp resp, AlertDialog loadingDialog) {
        if (resp.getShareStatus() == 0) {
            String shareCode = resp.getShareCode();
            String string = shareCode != null ? StringsKt.trim((CharSequence) shareCode).toString() : null;
            if (string != null && string.length() != 0) {
                k(item, string, Long.valueOf(System.currentTimeMillis() + TimeUnit.DAYS.toMillis(RangesKt.coerceIn(shareDays, 1, 365))), loadingDialog);
                return;
            } else {
                loadingDialog.dismiss();
                iin.e(this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_submit_failed));
                return;
            }
        }
        if (zbi.c(resp.getShareStatus())) {
            loadingDialog.dismiss();
            iin.e(this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_code_reshare_pending));
        } else if (resp.getShareStatus() == 4) {
            loadingDialog.dismiss();
            iin.e(this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_code_status_audit_rejected));
        } else {
            loadingDialog.dismiss();
            iin.e(this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_submit_failed));
        }
    }

    public final void k(WatchFaceHomeCard.Item item, String shareCode, Long expireTimeMillis, AlertDialog loadingDialog) {
        tdi.a.e(this.activity, wdi.c(wdi.a, this.activity, item, this.deviceInfo, shareCode, expireTimeMillis, item.getThumbnailPic(), null, 64, null), loadingDialog);
    }

    public final Bitmap l(String previewUrl) {
        if (previewUrl != null && !StringsKt.isBlank(previewUrl)) {
            try {
                return com.bumptech.glide.a.t(this.activity.getApplicationContext()).e().Q0(previewUrl).W0().get();
            } catch (Exception e2) {
                hnp.b("StoreShareFlowCoordinator", "loadRemotePreview failed: " + previewUrl + Consistents.SPLIT_DOS + e2.getMessage());
            }
        }
        return null;
    }

    public final void m(@NotNull final WatchFaceHomeCard.Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.zfl
                @Override // java.lang.Runnable
                public final void run() {
                    bgl.n(this.i, item);
                }
            });
        } else if (bm.a().isLogin()) {
            o(item, 180);
        } else {
            bm.a().k(this.activity);
        }
    }

    public final void o(final WatchFaceHomeCard.Item item, int shareDays) {
        AlertDialog alertDialogB = af2.a.b(this.activity, com.heytap.health.watch.watchface.R$string.watch_face_loading);
        io.reactivex.rxjava3.disposables.a aVar = this.flowDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.flowDisposable = lki.q(new Callable() { // from class: com.oplus.aiunit.vision.agl
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return bgl.p(this.i, item);
            }
        }).o(new b()).o(new c(item, shareDays)).y(pz8.b("wf_store_share")).t(oc0.b()).b(new d(item, shareDays, alertDialogB), new e(alertDialogB, this));
    }

    public final void q(Bitmap bitmap, File outputFile) {
        File parentFile = outputFile.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(outputFile);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                try {
                    if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream)) {
                        throw new IllegalStateException("image compress failed: " + outputFile.getName());
                    }
                    bufferedOutputStream.flush();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedOutputStream, null);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    if (!outputFile.exists() || outputFile.length() <= 0) {
                        outputFile.delete();
                        throw new IllegalStateException("image missing or empty: " + outputFile.getName());
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e2) {
            outputFile.delete();
            throw new IllegalStateException("image write failed: " + outputFile.getName() + Consistents.SPLIT_DOS + e2.getMessage(), e2);
        }
    }
}
