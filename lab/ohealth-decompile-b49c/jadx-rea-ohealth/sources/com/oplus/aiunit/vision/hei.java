package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.share.ShareType;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001,B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ;\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J\u001b\u0010#\u001a\u0004\u0018\u00010\u001a2\b\u0010\"\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010\u0011J\u0011\u0010&\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u001aH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00101R\u0018\u00108\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00103R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/oplus/aiunit/vision/hei;", "", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Landroid/view/View;", "root", "", "templateId", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Landroid/view/View;Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/udi;", "model", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/udi;)V", "B", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()V", TtmlNode.TAG_P, "()Lcom/oplus/aiunit/vision/udi;", "x", "v", CmcdData.OBJECT_TYPE_MANIFEST, "cardRoot", "", "generation", "Landroid/graphics/Bitmap;", "decodedPreview", "decodedBlur", "y", "(Landroid/view/View;Lcom/oplus/aiunit/vision/udi;ILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "", "w", "(I)Z", "path", "q", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "t", "o", "()Landroid/graphics/Bitmap;", "bitmap", CmcdData.STREAMING_FORMAT_SS, "(Landroid/graphics/Bitmap;)V", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/appcompat/app/AppCompatActivity;", "b", "Landroid/view/View;", "c", "Ljava/lang/String;", "d", "Lcom/oplus/aiunit/vision/udi;", "shareModel", "e", "exportImagePath", "f", "exportedModel", "Lio/reactivex/rxjava3/disposables/a;", "g", "Lio/reactivex/rxjava3/disposables/a;", "exportDisposable", "Landroidx/appcompat/app/AlertDialog;", CmcdData.STREAMING_FORMAT_HLS, "Landroidx/appcompat/app/AlertDialog;", "exportLoadingDialog", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "previewGeneration", "j", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSharePosterController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharePosterController.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/image/SharePosterController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,277:1\n1#2:278\n*E\n"})
/* loaded from: classes2.dex */
public final class hei {
    public static final int k = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AppCompatActivity activity;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final View root;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final String templateId;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public ShareImageModel shareModel;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public String exportImagePath;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public ShareImageModel exportedModel;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public io.reactivex.rxjava3.disposables.a exportDisposable;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public AlertDialog exportLoadingDialog;

    /* renamed from: i, reason: from kotlin metadata */
    public int previewGeneration;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ ShareImageModel j;

