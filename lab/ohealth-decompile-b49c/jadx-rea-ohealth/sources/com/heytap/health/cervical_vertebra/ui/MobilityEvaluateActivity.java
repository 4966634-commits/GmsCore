package com.heytap.health.cervical_vertebra.ui;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.callback.NavCallback;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.gson.Gson;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpineAction;
import com.heytap.databaseengine.model.cervicalspine.DetectType;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.cervical_vertebra.R$color;
import com.heytap.health.cervical_vertebra.R$id;
import com.heytap.health.cervical_vertebra.R$layout;
import com.heytap.health.cervical_vertebra.R$string;
import com.heytap.health.cervical_vertebra.bean.HandsetEvent;
import com.heytap.health.cervical_vertebra.datamodel.MediaConfig;
import com.heytap.health.cervical_vertebra.datamodel.MobilityResponseBean;
import com.heytap.health.cervical_vertebra.datamodel.PrepareMediaBean;
import com.heytap.health.cervical_vertebra.datamodel.Procedure;
import com.heytap.health.cervical_vertebra.datamodel.ProcedureBean;
import com.heytap.health.cervical_vertebra.ui.MobilityEvaluateActivity;
import com.heytap.health.cervical_vertebra.usecase.VideoUseCase;
import com.heytap.health.cervical_vertebra.viewmodel.CalibrationDetectViewModel;
import com.heytap.health.cervical_vertebra.viewmodel.MobilityEvaluateViewModel;
import com.heytap.health.cervical_vertebra.viewmodel.MobilityIntroViewModel;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.rpc.host.RespMsgResult;
import com.heytap.sporthealth.blib.weiget.player.IVideoListener;
import com.heytap.sporthealth.blib.weiget.player.PlayerView;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hqo;
import com.oplus.aiunit.vision.jbc;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.u1;
import com.platform.account.webview.constant.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.Charsets;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/cervicalVertebra/CervicalVertebraMobilityEvaluateActivity")
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n*\u0002\u0088\u0001\b\u0007\u0018\u0000 \u0098\u00012\u00020\u0001:\u0002\u0099\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010\u0003J\u0019\u0010*\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010(H\u0014¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0004H\u0014¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\u0004H\u0014¢\u0006\u0004\b-\u0010\u0003J\u000f\u0010.\u001a\u00020\u0004H\u0014¢\u0006\u0004\b.\u0010\u0003J!\u00102\u001a\u00020\r2\u0006\u0010/\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0004H\u0014¢\u0006\u0004\b4\u0010\u0003R\u0016\u00107\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u0016\u0010>\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00109R\u0016\u0010@\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00109R\u0016\u0010B\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00109R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u00109R\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020H0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010^\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010DR\u0014\u0010b\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\ba\u0010DR\u0016\u0010d\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010DR\u0014\u0010f\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\be\u0010DR\u0016\u0010j\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u001b\u0010p\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u0016\u0010t\u001a\u00020q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010x\u001a\u00020u8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010|\u001a\u00020y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bz\u0010{R\u0015\u0010\u0080\u0001\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001a\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0086\u0001\u001a\u00020}8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\u007fR\u0017\u0010\u0087\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00109R\u0018\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001c\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001c\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0092\u0001R\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0092\u0001¨\u0006\u009a\u0001"}, d2 = {"Lcom/heytap/health/cervical_vertebra/ui/MobilityEvaluateActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initToolbar", "initView", "hb", "", "resultCode", "yb", "(Ljava/lang/Integer;)V", "fb", "", "Fb", "()Z", "Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;", "procedure", "cb", "(Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;)Z", "Wa", "mb", "Eb", "Lcom/heytap/health/rpc/host/b;", "result", "Db", "(Lcom/heytap/health/rpc/host/b;)V", "Lcom/heytap/health/cervical_vertebra/datamodel/MobilityResponseBean;", "responseBean", "Za", "(Lcom/heytap/health/cervical_vertebra/datamodel/MobilityResponseBean;)V", "", NotificationCompat.CATEGORY_MESSAGE, "Xa", "(Ljava/lang/String;)V", "nb", "wb", "bb", "tb", "qb", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "onPause", "onStop", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "onDestroy", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "fromPage", "j", "Z", "mResumed", "k", "hasStarted", CmcdData.STREAM_TYPE_LIVE, "isHandsetReady", CmcdData.OBJECT_TYPE_MANIFEST, "handsetReConnect", "n", "hasReceivedResult", "o", "I", TtmlNode.TAG_P, "canConsumeResult", "", "Lcom/heytap/databaseengine/model/cervicalspine/DetectType;", "q", "Ljava/util/List;", "resultList", "r", "Lcom/heytap/databaseengine/model/cervicalspine/DetectType;", "singleDetectResult", "Lcom/heytap/health/cervical_vertebra/usecase/VideoUseCase;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/cervical_vertebra/usecase/VideoUseCase;", "videoUseCase", "Lcom/oplus/aiunit/vision/hqo;", "t", "Lcom/oplus/aiunit/vision/hqo;", "voicePlayer", "Landroid/media/AudioManager;", "u", "Landroid/media/AudioManager;", "mAudioManager", "Landroid/media/AudioFocusRequest;", "v", "Landroid/media/AudioFocusRequest;", "focusRequest", "w", IpInfo.COLUMN_FAIL_COUNT, "x", "FAIL_COUNT_MAX", "y", "skipCount", "z", "SKIP_COUNT_MAX", "Lcom/oplus/aiunit/vision/jbc;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/oplus/aiunit/vision/jbc;", "evaluateCard", "Lcom/google/gson/Gson;", "B", "Lkotlin/Lazy;", "db", "()Lcom/google/gson/Gson;", "gson", "Ljava/util/Timer;", "C", "Ljava/util/Timer;", "timer", "Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityEvaluateViewModel;", "D", "Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityEvaluateViewModel;", "viewModel", "Lcom/heytap/health/cervical_vertebra/viewmodel/CalibrationDetectViewModel;", ExifInterface.LONGITUDE_EAST, "Lcom/heytap/health/cervical_vertebra/viewmodel/CalibrationDetectViewModel;", "calibrationDetectViewModel", "Landroid/os/Handler;", UserInfo.SEX_FEMALE, "Landroid/os/Handler;", "mainHandler", "Landroid/os/HandlerThread;", "G", "Landroid/os/HandlerThread;", "handlerThread", "H", "backHandler", "shouldSendEndCommand", "com/heytap/health/cervical_vertebra/ui/MobilityEvaluateActivity$e", "L", "Lcom/heytap/health/cervical_vertebra/ui/MobilityEvaluateActivity$e;", "videoListener", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "M", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "afChangeListener", "Landroidx/appcompat/app/AlertDialog;", "Q", "Landroidx/appcompat/app/AlertDialog;", "errorDialog", "R", "interruptDialog", ExifInterface.LONGITUDE_WEST, "interceptDialog", "X", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobilityEvaluateActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobilityEvaluateActivity.kt\ncom/heytap/health/cervical_vertebra/ui/MobilityEvaluateActivity\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,768:1\n434#2:769\n507#2,5:770\n*S KotlinDebug\n*F\n+ 1 MobilityEvaluateActivity.kt\ncom/heytap/health/cervical_vertebra/ui/MobilityEvaluateActivity\n*L\n245#1:769\n245#1:770,5\n*E\n"})
/* loaded from: classes8.dex */
public final class MobilityEvaluateActivity extends BaseActivity {

