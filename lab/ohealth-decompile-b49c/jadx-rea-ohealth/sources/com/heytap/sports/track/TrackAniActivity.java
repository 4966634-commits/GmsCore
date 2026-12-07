package com.heytap.sports.track;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Presentation;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.Checkable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.LatLng;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.sporthealth.blib.adapter.JVBrecvAdapter;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.basic.BasicViewModel;
import com.heytap.sporthealth.blib.basic.ui.BasicActivity;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.track.TrackAniActivity;
import com.heytap.sports.track.a;
import com.heytap.sports.track.b;
import com.heytap.sports.track.data.TraceStyle;
import com.heytap.sports.track.widget.RoundHProgressBar;
import com.heytap.sports.track.widget.TrackAniView;
import com.heytap.sports.track.worker.ScreenCapture;
import com.heytap.sports.track.worker.j;
import com.oplus.aiunit.vision.MapStyle;
import com.oplus.aiunit.vision.f05;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hon;
import com.oplus.aiunit.vision.o96;
import com.oplus.aiunit.vision.of4;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.tr0;
import com.oplus.aiunit.vision.uw4;
import com.oplus.aiunit.vision.vmn;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.wen;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.zci;
import com.oplus.aiunit.vision.zde;
import com.platform.account.webview.constant.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00ad\u00012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0004®\u0001¯\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0007J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0007J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0007J\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0007J\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u0019J\u0019\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b \u0010\u0019J\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\u0007J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010\u0007J\u000f\u0010'\u001a\u00020\u0016H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\u0007J\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\u0007J\u000f\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\u0007J\u0019\u0010.\u001a\u00020\b2\b\u0010-\u001a\u0004\u0018\u00010,H\u0014¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\bH\u0014¢\u0006\u0004\b0\u0010\u0007J\u000f\u00102\u001a\u000201H\u0014¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u000201H\u0016¢\u0006\u0004\b4\u00103J\u000f\u00106\u001a\u000205H\u0014¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u000205H\u0014¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\bH\u0014¢\u0006\u0004\b9\u0010\u0007J\u0011\u0010;\u001a\u0004\u0018\u00010:H\u0014¢\u0006\u0004\b;\u0010<J\u0015\u0010?\u001a\u00020\b2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020\b2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bA\u0010@J\u0015\u0010B\u001a\u00020\b2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bB\u0010@J\u0015\u0010C\u001a\u00020\b2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bC\u0010@J\u0015\u0010D\u001a\u00020\b2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bD\u0010@J\u0015\u0010E\u001a\u00020\b2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bE\u0010@J\u000f\u0010F\u001a\u00020\bH\u0016¢\u0006\u0004\bF\u0010\u0007J\u0017\u0010H\u001a\u00020\b2\u0006\u0010G\u001a\u000201H\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\bH\u0014¢\u0006\u0004\bJ\u0010\u0007J\u000f\u0010K\u001a\u00020\bH\u0014¢\u0006\u0004\bK\u0010\u0007J\u000f\u0010L\u001a\u00020\bH\u0014¢\u0006\u0004\bL\u0010\u0007J\u000f\u0010M\u001a\u00020\bH\u0014¢\u0006\u0004\bM\u0010\u0007J\u000f\u0010N\u001a\u00020\bH\u0016¢\u0006\u0004\bN\u0010\u0007J\u0017\u0010P\u001a\u00020\b2\u0006\u0010O\u001a\u00020\"H\u0016¢\u0006\u0004\bP\u0010%J\u000f\u0010Q\u001a\u00020\bH\u0016¢\u0006\u0004\bQ\u0010\u0007J\u0017\u0010T\u001a\u00020\b2\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bT\u0010UR\"\u0010]\u001a\u00020V8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u001b\u0010c\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u001b\u0010g\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010`\u001a\u0004\be\u0010fR\u001b\u0010j\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010`\u001a\u0004\bi\u0010fR\u001b\u0010o\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010`\u001a\u0004\bm\u0010nR\u001b\u0010t\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010`\u001a\u0004\br\u0010sR\u001b\u0010w\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010`\u001a\u0004\bv\u0010sR\u001b\u0010z\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010`\u001a\u0004\by\u0010sR\u001b\u0010}\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010`\u001a\u0004\b|\u0010sR\u001e\u0010\u0082\u0001\u001a\u00020~8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\b\u007f\u0010`\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R \u0010\u0087\u0001\u001a\u00030\u0083\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0084\u0001\u0010`\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R \u0010\u008b\u0001\u001a\t\u0018\u00010\u0088\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001c\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0019\u0010\u009e\u0001\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001a\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¤\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001c\u0010¨\u0001\u001a\u0005\u0018\u00010¥\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0018\u0010¬\u0001\u001a\u00030©\u00018\u0002X\u0082D¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001¨\u0006°\u0001"}, d2 = {"Lcom/heytap/sports/track/TrackAniActivity;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicActivity;", "Lcom/heytap/sporthealth/blib/basic/BasicViewModel;", "", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "Lcom/oplus/aiunit/vision/hon;", "<init>", "()V", "", "uc", "Lcom/heytap/sports/track/a;", "it", "Ub", "(Lcom/heytap/sports/track/a;)V", "Lcom/heytap/sports/track/a$a;", "Vb", "(Lcom/heytap/sports/track/a$a;)V", "Lcom/heytap/sports/track/a$c;", "ac", "(Lcom/heytap/sports/track/a$c;)V", "zc", "Gc", "", "path", "Fc", "(Ljava/lang/String;)V", "Sb", "yc", "videoName", "Nc", "Lc", "resultPath", "Ac", "Jc", "", "progress", "Vc", "(F)V", "Tb", "Cc", "()Ljava/lang/String;", "Pb", "fc", "tc", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupWindowInsets", "", "wa", "()Z", "allowViewSizeControl", "", "Ra", "()I", "Qa", "initView", "", "Bc", "()Ljava/lang/Void;", "Landroid/view/View;", "view", "customSoundStyle", "(Landroid/view/View;)V", "customTimeStyle", "customDataStyle", "customTrackStyle", "aniPlay", "keepSave", "onBackPressed", "hasFocus", "onWindowFocusChanged", "(Z)V", "onStop", Constants.JS_ACTION_ON_RESUME, "onPause", "onDestroy", "onAnimationStart", "showTimeing", "R7", "t8", "Lcom/google/android/gms/maps/MapView;", "map", "x0", "(Lcom/google/android/gms/maps/MapView;)V", "Lcom/oplus/aiunit/vision/vmn;", "o", "Lcom/oplus/aiunit/vision/vmn;", "jc", "()Lcom/oplus/aiunit/vision/vmn;", "Ec", "(Lcom/oplus/aiunit/vision/vmn;)V", "trackData", "Landroid/widget/ImageView;", TtmlNode.TAG_P, "Lkotlin/Lazy;", "pc", "()Landroid/widget/ImageView;", "tvPlay", "q", "hc", "()Landroid/view/View;", "btShare", "r", "ic", "styleLayout", "Lcom/heytap/sports/track/widget/TrackAniView;", CmcdData.STREAMING_FORMAT_SS, "gc", "()Lcom/heytap/sports/track/widget/TrackAniView;", "aniTrackView", "Landroid/widget/CheckBox;", "t", "oc", "()Landroid/widget/CheckBox;", "trackStyleTrack", "u", "lc", "trackStyleData", "v", "nc", "trackStyleTime", "w", "mc", "trackStyleSound", "Landroid/view/ViewGroup;", "x", "kc", "()Landroid/view/ViewGroup;", "trackStyleContainer", "Lcom/heytap/sports/track/TrackAniViewModel;", "y", "qc", "()Lcom/heytap/sports/track/TrackAniViewModel;", "viewModel", "Lcom/heytap/sports/track/TrackAniActivity$RecordPresentation;", "z", "Lcom/heytap/sports/track/TrackAniActivity$RecordPresentation;", "recordPresentation", "Landroidx/appcompat/app/AlertDialog;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroidx/appcompat/app/AlertDialog;", "progressDialog", "Lcom/heytap/sports/track/widget/RoundHProgressBar;", "B", "Lcom/heytap/sports/track/widget/RoundHProgressBar;", "recordProgressBar", "Landroid/graphics/Bitmap;", "C", "Landroid/graphics/Bitmap;", "mapScreenshot", "Lcom/heytap/sports/track/worker/ScreenCapture;", "D", "Lcom/heytap/sports/track/worker/ScreenCapture;", "screenRecorder", ExifInterface.LONGITUDE_EAST, "Z", "capturing", UserInfo.SEX_FEMALE, "Landroid/os/Bundle;", "Lcom/oplus/aiunit/vision/tr0;", "G", "Lcom/oplus/aiunit/vision/tr0;", "audioHelper", "Landroidx/core/view/WindowInsetsControllerCompat;", "H", "Landroidx/core/view/WindowInsetsControllerCompat;", "controller", "", "I", "J", "MAP_READ_DELAY", "L", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "RecordPresentation", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTrackAniActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackAniActivity.kt\ncom/heytap/sports/track/TrackAniActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,706:1\n70#2,11:707\n53#3,4:718\n1563#4:722\n1634#4,3:723\n774#4:728\n865#4,2:729\n200#5:726\n200#5:731\n200#5:732\n200#5:733\n200#5:734\n1#6:727\n*S KotlinDebug\n*F\n+ 1 TrackAniActivity.kt\ncom/heytap/sports/track/TrackAniActivity\n*L\n96#1:707,11\n188#1:718,4\n212#1:722\n212#1:723,3\n585#1:728\n585#1:729,2\n365#1:726\n598#1:731\n639#1:732\n229#1:733\n231#1:734\n*E\n"})
/* loaded from: classes7.dex */
public final class TrackAniActivity extends BasicActivity<BasicViewModel<Object>, Object> implements ViewDsl, hon {
    public static final int M = 8;

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public AlertDialog progressDialog;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public RoundHProgressBar recordProgressBar;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public Bitmap mapScreenshot;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public ScreenCapture screenRecorder;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean capturing;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public Bundle savedInstanceState;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public WindowInsetsControllerCompat controller;