        public b(ShareImageModel shareImageModel) {
            this.j = shareImageModel;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(String str) {
            hei.this.r();
            hei.this.exportImagePath = str;
            hei.this.exportedModel = this.j;
            Bitmap bitmapB = pdi.b(pdi.a, str, 0, 2, null);
            if (bitmapB == null) {
                iin.e(hei.this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_image_generate_failed));
            } else {
                hei.this.s(bitmapB);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hei.this.r();
            hnp.b("SharePosterController", "export failed: " + error.getMessage());
            iin.e(hei.this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_image_generate_failed));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSharePosterController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharePosterController.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/image/SharePosterController$schedulePreviewFallback$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,277:1\n1#2:278\n*E\n"})
    public static final class d<T> implements a04 {
        public final /* synthetic */ int j;
        public final /* synthetic */ Bitmap k;
        public final /* synthetic */ ShareImageModel l;
        public final /* synthetic */ Bitmap m;
        public final /* synthetic */ View n;

        public d(int i, Bitmap bitmap, ShareImageModel shareImageModel, Bitmap bitmap2, View view) {
            this.j = i;
            this.k = bitmap;
            this.l = shareImageModel;
            this.m = bitmap2;
            this.n = view;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Pair<Bitmap, Bitmap> pair) {
            Bitmap bitmapComponent1 = pair.component1();
            Bitmap bitmapComponent2 = pair.component2();
            if (hei.this.w(this.j)) {
                if (bitmapComponent1 == null && (bitmapComponent1 = this.k) == null) {
                    bitmapComponent1 = hei.this.q(this.l.getPreviewBitmapPath());
                }
                if (bitmapComponent2 == null && (bitmapComponent2 = this.m) == null) {
                    bitmapComponent2 = hei.this.q(this.l.getBlurBitmapPath());
                }
                odi odiVar = odi.a;
                View view = this.n;
                ShareImageModel shareImageModel = hei.this.shareModel;
                if (shareImageModel == null) {
                    shareImageModel = this.l;
                }
                odiVar.d(view, shareImageModel, bitmapComponent1, bitmapComponent2);
                return;
            }
            if (bitmapComponent1 != null) {
                if (bitmapComponent1.isRecycled()) {
                    bitmapComponent1 = null;
                }
                if (bitmapComponent1 != null) {
                    bitmapComponent1.recycle();
                }
            }
            if (bitmapComponent2 != null) {
                if (bitmapComponent2.isRecycled()) {
                    bitmapComponent2 = null;
                }
                if (bitmapComponent2 != null) {
                    bitmapComponent2.recycle();
                }
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public static final e<T> i = new e<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hnp.b("SharePosterController", "load preview fallback failed: " + error.getMessage());
        }
    }

    public hei(@NotNull AppCompatActivity activity, @NotNull View root, @Nullable String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(root, "root");
        this.activity = activity;
        this.root = root;
        this.templateId = str;
    }

    public static final void n(hei heiVar, int i, View view, ShareImageModel shareImageModel) throws Resources.NotFoundException {
        if (heiVar.w(i)) {
            odi.h(odi.a, view, shareImageModel.getDeviceInfo(), false, 4, null);
        }
    }

    public static final String u(Context context, ShareImageModel shareImageModel) {
        qdi qdiVar = qdi.a;
        Intrinsics.checkNotNull(context);
        File fileF = pdi.a.f(context, qdiVar.b(context, shareImageModel));
        if (fileF != null) {
            return fileF.getAbsolutePath();
        }
        throw new IllegalStateException("save share bitmap failed");
    }

    public static final Pair z(boolean z, hei heiVar, ShareImageModel shareImageModel, boolean z2, Bitmap bitmap) {
        Bitmap bitmapQ;
        Bitmap bitmapC = null;
        if (z) {
            bitmapQ = null;
        } else {
            bitmapQ = heiVar.q(shareImageModel.getPreviewBitmapPath());
            if (bitmapQ == null) {
                qdi qdiVar = qdi.a;
                Context applicationContext = heiVar.activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                bitmapQ = qdiVar.c(applicationContext, shareImageModel);
            }
        }
        if (z2) {
            bitmap = null;
        } else if (bitmapQ != null) {
            bitmap = bitmapQ;
        } else if (bitmap == null && (bitmap = heiVar.q(shareImageModel.getPreviewBitmapPath())) == null) {
            qdi qdiVar2 = qdi.a;
            Context applicationContext2 = heiVar.activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            bitmap = qdiVar2.c(applicationContext2, shareImageModel);
        }
        if (!z2 && bitmap != null) {
            kdi kdiVar = kdi.a;
            Context applicationContext3 = heiVar.activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
            bitmapC = kdiVar.c(applicationContext3, bitmap);
        }
        return new Pair(bitmapQ, bitmapC);
    }

    public final void A() {
        if (this.activity.isFinishing() || this.activity.isDestroyed()) {
            return;
        }
        if (!wrc.e()) {
            hnp.d("SharePosterController", "share ignored: no network");
            iin.e(this.activity.getString(com.heytap.health.base.R$string.lib_base_network_error_and_tips));
        } else {
            if (vh6.b()) {
                return;
            }
            t();
        }
    }

    public final void B(@NotNull ShareImageModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        v(model);
        this.shareModel = model;
        View viewFindViewById = this.root.findViewById(com.heytap.health.watch.watchface.R$id.share_image_preview_card);
        if (viewFindViewById == null) {
            return;
        }
        odi.a.l(viewFindViewById, this.activity, model);
    }

    public final void l(@NotNull ShareImageModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        v(model);
        this.shareModel = model;
        m(model);
    }

    public final void m(final ShareImageModel model) {
        final int i = this.previewGeneration + 1;
        this.previewGeneration = i;
        final View viewFindViewById = this.root.findViewById(com.heytap.health.watch.watchface.R$id.share_image_preview_card);
        if (viewFindViewById == null) {
            return;
        }
        odi odiVar = odi.a;
        odiVar.f(viewFindViewById);
        Bitmap bitmapQ = q(model.getPreviewBitmapPath());
        Bitmap bitmapQ2 = q(model.getBlurBitmapPath());
        if (bitmapQ == null && bitmapQ2 == null) {
            odiVar.j(viewFindViewById, this.activity, model, null);
            viewFindViewById.post(new Runnable() { // from class: com.oplus.aiunit.vision.fei
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    hei.n(this.i, i, viewFindViewById, model);
                }
            });
        } else {
            odiVar.d(viewFindViewById, model, bitmapQ, bitmapQ2);
        }
        if (bitmapQ == null || bitmapQ2 == null) {
            y(viewFindViewById, model, i, bitmapQ, bitmapQ2);
        }
    }

    public final Bitmap o() {
        String str = this.exportImagePath;
        if (str != null && Intrinsics.areEqual(this.exportedModel, this.shareModel)) {
            pdi pdiVar = pdi.a;
            if (pdiVar.d(str)) {
                return pdi.b(pdiVar, str, 0, 2, null);
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: p, reason: from getter */
    public final ShareImageModel getShareModel() {
        return this.shareModel;
    }

    public final Bitmap q(String path) {
        return pdi.b(pdi.a, path, 0, 2, null);
    }

    public final void r() {
        AlertDialog alertDialog = this.exportLoadingDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.exportLoadingDialog = null;
    }

    public final void s(Bitmap bitmap) {
        zci.d().h(this.activity, ShareType.SYSTEM, bitmap, null);
    }

    public final void t() {
        final ShareImageModel shareImageModel = this.shareModel;
        if (shareImageModel == null) {
            return;
        }
        Bitmap bitmapO = o();
        if (bitmapO != null) {
            s(bitmapO);
            return;
        }
        io.reactivex.rxjava3.disposables.a aVar = this.exportDisposable;
        if (aVar != null && !aVar.isDisposed()) {
            hnp.a("SharePosterController", "export ignored: generating");
            return;
        }
        AlertDialog alertDialogB = af2.a.b(this.activity, com.heytap.health.watch.watchface.R$string.watch_face_loading);
        if (!alertDialogB.isShowing()) {
            alertDialogB.show();
        }
        this.exportLoadingDialog = alertDialogB;
        final Context applicationContext = this.activity.getApplicationContext();
        this.exportDisposable = ((mli) lki.q(new Callable() { // from class: com.oplus.aiunit.vision.eei
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return hei.u(applicationContext, shareImageModel);
            }
        }).y(pz8.b("wf_share_export")).t(oc0.b()).D(sv0.b(ac0.j(this.activity, Lifecycle.Event.ON_DESTROY)))).b(new b(shareImageModel), new c());
    }

    public final void v(ShareImageModel model) {
        ShareImageModel shareImageModel = this.shareModel;
        if (shareImageModel == null || Intrinsics.areEqual(shareImageModel, model)) {
            return;
        }
        io.reactivex.rxjava3.disposables.a aVar = this.exportDisposable;
        if (aVar == null || aVar.isDisposed()) {
            this.exportImagePath = null;
            this.exportedModel = null;
        }
    }

    public final boolean w(int generation) {
        return generation == this.previewGeneration;
    }

    public final void x() {
        io.reactivex.rxjava3.disposables.a aVar = this.exportDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.exportDisposable = null;
        this.exportImagePath = null;
        this.exportedModel = null;
        r();
        this.previewGeneration++;
        this.shareModel = null;
    }

    public final void y(View cardRoot, final ShareImageModel model, int generation, final Bitmap decodedPreview, Bitmap decodedBlur) {
        final boolean z = decodedPreview != null;
        final boolean z2 = decodedBlur != null;
        ((mli) lki.q(new Callable() { // from class: com.oplus.aiunit.vision.gei
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return hei.z(z, this, model, z2, decodedPreview);
            }
        }).y(pz8.b("wf_share_preview")).t(oc0.b()).D(sv0.b(ac0.j(this.activity, Lifecycle.Event.ON_DESTROY)))).b(new d(generation, decodedPreview, model, decodedBlur, cardRoot), e.i);
    }
}
