package com.heytap.health.watch.watchface.business.mine.sharecode.redeem;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemError;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemResourceResp;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.ResourceSource;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.utils.BiEventUtil;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.apg;
import com.oplus.aiunit.vision.cog;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.kog;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.qog;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.ufl;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.zai;
import com.oplus.aiunit.vision.zog;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u000bJ\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010!\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u0004\u0018\u00010\u0007*\u00020\fH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b'\u0010\u0003J\u0019\u0010*\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010(H\u0014¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b-\u0010\u000bJ\u0017\u0010.\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010\u000bJ\u000f\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u0010\u0003J\u0017\u00100\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b0\u0010\u000bJ\u0017\u00101\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b1\u0010\u000fJ\u0017\u00102\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b2\u0010\u000fJ\u000f\u00103\u001a\u00020\tH\u0016¢\u0006\u0004\b3\u0010\u0003R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010FR\u0016\u0010N\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/b;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/a;", "<init>", "()V", "", "h0", "()Z", "", "code", "", "w0", "(Ljava/lang/String;)V", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "resource", "u0", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;)V", "n0", "", StravaActivity.ERROR, "i0", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "k0", "(Ljava/lang/Throwable;)Z", "j0", "message", "t0", "l0", "(Ljava/lang/Throwable;)Ljava/lang/String;", "isSuccess", "", "failReason", "templateId", "wfName", "r0", "(ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "s0", "(Ljava/lang/Throwable;)I", "p0", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;)Ljava/lang/String;", "q0", "Landroid/os/Bundle;", "savedInstanceState", "C", "(Landroid/os/Bundle;)V", "rawCode", "S", "Q", ExifInterface.GPS_DIRECTION_TRUE, "U", "P", "R", "K", "Lcom/oplus/aiunit/vision/zog;", "u", "Lcom/oplus/aiunit/vision/zog;", "repository", "Lcom/oplus/aiunit/vision/cog;", "v", "Lcom/oplus/aiunit/vision/cog;", "actionRouter", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemInstallHelper;", "w", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemInstallHelper;", "installHelper", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c;", "x", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c;", "uiState", "Lio/reactivex/rxjava3/disposables/a;", "y", "Lio/reactivex/rxjava3/disposables/a;", "queryDisposable", "z", "downloadDisposable", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "resourceDownloadDisposable", "B", "Z", "redeemPageShowReported", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRedeemPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedeemPresenter.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,372:1\n1#2:373\n*E\n"})
/* loaded from: classes2.dex */
public final class b extends com.heytap.health.watch.watchface.business.mine.sharecode.redeem.a {

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public io.reactivex.rxjava3.disposables.a resourceDownloadDisposable;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean redeemPageShowReported;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final zog repository = new zog();

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final cog actionRouter = new cog();

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final RedeemInstallHelper installHelper = new RedeemInstallHelper();

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c uiState = new c.Input(null, null, 3, null);

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public io.reactivex.rxjava3.disposables.a queryDisposable;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public io.reactivex.rxjava3.disposables.a downloadDisposable;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public final /* synthetic */ RedeemResourceResp j;

