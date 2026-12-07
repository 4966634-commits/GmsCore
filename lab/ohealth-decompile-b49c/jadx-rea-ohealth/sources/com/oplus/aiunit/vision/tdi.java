package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Lifecycle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.Postcard;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0003J%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/tdi;", "", "<init>", "()V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/oplus/aiunit/vision/udi;", "model", "Landroidx/appcompat/app/AlertDialog;", "existingLoadingDialog", "", "e", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/oplus/aiunit/vision/udi;Landroidx/appcompat/app/AlertDialog;)V", "Lkotlin/Function1;", "", "onFinished", "g", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/oplus/aiunit/vision/udi;Lkotlin/jvm/functions/Function1;)V", "d", "Lcom/oplus/aiunit/vision/lki;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroidx/appcompat/app/AppCompatActivity;Lcom/oplus/aiunit/vision/udi;)Lcom/oplus/aiunit/vision/lki;", CmcdData.STREAMING_FORMAT_HLS, "(Landroidx/appcompat/app/AppCompatActivity;Lcom/oplus/aiunit/vision/udi;)V", "Lio/reactivex/rxjava3/disposables/a;", "b", "Lio/reactivex/rxjava3/disposables/a;", "generatingDisposable", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareImageLauncher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareImageLauncher.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageLauncher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,114:1\n1#2:115\n*E\n"})
/* loaded from: classes2.dex */
public final class tdi {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static io.reactivex.rxjava3.disposables.a generatingDisposable;

    @NotNull
    public static final tdi a = new tdi();
    public static final int c = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public final /* synthetic */ AppCompatActivity i;