    /* renamed from: A, reason: from kotlin metadata */
    public jbc evaluateCard;

    /* renamed from: D, reason: from kotlin metadata */
    public MobilityEvaluateViewModel viewModel;

    /* renamed from: E, reason: from kotlin metadata */
    public CalibrationDetectViewModel calibrationDetectViewModel;

    /* renamed from: G, reason: from kotlin metadata */
    public HandlerThread handlerThread;

    /* renamed from: H, reason: from kotlin metadata */
    public Handler backHandler;

    /* renamed from: I, reason: from kotlin metadata */
    public volatile boolean shouldSendEndCommand;

    /* renamed from: Q, reason: from kotlin metadata */
    @Nullable
    public AlertDialog errorDialog;

    /* renamed from: R, reason: from kotlin metadata */
    @Nullable
    public AlertDialog interruptDialog;

    /* renamed from: W, reason: from kotlin metadata */
    @Nullable
    public AlertDialog interceptDialog;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean mResumed;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean hasStarted;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean handsetReConnect;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean hasReceivedResult;

    /* renamed from: o, reason: from kotlin metadata */
    public int resultCode;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public DetectType singleDetectResult;

    /* renamed from: u, reason: from kotlin metadata */
    public AudioManager mAudioManager;

    /* renamed from: v, reason: from kotlin metadata */
    public AudioFocusRequest focusRequest;

    /* renamed from: w, reason: from kotlin metadata */
    public int failCount;

    /* renamed from: y, reason: from kotlin metadata */
    public int skipCount;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public String fromPage = "";

    /* renamed from: l, reason: from kotlin metadata */
    public boolean isHandsetReady = true;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean canConsumeResult = true;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final List<DetectType> resultList = new ArrayList();

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final VideoUseCase videoUseCase = new VideoUseCase();

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final hqo voicePlayer = new hqo();

    /* renamed from: x, reason: from kotlin metadata */
    public final int FAIL_COUNT_MAX = 3;