    /* renamed from: o, reason: from kotlin metadata */
    public vmn trackData;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public RecordPresentation recordPresentation;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvPlay = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mmn
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TrackAniActivity.Uc(this.i);
        }
    });

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy btShare = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nmn
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TrackAniActivity.Rb(this.i);
        }
    });

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy styleLayout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.omn
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TrackAniActivity.Oc(this.i);
        }
    });

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy aniTrackView = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pln
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TrackAniActivity.Qb(this.i);
        }
    });

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy trackStyleTrack = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.qln
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TrackAniActivity.Tc(this.i);
        }
    });

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy trackStyleData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rln
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TrackAniActivity.Qc(this.i);
        }
    });

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy trackStyleTime = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.sln
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TrackAniActivity.Sc(this.i);
        }
    });

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Lazy trackStyleSound = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.tln
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TrackAniActivity.Rc(this.i);
        }
    });

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Lazy trackStyleContainer = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.uln
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TrackAniActivity.Pc(this.i);
        }
    });

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public final tr0 audioHelper = new tr0();

    /* renamed from: I, reason: from kotlin metadata */
    public final long MAP_READ_DELAY = 400;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/sports/track/TrackAniActivity$b", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements zde.f {
        public final /* synthetic */ String b;

        public b(String str) {
            this.b = str;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            int iE = oth.e(TrackAniActivity.this);
            int iD = oth.d(TrackAniActivity.this);
            if (!com.heytap.sports.track.worker.b.INSTANCE.c(iE, iD)) {
                TrackAniActivity.this.Lc(this.b);
                return;
            }
            f2b.o("track_ani", "keepSave screen=" + iE + "x" + iD + " over AVC macroblocks, use screen record");
            TrackAniActivity.this.Nc(this.b);
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/sports/track/TrackAniActivity$c", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements zde.f {
        public final /* synthetic */ String b;

        public c(String str) {
            this.b = str;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            TrackAniActivity.this.Nc(this.b);
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public TrackAniActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(TrackAniViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.sports.track.TrackAniActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.sports.track.TrackAniActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.sports.track.TrackAniActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = function0;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    public static final CharSequence Dc(uw4 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getName());
    }

    public static final Unit Hc(TrackAniActivity trackAniActivity, JViewBean style) {
        Intrinsics.checkNotNullParameter(style, "style");
        if (style instanceof MapStyle) {
            trackAniActivity.qc().Q((MapStyle) style);
        } else if (style instanceof TraceStyle) {
            trackAniActivity.qc().T((TraceStyle) style);
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ic(TrackAniActivity trackAniActivity, int i) {
        if (i == 1) {
            trackAniActivity.qc().v0();
        } else if (i == 2) {
            trackAniActivity.qc().E();
        }
        return Unit.INSTANCE;
    }

    public static final void Kc(TrackAniActivity trackAniActivity, DialogInterface dialogInterface, int i) throws Throwable {
        dialogInterface.dismiss();
        trackAniActivity.fc();
    }

    public static final Unit Mc(TrackAniActivity trackAniActivity, String str, Bitmap bitmap) {
        if (bitmap != null) {
            trackAniActivity.mapScreenshot = bitmap;
            f2b.c("track_ani", "map screenshot captured");
        } else {
            f2b.v("track_ani", "map screenshot is null, continue without cover");
        }
        RecordPresentation recordPresentation = new RecordPresentation(trackAniActivity, trackAniActivity, str, trackAniActivity.qc().j0() ? "" : null, null, 8, null);
        recordPresentation.show();
        trackAniActivity.recordPresentation = recordPresentation;
        return Unit.INSTANCE;
    }

    public static final View Oc(TrackAniActivity trackAniActivity) {
        return trackAniActivity.findViewById(R$id.track_style_container);
    }

    private final void Pb() throws IllegalStateException {
        WindowInsetsControllerCompat windowInsetsControllerCompat = this.controller;
        if (windowInsetsControllerCompat != null) {
            windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.statusBars());
        }
        WindowInsetsControllerCompat windowInsetsControllerCompat2 = this.controller;
        if (windowInsetsControllerCompat2 != null) {
            windowInsetsControllerCompat2.hide(WindowInsetsCompat.Type.navigationBars());
        }
        if (qc().j0()) {
            this.audioHelper.a();
        }
        Object parent = ic().getParent();
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view = (View) parent;
        if (view != null) {
            view.setVisibility(8);
        }
        gc().X();
    }

    public static final ViewGroup Pc(TrackAniActivity trackAniActivity) {
        return (ViewGroup) trackAniActivity.findViewById(R$id.track_style_container);
    }

    public static final TrackAniView Qb(TrackAniActivity trackAniActivity) {
        return (TrackAniView) trackAniActivity.findViewById(R$id.track_ani_view);
    }

    public static final CheckBox Qc(TrackAniActivity trackAniActivity) {
        return (CheckBox) trackAniActivity.findViewById(R$id.track_style_data);
    }

    public static final View Rb(TrackAniActivity trackAniActivity) {
        return trackAniActivity.findViewById(R$id.btn_save_share);
    }

    public static final CheckBox Rc(TrackAniActivity trackAniActivity) {
        return (CheckBox) trackAniActivity.findViewById(R$id.track_style_sound);
    }

    public static final CheckBox Sc(TrackAniActivity trackAniActivity) {
        return (CheckBox) trackAniActivity.findViewById(R$id.track_style_time);
    }

    public static final CheckBox Tc(TrackAniActivity trackAniActivity) {
        return (CheckBox) trackAniActivity.findViewById(R$id.track_style_track);
    }

    public static final ImageView Uc(TrackAniActivity trackAniActivity) {
        return (ImageView) trackAniActivity.findViewById(R$id.iv_play);
    }

    public static final Unit Wb(TrackAniActivity trackAniActivity, List list, final List list2, COUIToolbar tb, final RecyclerView rv) {
        Intrinsics.checkNotNullParameter(tb, "tb");
        Intrinsics.checkNotNullParameter(rv, "rv");
        tb.setTitle(trackAniActivity.getString(R$string.sports_anitrack_data_style));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(trackAniActivity, 2);
        rv.setLayoutManager(gridLayoutManager);
        ViewDsl.x7(trackAniActivity, rv, w0h.b(31.0f), 0, w0h.b(31.0f), 0, 10, null);
        rv.setAdapter(new JVBrecvAdapter(list, new OnViewClickListener() { // from class: com.oplus.aiunit.vision.cmn
            @Override // com.heytap.sporthealth.blib.adapter.face.OnViewClickListener
            public final void onItemClicked(View view, Object obj) {
                TrackAniActivity.Xb(list2, rv, view, (JViewBean) obj);
            }
        }));
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.heytap.sports.track.TrackAniActivity$editDataStyleDialog$1$2$1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int position) {
                return position == 0 ? 2 : 1;
            }
        });
        return Unit.INSTANCE;
    }

    public static final void Xb(List list, RecyclerView recyclerView, View view, JViewBean jViewBean) {
        if (CollectionsKt.contains(list, jViewBean)) {
            TypeIntrinsics.asMutableCollection(list).remove(jViewBean);
        } else if (list.size() == 2) {
            ((uw4) list.remove(0)).g(false);
            if (!(jViewBean instanceof uw4)) {
                jViewBean = null;
            }
            uw4 uw4Var = (uw4) jViewBean;
            Intrinsics.checkNotNull(uw4Var);
            list.add(uw4Var);
        } else {
            if (!(jViewBean instanceof uw4)) {
                jViewBean = null;
            }
            uw4 uw4Var2 = (uw4) jViewBean;
            Intrinsics.checkNotNull(uw4Var2);
            list.add(uw4Var2);
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    public static final Unit Yb(TrackAniActivity trackAniActivity, List list) {
        trackAniActivity.qc().O(list);
        return Unit.INSTANCE;
    }

    public static final Unit Zb(TrackAniActivity trackAniActivity) {
        trackAniActivity.qc().N();
        return Unit.INSTANCE;
    }

    public static final Unit bc(TrackAniActivity trackAniActivity, final List list, final Ref.ObjectRef objectRef, COUIToolbar tb, final RecyclerView rv) {
        Intrinsics.checkNotNullParameter(tb, "tb");
        Intrinsics.checkNotNullParameter(rv, "rv");
        tb.setTitle(trackAniActivity.getString(R$string.sports_anitrack_edit_time));
        rv.setLayoutManager(new LinearLayoutManager(trackAniActivity));
        rv.setAdapter(new JVBrecvAdapter(list, new OnViewClickListener() { // from class: com.oplus.aiunit.vision.yln
            @Override // com.heytap.sporthealth.blib.adapter.face.OnViewClickListener
            public final void onItemClicked(View view, Object obj) {
                TrackAniActivity.cc(objectRef, list, rv, view, (wen) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Integer] */
    public static final void cc(Ref.ObjectRef objectRef, List list, RecyclerView recyclerView, View view, wen wenVar) {
        objectRef.element = Integer.valueOf(wenVar.getTime());
        if (wenVar.getTime() == 0) {
            ((wen) list.get(1)).d(false);
        } else {
            ((wen) list.get(0)).d(false);
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit dc(Ref.ObjectRef objectRef, TrackAniActivity trackAniActivity) {
        Integer num = (Integer) objectRef.element;
        if (num != null) {
            trackAniActivity.qc().S(num.intValue());
        } else {
            trackAniActivity.qc().N();
        }
        return Unit.INSTANCE;
    }

    public static final Unit ec(TrackAniActivity trackAniActivity) {
        trackAniActivity.qc().N();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TrackAniViewModel qc() {
        return (TrackAniViewModel) this.viewModel.getValue();
    }

    public static final void rc(TrackAniActivity trackAniActivity, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        trackAniActivity.finish();
    }

    public static final boolean sc(TrackAniActivity trackAniActivity, View view) {
        trackAniActivity.yc();
        return true;
    }

    public static final boolean vc(b.Change it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getConfig().getSoundStyle().getOn();
    }

    public static final void wc(TrackAniActivity trackAniActivity) {
        f2b.o("track_ani", "ani finish, stop screen capture");
        ScreenCapture screenCapture = trackAniActivity.screenRecorder;
        if (screenCapture != null) {
            screenCapture.m(trackAniActivity, true);
        }
        trackAniActivity.capturing = false;
    }

    public static final WindowInsetsCompat xc(View view, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        view.setPadding(0, 0, 0, 0);
        return insets;
    }

    public final void Ac(String resultPath) {
        Tb();
        RecordPresentation recordPresentation = this.recordPresentation;
        if (recordPresentation != null) {
            recordPresentation.m();
        }
        this.recordPresentation = null;
        if (resultPath != null) {
            Fc(resultPath);
        }
    }

    @Nullable
    public Void Bc() {
        return null;
    }

    public final String Cc() {
        List<uw4> listA = TrackAniViewModelKt.a().getDataStyle().a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (((uw4) obj).getSelected()) {
                arrayList.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.vln
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TrackAniActivity.Dc((uw4) obj2);
            }
        }, 31, null);
        String str = jc().getDataId() + TrackAniViewModelKt.a().getTimeStyle().getTime() + TrackAniViewModelKt.a().getSoundStyle().getOn() + strJoinToString$default + TrackAniViewModelKt.a().getMapStyle().getName() + TrackAniViewModelKt.a().getTraceStyle().getName();
        int length = str.length();
        int iHashCode = str.hashCode();
        StringBuilder sb = new StringBuilder();
        sb.append(length);
        sb.append(iHashCode);
        return sb.toString();
    }

    public final void Ec(@NotNull vmn vmnVar) {
        Intrinsics.checkNotNullParameter(vmnVar, "<set-?>");
        this.trackData = vmnVar;
    }

    public final void Fc(String path) {
        if (wrc.e()) {
            zci.d().k(this, path);
        } else {
            xt7.l(com.heytap.health.base.R$string.lib_base_network_error_and_tips);
        }
    }

    public final void Gc() {
        StyleCheckDialog.e(new StyleCheckDialog(), this, qc().k0(), false, new Function1() { // from class: com.oplus.aiunit.vision.wln
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrackAniActivity.Hc(this.i, (JViewBean) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.xln
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrackAniActivity.Ic(this.i, ((Integer) obj).intValue());
            }
        }, R$string.sports_choose_map_track_style, 4, null);
    }

    public final void Jc() {
        RoundHProgressBar roundHProgressBar = new RoundHProgressBar(this, null, 0, 6, null);
        roundHProgressBar.setIndeterminate(true);
        roundHProgressBar.setMax(100);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, o96.a(2.0f));
        ViewDsl.o3(this, roundHProgressBar, o96.a(28.0f), 0, 2, null);
        roundHProgressBar.setLayoutParams(marginLayoutParams);
        this.recordProgressBar = roundHProgressBar;
        this.progressDialog = new COUIAlertDialogBuilder(this).setView(this.recordProgressBar).setTitle(R$string.sports_track_saving_video).setCancelable(false).setPositiveButton(com.heytap.health.base.R$string.lib_base_share_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.gmn
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws Throwable {
                TrackAniActivity.Kc(this.i, dialogInterface, i);
            }
        }).show();
    }

    public final void Lc(final String videoName) {
        Jc();
        gc().S0(new Function1() { // from class: com.oplus.aiunit.vision.fmn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrackAniActivity.Mc(this.i, videoName, (Bitmap) obj);
            }
        });
    }

    public final void Nc(String videoName) {
        ScreenCapture screenCapture = this.screenRecorder;
        if (screenCapture != null) {
            screenCapture.d(this, videoName, null, qc().j0());
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public /* bridge */ /* synthetic */ Class Oa() {
        return (Class) Bc();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public int Qa() {
        return R$layout.activity_track_animation;
    }

    @Override // com.oplus.aiunit.vision.hon
    public void R7(float showTimeing) {
        f2b.c("track_ani", "preview animating: " + showTimeing);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public int Ra() {
        return R$layout.activity_track_animation;
    }

    public final void Sb() {
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.screenRecorder = new ScreenCapture(applicationContext).i(this);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new TrackAniActivity$captureReady$1(this, null), 3, null);
    }

    public final void Tb() {
        AlertDialog alertDialog = this.progressDialog;
        if (alertDialog != null) {
            if (!alertDialog.isShowing()) {
                alertDialog = null;
            }
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        }
        this.progressDialog = null;
        this.recordProgressBar = null;
    }

    public final void Ub(a it) throws Throwable {
        if (it instanceof a.EditingMap) {
            zc();
            return;
        }
        if (!Intrinsics.areEqual(it, a.d.a)) {
            if (it instanceof a.EditingTime) {
                ac((a.EditingTime) it);
                return;
            } else {
                if (!(it instanceof a.EditingData)) {
                    throw new NoWhenBranchMatchedException();
                }
                Vb((a.EditingData) it);
                return;
            }
        }
        pc().animate().alpha(1.0f).start();
        gc().D0();
        ViewGroup viewGroupKc = kc();
        int childCount = viewGroupKc.getChildCount();
        for (int i = 0; i < childCount; i++) {
            viewGroupKc.getChildAt(i).setSelected(false);
        }
    }

    public final void Vb(a.EditingData it) {
        lc().setSelected(true);
        List<uw4> listA = it.a();
        if (listA != null) {
            final ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = new ArrayList();
            arrayList.add(0, new f05());
            List<uw4> list = listA;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (uw4 uw4Var : list) {
                uw4 uw4Var2 = new uw4(uw4Var.getSelected(), uw4Var.getName(), uw4Var.b(), uw4Var.d());
                if (uw4Var2.getSelected()) {
                    arrayList2.add(uw4Var2);
                }
                arrayList3.add(uw4Var2);
            }
            arrayList.addAll(arrayList3);
            new of4().c(this, new Function2() { // from class: com.oplus.aiunit.vision.oln
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TrackAniActivity.Wb(this.i, arrayList, arrayList2, (COUIToolbar) obj, (RecyclerView) obj2);
                }
            }, new Function0() { // from class: com.oplus.aiunit.vision.zln
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TrackAniActivity.Yb(this.i, arrayList2);
                }
            }, new Function0() { // from class: com.oplus.aiunit.vision.hmn
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TrackAniActivity.Zb(this.i);
                }
            });
        }
    }

    public final void Vc(float progress) {
        RoundHProgressBar roundHProgressBar = this.recordProgressBar;
        if (roundHProgressBar == null) {
            return;
        }
        boolean z = progress <= 0.0f || progress >= 0.99f;
        if (roundHProgressBar.getIsIndeterminate() != z) {
            roundHProgressBar.setIndeterminate(z);
        }
        if (z) {
            return;
        }
        roundHProgressBar.setProgress(RangesKt.coerceIn((int) (progress * 100.0f), 1, 100));
    }

    public final void ac(a.EditingTime it) {
        nc().setSelected(true);
        final List<wen> listA = it.a();
        if (listA != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            new of4().c(this, new Function2() { // from class: com.oplus.aiunit.vision.jmn
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TrackAniActivity.bc(this.i, listA, objectRef, (COUIToolbar) obj, (RecyclerView) obj2);
                }
            }, new Function0() { // from class: com.oplus.aiunit.vision.kmn
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TrackAniActivity.dc(objectRef, this);
                }
            }, new Function0() { // from class: com.oplus.aiunit.vision.lmn
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TrackAniActivity.ec(this.i);
                }
            });
        }
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    public final void aniPlay(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setEnabled(false);
        try {
            pqc.a().a("moduleid", 3).b();
            Pb();
        } finally {
            view.setEnabled(true);
        }
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void background(@NotNull T t, @NotNull GradientDrawable.Orientation orientation, @ColorInt @NotNull int[] iArr, @NotNull Function1<? super GradientDrawable, Unit> function1) {
        super.background(t, orientation, iArr, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @SuppressLint({"AutoDispose", "CheckResult"})
    public void bottomButton(@NotNull FrameLayout frameLayout, @NotNull LiveData<String> liveData, @Nullable LiveData<Boolean> liveData2, @Nullable LiveData<Boolean> liveData3, @NotNull Function0<Unit> function0) {
        super.bottomButton(frameLayout, liveData, liveData2, liveData3, function0);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> FrameLayout box(@NotNull T t, int i, int i2, @NotNull Function1<? super FrameLayout, Unit> function1) {
        return super.box(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void button(@NotNull T t, @NotNull Function1<? super COUIButton, Unit> function1) {
        super.button(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> COUICheckBox checkBox(@NotNull T t, int i, @NotNull Function1<? super COUICheckBox, Unit> function1) {
        return super.checkBox(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void column(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.column(t, i, i2, function1);
    }

    public final void customDataStyle(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setSelected(true);
        qc().x0(new a.EditingData(null, 1, null));
    }

    public final void customSoundStyle(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TrackAniViewModel trackAniViewModelQc = qc();
        boolean z = view instanceof Checkable;
        Object obj = view;
        if (!z) {
            obj = null;
        }
        Checkable checkable = (Checkable) obj;
        trackAniViewModelQc.R(checkable != null ? checkable.isChecked() : true);
    }

    public final void customTimeStyle(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setSelected(true);
        qc().x0(new a.EditingTime(null, 1, null));
    }

    public final void customTrackStyle(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setSelected(true);
        qc().x0(new a.EditingMap(null, 1, null));
    }

    public final void fc() throws Throwable {
        RecordPresentation recordPresentation = this.recordPresentation;
        if (recordPresentation != null) {
            xt7.l(R$string.sports_track_record_stop);
            recordPresentation.h().c0();
            recordPresentation.getMediaEncoder().n(false);
            recordPresentation.m();
            this.recordPresentation = null;
            Tb();
            return;
        }
        if (this.capturing) {
            xt7.l(R$string.sports_track_record_stop);
            ScreenCapture screenCapture = this.screenRecorder;
            if (screenCapture != null) {
                screenCapture.m(this, false);
            }
            this.capturing = false;
        }
        gc().c0();
        tc();
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i, i2, function1);
    }

    public final TrackAniView gc() {
        Object value = this.aniTrackView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TrackAniView) value;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final View hc() {
        Object value = this.btShare.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final View ic() {
        Object value = this.styleLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public void initView() {
        List<LatLng> listG = jc().g();
        if (listG == null || listG.isEmpty()) {
            new COUIAlertDialogBuilder(this).setTitle(R$string.sports_track_record_no_support3).setCancelable(false).setPositiveButton(com.heytap.health.base.R$string.lib_base_dialog_ok, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.amn
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    TrackAniActivity.rc(this.i, dialogInterface, i);
                }
            }).show();
            return;
        }
        gc().a0(qc(), this, e.a());
        TrackAniView.w0(gc(), this.savedInstanceState, null, 2, null);
        gc().setCallback(this);
        uc();
        Sb();
        hc().setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.bmn
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return TrackAniActivity.sc(this.i, view);
            }
        });
        f2b.c("track_ani", "origin data > " + jc());
    }

    @NotNull
    public final vmn jc() {
        vmn vmnVar = this.trackData;
        if (vmnVar != null) {
            return vmnVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("trackData");
        return null;
    }

    public final ViewGroup kc() {
        Object value = this.trackStyleContainer.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final void keepSave(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        pqc.a().a("moduleid", 1).b();
        String strCc = Cc();
        String strA = j.a(strCc);
        if (!new File(strA).exists()) {
            new zde.d(this, 1).o(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).n(new b(strCc)).t();
        } else {
            f2b.o("track_ani", "已经存在视频文件");
            Fc(strA);
        }
    }

    public final CheckBox lc() {
        Object value = this.trackStyleData.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CheckBox) value;
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public LinearLayout.LayoutParams linearParam(@NotNull View view, int i, int i2, @NotNull Function1<? super LinearLayout.LayoutParams, Unit> function1) {
        return super.linearParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void linearlayout(@NotNull T t, int i, int i2, float f, @NotNull Function1<? super LinearLayout, Unit> function1) {
        super.linearlayout(t, i, i2, f, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void loading(@NotNull T t, int i, @NotNull Function1<? super COUICompProgressIndicator, Unit> function1) {
        super.loading(t, i, function1);
    }

    public final CheckBox mc() {
        Object value = this.trackStyleSound.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CheckBox) value;
    }

    public final CheckBox nc() {
        Object value = this.trackStyleTime.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CheckBox) value;
    }

    public final CheckBox oc() {
        Object value = this.trackStyleTrack.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CheckBox) value;
    }

    @Override // com.oplus.aiunit.vision.hon
    public void onAnimationStart() {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws Throwable {
        if (this.recordPresentation != null) {
            fc();
        } else if (gc().i0()) {
            fc();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        final View viewFindViewById = getWindow().getDecorView().findViewById(R.id.content);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), viewFindViewById);
        this.controller = insetsController;
        if (insetsController != null) {
            insetsController.setAppearanceLightStatusBars(false);
        }
        getWindow().setNavigationBarColor(0);
        this.savedInstanceState = savedInstanceState;
        Ec(e.a());
        super.onCreate(savedInstanceState);
        ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.oplus.aiunit.vision.imn
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return TrackAniActivity.xc(viewFindViewById, view, windowInsetsCompat);
            }
        });
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        RecordPresentation recordPresentation = this.recordPresentation;
        if (recordPresentation != null) {
            recordPresentation.getMediaEncoder().n(false);
            recordPresentation.m();
        }
        this.recordPresentation = null;
        Tb();
        gc().H0();
        this.audioHelper.b();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        gc().J0();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        gc().K0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() throws Throwable {
        super.onStop();
        if (this.recordPresentation == null) {
            fc();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) throws Throwable {
        super.onWindowFocusChanged(hasFocus);
        if (!this.capturing || hasFocus) {
            return;
        }
        f2b.o("track_ani", "---- onWindowFocusChanged -- false ");
        fc();
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2) {
        super.pading(t, i, i2);
    }

    public final ImageView pc() {
        Object value = this.tvPlay.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceSummaryStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceSummaryStyle(textView, f);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceTitleStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceTitleStyle(textView, f);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void row(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.row(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public void setupWindowInsets() {
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void showCOUIAlertDialog(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super COUIAlertDialogBuilder, Unit> function1) throws Resources.NotFoundException {
        super.showCOUIAlertDialog(activity, str, str2, str3, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void spacer(@NotNull T t, int i, int i2, int i3, @Nullable ViewGroup.LayoutParams layoutParams) {
        super.spacer(t, i, i2, i3, layoutParams);
    }

    @Override // com.oplus.aiunit.vision.hon
    public void t8() throws IllegalStateException {
        if (this.capturing) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.emn
                @Override // java.lang.Runnable
                public final void run() {
                    TrackAniActivity.wc(this.i);
                }
            }, this.MAP_READ_DELAY);
        }
        tc();
    }

    public final void tc() throws IllegalStateException {
        if (qc().j0()) {
            this.audioHelper.c();
        }
        WindowInsetsControllerCompat windowInsetsControllerCompat = this.controller;
        if (windowInsetsControllerCompat != null) {
            windowInsetsControllerCompat.show(WindowInsetsCompat.Type.statusBars());
        }
        WindowInsetsControllerCompat windowInsetsControllerCompat2 = this.controller;
        if (windowInsetsControllerCompat2 != null) {
            windowInsetsControllerCompat2.show(WindowInsetsCompat.Type.navigationBars());
        }
        Object parent = ic().getParent();
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view = (View) parent;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public int themeBgColor(@NotNull Context context) {
        return super.themeBgColor(context);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> timeLimitPickerCreater(@NotNull Function0<Pair<Integer, Integer>> function0, int i, @Nullable Function0<Pair<Integer, Integer>> function02, @Nullable Function0<Pair<Integer, Integer>> function03, @NotNull CharSequence charSequence, @NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super String, Unit> function12) {
        return super.timeLimitPickerCreater(function0, i, function02, function03, charSequence, function1, function12);
    }

    public final void uc() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new TrackAniActivity$observeState$1(this, null), 3, null);
        TrackAniViewModelKt.b(qc().l0(), this, new Function1() { // from class: com.oplus.aiunit.vision.dmn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TrackAniActivity.vc((b.Change) obj));
            }
        }, new TrackAniActivity$observeState$3(this, null));
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> valuePickerCreater(@NotNull Function1<? super COUINumberPicker, Unit> function1, @NotNull CharSequence charSequence, @NotNull Function1<Object, Unit> function12, @NotNull Function1<Object, Unit> function13) {
        return super.valuePickerCreater(function1, charSequence, function12, function13);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public View view(@NotNull ViewGroup viewGroup, int i, int i2, @NotNull Function0<? extends View> function0) {
        return super.view(viewGroup, i, i2, function0);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public boolean wa() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.hon
    public void x0(@NotNull MapView map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    public final void yc() {
        pqc.a().a("moduleid", 1).b();
        String strCc = Cc();
        String strA = j.a(strCc);
        if (!new File(strA).exists()) {
            new zde.d(this, 1).o(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).n(new c(strCc)).t();
        } else {
            f2b.o("track_ani", "已经存在视频文件");
            Fc(strA);
        }
    }

    public final void zc() throws Throwable {
        oc().setSelected(true);
        gc().y0();
        Gc();
        pc().animate().alpha(0.0f).start();
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }

    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u0012J\u000f\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u0012J\u000f\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020#8\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010+\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010*R\u0014\u0010.\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010*R\u0018\u00101\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00100R\u0018\u00103\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\"\u0010>\u001a\u0002088\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b-\u0010=¨\u0006?"}, d2 = {"Lcom/heytap/sports/track/TrackAniActivity$RecordPresentation;", "Landroid/app/Presentation;", "Lcom/oplus/aiunit/vision/hon;", "Landroid/content/Context;", "outerContext", "", "videoName", "audioFilePath", "Lcom/heytap/sports/track/worker/b;", "mediaEncoder", "<init>", "(Lcom/heytap/sports/track/TrackAniActivity;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/sports/track/worker/b;)V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onAnimationStart", "()V", "", "showTimeing", "R7", "(F)V", "t8", "Lcom/google/android/gms/maps/MapView;", "map", "x0", "(Lcom/google/android/gms/maps/MapView;)V", CmcdData.OBJECT_TYPE_MANIFEST, "o", "f", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/sports/track/worker/b;", "g", "()Lcom/heytap/sports/track/worker/b;", "", "j", "J", "PRE_TRACK_MS", "k", "POST_TRACK_MS", CmcdData.STREAM_TYPE_LIVE, UserInfo.SEX_FEMALE, "PROGRESS_PRE_END", "PROGRESS_TRACK_END", "n", "PROGRESS_POST_END", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "preFake", TtmlNode.TAG_P, "postFake", "", "q", "Z", "postFakeStarted", "Lcom/heytap/sports/track/widget/TrackAniView;", "r", "Lcom/heytap/sports/track/widget/TrackAniView;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/sports/track/widget/TrackAniView;", "(Lcom/heytap/sports/track/widget/TrackAniView;)V", "trackAniView", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTrackAniActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackAniActivity.kt\ncom/heytap/sports/track/TrackAniActivity$RecordPresentation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,706:1\n1#2:707\n*E\n"})
    public final class RecordPresentation extends Presentation implements hon {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final com.heytap.sports.track.worker.b mediaEncoder;

        /* renamed from: j, reason: from kotlin metadata */
        public final long PRE_TRACK_MS;

        /* renamed from: k, reason: from kotlin metadata */
        public final long POST_TRACK_MS;

        /* renamed from: l, reason: from kotlin metadata */
        public final float PROGRESS_PRE_END;

        /* renamed from: m, reason: from kotlin metadata */
        public final float PROGRESS_TRACK_END;

        /* renamed from: n, reason: from kotlin metadata */
        public final float PROGRESS_POST_END;

        /* renamed from: o, reason: from kotlin metadata */
        @Nullable
        public ValueAnimator preFake;

        /* renamed from: p, reason: from kotlin metadata */
        @Nullable
        public ValueAnimator postFake;

        /* renamed from: q, reason: from kotlin metadata */
        public boolean postFakeStarted;

        /* renamed from: r, reason: from kotlin metadata */
        public TrackAniView trackAniView;
        public final /* synthetic */ TrackAniActivity s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecordPresentation(@NotNull TrackAniActivity trackAniActivity, @NotNull Context outerContext, @Nullable String videoName, @NotNull String str, com.heytap.sports.track.worker.b mediaEncoder) {
            super(outerContext, mediaEncoder.d());
            Intrinsics.checkNotNullParameter(outerContext, "outerContext");
            Intrinsics.checkNotNullParameter(videoName, "videoName");
            Intrinsics.checkNotNullParameter(mediaEncoder, "mediaEncoder");
            this.s = trackAniActivity;
            this.mediaEncoder = mediaEncoder;
            this.PRE_TRACK_MS = 1800L;
            this.POST_TRACK_MS = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
            this.PROGRESS_PRE_END = 0.2f;
            this.PROGRESS_TRACK_END = 0.8f;
            this.PROGRESS_POST_END = 0.99f;
        }

        public static final void i(TrackAniActivity trackAniActivity, ValueAnimator it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            trackAniActivity.Vc(((Float) animatedValue).floatValue());
        }

        public static final void j(RecordPresentation recordPresentation) {
            recordPresentation.h().X();
        }

        public static final void k(RecordPresentation recordPresentation, final TrackAniActivity trackAniActivity) {
            final String strM = recordPresentation.mediaEncoder.m();
            trackAniActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.smn
                @Override // java.lang.Runnable
                public final void run() {
                    TrackAniActivity.RecordPresentation.l(trackAniActivity, strM);
                }
            });
        }

        public static final void l(TrackAniActivity trackAniActivity, String str) {
            trackAniActivity.Ac(str);
        }

        public static final void p(TrackAniActivity trackAniActivity, ValueAnimator it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            trackAniActivity.Vc(((Float) animatedValue).floatValue());
        }

        @Override // com.oplus.aiunit.vision.hon
        public void R7(float showTimeing) {
            ValueAnimator valueAnimator = this.preFake;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (!this.postFakeStarted) {
                TrackAniActivity trackAniActivity = this.s;
                float f = this.PROGRESS_PRE_END;
                trackAniActivity.Vc(f + ((this.PROGRESS_TRACK_END - f) * showTimeing));
            }
            if (this.postFakeStarted || showTimeing < 0.99f) {
                return;
            }
            this.postFakeStarted = true;
            o();
        }

        public final void f() {
            ValueAnimator valueAnimator = this.preFake;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.preFake = null;
            ValueAnimator valueAnimator2 = this.postFake;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.postFake = null;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final com.heytap.sports.track.worker.b getMediaEncoder() {
            return this.mediaEncoder;
        }

        @NotNull
        public final TrackAniView h() {
            TrackAniView trackAniView = this.trackAniView;
            if (trackAniView != null) {
                return trackAniView;
            }
            Intrinsics.throwUninitializedPropertyAccessException("trackAniView");
            return null;
        }

        public final void m() {
            f();
            h().H0();
            dismiss();
        }

        public final void n(@NotNull TrackAniView trackAniView) {
            Intrinsics.checkNotNullParameter(trackAniView, "<set-?>");
            this.trackAniView = trackAniView;
        }

        public final void o() {
            ValueAnimator valueAnimator = this.postFake;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.PROGRESS_TRACK_END, this.PROGRESS_POST_END);
            final TrackAniActivity trackAniActivity = this.s;
            valueAnimatorOfFloat.setDuration(this.POST_TRACK_MS);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.tmn
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    TrackAniActivity.RecordPresentation.p(trackAniActivity, valueAnimator2);
                }
            });
            valueAnimatorOfFloat.start();
            this.postFake = valueAnimatorOfFloat;
        }

        @Override // com.oplus.aiunit.vision.hon
        public void onAnimationStart() {
            this.postFakeStarted = false;
            f();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, this.PROGRESS_PRE_END);
            final TrackAniActivity trackAniActivity = this.s;
            valueAnimatorOfFloat.setDuration(this.PRE_TRACK_MS);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.pmn
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    TrackAniActivity.RecordPresentation.i(trackAniActivity, valueAnimator);
                }
            });
            valueAnimatorOfFloat.start();
            this.preFake = valueAnimatorOfFloat;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.app.Dialog
        public void onCreate(@Nullable Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            n(new TrackAniView(context, null, 2, 0 == true ? 1 : 0));
            setContentView(h());
            h().a0(this.s.qc(), this.s, e.a());
            h().u0(savedInstanceState, this.s.gc().getTrackReplay());
            h().setCallback(this);
            f2b.o("track_ani", "mapScreenshot " + this.s.mapScreenshot);
            Bitmap bitmap = this.s.mapScreenshot;
            if (bitmap != null) {
                h().M0(bitmap, this.s.gc().getUserInfoAvatar().getDrawable());
            }
        }

        @Override // com.oplus.aiunit.vision.hon
        public void t8() {
            f();
            this.s.Vc(1.0f);
            this.mediaEncoder.n(true);
        }

        @Override // com.oplus.aiunit.vision.hon
        public void x0(@NotNull MapView map) {
            Intrinsics.checkNotNullParameter(map, "map");
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.qmn
                @Override // java.lang.Runnable
                public final void run() {
                    TrackAniActivity.RecordPresentation.j(this.i);
                }
            }, this.s.MAP_READ_DELAY);
            final TrackAniActivity trackAniActivity = this.s;
            ThreadUtils.doInBackground("RecordEncod", new Runnable() { // from class: com.oplus.aiunit.vision.rmn
                @Override // java.lang.Runnable
                public final void run() {
                    TrackAniActivity.RecordPresentation.k(this.i, trackAniActivity);
                }
            });
        }

        public /* synthetic */ RecordPresentation(TrackAniActivity trackAniActivity, Context context, String str, String str2, com.heytap.sports.track.worker.b bVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(trackAniActivity, context, str, str2, (i & 8) != 0 ? com.heytap.sports.track.worker.b.INSTANCE.d(str, str2) : bVar);
        }
    }
}
