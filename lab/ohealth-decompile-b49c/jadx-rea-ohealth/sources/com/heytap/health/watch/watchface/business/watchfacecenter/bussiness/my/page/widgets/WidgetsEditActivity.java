package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationSlot;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$menu;
import com.heytap.health.watch.watchface.R$plurals;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.album.bean.AlbumItem;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.album.utils.AlbumSPUtil;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.WidgetsEditActivity;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.CircleImageView;
import com.heytap.health.watch.watchface.view.WfPreviewImageView;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.PhotoTypeSlot;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.af2;
import com.oplus.aiunit.vision.b40;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.frp;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.kje;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.lp7;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.p6b;
import com.oplus.aiunit.vision.pkp;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.tqp;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.uqp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 v2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001wB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010%\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016¢\u0006\u0004\b%\u0010&J%\u0010)\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\"H\u0016¢\u0006\u0004\b)\u0010&J\u001f\u0010,\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u000b¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\u000bH\u0016¢\u0006\u0004\b3\u0010\u0005J\u0017\u00106\u001a\u00020\u000b2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u000b¢\u0006\u0004\b8\u0010\u0005J#\u0010<\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u00112\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000b0:¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u000bH\u0016¢\u0006\u0004\b>\u0010\u0005J\u0017\u0010A\u001a\u00020\u00112\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u00112\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ)\u0010K\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020G2\b\u0010J\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u000bH\u0016¢\u0006\u0004\bM\u0010\u0005J\u0017\u0010N\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\bN\u0010\u0019J\u000f\u0010O\u001a\u00020\u000bH\u0002¢\u0006\u0004\bO\u0010\u0005R\u001b\u0010T\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010Q\u001a\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010Q\u001a\u0004\bW\u0010XR\u001b\u0010^\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010Q\u001a\u0004\b\\\u0010]R\u001b\u0010c\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010Q\u001a\u0004\ba\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010n\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020p0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020p0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010r¨\u0006x"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;", "Lcom/heytap/health/watch/watchface/base/BaseWatchFaceActivity;", "Lcom/oplus/aiunit/vision/uqp;", "Lcom/oplus/aiunit/vision/tqp;", "<init>", "()V", "Landroid/view/View;", "oa", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "", "ta", "(Landroid/os/Bundle;)V", "Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "Ra", "()Lcom/google/android/libraries/wear/companion/watchfaces/FavoriteWatchFace;", "", "Xa", "()Z", "Wa", "()Lcom/oplus/aiunit/vision/tqp;", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", CmcdData.STREAM_TYPE_LIVE, CmcdData.STREAMING_FORMAT_HLS, "Landroid/graphics/drawable/Drawable;", ResourcesUtil.ResourceType.DRAWABLE, "P4", "(Landroid/graphics/drawable/Drawable;)V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;", "editor", "", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationSlot;", "complicationSlotList", "D0", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;Ljava/util/List;)V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/UserStyleSetting;", "styleSettings", "e1", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;", "photoType", "Q3", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$PhotoSupportType;)V", "Lcom/oplus/aiunit/vision/sje;", "photoSlot", "Z3", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;Lcom/oplus/aiunit/vision/sje;)V", "Qa", "T0", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$EditingState;", "status", "O7", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor$EditingState;)V", "hb", "isSelectedCustomAlbum", "Lkotlin/Function0;", "callback", "mb", "(ZLkotlin/jvm/functions/Function0;)V", "onBackPressed", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "finish", "ib", "jb", "Lcom/heytap/health/watch/watchface/view/WfPreviewImageView;", "Lkotlin/Lazy;", "Va", "()Lcom/heytap/health/watch/watchface/view/WfPreviewImageView;", "mWatchFaceView", "Lcom/heytap/health/watch/watchface/view/CircleImageView;", CmcdData.OBJECT_TYPE_MANIFEST, "Ta", "()Lcom/heytap/health/watch/watchface/view/CircleImageView;", "mTintIv", "Lcom/coui/appcompat/tablayout/COUITabLayout;", "n", "Sa", "()Lcom/coui/appcompat/tablayout/COUITabLayout;", "mTabLayout", "Landroidx/viewpager/widget/ViewPager;", "o", "Ua", "()Landroidx/viewpager/widget/ViewPager;", "mViewPager", "Landroidx/appcompat/app/AlertDialog;", TtmlNode.TAG_P, "Landroidx/appcompat/app/AlertDialog;", "mProgressDialog", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditViewPagerAdapter;", "q", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditViewPagerAdapter;", "mAdapter", "r", "Z", "mEditing", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/PickVisualMediaRequest;", CmcdData.STREAMING_FORMAT_SS, "Landroidx/activity/result/ActivityResultLauncher;", "mSingleMediaPickLauncher", "t", "mMediaPickLauncher", "u", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetsEditActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetsEditActivity.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,466:1\n1563#2:467\n1634#2,3:468\n*S KotlinDebug\n*F\n+ 1 WidgetsEditActivity.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity\n*L\n118#1:467\n118#1:468,3\n*E\n"})
/* loaded from: classes2.dex */
public final class WidgetsEditActivity extends BaseWatchFaceActivity<uqp, tqp> implements uqp {

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int v = 8;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public AlertDialog mProgressDialog;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public volatile WidgetsEditViewPagerAdapter mAdapter;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean mEditing;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy mWatchFaceView = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bqp
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WidgetsEditActivity.db(this.i);
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy mTintIv = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.kqp
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WidgetsEditActivity.bb(this.i);
        }
    });

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy mTabLayout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lqp
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WidgetsEditActivity.ab(this.i);
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy mViewPager = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.mqp
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WidgetsEditActivity.cb(this.i);
        }
    });

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<PickVisualMediaRequest> mSingleMediaPickLauncher = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.nqp
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            WidgetsEditActivity.Za(this.a, (Uri) obj);
        }
    });

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<PickVisualMediaRequest> mMediaPickLauncher = registerForActivityResult(new ActivityResultContracts.PickMultipleVisualMedia(0, 1, null), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.oqp
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            WidgetsEditActivity.Ya(this.a, (List) obj);
        }
    });

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "displayName", "wfUnique", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "", "isWatchPull", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)V", "TAG_DISPLAY_NAME", "Ljava/lang/String;", "TAG_WF_UNIQUE", "TAG_IS_WATCH_PULL", "", "FIRST_SELECT_DELAY_MILLS", "J", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.WidgetsEditActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull String displayName, @NotNull String wfUnique) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(wfUnique, "wfUnique");
            Intent intent = new Intent(context, (Class<?>) WidgetsEditActivity.class);
            intent.putExtra("tag_display_name", displayName);
            intent.putExtra("tag_wf_unique", wfUnique);
            intent.putExtra("tag_wf_unique", wfUnique);
            context.startActivity(intent);
        }

        @JvmStatic
        public final void b(@NotNull Context context, @NotNull String displayName, @NotNull String wfUnique, boolean isWatchPull) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(wfUnique, "wfUnique");
            Intent intent = new Intent(context, (Class<?>) WidgetsEditActivity.class);
            intent.putExtra("tag_display_name", displayName);
            intent.putExtra("tag_wf_unique", wfUnique);
            intent.putExtra("tag_wf_unique", wfUnique);
            intent.putExtra("tag_is_watch_pull", isWatchPull);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    public static final void Ya(WidgetsEditActivity widgetsEditActivity, List uris) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        String TAG = widgetsEditActivity.i;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        hnp.a(TAG, "PickVisualMedia uris " + uris + " ");
        a3a a3aVarG = a3a.g();
        List<Uri> list = uris;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Uri uri : list) {
            ImageItem imageItem = new ImageItem();
            imageItem.mUriPath = lp7.h(widgetsEditActivity, uri, p6b.a(uri.toString())).toString();
            arrayList.add(imageItem);
        }
        a3aVarG.p(arrayList);
        String TAG2 = widgetsEditActivity.i;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        hnp.a(TAG2, "PickVisualMedia selectedImages " + a3a.g().j() + " ");
        ((tqp) widgetsEditActivity.k).q(true, null);
    }

    public static final void Za(WidgetsEditActivity widgetsEditActivity, Uri uri) {
        String TAG = widgetsEditActivity.i;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        hnp.a(TAG, "PickVisualMedia uri " + uri + " ");
        a3a a3aVarG = a3a.g();
        ArrayList arrayList = new ArrayList();
        ImageItem imageItem = new ImageItem();
        imageItem.mUriPath = lp7.h(widgetsEditActivity, uri, p6b.a(String.valueOf(uri))).toString();
        arrayList.add(imageItem);
        a3aVarG.p(arrayList);
        String TAG2 = widgetsEditActivity.i;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        hnp.a(TAG2, "PickVisualMedia selectedImages " + a3a.g().j() + " ");
        ((tqp) widgetsEditActivity.k).q(true, null);
    }

    public static final COUITabLayout ab(WidgetsEditActivity widgetsEditActivity) {
        return (COUITabLayout) widgetsEditActivity.findViewById(R$id.tab_layout);
    }

    public static final CircleImageView bb(WidgetsEditActivity widgetsEditActivity) {
        return (CircleImageView) widgetsEditActivity.findViewById(R$id.iv_tint);
    }

    public static final ViewPager cb(WidgetsEditActivity widgetsEditActivity) {
        return (ViewPager) widgetsEditActivity.findViewById(R$id.view_pager);
    }

    public static final WfPreviewImageView db(WidgetsEditActivity widgetsEditActivity) {
        return (WfPreviewImageView) widgetsEditActivity.findViewById(R$id.iv_watch_face);
    }

    @JvmStatic
    public static final void eb(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        INSTANCE.a(context, str, str2);
    }

    public static final void fb(WidgetsEditActivity widgetsEditActivity, HashMap map, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        ((tqp) widgetsEditActivity.k).w(false);
        map.put("position1", "2");
        dxg.g("2002", map);
    }

    public static final void gb(HashMap map, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        map.put("position1", "3");
        dxg.g("2002", map);
    }

    private final void ib(Intent intent) {
        int intExtra = intent.getIntExtra("bundle_return_album_type", -1);
        hnp.a("AlbumHomeActivity", "[onNewIntent] type =" + intExtra);
        if (intExtra == 0) {
            ((tqp) this.k).q(true, null);
        }
    }

    public static final void kb(WidgetsEditActivity widgetsEditActivity, HashMap map, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        widgetsEditActivity.l();
        ((tqp) widgetsEditActivity.k).w(true);
        map.put("position1", "3");
        dxg.g("2002", map);
    }

    public static final void lb(HashMap map, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        map.put("position1", "2");
        dxg.g("2002", map);
    }

    public static final void nb(final WidgetsEditActivity widgetsEditActivity, LiveWatchFaceEditor liveWatchFaceEditor, List list) throws Resources.NotFoundException {
        if (widgetsEditActivity.mAdapter == null) {
            widgetsEditActivity.mAdapter = new WidgetsEditViewPagerAdapter(widgetsEditActivity.Ua(), liveWatchFaceEditor, widgetsEditActivity);
            widgetsEditActivity.Ua().setAdapter(widgetsEditActivity.mAdapter);
        }
        WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter = widgetsEditActivity.mAdapter;
        if (widgetsEditViewPagerAdapter != null) {
            widgetsEditViewPagerAdapter.v(list);
        }
        widgetsEditActivity.Ua().postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.jqp
            @Override // java.lang.Runnable
            public final void run() {
                WidgetsEditActivity.ob(this.i);
            }
        }, 300L);
    }

    public static final void ob(WidgetsEditActivity widgetsEditActivity) {
        WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter;
        WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter2 = widgetsEditActivity.mAdapter;
        if ((widgetsEditViewPagerAdapter2 != null ? widgetsEditViewPagerAdapter2.getMCurPosition() : -1) != -1 || (widgetsEditViewPagerAdapter = widgetsEditActivity.mAdapter) == null) {
            return;
        }
        widgetsEditViewPagerAdapter.q(0, widgetsEditActivity.Ta());
    }

    public static final void pb(final WidgetsEditActivity widgetsEditActivity, LiveWatchFaceEditor liveWatchFaceEditor, PhotoTypeSlot photoTypeSlot) throws Resources.NotFoundException {
        if (widgetsEditActivity.mAdapter == null) {
            widgetsEditActivity.mAdapter = new WidgetsEditViewPagerAdapter(widgetsEditActivity.Ua(), liveWatchFaceEditor, widgetsEditActivity);
            widgetsEditActivity.Ua().setAdapter(widgetsEditActivity.mAdapter);
        }
        WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter = widgetsEditActivity.mAdapter;
        if (widgetsEditViewPagerAdapter != null) {
            widgetsEditViewPagerAdapter.t(photoTypeSlot);
        }
        widgetsEditActivity.Ua().postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.gqp
            @Override // java.lang.Runnable
            public final void run() {
                WidgetsEditActivity.qb(this.i);
            }
        }, 300L);
    }

    public static final void qb(WidgetsEditActivity widgetsEditActivity) {
        WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter;
        WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter2 = widgetsEditActivity.mAdapter;
        if ((widgetsEditViewPagerAdapter2 != null ? widgetsEditViewPagerAdapter2.getMCurPosition() : -1) != -1 || (widgetsEditViewPagerAdapter = widgetsEditActivity.mAdapter) == null) {
            return;
        }
        widgetsEditViewPagerAdapter.q(0, widgetsEditActivity.Ta());
    }

    public static final void rb(final WidgetsEditActivity widgetsEditActivity, LiveWatchFaceEditor liveWatchFaceEditor, LiveWatchFaceEditor.PhotoSupportType photoSupportType) throws Resources.NotFoundException {
        if (widgetsEditActivity.mAdapter == null) {
            widgetsEditActivity.mAdapter = new WidgetsEditViewPagerAdapter(widgetsEditActivity.Ua(), liveWatchFaceEditor, widgetsEditActivity);
            widgetsEditActivity.Ua().setAdapter(widgetsEditActivity.mAdapter);
        }
        WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter = widgetsEditActivity.mAdapter;
        if (widgetsEditViewPagerAdapter != null) {
            widgetsEditViewPagerAdapter.x(photoSupportType);
        }
        widgetsEditActivity.Ua().postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.hqp
            @Override // java.lang.Runnable
            public final void run() {
                WidgetsEditActivity.sb(this.i);
            }
        }, 300L);
    }

    public static final void sb(WidgetsEditActivity widgetsEditActivity) {
        WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter;
        WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter2 = widgetsEditActivity.mAdapter;
        if ((widgetsEditViewPagerAdapter2 != null ? widgetsEditViewPagerAdapter2.getMCurPosition() : -1) != -1 || (widgetsEditViewPagerAdapter = widgetsEditActivity.mAdapter) == null) {
            return;
        }
        widgetsEditViewPagerAdapter.q(0, widgetsEditActivity.Ta());
    }

    public static final void tb(final WidgetsEditActivity widgetsEditActivity, LiveWatchFaceEditor liveWatchFaceEditor, List list) throws Resources.NotFoundException {
        if (widgetsEditActivity.mAdapter == null) {
            widgetsEditActivity.mAdapter = new WidgetsEditViewPagerAdapter(widgetsEditActivity.Ua(), liveWatchFaceEditor, widgetsEditActivity);
            widgetsEditActivity.Ua().setAdapter(widgetsEditActivity.mAdapter);
        }
        WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter = widgetsEditActivity.mAdapter;
        if (widgetsEditViewPagerAdapter != null) {
            widgetsEditViewPagerAdapter.z(list);
        }
        widgetsEditActivity.Ua().postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.iqp
            @Override // java.lang.Runnable
            public final void run() {
                WidgetsEditActivity.ub(this.i);
            }
        }, 300L);
    }

    public static final void ub(WidgetsEditActivity widgetsEditActivity) {
        WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter;
        WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter2 = widgetsEditActivity.mAdapter;
        if ((widgetsEditViewPagerAdapter2 != null ? widgetsEditViewPagerAdapter2.getMCurPosition() : -1) != -1 || (widgetsEditViewPagerAdapter = widgetsEditActivity.mAdapter) == null) {
            return;
        }
        widgetsEditViewPagerAdapter.q(0, widgetsEditActivity.Ta());
    }

    @Override // com.oplus.aiunit.vision.uqp
    public void D0(@NotNull final LiveWatchFaceEditor editor, @NotNull final List<? extends ComplicationSlot> complicationSlotList) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(complicationSlotList, "complicationSlotList");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.eqp
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                WidgetsEditActivity.nb(this.i, editor, complicationSlotList);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.uqp
    public void O7(@NotNull LiveWatchFaceEditor.EditingState status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == LiveWatchFaceEditor.EditingState.CANNOT_EDIT || status == LiveWatchFaceEditor.EditingState.UNKNOWN) {
            String TAG = this.i;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            hnp.g(TAG, "status is CANNOT_EDIT or UNKNOWN ");
        } else if (status == LiveWatchFaceEditor.EditingState.IS_EDITING) {
            this.mEditing = true;
        } else if (status == LiveWatchFaceEditor.EditingState.CAN_EDIT && this.mEditing) {
            T0();
        }
    }

    @Override // com.oplus.aiunit.vision.uqp
    public void P4(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Va().setImageDrawable(drawable);
    }

    @Override // com.oplus.aiunit.vision.uqp
    public void Q3(@NotNull final LiveWatchFaceEditor editor, @NotNull final LiveWatchFaceEditor.PhotoSupportType photoType) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(photoType, "photoType");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.fqp
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                WidgetsEditActivity.rb(this.i, editor, photoType);
            }
        });
    }

    public final void Qa() {
        l();
        ((tqp) this.k).w(false);
    }

    @Nullable
    public final FavoriteWatchFace Ra() {
        return ((tqp) this.k).getMFavoriteWatchFace();
    }

    public final COUITabLayout Sa() {
        Object value = this.mTabLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUITabLayout) value;
    }

    @Override // com.oplus.aiunit.vision.uqp
    public void T0() {
        h();
        finish();
    }

    public final CircleImageView Ta() {
        Object value = this.mTintIv.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CircleImageView) value;
    }

    public final ViewPager Ua() {
        Object value = this.mViewPager.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewPager) value;
    }

    public final WfPreviewImageView Va() {
        Object value = this.mWatchFaceView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (WfPreviewImageView) value;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    @NotNull
    /* renamed from: Wa, reason: merged with bridge method [inline-methods] */
    public tqp sa() {
        return new frp();
    }

    public final boolean Xa() {
        return ((tqp) this.k).getMWatchPull();
    }

    @Override // com.oplus.aiunit.vision.uqp
    public void Z3(@NotNull final LiveWatchFaceEditor editor, @NotNull final PhotoTypeSlot photoSlot) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(photoSlot, "photoSlot");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.cqp
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                WidgetsEditActivity.pb(this.i, editor, photoSlot);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.uqp
    public void e1(@NotNull final LiveWatchFaceEditor editor, @NotNull final List<? extends UserStyleSetting> styleSettings) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(styleSettings, "styleSettings");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.dqp
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                WidgetsEditActivity.tb(this.i, editor, styleSettings);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, android.app.Activity
    public void finish() {
        super.finish();
        b40.a.l();
        kje.a.c();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void h() {
        AlertDialog alertDialog = this.mProgressDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void hb() {
        u51 u51VarG = onp.l().g();
        if (u51VarG != null) {
            int size = 24 - AlbumSPUtil.m(this, u51VarG.n()).size();
            if (size <= 0) {
                iin.e(getResources().getQuantityString(R$plurals.watch_face_album_select_max_photos, 24, 24));
            } else if (size == 1) {
                this.mSingleMediaPickLauncher.launch(PickVisualMediaRequestKt.PickVisualMediaRequest$default(new ActivityResultContracts.PickVisualMedia.SingleMimeType("image/*"), 0, false, null, 14, null));
            } else {
                this.mMediaPickLauncher.launch(new PickVisualMediaRequest.Builder().setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE).setMaxItems(size).build());
            }
        }
    }

    public final void jb() {
        String strX2 = tkp.a(lo4.managerApi.getActiveNodeId()).x2();
        if (TextUtils.isEmpty(strX2)) {
            return;
        }
        final HashMap map = new HashMap();
        map.put("moduleid", "4");
        new COUIAlertDialogBuilder(this.mContext).setTitle(this.mContext.getString(R$string.watch_face_power_warning_tip_title)).setMessage(strX2).setPositiveButton(R$string.watch_face_power_warning_tip_continue, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.rqp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WidgetsEditActivity.kb(this.i, map, dialogInterface, i);
            }
        }).setNegativeButton(R$string.watch_face_power_warning_tip_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.sqp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WidgetsEditActivity.lb(map, dialogInterface, i);
            }
        }).setCancelable(false).create().show();
        map.put("position1", "1");
        dxg.g("2000", map);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.oplus.aiunit.vision.ip9
    public void l() {
        AlertDialog alertDialog = this.mProgressDialog;
        if (alertDialog != null) {
            af2 af2Var = af2.a;
            Intrinsics.checkNotNull(alertDialog);
            af2Var.e(alertDialog);
        } else {
            af2 af2Var2 = af2.a;
            String string = getString(R$string.watch_face_loading);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.mProgressDialog = af2Var2.c(this, string);
        }
    }

    public final void mb(boolean isSelectedCustomAlbum, @NotNull Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((tqp) this.k).x(isSelectedCustomAlbum, callback);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    @NotNull
    public View oa() {
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.watch_face_activity_widgets_edit, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 3) {
            int iE = oea.e(data, "bundle_return_album_type", 0);
            ((tqp) this.k).q(iE == 0, (AlbumItem) oea.g(data, "bundle_return_album_cover"));
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        final HashMap map = new HashMap();
        map.put("moduleid", "5");
        new COUIAlertDialogBuilder(this.mContext).setTitle(getString(R$string.watch_face_widgets_quit_tip)).setPositiveButton(R$string.watch_face_widgets_edit_quit_confirm, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.pqp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WidgetsEditActivity.fb(this.i, map, dialogInterface, i);
            }
        }).setNegativeButton(R$string.watch_face_widgets_edit_quit_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.qqp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WidgetsEditActivity.gb(map, dialogInterface, i);
            }
        }).setCancelable(false).create().show();
        map.put("position1", "1");
        dxg.g("2000", map);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.watch_face_menu_widgets_edit, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        ib(intent);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R$id.menu_cancel) {
            ((tqp) this.k).w(false);
            HashMap map = new HashMap();
            map.put("moduleid", "1");
            map.put("position1", "1");
            dxg.g("2002", map);
            return true;
        }
        if (item.getItemId() != R$id.menu_done) {
            return super.onOptionsItemSelected(item);
        }
        HashMap map2 = new HashMap();
        map2.put("moduleid", "1");
        map2.put("position1", "2");
        dxg.g("2002", map2);
        pkp pkpVarA = tkp.a(lo4.managerApi.getActiveNodeId());
        if (!pkpVarA.isConnected()) {
            hnp.g("WatchFaceMyFacesAdapter", "onOptionsItemSelected wf edit failed,and is not Connected");
            iin.e(this.mContext.getString(pkpVarA.b2()));
            return true;
        }
        if (((tqp) this.k).t()) {
            jb();
        } else {
            l();
            ((tqp) this.k).v();
        }
        return true;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    public void ta(@Nullable Bundle savedInstanceState) {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setIsTitleCenterStyle(true);
        this.mToolbar.setTitle(((tqp) this.k).getMDisplayName());
        initToolbar(this.mToolbar, false);
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        if (deviceInfoH != null) {
            Va().setDeviceInfo(deviceInfoH);
            Proto.ScreenType screenType = deviceInfoH.getScreenType();
            Intrinsics.checkNotNullExpressionValue(screenType, "getScreenType(...)");
            if (screenType == Proto.ScreenType.SCREEN_TYPE_OVAL) {
                Ta().setType(0);
            }
        }
        Sa().setupWithViewPager(Ua());
        Ua().addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.WidgetsEditActivity$initViews$2
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                WidgetsEditViewPagerAdapter widgetsEditViewPagerAdapter = this.i.mAdapter;
                if (widgetsEditViewPagerAdapter != null) {
                    widgetsEditViewPagerAdapter.q(position, this.i.Ta());
                }
            }
        });
        HashMap map = new HashMap();
        map.put("moduleid", -1);
        dxg.g("2000", map);
    }
}