        public a(AppCompatActivity appCompatActivity) {
            this.i = appCompatActivity;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(ShareImageModel prepared) {
            Intrinsics.checkNotNullParameter(prepared, "prepared");
            tdi.a.h(this.i, prepared);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ AppCompatActivity i;
        public final /* synthetic */ ShareImageModel j;

        public b(AppCompatActivity appCompatActivity, ShareImageModel shareImageModel) {
            this.i = appCompatActivity;
            this.j = shareImageModel;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hnp.b("ShareImageLauncher", "preload failed: " + error.getMessage());
            tdi.a.h(this.i, this.j);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ AppCompatActivity i;
        public final /* synthetic */ Function1<Boolean, Unit> j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AppCompatActivity appCompatActivity, Function1<? super Boolean, Unit> function1) {
            this.i = appCompatActivity;
            this.j = function1;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(ShareImageModel prepared) {
            Intrinsics.checkNotNullParameter(prepared, "prepared");
            tdi.a.h(this.i, prepared);
            this.j.invoke(Boolean.TRUE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ AppCompatActivity i;
        public final /* synthetic */ ShareImageModel j;
        public final /* synthetic */ Function1<Boolean, Unit> k;

        /* JADX WARN: Multi-variable type inference failed */
        public d(AppCompatActivity appCompatActivity, ShareImageModel shareImageModel, Function1<? super Boolean, Unit> function1) {
            this.i = appCompatActivity;
            this.j = shareImageModel;
            this.k = function1;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hnp.b("ShareImageLauncher", "preload silent failed: " + error.getMessage());
            tdi.a.h(this.i, this.j);
            this.k.invoke(Boolean.TRUE);
        }
    }

    public static final void f(AlertDialog alertDialog) {
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    public static final ShareImageModel j(Context context, ShareImageModel shareImageModel) {
        String absolutePath;
        File fileG;
        qdi qdiVar = qdi.a;
        Intrinsics.checkNotNull(context);
        Bitmap bitmapC = qdiVar.c(context, shareImageModel);
        String absolutePath2 = null;
        Bitmap bitmapC2 = bitmapC != null ? kdi.a.c(context, bitmapC) : null;
        if (bitmapC != null) {
            File fileI = pdi.a.i(context, bitmapC);
            absolutePath = fileI != null ? fileI.getAbsolutePath() : null;
        } else {
            absolutePath = null;
        }
        if (bitmapC2 != null && (fileG = pdi.a.g(context, bitmapC2)) != null) {
            absolutePath2 = fileG.getAbsolutePath();
        }
        return shareImageModel.b((28671 & 1) != 0 ? shareImageModel.template : null, (28671 & 2) != 0 ? shareImageModel.previewUrl : null, (28671 & 4) != 0 ? shareImageModel.previewPlaceholderRes : 0, (28671 & 8) != 0 ? shareImageModel.shareCode : null, (28671 & 16) != 0 ? shareImageModel.expireTimeMillis : null, (28671 & 32) != 0 ? shareImageModel.deviceFrameType : null, (28671 & 64) != 0 ? shareImageModel.deviceDisplayName : null, (28671 & 128) != 0 ? shareImageModel.deviceInfo : null, (28671 & 256) != 0 ? shareImageModel.renderState : null, (28671 & 512) != 0 ? shareImageModel.wfType : 0, (28671 & 1024) != 0 ? shareImageModel.wfName : null, (28671 & 2048) != 0 ? shareImageModel.creatorName : null, (28671 & 4096) != 0 ? shareImageModel.previewBitmapPath : absolutePath, (28671 & 8192) != 0 ? shareImageModel.blurBitmapPath : absolutePath2, (28671 & 16384) != 0 ? shareImageModel.templateId : null);
    }

    public final void d() {
        io.reactivex.rxjava3.disposables.a aVar = generatingDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        generatingDisposable = null;
    }

    public final void e(@NotNull AppCompatActivity activity, @NotNull ShareImageModel model, @Nullable final AlertDialog existingLoadingDialog) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.a()) {
            d();
            generatingDisposable = ((mli) i(activity, model).t(oc0.b()).i(new qr() { // from class: com.oplus.aiunit.vision.rdi
                @Override // com.oplus.aiunit.vision.qr
                public final void run() {
                    tdi.f(existingLoadingDialog);
                }
            }).D(sv0.b(ac0.j(activity, Lifecycle.Event.ON_DESTROY)))).b(new a(activity), new b(activity, model));
        } else {
            if (existingLoadingDialog != null) {
                existingLoadingDialog.dismiss();
            }
            iin.e(activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_image_invalid));
        }
    }

    public final void g(@NotNull AppCompatActivity activity, @NotNull ShareImageModel model, @NotNull Function1<? super Boolean, Unit> onFinished) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        if (!model.a()) {
            onFinished.invoke(Boolean.FALSE);
        } else {
            d();
            generatingDisposable = ((mli) i(activity, model).t(oc0.b()).D(sv0.b(ac0.j(activity, Lifecycle.Event.ON_DESTROY)))).b(new c(activity, onFinished), new d(activity, model, onFinished));
        }
    }

    public final void h(AppCompatActivity activity, ShareImageModel model) {
        Postcard postcardA = u1.c().a("/watch_face/main/WatchFaceShareActivity");
        vdi vdiVar = vdi.a;
        Intrinsics.checkNotNull(postcardA);
        vdiVar.c(postcardA, model);
        postcardA.navigation(activity);
        hnp.a("ShareImageLauncher", "navigate share page previewPath=" + (model.getPreviewBitmapPath() != null) + " blurPath=" + (model.getBlurBitmapPath() != null));
    }

    public final lki<ShareImageModel> i(AppCompatActivity activity, final ShareImageModel model) {
        final Context applicationContext = activity.getApplicationContext();
        lki<ShareImageModel> lkiVarY = lki.q(new Callable() { // from class: com.oplus.aiunit.vision.sdi
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return tdi.j(applicationContext, model);
            }
        }).y(pz8.b("wf_share_preload"));
        Intrinsics.checkNotNullExpressionValue(lkiVarY, "subscribeOn(...)");
        return lkiVarY;
    }
}