    /* renamed from: z, reason: from kotlin metadata */
    public final int SKIP_COUNT_MAX = 1;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final Lazy gson = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yac
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MobilityEvaluateActivity.eb();
        }
    });

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public Timer timer = new Timer();

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final e videoListener = new e();

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final AudioManager.OnAudioFocusChangeListener afChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.oplus.aiunit.vision.zac
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(int i) {
            MobilityEvaluateActivity.Ua(this.i, i);
        }
    };

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Procedure.values().length];
            try {
                iArr[Procedure.PREPARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Procedure.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/cervical_vertebra/ui/MobilityEvaluateActivity$c", "Lcom/alibaba/android/arouter/facade/callback/NavCallback;", "Lcom/alibaba/android/arouter/facade/Postcard;", "postcard", "", "onFound", "(Lcom/alibaba/android/arouter/facade/Postcard;)V", "onArrival", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends NavCallback {
        public c() {
        }

        @Override // com.alibaba.android.arouter.facade.callback.NavCallback, com.alibaba.android.arouter.facade.callback.NavigationCallback
        public void onArrival(Postcard postcard) {
            MobilityEvaluateActivity.this.finish();
            if (Intrinsics.areEqual(MobilityEvaluateActivity.this.fromPage, "/cervicalVertebra/CervicalVertebraMobilityIntroActivity")) {
                bt.j().g(MobilityIntroActivity.class);
            }
        }

        @Override // com.alibaba.android.arouter.facade.callback.NavCallback, com.alibaba.android.arouter.facade.callback.NavigationCallback
        public void onFound(Postcard postcard) {
            if (Intrinsics.areEqual(MobilityEvaluateActivity.this.fromPage, "/cervicalVertebra/CervicalVertebraMobilityResultsActivity")) {
                bt.j().g(MobilityResultsActivity.class);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public d(Function1 function) {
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

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/heytap/health/cervical_vertebra/ui/MobilityEvaluateActivity$e", "Lcom/heytap/sporthealth/blib/weiget/player/IVideoListener;", "", "onStart", "()V", "onPause", "onComplete", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements IVideoListener {
        public e() {
        }

        public static final void d(MobilityEvaluateActivity mobilityEvaluateActivity) {
            f2b.c("MobilityEvaluateActivity", "开始校准");
            mobilityEvaluateActivity.canConsumeResult = true;
            CalibrationDetectViewModel calibrationDetectViewModel = mobilityEvaluateActivity.calibrationDetectViewModel;
            if (calibrationDetectViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("calibrationDetectViewModel");
                calibrationDetectViewModel = null;
            }
            calibrationDetectViewModel.M();
        }

        public static final void e(MobilityEvaluateActivity mobilityEvaluateActivity) {
            MobilityEvaluateViewModel mobilityEvaluateViewModel = mobilityEvaluateActivity.viewModel;
            if (mobilityEvaluateViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                mobilityEvaluateViewModel = null;
            }
            mobilityEvaluateViewModel.D();
            mobilityEvaluateActivity.shouldSendEndCommand = true;
        }

        public static final void f(MobilityEvaluateActivity mobilityEvaluateActivity) {
            mobilityEvaluateActivity.canConsumeResult = true;
            MobilityEvaluateViewModel mobilityEvaluateViewModel = mobilityEvaluateActivity.viewModel;
            if (mobilityEvaluateViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                mobilityEvaluateViewModel = null;
            }
            mobilityEvaluateViewModel.C();
            mobilityEvaluateActivity.shouldSendEndCommand = false;
        }

        @Override // com.heytap.sporthealth.blib.weiget.player.IVideoListener
        public void onComplete() {
            f2b.c("MobilityEvaluateActivity", "onComplete: video complete. hasReceivedResult=" + MobilityEvaluateActivity.this.hasReceivedResult);
            if (MobilityEvaluateActivity.this.hasReceivedResult) {
                if (MobilityEvaluateActivity.this.resultCode == 1) {
                    List list = MobilityEvaluateActivity.this.resultList;
                    DetectType detectType = MobilityEvaluateActivity.this.singleDetectResult;
                    Intrinsics.checkNotNull(detectType);
                    list.add(detectType);
                    MobilityEvaluateViewModel mobilityEvaluateViewModel = MobilityEvaluateActivity.this.viewModel;
                    if (mobilityEvaluateViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        mobilityEvaluateViewModel = null;
                    }
                    mobilityEvaluateViewModel.z();
                }
                MobilityEvaluateActivity.this.hasReceivedResult = false;
            }
        }

        @Override // com.heytap.sporthealth.blib.weiget.player.IVideoListener
        public void onPause() {
            f2b.c("MobilityEvaluateActivity", "onPause: video pause");
        }

        @Override // com.heytap.sporthealth.blib.weiget.player.IVideoListener
        public void onStart() {
            f2b.c("MobilityEvaluateActivity", "onStart: video start. hasReceivedResult=" + MobilityEvaluateActivity.this.hasReceivedResult);
            if (MobilityEvaluateActivity.this.hasReceivedResult) {
                return;
            }
            MobilityEvaluateViewModel mobilityEvaluateViewModel = MobilityEvaluateActivity.this.viewModel;
            Handler handler = null;
            MobilityEvaluateViewModel mobilityEvaluateViewModel2 = null;
            if (mobilityEvaluateViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                mobilityEvaluateViewModel = null;
            }
            Procedure value = mobilityEvaluateViewModel.t().getValue();
            Intrinsics.checkNotNull(value);
            Procedure procedure = value;
            if (procedure != Procedure.PREPARE) {
                int iOrdinal = procedure.ordinal() - 1;
                MobilityEvaluateViewModel mobilityEvaluateViewModel3 = MobilityEvaluateActivity.this.viewModel;
                if (mobilityEvaluateViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    mobilityEvaluateViewModel3 = null;
                }
                ProcedureBean procedureBean = mobilityEvaluateViewModel3.y().get(iOrdinal);
                Handler handler2 = MobilityEvaluateActivity.this.backHandler;
                if (handler2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backHandler");
                    handler2 = null;
                }
                final MobilityEvaluateActivity mobilityEvaluateActivity = MobilityEvaluateActivity.this;
                handler2.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.hbc
                    @Override // java.lang.Runnable
                    public final void run() {
                        MobilityEvaluateActivity.e.e(mobilityEvaluateActivity);
                    }
                }, procedureBean.getStartTimeMillis());
                Handler handler3 = MobilityEvaluateActivity.this.backHandler;
                if (handler3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backHandler");
                } else {
                    handler = handler3;
                }
                final MobilityEvaluateActivity mobilityEvaluateActivity2 = MobilityEvaluateActivity.this;
                handler.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.ibc
                    @Override // java.lang.Runnable
                    public final void run() {
                        MobilityEvaluateActivity.e.f(mobilityEvaluateActivity2);
                    }
                }, procedureBean.getEndTimeMillis());
                return;
            }
            MobilityEvaluateViewModel mobilityEvaluateViewModel4 = MobilityEvaluateActivity.this.viewModel;
            if (mobilityEvaluateViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                mobilityEvaluateViewModel4 = null;
            }
            MediaConfig mediaConfigX = mobilityEvaluateViewModel4.getMediaConfig();
            Intrinsics.checkNotNull(mediaConfigX);
            f2b.c("MobilityEvaluateActivity", "准备阶段开始时间: " + mediaConfigX.getPrepareMedia().getStartTimeMillis());
            Handler handler4 = MobilityEvaluateActivity.this.backHandler;
            if (handler4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backHandler");
                handler4 = null;
            }
            final MobilityEvaluateActivity mobilityEvaluateActivity3 = MobilityEvaluateActivity.this;
            Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.gbc
                @Override // java.lang.Runnable
                public final void run() {
                    MobilityEvaluateActivity.e.d(mobilityEvaluateActivity3);
                }
            };
            MobilityEvaluateViewModel mobilityEvaluateViewModel5 = MobilityEvaluateActivity.this.viewModel;
            if (mobilityEvaluateViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                mobilityEvaluateViewModel2 = mobilityEvaluateViewModel5;
            }
            MediaConfig mediaConfigX2 = mobilityEvaluateViewModel2.getMediaConfig();
            Intrinsics.checkNotNull(mediaConfigX2);
            handler4.postDelayed(runnable, mediaConfigX2.getPrepareMedia().getStartTimeMillis());
        }
    }

    public static final void Ab(MobilityEvaluateActivity mobilityEvaluateActivity) throws IllegalStateException, Resources.NotFoundException {
        mobilityEvaluateActivity.wb();
    }

    public static final void Bb(MobilityEvaluateActivity mobilityEvaluateActivity) {
        MobilityEvaluateViewModel mobilityEvaluateViewModel = mobilityEvaluateActivity.viewModel;
        if (mobilityEvaluateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityEvaluateViewModel = null;
        }
        mobilityEvaluateViewModel.z();
    }

    public static final void Cb(MobilityEvaluateActivity mobilityEvaluateActivity, MediaConfig mediaConfig) throws Resources.NotFoundException {
        mobilityEvaluateActivity.voicePlayer.n(MobilityIntroViewModel.INSTANCE.a(), mediaConfig.getErrorAudio().getFileName());
        jbc jbcVar = mobilityEvaluateActivity.evaluateCard;
        MobilityEvaluateViewModel mobilityEvaluateViewModel = null;
        if (jbcVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("evaluateCard");
            jbcVar = null;
        }
        MobilityEvaluateViewModel mobilityEvaluateViewModel2 = mobilityEvaluateActivity.viewModel;
        if (mobilityEvaluateViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            mobilityEvaluateViewModel = mobilityEvaluateViewModel2;
        }
        Procedure value = mobilityEvaluateViewModel.t().getValue();
        Intrinsics.checkNotNull(value);
        jbcVar.q(value);
        mobilityEvaluateActivity.nb();
    }

    private final void Eb() {
        Handler handler = this.backHandler;
        MobilityEvaluateViewModel mobilityEvaluateViewModel = null;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backHandler");
            handler = null;
        }
        handler.removeCallbacksAndMessages(null);
        MobilityEvaluateViewModel mobilityEvaluateViewModel2 = this.viewModel;
        if (mobilityEvaluateViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            mobilityEvaluateViewModel = mobilityEvaluateViewModel2;
        }
        mobilityEvaluateViewModel.A();
        this.hasReceivedResult = false;
    }

    public static final void Ua(final MobilityEvaluateActivity mobilityEvaluateActivity, int i) {
        if (i == -2 || i == -1) {
            f2b.o("MobilityEvaluateActivity", "afChangeListener 音频监听失去焦点");
            mobilityEvaluateActivity.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.oac
                @Override // java.lang.Runnable
                public final void run() throws IllegalStateException, Resources.NotFoundException {
                    MobilityEvaluateActivity.Va(this.i);
                }
            });
        }
    }

    public static final void Va(MobilityEvaluateActivity mobilityEvaluateActivity) throws IllegalStateException, Resources.NotFoundException {
        mobilityEvaluateActivity.tb();
        mobilityEvaluateActivity.mb();
    }

    public static final void Ya(MobilityEvaluateActivity mobilityEvaluateActivity, MediaConfig mediaConfig) throws IllegalStateException, Resources.NotFoundException {
        MobilityEvaluateViewModel mobilityEvaluateViewModel = mobilityEvaluateActivity.viewModel;
        MobilityEvaluateViewModel mobilityEvaluateViewModel2 = null;
        if (mobilityEvaluateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityEvaluateViewModel = null;
        }
        Procedure value = mobilityEvaluateViewModel.t().getValue();
        Intrinsics.checkNotNull(value);
        int iOrdinal = value.ordinal() - 1;
        MobilityEvaluateViewModel mobilityEvaluateViewModel3 = mobilityEvaluateActivity.viewModel;
        if (mobilityEvaluateViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityEvaluateViewModel3 = null;
        }
        ProcedureBean procedureBean = mobilityEvaluateViewModel3.y().get(iOrdinal);
        VideoUseCase videoUseCase = mobilityEvaluateActivity.videoUseCase;
        String filePath = procedureBean.getResetVideo().getFilePath();
        Intrinsics.checkNotNull(filePath);
        videoUseCase.b(filePath);
        mobilityEvaluateActivity.voicePlayer.n(MobilityIntroViewModel.INSTANCE.a(), mediaConfig.getErrorAudio().getFileName());
        jbc jbcVar = mobilityEvaluateActivity.evaluateCard;
        if (jbcVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("evaluateCard");
            jbcVar = null;
        }
        MobilityEvaluateViewModel mobilityEvaluateViewModel4 = mobilityEvaluateActivity.viewModel;
        if (mobilityEvaluateViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            mobilityEvaluateViewModel2 = mobilityEvaluateViewModel4;
        }
        Procedure value2 = mobilityEvaluateViewModel2.t().getValue();
        Intrinsics.checkNotNull(value2);
        jbcVar.q(value2);
        switch (mobilityEvaluateActivity.resultCode) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
                mobilityEvaluateActivity.nb();
                break;
            case 1:
                break;
            case 6:
            case 7:
                mobilityEvaluateActivity.tb();
                break;
            default:
                mobilityEvaluateActivity.wb();
                break;
        }
    }

    public static final void ab(MobilityEvaluateActivity mobilityEvaluateActivity, MediaConfig mediaConfig, MobilityResponseBean mobilityResponseBean) {
        MobilityEvaluateViewModel mobilityEvaluateViewModel = mobilityEvaluateActivity.viewModel;
        MobilityEvaluateViewModel mobilityEvaluateViewModel2 = null;
        if (mobilityEvaluateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityEvaluateViewModel = null;
        }
        Procedure value = mobilityEvaluateViewModel.t().getValue();
        Intrinsics.checkNotNull(value);
        int iOrdinal = value.ordinal();
        MobilityEvaluateViewModel mobilityEvaluateViewModel3 = mobilityEvaluateActivity.viewModel;
        if (mobilityEvaluateViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityEvaluateViewModel3 = null;
        }
        ProcedureBean procedureBean = mobilityEvaluateViewModel3.y().get(iOrdinal - 1);
        VideoUseCase videoUseCase = mobilityEvaluateActivity.videoUseCase;
        String filePath = procedureBean.getResetVideo().getFilePath();
        Intrinsics.checkNotNull(filePath);
        videoUseCase.b(filePath);
        mobilityEvaluateActivity.voicePlayer.n(MobilityIntroViewModel.INSTANCE.a(), mediaConfig.getSuccessAudio().getFileName());
        jbc jbcVar = mobilityEvaluateActivity.evaluateCard;
        if (jbcVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("evaluateCard");
            jbcVar = null;
        }
        MobilityEvaluateViewModel mobilityEvaluateViewModel4 = mobilityEvaluateActivity.viewModel;
        if (mobilityEvaluateViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            mobilityEvaluateViewModel2 = mobilityEvaluateViewModel4;
        }
        Procedure value2 = mobilityEvaluateViewModel2.t().getValue();
        Intrinsics.checkNotNull(value2);
        jbcVar.s(value2, MathKt.roundToInt(mobilityResponseBean.getAngle()) + "°");
    }

    public static final Gson eb() {
        return new Gson();
    }

    private final void fb() {
        String strH = oea.h(getIntent(), "pageFrom");
        if (strH == null) {
            strH = "";
        }
        this.fromPage = strH;
        MobilityEvaluateViewModel mobilityEvaluateViewModel = this.viewModel;
        if (mobilityEvaluateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityEvaluateViewModel = null;
        }
        mobilityEvaluateViewModel.s();
    }

    public static final void gb(MobilityEvaluateActivity mobilityEvaluateActivity, View view) throws IllegalStateException, Resources.NotFoundException {
        mobilityEvaluateActivity.qb();
    }

    public static final Unit ib(MobilityEvaluateActivity mobilityEvaluateActivity, Procedure procedure) throws IllegalStateException, Resources.NotFoundException {
        if (!mobilityEvaluateActivity.isHandsetReady) {
            mobilityEvaluateActivity.wb();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNull(procedure);
        mobilityEvaluateActivity.cb(procedure);
        return Unit.INSTANCE;
    }

    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.toolbar_mobility_evaluate);
        cOUIToolbar.setTitle(getString(R$string.health_cervical_vertebra_mobility_evaluate));
        initToolbar(this, cOUIToolbar, true);
        cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.abc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IllegalStateException, Resources.NotFoundException {
                MobilityEvaluateActivity.gb(this.i, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initView() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_cervical_mobility_evaluate_video_container);
        jbc jbcVar = null;
        PlayerView playerView = new PlayerView(this, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
        linearLayout.addView(playerView);
        this.videoUseCase.c(playerView);
        playerView.setVideoListener(this.videoListener);
        this.evaluateCard = new jbc();
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R$id.ll_mobility_evaluate_container);
        LayoutInflater layoutInflater = getLayoutInflater();
        jbc jbcVar2 = this.evaluateCard;
        if (jbcVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("evaluateCard");
            jbcVar2 = null;
        }
        View viewInflate = layoutInflater.inflate(jbcVar2.e(), linearLayout2);
        jbc jbcVar3 = this.evaluateCard;
        if (jbcVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("evaluateCard");
        } else {
            jbcVar = jbcVar3;
        }
        Intrinsics.checkNotNull(viewInflate);
        jbcVar.k(this, viewInflate);
        hb();
    }

    public static final Unit jb(MobilityEvaluateActivity mobilityEvaluateActivity, RespMsgResult respMsgResult) {
        if (mobilityEvaluateActivity.canConsumeResult) {
            Intrinsics.checkNotNull(respMsgResult);
            mobilityEvaluateActivity.Db(respMsgResult);
        }
        return Unit.INSTANCE;
    }

    public static final Unit kb(MobilityEvaluateActivity mobilityEvaluateActivity, HandsetEvent handsetEvent) throws IllegalStateException, Resources.NotFoundException, IOException {
        f2b.c("MobilityEvaluateActivity", "handsetEvent data=" + handsetEvent);
        Integer connectStatus = handsetEvent.getConnectStatus();
        boolean z = false;
        if (connectStatus != null && connectStatus.intValue() == 2) {
            String wearStatus = handsetEvent.getWearStatus();
            if (wearStatus != null) {
                StringBuilder sb = new StringBuilder();
                int length = wearStatus.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = wearStatus.charAt(i);
                    if (cCharAt == '2') {
                        sb.append(cCharAt);
                    }
                }
                String string = sb.toString();
                if (!TextUtils.isEmpty(string) && Integer.parseInt(string) == 22) {
                    z = true;
                }
                mobilityEvaluateActivity.isHandsetReady = z;
            }
        } else {
            mobilityEvaluateActivity.isHandsetReady = false;
        }
        if (mobilityEvaluateActivity.isHandsetReady) {
            mobilityEvaluateActivity.handsetReConnect = true;
            if (mobilityEvaluateActivity.mResumed) {
                mobilityEvaluateActivity.bb();
                if (mobilityEvaluateActivity.errorDialog == null && mobilityEvaluateActivity.interceptDialog == null && mobilityEvaluateActivity.interruptDialog == null) {
                    mobilityEvaluateActivity.Eb();
                }
            }
        } else {
            mobilityEvaluateActivity.wb();
        }
        return Unit.INSTANCE;
    }

    public static final Unit lb(MobilityEvaluateActivity mobilityEvaluateActivity, Integer num) {
        f2b.c("MobilityEvaluateActivity", "mCalibrationDetectLiveData resultCode=" + num);
        if (mobilityEvaluateActivity.canConsumeResult && mobilityEvaluateActivity.isHandsetReady) {
            mobilityEvaluateActivity.yb(num);
        }
        return Unit.INSTANCE;
    }

    public static final void ob(MobilityEvaluateActivity mobilityEvaluateActivity, DialogInterface dialogInterface, int i) {
        mobilityEvaluateActivity.errorDialog = null;
        pqc.a().a("moduleid", 3).c("position1", 2);
        mobilityEvaluateActivity.Eb();
    }

    public static final void pb(MobilityEvaluateActivity mobilityEvaluateActivity, DialogInterface dialogInterface, int i) {
        pqc.a().a("moduleid", 3).c("position1", 1);
        mobilityEvaluateActivity.finish();
    }

    public static final void rb(MobilityEvaluateActivity mobilityEvaluateActivity, DialogInterface dialogInterface, int i) {
        mobilityEvaluateActivity.interceptDialog = null;
        pqc.a().a("moduleid", 5).c("position1", 2);
        mobilityEvaluateActivity.Eb();
    }

    public static final void sb(MobilityEvaluateActivity mobilityEvaluateActivity, DialogInterface dialogInterface, int i) {
        pqc.a().a("moduleid", 5).c("position1", 1);
        mobilityEvaluateActivity.finish();
    }

    public static final void ub(MobilityEvaluateActivity mobilityEvaluateActivity, DialogInterface dialogInterface, int i) {
        mobilityEvaluateActivity.interruptDialog = null;
        mobilityEvaluateActivity.Eb();
    }

    public static final void vb(MobilityEvaluateActivity mobilityEvaluateActivity, DialogInterface dialogInterface, int i) {
        mobilityEvaluateActivity.finish();
    }

    public static final void xb(MobilityEvaluateActivity mobilityEvaluateActivity, DialogInterface dialogInterface, int i) {
        pqc.a().a("moduleid", 4).b();
        mobilityEvaluateActivity.finish();
    }

    public static final void zb(MobilityEvaluateActivity mobilityEvaluateActivity) throws IllegalStateException, Resources.NotFoundException {
        mobilityEvaluateActivity.tb();
    }

    public final void Db(RespMsgResult result) {
        this.hasReceivedResult = true;
        if (!result.c()) {
            if (result.b()) {
                this.resultCode = -1;
                Xa("连接失败");
                return;
            } else {
                if (result.d()) {
                    this.resultCode = -1;
                    Xa("连接超时");
                    return;
                }
                return;
            }
        }
        RpcMsg rspMsg = result.getRspMsg();
        byte[] data = rspMsg != null ? rspMsg.getData() : null;
        if (data == null) {
            Xa("没有response");
            return;
        }
        MobilityResponseBean mobilityResponseBean = (MobilityResponseBean) db().fromJson(new String(data, Charsets.UTF_8), MobilityResponseBean.class);
        this.resultCode = mobilityResponseBean.getResultCode();
        if (mobilityResponseBean.getResultCode() == 1) {
            Intrinsics.checkNotNull(mobilityResponseBean);
            Za(mobilityResponseBean);
            return;
        }
        Xa("错误码=" + mobilityResponseBean.getResultCode());
    }

    public final boolean Fb() {
        AudioManager audioManager = this.mAudioManager;
        AudioFocusRequest audioFocusRequest = null;
        if (audioManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAudioManager");
            audioManager = null;
        }
        AudioFocusRequest audioFocusRequest2 = this.focusRequest;
        if (audioFocusRequest2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusRequest");
            audioFocusRequest2 = null;
        }
        int iRequestAudioFocus = audioManager.requestAudioFocus(audioFocusRequest2);
        if (iRequestAudioFocus == 2) {
            AudioManager audioManager2 = this.mAudioManager;
            if (audioManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAudioManager");
                audioManager2 = null;
            }
            AudioFocusRequest audioFocusRequest3 = this.focusRequest;
            if (audioFocusRequest3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("focusRequest");
            } else {
                audioFocusRequest = audioFocusRequest3;
            }
            audioManager2.abandonAudioFocusRequest(audioFocusRequest);
        }
        return iRequestAudioFocus == 1;
    }

    public final void Wa() {
        f2b.o("MobilityEvaluateActivity", "completeEvaluate: 完成检测");
        CervicalSpineAction cervicalSpineAction = new CervicalSpineAction(null, null, null, System.currentTimeMillis(), this.resultList, 7, null);
        MobilityEvaluateViewModel mobilityEvaluateViewModel = this.viewModel;
        if (mobilityEvaluateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityEvaluateViewModel = null;
        }
        mobilityEvaluateViewModel.B(this.resultList);
        u1.c().a("/cervicalVertebra/CervicalVertebraMobilityResultsActivity").withParcelable("evaluate_data", cervicalSpineAction).navigation(this, new c());
    }

    public final void Xa(String msg) {
        int i;
        f2b.g("MobilityEvaluateActivity", "评估失败，msg=" + msg);
        pqc.a aVarA = pqc.c().a("moduleid", 1);
        MobilityEvaluateViewModel mobilityEvaluateViewModel = this.viewModel;
        MobilityEvaluateViewModel mobilityEvaluateViewModel2 = null;
        if (mobilityEvaluateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityEvaluateViewModel = null;
        }
        Procedure value = mobilityEvaluateViewModel.t().getValue();
        Intrinsics.checkNotNull(value);
        aVarA.a("position1", value.name()).c("position2", msg);
        int i2 = this.failCount + 1;
        this.failCount = i2;
        if (i2 < this.FAIL_COUNT_MAX || (i = this.skipCount) >= this.SKIP_COUNT_MAX) {
            MobilityEvaluateViewModel mobilityEvaluateViewModel3 = this.viewModel;
            if (mobilityEvaluateViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                mobilityEvaluateViewModel2 = mobilityEvaluateViewModel3;
            }
            final MediaConfig mediaConfigX = mobilityEvaluateViewModel2.getMediaConfig();
            Intrinsics.checkNotNull(mediaConfigX);
            this.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.qac
                @Override // java.lang.Runnable
                public final void run() throws IllegalStateException, Resources.NotFoundException {
                    MobilityEvaluateActivity.Ya(this.i, mediaConfigX);
                }
            });
            return;
        }
        this.failCount = 0;
        this.skipCount = i + 1;
        jbc jbcVar = this.evaluateCard;
        if (jbcVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("evaluateCard");
            jbcVar = null;
        }
        MobilityEvaluateViewModel mobilityEvaluateViewModel4 = this.viewModel;
        if (mobilityEvaluateViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityEvaluateViewModel4 = null;
        }
        Procedure value2 = mobilityEvaluateViewModel4.t().getValue();
        Intrinsics.checkNotNull(value2);
        jbcVar.r(value2);
        this.hasReceivedResult = false;
        MobilityEvaluateViewModel mobilityEvaluateViewModel5 = this.viewModel;
        if (mobilityEvaluateViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            mobilityEvaluateViewModel2 = mobilityEvaluateViewModel5;
        }
        mobilityEvaluateViewModel2.z();
    }

    public final void Za(final MobilityResponseBean responseBean) {
        this.singleDetectResult = new DetectType(responseBean.getDetectType(), MathKt.roundToInt(responseBean.getAngle()));
        this.failCount = 0;
        MobilityEvaluateViewModel mobilityEvaluateViewModel = this.viewModel;
        if (mobilityEvaluateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityEvaluateViewModel = null;
        }
        final MediaConfig mediaConfigX = mobilityEvaluateViewModel.getMediaConfig();
        Intrinsics.checkNotNull(mediaConfigX);
        this.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.pac
            @Override // java.lang.Runnable
            public final void run() {
                MobilityEvaluateActivity.ab(this.i, mediaConfigX, responseBean);
            }
        });
    }

    public final void bb() {
        AlertDialog alertDialog;
        if (isFinishing() || isDestroyed() || (alertDialog = this.interruptDialog) == null) {
            return;
        }
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.interruptDialog = null;
    }

    public final boolean cb(Procedure procedure) throws Resources.NotFoundException {
        f2b.o("MobilityEvaluateActivity", "evaluating procedure: " + procedure);
        try {
            int i = b.$EnumSwitchMapping$0[procedure.ordinal()];
            jbc jbcVar = null;
            if (i != 1) {
                if (i == 2) {
                    Wa();
                    return true;
                }
                if (!Fb()) {
                    f2b.g("MobilityEvaluateActivity", "requestAudioFocus: 音频焦点抢占失败");
                    nb();
                    mb();
                    return false;
                }
                int iOrdinal = procedure.ordinal();
                MobilityEvaluateViewModel mobilityEvaluateViewModel = this.viewModel;
                if (mobilityEvaluateViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    mobilityEvaluateViewModel = null;
                }
                ProcedureBean procedureBean = mobilityEvaluateViewModel.y().get(iOrdinal - 1);
                VideoUseCase videoUseCase = this.videoUseCase;
                String filePath = procedureBean.getActionVideo().getFilePath();
                Intrinsics.checkNotNull(filePath);
                videoUseCase.b(filePath);
                this.voicePlayer.n(MobilityIntroViewModel.INSTANCE.a(), procedureBean.getAudio().getFileName());
            } else {
                if (!Fb()) {
                    nb();
                    mb();
                    return false;
                }
                MobilityEvaluateViewModel mobilityEvaluateViewModel2 = this.viewModel;
                if (mobilityEvaluateViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    mobilityEvaluateViewModel2 = null;
                }
                MediaConfig mediaConfigX = mobilityEvaluateViewModel2.getMediaConfig();
                Intrinsics.checkNotNull(mediaConfigX);
                PrepareMediaBean prepareMedia = mediaConfigX.getPrepareMedia();
                VideoUseCase videoUseCase2 = this.videoUseCase;
                String filePath2 = prepareMedia.getActionVideo().getFilePath();
                Intrinsics.checkNotNull(filePath2);
                videoUseCase2.b(filePath2);
                this.voicePlayer.n(MobilityIntroViewModel.INSTANCE.a(), prepareMedia.getActionAudio().getFileName());
            }
            jbc jbcVar2 = this.evaluateCard;
            if (jbcVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("evaluateCard");
            } else {
                jbcVar = jbcVar2;
            }
            jbcVar.p(procedure);
            return true;
        } catch (Exception e2) {
            f2b.h("MobilityEvaluateActivity", procedure + " error. Exception: ", e2);
            nb();
            return false;
        }
    }

    public final Gson db() {
        return (Gson) this.gson.getValue();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void hb() {
        MobilityEvaluateViewModel mobilityEvaluateViewModel = (MobilityEvaluateViewModel) ViewModelProviders.of(this).get(MobilityEvaluateViewModel.class);
        this.viewModel = mobilityEvaluateViewModel;
        CalibrationDetectViewModel calibrationDetectViewModel = null;
        if (mobilityEvaluateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityEvaluateViewModel = null;
        }
        mobilityEvaluateViewModel.t().observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.bbc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MobilityEvaluateActivity.ib(this.i, (Procedure) obj);
            }
        }));
        MobilityEvaluateViewModel mobilityEvaluateViewModel2 = this.viewModel;
        if (mobilityEvaluateViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityEvaluateViewModel2 = null;
        }
        mobilityEvaluateViewModel2.u().observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.cbc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MobilityEvaluateActivity.jb(this.i, (RespMsgResult) obj);
            }
        }));
        MobilityEvaluateViewModel mobilityEvaluateViewModel3 = this.viewModel;
        if (mobilityEvaluateViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityEvaluateViewModel3 = null;
        }
        mobilityEvaluateViewModel3.v().observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.dbc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MobilityEvaluateActivity.kb(this.i, (HandsetEvent) obj);
            }
        }));
        CalibrationDetectViewModel calibrationDetectViewModel2 = (CalibrationDetectViewModel) ViewModelProviders.of(this).get(CalibrationDetectViewModel.class);
        this.calibrationDetectViewModel = calibrationDetectViewModel2;
        if (calibrationDetectViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("calibrationDetectViewModel");
        } else {
            calibrationDetectViewModel = calibrationDetectViewModel2;
        }
        calibrationDetectViewModel.K().observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.ebc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MobilityEvaluateActivity.lb(this.i, (Integer) obj);
            }
        }));
        getLifecycle().addObserver(this.videoUseCase);
    }

    public final void mb() throws IllegalStateException {
        f2b.v("MobilityEvaluateActivity", "pauseEvaluate: 暂停检测");
        this.canConsumeResult = false;
        this.voicePlayer.m();
        this.videoUseCase.a();
        Handler handler = this.backHandler;
        MobilityEvaluateViewModel mobilityEvaluateViewModel = null;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backHandler");
            handler = null;
        }
        handler.removeCallbacksAndMessages(null);
        this.mainHandler.removeCallbacksAndMessages(null);
        MobilityEvaluateViewModel mobilityEvaluateViewModel2 = this.viewModel;
        if (mobilityEvaluateViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            mobilityEvaluateViewModel2 = null;
        }
        if (mobilityEvaluateViewModel2.t().getValue() != Procedure.PREPARE) {
            MobilityEvaluateViewModel mobilityEvaluateViewModel3 = this.viewModel;
            if (mobilityEvaluateViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                mobilityEvaluateViewModel3 = null;
            }
            if (mobilityEvaluateViewModel3.t().getValue() == Procedure.END || !this.shouldSendEndCommand) {
                return;
            }
            MobilityEvaluateViewModel mobilityEvaluateViewModel4 = this.viewModel;
            if (mobilityEvaluateViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                mobilityEvaluateViewModel = mobilityEvaluateViewModel4;
            }
            mobilityEvaluateViewModel.C();
            this.shouldSendEndCommand = false;
        }
    }

    public final void nb() throws Resources.NotFoundException {
        if (!isFinishing() && !isDestroyed() && this.interruptDialog == null && this.errorDialog == null && this.interceptDialog == null) {
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this);
            cOUIAlertDialogBuilder.setTitle(getString(R$string.health_cervical_vertebra_evaluate_failure_title));
            cOUIAlertDialogBuilder.setMessage(getString(R$string.health_cervical_vertebra_evaluate_failure_msg));
            cOUIAlertDialogBuilder.setPositiveButton(getString(R$string.health_cervical_vertebra_evaluate_failure_btn), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.lac
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MobilityEvaluateActivity.ob(this.i, dialogInterface, i);
                }
            });
            cOUIAlertDialogBuilder.setNegativeButton(R$string.health_cervical_vertebra_mobility_exit_confirm, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.wac
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MobilityEvaluateActivity.pb(this.i, dialogInterface, i);
                }
            });
            cOUIAlertDialogBuilder.setCancelable(false);
            AlertDialog alertDialogShow = cOUIAlertDialogBuilder.show();
            Button button = alertDialogShow.getButton(-1);
            int i = R$color.health_cervical_vertebra_intro_evaluate;
            button.setTextColor(getColor(i));
            alertDialogShow.getButton(-2).setTextColor(getColor(i));
            this.errorDialog = alertDialogShow;
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        getWindow().addFlags(128);
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_cervical_vertebra_activity_mobility_evaluate);
        Object systemService = getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.mAudioManager = (AudioManager) systemService;
        HandlerThread handlerThread = new HandlerThread("cervical_vertebra");
        this.handlerThread = handlerThread;
        handlerThread.start();
        HandlerThread handlerThread2 = this.handlerThread;
        Handler handler = null;
        if (handlerThread2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handlerThread");
            handlerThread2 = null;
        }
        this.backHandler = new Handler(handlerThread2.getLooper());
        AudioFocusRequest.Builder acceptsDelayedFocusGain = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setAcceptsDelayedFocusGain(true);
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.afChangeListener;
        Handler handler2 = this.backHandler;
        if (handler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backHandler");
        } else {
            handler = handler2;
        }
        AudioFocusRequest audioFocusRequestBuild = acceptsDelayedFocusGain.setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
        Intrinsics.checkNotNullExpressionValue(audioFocusRequestBuild, "build(...)");
        this.focusRequest = audioFocusRequestBuild;
        initToolbar();
        initView();
        fb();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IllegalStateException, InterruptedException {
        super.onDestroy();
        this.timer.cancel();
        this.mainHandler.removeCallbacksAndMessages(null);
        this.voicePlayer.p();
        HandlerThread handlerThread = this.handlerThread;
        if (handlerThread == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handlerThread");
            handlerThread = null;
        }
        handlerThread.quitSafely();
        try {
            HandlerThread handlerThread2 = this.handlerThread;
            if (handlerThread2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handlerThread");
                handlerThread2 = null;
            }
            handlerThread2.join();
            Handler handler = this.backHandler;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backHandler");
                handler = null;
            }
            handler.removeCallbacksAndMessages(null);
        } catch (InterruptedException e2) {
            f2b.h("MobilityEvaluateActivity", "handlerThread join error: ", e2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, @Nullable KeyEvent event) throws IllegalStateException, Resources.NotFoundException {
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        qb();
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws IllegalStateException {
        super.onPause();
        this.mResumed = false;
        mb();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws Resources.NotFoundException {
        super.onResume();
        this.mResumed = true;
        if (!this.hasStarted) {
            MobilityEvaluateViewModel mobilityEvaluateViewModel = this.viewModel;
            if (mobilityEvaluateViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                mobilityEvaluateViewModel = null;
            }
            mobilityEvaluateViewModel.E();
            this.hasStarted = true;
            return;
        }
        if (this.handsetReConnect) {
            bb();
            Eb();
            this.handsetReConnect = false;
        } else if (this.isHandsetReady) {
            nb();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        AudioManager audioManager = this.mAudioManager;
        AudioFocusRequest audioFocusRequest = null;
        if (audioManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAudioManager");
            audioManager = null;
        }
        AudioFocusRequest audioFocusRequest2 = this.focusRequest;
        if (audioFocusRequest2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusRequest");
        } else {
            audioFocusRequest = audioFocusRequest2;
        }
        audioManager.abandonAudioFocusRequest(audioFocusRequest);
    }

    public final void qb() throws IllegalStateException, Resources.NotFoundException {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        mb();
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this);
        cOUIAlertDialogBuilder.setTitle(getString(R$string.health_cervical_vertebra_mobility_exit_title));
        cOUIAlertDialogBuilder.setMessage(getString(R$string.health_cervical_vertebra_mobility_exit_content));
        cOUIAlertDialogBuilder.setPositiveButton(getString(R$string.health_cervical_vertebra_mobility_exit_continue), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.fbc
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MobilityEvaluateActivity.rb(this.i, dialogInterface, i);
            }
        });
        cOUIAlertDialogBuilder.setNegativeButton(getString(R$string.health_cervical_vertebra_mobility_exit_confirm), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.mac
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                MobilityEvaluateActivity.sb(this.i, dialogInterface, i);
            }
        });
        cOUIAlertDialogBuilder.setCancelable(false);
        AlertDialog alertDialogShow = cOUIAlertDialogBuilder.show();
        Button button = alertDialogShow.getButton(-1);
        int i = R$color.health_cervical_vertebra_intro_evaluate;
        button.setTextColor(getColor(i));
        alertDialogShow.getButton(-2).setTextColor(getColor(i));
        this.interceptDialog = alertDialogShow;
    }

    public final void tb() throws IllegalStateException, Resources.NotFoundException {
        if (!isFinishing() && !isDestroyed() && this.interruptDialog == null && this.errorDialog == null && this.interceptDialog == null) {
            mb();
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this);
            cOUIAlertDialogBuilder.setTitle(getString(R$string.health_cervical_vertebra_evaluate_interrupt_title));
            cOUIAlertDialogBuilder.setMessage(getString(R$string.health_cervical_vertebra_evaluate_interrupt_by_music_msg));
            cOUIAlertDialogBuilder.setPositiveButton(getString(R$string.health_cervical_vertebra_evaluate_failure_btn), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.rac
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MobilityEvaluateActivity.ub(this.i, dialogInterface, i);
                }
            });
            cOUIAlertDialogBuilder.setNegativeButton(getString(R$string.health_cervical_vertebra_evaluate_interrupt_btn), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.sac
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MobilityEvaluateActivity.vb(this.i, dialogInterface, i);
                }
            });
            cOUIAlertDialogBuilder.setCancelable(false);
            AlertDialog alertDialogShow = cOUIAlertDialogBuilder.show();
            Button button = alertDialogShow.getButton(-1);
            int i = R$color.health_cervical_vertebra_intro_evaluate;
            button.setTextColor(getColor(i));
            alertDialogShow.getButton(-2).setTextColor(getColor(i));
            this.interruptDialog = alertDialogShow;
        }
    }

    public final void wb() throws IllegalStateException, Resources.NotFoundException {
        Button button;
        if (!isFinishing() && !isDestroyed() && this.interruptDialog == null && this.errorDialog == null && this.interceptDialog == null) {
            mb();
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this);
            cOUIAlertDialogBuilder.setTitle(getString(R$string.health_cervical_vertebra_evaluate_interrupt_title));
            cOUIAlertDialogBuilder.setMessage(getString(R$string.health_cervical_vertebra_evaluate_interrupt_msg));
            cOUIAlertDialogBuilder.setNeutralButton(getString(R$string.health_cervical_vertebra_evaluate_interrupt_btn), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.nac
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MobilityEvaluateActivity.xb(this.i, dialogInterface, i);
                }
            });
            cOUIAlertDialogBuilder.setCancelable(false);
            AlertDialog alertDialogShow = cOUIAlertDialogBuilder.show();
            this.interruptDialog = alertDialogShow;
            if (alertDialogShow == null || (button = alertDialogShow.getButton(-3)) == null) {
                return;
            }
            button.setTextColor(getColor(R$color.health_cervical_vertebra_intro_evaluate));
        }
    }

    public final void yb(Integer resultCode) {
        MobilityEvaluateViewModel mobilityEvaluateViewModel = null;
        if (resultCode != null && resultCode.intValue() == 1) {
            hqo hqoVar = this.voicePlayer;
            String strA = MobilityIntroViewModel.INSTANCE.a();
            MobilityEvaluateViewModel mobilityEvaluateViewModel2 = this.viewModel;
            if (mobilityEvaluateViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                mobilityEvaluateViewModel2 = null;
            }
            MediaConfig mediaConfigX = mobilityEvaluateViewModel2.getMediaConfig();
            Intrinsics.checkNotNull(mediaConfigX);
            hqoVar.n(strA, mediaConfigX.getPrepareMedia().getSuccessAudio().getFileName());
            jbc jbcVar = this.evaluateCard;
            if (jbcVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("evaluateCard");
                jbcVar = null;
            }
            jbcVar.s(Procedure.PREPARE, null);
            this.mainHandler.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.tac
                @Override // java.lang.Runnable
                public final void run() {
                    MobilityEvaluateActivity.Bb(this.i);
                }
            }, 4000L);
            return;
        }
        if ((resultCode != null && resultCode.intValue() == 0) || ((resultCode != null && resultCode.intValue() == 2) || ((resultCode != null && resultCode.intValue() == 3) || ((resultCode != null && resultCode.intValue() == 4) || ((resultCode != null && resultCode.intValue() == 5) || resultCode == null))))) {
            f2b.g("MobilityEvaluateActivity", "准备阶段校准失败 resultCode=" + resultCode);
            MobilityEvaluateViewModel mobilityEvaluateViewModel3 = this.viewModel;
            if (mobilityEvaluateViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                mobilityEvaluateViewModel = mobilityEvaluateViewModel3;
            }
            final MediaConfig mediaConfigX2 = mobilityEvaluateViewModel.getMediaConfig();
            Intrinsics.checkNotNull(mediaConfigX2);
            this.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.uac
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    MobilityEvaluateActivity.Cb(this.i, mediaConfigX2);
                }
            });
            return;
        }
        if (resultCode.intValue() == 6 || resultCode.intValue() == 7) {
            f2b.g("MobilityEvaluateActivity", "准备阶段音乐/通话校准中断 resultCode=" + resultCode);
            this.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.vac
                @Override // java.lang.Runnable
                public final void run() throws IllegalStateException, Resources.NotFoundException {
                    MobilityEvaluateActivity.zb(this.i);
                }
            });
            return;
        }
        f2b.g("MobilityEvaluateActivity", "准备阶段校准中断 resultCode=" + resultCode);
        this.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.xac
            @Override // java.lang.Runnable
            public final void run() throws IllegalStateException, Resources.NotFoundException {
                MobilityEvaluateActivity.Ab(this.i);
            }
        });
    }
}
