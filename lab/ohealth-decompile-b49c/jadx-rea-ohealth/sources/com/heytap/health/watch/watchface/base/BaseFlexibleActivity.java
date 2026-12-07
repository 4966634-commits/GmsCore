package com.heytap.health.watch.watchface.base;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.Group;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.view.processbuttonview.ProgressView;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$plurals;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseFlexibleActivity;
import com.heytap.health.watch.watchface.base.BaseFlexiblePresenter;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import com.heytap.health.watch.watchface.business.flexible.ComplicationListFragment;
import com.heytap.health.watch.watchface.business.flexible.adapter.AlbumPhotoAdapter;
import com.heytap.health.watch.watchface.business.flexible.adapter.ComplicationSummaryAdapter;
import com.heytap.health.watch.watchface.business.flexible.adapter.PreviewAdapter;
import com.heytap.health.watch.watchface.business.flexible.adapter.TimeColorAdapter;
import com.heytap.health.watch.watchface.business.flexible.adapter.TimeStyleAdapter;
import com.heytap.health.watch.watchface.business.flexible.bean.AlbumPhotoBean;
import com.heytap.health.watch.watchface.business.flexible.bean.AlbumTimeBean;
import com.heytap.health.watch.watchface.business.flexible.bean.ComplicationSummaryBean;
import com.heytap.health.watch.watchface.business.flexible.bean.a;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.edit.AlbumEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.album.page.select.AlbumSelectActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.GridLayoutManagerNoScroll;
import com.oplus.aiunit.vision.TimeStyleBean;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.af2;
import com.oplus.aiunit.vision.cp9;
import com.oplus.aiunit.vision.d40;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.nde;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.tz3;
import com.oplus.aiunit.vision.zde;
import com.support.appcompat.R$anim;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000 \u008a\u0001*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u00012\u00020\u0006:\u0002\u008b\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0019\u0010\u0019\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J/\u0010(\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010\bJ\u0019\u0010+\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b+\u0010\u0010J\u000f\u0010,\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010\bJ\u000f\u0010-\u001a\u00020\tH\u0016¢\u0006\u0004\b-\u0010\bJ\u0017\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\t2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020\tH\u0014¢\u0006\u0004\b3\u0010\bJ\u001d\u00107\u001a\u00020\t2\f\u00106\u001a\b\u0012\u0004\u0012\u00020504H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\t2\u0006\u00109\u001a\u00020\"H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\t2\u0006\u0010<\u001a\u00020.H\u0016¢\u0006\u0004\b=\u00101J\u001d\u0010@\u001a\u00020\t2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020>04H\u0016¢\u0006\u0004\b@\u00108J\u001f\u0010B\u001a\u00020\t2\u0006\u0010A\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020>H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020&2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\tH\u0017¢\u0006\u0004\bH\u0010\bR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001b\u0010R\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010O\u001a\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020X8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010O\u001a\u0004\bZ\u0010[R&\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000e0]8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR$\u0010j\u001a\u0004\u0018\u00010c8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR$\u0010r\u001a\u0004\u0018\u00010k8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR$\u0010z\u001a\u0004\u0018\u00010s8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR'\u0010\u0082\u0001\u001a\u0004\u0018\u00010{8\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001f\u0010\u0087\u0001\u001a\n\u0012\u0005\u0012\u00030\u0084\u00010\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001f\u0010\u0089\u0001\u001a\n\u0012\u0005\u0012\u00030\u0084\u00010\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0086\u0001¨\u0006\u008c\u0001"}, d2 = {"Lcom/heytap/health/watch/watchface/base/BaseFlexibleActivity;", "Lcom/oplus/aiunit/vision/cp9;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/heytap/health/watch/watchface/base/BaseFlexiblePresenter;", "P", "Lcom/heytap/health/watch/watchface/base/BaseWatchFaceSyncActivity;", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationSummaryAdapter$a;", "<init>", "()V", "", "rb", "pb", "Lcom/heytap/health/watch/watchface/business/flexible/bean/b;", "itemBean", "Landroid/view/View;", "fb", "(Lcom/heytap/health/watch/watchface/business/flexible/bean/b;)Landroid/view/View;", "Lcom/heytap/health/watch/watchface/business/flexible/ComplicationListFragment;", "fragment", "Xa", "(Lcom/heytap/health/watch/watchface/business/flexible/ComplicationListFragment;)V", "Wa", "cb", "Landroid/os/Bundle;", "savedInstanceState", "z6", "(Landroid/os/Bundle;)V", "wa", "()Landroid/view/View;", "", CityBean.POS, "B7", "(I)Landroid/view/View;", "stage", "", "str", "", "progress", "", XmlReader.VALUE_ENABLE, "g6", "(ILjava/lang/String;FZ)V", "T2", "jb", "Y", "E8", "Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumPhotoBean;", "dataBean", "yb", "(Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumPhotoBean;)V", "zb", "onDestroy", "", "Lcom/oplus/aiunit/vision/d40;", "previewList", "K6", "(Ljava/util/List;)V", "styleColor", "f9", "(Ljava/lang/String;)V", "photoBean", "y9", "Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;", "complicationSummaryBeans", "c4", "index", "Y6", "(ILcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;)V", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "Landroidx/appcompat/app/AlertDialog;", "o", "Landroidx/appcompat/app/AlertDialog;", "uploadDialog", "Landroidx/viewpager2/widget/ViewPager2;", TtmlNode.TAG_P, "Lkotlin/Lazy;", "mb", "()Landroidx/viewpager2/widget/ViewPager2;", "mPreviewVp", "Landroid/widget/LinearLayout;", "q", "kb", "()Landroid/widget/LinearLayout;", "mContentLy", "Lcom/heytap/health/base/view/processbuttonview/ProgressView;", "r", "nb", "()Lcom/heytap/health/base/view/processbuttonview/ProgressView;", "mProgressView", "", CmcdData.STREAMING_FORMAT_SS, "Ljava/util/Map;", "ob", "()Ljava/util/Map;", "mViewMap", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/PreviewAdapter;", "t", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/PreviewAdapter;", "getMPreviewAdapter", "()Lcom/heytap/health/watch/watchface/business/flexible/adapter/PreviewAdapter;", "setMPreviewAdapter", "(Lcom/heytap/health/watch/watchface/business/flexible/adapter/PreviewAdapter;)V", "mPreviewAdapter", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/AlbumPhotoAdapter;", "u", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/AlbumPhotoAdapter;", "lb", "()Lcom/heytap/health/watch/watchface/business/flexible/adapter/AlbumPhotoAdapter;", "Ab", "(Lcom/heytap/health/watch/watchface/business/flexible/adapter/AlbumPhotoAdapter;)V", "mPhotoAdapter", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeColorAdapter;", "v", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeColorAdapter;", "getMColorAdapter", "()Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeColorAdapter;", "setMColorAdapter", "(Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeColorAdapter;)V", "mColorAdapter", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationSummaryAdapter;", "w", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationSummaryAdapter;", "getMComplicationSummaryAdapter", "()Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationSummaryAdapter;", "setMComplicationSummaryAdapter", "(Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationSummaryAdapter;)V", "mComplicationSummaryAdapter", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "x", "Landroidx/activity/result/ActivityResultLauncher;", "mAddPhotoLauncher", "y", "mEditPhotoLauncher", "z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class BaseFlexibleActivity<V extends cp9, P extends BaseFlexiblePresenter<V>> extends BaseWatchFaceSyncActivity<V, P> implements cp9, ComplicationSummaryAdapter.a {

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public AlertDialog uploadDialog;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public PreviewAdapter mPreviewAdapter;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public AlbumPhotoAdapter mPhotoAdapter;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public TimeColorAdapter mColorAdapter;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public ComplicationSummaryAdapter mComplicationSummaryAdapter;
    public static final int A = 8;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy mPreviewVp = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.i81
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseFlexibleActivity.wb(this.i);
        }
    });

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy mContentLy = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.q81
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseFlexibleActivity.ub(this.i);
        }
    });

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy mProgressView = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.r81
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseFlexibleActivity.xb(this.i);
        }
    });

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Map<String, View> mViewMap = new LinkedHashMap();

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> mAddPhotoLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.s81
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            BaseFlexibleActivity.tb(this.a, (ActivityResult) obj);
        }
    });

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> mEditPhotoLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.t81
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            BaseFlexibleActivity.vb(this.a, (ActivityResult) obj);
        }
    });

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/heytap/health/watch/watchface/base/BaseFlexibleActivity$b", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "onAnimationRepeat", "onAnimationEnd", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Animation.AnimationListener {
        public final /* synthetic */ BaseFlexibleActivity<V, P> i;
        public final /* synthetic */ ComplicationListFragment j;

        public b(BaseFlexibleActivity<V, P> baseFlexibleActivity, ComplicationListFragment complicationListFragment) {
            this.i = baseFlexibleActivity;
            this.j = complicationListFragment;
        }

        public static final void b(BaseFlexibleActivity baseFlexibleActivity) {
            ((FrameLayout) baseFlexibleActivity.findViewById(R$id.fl_complication_list)).setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            FragmentTransaction fragmentTransactionRemove = this.i.getSupportFragmentManager().beginTransaction().remove(this.j);
            final BaseFlexibleActivity<V, P> baseFlexibleActivity = this.i;
            fragmentTransactionRemove.runOnCommit(new Runnable() { // from class: com.oplus.aiunit.vision.z81
                @Override // java.lang.Runnable
                public final void run() {
                    BaseFlexibleActivity.b.b(baseFlexibleActivity);
                }
            }).commitNow();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/watch/watchface/base/BaseFlexibleActivity$c", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/AlbumPhotoAdapter$b;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "", "index", "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "item", "b", "(ILcom/heytap/health/watch/watchface/business/album/bean/ImageItem;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements AlbumPhotoAdapter.b {
        public final /* synthetic */ BaseFlexibleActivity<V, P> a;
        public final /* synthetic */ AlbumPhotoBean b;

        public c(BaseFlexibleActivity<V, P> baseFlexibleActivity, AlbumPhotoBean albumPhotoBean) {
            this.a = baseFlexibleActivity;
            this.b = albumPhotoBean;
        }

        @Override // com.heytap.health.watch.watchface.business.flexible.adapter.AlbumPhotoAdapter.b
        public void a() {
            this.a.yb(this.b);
        }

        @Override // com.heytap.health.watch.watchface.business.flexible.adapter.AlbumPhotoAdapter.b
        public void b(int index, ImageItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ((BaseFlexiblePresenter) this.a.k).I0(index, item);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/watchface/base/BaseFlexibleActivity$d", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeColorAdapter$b;", "", "color", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements TimeColorAdapter.b {
        public final /* synthetic */ BaseFlexibleActivity<V, P> a;

        public d(BaseFlexibleActivity<V, P> baseFlexibleActivity) {
            this.a = baseFlexibleActivity;
        }

        @Override // com.heytap.health.watch.watchface.business.flexible.adapter.TimeColorAdapter.b
        public void a(String color) {
            Intrinsics.checkNotNullParameter(color, "color");
            if (((BaseFlexiblePresenter) this.a.k).getMIsTransferring()) {
                iin.e(this.a.getString(R$string.watch_face_album_operate_no_allow));
            } else {
                ((BaseFlexiblePresenter) this.a.k).M0(color);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/watch/watchface/base/BaseFlexibleActivity$e", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/TimeStyleAdapter$a;", "", "index", "Lcom/oplus/aiunit/vision/sen;", "item", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILcom/oplus/aiunit/vision/sen;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements TimeStyleAdapter.a {
        public final /* synthetic */ BaseFlexibleActivity<V, P> a;
        public final /* synthetic */ Group b;
        public final /* synthetic */ Group c;

        public e(BaseFlexibleActivity<V, P> baseFlexibleActivity, Group group, Group group2) {
            this.a = baseFlexibleActivity;
            this.b = group;
            this.c = group2;
        }

        @Override // com.heytap.health.watch.watchface.business.flexible.adapter.TimeStyleAdapter.a
        public void a(int index, TimeStyleBean item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (((BaseFlexiblePresenter) this.a.k).getMIsTransferring()) {
                iin.e(this.a.getString(R$string.watch_face_album_operate_no_allow));
                return;
            }
            ((BaseFlexiblePresenter) this.a.k).O0(index, item.getType());
            if (item.getType() == 1) {
                this.b.setVisibility(8);
                this.c.setVisibility(8);
            } else {
                this.b.setVisibility(0);
                this.c.setVisibility(0);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/watch/watchface/base/BaseFlexibleActivity$f", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements zde.f {
        public final /* synthetic */ AlbumPhotoBean a;
        public final /* synthetic */ BaseFlexibleActivity<V, P> b;

        public f(AlbumPhotoBean albumPhotoBean, BaseFlexibleActivity<V, P> baseFlexibleActivity) {
            this.a = albumPhotoBean;
            this.b = baseFlexibleActivity;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            a3a.g().q(this.a.getMaxCount());
            a3a.g().p(CollectionsKt.asReversedMutable(this.a.getPhotos()));
            if (((BaseFlexiblePresenter) this.b.k).s() != null) {
                Intent intent = new Intent(this.b, (Class<?>) AlbumSelectActivity.class);
                intent.putExtra("bundle_device_info", ((BaseFlexiblePresenter) this.b.k).s().toByteArray());
                intent.putExtra("bundle_des_class", this.b.getClass());
                this.b.mAddPhotoLauncher.launch(intent);
            }
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/heytap/health/watch/watchface/base/BaseFlexibleActivity$g", "Lcom/heytap/health/watch/watchface/business/flexible/ComplicationListFragment$b;", "", "slotId", "", "b", "(I)V", "providerId", "", "widgetName", "c", "(IILjava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g implements ComplicationListFragment.b {
        public final /* synthetic */ BaseFlexibleActivity<V, P> a;
        public final /* synthetic */ ComplicationListFragment b;

        public g(BaseFlexibleActivity<V, P> baseFlexibleActivity, ComplicationListFragment complicationListFragment) {
            this.a = baseFlexibleActivity;
            this.b = complicationListFragment;
        }

        @Override // com.heytap.health.watch.watchface.business.flexible.ComplicationListFragment.b
        public void a(int slotId, int providerId) {
            ((BaseFlexiblePresenter) this.a.k).D0(slotId, providerId);
        }

        @Override // com.heytap.health.watch.watchface.business.flexible.ComplicationListFragment.b
        public void b(int slotId) throws Resources.NotFoundException {
            this.a.Wa(this.b);
            BaseFlexiblePresenter baseFlexiblePresenter = (BaseFlexiblePresenter) this.a.k;
            if (baseFlexiblePresenter != null) {
                baseFlexiblePresenter.A0(slotId);
            }
        }

        @Override // com.heytap.health.watch.watchface.business.flexible.ComplicationListFragment.b
        public void c(int slotId, int providerId, String widgetName) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(widgetName, "widgetName");
            this.a.Wa(this.b);
            ((BaseFlexiblePresenter) this.a.k).C0(slotId, providerId, widgetName);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/watch/watchface/base/BaseFlexibleActivity$h", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class h implements zde.f {
        public final /* synthetic */ AlbumPhotoBean a;
        public final /* synthetic */ BaseFlexibleActivity<V, P> b;

        public h(AlbumPhotoBean albumPhotoBean, BaseFlexibleActivity<V, P> baseFlexibleActivity) {
            this.a = albumPhotoBean;
            this.b = baseFlexibleActivity;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            a3a.g().q(this.a.getMaxCount());
            a3a.g().l(this.a.getPhotos());
            if (((BaseFlexiblePresenter) this.b.k).s() != null) {
                BaseFlexibleActivity<V, P> baseFlexibleActivity = this.b;
                Intent intentZa = AlbumEditActivity.za(baseFlexibleActivity, ((BaseFlexiblePresenter) baseFlexibleActivity.k).s(), 2);
                ActivityResultLauncher activityResultLauncher = this.b.mEditPhotoLauncher;
                Intrinsics.checkNotNull(intentZa);
                activityResultLauncher.launch(intentZa);
            }
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public static final void Bb(BaseFlexibleActivity baseFlexibleActivity, boolean z, int i, String str, float f2) {
        baseFlexibleActivity.nb().setEnabled(z);
        baseFlexibleActivity.nb().setState(i);
        baseFlexibleActivity.nb().f(str, f2);
    }

    public static final void Ya(BaseFlexibleActivity baseFlexibleActivity, List list) {
        ComplicationSummaryAdapter complicationSummaryAdapter = baseFlexibleActivity.mComplicationSummaryAdapter;
        if (complicationSummaryAdapter != null) {
            complicationSummaryAdapter.t(list);
        }
    }

    public static final void Za(BaseFlexibleActivity baseFlexibleActivity, AlbumPhotoBean albumPhotoBean) {
        AlbumPhotoAdapter albumPhotoAdapter = baseFlexibleActivity.mPhotoAdapter;
        if (albumPhotoAdapter != null) {
            albumPhotoAdapter.t(albumPhotoBean.getPhotos());
        }
    }

    public static final void ab(BaseFlexibleActivity baseFlexibleActivity, List list) {
        PreviewAdapter previewAdapter = baseFlexibleActivity.mPreviewAdapter;
        if (previewAdapter != null) {
            previewAdapter.s(list);
        }
    }

    public static final void bb(BaseFlexibleActivity baseFlexibleActivity, String str) {
        PreviewAdapter previewAdapter = baseFlexibleActivity.mPreviewAdapter;
        if (previewAdapter != null) {
            previewAdapter.v(str);
        }
    }

    public static final void db(DialogInterface dialogInterface, int i) {
    }

    public static final void eb(BaseFlexibleActivity baseFlexibleActivity, DialogInterface dialogInterface, int i) {
        ((BaseFlexiblePresenter) baseFlexibleActivity.k).u0();
        baseFlexibleActivity.finish();
    }

    public static final void gb(BaseFlexibleActivity baseFlexibleActivity, AlbumPhotoBean albumPhotoBean, View view) {
        baseFlexibleActivity.zb(albumPhotoBean);
    }

    public static final void hb(RadioButton radioButton, BaseFlexibleActivity baseFlexibleActivity, TimeStyleAdapter timeStyleAdapter, RadioButton radioButton2, View view) {
        if (radioButton.isChecked()) {
            return;
        }
        if (((BaseFlexiblePresenter) baseFlexibleActivity.k).getMIsTransferring()) {
            iin.e(baseFlexibleActivity.getString(R$string.watch_face_album_operate_no_allow));
            return;
        }
        ((BaseFlexiblePresenter) baseFlexibleActivity.k).N0(0);
        timeStyleAdapter.t(tz3.a.g(0));
        radioButton.setChecked(true);
        radioButton2.setChecked(false);
    }

    public static final void ib(RadioButton radioButton, BaseFlexibleActivity baseFlexibleActivity, TimeStyleAdapter timeStyleAdapter, RadioButton radioButton2, View view) {
        if (radioButton.isChecked()) {
            return;
        }
        if (((BaseFlexiblePresenter) baseFlexibleActivity.k).getMIsTransferring()) {
            iin.e(baseFlexibleActivity.getString(R$string.watch_face_album_operate_no_allow));
            return;
        }
        ((BaseFlexiblePresenter) baseFlexibleActivity.k).N0(1);
        timeStyleAdapter.t(tz3.a.g(1));
        radioButton.setChecked(true);
        radioButton2.setChecked(false);
    }

    public static final void qb(int i, View page, float f2) {
        Intrinsics.checkNotNullParameter(page, "page");
        page.setTranslationX((-i) * f2);
    }

    private final void rb() {
        String string = getString(R$string.watch_face_install_apply);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        g6(0, string, 0.0f, true);
        nb().getProgressView().setProgressBtnBackgroundSecondColor(getColor(R$color.watch_face_progress_view_bg_gray));
        nb().getNormalButton().setDisabledColor(getColor(R$color.watch_face_progress_view_btn_disable_gray));
        nb().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.m81
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseFlexibleActivity.sb(this.i, view);
            }
        });
    }

    public static final void sb(BaseFlexibleActivity baseFlexibleActivity, View view) {
        if (((BaseFlexiblePresenter) baseFlexibleActivity.k).getMIsTransferring()) {
            iin.e(baseFlexibleActivity.getString(R$string.watch_face_album_operate_no_allow));
        } else {
            ((BaseFlexiblePresenter) baseFlexibleActivity.k).L0();
        }
    }

    public static final void tb(BaseFlexibleActivity baseFlexibleActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getResultCode() == -1) {
            ((BaseFlexiblePresenter) baseFlexibleActivity.k).G0();
        }
    }

    public static final LinearLayout ub(BaseFlexibleActivity baseFlexibleActivity) {
        return (LinearLayout) baseFlexibleActivity.findViewById(R$id.ll_content_root);
    }

    public static final void vb(BaseFlexibleActivity baseFlexibleActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getResultCode() == -1) {
            BaseFlexiblePresenter baseFlexiblePresenter = (BaseFlexiblePresenter) baseFlexibleActivity.k;
            List<ImageItem> listJ = a3a.g().j();
            Intrinsics.checkNotNullExpressionValue(listJ, "getSelectedImages(...)");
            List<ImageItem> listE = a3a.g().e();
            Intrinsics.checkNotNullExpressionValue(listE, "getAllImages(...)");
            baseFlexiblePresenter.J0(listJ, listE);
        }
    }

    public static final ViewPager2 wb(BaseFlexibleActivity baseFlexibleActivity) {
        return (ViewPager2) baseFlexibleActivity.findViewById(R$id.vp_preview);
    }

    public static final ProgressView xb(BaseFlexibleActivity baseFlexibleActivity) {
        return (ProgressView) baseFlexibleActivity.findViewById(R$id.progress_view);
    }

    public final void Ab(@Nullable AlbumPhotoAdapter albumPhotoAdapter) {
        this.mPhotoAdapter = albumPhotoAdapter;
    }

    @Override // com.oplus.aiunit.vision.cp9
    @Nullable
    public View B7(int pos) {
        PreviewAdapter previewAdapter = this.mPreviewAdapter;
        Intrinsics.checkNotNull(previewAdapter);
        return previewAdapter.t(pos);
    }

    @Override // com.oplus.aiunit.vision.cp9
    public void E8() {
        AlertDialog alertDialog;
        AlertDialog alertDialog2 = this.uploadDialog;
        if (alertDialog2 == null || !alertDialog2.isShowing() || (alertDialog = this.uploadDialog) == null) {
            return;
        }
        alertDialog.dismiss();
    }

    @Override // com.oplus.aiunit.vision.cp9
    public void K6(@NotNull final List<d40> previewList) {
        Intrinsics.checkNotNullParameter(previewList, "previewList");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.j81
            @Override // java.lang.Runnable
            public final void run() {
                BaseFlexibleActivity.ab(this.i, previewList);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.cp9
    public void T2() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new BaseFlexibleActivity$initContentView$1(this, null), 3, null);
    }

    public final void Wa(ComplicationListFragment fragment) throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(fragment.getContext(), R$anim.coui_push_down_exit_activitydialog);
        animationLoadAnimation.setAnimationListener(new b(this, fragment));
        View view = fragment.getView();
        if (view != null) {
            view.startAnimation(animationLoadAnimation);
        }
    }

    public final void Xa(ComplicationListFragment fragment) {
        int i = R$id.fl_complication_list;
        ((FrameLayout) findViewById(i)).setVisibility(0);
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R$anim.coui_push_up_enter_activitydialog, R$anim.coui_push_down_exit_activitydialog).replace(i, fragment).commitNow();
    }

    @Override // com.oplus.aiunit.vision.cp9
    public void Y() {
        AlertDialog alertDialog = this.uploadDialog;
        if (alertDialog != null) {
            af2.a.e(alertDialog);
            return;
        }
        af2 af2Var = af2.a;
        String string = getString(R$string.watch_face_video_saving);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.uploadDialog = af2Var.c(this, string);
    }

    @Override // com.heytap.health.watch.watchface.business.flexible.adapter.ComplicationSummaryAdapter.a
    public void Y6(int index, @NotNull ComplicationSummaryBean dataBean) {
        Intrinsics.checkNotNullParameter(dataBean, "dataBean");
        if (((BaseFlexiblePresenter) this.k).getMIsTransferring()) {
            iin.e(getString(R$string.watch_face_album_operate_no_allow));
            return;
        }
        ((BaseFlexiblePresenter) this.k).B0(index, dataBean);
        ComplicationListFragment.Companion aVar = ComplicationListFragment.INSTANCE;
        String deviceMac = ((BaseFlexiblePresenter) this.k).getDeviceMac();
        Intrinsics.checkNotNullExpressionValue(deviceMac, "getDeviceMac(...)");
        ComplicationListFragment complicationListFragmentA = aVar.a(deviceMac, dataBean);
        complicationListFragmentA.setListener(new g(this, complicationListFragmentA));
        Xa(complicationListFragmentA);
    }

    @Override // com.oplus.aiunit.vision.cp9
    public void c4(@NotNull final List<ComplicationSummaryBean> complicationSummaryBeans) {
        Intrinsics.checkNotNullParameter(complicationSummaryBeans, "complicationSummaryBeans");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.o81
            @Override // java.lang.Runnable
            public final void run() {
                BaseFlexibleActivity.Ya(this.i, complicationSummaryBeans);
            }
        });
    }

    public final void cb() {
        if (((BaseFlexiblePresenter) this.k).x0() || ((BaseFlexiblePresenter) this.k).getMIsTransferring()) {
            finish();
        } else {
            new COUIAlertDialogBuilder(this).setTitle(R$string.watch_face_flex_cancel_edit_title).setPositiveButton(R$string.watch_face_album_delete_cancle, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.u81
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    BaseFlexibleActivity.db(dialogInterface, i);
                }
            }).setNegativeButton(R$string.watch_face_flex_cancel_edit, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.v81
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    BaseFlexibleActivity.eb(this.i, dialogInterface, i);
                }
            }).create().show();
        }
    }

    @Override // com.oplus.aiunit.vision.cp9
    public void f9(@NotNull final String styleColor) {
        Intrinsics.checkNotNullParameter(styleColor, "styleColor");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.k81
            @Override // java.lang.Runnable
            public final void run() {
                BaseFlexibleActivity.bb(this.i, styleColor);
            }
        });
    }

    public final View fb(com.heytap.health.watch.watchface.business.flexible.bean.b itemBean) {
        String tag = itemBean.getTag();
        int iHashCode = tag.hashCode();
        if (iHashCode != -552801182) {
            if (iHashCode != 39311165) {
                if (iHashCode == 2029953235 && tag.equals("tag_album_complication")) {
                    View viewInflate = View.inflate(this, R$layout.watch_face_flexible_complication, null);
                    Intrinsics.checkNotNull(itemBean, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.flexible.bean.AlbumComplicationBean");
                    RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.rv_list);
                    recyclerView.setHasFixedSize(true);
                    recyclerView.setLayoutManager(new LinearLayoutManager(this));
                    ComplicationSummaryAdapter complicationSummaryAdapter = new ComplicationSummaryAdapter(this, this);
                    complicationSummaryAdapter.t(((a) itemBean).b());
                    this.mComplicationSummaryAdapter = complicationSummaryAdapter;
                    recyclerView.setAdapter(complicationSummaryAdapter);
                    return viewInflate;
                }
            } else if (tag.equals("tag_album_photo")) {
                View viewInflate2 = View.inflate(this, R$layout.watch_face_flexible_album_photo, null);
                Intrinsics.checkNotNull(itemBean, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.flexible.bean.AlbumPhotoBean");
                final AlbumPhotoBean albumPhotoBean = (AlbumPhotoBean) itemBean;
                RecyclerView recyclerView2 = (RecyclerView) viewInflate2.findViewById(R$id.rv_gallery);
                recyclerView2.setLayoutManager(new LinearLayoutManager(this, 0, false));
                AlbumPhotoAdapter albumPhotoAdapter = new AlbumPhotoAdapter(this, new c(this, albumPhotoBean));
                if (!albumPhotoBean.getPhotos().isEmpty()) {
                    albumPhotoAdapter.t(albumPhotoBean.getPhotos());
                }
                this.mPhotoAdapter = albumPhotoAdapter;
                recyclerView2.setAdapter(albumPhotoAdapter);
                ((TextView) viewInflate2.findViewById(R$id.tv_edit_photo)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.w81
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BaseFlexibleActivity.gb(this.i, albumPhotoBean, view);
                    }
                });
                ((TextView) viewInflate2.findViewById(R$id.tv_tip)).setText(getResources().getQuantityString(R$plurals.watch_face_album_num_tip, albumPhotoBean.getMaxCount(), Integer.valueOf(albumPhotoBean.getMaxCount())));
                return viewInflate2;
            }
        } else if (tag.equals("tag_album_time")) {
            View viewInflate3 = View.inflate(this, R$layout.watch_face_flexible_time, null);
            Group group = (Group) viewInflate3.findViewById(R$id.group_position);
            Group group2 = (Group) viewInflate3.findViewById(R$id.group_color);
            Intrinsics.checkNotNull(itemBean, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.flexible.bean.AlbumTimeBean");
            AlbumTimeBean albumTimeBean = (AlbumTimeBean) itemBean;
            RecyclerView recyclerView3 = (RecyclerView) viewInflate3.findViewById(R$id.rv_style);
            recyclerView3.setLayoutManager(new LinearLayoutManager(this, 0, false));
            final TimeStyleAdapter timeStyleAdapter = new TimeStyleAdapter(this, new e(this, group, group2));
            timeStyleAdapter.t(tz3.a.g(albumTimeBean.getPosition()));
            timeStyleAdapter.v(albumTimeBean.getTimeStyle());
            recyclerView3.setAdapter(timeStyleAdapter);
            View viewFindViewById = viewInflate3.findViewById(R$id.rb_top);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            final RadioButton radioButton = (RadioButton) viewFindViewById;
            View viewFindViewById2 = viewInflate3.findViewById(R$id.rb_bottom);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            final RadioButton radioButton2 = (RadioButton) viewFindViewById2;
            radioButton.setChecked(albumTimeBean.getPosition() == 0);
            radioButton2.setChecked(albumTimeBean.getPosition() == 1);
            ((TextView) viewInflate3.findViewById(R$id.tv_top)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.x81
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseFlexibleActivity.hb(radioButton, this, timeStyleAdapter, radioButton2, view);
                }
            });
            ((TextView) viewInflate3.findViewById(R$id.tv_bottom)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.y81
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseFlexibleActivity.ib(radioButton2, this, timeStyleAdapter, radioButton, view);
                }
            });
            int i = albumTimeBean.getTimeType() == 1 ? 8 : 0;
            group.setVisibility(i);
            RecyclerView recyclerView4 = (RecyclerView) viewInflate3.findViewById(R$id.rv_color);
            recyclerView4.setLayoutManager(new GridLayoutManagerNoScroll(this, 6));
            TimeColorAdapter timeColorAdapter = new TimeColorAdapter(this, new d(this), albumTimeBean.getColorList());
            timeColorAdapter.z(albumTimeBean.getTimeColor());
            this.mColorAdapter = timeColorAdapter;
            recyclerView4.setAdapter(timeColorAdapter);
            group2.setVisibility(i);
            return viewInflate3;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.cp9
    public void g6(final int stage, @NotNull final String str, final float progress, final boolean enable) {
        Intrinsics.checkNotNullParameter(str, "str");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.l81
            @Override // java.lang.Runnable
            public final void run() {
                BaseFlexibleActivity.Bb(this.i, enable, stage, str, progress);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Nullable
    public abstract View jb(@NotNull com.heytap.health.watch.watchface.business.flexible.bean.b itemBean);

    public final LinearLayout kb() {
        Object value = this.mContentLy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    @Nullable
    /* renamed from: lb, reason: from getter */
    public final AlbumPhotoAdapter getMPhotoAdapter() {
        return this.mPhotoAdapter;
    }

    public final ViewPager2 mb() {
        Object value = this.mPreviewVp.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewPager2) value;
    }

    public final ProgressView nb() {
        Object value = this.mProgressView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ProgressView) value;
    }

    @NotNull
    public final Map<String, View> ob() {
        return this.mViewMap;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        cb();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        TimeColorAdapter timeColorAdapter = this.mColorAdapter;
        if (timeColorAdapter != null) {
            timeColorAdapter.v();
        }
        a3a.g().b();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        cb();
        return true;
    }

    public final void pb() {
        final int iRoundToInt = MathKt.roundToInt(oth.e(this) * 0.4f);
        this.mPreviewAdapter = new PreviewAdapter(this);
        mb().setOffscreenPageLimit(1);
        mb().setAdapter(this.mPreviewAdapter);
        mb().setPageTransformer(new ViewPager2.PageTransformer() { // from class: com.oplus.aiunit.vision.n81
            @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
            public final void transformPage(View view, float f2) {
                BaseFlexibleActivity.qb(iRoundToInt, view, f2);
            }
        });
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    @NotNull
    public View wa() {
        View viewInflate = View.inflate(this, R$layout.watch_face_activity_flexiable, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // com.oplus.aiunit.vision.cp9
    public void y9(@NotNull final AlbumPhotoBean photoBean) {
        Intrinsics.checkNotNullParameter(photoBean, "photoBean");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.p81
            @Override // java.lang.Runnable
            public final void run() {
                BaseFlexibleActivity.Za(this.i, photoBean);
            }
        });
    }

    public void yb(@NotNull AlbumPhotoBean dataBean) {
        Intrinsics.checkNotNullParameter(dataBean, "dataBean");
        if (((BaseFlexiblePresenter) this.k).getMIsTransferring()) {
            iin.e(getString(R$string.watch_face_album_operate_no_allow));
            return;
        }
        int iD0 = ((BaseFlexiblePresenter) this.k).d0();
        if (iD0 != 0) {
            iin.e(getResources().getQuantityString(R$plurals.watch_face_album_select_max_photos, iD0, Integer.valueOf(iD0)));
        } else {
            nde.b(this, new f(dataBean, this));
        }
    }

    @Override // com.oplus.aiunit.vision.gp9
    public void z6(@Nullable Bundle savedInstanceState) {
        pb();
        rb();
    }

    public void zb(@NotNull AlbumPhotoBean dataBean) {
        Intrinsics.checkNotNullParameter(dataBean, "dataBean");
        if (((BaseFlexiblePresenter) this.k).getMIsTransferring()) {
            iin.e(getString(R$string.watch_face_album_operate_no_allow));
        } else {
            nde.b(this, new h(dataBean, this));
        }
    }
}
