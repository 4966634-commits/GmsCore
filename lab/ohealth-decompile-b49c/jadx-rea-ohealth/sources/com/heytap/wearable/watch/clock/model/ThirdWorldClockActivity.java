package com.heytap.wearable.watch.clock.model;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.GravityCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.floatingactionbutton.COUIFloatingButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$font;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.wearable.clock.ClockMsg;
import com.heytap.wearable.watch.R$drawable;
import com.heytap.wearable.watch.R$id;
import com.heytap.wearable.watch.R$layout;
import com.heytap.wearable.watch.R$menu;
import com.heytap.wearable.watch.R$string;
import com.heytap.wearable.watch.clock.ThirdWorldClockViewModel;
import com.heytap.wearable.watch.clock.model.ThirdWorldClockActivity;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.o75;
import com.oplus.aiunit.vision.pa3;
import com.oplus.aiunit.vision.r17;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.support.appcompat.R$color;
import com.support.dialog.R$style;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/ic/ThirdWorldClock")
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 s2\u00020\u0001:\u0002tuB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u001d\u0010\u0011\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010 \u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003J\u001d\u0010(\u001a\u00020\u00042\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b(\u0010!J\u0019\u0010+\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010)H\u0014¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00162\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00162\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0004H\u0016¢\u0006\u0004\b5\u0010\u0003R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010X\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u001c\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010^\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010d\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010TR\u0018\u0010f\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010TR\u0018\u0010h\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010TR\u0018\u0010j\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010LR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020l0k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010r\u001a\u00020\u0007*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bp\u0010q¨\u0006v"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/ThirdWorldClockActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "Ea", "Fa", "", "Ha", "()I", "bb", "ab", "db", "Oa", "", "", "selected", "Ua", "(Ljava/util/Set;)V", "Sa", "Pa", "Ja", "", "visible", "Ra", "(Z)V", "Ba", "Aa", "()Z", "", "Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;", "list", "Ya", "(Ljava/util/List;)V", "Ga", "Xa", "Ta", "cb", "Za", "cities", "Qa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "j", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "devicePageLayout", "Lcom/heytap/wearable/watch/clock/model/ThirdWorldClockActivity$WorldClockAdapter;", "k", "Lcom/heytap/wearable/watch/clock/model/ThirdWorldClockActivity$WorldClockAdapter;", "adapter", "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/wearable/watch/clock/ThirdWorldClockViewModel;", "viewModel", "Lcom/coui/appcompat/floatingactionbutton/COUIFloatingButton;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/coui/appcompat/floatingactionbutton/COUIFloatingButton;", "fabAddCity", "Landroid/widget/LinearLayout;", "n", "Landroid/widget/LinearLayout;", "bottomDeleteBar", "Landroid/widget/ImageView;", "o", "Landroid/widget/ImageView;", "ivDelete", "Landroid/widget/TextView;", TtmlNode.TAG_P, "Landroid/widget/TextView;", "tvDeleteLabel", "q", "Z", "isEditMode", "r", "Ljava/util/List;", "currentList", CmcdData.STREAMING_FORMAT_SS, "Landroid/view/MenuItem;", "editMenuItem", "Landroidx/recyclerview/widget/ItemTouchHelper;", "t", "Landroidx/recyclerview/widget/ItemTouchHelper;", "itemTouchHelper", "u", "tvCancel", "v", "tvSelectAll", "w", "tvEditTitle", "x", "editToolbarLayout", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "y", "Landroidx/activity/result/ActivityResultLauncher;", "addCityLauncher", "Ia", "(I)I", "dp", "z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "WorldClockAdapter", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nThirdWorldClockActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThirdWorldClockActivity.kt\ncom/heytap/wearable/watch/clock/model/ThirdWorldClockActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,851:1\n1573#2:852\n1604#2,4:853\n*S KotlinDebug\n*F\n+ 1 ThirdWorldClockActivity.kt\ncom/heytap/wearable/watch/clock/model/ThirdWorldClockActivity\n*L\n513#1:852\n513#1:853,4\n*E\n"})
/* loaded from: classes7.dex */
public final class ThirdWorldClockActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* renamed from: j, reason: from kotlin metadata */
    public DevicePageLayout devicePageLayout;

    /* renamed from: k, reason: from kotlin metadata */
    public WorldClockAdapter adapter;

    /* renamed from: l, reason: from kotlin metadata */
    public ThirdWorldClockViewModel viewModel;

    /* renamed from: m, reason: from kotlin metadata */
    public COUIFloatingButton fabAddCity;

    /* renamed from: n, reason: from kotlin metadata */
    public LinearLayout bottomDeleteBar;

    /* renamed from: o, reason: from kotlin metadata */
    public ImageView ivDelete;

    /* renamed from: p, reason: from kotlin metadata */
    public TextView tvDeleteLabel;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean isEditMode;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public MenuItem editMenuItem;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public ItemTouchHelper itemTouchHelper;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public TextView tvCancel;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public TextView tvSelectAll;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public TextView tvEditTitle;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public LinearLayout editToolbarLayout;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public List<WorldClockCityData> currentList = CollectionsKt.emptyList();

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> addCityLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.van
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            ThirdWorldClockActivity.za(this.a, (ActivityResult) obj);
        }
    });

    @Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0007\b\u0002\u0018\u0000 ^2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002_`B#\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u00072\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001dJ\u001d\u0010!\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0015¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0007¢\u0006\u0004\b#\u0010\u001dJ\u001f\u0010'\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0015H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0015H\u0016¢\u0006\u0004\b+\u0010,J-\u0010/\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00152\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u0003H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0015H\u0016¢\u0006\u0004\b1\u0010\u0017J\u001f\u00103\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u0004H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u0004H\u0002¢\u0006\u0004\b5\u00104J\u001f\u00106\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u0004H\u0002¢\u0006\u0004\b6\u00104J\u001f\u00107\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u0004H\u0002¢\u0006\u0004\b7\u00104J\u0017\u00109\u001a\u00020\u00192\u0006\u00108\u001a\u00020\u0004H\u0002¢\u0006\u0004\b9\u0010:J\u001d\u0010<\u001a\u00020\u00072\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fH\u0002¢\u0006\u0004\b<\u0010\u0012J/\u0010B\u001a\u00020\u00072\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020=2\u0006\u0010A\u001a\u00020@2\u0006\u00102\u001a\u00020\u0004H\u0002¢\u0006\u0004\bB\u0010CJ'\u0010D\u001a\u00020\u00072\u0006\u0010?\u001a\u00020=2\u0006\u0010A\u001a\u00020@2\u0006\u00102\u001a\u00020\u0004H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u0004H\u0002¢\u0006\u0004\bF\u0010:J\u001f\u0010I\u001a\u00020\u00192\u0006\u0010A\u001a\u00020@2\u0006\u0010H\u001a\u00020GH\u0002¢\u0006\u0004\bI\u0010JR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00190V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR \u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00190Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006a"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/ThirdWorldClockActivity$WorldClockAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/wearable/watch/clock/model/ThirdWorldClockActivity$WorldClockAdapter$WorldClockViewHolder;", "", "Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;", "data", "Lkotlin/Function0;", "", "onSelectionChanged", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "", "edit", "R", "(Z)V", "", "newData", "Q", "(Ljava/util/List;)V", "D", "()Ljava/util/List;", "", UserInfo.SEX_FEMALE, "()I", "", "", "G", "()Ljava/util/Set;", UserInfo.SEX_OTHER, "()V", "C", TypedValues.TransitionType.S_FROM, TypedValues.TransitionType.S_TO, "H", "(II)V", "M", "Landroid/view/ViewGroup;", "parent", "viewType", "L", "(Landroid/view/ViewGroup;I)Lcom/heytap/wearable/watch/clock/model/ThirdWorldClockActivity$WorldClockAdapter$WorldClockViewHolder;", "holder", "position", "J", "(Lcom/heytap/wearable/watch/clock/model/ThirdWorldClockActivity$WorldClockAdapter$WorldClockViewHolder;I)V", "", "payloads", "K", "(Lcom/heytap/wearable/watch/clock/model/ThirdWorldClockActivity$WorldClockAdapter$WorldClockViewHolder;ILjava/util/List;)V", "getItemCount", "info", "x", "(Lcom/heytap/wearable/watch/clock/model/ThirdWorldClockActivity$WorldClockAdapter$WorldClockViewHolder;Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;)V", "u", "y", "z", "city", "P", "(Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;)Ljava/lang/String;", "positions", "I", "Landroid/widget/TextView;", "tvTime", "tvSubtitle", "Landroid/content/Context;", "context", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Landroid/widget/TextView;Landroid/widget/TextView;Landroid/content/Context;Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;)V", "B", "(Landroid/widget/TextView;Landroid/content/Context;Lcom/heytap/wearable/watch/clock/model/WorldClockCityData;)V", "N", "Ljava/util/TimeZone;", "targetTz", ExifInterface.LONGITUDE_EAST, "(Landroid/content/Context;Ljava/util/TimeZone;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "j", "Lkotlin/jvm/functions/Function0;", "Ljava/text/SimpleDateFormat;", "k", "Ljava/text/SimpleDateFormat;", "timeFormat", CmcdData.STREAM_TYPE_LIVE, "Z", "editMode", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/Set;", "selectedKeys", "", "n", "Ljava/util/Map;", "cityTimezoneCache", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "WorldClockViewHolder", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nThirdWorldClockActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThirdWorldClockActivity.kt\ncom/heytap/wearable/watch/clock/model/ThirdWorldClockActivity$WorldClockAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,851:1\n774#2:852\n865#2,2:853\n1563#2:855\n1634#2,3:856\n1878#2,3:859\n1#3:862\n*S KotlinDebug\n*F\n+ 1 ThirdWorldClockActivity.kt\ncom/heytap/wearable/watch/clock/model/ThirdWorldClockActivity$WorldClockAdapter\n*L\n600#1:852\n600#1:853,2\n601#1:855\n601#1:856,3\n607#1:859,3\n*E\n"})
    public static final class WorldClockAdapter extends RecyclerView.Adapter<WorldClockViewHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public List<WorldClockCityData> data;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Function0<Unit> onSelectionChanged;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final SimpleDateFormat timeFormat;

        /* renamed from: l, reason: from kotlin metadata */
        public boolean editMode;

        /* renamed from: m, reason: from kotlin metadata */
        @NotNull
        public final Set<String> selectedKeys;

        /* renamed from: n, reason: from kotlin metadata */
        @NotNull
        public final Map<Integer, String> cityTimezoneCache;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/wearable/watch/clock/model/ThirdWorldClockActivity$WorldClockAdapter$WorldClockViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/widget/ImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/ImageView;", "H", "()Landroid/widget/ImageView;", "ivDrag", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "I", "()Landroid/widget/TextView;", "tvCityName", "k", "J", "tvCitySubtitle", CmcdData.STREAM_TYPE_LIVE, "K", "tvCityTime", "Lcom/coui/appcompat/checkbox/COUICheckBox;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/coui/appcompat/checkbox/COUICheckBox;", "G", "()Lcom/coui/appcompat/checkbox/COUICheckBox;", "cbSelect", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class WorldClockViewHolder extends RecyclerView.ViewHolder {

            /* renamed from: i, reason: from kotlin metadata */
            @NotNull
            public final ImageView ivDrag;

            /* renamed from: j, reason: from kotlin metadata */
            @NotNull
            public final TextView tvCityName;

            /* renamed from: k, reason: from kotlin metadata */
            @NotNull
            public final TextView tvCitySubtitle;

            /* renamed from: l, reason: from kotlin metadata */
            @NotNull
            public final TextView tvCityTime;

            /* renamed from: m, reason: from kotlin metadata */
            @NotNull
            public final COUICheckBox cbSelect;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WorldClockViewHolder(@NotNull View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                View viewFindViewById = itemView.findViewById(R$id.watch_interconnection_iv_drag);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.ivDrag = (ImageView) viewFindViewById;
                View viewFindViewById2 = itemView.findViewById(R$id.watch_interconnection_tv_city_name);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.tvCityName = (TextView) viewFindViewById2;
                View viewFindViewById3 = itemView.findViewById(R$id.watch_interconnection_tv_city_subtitle);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.tvCitySubtitle = (TextView) viewFindViewById3;
                View viewFindViewById4 = itemView.findViewById(R$id.watch_interconnection_tv_city_time);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                this.tvCityTime = (TextView) viewFindViewById4;
                View viewFindViewById5 = itemView.findViewById(R$id.watch_interconnection_cb_select);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                this.cbSelect = (COUICheckBox) viewFindViewById5;
            }

            @NotNull
            /* renamed from: G, reason: from getter */
            public final COUICheckBox getCbSelect() {
                return this.cbSelect;
            }

            @NotNull
            /* renamed from: H, reason: from getter */
            public final ImageView getIvDrag() {
                return this.ivDrag;
            }

            @NotNull
            /* renamed from: I, reason: from getter */
            public final TextView getTvCityName() {
                return this.tvCityName;
            }

            @NotNull
            /* renamed from: J, reason: from getter */
            public final TextView getTvCitySubtitle() {
                return this.tvCitySubtitle;
            }

            @NotNull
            /* renamed from: K, reason: from getter */
            public final TextView getTvCityTime() {
                return this.tvCityTime;
            }
        }

        public WorldClockAdapter(@NotNull List<WorldClockCityData> data, @NotNull Function0<Unit> onSelectionChanged) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(onSelectionChanged, "onSelectionChanged");
            this.data = data;
            this.onSelectionChanged = onSelectionChanged;
            this.timeFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
            this.selectedKeys = new LinkedHashSet();
            this.cityTimezoneCache = new LinkedHashMap();
        }

        public static final Unit v(WorldClockAdapter worldClockAdapter, WorldClockCityData worldClockCityData, WorldClockViewHolder worldClockViewHolder, View view) {
            String strP = worldClockAdapter.P(worldClockCityData);
            if (worldClockAdapter.selectedKeys.contains(strP)) {
                worldClockAdapter.selectedKeys.remove(strP);
            } else {
                worldClockAdapter.selectedKeys.add(strP);
            }
            int bindingAdapterPosition = worldClockViewHolder.getBindingAdapterPosition();
            if (bindingAdapterPosition != -1) {
                worldClockAdapter.notifyItemChanged(bindingAdapterPosition, "payload_selection");
            }
            worldClockAdapter.onSelectionChanged.invoke();
            return Unit.INSTANCE;
        }

        public static final void w(Function1 function1, View view) {
            function1.invoke(view);
        }

        public final void A(TextView tvTime, TextView tvSubtitle, Context context, WorldClockCityData info) {
            String strN = N(info);
            if (strN.length() <= 0) {
                tvTime.setText("");
                tvSubtitle.setText("");
                return;
            }
            try {
                TimeZone timeZone = TimeZone.getTimeZone(strN);
                this.timeFormat.setTimeZone(timeZone);
                tvTime.setText(this.timeFormat.format(new Date()));
                Intrinsics.checkNotNull(timeZone);
                tvSubtitle.setText(E(context, timeZone));
            } catch (Exception unused) {
                tvTime.setText("");
                tvSubtitle.setText("");
            }
        }

        public final void B(TextView tvSubtitle, Context context, WorldClockCityData info) {
            String strN = N(info);
            if (strN.length() <= 0) {
                tvSubtitle.setText("");
                return;
            }
            try {
                TimeZone timeZone = TimeZone.getTimeZone(strN);
                Intrinsics.checkNotNull(timeZone);
                tvSubtitle.setText(E(context, timeZone));
            } catch (Exception unused) {
                tvSubtitle.setText("");
            }
        }

        public final void C() {
            if (this.selectedKeys.isEmpty()) {
                return;
            }
            List<Integer> list = CollectionsKt.toList(CollectionsKt.getIndices(this.data));
            this.selectedKeys.clear();
            I(list);
        }

        @NotNull
        public final List<WorldClockCityData> D() {
            return CollectionsKt.toList(this.data);
        }

        public final String E(Context context, TimeZone targetTz) {
            TimeZone timeZone = TimeZone.getDefault();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Calendar calendar = Calendar.getInstance(timeZone);
            calendar.setTimeInMillis(jCurrentTimeMillis);
            Calendar calendar2 = Calendar.getInstance(targetTz);
            calendar2.setTimeInMillis(jCurrentTimeMillis);
            int i = ((calendar2.get(15) + calendar2.get(16)) / 60000) - ((calendar.get(15) + calendar.get(16)) / 60000);
            int i2 = calendar.get(1);
            int i3 = calendar2.get(1);
            int i4 = calendar.get(6);
            int i5 = calendar2.get(6);
            String string = (i3 == i2 && i5 == i4) ? context.getString(R$string.watch_interconnection_today) : (i3 > i2 || (i3 == i2 && i5 > i4)) ? context.getString(R$string.watch_interconnection_tomorrow) : context.getString(R$string.watch_interconnection_yesterday);
            Intrinsics.checkNotNull(string);
            if (i == 0) {
                return string;
            }
            String string2 = context.getString(R$string.watch_interconnection_n_hours_decimal, new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US)).format(Math.abs(i) / 60.0d));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (i > 0) {
                String string3 = context.getString(R$string.watch_interconnection_time_ahead, string, string2);
                Intrinsics.checkNotNull(string3);
                return string3;
            }
            String string4 = context.getString(R$string.watch_interconnection_time_behind, string, string2);
            Intrinsics.checkNotNull(string4);
            return string4;
        }

        public final int F() {
            return this.selectedKeys.size();
        }

        @NotNull
        public final Set<String> G() {
            List<WorldClockCityData> list = this.data;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (this.selectedKeys.contains(P((WorldClockCityData) obj))) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((WorldClockCityData) it.next()).getTimezoneId());
            }
            return CollectionsKt.toSet(arrayList2);
        }

        public final void H(int from, int to) {
            if (from < 0 || to < 0 || from >= this.data.size() || to >= this.data.size()) {
                return;
            }
            Collections.swap(this.data, from, to);
            notifyItemMoved(from, to);
        }

        public final void I(List<Integer> positions) {
            if (positions.isEmpty()) {
                return;
            }
            List listSorted = CollectionsKt.sorted(positions);
            int iIntValue = ((Number) CollectionsKt.first(listSorted)).intValue();
            int size = listSorted.size();
            int i = iIntValue;
            int i2 = 1;
            while (i2 < size) {
                int iIntValue2 = ((Number) listSorted.get(i2)).intValue();
                if (iIntValue2 != i + 1) {
                    notifyItemRangeChanged(iIntValue, (i - iIntValue) + 1, "payload_selection");
                    iIntValue = iIntValue2;
                }
                i2++;
                i = iIntValue2;
            }
            notifyItemRangeChanged(iIntValue, (i - iIntValue) + 1, "payload_selection");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull WorldClockViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            x(holder, this.data.get(position));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: K, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull WorldClockViewHolder holder, int position, @NotNull List<Object> payloads) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(payloads, "payloads");
            if (payloads.isEmpty()) {
                x(holder, this.data.get(position));
                return;
            }
            WorldClockCityData worldClockCityData = this.data.get(position);
            if (payloads.contains("payload_edit_mode")) {
                u(holder, worldClockCityData);
                y(holder, worldClockCityData);
            } else if (payloads.contains("payload_selection")) {
                y(holder, worldClockCityData);
            } else if (payloads.contains("payload_time")) {
                z(holder, worldClockCityData);
            } else {
                x(holder, worldClockCityData);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public WorldClockViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_interconnection_item_world_clock_main, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new WorldClockViewHolder(viewInflate);
        }

        public final void M() {
            if (getJ() > 0) {
                notifyItemRangeChanged(0, getJ(), "payload_time");
            }
        }

        public final String N(WorldClockCityData info) {
            String timezoneId;
            String string = StringsKt.trim((CharSequence) info.getTimezoneId()).toString();
            if (string.length() == 0 || StringsKt.contains$default((CharSequence) string, (CharSequence) "/", false, 2, (Object) null) || info.getCityId() <= 0) {
                return string;
            }
            String str = this.cityTimezoneCache.get(Integer.valueOf(info.getCityId()));
            if (str != null) {
                return str;
            }
            TimeZoneCityItem timeZoneCityItemM = TimeZoneCityProvider.m(TimeZoneCityProvider.a, info.getCityId(), null, 2, null);
            String string2 = (timeZoneCityItemM == null || (timezoneId = timeZoneCityItemM.getTimezoneId()) == null) ? null : StringsKt.trim((CharSequence) timezoneId).toString();
            if (string2 == null) {
                string2 = "";
            }
            if (StringsKt.contains$default((CharSequence) string2, (CharSequence) "/", false, 2, (Object) null)) {
                string = string2;
            }
            this.cityTimezoneCache.put(Integer.valueOf(info.getCityId()), string);
            return string;
        }

        public final void O() {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (Object obj : this.data) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (this.selectedKeys.add(P((WorldClockCityData) obj))) {
                    arrayList.add(Integer.valueOf(i));
                }
                i = i2;
            }
            I(arrayList);
        }

        public final String P(WorldClockCityData city) {
            if (city.getCityId() > 0) {
                return "id:" + city.getCityId();
            }
            return "tz:" + city.getTimezoneId();
        }

        public final void Q(@Nullable List<WorldClockCityData> newData) {
            final List list = CollectionsKt.toList(this.data);
            if (newData == null) {
                newData = CollectionsKt.emptyList();
            }
            final List<WorldClockCityData> mutableList = CollectionsKt.toMutableList((Collection) newData);
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: com.heytap.wearable.watch.clock.model.ThirdWorldClockActivity$WorldClockAdapter$setData$diff$1
                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
                    return Intrinsics.areEqual(list.get(oldItemPosition), mutableList.get(newItemPosition));
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
                    WorldClockCityData worldClockCityData = list.get(oldItemPosition);
                    WorldClockCityData worldClockCityData2 = mutableList.get(newItemPosition);
                    return (worldClockCityData.getCityId() <= 0 || worldClockCityData2.getCityId() <= 0) ? Intrinsics.areEqual(worldClockCityData.getTimezoneId(), worldClockCityData2.getTimezoneId()) : worldClockCityData.getCityId() == worldClockCityData2.getCityId();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public int getNewListSize() {
                    return mutableList.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public int getOldListSize() {
                    return list.size();
                }
            });
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            this.data = mutableList;
            this.selectedKeys.clear();
            this.cityTimezoneCache.clear();
            diffResultCalculateDiff.dispatchUpdatesTo(this);
        }

        public final void R(boolean edit) {
            if (this.editMode == edit) {
                return;
            }
            this.editMode = edit;
            if (!edit) {
                this.selectedKeys.clear();
            }
            if (getJ() > 0) {
                notifyItemRangeChanged(0, getJ(), "payload_edit_mode");
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return this.data.size();
        }

        public final void u(final WorldClockViewHolder holder, final WorldClockCityData info) {
            holder.getIvDrag().setVisibility(this.editMode ? 0 : 8);
            holder.getCbSelect().setVisibility(this.editMode ? 0 : 8);
            holder.getTvCityTime().setVisibility(this.editMode ? 8 : 0);
            View view = holder.itemView;
            final Function1 function1 = this.editMode ? new Function1() { // from class: com.oplus.aiunit.vision.cbn
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ThirdWorldClockActivity.WorldClockAdapter.v(this.i, info, holder, (View) obj);
                }
            } : null;
            view.setOnClickListener(function1 != null ? new View.OnClickListener() { // from class: com.oplus.aiunit.vision.dbn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ThirdWorldClockActivity.WorldClockAdapter.w(function1, view2);
                }
            } : null);
        }

        public final void x(WorldClockViewHolder holder, WorldClockCityData info) {
            holder.getTvCityName().setText(info.getCityName());
            u(holder, info);
            if (this.editMode) {
                TextView tvCitySubtitle = holder.getTvCitySubtitle();
                Context context = holder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                B(tvCitySubtitle, context, info);
            } else {
                TextView tvCityTime = holder.getTvCityTime();
                TextView tvCitySubtitle2 = holder.getTvCitySubtitle();
                Context context2 = holder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                A(tvCityTime, tvCitySubtitle2, context2, info);
            }
            y(holder, info);
        }

        public final void y(WorldClockViewHolder holder, WorldClockCityData info) {
            holder.getCbSelect().setChecked(this.selectedKeys.contains(P(info)));
        }

        public final void z(WorldClockViewHolder holder, WorldClockCityData info) {
            if (this.editMode) {
                TextView tvCitySubtitle = holder.getTvCitySubtitle();
                Context context = holder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                B(tvCitySubtitle, context, info);
                return;
            }
            TextView tvCityTime = holder.getTvCityTime();
            TextView tvCitySubtitle2 = holder.getTvCitySubtitle();
            Context context2 = holder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            A(tvCityTime, tvCitySubtitle2, context2, info);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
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

    public static final void Ca(ThirdWorldClockActivity thirdWorldClockActivity, View view) {
        thirdWorldClockActivity.Pa();
    }

    public static final void Da(ThirdWorldClockActivity thirdWorldClockActivity, View view) {
        thirdWorldClockActivity.Fa();
    }

    private final void Ea() throws Resources.NotFoundException {
        this.isEditMode = true;
        WorldClockAdapter worldClockAdapter = this.adapter;
        RecyclerView recyclerView = null;
        if (worldClockAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            worldClockAdapter = null;
        }
        worldClockAdapter.R(true);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(false);
        }
        this.mToolbar.setNavigationIcon((Drawable) null);
        this.mToolbar.setTitle("");
        Ba();
        LinearLayout linearLayout = this.editToolbarLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        MenuItem menuItem = this.editMenuItem;
        if (menuItem != null) {
            menuItem.setVisible(false);
        }
        COUIFloatingButton cOUIFloatingButton = this.fabAddCity;
        if (cOUIFloatingButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fabAddCity");
            cOUIFloatingButton = null;
        }
        cOUIFloatingButton.setVisibility(8);
        LinearLayout linearLayout2 = this.bottomDeleteBar;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDeleteBar");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(0);
        ab();
        bb();
        ItemTouchHelper itemTouchHelper = this.itemTouchHelper;
        if (itemTouchHelper != null) {
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                recyclerView = recyclerView2;
            }
            itemTouchHelper.attachToRecyclerView(recyclerView);
        }
    }

    private final void Fa() {
        this.isEditMode = false;
        WorldClockAdapter worldClockAdapter = this.adapter;
        WorldClockAdapter worldClockAdapter2 = null;
        ThirdWorldClockViewModel thirdWorldClockViewModel = null;
        if (worldClockAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            worldClockAdapter = null;
        }
        worldClockAdapter.R(false);
        LinearLayout linearLayout = this.editToolbarLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        invalidateOptionsMenu();
        this.mToolbar.setTitle(getString(R$string.watch_interconnection_world_clock_title));
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        initToolbar(this.mToolbar, true);
        COUIFloatingButton cOUIFloatingButton = this.fabAddCity;
        if (cOUIFloatingButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fabAddCity");
            cOUIFloatingButton = null;
        }
        cOUIFloatingButton.setVisibility(0);
        LinearLayout linearLayout2 = this.bottomDeleteBar;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDeleteBar");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(8);
        ItemTouchHelper itemTouchHelper = this.itemTouchHelper;
        if (itemTouchHelper != null) {
            itemTouchHelper.attachToRecyclerView(null);
        }
        WorldClockAdapter worldClockAdapter3 = this.adapter;
        if (worldClockAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            worldClockAdapter3 = null;
        }
        List<WorldClockCityData> listD = worldClockAdapter3.D();
        if (Intrinsics.areEqual(listD, this.currentList)) {
            return;
        }
        if (!Aa()) {
            WorldClockAdapter worldClockAdapter4 = this.adapter;
            if (worldClockAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                worldClockAdapter2 = worldClockAdapter4;
            }
            worldClockAdapter2.Q(this.currentList);
            return;
        }
        Za();
        ThirdWorldClockViewModel thirdWorldClockViewModel2 = this.viewModel;
        if (thirdWorldClockViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            thirdWorldClockViewModel = thirdWorldClockViewModel2;
        }
        thirdWorldClockViewModel.L(listD);
    }

    public static final Unit Ka(ThirdWorldClockActivity thirdWorldClockActivity, ThirdWorldClockViewModel.c cVar) {
        WorldClockAdapter worldClockAdapter = null;
        DevicePageLayout devicePageLayout = null;
        if (cVar instanceof ThirdWorldClockViewModel.c.f) {
            DevicePageLayout devicePageLayout2 = thirdWorldClockActivity.devicePageLayout;
            if (devicePageLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            } else {
                devicePageLayout = devicePageLayout2;
            }
            devicePageLayout.setCurrentPageType(DevicePageType.LOADING);
            thirdWorldClockActivity.Ra(false);
        } else if (cVar instanceof ThirdWorldClockViewModel.c.e) {
            if (thirdWorldClockActivity.isEditMode) {
                thirdWorldClockActivity.Ga();
            }
            thirdWorldClockActivity.Xa();
            thirdWorldClockActivity.Ra(false);
        } else if (cVar instanceof ThirdWorldClockViewModel.c.Content) {
            thirdWorldClockActivity.Ya(((ThirdWorldClockViewModel.c.Content) cVar).a());
            thirdWorldClockActivity.Ra(true);
            if (thirdWorldClockActivity.isEditMode) {
                thirdWorldClockActivity.bb();
            }
        } else if (cVar instanceof ThirdWorldClockViewModel.c.h) {
            if (!thirdWorldClockActivity.currentList.isEmpty()) {
                WorldClockAdapter worldClockAdapter2 = thirdWorldClockActivity.adapter;
                if (worldClockAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    worldClockAdapter = worldClockAdapter2;
                }
                worldClockAdapter.M();
            }
        } else if (cVar instanceof ThirdWorldClockViewModel.c.SendToWatch) {
            ThirdWorldClockViewModel.c.SendToWatch gVar = (ThirdWorldClockViewModel.c.SendToWatch) cVar;
            if (gVar.a().isEmpty()) {
                thirdWorldClockActivity.Xa();
                thirdWorldClockActivity.Ra(false);
            } else {
                thirdWorldClockActivity.Ya(gVar.a());
                thirdWorldClockActivity.Ra(true);
            }
            thirdWorldClockActivity.Qa(gVar.a());
        } else if (cVar instanceof ThirdWorldClockViewModel.c.d) {
            if (thirdWorldClockActivity.currentList.isEmpty()) {
                thirdWorldClockActivity.Xa();
            } else {
                thirdWorldClockActivity.Ya(thirdWorldClockActivity.currentList);
            }
            thirdWorldClockActivity.Ra(!thirdWorldClockActivity.currentList.isEmpty());
        } else if (cVar instanceof ThirdWorldClockViewModel.c.i) {
            if (thirdWorldClockActivity.isEditMode) {
                thirdWorldClockActivity.Ga();
            }
            thirdWorldClockActivity.Ta();
            thirdWorldClockActivity.Ra(false);
        } else if (cVar instanceof ThirdWorldClockViewModel.c.a) {
            iin.e(thirdWorldClockActivity.getString(R$string.watch_interconnection_world_clock_city_added));
        } else {
            if (!(cVar instanceof ThirdWorldClockViewModel.c.b)) {
                throw new NoWhenBranchMatchedException();
            }
            iin.e(thirdWorldClockActivity.getString(R$string.watch_interconnection_world_clock_add_limit_reached));
        }
        return Unit.INSTANCE;
    }

    public static final Unit La(ThirdWorldClockActivity thirdWorldClockActivity) {
        thirdWorldClockActivity.bb();
        return Unit.INSTANCE;
    }

    public static final void Ma(ThirdWorldClockActivity thirdWorldClockActivity) {
        if (thirdWorldClockActivity.currentList.size() >= 30) {
            iin.e(thirdWorldClockActivity.getString(R$string.watch_interconnection_world_clock_add_limit_reached));
        } else if (thirdWorldClockActivity.Aa()) {
            thirdWorldClockActivity.addCityLauncher.launch(new Intent(thirdWorldClockActivity, (Class<?>) ThirdWorldAddCityActivity.class));
        }
    }

    public static final void Na(ThirdWorldClockActivity thirdWorldClockActivity, View view) {
        thirdWorldClockActivity.Oa();
    }

    private final void Oa() {
        if (Aa()) {
            WorldClockAdapter worldClockAdapter = this.adapter;
            if (worldClockAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                worldClockAdapter = null;
            }
            Set<String> setG = worldClockAdapter.G();
            if (setG.isEmpty()) {
                return;
            }
            Ua(setG);
        }
    }

    public static final void Va(ThirdWorldClockActivity thirdWorldClockActivity, Set set, DialogInterface dialogInterface, int i) {
        thirdWorldClockActivity.Za();
        ThirdWorldClockViewModel thirdWorldClockViewModel = thirdWorldClockActivity.viewModel;
        if (thirdWorldClockViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            thirdWorldClockViewModel = null;
        }
        thirdWorldClockViewModel.I(set);
        thirdWorldClockActivity.Fa();
    }

    public static final void Wa(DialogInterface dialogInterface, int i) {
    }

    public static final void za(ThirdWorldClockActivity thirdWorldClockActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getResultCode() == -1 && thirdWorldClockActivity.Aa()) {
            Intent data = result.getData();
            ThirdWorldClockViewModel thirdWorldClockViewModel = null;
            Serializable serializableExtra = data != null ? data.getSerializableExtra("extra_city") : null;
            WorldClockCityData worldClockCityData = serializableExtra instanceof WorldClockCityData ? (WorldClockCityData) serializableExtra : null;
            if (worldClockCityData != null) {
                thirdWorldClockActivity.Za();
                ThirdWorldClockViewModel thirdWorldClockViewModel2 = thirdWorldClockActivity.viewModel;
                if (thirdWorldClockViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    thirdWorldClockViewModel = thirdWorldClockViewModel2;
                }
                thirdWorldClockViewModel.z(worldClockCityData);
            }
        }
    }

    public final boolean Aa() {
        boolean zIsCurrentConnected = lo4.managerApi.isCurrentConnected();
        if (!zIsCurrentConnected) {
            iin.e(getString(R$string.watch_interconnection_device_disconnected_retry));
        }
        return zIsCurrentConnected;
    }

    public final void Ba() throws Resources.NotFoundException {
        if (this.editToolbarLayout != null) {
            return;
        }
        int iHa = Ha();
        TextView textView = new TextView(this);
        textView.setText(getString(R$string.watch_interconnection_world_clock_cancel));
        textView.setTextSize(2, 16.0f);
        textView.setTextColor(iHa);
        textView.setGravity(GravityCompat.START);
        textView.setPadding(Ia(12), Ia(4), 0, Ia(4));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tan
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThirdWorldClockActivity.Da(this.i, view);
            }
        });
        this.tvCancel = textView;
        TextView textView2 = new TextView(this);
        textView2.setText(getString(R$string.watch_interconnection_world_clock_select_items));
        textView2.setTextSize(2, 18.0f);
        textView2.setTextColor(getColor(R.color.black));
        Typeface font = ResourcesCompat.getFont(this, R$font.opposans_en_os_medium);
        if (font == null) {
            font = textView2.getTypeface();
        }
        textView2.setTypeface(font);
        textView2.setGravity(17);
        textView2.setMaxLines(1);
        this.tvEditTitle = textView2;
        TextView textView3 = new TextView(this);
        textView3.setText(getString(R$string.watch_interconnection_world_clock_select_all));
        textView3.setTextSize(2, 16.0f);
        textView3.setTextColor(iHa);
        textView3.setGravity(GravityCompat.END);
        textView3.setPadding(0, Ia(4), Ia(12), Ia(4));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.uan
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThirdWorldClockActivity.Ca(this.i, view);
            }
        });
        this.tvSelectAll = textView3;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView(this.tvCancel, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(this.tvEditTitle, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(this.tvSelectAll, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.setVisibility(8);
        this.editToolbarLayout = linearLayout;
        this.mToolbar.addView(linearLayout, new Toolbar.LayoutParams(-1, -1));
    }

    public final void Ga() {
        this.isEditMode = false;
        WorldClockAdapter worldClockAdapter = this.adapter;
        if (worldClockAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            worldClockAdapter = null;
        }
        worldClockAdapter.R(false);
        LinearLayout linearLayout = this.editToolbarLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        invalidateOptionsMenu();
        this.mToolbar.setTitle(getString(R$string.watch_interconnection_world_clock_title));
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        initToolbar(this.mToolbar, true);
        COUIFloatingButton cOUIFloatingButton = this.fabAddCity;
        if (cOUIFloatingButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fabAddCity");
            cOUIFloatingButton = null;
        }
        cOUIFloatingButton.setVisibility(0);
        LinearLayout linearLayout2 = this.bottomDeleteBar;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDeleteBar");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(8);
        ItemTouchHelper itemTouchHelper = this.itemTouchHelper;
        if (itemTouchHelper != null) {
            itemTouchHelper.attachToRecyclerView(null);
        }
    }

    public final int Ha() {
        return getColor(R$color.coui_color_primary_blue);
    }

    public final int Ia(int i) {
        return (int) (i * getResources().getDisplayMetrics().density);
    }

    public final void Ja() {
        ThirdWorldClockViewModel thirdWorldClockViewModel = this.viewModel;
        if (thirdWorldClockViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            thirdWorldClockViewModel = null;
        }
        thirdWorldClockViewModel.C().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.zan
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThirdWorldClockActivity.Ka(this.i, (ThirdWorldClockViewModel.c) obj);
            }
        }));
    }

    public final void Pa() {
        WorldClockAdapter worldClockAdapter = this.adapter;
        WorldClockAdapter worldClockAdapter2 = null;
        if (worldClockAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            worldClockAdapter = null;
        }
        int iF = worldClockAdapter.F();
        WorldClockAdapter worldClockAdapter3 = this.adapter;
        if (worldClockAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            worldClockAdapter3 = null;
        }
        if (iF == worldClockAdapter3.getJ()) {
            WorldClockAdapter worldClockAdapter4 = this.adapter;
            if (worldClockAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                worldClockAdapter2 = worldClockAdapter4;
            }
            worldClockAdapter2.C();
        } else {
            WorldClockAdapter worldClockAdapter5 = this.adapter;
            if (worldClockAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                worldClockAdapter2 = worldClockAdapter5;
            }
            worldClockAdapter2.O();
        }
        bb();
    }

    public final void Qa(List<WorldClockCityData> cities) {
        try {
            List<WorldClockCityData> list = cities;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                WorldClockCityData worldClockCityData = (WorldClockCityData) obj;
                arrayList.add(ClockMsg.ClockCityListResponse.ClockCityInfo.newBuilder().setClockCityId(worldClockCityData.getCityId()).setClockName(worldClockCityData.getCityName()).setClockTimezone(worldClockCityData.getTimezoneId()).setClockSortPos(i).setClockOffset(TimeZone.getTimeZone(worldClockCityData.getTimezoneId()).getOffset(System.currentTimeMillis()) / 1000).build());
                i = i2;
            }
            ClockMsg.ClockCityListResponse clockCityListResponseBuild = ClockMsg.ClockCityListResponse.newBuilder().addAllClockCityList(arrayList).build();
            o75.a("ThirdWorldClock", "sendDataToWatch: " + clockCityListResponseBuild);
            lo4.deviceMultiple.messageApi.j(lo4.managerApi.m(), new MessageEvent(10, 11, clockCityListResponseBuild.toByteArray()));
        } catch (Exception e) {
            o75.b("ThirdWorldClock", "sendDataToWatch error: " + e.getMessage());
        }
    }

    public final void Ra(boolean visible) {
        MenuItem menuItem = this.editMenuItem;
        if (menuItem != null) {
            menuItem.setVisible(visible && !this.isEditMode);
        }
    }

    public final void Sa() {
        this.itemTouchHelper = new ItemTouchHelper(new ItemTouchHelper.SimpleCallback() { // from class: com.heytap.wearable.watch.clock.model.ThirdWorldClockActivity$setupItemTouchHelper$callback$1
            {
                super(3, 0);
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean isLongPressDragEnabled() {
                return this.a.isEditMode;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                Intrinsics.checkNotNullParameter(target, "target");
                int adapterPosition = viewHolder.getAdapterPosition();
                int adapterPosition2 = target.getAdapterPosition();
                ThirdWorldClockActivity.WorldClockAdapter worldClockAdapter = this.a.adapter;
                if (worldClockAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    worldClockAdapter = null;
                }
                worldClockAdapter.H(adapterPosition, adapterPosition2);
                return true;
            }

            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            }
        });
    }

    public final void Ta() {
        this.currentList = CollectionsKt.emptyList();
        cb();
        DevicePageLayout devicePageLayout = this.devicePageLayout;
        DevicePageLayout devicePageLayout2 = null;
        if (devicePageLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            devicePageLayout = null;
        }
        devicePageLayout.setCustomExceptionBean(new r17(R$drawable.watch_interconnection_ic_world_clock, R$string.watch_interconnection_alarm_watch_app_uninstall, R$string.watch_interconnection_alarm_watch_app_uninstall_desc, false));
        DevicePageLayout devicePageLayout3 = this.devicePageLayout;
        if (devicePageLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
        } else {
            devicePageLayout2 = devicePageLayout3;
        }
        devicePageLayout2.setCurrentPageType(DevicePageType.CUSTOM);
    }

    public final void Ua(final Set<String> selected) {
        new HealthAlertDialogBuilder(this, R$style.COUIAlertDialog_Bottom).setTitle(R$string.watch_interconnection_world_clock_delete_confirm_title).setCancelable(true).setNegativeButton(R$string.watch_interconnection_world_clock_delete, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.abn
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ThirdWorldClockActivity.Va(this.i, selected, dialogInterface, i);
            }
        }).setPositiveButton(R$string.watch_interconnection_world_clock_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.bbn
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ThirdWorldClockActivity.Wa(dialogInterface, i);
            }
        }).show();
    }

    public final void Xa() {
        this.currentList = CollectionsKt.emptyList();
        cb();
        DevicePageLayout devicePageLayout = this.devicePageLayout;
        DevicePageLayout devicePageLayout2 = null;
        if (devicePageLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            devicePageLayout = null;
        }
        devicePageLayout.setCustomExceptionBean(new r17(R$drawable.watch_interconnection_ic_world_clock, R$string.watch_interconnection_world_clock_empty, R$string.watch_interconnection_empty_place_holder, false));
        DevicePageLayout devicePageLayout3 = this.devicePageLayout;
        if (devicePageLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
        } else {
            devicePageLayout2 = devicePageLayout3;
        }
        devicePageLayout2.setCurrentPageType(DevicePageType.CUSTOM);
    }

    public final void Ya(List<WorldClockCityData> list) {
        this.currentList = list;
        WorldClockAdapter worldClockAdapter = this.adapter;
        DevicePageLayout devicePageLayout = null;
        if (worldClockAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            worldClockAdapter = null;
        }
        worldClockAdapter.Q(list);
        if (this.isEditMode) {
            WorldClockAdapter worldClockAdapter2 = this.adapter;
            if (worldClockAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                worldClockAdapter2 = null;
            }
            worldClockAdapter2.R(true);
        }
        cb();
        DevicePageLayout devicePageLayout2 = this.devicePageLayout;
        if (devicePageLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
        } else {
            devicePageLayout = devicePageLayout2;
        }
        devicePageLayout.setCurrentPageType(DevicePageType.NORMAL);
    }

    public final void Za() {
        pa3.b(this, System.currentTimeMillis());
    }

    public final void ab() {
        WorldClockAdapter worldClockAdapter = this.adapter;
        TextView textView = null;
        if (worldClockAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            worldClockAdapter = null;
        }
        boolean z = worldClockAdapter.F() > 0;
        LinearLayout linearLayout = this.bottomDeleteBar;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDeleteBar");
            linearLayout = null;
        }
        linearLayout.setEnabled(z);
        ImageView imageView = this.ivDelete;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDelete");
            imageView = null;
        }
        imageView.setAlpha(z ? 1.0f : 0.4f);
        TextView textView2 = this.tvDeleteLabel;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDeleteLabel");
        } else {
            textView = textView2;
        }
        textView.setAlpha(z ? 1.0f : 0.4f);
    }

    public final void bb() {
        if (this.isEditMode) {
            WorldClockAdapter worldClockAdapter = this.adapter;
            if (worldClockAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                worldClockAdapter = null;
            }
            int iF = worldClockAdapter.F();
            TextView textView = this.tvEditTitle;
            if (textView != null) {
                textView.setText(iF == 0 ? getString(R$string.watch_interconnection_world_clock_select_items) : getString(R$string.watch_interconnection_world_clock_selected_count, Integer.valueOf(iF)));
            }
            ab();
            db();
        }
    }

    public final void cb() {
        int color = this.currentList.size() >= 30 ? getColor(com.heytap.health.base.R$color.lib_base_progress_disable_txtcolor) : getColor(com.heytap.wearable.watch.R$color.watch_interconnection_accent_blue);
        COUIFloatingButton cOUIFloatingButton = this.fabAddCity;
        if (cOUIFloatingButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fabAddCity");
            cOUIFloatingButton = null;
        }
        cOUIFloatingButton.getMainFloatingButton().setBackgroundTintList(ColorStateList.valueOf(color));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void db() {
        boolean z;
        WorldClockAdapter worldClockAdapter = this.adapter;
        WorldClockAdapter worldClockAdapter2 = null;
        if (worldClockAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            worldClockAdapter = null;
        }
        int iF = worldClockAdapter.F();
        WorldClockAdapter worldClockAdapter3 = this.adapter;
        if (worldClockAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            worldClockAdapter3 = null;
        }
        if (iF != worldClockAdapter3.getJ()) {
            z = false;
        } else {
            WorldClockAdapter worldClockAdapter4 = this.adapter;
            if (worldClockAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                worldClockAdapter2 = worldClockAdapter4;
            }
            if (worldClockAdapter2.getJ() > 0) {
                z = true;
            }
        }
        TextView textView = this.tvSelectAll;
        if (textView != null) {
            textView.setText(z ? getString(R$string.watch_interconnection_world_clock_deselect_all) : getString(R$string.watch_interconnection_world_clock_select_all));
        }
        TextView textView2 = this.tvSelectAll;
        if (textView2 != null) {
            textView2.setAlpha(1.0f);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.isEditMode) {
            Fa();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.watch_interconnection_activity_third_world_clock);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.watch_interconnection_world_clock_title));
        initToolbar(this.mToolbar, true);
        View viewFindViewById = findViewById(R$id.watch_interconnection_dpl_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.devicePageLayout = (DevicePageLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.watch_interconnection_recycler_world_clock);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.recyclerView = recyclerView;
        LinearLayout linearLayout = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.adapter = new WorldClockAdapter(new ArrayList(), new Function0() { // from class: com.oplus.aiunit.vision.wan
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThirdWorldClockActivity.La(this.i);
            }
        });
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        WorldClockAdapter worldClockAdapter = this.adapter;
        if (worldClockAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            worldClockAdapter = null;
        }
        recyclerView2.setAdapter(worldClockAdapter);
        View viewFindViewById3 = findViewById(R$id.watch_interconnection_fab_add_city);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        COUIFloatingButton cOUIFloatingButton = (COUIFloatingButton) viewFindViewById3;
        this.fabAddCity = cOUIFloatingButton;
        if (cOUIFloatingButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fabAddCity");
            cOUIFloatingButton = null;
        }
        cOUIFloatingButton.setFloatingButtonClickListener(new COUIFloatingButton.n() { // from class: com.oplus.aiunit.vision.xan
            @Override // com.coui.appcompat.floatingactionbutton.COUIFloatingButton.n
            public final void a() {
                ThirdWorldClockActivity.Ma(this.a);
            }
        });
        View viewFindViewById4 = findViewById(R$id.watch_interconnection_layout_bottom_delete);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.bottomDeleteBar = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.watch_interconnection_iv_delete);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.ivDelete = (ImageView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.watch_interconnection_tv_delete_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvDeleteLabel = (TextView) viewFindViewById6;
        LinearLayout linearLayout2 = this.bottomDeleteBar;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDeleteBar");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.yan
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThirdWorldClockActivity.Na(this.i, view);
            }
        });
        Sa();
        this.viewModel = (ThirdWorldClockViewModel) new ViewModelProvider(this).get(ThirdWorldClockViewModel.class);
        Ja();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.watch_interconnection_world_clock_menu_edit, menu);
        this.editMenuItem = menu.findItem(R$id.watch_interconnection_action_edit);
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId == R$id.watch_interconnection_action_edit) {
            if (!Aa()) {
                return true;
            }
            Ea();
            return true;
        }
        if (itemId == 16908332 && this.isEditMode) {
            Fa();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