        public a(RedeemResourceResp redeemResourceResp) {
            this.j = redeemResourceResp;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Unit it) {
            Intrinsics.checkNotNullParameter(it, "it");
            b bVar = b.this;
            String shareCode = this.j.getShareCode();
            RedeemResourceResp redeemResourceResp = this.j;
            bVar.uiState = new c.Success(shareCode, redeemResourceResp, apg.a(redeemResourceResp), false, false, b.this.l, 24, null);
            b.this.q0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.mine.sharecode.redeem.b$b, reason: collision with other inner class name */
    public static final class C0422b<T> implements a04 {
        public final /* synthetic */ RedeemResourceResp j;

        public C0422b(RedeemResourceResp redeemResourceResp) {
            this.j = redeemResourceResp;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            String str = b.this.k;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s453734476(...)");
            hnp.g(str, "reportDownload failed: " + error.getMessage());
            b bVar = b.this;
            String shareCode = this.j.getShareCode();
            RedeemResourceResp redeemResourceResp = this.j;
            bVar.uiState = new c.Success(shareCode, redeemResourceResp, apg.a(redeemResourceResp), false, false, b.this.l, 24, null);
            b.this.q0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ RedeemResourceResp j;
        public final /* synthetic */ Proto.DeviceInfo k;

        public c(RedeemResourceResp redeemResourceResp, Proto.DeviceInfo deviceInfo) {
            this.j = redeemResourceResp;
            this.k = deviceInfo;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Float progress) {
            Intrinsics.checkNotNullParameter(progress, "progress");
            b.this.uiState = new c.Downloading(this.j.getShareCode(), RangesKt.coerceIn(progress.floatValue(), 0.0f, 100.0f), this.j, this.k);
            b.this.q0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ RedeemResourceResp j;

        public d(RedeemResourceResp redeemResourceResp) {
            this.j = redeemResourceResp;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            String str = b.this.k;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s453734476(...)");
            hnp.b(str, "downloadResource failed: " + error.getMessage());
            b.this.U(this.j.getShareCode());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(RedeemResourceResp resource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            b bVar = b.this;
            bVar.r0(true, null, bVar.p0(resource), resource.getDialName());
            b.this.u0(resource);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T> implements a04 {
        public final /* synthetic */ String j;

        public f(String str) {
            this.j = str;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            String str = b.this.k;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s453734476(...)");
            hnp.b(str, "queryResourceByCode failed: " + error.getMessage());
            b bVar = b.this;
            bVar.r0(false, Integer.valueOf(bVar.s0(error)), null, null);
            b.this.i0(this.j, error);
        }
    }

    public static final Unit m0(b bVar, boolean z) {
        if (z) {
            qog qogVar = (qog) bVar.j();
            if (qogVar != null) {
                qogVar.O4();
            }
            return Unit.INSTANCE;
        }
        com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c cVar = bVar.uiState;
        c.Success success = cVar instanceof c.Success ? (c.Success) cVar : null;
        if (success != null) {
            bVar.uiState = c.Success.c(success, null, null, null, false, false, null, 55, null);
            bVar.q0();
        }
        iin.e(bVar.i().getString(R$string.watch_face_store_install_install_failed_error_tips));
        return Unit.INSTANCE;
    }

    public static final Unit o0(b bVar, boolean z) {
        if (z) {
            qog qogVar = (qog) bVar.j();
            if (qogVar != null) {
                qogVar.O4();
            }
            return Unit.INSTANCE;
        }
        com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c cVar = bVar.uiState;
        c.Success success = cVar instanceof c.Success ? (c.Success) cVar : null;
        if (success != null) {
            bVar.uiState = c.Success.c(success, null, null, null, false, false, null, 47, null);
            bVar.q0();
        }
        iin.e(bVar.i().getString(R$string.watch_face_store_install_install_failed_error_tips));
        return Unit.INSTANCE;
    }

    public static final void v0(b bVar, RedeemResourceResp redeemResourceResp) {
        bVar.n0(redeemResourceResp);
    }

    @Override // com.oplus.aiunit.vision.wg1
    public void C(@Nullable Bundle savedInstanceState) throws IOException {
        Intent intent;
        if (h0()) {
            Context contextI = i();
            String stringExtra = null;
            AppCompatActivity appCompatActivity = contextI instanceof AppCompatActivity ? (AppCompatActivity) contextI : null;
            if (appCompatActivity != null && (intent = appCompatActivity.getIntent()) != null) {
                stringExtra = intent.getStringExtra("code");
            }
            if (stringExtra == null) {
                stringExtra = "";
            }
            S(stringExtra);
        }
    }

    @Override // com.oplus.aiunit.vision.wg1
    public void K() {
        io.reactivex.rxjava3.disposables.a aVar = this.queryDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        io.reactivex.rxjava3.disposables.a aVar2 = this.downloadDisposable;
        if (aVar2 != null) {
            aVar2.dispose();
        }
        io.reactivex.rxjava3.disposables.a aVar3 = this.resourceDownloadDisposable;
        if (aVar3 != null) {
            aVar3.dispose();
        }
    }

    @Override // com.heytap.health.watch.watchface.business.mine.sharecode.redeem.a
    public void P(@NotNull RedeemResourceResp resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c cVar = this.uiState;
        c.Success success = cVar instanceof c.Success ? (c.Success) cVar : null;
        if (success == null || success.getIsApplying() || success.getIsEditing()) {
            return;
        }
        this.uiState = c.Success.c(success, null, null, null, true, false, null, 39, null);
        q0();
        RedeemInstallHelper redeemInstallHelper = this.installHelper;
        Context contextI = i();
        Intrinsics.checkNotNull(contextI, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        redeemInstallHelper.c((AppCompatActivity) contextI, this.l, resource, new Function1() { // from class: com.oplus.aiunit.vision.yog
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.watch.watchface.business.mine.sharecode.redeem.b.m0(this.i, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.business.mine.sharecode.redeem.a
    public void Q(@NotNull String code) throws IOException {
        Intrinsics.checkNotNullParameter(code, "code");
        if (this.uiState instanceof c.Downloading) {
            iin.e(i().getString(R$string.watch_face_redeem_downloading_busy));
            return;
        }
        String strB = zai.a.b(code);
        this.uiState = new c.Input(strB, null);
        q0();
        if (strB.length() == 6) {
            w0(strB);
        }
    }

    @Override // com.heytap.health.watch.watchface.business.mine.sharecode.redeem.a
    public void R(@NotNull RedeemResourceResp resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c cVar = this.uiState;
        c.Success success = cVar instanceof c.Success ? (c.Success) cVar : null;
        if (success == null || success.getIsApplying() || success.getIsEditing()) {
            return;
        }
        this.uiState = c.Success.c(success, null, null, null, false, true, null, 39, null);
        q0();
        cog cogVar = this.actionRouter;
        Context contextI = i();
        Intrinsics.checkNotNullExpressionValue(contextI, "getContext(...)");
        cogVar.a(contextI, this.l, resource, new Function1() { // from class: com.oplus.aiunit.vision.xog
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.watch.watchface.business.mine.sharecode.redeem.b.o0(this.i, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.business.mine.sharecode.redeem.a
    public void S(@NotNull String rawCode) throws IOException {
        Intrinsics.checkNotNullParameter(rawCode, "rawCode");
        if (this.uiState instanceof c.Downloading) {
            iin.e(i().getString(R$string.watch_face_redeem_downloading_busy));
            return;
        }
        String strB = zai.a.b(rawCode);
        if (strB.length() > 0) {
            Q(strB);
        } else {
            q0();
        }
    }

    @Override // com.heytap.health.watch.watchface.business.mine.sharecode.redeem.a
    public void T() {
        com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c cVar = this.uiState;
        c.LoadFailed loadFailed = cVar instanceof c.LoadFailed ? (c.LoadFailed) cVar : null;
        String code = loadFailed != null ? loadFailed.getCode() : null;
        if (code == null) {
            code = "";
        }
        if (!wrc.e()) {
            iin.e(i().getString(com.heytap.health.base.R$string.lib_base_network_error_and_tips));
            U(code);
            return;
        }
        this.uiState = new c.Input(code, null);
        q0();
        if (code.length() == 6) {
            w0(code);
        }
    }

    @Override // com.heytap.health.watch.watchface.business.mine.sharecode.redeem.a
    public void U(@NotNull String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.uiState = new c.LoadFailed(code);
        q0();
    }

    public final boolean h0() {
        String deviceMac = getDeviceMac();
        Proto.DeviceInfo deviceInfoS = s();
        if (deviceMac == null || StringsKt.isBlank(deviceMac) || deviceInfoS == null) {
            qog qogVar = (qog) j();
            if (qogVar != null) {
                qogVar.O4();
            }
            return false;
        }
        if (tkp.a(deviceMac).u6()) {
            return true;
        }
        iin.e(i().getString(R$string.watch_face_redeem_device_not_support));
        qog qogVar2 = (qog) j();
        if (qogVar2 != null) {
            qogVar2.O4();
        }
        return false;
    }

    public final void i0(String code, Throwable error) {
        if (k0(error)) {
            U(code);
        } else {
            t0(l0(error));
        }
    }

    public final boolean j0(Throwable error) {
        while (error != null) {
            if ((error instanceof UnknownHostException) || (error instanceof SocketTimeoutException) || (error instanceof IOException)) {
                return true;
            }
            error = error.getCause();
        }
        return false;
    }

    public final boolean k0(Throwable error) {
        if (!wrc.e()) {
            return true;
        }
        if (error instanceof RedeemError) {
            return false;
        }
        return j0(error);
    }

    public final String l0(Throwable error) {
        String str;
        if (error instanceof RedeemError.NotFound) {
            String string = i().getString(R$string.watch_face_redeem_error_not_found);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (error instanceof RedeemError.Expired) {
            String string2 = i().getString(R$string.watch_face_redeem_error_expired);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (error instanceof RedeemError.Paused) {
            String string3 = i().getString(R$string.watch_face_redeem_error_paused);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (error instanceof RedeemError.Offline) {
            String reason = ((RedeemError.Offline) error).getReason();
            if (reason != null) {
                str = StringsKt.isBlank(reason) ? null : reason;
                if (str != null) {
                    return str;
                }
            }
            String string4 = i().getString(R$string.watch_face_redeem_error_offline);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        if (error instanceof RedeemError.Unavailable) {
            String string5 = i().getString(R$string.watch_face_redeem_error_unavailable);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return string5;
        }
        if (error instanceof RedeemError.Incompatible) {
            String reason2 = ((RedeemError.Incompatible) error).getReason();
            if (!StringsKt.isBlank(reason2)) {
                return reason2;
            }
            String string6 = i().getString(R$string.watch_face_redeem_error_incompatible);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            return string6;
        }
        if (!(error instanceof RedeemError.Remote)) {
            String string7 = i().getString(R$string.watch_face_redeem_error_not_found);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            return string7;
        }
        String message = ((RedeemError.Remote) error).getMessage();
        if (message != null) {
            str = StringsKt.isBlank(message) ? null : message;
            if (str != null) {
                return str;
            }
        }
        String string8 = i().getString(R$string.watch_face_redeem_error_not_found);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        return string8;
    }

    public final void n0(RedeemResourceResp resource) {
        io.reactivex.rxjava3.disposables.a aVar = this.downloadDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.downloadDisposable = this.repository.c(resource.getShareId(), resource.getShareCode(), this.l).t(oc0.b()).b(new a(resource), new C0422b(resource));
    }

    public final String p0(RedeemResourceResp redeemResourceResp) {
        String templateId = redeemResourceResp.getTemplateId();
        if (templateId == null || StringsKt.isBlank(templateId)) {
            return null;
        }
        return templateId;
    }

    public final void q0() {
        qog qogVar = (qog) j();
        if (qogVar != null) {
            qogVar.U1(this.uiState);
        }
        qog qogVar2 = (qog) j();
        if (qogVar2 != null) {
            qogVar2.S5();
        }
    }

    public final void r0(boolean isSuccess, Integer failReason, String templateId, String wfName) {
        if (this.redeemPageShowReported) {
            return;
        }
        this.redeemPageShowReported = true;
        BiEventUtil.INSTANCE.r(isSuccess, failReason, templateId, wfName);
    }

    public final int s0(Throwable error) {
        if (error instanceof RedeemError) {
            return kog.a.a((RedeemError) error);
        }
        return 2;
    }

    public final void t0(String message) {
        this.uiState = new c.Input(this.uiState.getCode(), message);
        q0();
    }

    public final void u0(final RedeemResourceResp resource) {
        Proto.DeviceInfo deviceInfo = this.l;
        if (deviceInfo == null) {
            U(resource.getShareCode());
            return;
        }
        String strF = resource.getResourceSource() == ResourceSource.CREATION ? new ufl(deviceInfo).F() : null;
        this.uiState = new c.Downloading(resource.getShareCode(), 0.0f, resource, deviceInfo);
        q0();
        io.reactivex.rxjava3.disposables.a aVar = this.resourceDownloadDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.resourceDownloadDisposable = this.repository.a(resource, strF).h0(oc0.b()).B0(new c(resource, deviceInfo), new d(resource), new qr() { // from class: com.oplus.aiunit.vision.wog
            @Override // com.oplus.aiunit.vision.qr
            public final void run() {
                com.heytap.health.watch.watchface.business.mine.sharecode.redeem.b.v0(this.a, resource);
            }
        });
    }

    public final void w0(String code) {
        if (this.uiState instanceof c.Downloading) {
            iin.e(i().getString(R$string.watch_face_redeem_downloading_busy));
            return;
        }
        if (!zai.a(code)) {
            this.uiState = new c.Input(code, i().getString(R$string.watch_face_redeem_error_invalid_format));
            q0();
        } else {
            if (!wrc.e()) {
                U(code);
                return;
            }
            this.redeemPageShowReported = false;
            io.reactivex.rxjava3.disposables.a aVar = this.queryDisposable;
            if (aVar != null) {
                aVar.dispose();
            }
            this.queryDisposable = this.repository.b(code, this.l).t(oc0.b()).b(new e(), new f(code));
        }
    }
}
