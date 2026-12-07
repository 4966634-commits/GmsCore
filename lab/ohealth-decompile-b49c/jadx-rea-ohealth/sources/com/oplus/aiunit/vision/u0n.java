package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.os.Environment;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.ShareTaskStage;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.TemplateShareTaskManager;
import com.heytap.health.watch.watchface.business.mine.sharecode.create.template.TemplateSharePackager;
import com.heytap.health.watch.watchface.business.mine.sharecode.create.template.TemplateShareSession;
import com.heytap.health.watch.watchface.business.mine.sharecode.create.template.TemplateShareSessionStore;
import com.heytap.health.watch.watchface.network.bean.share.ShareCreateReq;
import com.heytap.health.watch.watchface.network.bean.share.ShareUploadFile;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.bei;
import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 .2\u00020\u0001:\u00015BÅ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004\u0012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0004\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0004\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004\u0012\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010 \u001a\u00020\u000f¢\u0006\u0004\b \u0010\u001eJ9\u0010&\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00052\u0006\u0010%\u001a\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010)J'\u0010,\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0011H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u000fH\u0002¢\u0006\u0004\b0\u0010\u001eJ\u000f\u00101\u001a\u00020\u000fH\u0002¢\u0006\u0004\b1\u0010\u001eJ\u0017\u00103\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u0017H\u0002¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00108R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108R \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00108R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00108R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00108R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00108R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00108R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00108R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010=R\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001b\u0010M\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010X\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Z\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010Y¨\u0006["}, d2 = {"Lcom/oplus/aiunit/vision/u0n;", "", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lkotlin/Function0;", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfoProvider", "Lcom/oplus/aiunit/vision/x2n;", "stateProvider", "Lcom/oplus/aiunit/vision/qnm;", "templateProvider", "", "Lcom/oplus/aiunit/vision/azm;", "previewFramesProvider", "Lkotlin/Function1;", "", "ensurePackageIdentity", "", "packageNameProvider", "templateShareDirPathProvider", "templateRootDirPathProvider", "templateTempDirPathProvider", "configFileNameProvider", "", "onBusyStateChanged", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "x", "()Z", "G", "()V", UserInfo.SEX_FEMALE, "r", "template", "state", "packageName", "device", "hash", "z", "(Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;Ljava/lang/String;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Ljava/lang/String;)V", "B", "(Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;)V", "", "shareDays", "I", "(Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;I)V", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;)V", "v", ExifInterface.LONGITUDE_EAST, "value", "y", "(Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/appcompat/app/AppCompatActivity;", "b", "Lkotlin/jvm/functions/Function0;", "c", "d", "e", "f", "Lkotlin/jvm/functions/Function1;", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "k", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/mei;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/mei;", "preSignUploader", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareSessionStore;", "n", "Lkotlin/Lazy;", "w", "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareSessionStore;", "sessionStore", "Lio/reactivex/rxjava3/disposables/a;", "o", "Lio/reactivex/rxjava3/disposables/a;", "flowDisposable", "Landroidx/appcompat/app/AlertDialog;", TtmlNode.TAG_P, "Landroidx/appcompat/app/AlertDialog;", "loadingDialog", "q", "Z", "busy", "Ljava/lang/String;", "pendingContentHash", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateShareFlowCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateShareFlowCoordinator.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareFlowCoordinator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,393:1\n1#2:394\n*E\n"})
/* loaded from: classes2.dex */
public final class u0n {
    public static final int t = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AppCompatActivity activity;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Proto.DeviceInfo> deviceInfoProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<TemplateUiState> stateProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<qnm> templateProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<List<TemplatePreviewFrame>> previewFramesProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<qnm, Unit> ensurePackageIdentity;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function0<String> packageNameProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function0<String> templateShareDirPathProvider;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function0<String> templateRootDirPathProvider;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function0<String> templateTempDirPathProvider;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Function0<String> configFileNameProvider;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Function1<Boolean, Unit> onBusyStateChanged;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final mei preSignUploader;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy sessionStore;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public io.reactivex.rxjava3.disposables.a flowDisposable;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public AlertDialog loadingDialog;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean busy;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public String pendingContentHash;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public static final b<T> i = new b<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            hnp.g("TemplateShareFlowCoordinator", "share cleanup failed: " + it.getMessage());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(File file) {
            u0n.this.v();
            u0n.this.y(false);
            iin.e(file.getAbsolutePath());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplateShareFlowCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateShareFlowCoordinator.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareFlowCoordinator$runDebugShareDump$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,393:1\n1#2:394\n*E\n"})
    public static final class d<T> implements a04 {
        public d() {
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            u0n.this.v();
            u0n.this.y(false);
            hnp.b("TemplateShareFlowCoordinator", "template share debug dump failed: " + error.getMessage());
            String message = error.getMessage();
            if (message == null) {
                message = u0n.this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_submit_failed);
                Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
            } else {
                if (StringsKt.isBlank(message)) {
                    message = null;
                }
                if (message == null) {
                }
            }
            iin.e(message);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public final /* synthetic */ qnm j;
        public final /* synthetic */ TemplateUiState k;
        public final /* synthetic */ String l;
        public final /* synthetic */ Proto.DeviceInfo m;

        public e(qnm qnmVar, TemplateUiState templateUiState, String str, Proto.DeviceInfo deviceInfo) {
            this.j = qnmVar;
            this.k = templateUiState;
            this.l = str;
            this.m = deviceInfo;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(String str) throws Resources.NotFoundException {
            u0n u0nVar = u0n.this;
            qnm qnmVar = this.j;
            TemplateUiState templateUiState = this.k;
            String str2 = this.l;
            Proto.DeviceInfo deviceInfo = this.m;
            Intrinsics.checkNotNull(str);
            u0nVar.z(qnmVar, templateUiState, str2, deviceInfo, str);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T> implements a04 {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            u0n.this.v();
            u0n.this.y(false);
            hnp.b("TemplateShareFlowCoordinator", "template share fingerprint failed: " + error.getMessage());
            iin.e(u0n.this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_submit_failed));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T, R> implements g98 {
        public final /* synthetic */ String j;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a<T, R> implements g98 {
            public final /* synthetic */ u0n i;
            public final /* synthetic */ String j;

            public a(u0n u0nVar, String str) {
                this.i = u0nVar;
                this.j = str;
            }

            @Override // com.oplus.aiunit.vision.g98
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PreparedShare apply(TemplateSharePreSignSession session) {
                Intrinsics.checkNotNullParameter(session, "session");
                File file = new File((String) this.i.templateShareDirPathProvider.invoke());
                h0n h0nVar = h0n.a;
                File fileE = h0nVar.e(file, this.j);
                File fileD = h0nVar.d(file, this.j, session.getShareId());
                if (fileD != null) {
                    fileE = fileD;
                }
                String strB = TemplateSharePackager.a.b(fileE);
                if (strB == null) {
                    hnp.g("TemplateShareFlowCoordinator", "share preview missing pkg=" + this.j + " dir=" + fileE.getAbsolutePath());
                }
                return new PreparedShare(strB, fileE, fileD != null, session);
            }
        }

        public g(String str) {
            this.j = str;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final lli<? extends PreparedShare> apply(List<ShareUploadFile> list) {
            mei meiVar = u0n.this.preSignUploader;
            Intrinsics.checkNotNull(list);
            return meiVar.g(list).s(new a(u0n.this, this.j));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplateShareFlowCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateShareFlowCoordinator.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/create/template/TemplateShareFlowCoordinator$submitShare$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,393:1\n1#2:394\n*E\n"})
    public static final class h<T> implements a04 {
        public final /* synthetic */ String i;
        public final /* synthetic */ u0n j;
        public final /* synthetic */ int k;
        public final /* synthetic */ qnm l;
        public final /* synthetic */ Ref.BooleanRef m;

        public h(String str, u0n u0nVar, int i, qnm qnmVar, Ref.BooleanRef booleanRef) {
            this.i = str;
            this.j = u0nVar;
            this.k = i;
            this.l = qnmVar;
            this.m = booleanRef;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(PreparedShare prepared) {
            Intrinsics.checkNotNullParameter(prepared, "prepared");
            String previewPath = prepared.getPreviewPath();
            File packageDir = prepared.getPackageDir();
            TemplateSharePreSignSession session = prepared.getSession();
            String strI = v4n.a.i(this.i, (String) this.j.templateShareDirPathProvider.invoke());
            ShareCreateReq shareCreateReqA = i0n.a.a(this.j.activity, (Proto.DeviceInfo) this.j.deviceInfoProvider.invoke(), this.k, new SharePreSignSession(session.getShareId(), session.getPreUploadId()), strI, this.l);
            bei beiVar = bei.a;
            long shareId = session.getShareId();
            String absolutePath = packageDir.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            String str = this.i;
            String strJ = this.l.j();
            beiVar.j(new bei.Entry(shareId, absolutePath, str, !StringsKt.isBlank(strJ) ? strJ : null, (String) this.j.configFileNameProvider.invoke(), 0L, prepared.getPerShareDir(), null, Opcodes.IF_ICMPNE, null));
            TemplateShareTaskManager templateShareTaskManager = TemplateShareTaskManager.a;
            long shareId2 = session.getShareId();
            String shareCode = session.getShareCode();
            ShareTaskStage shareTaskStage = ShareTaskStage.PRESIGNED;
            String str2 = this.j.pendingContentHash;
            String strJ2 = this.l.j();
            if (StringsKt.isBlank(strJ2)) {
                strJ2 = null;
            }
            String str3 = this.i;
            Proto.DeviceInfo deviceInfo = (Proto.DeviceInfo) this.j.deviceInfoProvider.invoke();
            String deviceMac = deviceInfo != null ? deviceInfo.getDeviceMac() : null;
            String str4 = strJ2;
            int i = this.k;
            String absolutePath2 = packageDir.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            templateShareTaskManager.n0(new ActiveShareTask(shareId2, shareCode, shareTaskStage, str2, str4, str3, deviceMac, strI, i, previewPath, absolutePath2, prepared.getPerShareDir(), (String) this.j.configFileNameProvider.invoke(), session.getZipPath(), session.getUploadUrl(), session.getOcsUrl(), session.getPreUploadId(), session.getContentMd5Base64(), session.getFileSize(), shareCreateReqA, System.currentTimeMillis(), null, null, false, false, null, 65011712, null));
            this.m.element = true;
            this.j.v();
            this.j.y(false);
            hci.a.a(this.j.activity, session.getShareId(), "template_edit_share", previewPath);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class i<T> implements a04 {
        public final /* synthetic */ Ref.BooleanRef i;
        public final /* synthetic */ u0n j;
        public final /* synthetic */ String k;

        public i(Ref.BooleanRef booleanRef, u0n u0nVar, String str) {
            this.i = booleanRef;
            this.j = u0nVar;
            this.k = str;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            if (!this.i.element) {
                this.j.s(this.k);
            }
            this.j.v();
            this.j.y(false);
            hnp.b("TemplateShareFlowCoordinator", "template share presign failed: " + error.getMessage());
            String string = this.j.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_submit_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iin.e(wci.a(error, string));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u0n(@NotNull AppCompatActivity activity, @NotNull Function0<Proto.DeviceInfo> deviceInfoProvider, @NotNull Function0<TemplateUiState> stateProvider, @NotNull Function0<qnm> templateProvider, @NotNull Function0<? extends List<TemplatePreviewFrame>> previewFramesProvider, @NotNull Function1<? super qnm, Unit> ensurePackageIdentity, @NotNull Function0<String> packageNameProvider, @NotNull Function0<String> templateShareDirPathProvider, @NotNull Function0<String> templateRootDirPathProvider, @NotNull Function0<String> templateTempDirPathProvider, @NotNull Function0<String> configFileNameProvider, @NotNull Function1<? super Boolean, Unit> onBusyStateChanged) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(deviceInfoProvider, "deviceInfoProvider");
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        Intrinsics.checkNotNullParameter(templateProvider, "templateProvider");
        Intrinsics.checkNotNullParameter(previewFramesProvider, "previewFramesProvider");
        Intrinsics.checkNotNullParameter(ensurePackageIdentity, "ensurePackageIdentity");
        Intrinsics.checkNotNullParameter(packageNameProvider, "packageNameProvider");
        Intrinsics.checkNotNullParameter(templateShareDirPathProvider, "templateShareDirPathProvider");
        Intrinsics.checkNotNullParameter(templateRootDirPathProvider, "templateRootDirPathProvider");
        Intrinsics.checkNotNullParameter(templateTempDirPathProvider, "templateTempDirPathProvider");
        Intrinsics.checkNotNullParameter(configFileNameProvider, "configFileNameProvider");
        Intrinsics.checkNotNullParameter(onBusyStateChanged, "onBusyStateChanged");
        this.activity = activity;
        this.deviceInfoProvider = deviceInfoProvider;
        this.stateProvider = stateProvider;
        this.templateProvider = templateProvider;
        this.previewFramesProvider = previewFramesProvider;
        this.ensurePackageIdentity = ensurePackageIdentity;
        this.packageNameProvider = packageNameProvider;
        this.templateShareDirPathProvider = templateShareDirPathProvider;
        this.templateRootDirPathProvider = templateRootDirPathProvider;
        this.templateTempDirPathProvider = templateTempDirPathProvider;
        this.configFileNameProvider = configFileNameProvider;
        this.onBusyStateChanged = onBusyStateChanged;
        this.preSignUploader = new mei();
        this.sessionStore = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.q0n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u0n.D(this.i);
            }
        });
        this.pendingContentHash = "";
    }

    public static final Unit A(u0n u0nVar, qnm qnmVar, TemplateUiState templateUiState, int i2) {
        u0nVar.I(qnmVar, templateUiState, i2);
        return Unit.INSTANCE;
    }

    public static final File C(u0n u0nVar, qnm qnmVar, TemplateUiState templateUiState, String str) {
        TemplateSharePackager.a.a(u0nVar.activity, qnmVar, templateUiState, str, u0nVar.templateShareDirPathProvider.invoke(), u0nVar.templateRootDirPathProvider.invoke(), u0nVar.templateTempDirPathProvider.invoke(), u0nVar.configFileNameProvider.invoke(), u0nVar.previewFramesProvider.invoke(), u0nVar.deviceInfoProvider.invoke());
        File fileE = h0n.a.e(new File(u0nVar.templateShareDirPathProvider.invoke()), str);
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        j0n j0nVar = j0n.a;
        Intrinsics.checkNotNull(externalStoragePublicDirectory);
        return j0nVar.b(fileE, j0nVar.c(externalStoragePublicDirectory, str));
    }

    public static final TemplateShareSessionStore D(u0n u0nVar) {
        return new TemplateShareSessionStore(u0nVar.activity);
    }

    public static final String H(qnm qnmVar, TemplateUiState templateUiState, String str, Proto.DeviceInfo deviceInfo) {
        return m0n.a.f(qnmVar, templateUiState, str, deviceInfo);
    }

    public static final List J(u0n u0nVar, qnm qnmVar, TemplateUiState templateUiState, String str) {
        return TemplateSharePackager.a.a(u0nVar.activity, qnmVar, templateUiState, str, u0nVar.templateShareDirPathProvider.invoke(), u0nVar.templateRootDirPathProvider.invoke(), u0nVar.templateTempDirPathProvider.invoke(), u0nVar.configFileNameProvider.invoke(), u0nVar.previewFramesProvider.invoke(), u0nVar.deviceInfoProvider.invoke()).a();
    }

    public static final void t(String str, String str2) {
        h0n.a.b(new File(str), str2);
    }

    public static final void u() {
    }

    public final void B(final qnm template, final TemplateUiState state) {
        this.ensurePackageIdentity.invoke(template);
        final String strInvoke = this.packageNameProvider.invoke();
        if (strInvoke != null) {
            if (StringsKt.isBlank(strInvoke)) {
                strInvoke = null;
            }
            if (strInvoke != null) {
                if (TemplateShareTaskManager.a.u(strInvoke) != null) {
                    iin.e(this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_code_status_preparing_desc));
                    return;
                }
                E();
                y(true);
                io.reactivex.rxjava3.disposables.a aVar = this.flowDisposable;
                if (aVar != null) {
                    aVar.dispose();
                }
                this.flowDisposable = lki.q(new Callable() { // from class: com.oplus.aiunit.vision.o0n
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return u0n.C(this.i, template, state, strInvoke);
                    }
                }).y(pz8.b("wf_template_share_debug")).t(oc0.b()).b(new c(), new d());
                return;
            }
        }
        iin.e(this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_submit_failed));
    }

    public final void E() {
        AlertDialog alertDialog = this.loadingDialog;
        if (alertDialog == null) {
            this.loadingDialog = af2.a.b(this.activity, com.heytap.health.watch.watchface.R$string.watch_face_loading);
        } else {
            if (alertDialog.isShowing()) {
                return;
            }
            af2.a.e(alertDialog);
        }
    }

    public final void F() {
        qnm qnmVarInvoke = this.templateProvider.invoke();
        TemplateUiState templateUiStateInvoke = this.stateProvider.invoke();
        if (qnmVarInvoke == null || templateUiStateInvoke == null) {
            iin.e(this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_submit_failed));
        } else {
            B(qnmVarInvoke, templateUiStateInvoke);
        }
    }

    public final void G() {
        if (x()) {
            return;
        }
        final qnm qnmVarInvoke = this.templateProvider.invoke();
        final TemplateUiState templateUiStateInvoke = this.stateProvider.invoke();
        if (qnmVarInvoke == null || templateUiStateInvoke == null) {
            iin.e(this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_submit_failed));
            return;
        }
        this.ensurePackageIdentity.invoke(qnmVarInvoke);
        String strInvoke = this.packageNameProvider.invoke();
        if (strInvoke != null) {
            if (StringsKt.isBlank(strInvoke)) {
                strInvoke = null;
            }
            final String str = strInvoke;
            if (str != null) {
                final Proto.DeviceInfo deviceInfoInvoke = this.deviceInfoProvider.invoke();
                E();
                y(true);
                io.reactivex.rxjava3.disposables.a aVar = this.flowDisposable;
                if (aVar != null) {
                    aVar.dispose();
                }
                this.flowDisposable = lki.q(new Callable() { // from class: com.oplus.aiunit.vision.n0n
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return u0n.H(qnmVarInvoke, templateUiStateInvoke, str, deviceInfoInvoke);
                    }
                }).y(pz8.b("wf_share_fp")).t(oc0.b()).b(new e(qnmVarInvoke, templateUiStateInvoke, str, deviceInfoInvoke), new f());
                return;
            }
        }
        iin.e(this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_submit_failed));
    }

    public final void I(final qnm template, final TemplateUiState state, int shareDays) {
        this.ensurePackageIdentity.invoke(template);
        String strInvoke = this.packageNameProvider.invoke();
        if (strInvoke != null) {
            if (StringsKt.isBlank(strInvoke)) {
                strInvoke = null;
            }
            final String str = strInvoke;
            if (str != null) {
                E();
                y(true);
                io.reactivex.rxjava3.disposables.a aVar = this.flowDisposable;
                if (aVar != null) {
                    aVar.dispose();
                }
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                this.flowDisposable = lki.q(new Callable() { // from class: com.oplus.aiunit.vision.r0n
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return u0n.J(this.i, template, state, str);
                    }
                }).o(new g(str)).y(pz8.b("wf_template_share")).t(oc0.b()).b(new h(str, this, shareDays, template, booleanRef), new i(booleanRef, this, str));
                return;
            }
        }
        v();
        y(false);
        iin.e(this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_submit_failed));
    }

    public final void r() {
        io.reactivex.rxjava3.disposables.a aVar = this.flowDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.flowDisposable = null;
        v();
        y(false);
    }

    public final void s(final String packageName) {
        final String strInvoke = this.templateShareDirPathProvider.invoke();
        sk3.f(new qr() { // from class: com.oplus.aiunit.vision.s0n
            @Override // com.oplus.aiunit.vision.qr
            public final void run() {
                u0n.t(strInvoke, packageName);
            }
        }).k(pz8.b("wf_template_share_cleanup")).i(new qr() { // from class: com.oplus.aiunit.vision.t0n
            @Override // com.oplus.aiunit.vision.qr
            public final void run() {
                u0n.u();
            }
        }, b.i);
        qom.e(strInvoke, packageName);
    }

    public final void v() {
        AlertDialog alertDialog = this.loadingDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    public final TemplateShareSessionStore w() {
        return (TemplateShareSessionStore) this.sessionStore.getValue();
    }

    public final boolean x() {
        if (this.busy) {
            return true;
        }
        io.reactivex.rxjava3.disposables.a aVar = this.flowDisposable;
        return (aVar == null || aVar.isDisposed()) ? false : true;
    }

    public final void y(boolean value) {
        if (this.busy == value) {
            return;
        }
        this.busy = value;
        this.onBusyStateChanged.invoke(Boolean.valueOf(value));
    }

    public final void z(final qnm template, final TemplateUiState state, String packageName, Proto.DeviceInfo device, String hash) throws Resources.NotFoundException {
        TemplateShareTaskManager templateShareTaskManager = TemplateShareTaskManager.a;
        ActiveShareTask activeShareTaskN = templateShareTaskManager.N(hash);
        if (activeShareTaskN != null) {
            v();
            y(false);
            hci.a.a(this.activity, activeShareTaskN.getShareId(), "template_edit_share", activeShareTaskN.getPreviewPath());
            return;
        }
        TemplateShareSession templateShareSessionD = w().d(template.j(), packageName, device != null ? device.getDeviceMac() : null);
        if (templateShareSessionD != null && templateShareSessionD.getShareId() > 0 && Intrinsics.areEqual(templateShareSessionD.getContentHash(), hash)) {
            v();
            y(false);
            hci.b(hci.a, this.activity, templateShareSessionD.getShareId(), "template_edit_share", null, 8, null);
            return;
        }
        ActiveShareTask activeShareTaskU = templateShareTaskManager.u(packageName);
        if (activeShareTaskU != null) {
            v();
            y(false);
            iin.e(this.activity.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_pending_snackbar_message));
            hci.a.a(this.activity, activeShareTaskU.getShareId(), "template_edit_share", activeShareTaskU.getPreviewPath());
            return;
        }
        this.pendingContentHash = hash;
        cci cciVar = cci.a;
        if (cciVar.d()) {
            v();
            y(false);
        }
        cciVar.b(this.activity, new Function1() { // from class: com.oplus.aiunit.vision.p0n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return u0n.A(this.i, template, state, ((Integer) obj).intValue());
            }
        });
    }
}
